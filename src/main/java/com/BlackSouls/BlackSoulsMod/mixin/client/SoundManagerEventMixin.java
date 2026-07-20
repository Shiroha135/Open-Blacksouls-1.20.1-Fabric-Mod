package com.BlackSouls.BlackSoulsMod.mixin.client;

import com.BlackSouls.BlackSoulsMod.fabric.event.client.PlaySoundEvent;
import com.BlackSouls.BlackSoulsMod.handler.ClientEventHandler;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SoundManager.class)
public abstract class SoundManagerEventMixin {
    @Inject(method = "play", at = @At("HEAD"), cancellable = true)
    private void blacksouls$playSound(SoundInstance sound, CallbackInfo callbackInfo) {
        PlaySoundEvent event = new PlaySoundEvent(sound);
        ClientEventHandler.onPlaySound(event);
        if (event.getSound() == null) {
            callbackInfo.cancel();
        }
    }
}
