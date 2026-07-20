package com.BlackSouls.BlackSoulsMod.mixin.client;

import com.BlackSouls.BlackSoulsMod.client.render.ShaderHelper;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class ShaderReloadMixin {
    @Inject(method = "reloadShaders", at = @At("HEAD"))
    private void blacksouls$beginShaderReload(CallbackInfo ci) {
        ShaderHelper.beginReload();
    }
}
