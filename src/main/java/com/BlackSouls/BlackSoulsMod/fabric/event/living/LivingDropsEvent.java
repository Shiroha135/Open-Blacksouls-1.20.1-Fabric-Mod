package com.BlackSouls.BlackSoulsMod.fabric.event.living;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;

import java.util.Collection;

public class LivingDropsEvent extends LivingDeathEvent {
    private final Collection<ItemEntity> drops;

    public LivingDropsEvent(LivingEntity entity, DamageSource source, Collection<ItemEntity> drops) {
        super(entity, source);
        this.drops = drops;
    }

    public Collection<ItemEntity> getDrops() {
        return drops;
    }
}
