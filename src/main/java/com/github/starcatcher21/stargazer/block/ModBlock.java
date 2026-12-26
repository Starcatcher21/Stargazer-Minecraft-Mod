package com.github.starcatcher21.stargazer.block;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.block.clases.*;
import com.github.starcatcher21.stargazer.block.clases.grave.Grave;
import com.github.starcatcher21.stargazer.block.clases.negative.NegativeBlock;
import com.github.starcatcher21.stargazer.block.clases.teleporter.*;
import com.github.starcatcher21.stargazer.block.register.*;
import com.github.starcatcher21.stargazer.item.ModItems;
import com.github.starcatcher21.starlib.registries.BlockRegistry;
import com.github.starcatcher21.starlib.registries.Registration;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
//? if neoforge {
import net.neoforged.bus.api.IEventBus;
//? }

import static com.github.starcatcher21.stargazer.block.register.MoonBlocks.COLORED_PLANKS;

public class ModBlock {

    public static final Registration<Block> BLOCKS = new Registration<>(Stargazer.MOD_ID, BuiltInRegistries.BLOCK);
    public static final Registration<Item> ITEMS = new Registration<>(Stargazer.MOD_ID, BuiltInRegistries.ITEM);
    public static final BlockRegistry BLOCK_REGISTRY = new BlockRegistry(Stargazer.MOD_ID, BLOCKS, ITEMS);

    public static final RegistryEntry<Block> GRAVE = BLOCK_REGISTRY.register("grave", Grave::new, BlockBehaviour.Properties.of()
            .strength(1.0f)
            .noOcclusion()
            .sound(SoundType.STONE)
            .pushReaction(PushReaction.DESTROY)
    );

    public static final RegistryEntry<Block> NEGATIVE_BLOCK = BLOCK_REGISTRY.register("negative_block", NegativeBlock::new, BlockBehaviour.Properties.of()
            .noOcclusion()
            //? if >= 26.2 {
            /*.noCollision()
            *///? } else {
            .noCollission()
            //? }
            .requiresCorrectToolForDrops()
            .strength(0.2f)
            .pushReaction(PushReaction.BLOCK)
    );

    public static final RegistryEntry<Block> INFESTED_CALCITE = BLOCK_REGISTRY.register("infested_calcite", InfestedCalcite::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_PURPLE)
            .strength(1.4f)
            .randomTicks()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
    );

    public static final RegistryEntry<Block> BONE_LEAVES = BLOCK_REGISTRY.register("bone_leaves", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.SNOW)
    );

    public static final RegistryEntry<Block> BONEFLOWER = BLOCK_REGISTRY.register("boneflower", settings -> new CosmicFlower(MobEffects.BLINDNESS, 5.0f, settings), BlockBehaviour.Properties.of()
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

    public static final RegistryEntry<Block> POTTED_BONEFLOWER = BLOCK_REGISTRY.registerWoItem("potted_boneflower", settings -> new FlowerPotBlock(BlockRegistry.getRaw(BONEFLOWER), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistryEntry<Block> COPPER_TELEPORTER = BLOCK_REGISTRY.registerWoItem("copper_teleporter", CopperTeleporter::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .requiresCorrectToolForDrops().strength(2.0f, 40.0f)
            .noOcclusion()
            .sound(SoundType.COPPER)
    );

    public static final RegistryEntry<Block> DARK_TELEPORTER = BLOCK_REGISTRY.registerWoItem("dark_teleporter", DarkTeleporter::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .requiresCorrectToolForDrops().strength(2.0f, 40.0f)
            .noOcclusion()
            .sound(SoundType.NETHER_BRICKS)
    );

    public static final RegistryEntry<Block> END_TELEPORTER = BLOCK_REGISTRY.registerWoItem("end_teleporter", EndTeleporter::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .requiresCorrectToolForDrops().strength(2.0f, 40.0f)
            .noOcclusion()
            .sound(SoundType.STONE)
    );
    public static final RegistryEntry<Block> SPACE_STATION_TELEPORTER = BLOCK_REGISTRY.registerWoItem("space_station_teleporter", SpaceStationTeleporter::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .requiresCorrectToolForDrops().strength(2.0f, 40.0f)
            .noOcclusion()
            .sound(SoundType.STONE)
    );

    public static final RegistryEntry<Block> RED_TELEPORTER = BLOCK_REGISTRY.registerWoItem("red_teleporter", RedTeleporter::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .requiresCorrectToolForDrops().strength(2.0f, 40.0f)
            .noOcclusion()
            .sound(SoundType.STONE)
    );

    public static final RegistryEntry<Block> SPRINKLER = BLOCK_REGISTRY.register("sprinkler", Sprinkler::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .requiresCorrectToolForDrops().strength(2.0f, 40.0f)
            .sound(SoundType.METAL)
    );

    public static final RegistryEntry<Block> MOON_WELDER = BLOCK_REGISTRY.register("moon_welder", MoonWelder::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .requiresCorrectToolForDrops().strength(2.0f, 2.0f)
            .sound(SoundType.METAL)
    );

    public static final RegistryEntry<Block> AMETHYST_DUST_BLOCK = BLOCK_REGISTRY.register("amethyst_dust_block", properties -> /*? if >= 26.2 { *//*new SandBlock(new ColorRGBA(0x8B5DCAFF), properties) *//*? } else { */ new FallingBlock(properties) {
                @Override
                protected MapCodec<? extends FallingBlock> codec() {
                    return simpleCodec(c -> this);
                }
            } /*? } */, BlockBehaviour.Properties.of()
            .sound(SoundType.SAND)
    );
    public static final RegistryEntry<Block> PURE_AMETHYST_DUST_BLOCK = BLOCK_REGISTRY.register("pure_amethyst_dust_block", properties -> /*? if >= 26.2 { *//*new SandBlock(new ColorRGBA(0x8B5DCAFF), properties) *//*? } else { */ new FallingBlock(properties) {
                @Override
                protected MapCodec<? extends FallingBlock> codec() {
                    return simpleCodec(c -> this);
                }
            } /*? } */, BlockBehaviour.Properties.of()
            .sound(SoundType.SAND)
    );
    public static final RegistryEntry<Block> AMETHYST_BRICKS = BLOCK_REGISTRY.register("amethyst_bricks", Block::new, BlockBehaviour.Properties.of()
            .sound(SoundType.AMETHYST)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.COLOR_PURPLE)
            .strength(1.5F)
    );
    public static final RegistryEntry<Block> SPACE_JAM_BLOCK = BLOCK_REGISTRY.register("space_jam_block", SpaceJamBlock::new, BlockBehaviour.Properties.of()
            .noOcclusion()
            .instabreak()
            .sound(SoundType.HONEY_BLOCK)
    );
    public static final RegistryEntry<Block> UNTITLED = BLOCK_REGISTRY.register("untitled", Block::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_PINK)
            .strength(1.5F)
    );

    public static void init(
            //? if neoforge {
            IEventBus modEventBus
            //? }
    ) {
        MoonBlocks.init();
        StarBlocks.init();
        EyeBloodBlocks.init();
        Crops.init();
        Darkness.init();
        Nebulas.init();
        Chess.init();
        RedOrbBlocks.init();
        Hedges.init();
        Wander.init();
        Energy.init();
        SpaceStation.init();

        BLOCKS.register(
                //? if neoforge {
                modEventBus
                //? }
        );
        ITEMS.register(
                //? if neoforge {
                modEventBus
                //? }
        );

        COLORED_PLANKS.put(ModItems.RED_STAR, MoonBlocks.RED_MOON_PLANKS);
        COLORED_PLANKS.put(ModItems.BLUE_STAR, MoonBlocks.BLUE_MOON_PLANKS);
        COLORED_PLANKS.put(ModItems.YELLOW_STAR, MoonBlocks.YELLOW_MOON_PLANKS);
        COLORED_PLANKS.put(ModItems.PURPLE_STAR, MoonBlocks.PURPLE_MOON_PLANKS);
    }
}
