package com.github.starcatcher21.stargazer.effects;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.starlib.registries.Registration;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import com.github.starcatcher21.starlib.registries.StatusEffectsRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
//? if neoforge {
import net.neoforged.bus.api.IEventBus;
//? }

public class StatusEffects {
    public static final Registration<MobEffect> EFFECTS = new Registration<MobEffect>(Stargazer.MOD_ID, BuiltInRegistries.MOB_EFFECT);
    public static final StatusEffectsRegistry STATUS_EFFECTS_REGISTRY = new StatusEffectsRegistry(Stargazer.MOD_ID, EFFECTS);

    public static RegistryEntry<MobEffect> HYDRO = STATUS_EFFECTS_REGISTRY.register("hydrophobic", new Hydrophobic(MobEffectCategory.HARMFUL, 521));
    public static RegistryEntry<MobEffect> COSMO = STATUS_EFFECTS_REGISTRY.register("cosmofeeling", new CosmoFeeling(MobEffectCategory.BENEFICIAL, 3500));
    public static RegistryEntry<MobEffect> GLASS = STATUS_EFFECTS_REGISTRY.register("glasshands", new GlassHands(MobEffectCategory.HARMFUL, 60460));

    public static void init(
            //? if neoforge {
            IEventBus modEventBus
            //? }
    ) {
        EFFECTS.register(
                //? if neoforge {
                modEventBus
                //? }
        );
    }
}
