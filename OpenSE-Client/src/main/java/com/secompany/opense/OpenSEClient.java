package com.secompany.opense;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class OpenSEClient implements ClientModInitializer {
    public static final String MOD_ID = "opense";
    private static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {
        OpenSEConfig.load();

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.opense.open_menu",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                if (client.screen == null) {
                    client.setScreen(new OpenSEScreen());
                }
            }
        });

        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT,
                Identifier.fromNamespaceAndPath(MOD_ID, "client_hud"),
                (graphics, tickCounter) -> {
                    Minecraft client = Minecraft.getInstance();
                    if (!OpenSEConfig.hudEnabled || client.player == null || client.options.hideGui) {
                        return;
                    }

                    int x = 8;
                    int y = 8;
                    graphics.fill(x - 4, y - 4, x + 164, y + 46, 0xB5101726);
                    graphics.fill(x - 4, y - 4, x - 1, y + 46, 0xFF279BFF);
                    graphics.drawString(client.font, Component.literal("OpenSE CLIENT"), x + 4, y + 1, 0xFF62B7FF, false);

                    int line = y + 15;
                    if (OpenSEConfig.fpsEnabled) {
                        graphics.drawString(client.font, Component.literal("FPS: " + client.getFps()), x + 4, line, 0xFFFFFFFF, false);
                        line += 12;
                    }
                    if (OpenSEConfig.coordinatesEnabled) {
                        String coords = String.format("XYZ: %.1f / %.1f / %.1f",
                                client.player.getX(), client.player.getY(), client.player.getZ());
                        graphics.drawString(client.font, Component.literal(coords), x + 4, line, 0xFFD5E8FF, false);
                    }
                }
        );
    }
}
