package com.forgottenworld;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ForgottenWorld.MODID);

    // Skażony kamień - emituje dziwną energię (światło)
    public static final DeferredBlock<Block> CORRUPTED_STONE = BLOCKS.registerSimpleBlock("corrupted_stone",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(2.5f, 8f)
                    .requiresCorrectToolForDrops().lightLevel(s -> 7).sound(SoundType.STONE));

    // Starożytny blok - pozostałość dawnej cywilizacji (bardzo wytrzymały)
    public static final DeferredBlock<Block> ANCIENT_BLOCK = BLOCKS.registerSimpleBlock("ancient_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(6f, 1200f)
                    .requiresCorrectToolForDrops().sound(SoundType.ANCIENT_DEBRIS));

    // Żywa materia - tajemniczy blok
    public static final DeferredBlock<Block> LIVING_MATTER = BLOCKS.registerSimpleBlock("living_matter",
            BlockBehaviour.Properties.of().mapColor(MapColor.CRIMSON_NYLIUM).strength(1f)
                    .lightLevel(s -> 3).sound(SoundType.SLIME_BLOCK));

    // Metal laboratoryjny
    public static final DeferredBlock<Block> LAB_METAL = BLOCKS.registerSimpleBlock("lab_metal",
            BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(4f, 12f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL));
}
