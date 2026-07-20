package com.BlackSouls.BlackSoulsMod.fabric.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class ForgeRegistries {
    public static final RegistryView<Item> ITEMS = new RegistryView<>(BuiltInRegistries.ITEM);
    public static final RegistryView<MobEffect> MOB_EFFECTS = new RegistryView<>(BuiltInRegistries.MOB_EFFECT);
    public static final RegistryView<SoundEvent> SOUND_EVENTS = new RegistryView<>(BuiltInRegistries.SOUND_EVENT);
    public static final RegistryView<EntityType<?>> ENTITY_TYPES = new RegistryView<>(BuiltInRegistries.ENTITY_TYPE);
    public static final RegistryView<Block> BLOCKS = new RegistryView<>(BuiltInRegistries.BLOCK);

    private ForgeRegistries() {
    }
}
