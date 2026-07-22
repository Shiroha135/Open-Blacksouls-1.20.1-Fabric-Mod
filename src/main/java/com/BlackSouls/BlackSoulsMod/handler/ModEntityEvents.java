package com.BlackSouls.BlackSoulsMod.handler;

import com.BlackSouls.BlackSoulsMod.BlackSouls;
import com.BlackSouls.BlackSoulsMod.entity.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
public class ModEntityEvents {
    public static void register() {
        FabricDefaultAttributeRegistry.register(BSEntityRegistry.NODEN.get(), EntityNoden.createAttributes());
        FabricDefaultAttributeRegistry.register(BSEntityRegistry.HAIL_CAESAR.get(), EntityHailCaesar.createAttributes());
        FabricDefaultAttributeRegistry.register(BSEntityRegistry.HELL_PRINCE.get(), EntityHellPrince.createAttributes());
        FabricDefaultAttributeRegistry.register(BSEntityRegistry.TEST_DUMMY.get(), EntityTestDummy.createAttributes());
        FabricDefaultAttributeRegistry.register(BSEntityRegistry.MEAT_WALL.get(), EntityMeatWall.createAttributes());
    }
}
