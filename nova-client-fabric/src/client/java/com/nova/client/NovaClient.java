package com.nova.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

public class NovaClient implements ClientModInitializer {
    private static KeyMapping openKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category cat = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("nova", "main"));
        openKey = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.nova.open", InputConstants.Type.KEYSYM, InputConstants.KEY_RSHIFT, cat));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (openKey.consumeClick()) {
                if (noScreen(mc)) open(mc, new NovaScreen());
            }
            if (Module.SPRINT.on && mc.player != null && mc.options.keyUp.isDown()) {
                mc.options.keySprint.setDown(true);
            }
        });

        HudElementRegistry.attachElementAfter(VanillaHudElements.MISC_OVERLAYS,
            Identifier.fromNamespaceAndPath("nova", "hud"), (g, tick) -> drawHud(g));
    }

    // --- Version-sensitive calls live here so a Minecraft update only touches two lines. ---
    private static boolean noScreen(Minecraft mc) { return mc.gui.screen() == null; }
    private static void open(Minecraft mc, net.minecraft.client.gui.screens.Screen s) { mc.gui.setScreen(s); }

    private static void drawHud(GuiGraphicsExtractor g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        int w = mc.getWindow().getGuiScaledWidth();

        if (Module.VIGNETTE.on) {
            g.fill(0, 0, w, mc.getWindow().getGuiScaledHeight(), 0x1AFF9A3C);
        }
        if (Module.KEYSTROKES.on) {
            int x = w / 2 - 33, y = 6;
            key(g, mc, "W", x + 23, y, mc.options.keyUp.isDown());
            key(g, mc, "A", x, y + 23, mc.options.keyLeft.isDown());
            key(g, mc, "S", x + 23, y + 23, mc.options.keyDown.isDown());
            key(g, mc, "D", x + 46, y + 23, mc.options.keyRight.isDown());
            wide(g, mc, "LMB", x, y + 46, mc.options.keyAttack.isDown());
            wide(g, mc, "RMB", x + 34, y + 46, mc.options.keyUse.isDown());
        }
        if (Module.COORDS.on) {
            String s = String.format("XYZ %.0f / %.0f / %.0f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
            g.text(mc.font, s, 6, 6, 0xFFFFFFFF, true);
        }
    }

    private static void key(GuiGraphicsExtractor g, Minecraft mc, String t, int x, int y, boolean down) {
        g.fill(x, y, x + 20, y + 20, down ? 0xCC7C85F5 : 0x80000000);
        g.text(mc.font, t, x + 10 - mc.font.width(t) / 2, y + 6, 0xFFFFFFFF, false);
    }

    private static void wide(GuiGraphicsExtractor g, Minecraft mc, String t, int x, int y, boolean down) {
        g.fill(x, y, x + 32, y + 16, down ? 0xCC7C85F5 : 0x80000000);
        g.text(mc.font, t, x + 16 - mc.font.width(t) / 2, y + 4, 0xFFFFFFFF, false);
    }
}
