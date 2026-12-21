package com.github.starcatcher21.stargazer.block;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.block.clases.crystalizer.Crystalizer;
import com.github.starcatcher21.stargazer.block.clases.crystalizer.CrystalizerEntity;
import com.github.starcatcher21.stargazer.block.clases.energy.cables.BlueCableEntity;
import com.github.starcatcher21.stargazer.block.clases.energy.cables.PurpleCableEntity;
import com.github.starcatcher21.stargazer.block.clases.energy.cables.RedCableEntity;
import com.github.starcatcher21.stargazer.block.clases.energy.cables.YellowCableEntity;
import com.github.starcatcher21.stargazer.block.clases.energy.generators.StarGeneratorEntity;
import com.github.starcatcher21.stargazer.block.clases.energy.machines.NightWatcherEntity;
import com.github.starcatcher21.stargazer.block.clases.energy.machines.StarCrusherEntity;
import com.github.starcatcher21.stargazer.block.clases.eyes.eyejar.EyeJarEntity;
import com.github.starcatcher21.stargazer.block.clases.grave.GraveEntity;
import com.github.starcatcher21.stargazer.block.clases.moon.star_trap.StarTrapEntity;
import com.github.starcatcher21.stargazer.block.clases.negative.NegativeBlockEntity;
import com.github.starcatcher21.stargazer.block.clases.star.aurora.AuroraEntity;
import com.github.starcatcher21.stargazer.block.clases.star.barrier.StarBarrierBlockEntity;
import com.github.starcatcher21.stargazer.block.clases.star.border.BorderBlockEntity;
import com.github.starcatcher21.stargazer.block.clases.star.cosmic.CosmicBlockEntity;
import com.github.starcatcher21.stargazer.block.clases.star.leaves.StarLeavesEntity;
import com.github.starcatcher21.stargazer.block.clases.star.star_display.StarDisplayEntity;
import com.github.starcatcher21.stargazer.block.register.Energy;
import com.github.starcatcher21.stargazer.block.register.EyeBloodBlocks;
import com.github.starcatcher21.stargazer.block.register.MoonBlocks;
import com.github.starcatcher21.stargazer.block.register.StarBlocks;
import com.github.starcatcher21.starlib.blockitems.BlockEntityRegistry;
import com.github.starcatcher21.starlib.blockitems.BlockRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Collections;
import java.util.function.Supplier;

public class BlockTypes {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Stargazer.MOD_ID, Registries.BLOCK_ENTITY_TYPE);

    public static final BlockEntityRegistry BlockEntityRegistry = new BlockEntityRegistry(Stargazer.MOD_ID, BLOCK_ENTITIES);

    public static final RegistrySupplier<BlockEntityType<GraveEntity>> GRAVE =
            BlockEntityRegistry.register("grave", GraveEntity::new, ModBlock.GRAVE);

    public static final RegistrySupplier<BlockEntityType<CrystalizerEntity>> CRYSTALIZER =
            BlockEntityRegistry.register("crystalizer", CrystalizerEntity::new, MoonBlocks.CRYSTALIZER);

    public static final RegistrySupplier<BlockEntityType<StarGeneratorEntity>> STAR_GENERATOR =
            BlockEntityRegistry.register("stargenerator", StarGeneratorEntity::new, Energy.STARGENERATOR);

    public static final RegistrySupplier<BlockEntityType<NightWatcherEntity>> NIGHT_WATCHER =
            BlockEntityRegistry.register("night_watcher", NightWatcherEntity::new, Energy.NIGHT_WATCHER);

    public static final RegistrySupplier<BlockEntityType<StarCrusherEntity>> STAR_CRUSHER =
            BlockEntityRegistry.register("star_crusher", StarCrusherEntity::new, Energy.STAR_CRUSHER);

    public static final RegistrySupplier<BlockEntityType<YellowCableEntity>> YELLOW_CABLE =
            BlockEntityRegistry.register("yellowcable", YellowCableEntity::new, Energy.YELLOW_CABLE);

    public static final RegistrySupplier<BlockEntityType<BlueCableEntity>> BLUE_CABLE =
            BlockEntityRegistry.register("bluecable", BlueCableEntity::new, Energy.BLUE_CABLE);

    public static final RegistrySupplier<BlockEntityType<RedCableEntity>> RED_CABLE =
            BlockEntityRegistry.register("redcable", RedCableEntity::new, Energy.RED_CABLE);

    public static final RegistrySupplier<BlockEntityType<PurpleCableEntity>> PURPLE_CABLE =
            BlockEntityRegistry.register("purplecable", PurpleCableEntity::new, Energy.PURPLE_CABLE);

    public static final RegistrySupplier<BlockEntityType<NegativeBlockEntity>> NEGATIVE_BLOCK =
            BlockEntityRegistry.register("negativeblock", NegativeBlockEntity::new, ModBlock.NEGATIVE_BLOCK);

    public static final RegistrySupplier<BlockEntityType<CosmicBlockEntity>> COSMIC_BLOCK =
            BlockEntityRegistry.register("cosmicblock", CosmicBlockEntity::new, StarBlocks.COSMIC_BLOCK);

    public static final RegistrySupplier<BlockEntityType<StarLeavesEntity>> STAR_LEAVES =
            BlockEntityRegistry.register("star_leaves", StarLeavesEntity::new, StarBlocks.STAR_LEAVES);

    public static final RegistrySupplier<BlockEntityType<AuroraEntity>> AURORA =
            BlockEntityRegistry.register("aurora", AuroraEntity::new, StarBlocks.AURORA);

    public static final RegistrySupplier<BlockEntityType<StarBarrierBlockEntity>> STAR_BARRIER_BLOCK =
            BlockEntityRegistry.register("starbarrierblock", StarBarrierBlockEntity::new, StarBlocks.STAR_BARRIER_BLOCK);

    public static final RegistrySupplier<BlockEntityType<BorderBlockEntity>> BORDER_BLOCK =
            BlockEntityRegistry.register("borderblock", BorderBlockEntity::new, StarBlocks.BORDER_BLOCK);

    public static final RegistrySupplier<BlockEntityType<StarTrapEntity>> STAR_TRAP =
            BlockEntityRegistry.register("startrap", StarTrapEntity::new, MoonBlocks.STAR_TRAP);

    public static final RegistrySupplier<BlockEntityType<EyeJarEntity>> EYE_JAR =
            BlockEntityRegistry.register("eyejar", EyeJarEntity::new, EyeBloodBlocks.EYE_JAR);

    public static final RegistrySupplier<BlockEntityType<StarDisplayEntity>> STAR_DISPLAY =
            BlockEntityRegistry.register("stardisplay", StarDisplayEntity::new, StarBlocks.STAR_DISPLAY);

    public static void init() {
        BLOCK_ENTITIES.register();
    }
}
