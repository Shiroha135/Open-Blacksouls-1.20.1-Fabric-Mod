package com.BlackSouls.BlackSoulsMod.fabric.env;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;

import java.util.function.Supplier;

public final class DistExecutor {
    private DistExecutor() {
    }

    public static void unsafeRunWhenOn(Dist dist, Supplier<Runnable> task) {
        boolean client = FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT;
        if ((dist == Dist.CLIENT) == client) {
            task.get().run();
        }
    }
}
