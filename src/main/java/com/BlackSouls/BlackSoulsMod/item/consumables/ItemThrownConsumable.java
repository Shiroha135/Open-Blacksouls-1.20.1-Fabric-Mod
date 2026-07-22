package com.BlackSouls.BlackSoulsMod.item.consumables;

import com.BlackSouls.BlackSoulsMod.fabric.registry.RegistryObject;
import net.minecraft.sounds.SoundEvent;

public class ItemThrownConsumable extends ItemThrownBladeBase {
    public ItemThrownConsumable(Properties properties, int mode, boolean sureHit, int animationId, RegistryObject<SoundEvent> throwSound) {
        super(properties, mode, sureHit, 0, animationId, throwSound, null, 0);
    }
}
