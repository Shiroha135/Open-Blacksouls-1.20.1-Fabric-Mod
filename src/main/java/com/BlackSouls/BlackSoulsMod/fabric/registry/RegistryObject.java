package com.BlackSouls.BlackSoulsMod.fabric.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

import java.util.Objects;
import java.util.function.Supplier;

public final class RegistryObject<T> implements Supplier<T> {
    private final ResourceLocation id;
    private final Supplier<? extends T> factory;
    private T value;

    RegistryObject(ResourceLocation id, Supplier<? extends T> factory) {
        this.id = id;
        this.factory = factory;
    }

    void register(Registry<? super T> registry) {
        if (this.value == null) {
            this.value = Registry.register(registry, this.id, this.factory.get());
        }
    }

    @Override
    public T get() {
        return Objects.requireNonNull(this.value, "Registry entry accessed before registration: " + this.id);
    }

    public ResourceLocation getId() {
        return this.id;
    }

    public boolean isPresent() {
        return this.value != null;
    }

    public void ifPresent(java.util.function.Consumer<? super T> consumer) {
        if (this.value != null) {
            consumer.accept(this.value);
        }
    }
}
