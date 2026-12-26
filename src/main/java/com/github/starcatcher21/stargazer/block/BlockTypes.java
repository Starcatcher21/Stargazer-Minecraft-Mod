package com.github.starcatcher21.stargazer.block;

import com.github.starcatcher21.stargazer.Stargazer;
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
import com.github.starcatcher21.starlib.registries.BlockEntityRegistry;
import com.github.starcatcher21.starlib.registries.Registration;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
//? if neoforge {
import net.neoforged.bus.api.IEventBus;
//? }

import java.util.Collections;

public class BlockTypes {
    public static final Registration<BlockEntityType<?>> BLOCK_ENTITIES =
        new Registration<BlockEntityType<?>>(Stargazer.MOD_ID, BuiltInRegistries.BLOCK_ENTITY_TYPE);

    private static final BlockEntityRegistry BlockEntityRegistry = new BlockEntityRegistry(Stargazer.MOD_ID, BLOCK_ENTITIES);

    public static final RegistryEntry<BlockEntityType<GraveEntity>> GRAVE =
            BlockEntityRegistry.register("grave", GraveEntity::new, ModBlock.GRAVE);

    public static final RegistryEntry<BlockEntityType<CrystalizerEntity>> CRYSTALIZER =
            BlockEntityRegistry.register("crystalizer", CrystalizerEntity::new, MoonBlocks.CRYSTALIZER);

    public static final RegistryEntry<BlockEntityType<StarGeneratorEntity>> STAR_GENERATOR =
            BlockEntityRegistry.register("stargenerator", StarGeneratorEntity::new, Energy.STARGENERATOR);

    public static final RegistryEntry<BlockEntityType<NightWatcherEntity>> NIGHT_WATCHER =
            BlockEntityRegistry.register("night_watcher", NightWatcherEntity::new, Energy.NIGHT_WATCHER);

    public static final RegistryEntry<BlockEntityType<StarCrusherEntity>> STAR_CRUSHER =
            BlockEntityRegistry.register("star_crusher", StarCrusherEntity::new, Energy.STAR_CRUSHER);

    public static final RegistryEntry<BlockEntityType<YellowCableEntity>> YELLOW_CABLE =
            BlockEntityRegistry.register("yellowcable", YellowCableEntity::new, Energy.YELLOW_CABLE);

    public static final RegistryEntry<BlockEntityType<BlueCableEntity>> BLUE_CABLE =
            BlockEntityRegistry.register("bluecable", BlueCableEntity::new, Energy.BLUE_CABLE);

    public static final RegistryEntry<BlockEntityType<RedCableEntity>> RED_CABLE =
            BlockEntityRegistry.register("redcable", RedCableEntity::new, Energy.RED_CABLE);

    public static final RegistryEntry<BlockEntityType<PurpleCableEntity>> PURPLE_CABLE =
            BlockEntityRegistry.register("purplecable", PurpleCableEntity::new, Energy.PURPLE_CABLE);

    public static final RegistryEntry<BlockEntityType<NegativeBlockEntity>> NEGATIVE_BLOCK =
            BlockEntityRegistry.register("negativeblock", NegativeBlockEntity::new, ModBlock.NEGATIVE_BLOCK);

    public static final RegistryEntry<BlockEntityType<CosmicBlockEntity>> COSMIC_BLOCK =
            BlockEntityRegistry.register("cosmicblock", CosmicBlockEntity::new, StarBlocks.COSMIC_BLOCK);

    public static final RegistryEntry<BlockEntityType<StarLeavesEntity>> STAR_LEAVES =
            BlockEntityRegistry.register("star_leaves", StarLeavesEntity::new, StarBlocks.STAR_LEAVES);

    public static final RegistryEntry<BlockEntityType<AuroraEntity>> AURORA =
            BlockEntityRegistry.register("aurora", AuroraEntity::new, StarBlocks.AURORA);

    public static final RegistryEntry<BlockEntityType<StarBarrierBlockEntity>> STAR_BARRIER_BLOCK =
            BlockEntityRegistry.register("starbarrierblock", StarBarrierBlockEntity::new, StarBlocks.STAR_BARRIER_BLOCK);

    public static final RegistryEntry<BlockEntityType<BorderBlockEntity>> BORDER_BLOCK =
            BlockEntityRegistry.register("borderblock", BorderBlockEntity::new, StarBlocks.BORDER_BLOCK);

    public static final RegistryEntry<BlockEntityType<StarTrapEntity>> STAR_TRAP =
            BlockEntityRegistry.register("startrap", StarTrapEntity::new, MoonBlocks.STAR_TRAP);

    public static final RegistryEntry<BlockEntityType<EyeJarEntity>> EYE_JAR =
            BlockEntityRegistry.register("eyejar", EyeJarEntity::new, EyeBloodBlocks.EYE_JAR);

    public static final RegistryEntry<BlockEntityType<StarDisplayEntity>> STAR_DISPLAY =
            BlockEntityRegistry.register("stardisplay", StarDisplayEntity::new, StarBlocks.STAR_DISPLAY);

    public static void init(
            //? if neoforge {
            IEventBus modEventBus
            //? }
    ) {
        BLOCK_ENTITIES.register(
                //? if neoforge {
                modEventBus
                //? }
        );
    }
}
