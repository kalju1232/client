package com.nova.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.List;

public class NovaScreen extends Screen {
    private static final int[] ACCENTS = {0xFF7C85F5, 0xFF5B9CF5, 0xFF2FB9C9, 0xFF4FC77F, 0xFFF0B24A, 0xFFEE7F5D, 0xFFEE5F8A};
    private static int accent = 0;
    private int category = 0;
    private int px, py;
    private static final int PW = 460, PH = 290, SIDE = 104;

    public NovaScreen() { super(Component.literal("Nova")); }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float delta) {
        super.extractRenderState(g, mx, my, delta);
        px = (width - PW) / 2; py = (height - PH) / 2;
        int acc = ACCENTS[accent];
        g.fill(px, py, px + PW, py + PH, 0xE61A1618);
        g.fill(px, py, px + SIDE, py + PH, 0x66000000);
        g.text(font, "Nova", px + 12, py + 12, 0xFFFFFFFF, true);
        g.text(font, "v0.1.0", px + 12, py + 24, 0xFF9A9296, false);

        for (int i = 0; i < Module.CATEGORIES.size(); i++) {
            int y = py + 46 + i * 22;
            if (i == category) {
                g.fill(px + 6, y, px + SIDE - 6, y + 18, 0x26FFFFFF);
                g.fill(px + 6, y, px + 8, y + 18, acc);
            }
            g.text(font, Module.CATEGORIES.get(i), px + 16, y + 5, 0xFFE8E2E4, false);
        }
        for (int i = 0; i < ACCENTS.length; i++) {
            int x = px + 12 + i * 12, y = py + PH - 22;
            g.fill(x, y, x + 9, y + 9, ACCENTS[i]);
            if (i == accent) g.fill(x, y + 11, x + 9, y + 12, 0xFFFFFFFF);
        }

        g.text(font, Module.CATEGORIES.get(category), px + SIDE + 16, py + 14, 0xFFFFFFFF, true);
        List<Module> mods = current();
        for (int i = 0; i < mods.size(); i++) {
            Module m = mods.get(i);
            int x = px + SIDE + 14, y = py + 36 + i * 44, w = PW - SIDE - 28;
            g.fill(x, y, x + w, y + 38, 0x0DFFFFFF);
            if (m.on) g.fill(x, y, x + 2, y + 38, acc);
            g.text(font, m.name, x + 10, y + 9, 0xFFFFFFFF, true);
            g.text(font, m.desc, x + 10, y + 22, 0xFF9A9296, false);
            int tx = x + w - 36, ty = y + 12;
            g.fill(tx, ty, tx + 26, ty + 14, m.on ? acc : 0x24FFFFFF);
            int kx = m.on ? tx + 14 : tx + 2;
            g.fill(kx, ty + 2, kx + 10, ty + 12, 0xFFFFFFFF);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mx = event.x(), my = event.y();
        for (int i = 0; i < Module.CATEGORIES.size(); i++) {
            int y = py + 46 + i * 22;
            if (mx >= px + 6 && mx <= px + SIDE - 6 && my >= y && my <= y + 18) { category = i; return true; }
        }
        for (int i = 0; i < ACCENTS.length; i++) {
            int x = px + 12 + i * 12, y = py + PH - 22;
            if (mx >= x && mx <= x + 9 && my >= y && my <= y + 9) { accent = i; return true; }
        }
        List<Module> mods = current();
        for (int i = 0; i < mods.size(); i++) {
            int x = px + SIDE + 14, y = py + 36 + i * 44, w = PW - SIDE - 28;
            if (mx >= x && mx <= x + w && my >= y && my <= y + 38) { mods.get(i).on ^= true; return true; }
        }
        return super.mouseClicked(event, doubleClick);
    }

    private List<Module> current() {
        String c = Module.CATEGORIES.get(category);
        return Module.ALL.stream().filter(m -> m.category.equals(c)).toList();
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
