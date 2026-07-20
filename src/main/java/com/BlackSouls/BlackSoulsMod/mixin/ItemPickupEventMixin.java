package com.BlackSouls.BlackSoulsMod.mixin;

import com.BlackSouls.BlackSoulsMod.fabric.event.player.EntityItemPickupEvent;
import com.BlackSouls.BlackSoulsMod.handler.SkillEventHandler;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
public abstract class ItemPickupEventMixin {
    @Inject(method = "playerTouch", at = @At("HEAD"), cancellable = true)
    private void blacksouls$playerTouch(Player player, CallbackInfo callbackInfo) {
        EntityItemPickupEvent event = new EntityItemPickupEvent(player, (ItemEntity) (Object) this);
        SkillEventHandler.onItemPickup(event);
        if (event.isCanceled()) {
            callbackInfo.cancel();
        }
    }
}
