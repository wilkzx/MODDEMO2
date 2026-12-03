package com.forgottenworld;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(ForgottenWorld.MODID)
public class ForgottenWorld {
    public static final String MODID = "forgottenworld";

    public ForgottenWorld(IEventBus bus) {
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
        ModTabs.TABS.register(bus);
    }
}
