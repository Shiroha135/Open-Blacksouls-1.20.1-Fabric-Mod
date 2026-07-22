package com.BlackSouls.BlackSoulsMod.handler;

import com.BlackSouls.BlackSoulsMod.BlackSouls;
import com.BlackSouls.BlackSoulsMod.client.render.AnimationRegistry;
import com.BlackSouls.BlackSoulsMod.client.render.RenderHailCaesar;
import com.BlackSouls.BlackSoulsMod.client.render.RenderHellPrince;
import com.BlackSouls.BlackSoulsMod.client.render.RenderNoden;
import com.BlackSouls.BlackSoulsMod.client.render.RenderMeatWall;
import com.BlackSouls.BlackSoulsMod.client.render.RenderTestDummy;
import com.BlackSouls.BlackSoulsMod.client.tooltip.ClientSpongeNameTooltipComponent;
import com.BlackSouls.BlackSoulsMod.client.tooltip.SpongeNameTooltipComponent;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ClientModEvents {
    public static void register() {
        EntityModelLayerRegistry.registerModelLayer(RenderMeatWall.LAYER_LOCATION, RenderMeatWall.MeatWallModel::createBodyLayer);
        EntityRendererRegistry.register(BSEntityRegistry.NODEN.get(), RenderNoden::new);
        EntityRendererRegistry.register(BSEntityRegistry.HAIL_CAESAR.get(), RenderHailCaesar::new);
        EntityRendererRegistry.register(BSEntityRegistry.TEST_DUMMY.get(), RenderTestDummy::new);
        EntityRendererRegistry.register(BSEntityRegistry.THROWN_BLADE.get(), ThrownItemRenderer::new);
        EntityRendererRegistry.register(BSEntityRegistry.HELL_PRINCE.get(), RenderHellPrince::new);
        EntityRendererRegistry.register(BSEntityRegistry.MEAT_WALL.get(), RenderMeatWall::new);
        ParticleFactoryRegistry.getInstance().register(ParticleTypes.DAMAGE_INDICATOR, NoOpParticleProvider::new);
        ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
            @Override
            public ResourceLocation getFabricId() {
                return new ResourceLocation(BlackSouls.MODID, "animations");
            }

            @Override
            public void onResourceManagerReload(ResourceManager resourceManager) {
                AnimationRegistry.loadAnimations();
            }
        });
        TooltipComponentCallback.EVENT.register(data -> data instanceof SpongeNameTooltipComponent component
                ? new ClientSpongeNameTooltipComponent(component)
                : null);
    }

    public static class NoOpParticleProvider implements ParticleProvider<SimpleParticleType> {
        public NoOpParticleProvider(SpriteSet spriteSet) {
        }

        @Nullable
        @Override
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double x, double y,
                                       double z, double xSpeed, double ySpeed, double zSpeed) {
            return new Particle(level, x, y, z) {
                @Override
                public void render(com.mojang.blaze3d.vertex.@NotNull VertexConsumer buffer,
                                   @NotNull Camera camera, float partialTicks) {
                }

                @Override
                public @NotNull ParticleRenderType getRenderType() {
                    return ParticleRenderType.NO_RENDER;
                }
            };
        }
    }
}
