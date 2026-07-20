package com.BlackSouls.BlackSoulsMod.fabric.event.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;

public class RenderLevelStageEvent {
    public enum Stage {
        AFTER_TRANSLUCENT_BLOCKS,
        AFTER_PARTICLES
    }

    private final Stage stage;
    private final PoseStack poseStack;
    private final Camera camera;
    private final ClientLevel level;
    private final float partialTick;

    public RenderLevelStageEvent(Stage stage, PoseStack poseStack, Camera camera, ClientLevel level, float partialTick) {
        this.stage = stage;
        this.poseStack = poseStack;
        this.camera = camera;
        this.level = level;
        this.partialTick = partialTick;
    }

    public Stage getStage() {
        return stage;
    }

    public PoseStack getPoseStack() {
        return poseStack;
    }

    public Camera getCamera() {
        return camera;
    }

    public ClientLevel getLevel() {
        return level;
    }

    public float getPartialTick() {
        return partialTick;
    }
}
