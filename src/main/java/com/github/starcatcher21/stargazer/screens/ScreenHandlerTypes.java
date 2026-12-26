package com.github.starcatcher21.stargazer.screens;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.starlib.registries.Registration;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import com.github.starcatcher21.starlib.registries.ScreenHandlerRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.MenuType;
//? if neoforge {
import net.neoforged.bus.api.IEventBus;
//? }

public class ScreenHandlerTypes {
    public static final Registration<MenuType<?>> SCREEN_HANDLERS =
            new Registration<MenuType<?>>(Stargazer.MOD_ID, BuiltInRegistries.MENU);
    public static final ScreenHandlerRegistry SCREEN_HANDLERS_REGISTRY =
            new ScreenHandlerRegistry(Stargazer.MOD_ID, SCREEN_HANDLERS);

    public static final RegistryEntry<MenuType<StarforgeScreenHandler>> STARFORGE_HANDLER =
            SCREEN_HANDLERS_REGISTRY.register("starforge_handler", new MenuType<>(StarforgeScreenHandler::new, FeatureFlagSet.of()));
    public static final RegistryEntry<MenuType<MoonWelderScreenHandler>> MOON_WELDER_HANDLER =
            SCREEN_HANDLERS_REGISTRY.register("moon_welder_handler", new MenuType<>(MoonWelderScreenHandler::new, FeatureFlagSet.of()));
    public static final RegistryEntry<MenuType<StarBookScreenHandler>> STARBOOK_HANDLER =
            SCREEN_HANDLERS_REGISTRY.register("starbook_handler", new MenuType<>(StarBookScreenHandler::new, FeatureFlagSet.of()));
    public static final RegistryEntry<MenuType<StarGeneratorScreenHandler>> STARGENERATOR_HANDLER =
            SCREEN_HANDLERS_REGISTRY.register("stargenerator_handler", new MenuType<>(StarGeneratorScreenHandler::new, FeatureFlagSet.of()));
    public static final RegistryEntry<MenuType<NightWatcherScreenHandler>> NIGHTWATCHER_HANDLER =
            SCREEN_HANDLERS_REGISTRY.register("nightwatcher_handler", new MenuType<>(NightWatcherScreenHandler::new, FeatureFlagSet.of()));
    public static final RegistryEntry<MenuType<StarCrusherScreenHandler>> STARCRUSHER_HANDLER =
            SCREEN_HANDLERS_REGISTRY.register("starcrusher_handler", new MenuType<>(StarCrusherScreenHandler::new, FeatureFlagSet.of()));

    public static void init(
            //? if neoforge {
            IEventBus modEventBus
            //? }
    ) {
        SCREEN_HANDLERS.register(
                //? if neoforge {
                modEventBus
                //? }
        );
    }
}
