package me.shifttap.client;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class HudRenderer {

    public static void register() {

        HudRenderCallback.EVENT.register((DrawContext context, float tickDelta) -> {

            MinecraftClient client = MinecraftClient.getInstance();

            if (client.player == null) return;

            String text = ToggleManager.isEnabled()
                    ? "§aShiftTap: ВКЛ"
                    : "§cShiftTap: ВЫКЛ";

            int width = client.getWindow().getScaledWidth();

            context.drawCenteredTextWithShadow(
                    client.textRenderer,
                    Text.literal(text),
                    width / 2,
                    client.getWindow().getScaledHeight() - 70,
                    0xFFFFFF
            );
        });
    }
}