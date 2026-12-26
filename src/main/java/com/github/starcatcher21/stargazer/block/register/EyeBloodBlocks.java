package com.github.starcatcher21.stargazer.block.register;

import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.stargazer.block.clases.CustomLeaves;
import com.github.starcatcher21.stargazer.block.clases.eyes.EyeFern;
import com.github.starcatcher21.stargazer.block.clases.eyes.EyeLog;
import com.github.starcatcher21.stargazer.block.clases.eyes.Eyes;
import com.github.starcatcher21.stargazer.block.clases.eyes.StrippedEyeLog;
import com.github.starcatcher21.stargazer.block.clases.eyes.eyejar.EyeJar;
import com.github.starcatcher21.starlib.registries.BlockRegistry;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.core.Direction;
import net.minecraft.util.CommonColors;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class EyeBloodBlocks {

    public static final RegistryEntry<Block> STRIPPED_EYE_LOG = ModBlock.BLOCK_REGISTRY.register("stripped_eye_log", StrippedEyeLog::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.15F)
            .mapColor(MapColor.SAND)
    );
    public static final RegistryEntry<Block> EYE_LOG = ModBlock.BLOCK_REGISTRY.register("eye_log", (settings) -> new EyeLog(BlockRegistry.getRaw(STRIPPED_EYE_LOG), settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .strength(2.15F)
            .randomTicks()
            .mapColor(blockState -> blockState.getValue(BlockStateProperties.AXIS).equals(Direction.Axis.Y) ? MapColor.COLOR_YELLOW : MapColor.SNOW)
    );

    public static final RegistryEntry<Block> EYE_LEAVES = ModBlock.BLOCK_REGISTRY.register("eye_leaves", (settings) -> new CustomLeaves(CommonColors.RED, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.GRASS)
            .strength(0.175F)
            .mapColor(MapColor.COLOR_RED)
    );

    public static final RegistryEntry<Block> EYE_JAR = ModBlock.BLOCK_REGISTRY.register("eye_jar", EyeJar::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.GRASS)
            .strength(0.175F)
    );

    public static final RegistryEntry<Block> EYE_FERN = ModBlock.BLOCK_REGISTRY.register("eye_fern", EyeFern::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.FIRE)
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .instabreak()
            .randomTicks()
            .sound(SoundType.GRASS)
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
    );

    public static final RegistryEntry<Block> EYES = ModBlock.BLOCK_REGISTRY.register("eyes", Eyes::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.NETHER)
            //? if >= 26.2 {
            /*.noCollision()
             *///? } else {
            .noCollission()
            //? }
            .sound(SoundType.PINK_PETALS)
            .pushReaction(PushReaction.DESTROY)
    );

    public static void init() {}
}
