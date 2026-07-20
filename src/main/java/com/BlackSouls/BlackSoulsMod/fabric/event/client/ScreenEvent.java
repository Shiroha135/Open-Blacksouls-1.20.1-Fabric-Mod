package com.BlackSouls.BlackSoulsMod.fabric.event.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;

public final class ScreenEvent {
    private ScreenEvent() {
    }

    public static class Opening {
        private final Screen currentScreen;
        private Screen newScreen;

        public Opening(Screen currentScreen, Screen newScreen) {
            this.currentScreen = currentScreen;
            this.newScreen = newScreen;
        }

        public Screen getCurrentScreen() {
            return currentScreen;
        }

        public Screen getNewScreen() {
            return newScreen;
        }

        public Screen getScreen() {
            return newScreen;
        }

        public void setNewScreen(Screen newScreen) {
            this.newScreen = newScreen;
        }
    }

    public static final class Render {
        private Render() {
        }

        public static class Post {
            private final Screen screen;
            private final GuiGraphics guiGraphics;

            public Post(Screen screen, GuiGraphics guiGraphics) {
                this.screen = screen;
                this.guiGraphics = guiGraphics;
            }

            public Screen getScreen() {
                return screen;
            }

            public GuiGraphics getGuiGraphics() {
                return guiGraphics;
            }
        }
    }
}
