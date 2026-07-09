package me.shifttap.client;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class KeyBindings {

    public static KeyBinding TOGGLE;

    public static void register() {
        TOGGLE = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.shifttap.toggle",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_V,
                        "category.shifttap"
                )
        );
    }
}