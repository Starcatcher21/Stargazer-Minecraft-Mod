// TODO(Ravel): Failed to fully resolve file: null cannot be cast to non-null type com.intellij.psi.PsiClass
// TODO(Ravel): Failed to fully resolve file: null cannot be cast to non-null type com.intellij.psi.PsiClass
package com.github.starcatcher21.stargazer.block.register;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.stargazer.block.clases.crystalizer.Crystalizer;
import com.github.starcatcher21.starlib.Helpers;
import com.github.starcatcher21.stargazer.block.clases.CosmicFlower;
import com.github.starcatcher21.stargazer.block.clases.CustomLeaves;
import com.github.starcatcher21.stargazer.block.clases.CustomSapling;
import com.github.starcatcher21.stargazer.block.clases.moon.*;
import com.github.starcatcher21.stargazer.block.clases.moon.geode_fruit.GeodeFruit;
import com.github.starcatcher21.stargazer.block.clases.moon.leaves.MoonLeaves;
import com.github.starcatcher21.stargazer.block.clases.moon.log.MoonLog;
import com.github.starcatcher21.stargazer.block.clases.moon.log.StrippedMoonLog;
import com.github.starcatcher21.stargazer.block.clases.moon.star_stone.StarStone;
import com.github.starcatcher21.stargazer.block.clases.moon.star_trap.StarTrap;
import com.github.starcatcher21.stargazer.block.clases.moon.starforge.Starforge;
import com.github.starcatcher21.stargazer.effects.StatusEffects;
import com.github.starcatcher21.stargazer.item.ModItems;
import com.github.starcatcher21.starlib.registries.BlockRegistry;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.core.Direction;
import net.minecraft.util.CommonColors;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import java.util.HashMap;
import java.util.function.Supplier;


public class MoonBlocks {
    public static final HashMap<Supplier<Item>, Supplier<Block>> COLORED_PLANKS = new HashMap<>();
    public static final RegistryEntry<Block> MOON_ROCK = ModBlock.BLOCK_REGISTRY.register("moon_rock",MoonRock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(0.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_ROCK_IRON_ORE = ModBlock.BLOCK_REGISTRY.register(
            "moon_rock_iron_ore",
            p -> new DropExperienceBlock(ConstantInt.of(0), p),
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 3.0F)
    );
    public static final RegistryEntry<Block> COMET_BLOCK = ModBlock.BLOCK_REGISTRY.register("comet_block", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(0.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> SUN_ENRICHED_MOON_ROCK = ModBlock.BLOCK_REGISTRY.register("sun_enriched_moon_rock", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(1.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> POLISHED_SUN_ENRICHED_MOON_ROCK = ModBlock.BLOCK_REGISTRY.register("polished_sun_enriched_moon_rock", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(1.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> PRISMATIC_ORE = ModBlock.BLOCK_REGISTRY.register("prismatic_ore", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(1.25f, 7.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.DIAMOND)
    );
    public static final RegistryEntry<Block> MOON_ROCK_CRYSTALS = ModBlock.BLOCK_REGISTRY.register("moon_rock_crystals", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(1.25f, 7.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.EMERALD)
    );
    public static final RegistryEntry<Block> CRYSTAL_MOON_BLOCK = ModBlock.BLOCK_REGISTRY.register("crystal_moon_block", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(1.25f, 7.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.EMERALD)
    );
    public static final RegistryEntry<Block> PRISMATIC_SHARD_BLOCK = ModBlock.BLOCK_REGISTRY.register("prismatic_shard_block", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(1.25f, 7.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.DIAMOND)
    );
    public static final RegistryEntry<Block> POLISHED_MOON_ROCK = ModBlock.BLOCK_REGISTRY.register("polished_moon_rock", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(0.75f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_FARMLAND = ModBlock.BLOCK_REGISTRY.register("moon_farmland", MoonFarmland::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .randomTicks()
            .strength(0.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_ROCK_NYLIUM = ModBlock.BLOCK_REGISTRY.register("moon_rock_nylium", MoonRockNylium::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.NYLIUM)
            .strength(0.5f)
            .requiresCorrectToolForDrops()
            .randomTicks()
            .strength(1.5F, 6.0F)
            .mapColor(MapColor.ICE)
    );
    public static final RegistryEntry<Block> MOON_ROCK_BRICKS = ModBlock.BLOCK_REGISTRY.register("moon_rock_bricks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_ROCK_BRICKS_SLAB = ModBlock.BLOCK_REGISTRY.register("moon_rock_bricks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_ROCK_BRICKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("moon_rock_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(MOON_ROCK_BRICKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> CRACKED_MOON_ROCK_BRICKS = ModBlock.BLOCK_REGISTRY.register("cracked_moon_rock_bricks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> CHISELED_MOON_ROCK_BRICKS = ModBlock.BLOCK_REGISTRY.register("chiseled_moon_rock_bricks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> BLACK_MOON_ROCK = ModBlock.BLOCK_REGISTRY.register("black_moon_rock", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1f)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> POLISHED_BLACK_MOON_ROCK = ModBlock.BLOCK_REGISTRY.register("polished_black_moon_rock", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1f)
            .mapColor(MapColor.CRIMSON_NYLIUM)
    );
    public static final RegistryEntry<Block> POLISHED_BLACK_MOON_ROCK_PURPLE = ModBlock.BLOCK_REGISTRY.register("polished_black_moon_rock_purple", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(1f)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> MOON_ROCK_TILES = ModBlock.BLOCK_REGISTRY.register("moon_rock_tiles", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .forceSolidOn()
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.CRIMSON_NYLIUM)
    );
    public static final RegistryEntry<Block> PURPLE_MOON_ROCK_TILES = ModBlock.BLOCK_REGISTRY.register("purple_moon_rock_tiles", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> STAR_FORGE = ModBlock.BLOCK_REGISTRY.register("star_forge", Starforge::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> STRIPPED_MOON_LOG = ModBlock.BLOCK_REGISTRY.register("stripped_moon_log", StrippedMoonLog::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> STRIPPED_CURVE_LOG = ModBlock.BLOCK_REGISTRY.register("stripped_curve_log", StrippedMoonLog::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.ICE)
    );
    public static final RegistryEntry<Block> MOON_LOG = ModBlock.BLOCK_REGISTRY.register("moon_log", (settings) -> new MoonLog(BlockRegistry.getRaw(STRIPPED_MOON_LOG), settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(blockState -> blockState.getValue(BlockStateProperties.AXIS).equals(Direction.Axis.Y) ? MapColor.SNOW : MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> FULL_MOON_LOG = ModBlock.BLOCK_REGISTRY.register("full_moon_log", (settings) -> new MoonLog(null, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(blockState -> blockState.getValue(BlockStateProperties.AXIS).equals(Direction.Axis.Y) ? MapColor.SNOW : MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> FULL_MOON_LEAVES = ModBlock.BLOCK_REGISTRY.register("full_moon_leaves", (settings) -> new CustomLeaves(0xffffff, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_PINK)
    );
    public static final RegistryEntry<Block> FULL_MOON_CORE = ModBlock.BLOCK_REGISTRY.register("full_moon_core", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> CURVE_LOG = ModBlock.BLOCK_REGISTRY.register("curve_log", (settings) -> new MoonLog(BlockRegistry.getRaw(STRIPPED_CURVE_LOG), settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(blockState -> blockState.getValue(BlockStateProperties.AXIS).equals(Direction.Axis.Y) ? MapColor.SNOW : MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> CURVE_LEAVES = ModBlock.BLOCK_REGISTRY.register("curve_leaves", (settings) -> new CustomLeaves(CommonColors.SOFT_RED, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_PINK)
    );
    public static final RegistryEntry<Block> FUZZY_LOG = ModBlock.BLOCK_REGISTRY.register("fuzzy_log", (settings) -> new MoonLog(null, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> FUZZY_LEAVES = ModBlock.BLOCK_REGISTRY.register("fuzzy_leaves", (settings) -> new CustomLeaves(CommonColors.BLUE, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_BLUE)
    );
    // MOON_PLANKS
    public static final RegistryEntry<Block> MOON_PLANKS = ModBlock.BLOCK_REGISTRY.register("moon_planks", MoonPlanks::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_PLANKS_DOOR = ModBlock.BLOCK_REGISTRY.register("moon_planks_door", (settings) -> new DoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_PLANKS_TRAPDOOR = ModBlock.BLOCK_REGISTRY.register("moon_planks_trapdoor", (settings) -> new TrapDoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("moon_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("moon_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(MOON_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("moon_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("moon_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> MOON_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("moon_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(1.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistryEntry<Block> RED_MOON_PLANKS = ModBlock.BLOCK_REGISTRY.register("red_moon_planks", MoonPlanks::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> RED_MOON_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("red_moon_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> RED_MOON_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("red_moon_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(RED_MOON_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> RED_MOON_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("red_moon_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> RED_MOON_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("red_moon_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> RED_MOON_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("red_moon_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(1.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> BLUE_MOON_PLANKS = ModBlock.BLOCK_REGISTRY.register("blue_moon_planks", MoonPlanks::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLUE)
    );
    public static final RegistryEntry<Block> BLUE_MOON_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("blue_moon_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLUE)
    );
    public static final RegistryEntry<Block> BLUE_MOON_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("blue_moon_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(BLUE_MOON_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLUE)
    );
    public static final RegistryEntry<Block> BLUE_MOON_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("blue_moon_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLUE)
    );
    public static final RegistryEntry<Block> BLUE_MOON_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("blue_moon_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLUE)
    );
    public static final RegistryEntry<Block> BLUE_MOON_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("blue_moon_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(1.0F)
            .mapColor(MapColor.COLOR_BLUE)
    );
    public static final RegistryEntry<Block> YELLOW_MOON_PLANKS = ModBlock.BLOCK_REGISTRY.register("yellow_moon_planks", MoonPlanks::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YELLOW_MOON_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("yellow_moon_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YELLOW_MOON_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("yellow_moon_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(YELLOW_MOON_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YELLOW_MOON_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("yellow_moon_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YELLOW_MOON_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("yellow_moon_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YELLOW_MOON_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("yellow_moon_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(1.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> PURPLE_MOON_PLANKS = ModBlock.BLOCK_REGISTRY.register("purple_moon_planks", MoonPlanks::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.ICE)
    );
    public static final RegistryEntry<Block> PURPLE_MOON_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("purple_moon_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.ICE)
    );
    public static final RegistryEntry<Block> PURPLE_MOON_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("purple_moon_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(PURPLE_MOON_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.ICE)
    );
    public static final RegistryEntry<Block> PURPLE_MOON_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("purple_moon_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.ICE)
    );
    public static final RegistryEntry<Block> PURPLE_MOON_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("purple_moon_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.ICE)
    );
    public static final RegistryEntry<Block> PURPLE_MOON_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("purple_moon_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(1.0F)
            .mapColor(MapColor.ICE)
    );
    public static final RegistryEntry<Block> MOON_LEAVES = ModBlock.BLOCK_REGISTRY.register("moon_leaves", (settings) -> new MoonLeaves(0x5A257A, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .randomTicks()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> STAR_STONE = ModBlock.BLOCK_REGISTRY.register("star_stone", StarStone::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.GLASS)
            .lightLevel(StarStone::getLuminance)
            .strength(1.0F)
            .mapColor(MapColor.FIRE)
    );
    public static final RegistryEntry<Block> MOON_SAPLING = ModBlock.BLOCK_REGISTRY.register("moon_sapling", (BlockBehaviour.Properties settings) -> new CustomSapling(Helpers.configuredFeatureOf(Stargazer.MOD_ID, "moon_trees"), settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.GRASS)
            .randomTicks()
            .instabreak()
    );
    public static final RegistryEntry<Block> POTTED_MOON_SAPLING = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_moon_sapling", settings -> new FlowerPotBlock(BlockRegistry.getRaw(MOON_SAPLING), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistryEntry<Block> FULL_MOON_SAPLING = ModBlock.BLOCK_REGISTRY.register("full_moon_sapling", (BlockBehaviour.Properties settings) -> new CustomSapling(Helpers.configuredFeatureOf(Stargazer.MOD_ID, "full_moon_trees"), settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.GRASS)
            .randomTicks()
            .instabreak()
    );
    public static final RegistryEntry<Block> POTTED_FULL_MOON_SAPLING = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_full_moon_sapling", settings -> new FlowerPotBlock(BlockRegistry.getRaw(FULL_MOON_SAPLING), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistryEntry<Block> CURVE_SAPLING = ModBlock.BLOCK_REGISTRY.register("curve_sapling", (BlockBehaviour.Properties settings) -> new CustomSapling(Helpers.configuredFeatureOf(Stargazer.MOD_ID, "curve_trees"), settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.GRASS)
            .randomTicks()
            .instabreak()
    );
    public static final RegistryEntry<Block> POTTED_CURVE_SAPLING = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_curve_sapling", settings -> new FlowerPotBlock(BlockRegistry.getRaw(CURVE_SAPLING), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistryEntry<Block> FUZZY_BALL = ModBlock.BLOCK_REGISTRY.register("fuzzy_ball", (BlockBehaviour.Properties settings) -> new CustomSapling(Helpers.configuredFeatureOf(Stargazer.MOD_ID, "fuzzy_trees"), settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.GRASS)
            .randomTicks()
            .instabreak()
    );
    public static final RegistryEntry<Block> POTTED_FUZZY_BALL = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_fuzzy_ball", settings -> new FlowerPotBlock(BlockRegistry.getRaw(FUZZY_BALL), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistryEntry<Block> MOON_GRASS = ModBlock.BLOCK_REGISTRY.register("moon_grass", MoonGrass::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_PURPLE)
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
    );
    public static final RegistryEntry<Block> MOON_FERN = ModBlock.BLOCK_REGISTRY.register("moon_fern", MoonFern::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_PURPLE)
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
    );
    public static final RegistryEntry<Block> TALL_MOON_GRASS = ModBlock.BLOCK_REGISTRY.register("tall_moon_grass", TallMoonGrass::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_PURPLE)
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
    );
    // CURVE PLANKS
    public static final RegistryEntry<Block> CURVE_PLANKS = ModBlock.BLOCK_REGISTRY.register("curve_planks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> CURVE_PLANKS_DOOR = ModBlock.BLOCK_REGISTRY.register("curve_planks_door", (settings) -> new DoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> CURVE_PLANKS_TRAPDOOR = ModBlock.BLOCK_REGISTRY.register("curve_planks_trapdoor", (settings) -> new TrapDoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> CURVE_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("curve_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> CURVE_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("curve_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(CURVE_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> CURVE_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("curve_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> CURVE_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("curve_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> CURVE_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("curve_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(1.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> PURPLE_MUSHROOM_BLOCK = ModBlock.BLOCK_REGISTRY.register("purple_mushroom_block", HugeMushroomBlock::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_RED)
            .instrument(NoteBlockInstrument.BASS)
            .strength(0.2f)
            .sound(SoundType.WOOD)
            .ignitedByLava()
    );
    public static final RegistryEntry<Block> PURPLE_MUSHROOM = ModBlock.BLOCK_REGISTRY.register("purple_mushroom", (BlockBehaviour.Properties settings) -> new MushroomBlock(Helpers.configuredFeatureOf(Stargazer.MOD_ID, "purple_shroom"), settings), BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_PURPLE)
            .strength(0.2f)
            .sound(SoundType.PINK_PETALS)
            .ignitedByLava()
            .randomTicks()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
    );
    public static final RegistryEntry<Block> POTTED_PURPLE_MUSHROOM = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_purple_mushroom", settings -> new FlowerPotBlock(BlockRegistry.getRaw(PURPLE_MUSHROOM), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistryEntry<Block> GEODE_FRUIT = ModBlock.BLOCK_REGISTRY.registerWoItem("geode_fruit_block", GeodeFruit::new, BlockBehaviour.Properties.of()
            .strength(1.0f)
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .randomTicks()
            .sound(SoundType.STONE)
    );
    public static final RegistryEntry<Block> STAR_TRAP = ModBlock.BLOCK_REGISTRY.register("star_trap", StarTrap::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_PURPLE)
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .instabreak()
            .sound(SoundType.GRASS)
            .pushReaction(PushReaction.DESTROY)
    );

    public static final RegistryEntry<Block> FORGET_ME_NOW = ModBlock.BLOCK_REGISTRY.register("forget_me_now", ForgetMeNow::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.NETHER)
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.PINK_PETALS)
            .pushReaction(PushReaction.DESTROY)
    );
    public static final RegistryEntry<Block> POTTED_FORGET_ME_NOW = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_forget_me_now", (BlockBehaviour.Properties settings) -> new FlowerPotBlock(BlockRegistry.getRaw(FORGET_ME_NOW), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistryEntry<Block> SPRUNGUS = ModBlock.BLOCK_REGISTRY.register("sprungus", settings -> new CosmicFlower(StatusEffects.STATUS_EFFECTS_REGISTRY.getHolder(StatusEffects.COSMO.get()), 5.0f, settings), BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_CYAN)
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
    );
    public static final RegistryEntry<Block> POTTED_SPRUNGUS = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_sprungus", settings -> new FlowerPotBlock(BlockRegistry.getRaw(SPRUNGUS), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistryEntry<Block> BRUNT = ModBlock.BLOCK_REGISTRY.register("brunt", settings -> new CosmicFlower(StatusEffects.STATUS_EFFECTS_REGISTRY.getHolder(StatusEffects.COSMO.get()), 5.0f, settings), BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_ORANGE)
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
    );
    public static final RegistryEntry<Block> POTTED_BRUNT = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_brunt", settings -> new FlowerPotBlock(BlockRegistry.getRaw(BRUNT), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistryEntry<Block> SPINNY = ModBlock.BLOCK_REGISTRY.register("spinny", settings -> new CosmicFlower(StatusEffects.STATUS_EFFECTS_REGISTRY.getHolder(StatusEffects.COSMO.get()), 5.0f, settings), BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_PURPLE)
            //? if >= 26.2 {
            /*.noCollision()
            *///? } else {
            .noCollission()
             //? }
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
    );
    public static final RegistryEntry<Block> POTTED_SPINNY = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_spinny", settings -> new FlowerPotBlock(BlockRegistry.getRaw(SPINNY), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistryEntry<Block> FUZZY_PLANKS = ModBlock.BLOCK_REGISTRY.register("fuzzy_planks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> FUZZY_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("fuzzy_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> FUZZY_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("fuzzy_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(FUZZY_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> FUZZY_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("fuzzy_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> FUZZY_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("fuzzy_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> FUZZY_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("fuzzy_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
            *///? } else {
            .noCollission()
             //? }
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(1.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> CRYSTALIZER = ModBlock.BLOCK_REGISTRY.register("crystalizer", Crystalizer::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.METAL)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static void init() {
    }
}
