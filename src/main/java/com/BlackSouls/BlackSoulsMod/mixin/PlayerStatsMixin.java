package com.BlackSouls.BlackSoulsMod.mixin;

import com.BlackSouls.BlackSoulsMod.capability.BSPlayerStats;
import com.BlackSouls.BlackSoulsMod.fabric.data.BSPlayerStatsHolder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerStatsMixin implements BSPlayerStatsHolder {
    @Unique
    private final BSPlayerStats blacksouls$stats = new BSPlayerStats();

    @Override
    public BSPlayerStats blacksouls$getStats() {
        return this.blacksouls$stats;
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void blacksouls$saveStats(CompoundTag tag, CallbackInfo callbackInfo) {
        tag.put("BlackSoulsStats", this.blacksouls$stats.serializeNBT());
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void blacksouls$loadStats(CompoundTag tag, CallbackInfo callbackInfo) {
        if (tag.contains("BlackSoulsStats")) {
            this.blacksouls$stats.deserializeNBT(tag.getCompound("BlackSoulsStats"));
        } else if (tag.contains("ForgeCaps", Tag.TAG_COMPOUND)) {
            CompoundTag forgeCaps = tag.getCompound("ForgeCaps");
            if (forgeCaps.contains("blacksouls:bs_stats", Tag.TAG_COMPOUND)) {
                this.blacksouls$stats.deserializeNBT(forgeCaps.getCompound("blacksouls:bs_stats"));
            }
        }
    }
}
