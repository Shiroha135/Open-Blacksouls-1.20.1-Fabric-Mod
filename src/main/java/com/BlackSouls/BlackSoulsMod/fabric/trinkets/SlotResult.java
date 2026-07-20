package com.BlackSouls.BlackSoulsMod.fabric.trinkets;

import dev.emi.trinkets.api.SlotReference;
import net.minecraft.world.item.ItemStack;

public record SlotResult(SlotReference slotReference, ItemStack stack) {
}
