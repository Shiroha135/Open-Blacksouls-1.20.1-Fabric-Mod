package com.BlackSouls.BlackSoulsMod.fabric.event;

import net.minecraft.world.entity.player.Player;

public final class TickEvent {
    private TickEvent() {
    }

    public enum Phase {
        START,
        END
    }

    public enum Side {
        CLIENT,
        SERVER;

        public boolean isServer() {
            return this == SERVER;
        }
    }

    public static final class ClientTickEvent {
        public final Phase phase;

        public ClientTickEvent(Phase phase) {
            this.phase = phase;
        }
    }

    public static final class RenderTickEvent {
        public final Phase phase;

        public RenderTickEvent(Phase phase) {
            this.phase = phase;
        }
    }

    public static final class PlayerTickEvent {
        public final Phase phase;
        public final Side side;
        public final Player player;

        public PlayerTickEvent(Phase phase, Side side, Player player) {
            this.phase = phase;
            this.side = side;
            this.player = player;
        }
    }
}
