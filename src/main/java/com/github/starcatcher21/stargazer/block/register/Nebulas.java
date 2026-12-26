// TODO(Ravel): Failed to fully resolve file: null cannot be cast to non-null type com.intellij.psi.PsiClass
// TODO(Ravel): Failed to fully resolve file: null cannot be cast to non-null type com.intellij.psi.PsiClass
package com.github.starcatcher21.stargazer.block.register;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.stargazer.block.clases.CosmicFlower;
import com.github.starcatcher21.stargazer.block.clases.moon.log.MoonLog;
import com.github.starcatcher21.stargazer.block.clases.nebulas.NebulaCore;
import com.github.starcatcher21.stargazer.block.clases.nebulas.NebulaLeaves;
import com.github.starcatcher21.starlib.registries.BlockRegistry;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.CommonColors;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class Nebulas {
    public static final RegistryEntry<Block> RED_TENTACLE_FLOWER = ModBlock.BLOCK_REGISTRY.register("red_tentacle_flower", settings -> new CosmicFlower(
            //? if >= 26.2 {
            /*MobEffects.INSTANT_DAMAGE
             *///?} else {
            MobEffects.HARM
            //?}
            , 5.0f, settings), BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_RED)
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
    public static final RegistryEntry<Block> POTTED_RED_TENTACLE_FLOWER = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_red_tentacle_flower", settings -> new FlowerPotBlock(BlockRegistry.getRaw(RED_TENTACLE_FLOWER), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistryEntry<Block> BLUE_TENTACLE_FLOWER = ModBlock.BLOCK_REGISTRY.register("blue_tentacle_flower", settings -> new CosmicFlower(
            //? if >= 26.2 {
            /*MobEffects.INSTANT_DAMAGE
             *///?} else {
            MobEffects.HARM
            //?}
            , 5.0f, settings), BlockBehaviour.Properties.of()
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
    public static final RegistryEntry<Block> POTTED_BLUE_TENTACLE_FLOWER = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_blue_tentacle_flower", settings -> new FlowerPotBlock(BlockRegistry.getRaw(BLUE_TENTACLE_FLOWER), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistryEntry<Block> PURPLE_TENTACLE_FLOWER = ModBlock.BLOCK_REGISTRY.register("purple_tentacle_flower", settings -> new CosmicFlower(
            //? if >= 26.2 {
            /*MobEffects.INSTANT_DAMAGE
             *///?} else {
            MobEffects.HARM
            //?}
            , 5.0f, settings), BlockBehaviour.Properties.of()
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
    public static final RegistryEntry<Block> POTTED_PURPLE_TENTACLE_FLOWER = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_purple_tentacle_flower", settings -> new FlowerPotBlock(BlockRegistry.getRaw(PURPLE_TENTACLE_FLOWER), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistryEntry<Block> YELLOW_TENTACLE_FLOWER = ModBlock.BLOCK_REGISTRY.register("yellow_tentacle_flower", settings -> new CosmicFlower(
            //? if >= 26.2 {
            /*MobEffects.INSTANT_DAMAGE
             *///?} else {
            MobEffects.HARM
            //?}
            , 5.0f, settings), BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_YELLOW)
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
    public static final RegistryEntry<Block> POTTED_YELLOW_TENTACLE_FLOWER = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_yellow_tentacle_flower", settings -> new FlowerPotBlock(BlockRegistry.getRaw(YELLOW_TENTACLE_FLOWER), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistryEntry<Block> BLUE_NEBULA_LOG = ModBlock.BLOCK_REGISTRY.register("blue_nebula_log", (settings) -> new MoonLog(null, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_CYAN)
    );
    public static final RegistryEntry<Block> BLUE_NEBULA_PLANKS = ModBlock.BLOCK_REGISTRY.register("blue_nebula_planks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_CYAN)
    );
    public static final RegistryEntry<Block> BLUE_NEBULA_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("blue_nebula_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_CYAN)
    );
    public static final RegistryEntry<Block> BLUE_NEBULA_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("blue_nebula_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(BLUE_NEBULA_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_CYAN)
    );
    public static final RegistryEntry<Block> BLUE_NEBULA_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("blue_nebula_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_CYAN)
    );
    public static final RegistryEntry<Block> BLUE_NEBULA_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("blue_nebula_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_CYAN)
    );
    public static final RegistryEntry<Block> BLUE_NEBULA_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("blue_nebula_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(1.0F)
            .mapColor(MapColor.COLOR_CYAN)
    );

    public static final RegistryEntry<Block> BLUE_NEBULA_CORE = ModBlock.BLOCK_REGISTRY.register("blue_nebula_core", settings -> new NebulaCore(ResourceKey.create(Registries.CONFIGURED_FEATURE,ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "blue_nebula_trees")), BlockRegistry.getRaw(BLUE_TENTACLE_FLOWER), settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .randomTicks()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_CYAN)
    );

    public static final RegistryEntry<Block> BLUE_NEBULA_LEAVES = ModBlock.BLOCK_REGISTRY.register("blue_nebula_leaves", (settings) -> new NebulaLeaves(0x40E0D0, settings), BlockBehaviour.Properties.of()
            .randomTicks()
            .noOcclusion()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_CYAN)
    );

    public static final RegistryEntry<Block> RED_NEBULA_LOG = ModBlock.BLOCK_REGISTRY.register("red_nebula_log", (settings) -> new MoonLog(null, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> RED_NEBULA_PLANKS = ModBlock.BLOCK_REGISTRY.register("red_nebula_planks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> RED_NEBULA_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("red_nebula_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> RED_NEBULA_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("red_nebula_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(RED_NEBULA_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> RED_NEBULA_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("red_nebula_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> RED_NEBULA_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("red_nebula_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistryEntry<Block> RED_NEBULA_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("red_nebula_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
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

    public static final RegistryEntry<Block> RED_NEBULA_LEAVES = ModBlock.BLOCK_REGISTRY.register("red_nebula_leaves", (settings) -> new NebulaLeaves(CommonColors.RED, settings), BlockBehaviour.Properties.of()
            .randomTicks()
            .noOcclusion()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_RED)
    );

    public static final RegistryEntry<Block> RED_NEBULA_CORE = ModBlock.BLOCK_REGISTRY.register("red_nebula_core", settings -> new NebulaCore(ResourceKey.create(Registries.CONFIGURED_FEATURE,ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "red_nebula_trees")), BlockRegistry.getRaw(RED_TENTACLE_FLOWER), settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .randomTicks()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_RED)
    );

    public static final RegistryEntry<Block> PURPLE_NEBULA_LOG = ModBlock.BLOCK_REGISTRY.register("purple_nebula_log", (settings) -> new MoonLog(null, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> PURPLE_NEBULA_PLANKS = ModBlock.BLOCK_REGISTRY.register("purple_nebula_planks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> PURPLE_NEBULA_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("purple_nebula_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> PURPLE_NEBULA_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("purple_nebula_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(PURPLE_NEBULA_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> PURPLE_NEBULA_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("purple_nebula_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> PURPLE_NEBULA_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("purple_nebula_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistryEntry<Block> PURPLE_NEBULA_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("purple_nebula_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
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

    public static final RegistryEntry<Block> PURPLE_NEBULA_CORE = ModBlock.BLOCK_REGISTRY.register("purple_nebula_core", settings -> new NebulaCore(ResourceKey.create(Registries.CONFIGURED_FEATURE,ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "purple_nebula_trees")), BlockRegistry.getRaw(PURPLE_TENTACLE_FLOWER), settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .randomTicks()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );

    public static final RegistryEntry<Block> PURPLE_NEBULA_LEAVES = ModBlock.BLOCK_REGISTRY.register("purple_nebula_leaves", (settings) -> new NebulaLeaves(0x5A257A, settings), BlockBehaviour.Properties.of()
            .noOcclusion()
            .randomTicks()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_PURPLE)
    );

    public static final RegistryEntry<Block> YELLOW_NEBULA_LOG = ModBlock.BLOCK_REGISTRY.register("yellow_nebula_log", (settings) -> new MoonLog(null, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YELLOW_NEBULA_PLANKS = ModBlock.BLOCK_REGISTRY.register("yellow_nebula_planks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YELLOW_NEBULA_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("yellow_nebula_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YELLOW_NEBULA_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("yellow_nebula_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(YELLOW_NEBULA_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YELLOW_NEBULA_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("yellow_nebula_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YELLOW_NEBULA_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("yellow_nebula_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistryEntry<Block> YELLOW_NEBULA_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("yellow_nebula_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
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

    public static final RegistryEntry<Block> YELLOW_NEBULA_LEAVES = ModBlock.BLOCK_REGISTRY.register("yellow_nebula_leaves", (settings) -> new NebulaLeaves(CommonColors.YELLOW, settings), BlockBehaviour.Properties.of()
            .noOcclusion()
            .randomTicks()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_YELLOW)
    );

    public static final RegistryEntry<Block> YELLOW_NEBULA_CORE = ModBlock.BLOCK_REGISTRY.register("yellow_nebula_core", settings -> new NebulaCore(ResourceKey.create(Registries.CONFIGURED_FEATURE,ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "yellow_nebula_trees")), BlockRegistry.getRaw(YELLOW_TENTACLE_FLOWER), settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .randomTicks()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_YELLOW)
    );

    public static void init() {};
}
