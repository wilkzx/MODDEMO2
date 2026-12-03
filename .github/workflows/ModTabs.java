package com.forgottenworld;

import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ForgottenWorld.MODID);

    public static final Supplier<CreativeModeTab> MAIN = TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.forgottenworld"))
            .icon(() -> new ItemStack(ModBlocks.CORRUPTED_STONE.get()))
            .displayItems((params, out) -> {
                out.accept(ModItems.CORRUPTED_STONE.get());
                out.accept(ModItems.ANCIENT_BLOCK.get());
                out.accept(ModItems.LIVING_MATTER.get());
                out.accept(ModItems.LAB_METAL.get());
                out.accept(ModItems.ANCIENT_FRAGMENT.get());
            }).build());
}
