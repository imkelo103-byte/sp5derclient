package com.sp5der.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderPipelines;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ClickGuiScreen extends Screen {
    private static final int ACCENT = 0xFFE9434B;
    private static final List<String> CATEGORIES = List.of("Combat", "Render", "World", "Finders", "Cosmetics", "Client");
    private static final Map<String, List<String>> MODULES = Map.of(
            "Combat", List.of("Aim Assist", "Anchor", "Auto Crystal", "Auto Totem", "Click TP", "Elytra"),
            "Render", List.of("HUD", "Coordinates", "Armor Status", "Fullbright"),
            "World", List.of("Waypoints", "Timer", "Weather"),
            "Finders", List.of("Container Finder", "Item Finder"),
            "Cosmetics", List.of("Cape", "Particles"),
            "Client", List.of("Notifications", "Menu Blur", "Watermark"));
    private final Map<String, Boolean> enabled = new LinkedHashMap<>();
    private String category = "Combat", search = "";
    private boolean searchFocused;
    private int scroll, panelX, panelY, panelW, panelH, sideW, contentX, contentW;

    public ClickGuiScreen() { super(Text.literal("Sp5der Click GUI")); }

    @Override
    public void render(DrawContext g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        panelW = Math.min(940, width - 36); panelH = Math.min(570, height - 32);
        panelX = (width - panelW) / 2; panelY = (height - panelH) / 2;
        sideW = Math.max(142, Math.min(176, panelW / 5));
        contentX = panelX + sideW + 20; contentW = panelW - sideW - 40;
        g.fill(0, 0, width, height, 0x6606080C);
        int logoW = Math.min(width / 2, 620), logoH = logoW * 887 / 1774;
        g.drawTexture(RenderPipelines.GUI_TEXTURED, Sp5derClient.WATERMARK, width - logoW - 18, height - logoH - 10,
                0, 0, logoW, logoH, 1774, 887);
        g.fill(panelX, panelY, panelX + panelW, panelY + panelH, 0xB8101218);
        outline(g, panelX, panelY, panelW, panelH, 0x40FFFFFF);
        g.fill(panelX, panelY, panelX + sideW, panelY + panelH, 0xE90D0F14);
        g.fill(panelX + sideW, panelY, panelX + sideW + 1, panelY + panelH, 0x22FFFFFF);
        text(g, "SP5DER", panelX + 18, panelY + 18, 0xFFFFFFFF);
        text(g, "CLIENT  /  DONUT SMP", panelX + 18, panelY + 34, 0xFF8D929B);
        g.fill(panelX + 16, panelY + 56, panelX + sideW - 16, panelY + 57, 0x24FFFFFF);
        int cy = panelY + 68;
        for (String name : CATEGORIES) {
            boolean active = category.equals(name);
            if (active) g.fill(panelX + 8, cy, panelX + sideW - 8, cy + 27, 0x36E9434B);
            g.fill(panelX + 8, cy, panelX + 10, cy + 27, active ? ACCENT : 0x00000000);
            text(g, name, panelX + 18, cy + 8, active ? 0xFFFFFFFF : 0xFFB6BBC4);
            text(g, String.format("%02d", MODULES.get(name).size()), panelX + sideW - 30, cy + 8, 0xFF747A85);
            cy += 34;
        }
        text(g, "RIGHT SHIFT  ·  MENU", panelX + 18, panelY + panelH - 28, 0xFF818792);
        g.fill(contentX, panelY + 12, contentX + contentW - 116, panelY + 42, 0xFF191C23);
        outline(g, contentX, panelY + 12, contentW - 116, 30, 0x28FFFFFF);
        text(g, search.isEmpty() ? "Search modules..." : search, contentX + 11, panelY + 22, 0xFFE8EAF0);
        text(g, category, contentX, panelY + 57, 0xFFF2F3F6);
        text(g, "CLIENT SETTINGS  ·  VISUAL PREVIEW", contentX, panelY + 72, 0xFF888E98);
        List<String> cards = visibleCards();
        int gap = 12, cardW = (contentW - gap) / 2, cardH = 62;
        for (int i = 0; i < cards.size(); i++) {
            String name = cards.get(i); int col = i % 2, row = i / 2;
            int x = contentX + col * (cardW + gap), y = panelY + 94 - scroll + row * (cardH + 10);
            if (y + cardH < panelY + 86 || y > panelY + panelH - 10) continue;
            g.fill(x, y, x + cardW, y + cardH, 0xC4181B22); outline(g, x, y, cardW, cardH, 0x22FFFFFF);
            text(g, name, x + 12, y + 12, 0xFFE7E9EE);
            text(g, "Preview settings  ·  " + name, x + 12, y + 30, 0xFF8A909A);
            int sx = x + cardW - 36, sy = y + 22; boolean on = enabled.getOrDefault(name, false);
            g.fill(sx, sy, sx + 25, sy + 14, on ? ACCENT : 0xFF343943);
            g.fill(sx + (on ? 13 : 2), sy + 2, sx + (on ? 23 : 12), sy + 12, 0xFFF4F5F7);
        }
        text(g, "UI DEMO  ·  MODULES ARE PLACEHOLDERS", contentX, panelY + panelH - 20, 0xFF777D87);
    }

    private List<String> visibleCards() { return MODULES.get(category).stream().filter(n -> search.isEmpty() || n.toLowerCase().contains(search.toLowerCase())).toList(); }
    private void text(DrawContext g, String value, int x, int y, int color) { g.drawTextWithShadow(textRenderer, value, x, y, color); }
    private void outline(DrawContext g, int x, int y, int w, int h, int color) {
        g.fill(x, y, x + w, y + 1, color); g.fill(x, y + h - 1, x + w, y + h, color);
        g.fill(x, y, x + 1, y + h, color); g.fill(x + w - 1, y, x + w, y + h, color);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        if (button != 0) return super.mouseClicked(mx, my, button);
        int cy = panelY + 68;
        for (String name : CATEGORIES) {
            if (mx >= panelX + 8 && mx <= panelX + sideW - 8 && my >= cy && my <= cy + 27) { category = name; scroll = 0; return true; }
            cy += 34;
        }
        searchFocused = mx >= contentX && mx <= contentX + contentW - 116 && my >= panelY + 12 && my <= panelY + 42;
        int gap = 12, cardW = (contentW - gap) / 2, cardH = 62; List<String> cards = visibleCards();
        for (int i = 0; i < cards.size(); i++) {
            int col = i % 2, row = i / 2, x = contentX + col * (cardW + gap), y = panelY + 94 - scroll + row * (cardH + 10);
            if (mx >= x && mx <= x + cardW && my >= y && my <= y + cardH) { String n = cards.get(i); enabled.put(n, !enabled.getOrDefault(n, false)); return true; }
        }
        return true;
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double horizontal, double vertical) { scroll = Math.max(0, Math.min(240, scroll - (int) (vertical * 24))); return true; }
    @Override
    public boolean charTyped(char c, int modifiers) { if (searchFocused && !Character.isISOControl(c) && search.length() < 32) { search += c; return true; } return super.charTyped(c, modifiers); }
    @Override
    public boolean keyPressed(int key, int scan, int modifiers) {
        if (searchFocused && key == GLFW.GLFW_KEY_BACKSPACE && !search.isEmpty()) { search = search.substring(0, search.length() - 1); return true; }
        if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_RIGHT_SHIFT) { close(); return true; }
        return super.keyPressed(key, scan, modifiers);
    }
    @Override
    public void close() { client.setScreen(null); }
    @Override
    public boolean shouldPause() { return false; }
}
