package com.github.starcatcher21.stargazer.nbt;

import com.github.starcatcher21.stargazer.Stargazer;

import com.github.starcatcher21.starlib.registries.DataComponentTypeRegistry;
import com.github.starcatcher21.starlib.registries.Registration;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
//? if neoforge {
import net.neoforged.bus.api.IEventBus;
//? }

public class ComponentTypes {
    public static final Registration<DataComponentType<?>> DATA_COMPONENTS =
            new Registration<DataComponentType<?>>(Stargazer.MOD_ID, BuiltInRegistries.DATA_COMPONENT_TYPE);
    public static final DataComponentTypeRegistry DATA_COMPONENT_TYPE_REGISTRY = new DataComponentTypeRegistry(Stargazer.MOD_ID, DATA_COMPONENTS);

    public static final RegistryEntry<DataComponentType<StarPatternsComponent>> STAR_PATTERNS =
            DATA_COMPONENT_TYPE_REGISTRY.register("star_patterns", DataComponentType.<StarPatternsComponent>builder()
                    .persistent(StarPatternsComponent.CODEC)
                    .networkSynchronized(StarPatternsComponent.PACKET_CODEC)
                    .cacheEncoding()
                    .build()
            );

    public static void init(
            //? if neoforge {
            IEventBus modEventBus
            //? }
    ) {
        DATA_COMPONENTS.register(
                //? if neoforge {
                modEventBus
                //? }
        );
    }
}
