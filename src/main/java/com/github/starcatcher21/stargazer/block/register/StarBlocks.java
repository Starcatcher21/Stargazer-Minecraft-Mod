// TODO(Ravel): Failed to fully resolve file: null cannot be cast to non-null type com.intellij.psi.PsiClass
// TODO(Ravel): Failed to fully resolve file: null cannot be cast to non-null type com.intellij.psi.PsiClass
package com.github.starcatcher21.stargazer.block.register;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.starlib.Helpers;
import com.github.starcatcher21.stargazer.block.clases.CosmicFlower;
import com.github.starcatcher21.stargazer.block.clases.CustomSapling;
import com.github.starcatcher21.stargazer.block.clases.star.aurora.Aurora;
import com.github.starcatcher21.stargazer.block.clases.star.barrier.StarBarrierBlock;
import com.github.starcatcher21.stargazer.block.clases.star.border.BorderBlock;
import com.github.starcatcher21.stargazer.block.clases.star.cosmic.CosmicBlock;
import com.github.starcatcher21.stargazer.block.clases.star.leaves.StarLeaves;
import com.github.starcatcher21.stargazer.block.clases.star.log.StarLog;
import com.github.starcatcher21.stargazer.block.clases.star.log.StrippedStarLog;
import com.github.starcatcher21.stargazer.block.clases.star.star_display.StarDisplay;
import com.github.starcatcher21.stargazer.effects.StatusEffects;
import com.github.starcatcher21.stargazer.sound.SoundGroups;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.Direction;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class StarBlocks {
    public static final RegistrySupplier<Block> COSMIC_BLOCK = ModBlock.BLOCK_REGISTRY.register("cosmic_block", CosmicBlock::new, BlockBehaviour.Properties.of()
            .noOcclusion()
            .requiresCorrectToolForDrops()
            .strength(0.2f)
            .sound(SoundGroups.STAR)
            .pushReaction(PushReaction.BLOCK)
    );
    public static final RegistrySupplier<Block> STAR_BARRIER_BLOCK = ModBlock.BLOCK_REGISTRY.register("star_barrier_block", StarBarrierBlock::new, BlockBehaviour.Properties.of()
            .noOcclusion()
            .requiresCorrectToolForDrops()
            .sound(SoundGroups.STAR)
            .strength(0.2f)
            .pushReaction(PushReaction.BLOCK)
    );
    public static final RegistrySupplier<Block> BORDER_BLOCK = ModBlock.BLOCK_REGISTRY.register("border_block", BorderBlock::new, BlockBehaviour.Properties.of()
            .noOcclusion()
            .requiresCorrectToolForDrops()
            .forceSolidOn()
            .strength(0.2f)
            .pushReaction(PushReaction.BLOCK)
    );
    public static final RegistrySupplier<Block> STAR_LOG = ModBlock.BLOCK_REGISTRY.register("star_log", StarLog::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(blockState -> blockState.getValue(BlockStateProperties.AXIS).equals(Direction.Axis.Y) ? MapColor.SNOW : MapColor.COLOR_PURPLE)
    );
    public static final RegistrySupplier<Block> STRIPPED_STAR_LOG = ModBlock.BLOCK_REGISTRY.register("stripped_star_log", StrippedStarLog::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(DyeColor.BLACK)
    );
    public static final RegistrySupplier<Block> STAR_PLANKS = ModBlock.BLOCK_REGISTRY.register("star_planks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLACK)
    );
    public static final RegistrySupplier<Block> STAR_PLANKS_DOOR = ModBlock.BLOCK_REGISTRY.register("star_planks_door", (settings) -> new DoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistrySupplier<Block> STAR_PLANKS_TRAPDOOR = ModBlock.BLOCK_REGISTRY.register("star_planks_trapdoor", (settings) -> new TrapDoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );

    public static final RegistrySupplier<Block> STAR_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("star_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLACK)
    );
    public static final RegistrySupplier<Block> STAR_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("star_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(STAR_PLANKS.get().defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLACK)
    );
    public static final RegistrySupplier<Block> STAR_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("star_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLACK)
    );
    public static final RegistrySupplier<Block> STAR_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("star_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLACK)
    );
    public static final RegistrySupplier<Block> STAR_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("star_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(1.0F)
            .mapColor(MapColor.COLOR_BLACK)
    );
    public static final RegistrySupplier<Block> STAR_LEAVES = ModBlock.BLOCK_REGISTRY.register("star_leaves", StarLeaves::new, BlockBehaviour.Properties.of()
            .noOcclusion()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistrySupplier<Block> AURORA = ModBlock.BLOCK_REGISTRY.register("aurora", Aurora::new, BlockBehaviour.Properties.of()
            .noOcclusion()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_CYAN)
    );
    public static final RegistrySupplier<Block> STAR_SAPLING = ModBlock.BLOCK_REGISTRY.register("star_sapling", (BlockBehaviour.Properties settings) -> new CustomSapling(Helpers.configuredFeatureOf(Stargazer.MOD_ID, "star_trees"), settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.GRASS)
            .randomTicks()
            .instabreak()
    );
    public static final RegistrySupplier<Block> POTTED_STAR_SAPLING = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_star_sapling", settings -> new FlowerPotBlock(STAR_SAPLING.get(), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistrySupplier<Block> STAR_FLOWER = ModBlock.BLOCK_REGISTRY.register("star_flower", settings -> new CosmicFlower(StatusEffects.getHolder(StatusEffects.COSMO.get()), 5.0f, settings), BlockBehaviour.Properties.of()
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
    public static final RegistrySupplier<Block> POTTED_STAR_FLOWER = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_star_flower", settings -> new FlowerPotBlock(STAR_FLOWER.get(), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistrySupplier<Block> CELESTIAL_STAR_FLOWER = ModBlock.BLOCK_REGISTRY.register("celestial_star_flower", settings -> new CosmicFlower(StatusEffects.getHolder(StatusEffects.COSMO.get()), 5.0f, settings), BlockBehaviour.Properties.of()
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
    public static final RegistrySupplier<Block> POTTED_CELESTIAL_STAR_FLOWER = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_celestial_star_flower", settings -> new FlowerPotBlock(CELESTIAL_STAR_FLOWER.get(), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistrySupplier<Block> RED_STAR_BLOCK = ModBlock.BLOCK_REGISTRY.register("red_star_block", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.FIRE)
    );

    public static final RegistrySupplier<Block> BLUE_STAR_BLOCK = ModBlock.BLOCK_REGISTRY.register("blue_star_block", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.COLOR_CYAN)
    );

    public static final RegistrySupplier<Block> YELLOW_STAR_BLOCK = ModBlock.BLOCK_REGISTRY.register("yellow_star_block", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.COLOR_YELLOW)
    );

    public static final RegistrySupplier<Block> PURPLE_STAR_BLOCK = ModBlock.BLOCK_REGISTRY.register("purple_star_block", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(0.75f)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistrySupplier<Block> STAR_DISPLAY = ModBlock.BLOCK_REGISTRY.register("star_display", StarDisplay::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.METAL)
            .strength(0.175F)
    );
    public static void init() {
    }
}
