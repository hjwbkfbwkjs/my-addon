package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.systems.modules.Module;

public class PistonCrystal extends Module {
    public PistonCrystal() {
        super(AddonTemplate.CATEGORY, "piston-crystal",
            "Places obsidian, piston, redstone and crystal near a target.");
    }

    @Override
    public void onActivate() {
        info("PistonCrystal enabled.");
    }
}
