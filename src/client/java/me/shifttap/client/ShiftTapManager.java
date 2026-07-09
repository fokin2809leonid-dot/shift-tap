package me.shifttap.client;

import net.minecraft.client.MinecraftClient;

public class ShiftTapManager {

    private static int shiftTicks = 0;

    public static void tick(MinecraftClient client) {

        if (!ToggleManager.isEnabled()) {
            return;
        }

        if (client.player == null || client.options == null) {
            return;
        }

        // Если Shift был "зажат" модом
        if (shiftTicks > 0) {
            client.options.sneakKey.setPressed(true);
            shiftTicks--;
        } else {
            client.options.sneakKey.setPressed(false);
        }
    }

    public static void pressShift(int ticks) {
        shiftTicks = ticks;
    }

}