package com.BlackSouls.BlackSoulsMod.mixin.client;

import com.BlackSouls.BlackSoulsMod.client.tooltip.ClientTooltipEvents;
import com.BlackSouls.BlackSoulsMod.fabric.event.client.RenderTooltipEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(GuiGraphics.class)
public abstract class GuiGraphicsTooltipMixin {
    @Inject(method = "renderTooltip(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V", at = @At("HEAD"), cancellable = true)
    private void blacksouls$renderTooltip(Font font, ItemStack stack, int x, int y, CallbackInfo callbackInfo) {
        Minecraft minecraft = Minecraft.getInstance();
        List<ClientTooltipComponent> components = stack.getTooltipLines(minecraft.player, minecraft.options.advancedItemTooltips
                        ? net.minecraft.world.item.TooltipFlag.Default.ADVANCED
                        : net.minecraft.world.item.TooltipFlag.Default.NORMAL)
                .stream()
                .map(component -> ClientTooltipComponent.create(component.getVisualOrderText()))
                .toList();
        RenderTooltipEvent.Pre event = new RenderTooltipEvent.Pre(stack, (GuiGraphics) (Object) this, font, components, x, y);
        ClientTooltipEvents.onTooltipPre(event);
        if (event.isCanceled()) {
            callbackInfo.cancel();
        }
    }
}
