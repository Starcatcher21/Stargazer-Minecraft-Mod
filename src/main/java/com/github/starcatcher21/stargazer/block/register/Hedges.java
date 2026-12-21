package com.github.starcatcher21.stargazer.block.register;

import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.stargazer.block.clases.Hedge;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;


public class Hedges {
    public static final RegistrySupplier<Block> OAK_HEDGE = ModBlock.BLOCK_REGISTRY.register("oak_hedge", settings -> new Hedge(() -> Blocks.OAK_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> BIRCH_HEDGE = ModBlock.BLOCK_REGISTRY.register("birch_hedge", settings -> new Hedge(() -> Blocks.BIRCH_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> ACACIA_HEDGE = ModBlock.BLOCK_REGISTRY.register("acacia_hedge", settings -> new Hedge(() -> Blocks.ACACIA_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> CHERRY_HEDGE = ModBlock.BLOCK_REGISTRY.register("cherry_hedge", settings -> new Hedge(() -> Blocks.CHERRY_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> JUNGLE_HEDGE = ModBlock.BLOCK_REGISTRY.register("jungle_hedge", settings -> new Hedge(() -> Blocks.JUNGLE_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> MANGROVE_HEDGE = ModBlock.BLOCK_REGISTRY.register("mangrove_hedge", settings -> new Hedge(() -> Blocks.MANGROVE_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> SPRUCE_HEDGE = ModBlock.BLOCK_REGISTRY.register("spruce_hedge", settings -> new Hedge(() -> Blocks.SPRUCE_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> DARK_OAK_HEDGE = ModBlock.BLOCK_REGISTRY.register("dark_oak_hedge", settings -> new Hedge(() -> Blocks.DARK_OAK_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    //? if >= 26.2 {
    /*public static final RegistrySupplier<Block> PALE_HEDGE = ModBlock.BLOCK_REGISTRY.register("pale_oak_hedge", settings -> new Hedge(() -> Blocks.PALE_OAK_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    *///? }
    public static final RegistrySupplier<Block> MOON_HEDGE = ModBlock.BLOCK_REGISTRY.register("moon_hedge", settings -> new Hedge(MoonBlocks.MOON_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> CURVE_HEDGE = ModBlock.BLOCK_REGISTRY.register("curve_hedge", settings -> new Hedge(MoonBlocks.CURVE_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> STAR_HEDGE = ModBlock.BLOCK_REGISTRY.register("star_hedge", settings -> new Hedge(StarBlocks.STAR_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> DARKNESS_HEDGE = ModBlock.BLOCK_REGISTRY.register("darkness_hedge", settings -> new Hedge(Darkness.DARKNESS_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> YERI_HEDGE = ModBlock.BLOCK_REGISTRY.register("yeri_hedge", settings -> new Hedge(RedOrbBlocks.YERI_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistrySupplier<Block> FULL_MOON_HEDGE = ModBlock.BLOCK_REGISTRY.register("full_moon_hedge", settings -> new Hedge(MoonBlocks.FULL_MOON_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.SNOW)
    );
    public static final RegistrySupplier<Block> SPIRO_HEDGE = ModBlock.BLOCK_REGISTRY.register("spiro_hedge", settings -> new Hedge(RedOrbBlocks.SPIRO_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PINK)
    );
    public static final RegistrySupplier<Block> TRUNN_HEDGE = ModBlock.BLOCK_REGISTRY.register("trunn_hedge", settings -> new Hedge(Wander.TRUNN_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PINK)
    );
    public static final RegistrySupplier<Block> UMBRELLA_HEDGE = ModBlock.BLOCK_REGISTRY.register("umbrella_hedge", settings -> new Hedge(Wander.UMBRELLA_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_BROWN)
    );
    public static final RegistrySupplier<Block> FUZZY_HEDGE = ModBlock.BLOCK_REGISTRY.register("fuzzy_hedge", settings -> new Hedge(MoonBlocks.FUZZY_LEAVES, settings), BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.WOOD)
            .randomTicks()
            .strength(2.0F)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static void init() {
    }
}
