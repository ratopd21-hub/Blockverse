package com.secompany.opense;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class OpenSEScreen extends Screen {
    private static final int BLUE = 0xFF279BFF;
    private static final int PANEL = 0xF0101726;

    public OpenSEScreen() {
        super(Component.literal("OpenSE Client"));
    }

    @Override
    protected void init() {
        int buttonWidth = Math.min(260, this.width - 32);
        int left = (this.width - buttonWidth) / 2;
        int top = this.height / 2 - 72;

        addRenderableWidget(Button.builder(toggleText("HUD", OpenSEConfig.hudEnabled), button -> {
            OpenSEConfig.hudEnabled = !OpenSEConfig.hudEnabled;
            OpenSEConfig.save();
            button.setMessage(toggleText("HUD", OpenSEConfig.hudEnabled));
        }).bounds(left, top + 32, buttonWidth, 22).build());

        addRenderableWidget(Button.builder(toggleText("FPS counter", OpenSEConfig.fpsEnabled), button -> {
            OpenSEConfig.fpsEnabled = !OpenSEConfig.fpsEnabled;
            OpenSEConfig.save();
            button.setMessage(toggleText("FPS counter", OpenSEConfig.fpsEnabled));
        }).bounds(left, top + 59, buttonWidth, 22).build());

        addRenderableWidget(Button.builder(toggleText("Coordinates", OpenSEConfig.coordinatesEnabled), button -> {
            OpenSEConfig.coordinatesEnabled = !OpenSEConfig.coordinatesEnabled;
            OpenSEConfig.save();
            button.setMessage(toggleText("Coordinates", OpenSEConfig.coordinatesEnabled));
        }).bounds(left, top + 86, buttonWidth, 22).build());

        addRenderableWidget(Button.builder(Component.literal("CLOSE"), button -> onClose())
                .bounds(left, top + 119, buttonWidth, 22).build());
    }

    private static Component toggleText(String name, boolean enabled) {
        return Component.literal(name + "  •  " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);

        int panelWidth = Math.min(292, this.width - 16);
        int left = (this.width - panelWidth) / 2;
        int top = this.height / 2 - 96;

        graphics.fill(left, top, left + panelWidth, top + 198, PANEL);
        graphics.fill(left, top, left + panelWidth, top + 3, BLUE);
        graphics.drawCenteredString(font, "OpenSE", this.width / 2, top + 12, 0xFFFFFFFF);
        graphics.drawCenteredString(font, "CLIENT SETTINGS", this.width / 2, top + 26, 0xFF79BEFF);

        super.render(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(font, "Right Shift  •  Open menu", this.width / 2, top + 177, 0xFF9AAFC8);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
