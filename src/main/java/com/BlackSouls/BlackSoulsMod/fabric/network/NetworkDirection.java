package com.BlackSouls.BlackSoulsMod.fabric.network;

public enum NetworkDirection {
    PLAY_TO_CLIENT(Side.CLIENT),
    PLAY_TO_SERVER(Side.SERVER);

    private final Side receptionSide;

    NetworkDirection(Side receptionSide) {
        this.receptionSide = receptionSide;
    }

    public Side getReceptionSide() {
        return this.receptionSide;
    }

    public enum Side {
        CLIENT,
        SERVER;

        public boolean isClient() {
            return this == CLIENT;
        }

        public boolean isServer() {
            return this == SERVER;
        }
    }
}
