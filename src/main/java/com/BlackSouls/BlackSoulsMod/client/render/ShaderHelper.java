package com.BlackSouls.BlackSoulsMod.client.render;

import com.BlackSouls.BlackSoulsMod.BlackSouls;
import com.BlackSouls.BlackSoulsMod.client.render.heldoutline.HeldItemBloomBlurShaderRegistry;
import com.BlackSouls.BlackSoulsMod.client.render.heldoutline.HeldItemBloomShaderRegistry;
import com.BlackSouls.BlackSoulsMod.client.render.heldoutline.HeldItemOutlineShaderRegistry;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.logging.LogUtils;
import net.fabricmc.fabric.api.client.rendering.v1.CoreShaderRegistrationCallback;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

import java.io.IOException;
public class ShaderHelper {

    private static final Logger LOGGER = LogUtils.getLogger();
    private static boolean registeredThisReload;

    public static ShaderInstance flowBarShader;
    public static ShaderInstance rainbowTextShader;
    public static ShaderInstance spongeNameShader;
    public static ShaderInstance cosmicGuiShader;
    public static ShaderInstance goldOutlineShader;
    public static ShaderInstance heldItemOutlineShader;
    public static ShaderInstance heldItemBloomShader;
    public static ShaderInstance heldItemBloomBlurShader;
    public static ShaderInstance chronoStarShader;

    public static void beginReload() {
        registeredThisReload = false;
    }

    public static void onRegisterShaders(CoreShaderRegistrationCallback.RegistrationContext event) {
        if (registeredThisReload) {
            return;
        }
        registeredThisReload = true;

        try {
            event.register(
                    new ResourceLocation(BlackSouls.MODID, "flow_bar"),
                    DefaultVertexFormat.POSITION_TEX_COLOR,
                    shader -> flowBarShader = shader
            );

            event.register(
                    new ResourceLocation(BlackSouls.MODID, "rainbow_text"),
                    DefaultVertexFormat.POSITION_TEX,
                    shader -> rainbowTextShader = shader
            );

            event.register(
                    new ResourceLocation(BlackSouls.MODID, "sponge_name_text"),
                    DefaultVertexFormat.POSITION_TEX,
                    shader -> spongeNameShader = shader
            );

            event.register(
                    new ResourceLocation(BlackSouls.MODID, "cosmic_gui"),
                    DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP,
                    shader -> cosmicGuiShader = shader
            );

            event.register(
                    new ResourceLocation(BlackSouls.MODID, "gold_outline"),
                    DefaultVertexFormat.NEW_ENTITY,
                    shader -> goldOutlineShader = shader
            );

            event.register(
                    new ResourceLocation(BlackSouls.MODID, "held_item_outline"),
                    DefaultVertexFormat.POSITION_TEX,
                    shader -> {
                        heldItemOutlineShader = shader;
                        HeldItemOutlineShaderRegistry.setShader(shader);
                    }
            );

            event.register(
                    new ResourceLocation(BlackSouls.MODID, "held_item_bloom"),
                    DefaultVertexFormat.POSITION_TEX,
                    shader -> {
                        heldItemBloomShader = shader;
                        HeldItemBloomShaderRegistry.setShader(shader);
                    }
            );

            event.register(
                    new ResourceLocation(BlackSouls.MODID, "held_item_bloom_blur"),
                    DefaultVertexFormat.POSITION_TEX,
                    shader -> {
                        heldItemBloomBlurShader = shader;
                        HeldItemBloomBlurShaderRegistry.setShader(shader);
                    }
            );

            event.register(
                    new ResourceLocation(BlackSouls.MODID, "chrono_star"),
                    DefaultVertexFormat.POSITION_TEX_COLOR,
                    shader -> chronoStarShader = shader
            );

            LOGGER.info("BlackSouls shaders loaded successfully.");

        } catch (IOException e) {
            LOGGER.error("Failed to load shaders!", e);
        }
    }

}
