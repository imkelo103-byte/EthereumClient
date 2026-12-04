package net.ethereum.client;

import java.net.URI;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import org.lwjgl.glfw.GLFW;

public class MenuScreen extends Screen {
    private static final String DISCORD = "https://discord.gg/H2SM3zgYj";
    private static final int W = 200;
    private static final int ROW = 22;

    public MenuScreen() {
        super(Component.literal("Ethereum Client"));
    }

    private int left() { return (width - W) / 2; }
    private int panelHeight() { return 30 + (Modules.ALL.size() + 1) * ROW + 6; }
    private int top() { return (height - panelHeight()) / 2; }
    private int rowY(int i) { return top() + 30 + i * ROW; }

    private boolean over(double mx, double my, int i) {
        return mx >= left() + 6 && mx < left() + W - 6 && my >= rowY(i) && my < rowY(i) + ROW - 2;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        int x = left(), y = top();
        g.fill(x, y, x + W, y + panelHeight(), Theme.BLACK);
        g.fill(x, y, x + W, y + 2, Theme.GOLD);
        g.drawCenteredString(font, "ETHEREUM CLIENT", width / 2, y + 12, Theme.GOLD);

        for (int i = 0; i < Modules.ALL.size(); i++) {
            Module m = Modules.ALL.get(i);
            row(g, i, mouseX, mouseY);
            g.drawString(font, m.name, x + 14, rowY(i) + 6, m.isEnabled() ? Theme.GOLD : Theme.GRAY, false);
            String state = m.isEnabled() ? "ON" : "OFF";
            g.drawString(font, state, x + W - 14 - font.width(state), rowY(i) + 6, m.isEnabled() ? Theme.GOLD : Theme.GRAY, false);
        }

        int d = Modules.ALL.size();
        row(g, d, mouseX, mouseY);
        g.drawCenteredString(font, "Join our Discord", width / 2, rowY(d) + 6, Theme.GOLD);
    }

    private void row(GuiGraphics g, int i, int mouseX, int mouseY) {
        g.fill(left() + 6, rowY(i), left() + W - 6, rowY(i) + ROW - 2, over(mouseX, mouseY, i) ? Theme.HOVER : Theme.PANEL);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            for (int i = 0; i < Modules.ALL.size(); i++) {
                if (over(event.x(), event.y(), i)) {
                    Module m = Modules.ALL.get(i);
                    m.setEnabled(!m.isEnabled());
                    Config.save();
                    return true;
                }
            }
            if (over(event.x(), event.y(), Modules.ALL.size())) {
                Util.getPlatform().openUri(URI.create(DISCORD));
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (event.key() == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            onClose();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
