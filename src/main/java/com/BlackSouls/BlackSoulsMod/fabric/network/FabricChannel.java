package com.BlackSouls.BlackSoulsMod.fabric.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

public final class FabricChannel {
    private final ResourceLocation channelId;
    private final List<Registration<?>> registrations = new ArrayList<>();
    private final Map<Class<?>, Registration<?>> registrationsByType = new HashMap<>();
    private boolean clientReceiversRegistered;

    public FabricChannel(ResourceLocation channelId) {
        this.channelId = channelId;
    }

    public <MSG> void registerMessage(int index, Class<MSG> type, BiConsumer<MSG, FriendlyByteBuf> encoder,
                                      Function<FriendlyByteBuf, MSG> decoder,
                                      BiConsumer<MSG, Supplier<NetworkEvent.Context>> handler,
                                      Optional<NetworkDirection> direction) {
        NetworkDirection packetDirection = direction.orElseThrow();
        ResourceLocation packetId = new ResourceLocation(this.channelId.getNamespace(), this.channelId.getPath() + "/" + index);
        Registration<MSG> registration = new Registration<>(packetId, type, encoder, decoder, handler, packetDirection);
        this.registrations.add(registration);
        this.registrationsByType.put(type, registration);
        if (packetDirection == NetworkDirection.PLAY_TO_SERVER) {
            ServerPlayNetworking.registerGlobalReceiver(packetId, (server, player, listener, buffer, responseSender) -> {
                MSG message = decoder.apply(buffer);
                handler.accept(message, () -> new NetworkEvent.Context(player, packetDirection, server));
            });
        }
    }

    public void registerClientReceivers() {
        if (this.clientReceiversRegistered || FabricLoader.getInstance().getEnvironmentType() != EnvType.CLIENT) {
            return;
        }
        this.clientReceiversRegistered = true;
        for (Registration<?> registration : this.registrations) {
            if (registration.direction == NetworkDirection.PLAY_TO_CLIENT) {
                registerClientReceiver(registration);
            }
        }
    }

    private <MSG> void registerClientReceiver(Registration<MSG> registration) {
        ClientPlayNetworking.registerGlobalReceiver(registration.id, (client, listener, buffer, responseSender) -> {
            MSG message = registration.decoder.apply(buffer);
            registration.handler.accept(message, () -> new NetworkEvent.Context(null, registration.direction, client));
        });
    }

    public void send(PacketDistributor.Target target, Object message) {
        target.send(this, message);
    }

    public void sendToServer(Object message) {
        Registration<Object> registration = registration(message);
        FriendlyByteBuf buffer = PacketByteBufs.create();
        registration.encoder.accept(message, buffer);
        ClientPlayNetworking.send(registration.id, buffer);
    }

    public void sendToPlayer(ServerPlayer player, Object message) {
        Registration<Object> registration = registration(message);
        FriendlyByteBuf buffer = PacketByteBufs.create();
        registration.encoder.accept(message, buffer);
        ServerPlayNetworking.send(player, registration.id, buffer);
    }

    @SuppressWarnings("unchecked")
    private Registration<Object> registration(Object message) {
        Registration<?> registration = this.registrationsByType.get(message.getClass());
        if (registration == null) {
            throw new IllegalArgumentException("Unregistered packet type: " + message.getClass().getName());
        }
        return (Registration<Object>) registration;
    }

    private record Registration<MSG>(ResourceLocation id, Class<MSG> type,
                                     BiConsumer<MSG, FriendlyByteBuf> encoder,
                                     Function<FriendlyByteBuf, MSG> decoder,
                                     BiConsumer<MSG, Supplier<NetworkEvent.Context>> handler,
                                     NetworkDirection direction) {
    }
}
