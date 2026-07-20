package com.BlackSouls.BlackSoulsMod.fabric.event.living;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

public class LivingDamageEvent extends LivingHurtEvent {
    public LivingDamageEvent(LivingEntity entity, DamageSource source, float amount) {
        super(entity, source, amount);
    }
}
