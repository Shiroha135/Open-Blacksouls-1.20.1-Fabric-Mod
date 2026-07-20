package com.BlackSouls.BlackSoulsMod.fabric.event.client;

import com.BlackSouls.BlackSoulsMod.fabric.event.Event;
import net.minecraft.client.gui.GuiGraphics;

public class RenderGuiOverlayEvent extends Event {
    private final GuiGraphics guiGraphics;
    private final Overlay overlay;

    public RenderGuiOverlayEvent(GuiGraphics guiGraphics, Overlay overlay) {
        this.guiGraphics = guiGraphics;
        this.overlay = overlay;
    }

    public GuiGraphics getGuiGraphics() {
        return guiGraphics;
    }

    public Overlay getOverlay() {
        return overlay;
    }

    public static class Pre extends RenderGuiOverlayEvent {
        public Pre(GuiGraphics guiGraphics, Overlay overlay) {
            super(guiGraphics, overlay);
        }
    }

    public static class Post extends RenderGuiOverlayEvent {
        public Post(GuiGraphics guiGraphics, Overlay overlay) {
            super(guiGraphics, overlay);
        }
    }
}
