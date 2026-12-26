package com.github.starcatcher21.stargazer.sound;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import com.github.starcatcher21.starlib.registries.SoundEventRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import com.github.starcatcher21.starlib.registries.Registration;
import net.minecraft.sounds.SoundEvent;
//? if neoforge {
import net.neoforged.bus.api.IEventBus;
//? }

import java.util.function.Supplier;

public class SoundEffects {
    public static final Registration<SoundEvent> SOUND_EVENTS =
            new Registration<>(Stargazer.MOD_ID, BuiltInRegistries.SOUND_EVENT);
    public static final SoundEventRegistry SOUND_EVENT_REGISTRY = new SoundEventRegistry(Stargazer.MOD_ID, SOUND_EVENTS);

    public static final RegistryEntry<SoundEvent> BLOCK_COSMIC_BREAK = SOUND_EVENT_REGISTRY.register("block.cosmic_break");
    public static final RegistryEntry<SoundEvent> BLOCK_COSMIC_PLACE = SOUND_EVENT_REGISTRY.register("block.cosmic_place");
    public static final RegistryEntry<SoundEvent> BLOCK_COSMIC_LAND = SOUND_EVENT_REGISTRY.register("block.cosmic_land");
    public static final RegistryEntry<SoundEvent> OST_FROM_THE_STARS = SOUND_EVENT_REGISTRY.register("ost.from_the_stars");
    public static final RegistryEntry<SoundEvent> OST_BALLAD_OF_THE_STARS = SOUND_EVENT_REGISTRY.register("ost.ballad_of_the_stars");
    public static final RegistryEntry<SoundEvent> OST_ADVENTURE_OF_THE_MOON = SOUND_EVENT_REGISTRY.register("ost.adventure_of_the_moon");
    public static final RegistryEntry<SoundEvent> COSMIC_MUSIC = SOUND_EVENT_REGISTRY.register("cosmic.music");

    public static void init(
            //? if neoforge {
            IEventBus modEventBus
            //? }
    ) {
        SOUND_EVENTS.register(
                //? if neoforge {
                modEventBus
                //? }
        );
    }
}
