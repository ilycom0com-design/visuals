package com.example.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.options.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class VisualsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModConfig.load();
        KeyBinding open = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Открыть меню Visuals", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "Visuals"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (open.wasPressed()) client.openScreen(new ConfigScreen());
        });
    }
}
