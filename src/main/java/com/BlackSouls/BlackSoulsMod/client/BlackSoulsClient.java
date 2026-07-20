package com.BlackSouls.BlackSoulsMod.client;

import com.BlackSouls.BlackSoulsMod.client.gui.GuiStatBars;
import com.BlackSouls.BlackSoulsMod.client.render.BonfireEffectRenderer;
import com.BlackSouls.BlackSoulsMod.client.render.ClientVFXHandler;
import com.BlackSouls.BlackSoulsMod.client.render.DamageTextRenderer;
import com.BlackSouls.BlackSoulsMod.client.render.LowSenJumpscareRenderer;
import com.BlackSouls.BlackSoulsMod.client.render.SeekServiceBannerRenderer;
import com.BlackSouls.BlackSoulsMod.client.render.ShaderHelper;
import com.BlackSouls.BlackSoulsMod.client.render.SoulGainBannerRenderer;
import com.BlackSouls.BlackSoulsMod.fabric.event.TickEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.client.RenderGuiOverlayEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.client.RenderLevelStageEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.client.VanillaGuiOverlay;
import com.BlackSouls.BlackSoulsMod.fabric.event.level.LevelEvent;
import com.BlackSouls.BlackSoulsMod.handler.ClientEventHandler;
import com.BlackSouls.BlackSoulsMod.handler.ClientModEvents;
import com.BlackSouls.BlackSoulsMod.handler.ClientSoundEventHandler;
import com.BlackSouls.BlackSoulsMod.handler.KeyHandler;
import com.BlackSouls.BlackSoulsMod.network.NetworkHandler;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.CoreShaderRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;

public final class BlackSoulsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        NetworkHandler.registerClientReceivers();
        ClientModEvents.register();
        KeyHandler.register();
        CoreShaderRegistrationCallback.EVENT.register(ShaderHelper::onRegisterShaders);

        ClientTickEvents.START_CLIENT_TICK.register(client ->
                ClientEventHandler.onRenderTick(new TickEvent.RenderTickEvent(TickEvent.Phase.START)));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            TickEvent.ClientTickEvent event = new TickEvent.ClientTickEvent(TickEvent.Phase.END);
            KeyHandler.onClientTick(event);
            ClientEventHandler.onClientTick(event);
            ClientSoundEventHandler.onClientTick(event);
            BonfireEffectRenderer.onClientTick(event);
            ClientVFXHandler.onClientTick(event);
            DamageTextRenderer.onClientTick(event);
            LowSenJumpscareRenderer.onClientTick(event);
            SeekServiceBannerRenderer.onClientTick(event);
            SoulGainBannerRenderer.onClientTick(event);
        });

        HudRenderCallback.EVENT.register((graphics, tickDelta) -> {
            RenderGuiOverlayEvent.Pre titlePre = new RenderGuiOverlayEvent.Pre(graphics, VanillaGuiOverlay.TITLE_TEXT.type());
            BonfireEffectRenderer.onRenderOverlay(titlePre);
            RenderGuiOverlayEvent.Post hotbarPost = new RenderGuiOverlayEvent.Post(graphics, VanillaGuiOverlay.HOTBAR.type());
            GuiStatBars.renderOverlay(hotbarPost);
            BonfireEffectRenderer.onRenderOverlayPost(hotbarPost);
            LowSenJumpscareRenderer.onRenderOverlay(hotbarPost);
            SeekServiceBannerRenderer.onRenderOverlay(hotbarPost);
            SoulGainBannerRenderer.onRenderOverlay(hotbarPost);
        });

        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            if (client.level != null) {
                LevelEvent.Unload event = new LevelEvent.Unload(client.level);
                ClientVFXHandler.onWorldUnload(event);
                DamageTextRenderer.onWorldUnload(event);
            }
        });

        WorldRenderEvents.AFTER_TRANSLUCENT.register(context ->
                DamageTextRenderer.onRenderLevelStage(new RenderLevelStageEvent(
                        RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS,
                        context.matrixStack(), context.camera(), context.world(), context.tickDelta())));
        WorldRenderEvents.LAST.register(context ->
                ClientVFXHandler.onRenderLevelStage(new RenderLevelStageEvent(
                        RenderLevelStageEvent.Stage.AFTER_PARTICLES,
                        context.matrixStack(), context.camera(), context.world(), context.tickDelta())));
    }
}
