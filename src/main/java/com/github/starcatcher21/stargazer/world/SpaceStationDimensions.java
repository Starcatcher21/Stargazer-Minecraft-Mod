package com.github.starcatcher21.stargazer.world;

import com.github.starcatcher21.stargazer.Stargazer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public class SpaceStationDimensions {
    public static final int POOL_SIZE = 64;

    public static ResourceKey<Level> keyFor(int index) {
        return ResourceKey.create(
                Registries.DIMENSION,
                ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "space_station_" + index)
        );
    }

    public static boolean isPocketDimension(ResourceKey<Level> key) {
        return key.location().getNamespace().equals(Stargazer.MOD_ID)
                && key.location().getPath().startsWith("space_station_");
    }
    public static void init() {
        for (int i = 0; i < POOL_SIZE; i++) {
            keyFor(i);
        }
    }
}
