// TODO(Ravel): Failed to fully resolve file: null cannot be cast to non-null type com.intellij.psi.PsiClass
// TODO(Ravel): Failed to fully resolve file: null cannot be cast to non-null type com.intellij.psi.PsiClass
package com.github.starcatcher21.stargazer.block.register;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.starlib.Helpers;
import com.github.starcatcher21.stargazer.block.clases.CosmicFlower;
import com.github.starcatcher21.stargazer.block.clases.CustomLeaves;
import com.github.starcatcher21.stargazer.block.clases.CustomSapling;
import com.github.starcatcher21.stargazer.block.clases.moon.ForgetMeNow;
import com.github.starcatcher21.stargazer.block.clases.moon.MoonRock;
import com.github.starcatcher21.stargazer.block.clases.moon.log.MoonLog;
import com.github.starcatcher21.stargazer.block.clases.moon.log.StrippedMoonLog;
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

public class Darkness {
    public static final RegistryEntry<Block> DYLIUM = ModBlock.BLOCK_REGISTRY.register("dylium", MoonRock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.NYLIUM)
            .strength(0.5f)
            .randomTicks()
            .requiresCorrectToolForDrops()
            .strength(1.5F, 6.0F)
            .mapColor(MapColor.DEEPSLATE)
    );
    public static final RegistryEntry<Block> ROSE_OF_PAIN = ModBlock.BLOCK_REGISTRY.register("rose_of_pain", settings -> new CosmicFlower(MobEffects.DARKNESS, 5.0f, settings), BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_GRAY)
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
    public static final RegistryEntry<Block> POTTED_ROSE_OF_PAIN = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_rose_of_pain", settings -> new FlowerPotBlock(BlockRegistry.getRaw(ROSE_OF_PAIN), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistryEntry<Block> STRIPPED_LOG_OF_DARKNESS = ModBlock.BLOCK_REGISTRY.register("stripped_log_of_darkness", StrippedMoonLog::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> DARKNESS_SAPLING = ModBlock.BLOCK_REGISTRY.register("darkness_sapling", (BlockBehaviour.Properties settings) -> new CustomSapling(Helpers.configuredFeatureOf(Stargazer.MOD_ID, "darkness_trees"), settings), BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.GRASS)
            .randomTicks()
            .instabreak()
    );
    public static final RegistryEntry<Block> POTTED_DARKNESS_SAPLING = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_darkness_sapling", settings -> new FlowerPotBlock(BlockRegistry.getRaw(DARKNESS_SAPLING), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());
    public static final RegistryEntry<Block> LOG_OF_DARKNESS = ModBlock.BLOCK_REGISTRY.register("log_of_darkness", (settings) -> new MoonLog(BlockRegistry.getRaw(STRIPPED_LOG_OF_DARKNESS), settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.0F)
            .mapColor(blockState -> blockState.getValue(BlockStateProperties.AXIS).equals(Direction.Axis.Y) ? MapColor.DEEPSLATE : MapColor.COLOR_BLACK)
    );

    public static final RegistryEntry<Block> DARKNESS_LEAVES = ModBlock.BLOCK_REGISTRY.register("darkness_leaves", (settings) -> new CustomLeaves(CommonColors.BLACK, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .randomTicks()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.COLOR_BLACK)
    );

    public static final RegistryEntry<Block> DARKNESS_PLANKS = ModBlock.BLOCK_REGISTRY.register("darkness_planks", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> DARKNESS_PLANKS_DOOR = ModBlock.BLOCK_REGISTRY.register("darkness_planks_door", (settings) -> new DoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLACK)
    );
    public static final RegistryEntry<Block> DARKNESS_PLANKS_TRAPDOOR = ModBlock.BLOCK_REGISTRY.register("darkness_planks_trapdoor", (settings) -> new TrapDoorBlock(BlockSetType.OAK, (BlockBehaviour.Properties)  settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BLACK)
    );
    public static final RegistryEntry<Block> DARKNESS_PLANKS_SLAB = ModBlock.BLOCK_REGISTRY.register("darkness_planks_slab", SlabBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> DARKNESS_PLANKS_STAIRS = ModBlock.BLOCK_REGISTRY.register("darkness_planks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(BlockRegistry.getRaw(DARKNESS_PLANKS).defaultBlockState(), (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> DARKNESS_PLANKS_FENCE = ModBlock.BLOCK_REGISTRY.register("darkness_planks_fence", FenceBlock::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> DARKNESS_PLANKS_FENCE_GATE = ModBlock.BLOCK_REGISTRY.register("darkness_planks_fence_gate", (BlockBehaviour.Properties settings) -> new FenceGateBlock(WoodType.OAK, (BlockBehaviour.Properties)settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .mapColor(MapColor.COLOR_GRAY)
    );
    public static final RegistryEntry<Block> DARKNESS_PLANKS_BUTTON = ModBlock.BLOCK_REGISTRY.register("darkness_planks_button", (BlockBehaviour.Properties settings) -> new ButtonBlock(BlockSetType.OAK, 30, (BlockBehaviour.Properties) settings), BlockBehaviour.Properties.of()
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

    public static final RegistryEntry<Block> GRADI = ModBlock.BLOCK_REGISTRY.register("gradi", ForgetMeNow::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.SNOW)
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.PINK_PETALS)
            .pushReaction(PushReaction.DESTROY)
    );
    public static final RegistryEntry<Block> POTTED_GRADI = ModBlock.BLOCK_REGISTRY.registerWoItem("potted_gradi", (BlockBehaviour.Properties settings) -> new FlowerPotBlock(BlockRegistry.getRaw(GRADI), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static void init() {}
}
