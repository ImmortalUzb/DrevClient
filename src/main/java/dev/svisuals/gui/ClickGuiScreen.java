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
    private static final int W = 520;
    private static final int H = 344;
    private static final int ACCENT = 0xFF9B6BFF;
    private ModuleCategory selected = ModuleCategory.VISUALS;
    private final List<Row> rows = new ArrayList<>();
    private String search = "";

    public ClickGuiScreen() { super(Component.literal("Grave Client")); }

    @Override protected void init() { rebuild(); }

    private void rebuild() {
        rows.clear();
        int y = (height - H) / 2 + 143;
        for (ClientModule module : SVisualsClient.MODULES.in(selected)) {
            if (module.name().toLowerCase().contains(search.toLowerCase())) {
                rows.add(new Row(module, y));
                y += 39;
            }
        }
    }

    @Override public void render(GuiGraphics g, int mx, int my, float delta) {
        renderBackground(g, mx, my, delta);
        int x = (width - W) / 2, y = (height - H) / 2;
        g.fill(0, 0, width, height, 0xB8000000);

        // Layered low-cost surfaces: a restrained violet identity with no blur shader.
        g.fill(x + 4, y + 5, x + W + 4, y + H + 5, 0x66000000);
        g.fill(x, y, x + W, y + H, 0xFF0B0D14);
        g.fill(x, y, x + W, y + 3, ACCENT);
        g.fill(x + 1, y + 1, x + W - 1, y + 75, 0xFF111522);
        g.fill(x + 1, y + 76, x + W - 1, y + 77, 0xFF242638);

        // Monogram mark and wordmark.
        g.fill(x + 19, y + 17, x + 57, y + 55, 0xFF28203B);
        g.fill(x + 19, y + 17, x + 22, y + 55, ACCENT);
        g.drawCenteredString(font, "G", x + 39, y + 27, 0xFFE9DFFF);
        g.drawString(font, "GRAVE", x + 69, y + 19, 0xFFF4F1FA, false);
        g.drawString(font, "CLIENT  /  FABRIC 1.21.11", x + 69, y + 36, 0xFF9296AA, false);
        g.fill(x + W - 143, y + 23, x + W - 19, y + 48, 0xFF201C2D);
        g.drawCenteredString(font, "CLIENT MENU", x + W - 81, y + 32, 0xFFCBB8F4);

        int tx = x + 19;
        for (ModuleCategory category : ModuleCategory.values()) {
            int tw = 94;
            boolean active = category == selected;
            g.fill(tx, y + 91, tx + tw - 7, y + 119, active ? 0xFF3A2B55 : 0xFF191D29);
            if (active) g.fill(tx, y + 91, tx + tw - 7, y + 93, ACCENT);
            g.drawCenteredString(font, category.name(), tx + (tw - 7) / 2, y + 101,
                    active ? 0xFFF1E9FF : 0xFF9CA2B5);
            tx += tw;
        }

        g.drawString(font, "YOUR MODULES", x + 20, y + 130, 0xFFB8B5C7, false);
        g.fill(x + W - 167, y + 126, x + W - 19, y + 146, 0xFF191D29);
        g.drawString(font, "SEARCH  " + (search.isEmpty() ? "All modules" : search),
                x + W - 157, y + 132, 0xFFAAAFC0, false);

        int listBottom = y + H - 39;
        for (Row row : rows) {
            if (row.y + 32 > listBottom) break;
            int rx = x + 19, rw = W - 38;
            boolean hover = mx >= rx && mx <= rx + rw && my >= row.y && my <= row.y + 32;
            g.fill(rx, row.y, rx + rw, row.y + 32, hover ? 0xFF25283A : 0xFF171B27);
            g.fill(rx + 10, row.y + 10, rx + 13, row.y + 22,
                    row.module.enabled() ? 0xFFB99AFF : 0xFF535A6C);
            g.drawString(font, row.module.name(), rx + 22, row.y + 12, 0xFFE8E6F0, false);
            int chip = row.module.enabled() ? 0xFF34294A : 0xFF252A37;
            g.fill(rx + rw - 53, row.y + 7, rx + rw - 9, row.y + 25, chip);
            g.drawCenteredString(font, row.module.enabled() ? "ON" : "OFF",
                    rx + rw - 31, row.y + 12,
                    row.module.enabled() ? 0xFFD7C4FF : 0xFFA4AABC);
        }

        g.fill(x + 1, y + H - 29, x + W - 1, y + H - 28, 0xFF242638);
        g.drawString(font, rows.isEmpty() ? "No modules here yet." : "READY  •  " + rows.size() + " MODULES",
                x + 20, y + H - 19, 0xFF858A9D, false);
        g.drawString(font, "RIGHT SHIFT  /  CLOSE", x + W - 153, y + H - 19, 0xFF858A9D, false);
        super.render(g, mx, my, delta);
    }

    @Override public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mx = event.x(), my = event.y();
        if (event.button() != 0) return super.mouseClicked(event, doubleClick);
        int x = (width - W) / 2, y = (height - H) / 2, tx = x + 19;
        for (ModuleCategory category : ModuleCategory.values()) {
            if (mx >= tx && mx <= tx + 87 && my >= y + 91 && my <= y + 119) {
                selected = category;
                rebuild();
                return true;
            }
            tx += 94;
        }
        for (Row row : rows) {
            if (mx >= x + 19 && mx <= x + W - 19 && my >= row.y && my <= row.y + 32) {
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
