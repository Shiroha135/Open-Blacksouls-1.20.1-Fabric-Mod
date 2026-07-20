package com.BlackSouls.BlackSoulsMod.fabric.event.living;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

public class MobEffectEvent extends LivingEvent {
    private final MobEffectInstance effectInstance;

    public MobEffectEvent(LivingEntity entity, MobEffectInstance effectInstance) {
        super(entity);
        this.effectInstance = effectInstance;
    }

    public MobEffectInstance getEffectInstance() {
        return effectInstance;
    }

    public MobEffect getEffect() {
        return effectInstance == null ? null : effectInstance.getEffect();
    }

    public static class Applicable extends MobEffectEvent {
        public Applicable(LivingEntity entity, MobEffectInstance effectInstance) {
            super(entity, effectInstance);
        }
    }

    public static class Added extends MobEffectEvent {
        public Added(LivingEntity entity, MobEffectInstance effectInstance) {
            super(entity, effectInstance);
        }
    }

    public static class Remove extends MobEffectEvent {
        public Remove(LivingEntity entity, MobEffectInstance effectInstance) {
            super(entity, effectInstance);
        }
    }

    public static class Expired extends MobEffectEvent {
        public Expired(LivingEntity entity, MobEffectInstance effectInstance) {
            super(entity, effectInstance);
        }
    }
}
