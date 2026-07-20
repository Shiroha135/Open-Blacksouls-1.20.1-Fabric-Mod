package com.BlackSouls.BlackSoulsMod.mixin.client;

import com.BlackSouls.BlackSoulsMod.client.render.ClientStatusRenderer;
import com.BlackSouls.BlackSoulsMod.fabric.event.client.RenderLivingEvent;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererEventMixin {
    @Inject(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At("TAIL"))
    private void blacksouls$renderPost(LivingEntity entity, float entityYaw, float partialTick, PoseStack poseStack,
                                       MultiBufferSource buffers, int packedLight, CallbackInfo callbackInfo) {
        ClientStatusRenderer.onRenderEntityStatus(new RenderLivingEvent.Post<>(entity, poseStack, buffers, packedLight));
    }
}
