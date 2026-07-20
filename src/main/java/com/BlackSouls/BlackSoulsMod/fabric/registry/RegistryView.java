package com.BlackSouls.BlackSoulsMod.fabric.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

import java.util.Set;

public final class RegistryView<T> {
    private final Registry<T> registry;

    RegistryView(Registry<T> registry) {
        this.registry = registry;
    }

    Registry<T> registry() {
        return this.registry;
    }

    public ResourceLocation getKey(T value) {
        return this.registry.getKey(value);
    }

    public T getValue(ResourceLocation id) {
        return this.registry.get(id);
    }

    public Set<ResourceLocation> getKeys() {
        return this.registry.keySet();
    }
}
