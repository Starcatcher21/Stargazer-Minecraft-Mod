package com.github.starcatcher21.stargazer.entity;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.starlib.registries.EntityTypeRegistry;
import com.github.starcatcher21.starlib.registries.Registration;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import dev.architectury.registry.level.entity.EntityAttributeRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
//? if neoforge {
import net.neoforged.bus.api.IEventBus;
//? }

public class EntityRegistry {

    public static final Registration<EntityType<?>> ENTITY_TYPES =
            new Registration<EntityType<?>>(Stargazer.MOD_ID, BuiltInRegistries.ENTITY_TYPE);
    public static final EntityTypeRegistry ENTITY_TYPE_REGISTRY = new EntityTypeRegistry(Stargazer.MOD_ID, ENTITY_TYPES);

    public static final RegistryEntry<EntityType<Ghost>> GHOST_ENTITY = ENTITY_TYPE_REGISTRY.register("ghost",
            () ->
            EntityType.Builder.of(Ghost::new, MobCategory.CREATURE)
                    .sized(0.65f, 0.65f)
                    .fireImmune()
                    .build(
                            //? if >= 26.1 {
                            /*ResourceKey.create(Registries.ENTITY_TYPE,
                            *///? }
                            ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "ghost")
                            //? if >= 26.1 {
                            /*)
                            *///? } else {
                                    .toString()
                            //? }
                    )
    );

    public static final RegistryEntry<EntityType<AmethystTurtle>> AMETHYST_TURTLE_ENTITY = ENTITY_TYPE_REGISTRY.register("amethyst_turtle",
            () ->
            EntityType.Builder.of(AmethystTurtle::new, MobCategory.CREATURE)
                    .sized(0.65f, 0.35f)
                    .fireImmune()
                    .build(
                            //? if >= 26.1 {
                            /*ResourceKey.create(Registries.ENTITY_TYPE,
                             *///? }
                            ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "amethyst_turtle")
                                    //? if >= 26.1 {
                                    /*)
                                     *///? } else {
                                    .toString()
                            //? }
                    )
    );

    public static final RegistryEntry<EntityType<EyeBat>> EYE_BAT_ENTITY = ENTITY_TYPE_REGISTRY.register("eye_bat",
            () ->
            EntityType.Builder.of(EyeBat::new, MobCategory.CREATURE)
                    .sized(0.65f, 0.65f)
                    .build(
                            //? if >= 26.1 {
                            /*ResourceKey.create(Registries.ENTITY_TYPE,
                             *///? }
                            ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "eye_bat")
                                    //? if >= 26.1 {
                                    /*)
                                     *///? } else {
                                    .toString()
                            //? }
                    )
    );

    public static final RegistryEntry<EntityType<Star>> STAR_ENTITY = ENTITY_TYPE_REGISTRY.register("star",
            () ->
            EntityType.Builder.of(Star::new, MobCategory.MISC)
                    .sized(1.25f, 0.25f)
                    .fireImmune()
                    .build(
                            //? if >= 26.1 {
                            /*ResourceKey.create(Registries.ENTITY_TYPE,
                             *///? }
                            ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "star")
                                    //? if >= 26.1 {
                                    /*)
                                     *///? } else {
                                    .toString()
                            //? }
                    )
    );

    public static final RegistryEntry<EntityType<ThrowableStarEntity>> THROWABLE_STAR_ENTITY = ENTITY_TYPE_REGISTRY.register("throwable_star",
            () ->
            EntityType.Builder.<ThrowableStarEntity>of(ThrowableStarEntity::new, MobCategory.MISC)
                    .sized(1.25f, 0.25f)
                    .fireImmune()
                    .build(
                            //? if >= 26.1 {
                            /*ResourceKey.create(Registries.ENTITY_TYPE,
                             *///? }
                            ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "throwable_star")
                                    //? if >= 26.1 {
                                    /*)
                                     *///? } else {
                                    .toString()
                            //? }
                    )
    );

    public static final RegistryEntry<EntityType<Rook>> ROOK_ENTITY = ENTITY_TYPE_REGISTRY.register("rook",
            () ->
            EntityType.Builder.of(Rook::new, MobCategory.CREATURE)
                    .sized(1.0f, 1.0f)
                    .build(
                            //? if >= 26.1 {
                            /*ResourceKey.create(Registries.ENTITY_TYPE,
                             *///? }
                            ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "rook")
                                    //? if >= 26.1 {
                                    /*)
                                     *///? } else {
                                    .toString()
                            //? }
                    )
    );

    public static final RegistryEntry<EntityType<BlackRook>> BLACK_ROOK_ENTITY = ENTITY_TYPE_REGISTRY.register("black_rook",
            () ->
            EntityType.Builder.of(BlackRook::new, MobCategory.CREATURE)
                    .sized(1.0f, 1.0f)
                    .build(
                            //? if >= 26.1 {
                            /*ResourceKey.create(Registries.ENTITY_TYPE,
                             *///? }
                            ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "black_rook")
                                    //? if >= 26.1 {
                                    /*)
                                     *///? } else {
                                    .toString()
                            //? }
                    )
    );

    public static final RegistryEntry<EntityType<Scruby>> SCRUBY_ENTITY = ENTITY_TYPE_REGISTRY.register("scruby",
            () ->
            EntityType.Builder.of(Scruby::new, MobCategory.CREATURE)
                    .sized(0.75f, 0.5f)
                    .build(
                            //? if >= 26.1 {
                            /*ResourceKey.create(Registries.ENTITY_TYPE,
                             *///? }
                            ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "scruby")
                                    //? if >= 26.1 {
                                    /*)
                                     *///? } else {
                                    .toString()
                            //? }
                    )
    );

    public static final RegistryEntry<EntityType<BlackFox>> BLACK_FOX_ENTITY = ENTITY_TYPE_REGISTRY.register("black_fox",
            () ->
            EntityType.Builder.of(BlackFox::new, MobCategory.CREATURE)
                    .sized(0.75f, 0.5f)
                    .build(
                            //? if >= 26.1 {
                            /*ResourceKey.create(Registries.ENTITY_TYPE,
                             *///? }
                            ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "black_fox")
                                    //? if >= 26.1 {
                                    /*)
                                     *///? } else {
                                    .toString()
                            //? }
                    )
    );

    public static void init(
            //? if neoforge {
            IEventBus modEventBus
            //? }
    ) {
        ENTITY_TYPES.register(
                //? if neoforge {
                modEventBus
                //? }
        );
        EntityAttributeRegistry.register(GHOST_ENTITY, Ghost::createFlyingCreatureAttributes);
        EntityAttributeRegistry.register(AMETHYST_TURTLE_ENTITY, AmethystTurtle::createCreatureAttributes);
        EntityAttributeRegistry.register(EYE_BAT_ENTITY, EyeBat::createFlyingCreatureAttributes);
        EntityAttributeRegistry.register(ROOK_ENTITY, Rook::createCreatureAttributes);
        EntityAttributeRegistry.register(BLACK_ROOK_ENTITY, BlackRook::createCreatureAttributes);
        EntityAttributeRegistry.register(SCRUBY_ENTITY, Scruby::createCreatureAttributes);
        EntityAttributeRegistry.register(BLACK_FOX_ENTITY, BlackFox::createCreatureAttributes);
    }
}
