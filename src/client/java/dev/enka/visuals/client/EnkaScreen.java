package dev.enka.visuals.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class EnkaScreen extends Screen {
    public static boolean customCrosshair = true;
    public static boolean statusHud = true;
    public static boolean potionPanel = true;
    private static final String[] TABS = {"VISUALS", "HUD", "CLIENT"};
    private static final int INK = 0xFF171416;
    private static final int CARD = 0xFF211C1E;
    private static final int CARD_HOVER = 0xFF2A2225;
    private static final int WINE = 0xFF873C49;
    private static final int CREAM = 0xFFF1E7D7;
    private static final int SAND = 0xFFD9C5AB;
    private int tab;
    private int panelX, panelY, panelW, panelH;

    public EnkaScreen() { super(Component.literal("Enka Visuals")); }

    @Override
    protected void init() {
        panelW = Math.min(650, width - 32);
        panelH = Math.min(390, height - 32);
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        // The in-game screen stack may already blur the world this frame.
        // Keep our own dim layer and avoid requesting a second blur.
        g.fill(0, 0, width, height, 0x990A090A);
        g.fill(panelX, panelY, panelX + panelW, panelY + panelH, INK);
        g.fill(panelX, panelY, panelX + panelW, panelY + 2, WINE);
        g.fill(panelX + 1, panelY + 1, panelX + panelW - 1, panelY + panelH - 1, 0xFF171416);

        g.drawString(font, "ENKA", panelX + 22, panelY + 20, CREAM, false);
        g.drawString(font, "VISUALS", panelX + 59, panelY + 20, WINE, false);
        g.drawString(font, "CLIENT SIDE  /  1.21.11", panelX + panelW - 145, panelY + 21, 0xFF8B7F78, false);
        g.fill(panelX + 18, panelY + 43, panelX + panelW - 18, panelY + 44, 0xFF332A2D);

        int tx = panelX + 21;
        for (int i = 0; i < TABS.length; i++) {
            int tw = font.width(TABS[i]) + 22;
            boolean active = tab == i;
            if (active) {
                g.fill(tx - 7, panelY + 54, tx + tw - 10, panelY + 78, 0xFF38262A);
                g.fill(tx - 7, panelY + 54, tx - 5, panelY + 78, WINE);
            }
            g.drawString(font, TABS[i], tx, panelY + 62, active ? CREAM : 0xFF938984, false);
            tx += tw + 8;
        }

        if (tab == 0) drawVisuals(g, mouseX, mouseY);
        else if (tab == 1) drawHud(g, mouseX, mouseY);
        else drawClient(g, mouseX, mouseY);

        g.drawString(font, "RIGHT SHIFT  ·  CLOSE", panelX + 22, panelY + panelH - 20, 0xFF817670, false);
        g.drawString(font, "ENKA VISUALS", panelX + panelW - 102, panelY + panelH - 20, 0xFF817670, false);
        super.render(g, mouseX, mouseY, delta);
    }

    private void drawVisuals(GuiGraphics g, int mx, int my) {
        drawCard(g, mx, my, 0, "Custom Crosshair", "Minimal cream and wine reticle", customCrosshair, 0);
        drawCard(g, mx, my, 1, "Particles", "More options coming soon", false, -1);
        drawCard(g, mx, my, 2, "Hit Color", "More options coming soon", false, -1);
        drawCard(g, mx, my, 3, "Item Overlay", "More options coming soon", false, -1);
    }

    private void drawHud(GuiGraphics g, int mx, int my) {
        drawCard(g, mx, my, 0, "Status HUD", "Health and compact health bar", statusHud, 1);
        drawCard(g, mx, my, 1, "Potion Panel", "Active effects at the screen edge", potionPanel, 2);
        drawCard(g, mx, my, 2, "Keybinds", "More options coming soon", false, -1);
        drawCard(g, mx, my, 3, "Cooldowns", "More options coming soon", false, -1);
    }

    private void drawClient(GuiGraphics g, int mx, int my) {
        drawCard(g, mx, my, 0, "Theme", "Burgundy · sand · warm white", true, -1);
        drawCard(g, mx, my, 1, "Interface Scale", "Comfortable compact layout", true, -1);
        drawCard(g, mx, my, 2, "Open Menu", "Right Shift", true, -1);
    }

    private void drawCard(GuiGraphics g, int mx, int my, int index, String title, String subtitle, boolean enabled, int toggle) {
        int col = index % 2, row = index / 2;
        int gap = 12;
        int cardW = (panelW - 56 - gap) / 2;
        int x = panelX + 22 + col * (cardW + gap);
        int y = panelY + 93 + row * 66;
        boolean hover = mx >= x && mx <= x + cardW && my >= y && my <= y + 54;
        g.fill(x, y, x + cardW, y + 54, hover ? CARD_HOVER : CARD);
        g.fill(x, y, x + 2, y + 54, enabled ? 0xFF70414A : 0xFF393033);
        g.drawString(font, title, x + 12, y + 11, CREAM, false);
        g.drawString(font, subtitle, x + 12, y + 30, 0xFF958982, false);
        int sx = x + cardW - 38, sy = y + 19;
        g.fill(sx, sy, sx + 25, sy + 14, enabled ? WINE : 0xFF484044);
        int knobX = enabled ? sx + 13 : sx + 2;
        g.fill(knobX, sy + 2, knobX + 10, sy + 12, enabled ? CREAM : 0xFFB3A7A0);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent click, boolean doubleClick) {
        double mouseX = click.x();
        double mouseY = click.y();
        if (click.button() == 0) {
            int tx = panelX + 21;
            for (int i = 0; i < TABS.length; i++) {
                int tw = font.width(TABS[i]) + 22;
                if (mouseX >= tx - 7 && mouseX <= tx + tw - 10 && mouseY >= panelY + 54 && mouseY <= panelY + 78) {
                    tab = i;
                    return true;
                }
                tx += tw + 8;
            }
            for (int i = 0; i < 4; i++) {
                int col = i % 2, row = i / 2;
                int cardW = (panelW - 68) / 2;
                int x = panelX + 22 + col * (cardW + 12);
                int y = panelY + 93 + row * 66;
                if (mouseX >= x && mouseX <= x + cardW && mouseY >= y && mouseY <= y + 54) {
                    if (tab == 0 && i == 0) customCrosshair = !customCrosshair;
                    if (tab == 1 && i == 0) statusHud = !statusHud;
                    if (tab == 1 && i == 1) potionPanel = !potionPanel;
                    return true;
                }
            }
        }
        return super.mouseClicked(click, doubleClick);
    }

    @Override public boolean isPauseScreen() { return false; }
}
