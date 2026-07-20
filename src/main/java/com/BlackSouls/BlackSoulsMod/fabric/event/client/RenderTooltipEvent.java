package com.BlackSouls.BlackSoulsMod.fabric.event.client;

import com.BlackSouls.BlackSoulsMod.fabric.event.Event;
import com.mojang.datafixers.util.Either;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public final class RenderTooltipEvent {
    private RenderTooltipEvent() {
    }

    public static class GatherComponents {
        private final ItemStack itemStack;
        private final List<Either<FormattedText, TooltipComponent>> tooltipElements;

        public GatherComponents(ItemStack itemStack, List<Either<FormattedText, TooltipComponent>> tooltipElements) {
            this.itemStack = itemStack;
            this.tooltipElements = tooltipElements;
        }

        public ItemStack getItemStack() {
            return itemStack;
        }

        public List<Either<FormattedText, TooltipComponent>> getTooltipElements() {
            return tooltipElements;
        }
    }

    public static class Pre extends Event {
        private final ItemStack itemStack;
        private final GuiGraphics graphics;
        private final Font font;
        private final List<ClientTooltipComponent> components;
        private final int x;
        private final int y;

        public Pre(ItemStack itemStack, GuiGraphics graphics, Font font, List<ClientTooltipComponent> components, int x, int y) {
            this.itemStack = itemStack;
            this.graphics = graphics;
            this.font = font;
            this.components = components;
            this.x = x;
            this.y = y;
        }

        public ItemStack getItemStack() {
            return itemStack;
        }

        public GuiGraphics getGraphics() {
            return graphics;
        }

        public Font getFont() {
            return font;
        }

        public List<ClientTooltipComponent> getComponents() {
            return components;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }
}
