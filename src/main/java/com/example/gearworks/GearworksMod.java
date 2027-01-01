package com.example.gearworks;

import net.fabricmc.api.ModInitializer;

public final class GearworksMod implements ModInitializer {
    public static final String MOD_ID = "gearworks";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
    }
}
