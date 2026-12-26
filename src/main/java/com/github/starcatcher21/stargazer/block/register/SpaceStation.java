package com.github.starcatcher21.stargazer.block.register;

import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class SpaceStation {
    public static final RegistryEntry<Block> METAL_CASING = ModBlock.BLOCK_REGISTRY.register("metal_casing", Block::new, BlockBehaviour.Properties.of()
            .sound(SoundType.METAL)
            .requiresCorrectToolForDrops()
            .strength(1.5F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> METAL_PANEL = ModBlock.BLOCK_REGISTRY.register("metal_panel", Block::new, BlockBehaviour.Properties.of()
            .sound(SoundType.METAL)
            .requiresCorrectToolForDrops()
            .strength(1.5F)
            .mapColor(MapColor.COLOR_GRAY)
    );

    public static void init() {}
}
