package com.BlackSouls.BlackSoulsMod.fabric.network;

import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Supplier;

public final class PacketDistributor {
    private static MinecraftServer server;

    public static final PlayerTarget PLAYER = new PlayerTarget();
    public static final TrackingTarget TRACKING_ENTITY_AND_SELF = new TrackingTarget();
    public static final AllTarget ALL = new AllTarget();
    public static final ServerTarget SERVER = new ServerTarget();
    public static final NearTarget NEAR = new NearTarget();

    static {
        ServerLifecycleEvents.SERVER_STARTED.register(value -> server = value);
        ServerLifecycleEvents.SERVER_STOPPED.register(value -> server = null);
    }

    private PacketDistributor() {
    }

    public interface Target {
        void send(FabricChannel channel, Object message);
    }

    public static final class PlayerTarget {
        public Target with(Supplier<ServerPlayer> player) {
            return (channel, message) -> channel.sendToPlayer(player.get(), message);
        }
    }

    public static final class TrackingTarget {
        public Target with(Supplier<Entity> entitySupplier) {
            return (channel, message) -> {
                Entity entity = entitySupplier.get();
                Set<ServerPlayer> players = new LinkedHashSet<>(PlayerLookup.tracking(entity));
                if (entity instanceof ServerPlayer player) {
                    players.add(player);
                }
                for (ServerPlayer player : players) {
                    channel.sendToPlayer(player, message);
                }
            };
        }
    }

    public static final class AllTarget {
        public Target noArg() {
            return (channel, message) -> {
                if (server != null) {
                    for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                        channel.sendToPlayer(player, message);
                    }
                }
            };
        }
    }

    public static final class ServerTarget {
        public Target noArg() {
            return (channel, message) -> channel.sendToServer(message);
        }
    }

    public static final class NearTarget {
        public Target with(Supplier<TargetPoint> pointSupplier) {
            return (channel, message) -> {
                TargetPoint point = pointSupplier.get();
                if (server == null) {
                    return;
                }
                ServerLevel level = server.getLevel(point.dimension);
                if (level == null) {
                    return;
                }
                for (ServerPlayer player : PlayerLookup.around(level, new net.minecraft.world.phys.Vec3(point.x, point.y, point.z), point.radius)) {
                    channel.sendToPlayer(player, message);
                }
            };
        }
    }

    public static final class TargetPoint {
        private final double x;
        private final double y;
        private final double z;
        private final double radius;
        private final ResourceKey<Level> dimension;

        public TargetPoint(double x, double y, double z, double radius, ResourceKey<Level> dimension) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.radius = radius;
            this.dimension = dimension;
        }
    }
}
