package com.github.starcatcher21.stargazer.effects;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.starlib.registries.PotionRegistry;
import com.github.starcatcher21.starlib.registries.Registration;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.alchemy.Potion;
//? if neoforge {
import net.neoforged.bus.api.IEventBus;
//? }

public class Potions {
    public static final Registration<Potion> POTIONS =
            new Registration<>(Stargazer.MOD_ID, BuiltInRegistries.POTION);
    public static final PotionRegistry POTIONS_REGISTRY = new PotionRegistry(Stargazer.MOD_ID, POTIONS);

    public static final RegistryEntry<Potion> CosmoFeel =
            POTIONS_REGISTRY.register("cosmofeeling", StatusEffects.COSMO, 3600);
    public static final RegistryEntry<Potion> GlassHands =
            POTIONS_REGISTRY.register("glasshands", StatusEffects.GLASS, 3600);
    public static final RegistryEntry<Potion> Hydro =
            POTIONS_REGISTRY.register("hydrophobic", StatusEffects.HYDRO, 3600);


    public static void init(
            //? if neoforge {
            IEventBus modEventBus
            //? }
    ) {
        POTIONS.register(
                //? if neoforge {
                modEventBus
                //? }
        );
    }
}
