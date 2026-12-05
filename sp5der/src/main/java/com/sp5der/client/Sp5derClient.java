package com.sp5der.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class Sp5derClient implements ClientModInitializer {
    public static final Identifier WATERMARK = Identifier.of("sp5der", "textures/gui/watermark.png");

    @Override
    public void onInitializeClient() {
        var category = KeyBinding.Category.create(Identifier.of("sp5der", "controls"));
        var openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.sp5der.open_gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, category));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.wasPressed()) if (client.currentScreen == null) client.setScreen(new ClickGuiScreen());
        });
    }
}
