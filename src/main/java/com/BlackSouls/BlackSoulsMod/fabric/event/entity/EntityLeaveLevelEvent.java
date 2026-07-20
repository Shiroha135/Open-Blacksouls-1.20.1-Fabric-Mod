package com.BlackSouls.BlackSoulsMod.fabric.event.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

public class EntityLeaveLevelEvent extends EntityJoinLevelEvent {
    public EntityLeaveLevelEvent(Entity entity, Level level) {
        super(entity, level);
    }
}
