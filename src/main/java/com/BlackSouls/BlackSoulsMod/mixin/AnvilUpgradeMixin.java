package com.BlackSouls.BlackSoulsMod.mixin;

import com.BlackSouls.BlackSoulsMod.fabric.event.AnvilUpdateEvent;
import com.BlackSouls.BlackSoulsMod.handler.WeaponUpgradeHandler;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.DataSlot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public abstract class AnvilUpgradeMixin {
    @Shadow
    @Final
    private DataSlot cost;
    @Shadow
    private int repairItemCountCost;
    @Inject(method = "createResult", at = @At("RETURN"))
    private void blacksouls$createUpgradeResult(CallbackInfo callbackInfo) {
        ItemCombinerMenuAccessor accessor = (ItemCombinerMenuAccessor) this;
        net.minecraft.world.Container inputSlots = accessor.blacksouls$getInputSlots();
        net.minecraft.world.inventory.ResultContainer resultSlots = accessor.blacksouls$getResultSlots();
        AnvilUpdateEvent event = new AnvilUpdateEvent(inputSlots.getItem(0), inputSlots.getItem(1));
        WeaponUpgradeHandler.onAnvilUpgrade(event);
        if (!event.getOutput().isEmpty()) {
            resultSlots.setItem(0, event.getOutput());
            repairItemCountCost = event.getMaterialCost();
            cost.set(event.getCost());
        }
    }
}
