package com.BlackSouls.BlackSoulsMod.fabric.event.level;

import com.BlackSouls.BlackSoulsMod.fabric.event.Event;
import net.minecraft.world.level.LevelAccessor;

public class LevelEvent extends Event {
    private final LevelAccessor level;

    public LevelEvent(LevelAccessor level) {
        this.level = level;
    }

    public LevelAccessor getLevel() {
        return level;
    }

    public static class Unload extends LevelEvent {
        public Unload(LevelAccessor level) {
            super(level);
        }
    }
}
