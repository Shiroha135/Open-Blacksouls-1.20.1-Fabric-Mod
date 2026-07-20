package com.BlackSouls.BlackSoulsMod.client.tooltip;

import com.BlackSouls.BlackSoulsMod.BlackSouls;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import com.BlackSouls.BlackSoulsMod.fabric.event.client.RenderTooltipEvent;
import com.BlackSouls.BlackSoulsMod.fabric.registry.ForgeRegistries;
public final class ClientTooltipEvents {

    private ClientTooltipEvents() {}
    public static void onTooltipPre(RenderTooltipEvent.Pre event) {

        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null) return;

        
        if (!BlackSouls.MODID.equals(itemId.getNamespace())) return;

        
        if (!itemId.getPath().contains("avatar_pack") && !itemId.getPath().equals("chrono_clock")) return;

        
        event.setCanceled(true);

        GuiGraphics graphics = event.getGraphics();
        long time = System.currentTimeMillis();

        Minecraft mc = Minecraft.getInstance();
        int screenWidth = mc.getWindow().getGuiScaledWidth();
        int screenHeight = mc.getWindow().getGuiScaledHeight();

        
        CustomTooltipRenderer.render(
                graphics,
                event.getFont(),
                stack,
                event.getComponents(),
                event.getX(),
                event.getY(),
                screenWidth,
                screenHeight,
                time
        );
    }
}
