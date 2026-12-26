// TODO(Ravel): Failed to fully resolve file: null cannot be cast to non-null type com.intellij.psi.PsiClass
// TODO(Ravel): Failed to fully resolve file: null cannot be cast to non-null type com.intellij.psi.PsiClass
package com.github.starcatcher21.stargazer.block.register;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.starlib.Helpers;
import com.github.starcatcher21.stargazer.block.clases.*;
import com.github.starcatcher21.stargazer.block.clases.moon.log.MoonLog;
import com.github.starcatcher21.starlib.registries.BlockRegistry;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.core.Direction;
import net.minecraft.util.CommonColors;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class RedOrbBlocks {
    public static final RegistryEntry<Block> RED_ROCK = ModBlock.BLOCK_REGISTRY.register("red_rock", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(0.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.COLOR_ORANGE)
    );
    public static final RegistryEntry<Block> CRYSTALLED_RED_ROCK = ModBlock.BLOCK_REGISTRY.register("crystalled_red_rock", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(0.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.COLOR_ORANGE)
    );
    public static final RegistryEntry<Block> GREEN_ROCK = ModBlock.BLOCK_REGISTRY.register("green_rock", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(0.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.EMERALD)
    );
    public static final RegistryEntry<Block> BLUE_GRASS = ModBlock.BLOCK_REGISTRY.register("blue_grass", BlueGrass::new, BlockBehaviour.Properties.of()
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
    public static final RegistryEntry<Block> POINTY = ModBlock.BLOCK_REGISTRY.register("pointy", (settings) -> new OrbFlower(MobEffects.GLOWING, 10.0f, settings), BlockBehaviour.Properties.of()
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
    public static final RegistryEntry<Block> POTTED_POINTY = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_pointy", settings -> new FlowerPotBlock(BlockRegistry.getRaw(POINTY), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistryEntry<Block> PETRICY = ModBlock.BLOCK_REGISTRY.register("petricy", (settings) -> new RedHangingFlower(MobEffects.GLOWING, 10.0f, settings), BlockBehaviour.Properties.of()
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
    public static final RegistryEntry<Block> RED_ROCK_SLAB = ModBlock.BLOCK_REGISTRY.register("red_rock_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75F)
            .mapColor(MapColor.COLOR_ORANGE)
    );
    public static final RegistryEntry<Block> RED_ROCK_STAIRS = ModBlock.BLOCK_REGISTRY.register("red_rock_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(RED_ROCK).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.COLOR_ORANGE)
    );
    public static final RegistryEntry<Block> POLISHED_RED_ROCK = ModBlock.BLOCK_REGISTRY.register("polished_red_rock", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .strength(0.5f)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.COLOR_ORANGE)
    );

    public static final RegistryEntry<Block> YERI_LOG = ModBlock.BLOCK_REGISTRY.register("yeri_log", (settings) -> new MoonLog(null, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(blockState -> blockState.getValue(BlockStateProperties.AXIS).equals(Direction.Axis.Y) ? MapColor.SNOW : MapColor.COLOR_YELLOW)
    );

    public static final RegistryEntry<Block> SPIRO_LOG = ModBlock.BLOCK_REGISTRY.register("spiro_log", (settings) -> new MoonLog(null, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(blockState -> blockState.getValue(BlockStateProperties.AXIS).equals(Direction.Axis.Y) ? MapColor.COLOR_PINK : MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> SPIRO_LEAVES = ModBlock.BLOCK_REGISTRY.register("spiro_leaves", (settings) -> new CustomLeaves(0x3DFFCB, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .randomTicks()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_CYAN)
    );

    public static final RegistryEntry<Block> YERI_PLANKS_DOOR = ModBlock.BLOCK_REGISTRY.register("yeri_planks_door", (settings) -> new DoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );

    public static final RegistryEntry<Block> YERI_PLANKS_TRAPDOOR = ModBlock.BLOCK_REGISTRY.register("yeri_planks_trapdoor", (settings) -> new TrapDoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );

    public static final RegistryEntry<Block> YERI_PLANKS = ModBlock.BLOCK_REGISTRY.register("yeri_planks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YERI_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("yeri_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YERI_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("yeri_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(YERI_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YERI_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("yeri_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YERI_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("yeri_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YERI_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("yeri_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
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
    public static final RegistryEntry<Block> YERI_LEAVES = ModBlock.BLOCK_REGISTRY.register("yeri_leaves", (settings) -> new CustomLeaves(CommonColors.YELLOW, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .randomTicks()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YERI_SAPLING = ModBlock.BLOCK_REGISTRY.register("yeri_sapling", (BlockBehaviour.Properties settings) -> new CustomRedSapling(Helpers.configuredFeatureOf(Stargazer.MOD_ID, "yeri_trees"), settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.GRASS)
            .randomTicks()
            .instabreak()
    );
    public static final RegistryEntry<Block> POTTED_YERI_SAPLING = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_yeri_sapling", settings -> new FlowerPotBlock(BlockRegistry.getRaw(YERI_SAPLING), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistryEntry<Block> SPIRO_SAPLING = ModBlock.BLOCK_REGISTRY.register("spiro_sapling", (BlockBehaviour.Properties settings) -> new CustomRedSapling(Helpers.configuredFeatureOf(Stargazer.MOD_ID, "spiro_trees"), settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.GRASS)
            .randomTicks()
            .instabreak()
    );
    public static final RegistryEntry<Block> POTTED_SPIRO_SAPLING = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_spiro_sapling", settings -> new FlowerPotBlock(BlockRegistry.getRaw(SPIRO_SAPLING), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistryEntry<Block> SPIRO_PLANKS = ModBlock.BLOCK_REGISTRY.register("spiro_planks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> SPIRO_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("spiro_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> SPIRO_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("spiro_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(SPIRO_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> SPIRO_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("spiro_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> SPIRO_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("spiro_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> SPIRO_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("spiro_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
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
    public static final RegistryEntry<Block> SPIRO_PLANKS_DOOR = ModBlock.BLOCK_REGISTRY.register("spiro_planks_door", (settings) -> new DoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> SPIRO_PLANKS_TRAPDOOR = ModBlock.BLOCK_REGISTRY.register("spiro_planks_trapdoor", (settings) -> new TrapDoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );

    public static final RegistryEntry<Block> GLASS_LOG = ModBlock.BLOCK_REGISTRY.register("glass_log", (settings) -> new MoonLog(null, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)
    );

    public static void init() {}
}
