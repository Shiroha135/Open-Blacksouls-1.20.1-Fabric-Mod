package com.BlackSouls.BlackSoulsMod.mixin.client;

import com.BlackSouls.BlackSoulsMod.fabric.event.client.ScreenEvent;
import com.BlackSouls.BlackSoulsMod.handler.ClientEventHandler;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class ContainerScreenRenderMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void blacksouls$renderPost(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callbackInfo) {
        ClientEventHandler.onScreenRenderPost(new ScreenEvent.Render.Post(
                (AbstractContainerScreen<?>) (Object) this, graphics));
    }
}
