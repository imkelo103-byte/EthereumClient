package net.ethereum.client;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public final class Modules {
    public static final Module HUD = new Module("Info HUD", true);
    public static final Module MODULE_LIST = new Module("Module List", true);
    public static final Module KEYSTROKES = new Module("Keystrokes", true);

    public static final Module SPRINT = new Module("Auto Sprint", false) {
        @Override public void onTick(Minecraft mc) {
            mc.options.keySprint.setDown(true);
        }
        @Override public void onDisable(Minecraft mc) {
            mc.options.keySprint.setDown(false);
        }
    };

    // Client-side night vision. Leaves a real potion effect alone.
    public static final Module FULLBRIGHT = new Module("Fullbright", false) {
        private MobEffectInstance ours;

        @Override public void onTick(Minecraft mc) {
            if (mc.player == null || mc.player.hasEffect(MobEffects.NIGHT_VISION)) return;
            ours = new MobEffectInstance(MobEffects.NIGHT_VISION, MobEffectInstance.INFINITE_DURATION, 0, false, false, false);
            mc.player.addEffect(ours);
        }
        @Override public void onDisable(Minecraft mc) {
            if (mc.player != null && ours != null && mc.player.getEffect(MobEffects.NIGHT_VISION) == ours) {
                mc.player.removeEffect(MobEffects.NIGHT_VISION);
            }
            ours = null;
        }
    };

    public static final List<Module> ALL = List.of(HUD, MODULE_LIST, KEYSTROKES, SPRINT, FULLBRIGHT);

    private Modules() {}
}
