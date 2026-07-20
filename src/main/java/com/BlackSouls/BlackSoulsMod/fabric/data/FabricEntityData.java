package com.BlackSouls.BlackSoulsMod.fabric.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;

public final class FabricEntityData {
    private FabricEntityData() {
    }

    public static CompoundTag get(Entity entity) {
        return ((EntityDataHolder) entity).blacksouls$getPersistentData();
    }
}
