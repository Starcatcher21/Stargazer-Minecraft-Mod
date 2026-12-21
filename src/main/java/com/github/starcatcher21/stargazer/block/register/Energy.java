package com.github.starcatcher21.stargazer.block.register;

import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.stargazer.block.clases.energy.cables.BlueCable;
import com.github.starcatcher21.stargazer.block.clases.energy.cables.PurpleCable;
import com.github.starcatcher21.stargazer.block.clases.energy.cables.RedCable;
import com.github.starcatcher21.stargazer.block.clases.energy.cables.YellowCable;
import com.github.starcatcher21.stargazer.block.clases.energy.generators.StarGenerator;
import com.github.starcatcher21.stargazer.block.clases.energy.machines.NightWatcher;
import com.github.starcatcher21.stargazer.block.clases.energy.machines.StarCrusher;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class Energy {
    public static final RegistrySupplier<Block> STARMACHINE_BLOCK = ModBlock.BLOCK_REGISTRY.register("star_machine_block", Block::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.METAL)
            .strength(0.75f)
            .mapColor(MapColor.COLOR_BLACK)
    );
    public static final RegistrySupplier<Block> STARGENERATOR = ModBlock.BLOCK_REGISTRY.register("star_generator", StarGenerator::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.METAL)
            .strength(0.75f)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistrySupplier<Block> YELLOW_CABLE = ModBlock.BLOCK_REGISTRY.register("yellow_cable", YellowCable::new, BlockBehaviour.Properties.of()
            .sound(SoundType.METAL)
            .dynamicShape()
            .noOcclusion()
            .strength(0.75f)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistrySupplier<Block> BLUE_CABLE = ModBlock.BLOCK_REGISTRY.register("blue_cable", BlueCable::new, BlockBehaviour.Properties.of()
            .sound(SoundType.METAL)
            .dynamicShape()
            .noOcclusion()
            .strength(0.75f)
            .mapColor(MapColor.COLOR_BLUE)
    );
    public static final RegistrySupplier<Block> RED_CABLE = ModBlock.BLOCK_REGISTRY.register("red_cable", RedCable::new, BlockBehaviour.Properties.of()
            .sound(SoundType.METAL)
            .dynamicShape()
            .noOcclusion()
            .strength(0.75f)
            .mapColor(MapColor.COLOR_RED)
    );
    public static final RegistrySupplier<Block> PURPLE_CABLE = ModBlock.BLOCK_REGISTRY.register("purple_cable", PurpleCable::new, BlockBehaviour.Properties.of()
            .sound(SoundType.METAL)
            .dynamicShape()
            .noOcclusion()
            .strength(0.75f)
            .mapColor(MapColor.COLOR_PURPLE)
    );
    public static final RegistrySupplier<Block> NIGHT_WATCHER = ModBlock.BLOCK_REGISTRY.register("night_watcher", NightWatcher::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.METAL)
            .strength(0.75f)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static final RegistrySupplier<Block> STAR_CRUSHER = ModBlock.BLOCK_REGISTRY.register("star_crusher", StarCrusher::new, BlockBehaviour.Properties.of()
            .forceSolidOn()
            .sound(SoundType.METAL)
            .strength(0.75f)
            .mapColor(MapColor.COLOR_YELLOW)
    );
    public static void init() {}
}
