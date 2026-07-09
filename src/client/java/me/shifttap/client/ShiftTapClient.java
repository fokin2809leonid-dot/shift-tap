package me.shifttap.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.text.Text;

public class ShiftTapClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {

		// Регистрируем бинд
		KeyBindings.register();

		// Регистрируем HUD
		HudRenderer.register();

		// Обработка нажатия бинда
		ClientTickEvents.END_CLIENT_TICK.register(client -> {

			while (KeyBindings.TOGGLE.wasPressed()) {

				ToggleManager.toggle();

				if (client.player != null) {
					client.player.sendMessage(
							Text.literal(
									ToggleManager.isEnabled()
											? "§aShiftTap ВКЛ"
											: "§cShiftTap ВЫКЛ"
							),
							true
					);
				}
			}

			// Обновление логики ShiftTap каждый тик
			ShiftTapManager.tick(client);

		});
	}
}