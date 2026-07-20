package com.BlackSouls.BlackSoulsMod.fabric.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public final class DeferredRegister<T> {
    private final Registry<T> registry;
    private final String namespace;
    private final List<RegistryObject<? extends T>> entries = new ArrayList<>();

    private DeferredRegister(Registry<T> registry, String namespace) {
        this.registry = registry;
        this.namespace = namespace;
    }

    public static <T> DeferredRegister<T> create(RegistryView<T> registry, String namespace) {
        return new DeferredRegister<>(registry.registry(), namespace);
    }

    @SuppressWarnings("unchecked")
    public static <T> DeferredRegister<T> create(ResourceKey<? extends Registry<T>> registryKey, String namespace) {
        Registry<T> registry = (Registry<T>) BuiltInRegistries.REGISTRY.get(registryKey.location());
        if (registry == null) {
            throw new IllegalArgumentException("Unknown registry: " + registryKey.location());
        }
        return new DeferredRegister<>(registry, namespace);
    }

    public <I extends T> RegistryObject<I> register(String name, Supplier<? extends I> factory) {
        RegistryObject<I> entry = new RegistryObject<>(new ResourceLocation(this.namespace, name), factory);
        this.entries.add(entry);
        return entry;
    }

    public void registerAll() {
        for (RegistryObject<? extends T> entry : this.entries) {
            registerEntry(entry);
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private void registerEntry(RegistryObject<? extends T> entry) {
        ((RegistryObject) entry).register(this.registry);
    }
}
