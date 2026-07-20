package com.BlackSouls.BlackSoulsMod.fabric.event.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;

public final class RenderLivingEvent {
    private RenderLivingEvent() {
    }

    public static class Post<T extends LivingEntity, M> {
        private final T entity;
        private final PoseStack poseStack;
        private final MultiBufferSource multiBufferSource;
        private final int packedLight;

        public Post(T entity, PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight) {
            this.entity = entity;
            this.poseStack = poseStack;
            this.multiBufferSource = multiBufferSource;
            this.packedLight = packedLight;
        }

        public T getEntity() {
            return entity;
        }

        public PoseStack getPoseStack() {
            return poseStack;
        }

        public MultiBufferSource getMultiBufferSource() {
            return multiBufferSource;
        }

        public int getPackedLight() {
            return packedLight;
        }
    }
}
