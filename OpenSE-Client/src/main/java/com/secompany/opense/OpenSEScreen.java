package com.secompany.opense;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class OpenSEScreen extends Screen {
    private static final int BLUE = 0xFF279BFF;
    private static final int PANEL = 0xF0091424;

    public OpenSEScreen() {
        super(Component.literal("OpenSE Client"));
    }

    @Override
    protected void init() {
        int buttonWidth = Math.max(120, Math.min(250, this.width - 28));
        int left = (this.width - buttonWidth) / 2;
        int buttonHeight = 20;
        int gap = 6;
        int blockHeight = buttonHeight * 4 + gap * 3;
        int top = Math.max(34, (this.height - blockHeight) / 2 + 8);

        addRenderableWidget(Button.builder(toggleText("HUD", OpenSEConfig.hudEnabled), button -> {
            OpenSEConfig.hudEnabled = !OpenSEConfig.hudEnabled;
            OpenSEConfig.save();
            button.setMessage(toggleText("HUD", OpenSEConfig.hudEnabled));
        }).bounds(left, top, buttonWidth, buttonHeight).build());

        addRenderableWidget(Button.builder(toggleText("FPS", OpenSEConfig.fpsEnabled), button -> {
            OpenSEConfig.fpsEnabled = !OpenSEConfig.fpsEnabled;
            OpenSEConfig.save();
            button.setMessage(toggleText("FPS", OpenSEConfig.fpsEnabled));
        }).bounds(left, top + buttonHeight + gap, buttonWidth, buttonHeight).build());

        addRenderableWidget(Button.builder(toggleText("Coordinates", OpenSEConfig.coordinatesEnabled), button -> {
            OpenSEConfig.coordinatesEnabled = !OpenSEConfig.coordinatesEnabled;
            OpenSEConfig.save();
            button.setMessage(toggleText("Coordinates", OpenSEConfig.coordinatesEnabled));
        }).bounds(left, top + (buttonHeight + gap) * 2, buttonWidth, buttonHeight).build());

        addRenderableWidget(Button.builder(Component.literal("CLOSE"), button -> onClose())
                .bounds(left, top + (buttonHeight + gap) * 3, buttonWidth, buttonHeight).build());
    }

    private static Component toggleText(String name, boolean enabled) {
        return Component.literal(name + "  •  " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        // Flat background: no screen blur or animated background effects.
        graphics.fill(0, 0, this.width, this.height, 0xE6000712);

        int panelWidth = Math.min(278, this.width - 12);
        int panelHeight = 174;
        int left = (this.width - panelWidth) / 2;
        int top = Math.max(4, (this.height - panelHeight) / 2);

        graphics.fill(left, top, left + panelWidth, top + panelHeight, PANEL);
        graphics.fill(left, top, left + panelWidth, top + 3, BLUE);
        graphics.drawCenteredString(font, "OpenSE", this.width / 2, top + 12, 0xFFFFFFFF);
        graphics.drawCenteredString(font, "LOW-LOAD CLIENT", this.width / 2, top + 27, 0xFF79BEFF);

        super.render(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(font, "Right Shift • Open menu", this.width / 2, top + panelHeight - 17, 0xFF9AAFC8);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
