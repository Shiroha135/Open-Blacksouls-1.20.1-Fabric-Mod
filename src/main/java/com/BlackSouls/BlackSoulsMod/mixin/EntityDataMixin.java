package com.BlackSouls.BlackSoulsMod.mixin;

import com.BlackSouls.BlackSoulsMod.fabric.data.EntityDataHolder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityDataMixin implements EntityDataHolder {
    @Unique
    private CompoundTag blacksouls$persistentData = new CompoundTag();

    @Override
    public CompoundTag blacksouls$getPersistentData() {
        return this.blacksouls$persistentData;
    }

    @Inject(method = "saveWithoutId", at = @At("RETURN"))
    private void blacksouls$savePersistentData(CompoundTag tag, CallbackInfoReturnable<CompoundTag> callbackInfo) {
        if (!this.blacksouls$persistentData.isEmpty()) {
            tag.put("BlackSoulsPersistentData", this.blacksouls$persistentData.copy());
        }
    }

    @Inject(method = "load", at = @At("TAIL"))
    private void blacksouls$loadPersistentData(CompoundTag tag, CallbackInfo callbackInfo) {
        if (tag.contains("BlackSoulsPersistentData")) {
            this.blacksouls$persistentData = tag.getCompound("BlackSoulsPersistentData").copy();
        } else if (tag.contains("ForgeData", Tag.TAG_COMPOUND)) {
            this.blacksouls$persistentData = tag.getCompound("ForgeData").copy();
        }
    }
}
