package dev.enka.visuals.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class EnkaVisualsClient implements ClientModInitializer {
    public static final String MOD_ID = "enka_visuals";
    private static boolean previousShift;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getWindow() == null) return;
            boolean shift = GLFW.glfwGetKey(client.getWindow().handle(), GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
            if (shift && !previousShift && client.screen == null) client.setScreen(new EnkaScreen());
            previousShift = shift;
        });

        HudElementRegistry.attachElementAfter(VanillaHudElements.CROSSHAIR,
                Identifier.fromNamespaceAndPath(MOD_ID, "visuals"), EnkaVisualsClient::renderVisuals);
    }

    private static void renderVisuals(GuiGraphics graphics, net.minecraft.client.DeltaTracker tickCounter) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.options.hideGui) return;
        int width = client.getWindow().getGuiScaledWidth();
        int height = client.getWindow().getGuiScaledHeight();

        if (EnkaScreen.customCrosshair) {
            int x = width / 2, y = height / 2;
            int cream = 0xFFF1E7D7;
            int burgundy = 0xFF702F3B;
            graphics.fill(x - 1, y - 7, x + 2, y - 3, burgundy);
            graphics.fill(x - 1, y + 3, x + 2, y + 7, burgundy);
            graphics.fill(x - 7, y - 1, x - 3, y + 2, burgundy);
            graphics.fill(x + 3, y - 1, x + 7, y + 2, burgundy);
            graphics.fill(x, y - 6, x + 1, y - 3, cream);
            graphics.fill(x, y + 3, x + 1, y + 6, cream);
            graphics.fill(x - 6, y, x - 3, y + 1, cream);
            graphics.fill(x + 3, y, x + 6, y + 1, cream);
        }

        if (EnkaScreen.statusHud) {
            int x = 14, y = height - 43;
            graphics.fill(x, y, x + 126, y + 31, 0xD9161416);
            graphics.fill(x, y, x + 2, y + 31, 0xFF873C49);
            graphics.drawString(client.font, "ENKA  /  STATUS", x + 9, y + 6, 0xFFF1E7D7, false);
            String hp = String.format(java.util.Locale.ROOT, "HP  %.1f", client.player.getHealth());
            graphics.drawString(client.font, hp, x + 9, y + 18, 0xFFD9C5AB, false);
            int barX = x + 61, barY = y + 22;
            graphics.fill(barX, barY, barX + 54, barY + 3, 0xFF3C3030);
            int healthWidth = Math.max(0, Math.min(54, Math.round(client.player.getHealth() / client.player.getMaxHealth() * 54)));
            graphics.fill(barX, barY, barX + healthWidth, barY + 3, 0xFF9C4E58);
        }

        if (EnkaScreen.potionPanel && !client.player.getActiveEffects().isEmpty()) {
            int panelX = width - 142, panelY = 18;
            graphics.fill(panelX, panelY, width - 14, panelY + 22 + client.player.getActiveEffects().size() * 13, 0xD9161416);
            graphics.fill(panelX, panelY, panelX + 2, panelY + 22 + client.player.getActiveEffects().size() * 13, 0xFF873C49);
            graphics.drawString(client.font, "EFFECTS", panelX + 9, panelY + 7, 0xFFF1E7D7, false);
            int row = 0;
            for (var effect : client.player.getActiveEffects()) {
                String name = Component.translatable(effect.getEffect().value().getDescriptionId()).getString();
                graphics.drawString(client.font, name, panelX + 9, panelY + 22 + row++ * 13, 0xFFD9C5AB, false);
            }
        }
    }
}
