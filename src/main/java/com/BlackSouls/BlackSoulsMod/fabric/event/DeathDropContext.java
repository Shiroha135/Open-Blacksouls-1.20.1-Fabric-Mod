package com.BlackSouls.BlackSoulsMod.fabric.event;

import com.BlackSouls.BlackSoulsMod.fabric.event.living.LivingDropsEvent;
import com.BlackSouls.BlackSoulsMod.handler.BlackAshDeathKeepHandler;
import com.BlackSouls.BlackSoulsMod.handler.StatEventHandler;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public final class DeathDropContext {
    private static final ThreadLocal<Context> CURRENT = new ThreadLocal<>();

    private DeathDropContext() {
    }

    public static void begin(LivingEntity entity, DamageSource source) {
        CURRENT.set(new Context(entity, source));
    }

    public static void record(ItemEntity item) {
        Context context = CURRENT.get();
        if (context != null && item != null) {
            context.originals.add(item);
        }
    }

    public static void finish() {
        Context context = CURRENT.get();
        CURRENT.remove();
        if (context == null) {
            return;
        }

        ArrayList<ItemEntity> drops = new ArrayList<>(context.originals);
        LivingDropsEvent event = new LivingDropsEvent(context.entity, context.source, drops);
        BlackAshDeathKeepHandler.onLivingDrops(event);
        StatEventHandler.onLivingDrops(event);

        Set<ItemEntity> retained = Collections.newSetFromMap(new IdentityHashMap<>());
        retained.addAll(drops);
        for (ItemEntity original : context.originals) {
            if (!retained.contains(original)) {
                original.discard();
            }
        }
        for (ItemEntity drop : drops) {
            if (!context.originals.contains(drop) && !drop.isRemoved()) {
                context.entity.level().addFreshEntity(drop);
            }
        }
    }

    private static final class Context {
        private final LivingEntity entity;
        private final DamageSource source;
        private final ArrayList<ItemEntity> originals = new ArrayList<>();

        private Context(LivingEntity entity, DamageSource source) {
            this.entity = entity;
            this.source = source;
        }
    }
}
