package com.BlackSouls.BlackSoulsMod.fabric.network;

import net.minecraft.server.level.ServerPlayer;

import java.util.concurrent.Executor;

public final class NetworkEvent {
    private NetworkEvent() {
    }

    public static final class Context {
        private final ServerPlayer sender;
        private final NetworkDirection direction;
        private final Executor executor;

        Context(ServerPlayer sender, NetworkDirection direction, Executor executor) {
            this.sender = sender;
            this.direction = direction;
            this.executor = executor;
        }

        public ServerPlayer getSender() {
            return this.sender;
        }

        public NetworkDirection getDirection() {
            return this.direction;
        }

        public void enqueueWork(Runnable task) {
            this.executor.execute(task);
        }

        public void setPacketHandled(boolean handled) {
        }
    }
}
