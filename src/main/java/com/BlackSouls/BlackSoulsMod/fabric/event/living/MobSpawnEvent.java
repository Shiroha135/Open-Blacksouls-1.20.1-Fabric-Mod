package com.BlackSouls.BlackSoulsMod.fabric.event.living;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.ServerLevelAccessor;

public class MobSpawnEvent extends LivingEvent {
    private final ServerLevelAccessor level;

    public MobSpawnEvent(Mob entity, ServerLevelAccessor level) {
        super(entity);
        this.level = level;
    }

    public ServerLevelAccessor getLevel() {
        return level;
    }

    public static class FinalizeSpawn extends MobSpawnEvent {
        public FinalizeSpawn(Mob entity, ServerLevelAccessor level) {
            super(entity, level);
        }

        public void setSpawnCancelled(boolean canceled) {
            setCanceled(canceled);
        }
    }
}
