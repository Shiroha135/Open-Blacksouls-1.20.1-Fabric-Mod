package com.BlackSouls.BlackSoulsMod.mixin.client;

import com.BlackSouls.BlackSoulsMod.fabric.event.client.ScreenEvent;
import com.BlackSouls.BlackSoulsMod.handler.ClientEventHandler;
import com.BlackSouls.BlackSoulsMod.handler.ClientSoundEventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Minecraft.class)
public abstract class MinecraftScreenEventMixin {
    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen blacksouls$openingScreen(Screen newScreen) {
        Minecraft minecraft = (Minecraft) (Object) this;
        ScreenEvent.Opening event = new ScreenEvent.Opening(minecraft.screen, newScreen);
        ClientSoundEventHandler.onScreenTransition(event);
        ClientEventHandler.onScreenOpen(event);
        return event.getNewScreen();
    }
}
