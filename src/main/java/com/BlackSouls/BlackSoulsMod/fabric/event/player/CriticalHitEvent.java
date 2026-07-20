package com.BlackSouls.BlackSoulsMod.fabric.event.player;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class CriticalHitEvent extends AttackEntityEvent {
    private float damageModifier = 1.0F;

    public CriticalHitEvent(Player player, Entity target) {
        super(player, target);
    }

    public float getDamageModifier() {
        return damageModifier;
    }

    public void setDamageModifier(float damageModifier) {
        this.damageModifier = damageModifier;
    }
}
