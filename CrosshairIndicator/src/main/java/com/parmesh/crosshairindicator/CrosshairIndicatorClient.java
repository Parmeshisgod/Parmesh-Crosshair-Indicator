
package com.parmesh.crosshairindicator;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

/** Client-only crosshair target indicator. */
public final class CrosshairIndicatorClient implements ClientModInitializer {

    private static final int INDICATOR_COLOR = 0xFFFFFFFF;
    private static final int ARM_LENGTH = 3;
    private static final int THICKNESS = 1;
    private static final int GAP_FROM_CENTER = 1;

    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.CROSSHAIR,
                Identifier.fromNamespaceAndPath(
                        "parmesh_crosshair_indicator",
                        "target_brackets"
                ),
                (graphics, deltaTracker) -> renderIndicator(graphics)
        );
    }

    private static void renderIndicator(GuiGraphicsExtractor graphics) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null
                || minecraft.level == null
                || minecraft.crosshairPickEntity == null) {
            return;
        }

        int centerX = graphics.guiWidth() / 2;
        int centerY = graphics.guiHeight() / 2;

        int inner = GAP_FROM_CENTER;
        int outer = GAP_FROM_CENTER + ARM_LENGTH;
        int color = INDICATOR_COLOR;


// Top-left corner
        graphics.fill(RenderPipelines.GUI_INVERT,
                centerX - outer, centerY - outer,
                centerX - inner, centerY - outer + THICKNESS, color);

        graphics.fill(RenderPipelines.GUI_INVERT,
                centerX - outer, centerY - outer + THICKNESS,
                centerX - outer + THICKNESS, centerY - inner, color);

// Top-right corner
        graphics.fill(RenderPipelines.GUI_INVERT,
                centerX + inner, centerY - outer,
                centerX + outer, centerY - outer + THICKNESS, color);

        graphics.fill(RenderPipelines.GUI_INVERT,
                centerX + outer - THICKNESS, centerY - outer + THICKNESS,
                centerX + outer, centerY - inner, color);

// Bottom-left corner
        graphics.fill(RenderPipelines.GUI_INVERT,
                centerX - outer, centerY + outer - THICKNESS,
                centerX - inner, centerY + outer, color);

        graphics.fill(RenderPipelines.GUI_INVERT,
                centerX - outer, centerY + inner,
                centerX - outer + THICKNESS, centerY + outer - THICKNESS, color);

// Bottom-right corner
        graphics.fill(RenderPipelines.GUI_INVERT,
                centerX + inner, centerY + outer - THICKNESS,
                centerX + outer, centerY + outer, color);

        graphics.fill(RenderPipelines.GUI_INVERT,
                centerX + outer - THICKNESS, centerY + inner,
                centerX + outer, centerY + outer - THICKNESS, color);

    }
}
