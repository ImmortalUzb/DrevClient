package dev.svisuals.gui;

import dev.svisuals.SVisualsClient;
import dev.svisuals.module.ClientModule;
import dev.svisuals.module.ModuleCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public final class ClickGuiScreen extends Screen {
    private static final int W = 456;
    private static final int H = 310;
    private ModuleCategory selected = ModuleCategory.VISUALS;
    private final List<Row> rows = new ArrayList<>();
    private String search = "";

    public ClickGuiScreen() { super(Component.literal("SVisuals")); }

    @Override protected void init() { rebuild(); }

    private void rebuild() {
        rows.clear();
        int y = (height - H) / 2 + 100;
        for (ClientModule module : SVisualsClient.MODULES.in(selected)) {
            if (module.name().toLowerCase().contains(search.toLowerCase())) {
                rows.add(new Row(module, y));
                y += 31;
            }
        }
    }

    @Override public void render(GuiGraphics g, int mx, int my, float delta) {
        renderBackground(g, mx, my, delta);
        int x = (width - W) / 2, y = (height - H) / 2;
        g.fill(0, 0, width, height, 0xA6000000);
        // Layered surfaces create a clean premium card without expensive blur shaders.
        g.fill(x + 3, y + 4, x + W + 3, y + H + 4, 0x55000000);
        g.fill(x, y, x + W, y + H, 0xFF0D1422);
        g.fill(x, y, x + W, y + 3, 0xFF60A5FA);
        g.fill(x + 1, y + 1, x + W - 1, y + 52, 0xFF121D30);
        g.drawString(font, "SVisuals", x + 18, y + 15, 0xFFFFFFFF, false);
        g.drawString(font, "CLIENT  /  1.21.11", x + 18, y + 32, 0xFF8FA3BF, false);
        g.fill(x + W - 112, y + 14, x + W - 16, y + 38, 0xFF1B2B43);
        g.drawCenteredString(font, "SEARCH: " + (search.isEmpty() ? "ALL" : search), x + W - 64, y + 22, 0xFFBBD3F5);

        int tx = x + 16;
        for (ModuleCategory category : ModuleCategory.values()) {
            int tw = 82;
            boolean active = category == selected;
            g.fill(tx, y + 62, tx + tw - 5, y + 86, active ? 0xFF2563EB : 0xFF19263A);
            g.drawCenteredString(font, category.name(), tx + (tw - 5) / 2, y + 70, active ? 0xFFFFFFFF : 0xFF9AABC2);
            tx += tw;
        }

        int listBottom = y + H - 38;
        for (Row row : rows) {
            if (row.y + 27 > listBottom) break;
            int rx = x + 16, rw = W - 32;
            boolean hover = mx >= rx && mx <= rx + rw && my >= row.y && my <= row.y + 26;
            g.fill(rx, row.y, rx + rw, row.y + 26, hover ? 0xFF263750 : 0xFF182438);
            g.fill(rx + 8, row.y + 8, rx + 11, row.y + 18, row.module.enabled() ? 0xFF4ADE80 : 0xFF53647C);
            g.drawString(font, row.module.name(), rx + 20, row.y + 9, 0xFFE8EEF8, false);
            g.fill(rx + rw - 43, row.y + 5, rx + rw - 8, row.y + 21,
                    row.module.enabled() ? 0xFF14532D : 0xFF334155);
            g.drawCenteredString(font, row.module.enabled() ? "ON" : "OFF",
                    rx + rw - 25, row.y + 10, row.module.enabled() ? 0xFF86EFAC : 0xFFCBD5E1);
        }
        g.drawString(font, rows.isEmpty() ? "No modules match this category." : "MODULES  •  " + rows.size(),
                x + 17, y + H - 22, 0xFF7186A3, false);
        g.drawString(font, "RIGHT SHIFT  •  CLOSE", x + W - 145, y + H - 22, 0xFF7186A3, false);
        super.render(g, mx, my, delta);
    }

    @Override public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mx = event.x(), my = event.y();
        if (event.button() != 0) return super.mouseClicked(event, doubleClick);
        int x = (width - W) / 2, y = (height - H) / 2, tx = x + 16;
        for (ModuleCategory category : ModuleCategory.values()) {
            if (mx >= tx && mx <= tx + 77 && my >= y + 62 && my <= y + 86) {
                selected = category;
                rebuild();
                return true;
            }
            tx += 82;
        }
        for (Row row : rows) {
            if (mx >= x + 16 && mx <= x + W - 16 && my >= row.y && my <= row.y + 26) {
                row.module.toggle();
                SVisualsClient.CONFIG.save(SVisualsClient.MODULES);
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override public boolean isPauseScreen() { return false; }
    private record Row(ClientModule module, int y) {}
}
