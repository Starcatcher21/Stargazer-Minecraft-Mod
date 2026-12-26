package com.github.starcatcher21.stargazer.block.register;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.starlib.Helpers;
import com.github.starcatcher21.stargazer.block.clases.CustomLeaves;
import com.github.starcatcher21.stargazer.block.clases.CustomWanderSapling;
import com.github.starcatcher21.stargazer.block.clases.moon.log.MoonLog;
import com.github.starcatcher21.stargazer.block.clases.wander.Boril;
import com.github.starcatcher21.starlib.registries.BlockRegistry;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;

public class Wander {
    public static final RegistryEntry<Block> BORIL = ModBlock.BLOCK_REGISTRY.register("boril", Boril::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.GRASS)
            .randomTicks()
            .strength(0.5F, 6.0F)
            .mapColor(MapColor.COLOR_CYAN)
    );
    public static final RegistryEntry<Block> PUROIL = ModBlock.BLOCK_REGISTRY.register("puroil", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.GRASS)
            .strength(0.5F, 6.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );

    public static final RegistryEntry<Block> CRYOSTONE = ModBlock.BLOCK_REGISTRY.register("cryostone", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
    );

    public static final RegistryEntry<Block> COBBLED_CRYOSTONE = ModBlock.BLOCK_REGISTRY.register("cobbled_cryostone", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
    );

    public static final RegistryEntry<Block> TRUNN_LOG = ModBlock.BLOCK_REGISTRY.register("trunn_log", (settings) -> new MoonLog(null, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(blockState -> blockState.getValue(BlockStateProperties.AXIS).equals(Direction.Axis.Y) ? MapColor.COLOR_BLUE : MapColor.ICE)
    );

    public static final RegistryEntry<Block> TRUNN_PLANKS = ModBlock.BLOCK_REGISTRY.register("trunn_planks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> TRUNN_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("trunn_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> TRUNN_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("trunn_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(TRUNN_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> TRUNN_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("trunn_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> TRUNN_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("trunn_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> TRUNN_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("trunn_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(1.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> TRUNN_LEAVES = ModBlock.BLOCK_REGISTRY.register("trunn_leaves", (settings) -> new CustomLeaves(0x3ffcaa, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .randomTicks()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.EMERALD)
    );

    public static final RegistryEntry<Block> TRUNN_SAPLING = ModBlock.BLOCK_REGISTRY.register("trunn_sapling", (BlockBehaviour.Properties settings) -> new CustomWanderSapling(Helpers.configuredFeatureOf(Stargazer.MOD_ID, "trunn_trees"), settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.GRASS)
            .randomTicks()
            .instabreak()
    );
    public static final RegistryEntry<Block> POTTED_TRUNN_SAPLING = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_trunn_sapling", settings -> new FlowerPotBlock(BlockRegistry.getRaw(TRUNN_SAPLING), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistryEntry<Block> UMBRELLA_LOG = ModBlock.BLOCK_REGISTRY.register("umbrella_log", (settings) -> new MoonLog(null, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistryEntry<Block> UMBRELLA_LEAVES = ModBlock.BLOCK_REGISTRY.register("umbrella_leaves", (settings) -> new CustomLeaves(0x3ffcaa, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .randomTicks()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.EMERALD)
    );
    public static final RegistryEntry<Block> UMBRELLA_SAPLING = ModBlock.BLOCK_REGISTRY.register("umbrella_sapling", (BlockBehaviour.Properties settings) -> new CustomWanderSapling(Helpers.configuredFeatureOf(Stargazer.MOD_ID, "umbrella_trees"), settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.GRASS)
            .randomTicks()
            .instabreak()
    );
    public static final RegistryEntry<Block> POTTED_UMBRELLA_SAPLING = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_umbrella_sapling", settings -> new FlowerPotBlock(BlockRegistry.getRaw(UMBRELLA_SAPLING), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistryEntry<Block> MARBLE = ModBlock.BLOCK_REGISTRY.register("marble", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1.5F)
            .mapColor(MapColor.TERRACOTTA_WHITE)
    );
    public static final RegistryEntry<Block> MARBLE_SLAB = ModBlock.BLOCK_REGISTRY.register("marble_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1.5F)
            .mapColor(MapColor.TERRACOTTA_WHITE)
    );
    public static final RegistryEntry<Block> MARBLE_STAIRS = ModBlock.BLOCK_REGISTRY.register("marble_stairs", properties -> new StairBlock(BlockRegistry.getRaw(Wander.MARBLE).defaultBlockState(), properties), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1.5F)
            .mapColor(MapColor.TERRACOTTA_WHITE)
    );
    public static final RegistryEntry<Block> MARBLE_WALL = ModBlock.BLOCK_REGISTRY.register("marble_wall", WallBlock::new, BlockBehaviour.Properties.of()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1.5F)
            .mapColor(MapColor.TERRACOTTA_WHITE)
    );
    public static final RegistryEntry<Block> MARBLE_PILLAR = ModBlock.BLOCK_REGISTRY.register("marble_pillar", RotatedPillarBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1.5F)
            .mapColor(MapColor.TERRACOTTA_WHITE)
    );
    public static final RegistryEntry<Block> MARBLE_BRICKS = ModBlock.BLOCK_REGISTRY.register("marble_bricks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1.5F)
            .mapColor(MapColor.TERRACOTTA_WHITE)
    );
    public static final RegistryEntry<Block> MARBLE_BRICKS_WALL = ModBlock.BLOCK_REGISTRY.register("marble_bricks_wall", WallBlock::new, BlockBehaviour.Properties.of()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1.5F)
            .mapColor(MapColor.TERRACOTTA_WHITE)
    );
    public static final RegistryEntry<Block> MARBLE_BRICKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("marble_bricks_stairs", properties -> new StairBlock(BlockRegistry.getRaw(Wander.MARBLE_BRICKS).defaultBlockState(), properties), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1.5F)
            .mapColor(MapColor.TERRACOTTA_WHITE)
    );
    public static final RegistryEntry<Block> MARBLE_BRICKS_SLAB = ModBlock.BLOCK_REGISTRY.register("marble_bricks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1.5F)
            .mapColor(MapColor.TERRACOTTA_WHITE)
    );

    public static void init() {}
}
