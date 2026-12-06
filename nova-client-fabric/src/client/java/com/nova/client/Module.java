package com.nova.client;

import java.util.List;

public class Module {
    public final String category, name, desc;
    public boolean on;

    public Module(String category, String name, String desc, boolean on) {
        this.category = category; this.name = name; this.desc = desc; this.on = on;
    }

    public static final List<String> CATEGORIES = List.of("HUD", "Movement", "Visuals");

    public static final Module KEYSTROKES = new Module("HUD", "Keystrokes", "Shows WASD and mouse buttons on screen.", true);
    public static final Module COORDS     = new Module("HUD", "Coordinates", "Shows your position on screen.", false);
    public static final Module SPRINT     = new Module("Movement", "Toggle Sprint", "Keeps you sprinting while you walk forward.", false);
    public static final Module VIGNETTE   = new Module("Visuals", "Warm Tint", "A soft sunset tint over the whole screen.", false);

    public static final List<Module> ALL = List.of(KEYSTROKES, COORDS, SPRINT, VIGNETTE);
}
