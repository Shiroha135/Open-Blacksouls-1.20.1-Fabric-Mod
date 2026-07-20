package com.BlackSouls.BlackSoulsMod.fabric.event.server;

import net.minecraft.server.MinecraftServer;

public record ServerAboutToStartEvent(MinecraftServer server) {
    public MinecraftServer getServer() {
        return server;
    }
}
