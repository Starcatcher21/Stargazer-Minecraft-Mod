package com.github.starcatcher21.stargazer.particle;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.starlib.registries.ParticlesRegistry;
import com.github.starcatcher21.starlib.registries.Registration;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
//? if neoforge {
import net.neoforged.bus.api.IEventBus;
//? }

import java.util.function.Supplier;

public class Particles {

    public static final Registration<ParticleType<?>> PARTICLES =
            new Registration<ParticleType<?>>(Stargazer.MOD_ID, BuiltInRegistries.PARTICLE_TYPE);
    public static final ParticlesRegistry PARTICLE_REGISTRY =
            new ParticlesRegistry(Stargazer.MOD_ID, PARTICLES);

    // Simple particles
    public static final RegistryEntry<SimpleParticleType> YELLOW_STAR =
            PARTICLE_REGISTRY.register("yellow_star", new SimpleParticleType(false) {});
    public static final RegistryEntry<SimpleParticleType> RED_STAR =
            PARTICLE_REGISTRY.register("red_star", new SimpleParticleType(false) {});
    public static final RegistryEntry<SimpleParticleType> BLUE_STAR =
            PARTICLE_REGISTRY.register("blue_star", new SimpleParticleType(false) {});
    public static final RegistryEntry<SimpleParticleType> PURPLE_STAR =
            PARTICLE_REGISTRY.register("purple_star", new SimpleParticleType(false) {});
    public static final RegistryEntry<SimpleParticleType> STAR =
            PARTICLE_REGISTRY.register("star", new SimpleParticleType(false) {});

    // Complex particle (Tinted Star) implemented by extending ParticleType inline
    public static final RegistryEntry<ParticleType<ColorParticleOption>> TINTED_STAR =
            PARTICLE_REGISTRY.register("tinted_star", new ParticleType<ColorParticleOption>(false) {
                @Override
                public MapCodec<ColorParticleOption> codec() {
                    return ColorParticleOption.codec(this);
                }

                @Override
                public StreamCodec<? super RegistryFriendlyByteBuf, ColorParticleOption> streamCodec() {
                    return ColorParticleOption.streamCodec(this);
                }
            });

    public static void init(
            //? if neoforge {
            IEventBus modEventBus
            //? }
    ) {
        PARTICLES.register(
                //? if neoforge {
                modEventBus
                //? }
        );
    }
}
