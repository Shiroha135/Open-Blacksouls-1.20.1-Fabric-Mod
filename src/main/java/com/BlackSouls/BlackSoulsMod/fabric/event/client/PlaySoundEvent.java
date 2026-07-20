package com.BlackSouls.BlackSoulsMod.fabric.event.client;

import net.minecraft.client.resources.sounds.SoundInstance;

public class PlaySoundEvent {
    private SoundInstance sound;

    public PlaySoundEvent(SoundInstance sound) {
        this.sound = sound;
    }

    public SoundInstance getSound() {
        return sound;
    }

    public void setSound(SoundInstance sound) {
        this.sound = sound;
    }
}
