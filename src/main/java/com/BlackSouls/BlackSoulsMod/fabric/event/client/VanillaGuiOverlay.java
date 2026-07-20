package com.BlackSouls.BlackSoulsMod.fabric.event.client;

import net.minecraft.resources.ResourceLocation;

public enum VanillaGuiOverlay {
    ALL("all"),
    HOTBAR("hotbar"),
    PLAYER_HEALTH("player_health"),
    ARMOR_LEVEL("armor_level"),
    FOOD_LEVEL("food_level"),
    TITLE_TEXT("title_text");

    private final Overlay overlay;

    VanillaGuiOverlay(String path) {
        this.overlay = new Overlay(new ResourceLocation("minecraft", path));
    }

    public Overlay type() {
        return overlay;
    }
}
