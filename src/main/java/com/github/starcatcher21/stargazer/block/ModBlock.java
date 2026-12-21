package com.github.starcatcher21.stargazer.block;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.block.clases.*;
import com.github.starcatcher21.stargazer.block.clases.grave.Grave;
import com.github.starcatcher21.stargazer.block.clases.negative.NegativeBlock;
import com.github.starcatcher21.stargazer.block.clases.teleporter.CopperTeleporter;
import com.github.starcatcher21.stargazer.block.clases.teleporter.DarkTeleporter;
import com.github.starcatcher21.stargazer.block.clases.teleporter.EndTeleporter;
import com.github.starcatcher21.stargazer.block.clases.teleporter.RedTeleporter;
import com.github.starcatcher21.stargazer.block.register.*;
import com.github.starcatcher21.stargazer.item.ModItems;
import com.github.starcatcher21.starlib.blockitems.BlockRegistry;
import com.mojang.serialization.MapCodec;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

import static com.github.starcatcher21.stargazer.block.register.MoonBlocks.COLORED_PLANKS;

public class ModBlock {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Stargazer.MOD_ID, Registries.BLOCK);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Stargazer.MOD_ID, Registries.ITEM);
    public static final BlockRegistry BLOCK_REGISTRY = new BlockRegistry(Stargazer.MOD_ID, BLOCKS, ITEMS);

    public static final RegistrySupplier<Block> GRAVE = BLOCK_REGISTRY.register("grave", Grave::new, BlockBehaviour.Properties.of()
            .strength(1.0f)
            .noOcclusion()
            .sound(SoundType.STONE)
            .pushReaction(PushReaction.DESTROY)
    );

    public static final RegistrySupplier<Block> NEGATIVE_BLOCK = BLOCK_REGISTRY.register("negative_block", NegativeBlock::new, BlockBehaviour.Properties.of()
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

    public static final RegistrySupplier<Block> INFESTED_CALCITE = BLOCK_REGISTRY.register("infested_calcite", InfestedCalcite::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_PURPLE)
            .strength(1.4f)
            .randomTicks()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
    );

    public static final RegistrySupplier<Block> BONE_LEAVES = BLOCK_REGISTRY.register("bone_leaves", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .sound(SoundType.GRASS)
            .strength(0.2F)
            .mapColor(MapColor.SNOW)
    );

    public static final RegistrySupplier<Block> BONEFLOWER = BLOCK_REGISTRY.register("boneflower", settings -> new CosmicFlower(MobEffects.BLINDNESS, 5.0f, settings), BlockBehaviour.Properties.of()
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

    public static final RegistrySupplier<Block> POTTED_BONEFLOWER = BLOCK_REGISTRY.registerWoItem("potted_boneflower", settings -> new FlowerPotBlock(BlockRegistry.getRaw(BONEFLOWER), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion());

    public static final RegistrySupplier<Block> COPPER_TELEPORTER = BLOCK_REGISTRY.registerWoItem("copper_teleporter", CopperTeleporter::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .requiresCorrectToolForDrops().strength(2.0f, 40.0f)
            .noOcclusion()
            .sound(SoundType.COPPER)
    );

    public static final RegistrySupplier<Block> DARK_TELEPORTER = BLOCK_REGISTRY.registerWoItem("dark_teleporter", DarkTeleporter::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .requiresCorrectToolForDrops().strength(2.0f, 40.0f)
            .noOcclusion()
            .sound(SoundType.NETHER_BRICKS)
    );

    public static final RegistrySupplier<Block> END_TELEPORTER = BLOCK_REGISTRY.registerWoItem("end_teleporter", EndTeleporter::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .requiresCorrectToolForDrops().strength(2.0f, 40.0f)
            .noOcclusion()
            .sound(SoundType.STONE)
    );

    public static final RegistrySupplier<Block> RED_TELEPORTER = BLOCK_REGISTRY.registerWoItem("red_teleporter", RedTeleporter::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .requiresCorrectToolForDrops().strength(2.0f, 40.0f)
            .noOcclusion()
            .sound(SoundType.STONE)
    );

    public static final RegistrySupplier<Block> SPRINKLER = BLOCK_REGISTRY.register("sprinkler", Sprinkler::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .requiresCorrectToolForDrops().strength(2.0f, 40.0f)
            .sound(SoundType.METAL)
    );

    public static final RegistrySupplier<Block> MOON_WELDER = BLOCK_REGISTRY.register("moon_welder", MoonWelder::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .noOcclusion()
            .requiresCorrectToolForDrops().strength(2.0f, 2.0f)
            .sound(SoundType.METAL)
    );

    public static final RegistrySupplier<Block> AMETHYST_DUST_BLOCK = BLOCK_REGISTRY.register("amethyst_dust_block", properties -> /*? if >= 26.2 { *//*new SandBlock(new ColorRGBA(0x8B5DCAFF), properties) *//*? } else { */ new FallingBlock(properties) {
                @Override
                protected MapCodec<? extends FallingBlock> codec() {
                    return simpleCodec(c -> this);
                }
            } /*? } */, BlockBehaviour.Properties.of()
            .sound(SoundType.SAND)
    );
    public static final RegistrySupplier<Block> PURE_AMETHYST_DUST_BLOCK = BLOCK_REGISTRY.register("pure_amethyst_dust_block", properties -> /*? if >= 26.2 { *//*new SandBlock(new ColorRGBA(0x8B5DCAFF), properties) *//*? } else { */ new FallingBlock(properties) {
                @Override
                protected MapCodec<? extends FallingBlock> codec() {
                    return simpleCodec(c -> this);
                }
            } /*? } */, BlockBehaviour.Properties.of()
            .sound(SoundType.SAND)
    );
    public static final RegistrySupplier<Block> AMETHYST_BRICKS = BLOCK_REGISTRY.register("amethyst_bricks", Block::new, BlockBehaviour.Properties.of()
            .sound(SoundType.AMETHYST)
            .requiresCorrectToolForDrops()
            .mapColor(MapColor.COLOR_PURPLE)
            .strength(1.5F)
    );
    public static final RegistrySupplier<Block> SPACE_JAM_BLOCK = BLOCK_REGISTRY.register("space_jam_block", SpaceJamBlock::new, BlockBehaviour.Properties.of()
            .noOcclusion()
            .instabreak()
            .sound(SoundType.HONEY_BLOCK)
    );
    public static final RegistrySupplier<Block> UNTITLED = BLOCK_REGISTRY.register("untitled", Block::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_PINK)
            .strength(1.5F)
    );

    public static void init() {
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

        ModFluids.init();

        BLOCKS.register();
        ITEMS.register();

        COLORED_PLANKS.put(ModItems.RED_STAR, MoonBlocks.RED_MOON_PLANKS);
        COLORED_PLANKS.put(ModItems.BLUE_STAR, MoonBlocks.BLUE_MOON_PLANKS);
        COLORED_PLANKS.put(ModItems.YELLOW_STAR, MoonBlocks.YELLOW_MOON_PLANKS);
        COLORED_PLANKS.put(ModItems.PURPLE_STAR, MoonBlocks.PURPLE_MOON_PLANKS);
    }
}
