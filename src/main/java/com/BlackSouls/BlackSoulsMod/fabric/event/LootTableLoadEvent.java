package com.BlackSouls.BlackSoulsMod.fabric.event;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;

public class LootTableLoadEvent extends Event {
    private final ResourceLocation name;
    private final Table table;

    public LootTableLoadEvent(ResourceLocation name, LootTable.Builder builder) {
        this.name = name;
        this.table = new Table(builder);
    }

    public ResourceLocation getName() {
        return name;
    }

    public Table getTable() {
        return table;
    }

    public static final class Table {
        private final LootTable.Builder builder;

        private Table(LootTable.Builder builder) {
            this.builder = builder;
        }

        public void addPool(LootPool.Builder pool) {
            builder.withPool(pool);
        }
    }
}
