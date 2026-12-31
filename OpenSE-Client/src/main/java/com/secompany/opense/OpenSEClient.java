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

/**
 * Lightweight client-only HUD. Text is refreshed on ticks rather than rebuilt
 * on every rendered frame, keeping work low on mobile devices.
 */
public final class OpenSEClient implements ClientModInitializer {
    public static final String MOD_ID = "opense";
    private static KeyMapping openMenuKey;

    private static int refreshTicks;
    private static String fpsText = "FPS: --";
    private static String coordinatesText = "XYZ: -- / -- / --";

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

            // Refresh displayed values only twice per second (20 TPS).
            if (++refreshTicks >= 10) {
                refreshTicks = 0;
                if (client.player != null) {
                    fpsText = "FPS: " + client.getFps();
                    if (OpenSEConfig.coordinatesEnabled) {
                        coordinatesText = "XYZ: "
                                + (int) Math.floor(client.player.getX()) + " / "
                                + (int) Math.floor(client.player.getY()) + " / "
                                + (int) Math.floor(client.player.getZ());
                    }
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

                    final int x = 6;
                    final int y = 6;
                    int lines = 1 + (OpenSEConfig.fpsEnabled ? 1 : 0)
                            + (OpenSEConfig.coordinatesEnabled ? 1 : 0);
                    int height = 8 + lines * 11;

                    // A simple opaque panel avoids blur, shadows and extra effects.
                    graphics.fill(x, y, x + 142, y + height, 0xD9000916);
                    graphics.fill(x, y, x + 2, y + height, 0xFF279BFF);
                    graphics.drawString(client.font, Component.literal("OpenSE"), x + 7, y + 5, 0xFF62B7FF, false);

                    int lineY = y + 17;
                    if (OpenSEConfig.fpsEnabled) {
                        graphics.drawString(client.font, Component.literal(fpsText), x + 7, lineY, 0xFFFFFFFF, false);
                        lineY += 11;
                    }
                    if (OpenSEConfig.coordinatesEnabled) {
                        graphics.drawString(client.font, Component.literal(coordinatesText), x + 7, lineY, 0xFFD5E8FF, false);
                    }
                }
        );
    }
}
