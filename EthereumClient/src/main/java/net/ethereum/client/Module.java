package net.ethereum.client;

import net.minecraft.client.Minecraft;

public class Module {
    public final String name;
    private boolean enabled;

    public Module(String name, boolean enabledByDefault) {
        this.name = name;
        this.enabled = enabledByDefault;
    }

    public boolean isEnabled() { return enabled; }

    public void setEnabled(boolean value) {
        if (enabled == value) return;
        enabled = value;
        if (!value) onDisable(Minecraft.getInstance());
    }

    public void onTick(Minecraft mc) {}

    public void onDisable(Minecraft mc) {}
}
