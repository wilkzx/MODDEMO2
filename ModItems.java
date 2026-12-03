package com.forgottenworld;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ForgottenWorld.MODID);

    // Przedmiot fabularny - baza pod system odkrywania historii
    public static final DeferredItem<Item> ANCIENT_FRAGMENT =
            ITEMS.registerSimpleItem("ancient_fragment", new Item.Properties().stacksTo(16));

    public static final DeferredItem<BlockItem> CORRUPTED_STONE = ITEMS.registerSimpleBlockItem("corrupted_stone", ModBlocks.CORRUPTED_STONE);
    public static final DeferredItem<BlockItem> ANCIENT_BLOCK = ITEMS.registerSimpleBlockItem("ancient_block", ModBlocks.ANCIENT_BLOCK);
    public static final DeferredItem<BlockItem> LIVING_MATTER = ITEMS.registerSimpleBlockItem("living_matter", ModBlocks.LIVING_MATTER);
    public static final DeferredItem<BlockItem> LAB_METAL = ITEMS.registerSimpleBlockItem("lab_metal", ModBlocks.LAB_METAL);
}
