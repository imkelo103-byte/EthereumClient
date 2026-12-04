package net.ethereum.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class Hud {
    public static void render(GuiGraphics g, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui || mc.getDebugOverlay().showDebugScreen()) return;

        if (Modules.HUD.isEnabled()) {
            line(g, mc, "ETHEREUM", 4, 4, Theme.GOLD);
            line(g, mc, "FPS " + mc.getFps(), 4, 17, Theme.GRAY);
            line(g, mc, String.format("XYZ %.0f %.0f %.0f", mc.player.getX(), mc.player.getY(), mc.player.getZ()), 4, 30, Theme.GRAY);
        }

        if (Modules.MODULE_LIST.isEnabled()) {
            int y = 4;
            for (Module m : Modules.ALL) {
                if (!m.isEnabled()) continue;
                line(g, mc, m.name, g.guiWidth() - mc.font.width(m.name) - 8, y, Theme.GOLD);
                y += 13;
            }
        }

        if (Modules.KEYSTROKES.isEnabled()) {
            int y = g.guiHeight() - 70;
            key(g, mc, mc.options.keyUp, "W", 28, y, 22);
            key(g, mc, mc.options.keyLeft, "A", 4, y + 24, 22);
            key(g, mc, mc.options.keyDown, "S", 28, y + 24, 22);
            key(g, mc, mc.options.keyRight, "D", 52, y + 24, 22);
            key(g, mc, mc.options.keyJump, "SPACE", 4, y + 48, 70);
        }
    }

    private static void line(GuiGraphics g, Minecraft mc, String text, int x, int y, int color) {
        g.fill(x - 2, y - 2, x + mc.font.width(text) + 4, y + 10, Theme.HUD_BG);
        g.drawString(mc.font, text, x + 1, y, color, true);
    }

    private static void key(GuiGraphics g, Minecraft mc, KeyMapping key, String label, int x, int y, int width) {
        boolean down = key.isDown();
        g.fill(x, y, x + width, y + 22, down ? Theme.GOLD : Theme.HUD_BG);
        g.drawString(mc.font, label, x + (width - mc.font.width(label)) / 2, y + 7, down ? Theme.BLACK : Theme.GRAY, false);
    }

    private Hud() {}
}
