package com.BlackSouls.BlackSoulsMod.mixin;

import com.BlackSouls.BlackSoulsMod.fabric.event.Event;
import com.BlackSouls.BlackSoulsMod.fabric.event.DeathDropContext;
import com.BlackSouls.BlackSoulsMod.fabric.event.living.LivingAttackEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.living.LivingDamageEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.living.LivingDeathEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.living.LivingEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.living.LivingHealEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.living.LivingHurtEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.living.MobEffectEvent;
import com.BlackSouls.BlackSoulsMod.handler.ServerEventHandler;
import com.BlackSouls.BlackSoulsMod.handler.SkillEventHandler;
import com.BlackSouls.BlackSoulsMod.handler.StatEventHandler;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityEventMixin {
    @Unique
    private static final ThreadLocal<Boolean> BLACKSOULS_DAMAGE_GUARD = ThreadLocal.withInitial(() -> false);
    @Unique
    private static final ThreadLocal<Boolean> BLACKSOULS_HEAL_GUARD = ThreadLocal.withInitial(() -> false);

    @Inject(method = "tick", at = @At("TAIL"))
    private void blacksouls$livingTick(CallbackInfo callbackInfo) {
        LivingEntity entity = (LivingEntity) (Object) this;
        LivingEvent.LivingTickEvent event = new LivingEvent.LivingTickEvent(entity);
        StatEventHandler.onLivingTick(event);
        SkillEventHandler.onLivingTick(event);
        ServerEventHandler.onMobTargetWeightTick(event);
    }

    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    private void blacksouls$hurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> callbackInfo) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (entity.level().isClientSide() || BLACKSOULS_DAMAGE_GUARD.get()) {
            return;
        }

        LivingAttackEvent attackEvent = new LivingAttackEvent(entity, source, amount);
        StatEventHandler.onLivingAttack(attackEvent);
        SkillEventHandler.onPlayerBeingAttacked(attackEvent);
        if (attackEvent.isCanceled()) {
            callbackInfo.setReturnValue(false);
            return;
        }

        LivingHurtEvent hurtEvent = new LivingHurtEvent(entity, source, amount);
        StatEventHandler.onLivingHurt(hurtEvent);
        StatEventHandler.onEntityHurt(hurtEvent);
        if (hurtEvent.isCanceled()) {
            callbackInfo.setReturnValue(false);
            return;
        }

        BLACKSOULS_DAMAGE_GUARD.set(true);
        try {
            callbackInfo.setReturnValue(entity.hurt(source, hurtEvent.getAmount()));
        } finally {
            BLACKSOULS_DAMAGE_GUARD.set(false);
        }
    }

    @ModifyExpressionValue(method = "actuallyHurt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getDamageAfterMagicAbsorb(Lnet/minecraft/world/damagesource/DamageSource;F)F"))
    private float blacksouls$damage(float amount, @Local(argsOnly = true) DamageSource source) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (entity.level().isClientSide()) {
            return amount;
        }

        LivingDamageEvent event = new LivingDamageEvent(entity, source, amount);
        StatEventHandler.onLivingDamage(event);
        SkillEventHandler.onPlayerAttack(event);
        SkillEventHandler.onPlayerDeathPrevent(event);
        return event.isCanceled() ? 0.0F : event.getAmount();
    }

    @Inject(method = "heal", at = @At("HEAD"), cancellable = true)
    private void blacksouls$heal(float amount, CallbackInfo callbackInfo) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (entity.level().isClientSide() || BLACKSOULS_HEAL_GUARD.get()) {
            return;
        }
        LivingHealEvent event = new LivingHealEvent(entity, amount);
        StatEventHandler.onLivingHeal(event);
        StatEventHandler.onPlayerHeal(event);
        callbackInfo.cancel();
        if (!event.isCanceled() && event.getAmount() > 0.0F) {
            BLACKSOULS_HEAL_GUARD.set(true);
            try {
                entity.heal(event.getAmount());
            } finally {
                BLACKSOULS_HEAL_GUARD.set(false);
            }
        }
    }

    @Inject(method = "die", at = @At("HEAD"))
    private void blacksouls$die(DamageSource source, CallbackInfo callbackInfo) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (entity.level().isClientSide()) {
            return;
        }
        LivingDeathEvent event = new LivingDeathEvent(entity, source);
        StatEventHandler.onPlayerDeath(event);
        StatEventHandler.onFriendlyMobKilled(event);
        StatEventHandler.onPurgeMobKilled(event);
        ServerEventHandler.onLivingDeath(event);
    }

    @Inject(method = "dropAllDeathLoot", at = @At("HEAD"))
    private void blacksouls$beginDeathDrops(DamageSource source, CallbackInfo callbackInfo) {
        DeathDropContext.begin((LivingEntity) (Object) this, source);
    }

    @Inject(method = "dropAllDeathLoot", at = @At("TAIL"))
    private void blacksouls$finishDeathDrops(DamageSource source, CallbackInfo callbackInfo) {
        DeathDropContext.finish();
    }

    @Inject(method = "canBeAffected", at = @At("HEAD"), cancellable = true)
    private void blacksouls$canBeAffected(MobEffectInstance effect, CallbackInfoReturnable<Boolean> callbackInfo) {
        MobEffectEvent.Applicable event = new MobEffectEvent.Applicable((LivingEntity) (Object) this, effect);
        StatEventHandler.onMobEffectApplicable(event);
        if (event.getResult() == Event.Result.DENY) {
            callbackInfo.setReturnValue(false);
        } else if (event.getResult() == Event.Result.ALLOW) {
            callbackInfo.setReturnValue(true);
        }
    }

    @Inject(method = "onEffectAdded", at = @At("TAIL"))
    private void blacksouls$effectAdded(MobEffectInstance effect, net.minecraft.world.entity.Entity source, CallbackInfo callbackInfo) {
        ServerEventHandler.onMobEffectAdded(new MobEffectEvent.Added((LivingEntity) (Object) this, effect));
    }

    @Inject(method = "onEffectRemoved", at = @At("TAIL"))
    private void blacksouls$effectRemoved(MobEffectInstance effect, CallbackInfo callbackInfo) {
        ServerEventHandler.onMobEffectRemoved(new MobEffectEvent.Remove((LivingEntity) (Object) this, effect));
    }

    @Inject(method = "jumpFromGround", at = @At("TAIL"))
    private void blacksouls$jump(CallbackInfo callbackInfo) {
        SkillEventHandler.onLivingJump(new LivingEvent.LivingJumpEvent((LivingEntity) (Object) this));
    }
}
