package com.BlackSouls.BlackSoulsMod.sound;

import com.BlackSouls.BlackSoulsMod.BlackSouls;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import com.BlackSouls.BlackSoulsMod.fabric.registry.DeferredRegister;
import com.BlackSouls.BlackSoulsMod.fabric.registry.ForgeRegistries;

public class BSSoundRegistry {
    
    public static final DeferredRegister<SoundEvent> SOUNDS = 
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, BlackSouls.MODID);

    public static void register() {
        SOUNDS.registerAll();
    }
}
