package com.github.starcatcher21.stargazer.item;

import com.github.starcatcher21.stargazer.CustomTags;
import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.StargazerAttributes;
import com.github.starcatcher21.stargazer.effects.StatusEffects;
import com.github.starcatcher21.stargazer.entity.EntityRegistry;
import com.github.starcatcher21.stargazer.item.armor.ArmorMaterial;
import com.github.starcatcher21.stargazer.item.classes.*;
import com.github.starcatcher21.stargazer.item.classes.SwordItem;
import com.github.starcatcher21.starlib.registries.ItemRegistry;
import com.github.starcatcher21.starlib.registries.Registration;
import com.github.starcatcher21.starlib.registries.RegistryEntry;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
//? if >= 26.1.2 {
/*import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.item.enchantment.Repairable;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
*///?} else {
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
//? }
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
//? if neoforge {
import net.neoforged.bus.api.IEventBus;
//? }

import java.util.List;

public final class ModItems {
    public static final Registration<Item> ITEMS = new Registration<Item>(Stargazer.MOD_ID, BuiltInRegistries.ITEM);
    public static final ItemRegistry ITEMS_REGISTRY = new ItemRegistry(Stargazer.MOD_ID, ITEMS);

    public static final RegistryEntry<Item> STARDUST = ITEMS_REGISTRY.register("stardust", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> RED_GEM = ITEMS_REGISTRY.register("red_gem", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> GREEN_GEM = ITEMS_REGISTRY.register("green_gem", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> PURPLE_GEM = ITEMS_REGISTRY.register("purple_gem", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> FULL_MOON_DUST = ITEMS_REGISTRY.register("full_moon_dust", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> AMETHYST_DUST = ITEMS_REGISTRY.register("amethyst_dust", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> PURE_AMETHYST_DUST = ITEMS_REGISTRY.register("pure_amethyst_dust", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> PURE_AMETHYST_INGOT = ITEMS_REGISTRY.register("pure_amethyst_ingot", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> MOON_GLASS_SHARD = ITEMS_REGISTRY.register("moon_glass_shard", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> PRISMATIC_SHARD = ITEMS_REGISTRY.register("prismatic_shard", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> PRISMATIC_INGOT = ITEMS_REGISTRY.register("prismatic_ingot", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> END_STAR = ITEMS_REGISTRY.register("end_star", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> YELLOW_STAR = ITEMS_REGISTRY.register("yellow_star", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> SUN_ENRICHED_YELLOW_STAR = ITEMS_REGISTRY.register("sun_enriched_yellow_star", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> WINGED_STAR = ITEMS_REGISTRY.register("winged_star", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> RED_STAR = ITEMS_REGISTRY.register("red_star", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> BLUE_STAR = ITEMS_REGISTRY.register("blue_star", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> PURPLE_STAR = ITEMS_REGISTRY.register("purple_star", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> DREAM_STAR = ITEMS_REGISTRY.register("dream_star", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> LODESTAR = ITEMS_REGISTRY.register("lodestar", LodeStar::new, new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(1));
    public static final RegistryEntry<Item> DARKSTAR = ITEMS_REGISTRY.register("darkstar", DarkStar::new, new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(1));
    public static final RegistryEntry<Item> GEODE_FRUIT = ITEMS_REGISTRY.register("geode_fruit", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> GEM_FRAGMENTS = ITEMS_REGISTRY.register("gem_fragments", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> SOL_CRYSTAL = ITEMS_REGISTRY.register("sol_crystal", Item::new, new Item.Properties());

    public static final RegistryEntry<Item> DEMONIC_SWORD = ITEMS_REGISTRY.register("demonic_sword", SwordItem::new, new Item.Properties()
            .rarity(Rarity.EPIC).stacksTo(1)
            .attributes(
                    ItemAttributeModifiers.builder()
                            .add(
                                    StargazerAttributes.DASH_LEVEL,
                                    new AttributeModifier(
                                            ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "sword.demonic.dash"),
                                            1.0,
                                            AttributeModifier.Operation.ADD_VALUE
                                    ),
                                    EquipmentSlotGroup.MAINHAND
                            )
                            .add(
                                    Attributes.ATTACK_DAMAGE,
                                    new AttributeModifier(
                                            Item.BASE_ATTACK_DAMAGE_ID,
                                            10,
                                            AttributeModifier.Operation.ADD_VALUE),
                                    EquipmentSlotGroup.MAINHAND)
                            .add(
                                    Attributes.ATTACK_SPEED,
                                    new AttributeModifier(
                                            Item.BASE_ATTACK_SPEED_ID,
                                            - 1.8,
                                            AttributeModifier.Operation.ADD_VALUE),
                                    EquipmentSlotGroup.MAINHAND).build()
            )
    );
    public static final RegistryEntry<Item> PURE_GOLD_SWORD = ITEMS_REGISTRY.register("pure_gold_sword", PureGoldSword::new, new Item.Properties()
            .rarity(Rarity.EPIC).stacksTo(1)
            .attributes(
                    ItemAttributeModifiers.builder()
                            .add(
                                    Attributes.ATTACK_DAMAGE,
                                    new AttributeModifier(
                                            Item.BASE_ATTACK_DAMAGE_ID,
                                            6,
                                            AttributeModifier.Operation.ADD_VALUE),
                                    EquipmentSlotGroup.MAINHAND)
                            .add(
                                    Attributes.ATTACK_SPEED,
                                    new AttributeModifier(
                                            Item.BASE_ATTACK_SPEED_ID,
                                            - 2.4,
                                            AttributeModifier.Operation.ADD_VALUE),
                                    EquipmentSlotGroup.MAINHAND).build()
            )
    );

    public static final RegistryEntry<Item> GRASS_SWORD = ITEMS_REGISTRY.register("grass_sword", SwordItem::new, new Item.Properties()
            .rarity(Rarity.EPIC).stacksTo(1)
            .attributes(
                    ItemAttributeModifiers.builder()
                            .add(
                                    Attributes.ATTACK_DAMAGE,
                                    new AttributeModifier(
                                            Item.BASE_ATTACK_DAMAGE_ID,
                                            5,
                                            AttributeModifier.Operation.ADD_VALUE),
                                    EquipmentSlotGroup.MAINHAND)
                            .add(
                                    Attributes.ATTACK_SPEED,
                                    new AttributeModifier(
                                            Item.BASE_ATTACK_SPEED_ID,
                                            + 2.0,
                                            AttributeModifier.Operation.ADD_VALUE),
                                    EquipmentSlotGroup.MAINHAND).build()
            )
    );

    //? if <= 1.21.1 {
    public static final RegistryEntry<Item> GHOST_SPAWN_EGG = ITEMS_REGISTRY.register("ghost_spawn_egg", properties -> new SpawnEggItem(EntityRegistry.GHOST_ENTITY.get(), 0xffffff, 0xffffff, properties), new Item.Properties());
    public static final RegistryEntry<Item> EYE_BAT_SPAWN_EGG = ITEMS_REGISTRY.register("eye_bat_spawn_egg", properties -> new SpawnEggItem(EntityRegistry.EYE_BAT_ENTITY.get(), 0xffffff, 0xffffff, properties), new Item.Properties());
    public static final RegistryEntry<Item> AMETHYST_TURTLE_SPAWN_EGG = ITEMS_REGISTRY.register("amethyst_turtle_spawn_egg", properties -> new SpawnEggItem(EntityRegistry.AMETHYST_TURTLE_ENTITY.get(), 0xffffff, 0xffffff, properties), new Item.Properties());
    public static final RegistryEntry<Item> ROOK_SPAWN_EGG = ITEMS_REGISTRY.register("rook_spawn_egg", properties -> new SpawnEggItem(EntityRegistry.ROOK_ENTITY.get(), 0xffffff, 0xffffff, properties), new Item.Properties());
    public static final RegistryEntry<Item> BLACK_ROOK_SPAWN_EGG = ITEMS_REGISTRY.register("black_rook_spawn_egg", properties -> new SpawnEggItem(EntityRegistry.BLACK_ROOK_ENTITY.get(), 0xffffff, 0xffffff, properties), new Item.Properties());
    public static final RegistryEntry<Item> SCRUBY_SPAWN_EGG = ITEMS_REGISTRY.register("scruby_spawn_egg", properties -> new SpawnEggItem(EntityRegistry.SCRUBY_ENTITY.get(), 0xffffff, 0xffffff, properties), new Item.Properties());
    public static final RegistryEntry<Item> BLACK_FOX_SPAWN_EGG = ITEMS_REGISTRY.register("black_fox_spawn_egg", properties -> new SpawnEggItem(EntityRegistry.BLACK_FOX_ENTITY.get(), 0xffffff, 0xffffff, properties), new Item.Properties());
    //? } else {
    /*public static final RegistryEntry<Item> GHOST_SPAWN_EGG = ITEMS_REGISTRY.register("ghost_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(EntityRegistry.GHOST_ENTITY.get())), new Item.Properties());
    public static final RegistryEntry<Item> EYE_BAT_SPAWN_EGG = ITEMS_REGISTRY.register("eye_bat_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(EntityRegistry.EYE_BAT_ENTITY.get())), new Item.Properties());
    public static final RegistryEntry<Item> AMETHYST_TURTLE_SPAWN_EGG = ITEMS_REGISTRY.register("amethyst_turtle_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(EntityRegistry.AMETHYST_TURTLE_ENTITY.get())), new Item.Properties());
    public static final RegistryEntry<Item> ROOK_SPAWN_EGG = ITEMS_REGISTRY.register("rook_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(EntityRegistry.ROOK_ENTITY.get())), new Item.Properties());
    public static final RegistryEntry<Item> BLACK_ROOK_SPAWN_EGG = ITEMS_REGISTRY.register("black_rook_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(EntityRegistry.BLACK_ROOK_ENTITY.get())), new Item.Properties());
    public static final RegistryEntry<Item> SCRUBY_SPAWN_EGG = ITEMS_REGISTRY.register("scruby_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(EntityRegistry.SCRUBY_ENTITY.get())), new Item.Properties());
    public static final RegistryEntry<Item> BLACK_FOX_SPAWN_EGG = ITEMS_REGISTRY.register("black_fox_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(EntityRegistry.BLACK_FOX_ENTITY.get())), new Item.Properties());
    *///? }

    public static final RegistryEntry<Item> DEAD_EYE_BAT = ITEMS_REGISTRY.register("dead_eye_bat", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> LIVING_EYE = ITEMS_REGISTRY.register("living_eye", Item::new, new Item.Properties());

    public static final RegistryEntry<Item> COOKED_GEODE_FRUIT = ITEMS_REGISTRY.register("cooked_geode_fruit", Item::new, new Item.Properties()
                    //? if >= 26.1.2 {
                    
                    /*.food(new FoodProperties(8, 4, true))
                    *///?} else {
                    .food(new FoodProperties.Builder().nutrition(8).saturationModifier(4.0f).alwaysEdible().build())
            //? }
    );

    public static final RegistryEntry<Item> FULL_COOKED_GEODE_FRUIT = ITEMS_REGISTRY.register("full_cooked_geode_fruit", Item::new, new Item.Properties()
                    //? if >= 26.1.2 {
                    
                    /*.food(new FoodProperties(14, 20, true),
                            Consumable.builder()
                                    .onConsume(new ConsumeEffect() {
                                        @Override
                                        public Type<? extends ConsumeEffect> getType() {
                                            return Type.APPLY_EFFECTS;
                                        }

                                        @Override
                                        public boolean apply(Level world, ItemStack stack, LivingEntity user) {
                                            user.addEffect(new MobEffectInstance(StatusEffects.STATUS_EFFECTS_REGISTRY.getHolder(StatusEffects.COSMO.get()), 1200));
                                            user.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 1200, 2));
                                            return true;
                                        }
                                    })
                                    .build()
                    )
                    *///?} else {
                    .food(new FoodProperties.Builder().nutrition(14).saturationModifier(20.0f).alwaysEdible()
                            .effect(() -> new MobEffectInstance(StatusEffects.STATUS_EFFECTS_REGISTRY.getHolder(StatusEffects.COSMO.get()), 1200), 1.0f)
                            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 1200, 2), 1.0f)
                            .build()
                    )
            //? }
    );

    public static final RegistryEntry<Item> BLACK_COOKED_GEODE_FRUIT = ITEMS_REGISTRY.register("black_cooked_geode_fruit", Item::new, new Item.Properties()
                    //? if >= 26.1.2 {
                    
                    /*.food(new FoodProperties(4, 0, true),
                            Consumable.builder()
                                    .onConsume(new ConsumeEffect() {
                                        @Override
                                        public Type<? extends ConsumeEffect> getType() {
                                            return Type.APPLY_EFFECTS;
                                        }

                                        @Override
                                        public boolean apply(Level world, ItemStack stack, LivingEntity user) {
                                            user.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 1200));
                                            user.addEffect(new MobEffectInstance(MobEffects.INSTANT_DAMAGE, 1));
                                            return true;
                                        }
                                    })
                                    .build()
                    )
                    *///?} else {
                    .food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.0f).alwaysEdible()
                            .effect(() -> new MobEffectInstance(MobEffects.DARKNESS, 1200), 1.0f)
                            .effect(() -> new MobEffectInstance(MobEffects.HARM, 1), 1.0f)
                            .build()
                    )
            //? }
    );

    public static final RegistryEntry<Item> GUMMY_FISH = ITEMS_REGISTRY.register("gummy_fish", Item::new, new Item.Properties()
                    //? if >= 26.1.2 {
                    
                    /*.food(new FoodProperties(1, 2, false))
                    *///?} else {
                    .food(new FoodProperties.Builder().nutrition(1).saturationModifier(2.0f).build())
            //? }
    );
    public static final RegistryEntry<Item> GUMMY_WORM = ITEMS_REGISTRY.register("gummy_worm", Item::new, new Item.Properties()
                    //? if >= 26.1.2 {
                    
                    /*.food(new FoodProperties(1, 2, false))
                    *///?} else {
                    .food(new FoodProperties.Builder().nutrition(1).saturationModifier(2.0f).build())
            //? }
    );
    public static final RegistryEntry<Item> COSMO_FISH = ITEMS_REGISTRY.register("cosmo_fish", Item::new, new Item.Properties()
                    //? if >= 26.1.2 {
                    
                    /*.food(new FoodProperties(3, 6, false),
                            ConsumableComponents.STARGAZE)
                    *///?} else {
                    .food(new FoodProperties.Builder().nutrition(3).saturationModifier(6.0f).build())
            //? }
    );
    public static final RegistryEntry<Item> ENDER_FISH = ITEMS_REGISTRY.register("ender_fish", Item::new, new Item.Properties()
                    //? if >= 26.1.2 {
                    
                    /*.food(new FoodProperties(3, 6, false),
                            Consumables.CHORUS_FRUIT)
                    *///?} else {
                    .food(new FoodProperties.Builder().nutrition(3).saturationModifier(6.0f).build())
            //? }
    );
    public static final RegistryEntry<Item> GOLDEN_CRUCIAN = ITEMS_REGISTRY.register("golden_crucian", Item::new, new Item.Properties()
                    //? if >= 26.1.2 {
                    
                    /*.food(new FoodProperties(2, 4, false))
                    *///?} else {
                    .food(new FoodProperties.Builder().nutrition(2).saturationModifier(4.0f).build())
            //? }
    );
    public static final RegistryEntry<Item> MOON_COOKIE = ITEMS_REGISTRY.register("moon_cookie", Item::new, new Item.Properties()
                    //? if >= 26.1.2 {
                    
                    /*.food(new FoodProperties(1, 2, true))
                    *///?} else {
                    .food(new FoodProperties.Builder().nutrition(1).saturationModifier(2.0f).alwaysEdible().build())
            //? }
    );
    public static final RegistryEntry<Item> STAR_COOKIE = ITEMS_REGISTRY.register("star_cookie", Item::new, new Item.Properties()
                    //? if >= 26.1.2 {
                    
                    /*.food(new FoodProperties(1, 2, true))
                    *///?} else {
                    .food(new FoodProperties.Builder().nutrition(1).saturationModifier(2.0f).alwaysEdible().build())
            //? }
    );
    public static final RegistryEntry<Item> SPACE_JAM = ITEMS_REGISTRY.register("space_jam",
            //? if < 26.1.2 {
            HoneyBottleItem::new,
            //? } else {
            /*Item::new,
            *///? }
            new Item.Properties()
                    //? if >= 26.1.2 {
                    /*.food(new FoodProperties(8, 16, true), Consumables.DEFAULT_DRINK)
                    .usingConvertsTo(Items.GLASS_BOTTLE)
            *///?} else {
            .food(new FoodProperties.Builder().nutrition(8).saturationModifier(16.0f).alwaysEdible().build())
             //? }
            .craftRemainder(Items.GLASS_BOTTLE)
    );
    public static final RegistryEntry<Item> ECTOPLASM = ITEMS_REGISTRY.register("ectoplasm", Item::new, new Item.Properties().stacksTo(16));
    public static final RegistryEntry<Item> COOLER_ECTOPLASM = ITEMS_REGISTRY.register("cooler_ectoplasm", Item::new, new Item.Properties().stacksTo(16));
    public static final RegistryEntry<Item> WHITE_BRICK = ITEMS_REGISTRY.register("white_brick", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> BLACK_BRICK = ITEMS_REGISTRY.register("black_brick", Item::new, new Item.Properties());

    public static final RegistryEntry<Item> STAR_HAMMER = ITEMS_REGISTRY.register("star_hammer", Item::new, repairable(star_hammer(
            //? if >= 26.1.2 {
            /*ToolMaterial.WOOD
            *///?} else {
            Tiers.WOOD
            //? }
            , 1.0f, 1.0f), CustomTags.STARDUST).stacksTo(1).durability(500));

    public static final RegistryEntry<Item> THROWABLE_STAR = ITEMS_REGISTRY.register("throwable_star", ThrowableStar::new, new Item.Properties().stacksTo(16));

    public static final RegistryEntry<Item> STAR_BANNER_PATTERN = ITEMS_REGISTRY.register("star_banner_pattern", Item::new, new Item.Properties().stacksTo(1));

    public static final RegistryEntry<Item> LUCKY_COMET = ITEMS_REGISTRY.register("lucky_comet", LuckyComet::new, new Item.Properties());
    public static final RegistryEntry<Item> COMET_FRAGMENT = ITEMS_REGISTRY.register("comet_fragment", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> AURORA_FRAGMENT = ITEMS_REGISTRY.register("aurora_fragment", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> STAR_BOOK = ITEMS_REGISTRY.register("star_book", StarBook::new, new Item.Properties());
    public static final RegistryEntry<Item> IRON_DUST = ITEMS_REGISTRY.register("iron_dust", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> GOLD_DUST = ITEMS_REGISTRY.register("gold_dust", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> COPPER_DUST = ITEMS_REGISTRY.register("copper_dust", Item::new, new Item.Properties());
    public static final RegistryEntry<Item> SUPERNOVA = ITEMS_REGISTRY.register("supernova", Item::new, new Item.Properties().stacksTo(16));

    public static final RegistryEntry<Item> MASK_OF_LUNA = ITEMS_REGISTRY.register("mask_of_luna",
            //? if >= 26.1.2 {
            /*Item::new,
            () -> new Item.Properties().stacksTo(1)
                    .humanoidArmor(
                    ArmorMaterial.MASK_OF_LUNA_MATERIAL,
                    ArmorType.HELMET
            )
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.MASK_OF_LUNA_MATERIAL, ArmorItem.Type.HELMET, properties.stacksTo(1)),
            new Item.Properties()
                    //? }
                    .attributes(
                            ItemAttributeModifiers.builder()
                                    .add(
                                            StargazerAttributes.DASH_LEVEL,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.mask_of_luna.dash"),
                                                    1.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.HEAD
                                    )
                                    .build()
                    )
    );
    public static final RegistryEntry<Item> MASK_OF_SOL = ITEMS_REGISTRY.register("mask_of_sol",
            //? if >= 26.1.2 {
            /*Item::new,
            () -> new Item.Properties().stacksTo(1)
                    .humanoidArmor(
                            ArmorMaterial.MASK_OF_SOL_MATERIAL,
                            ArmorType.HELMET
                    )
                    *///?} else {
                    properties -> new ArmorItem(ArmorMaterial.MASK_OF_SOL_MATERIAL, ArmorItem.Type.HELMET, properties.stacksTo(1)),
                    new Item.Properties()
                            //? }
                    .attributes(
                            ItemAttributeModifiers.builder()
                                    .add(
                                            Attributes.JUMP_STRENGTH,
                                            new AttributeModifier(
                                                    ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.mask_of_sol.jump"),
                                                    0.5,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.HEAD
                                    )
                                    .add(
                                            Attributes.FALL_DAMAGE_MULTIPLIER,
                                            new AttributeModifier(
                                                    ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.mask_of_sol.fall"),
                                                    -20,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.HEAD
                                    )
                                    .build()
                    )
    );
    public static final RegistryEntry<Item> JESTER_HELMET = ITEMS_REGISTRY.register("jester_helmet",
            //? if >= 26.1.2 {
            /*Item::new,
            () -> new Item.Properties().stacksTo(1).humanoidArmor(ArmorMaterial.JESTER_MATERIAL, ArmorType.HELMET)
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.JESTER_MATERIAL, ArmorItem.Type.HELMET, properties.stacksTo(1)), new Item.Properties()
            //? }
    );
    public static final RegistryEntry<Item> JESTER_CHESTPLATE = ITEMS_REGISTRY.register("jester_chestplate",
            //? if >= 26.1.2 {
            /*Item::new,
            () -> new Item.Properties().stacksTo(1).humanoidArmor(ArmorMaterial.JESTER_MATERIAL, ArmorType.CHESTPLATE)
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.JESTER_MATERIAL, ArmorItem.Type.CHESTPLATE, properties.stacksTo(1)), new Item.Properties()
            //? }
    );
    public static final RegistryEntry<Item> JESTER_LEGGINS = ITEMS_REGISTRY.register("jester_leggins",
            //? if >= 26.1.2 {
            /*Item::new,
            () -> new Item.Properties().stacksTo(1).humanoidArmor(ArmorMaterial.JESTER_MATERIAL, ArmorType.LEGGINGS)
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.JESTER_MATERIAL, ArmorItem.Type.LEGGINGS, properties.stacksTo(1)), new Item.Properties()
            //? }
    );
    public static final RegistryEntry<Item> JESTER_BOOTS = ITEMS_REGISTRY.register("jester_boots",
            //? if >= 26.1.2 {
            /*Item::new,
            () -> new Item.Properties().stacksTo(1).humanoidArmor(ArmorMaterial.JESTER_MATERIAL, ArmorType.BOOTS)
            *///?} else {
            properties -> new ArmorItem(Holder.direct(ArmorMaterial.JESTER_MATERIAL.value()), ArmorItem.Type.BOOTS, properties.stacksTo(1)), new Item.Properties()
            //? }
    );
    public static final RegistryEntry<Item> CRYSTAL_MOON = ITEMS_REGISTRY.register("crystal_moon", Item::new, new Item.Properties().stacksTo(16));

    public static final RegistryEntry<Item> MOON_HELMET = ITEMS_REGISTRY.register("moon_helmet",
            //? if >= 26.1.2 {
            /*Item::new, () -> new Item.Properties().stacksTo(1).humanoidArmor(
                    ArmorMaterial.MOON_MATERIAL,
                    ArmorType.HELMET
            )
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.MOON_MATERIAL, ArmorItem.Type.HELMET, properties.stacksTo(1)),
            new Item.Properties()
                    //? }
                    .attributes(
                            ItemAttributeModifiers.builder()
                                    .add(
                                            Attributes.ARMOR,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_helmet.armor"),
                                                    3.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.HEAD
                                    )
                                    .add(
                                            Attributes.ARMOR_TOUGHNESS,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_helmet.toughness"),
                                                    2.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.HEAD
                                    )
                                    .add(
                                            Attributes.KNOCKBACK_RESISTANCE,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_helmet.knockback_resistance"),
                                                    0.1,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.HEAD
                                    )
                                    .build()
                    ));

    public static final RegistryEntry<Item> MOON_CHESTPLATE = ITEMS_REGISTRY.register("moon_chestplate",
            //? if >= 26.1.2 {
            /*Item::new, () -> new Item.Properties().stacksTo(1)
                    .humanoidArmor(
                    ArmorMaterial.MOON_MATERIAL,
                    ArmorType.CHESTPLATE
            )
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.MOON_MATERIAL, ArmorItem.Type.CHESTPLATE, properties.stacksTo(1)),
            new Item.Properties()
                    //? }
                    .attributes(
                            ItemAttributeModifiers.builder()
                                    .add(
                                            Attributes.ARMOR,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_chestplate.armor"),
                                                    8.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.CHEST
                                    )
                                    .add(
                                            Attributes.ARMOR_TOUGHNESS,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_chestplate.toughness"),
                                                    2.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.CHEST
                                    )
                                    .add(
                                            Attributes.KNOCKBACK_RESISTANCE,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_chestplate.knockback_resistance"),
                                                    0.1,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.CHEST
                                    )
                                    .build()
                    ));

    public static final RegistryEntry<Item> MOON_LEGGINS = ITEMS_REGISTRY.register("moon_leggins",
            //? if >= 26.1.2 {
            /*Item::new, () -> new Item.Properties().stacksTo(1).humanoidArmor(
                    ArmorMaterial.MOON_MATERIAL,
                    ArmorType.LEGGINGS
            )
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.MOON_MATERIAL, ArmorItem.Type.LEGGINGS, properties.stacksTo(1)),
            new Item.Properties()
                    //? }
                    .attributes(
                            ItemAttributeModifiers.builder()
                                    .add(
                                            Attributes.ARMOR,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_leggins.armor"),
                                                    6.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.LEGS
                                    )
                                    .add(
                                            Attributes.ARMOR_TOUGHNESS,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_leggins.toughness"),
                                                    2.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.LEGS
                                    )
                                    .add(
                                            Attributes.KNOCKBACK_RESISTANCE,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_leggins.knockback_resistance"),
                                                    0.1,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.LEGS
                                    )
                                    .build()
                    ));

    public static final RegistryEntry<Item> MOON_BOOTS = ITEMS_REGISTRY.register("moon_boots",
            //? if >= 26.1.2 {
            /*Item::new, () -> new Item.Properties().stacksTo(1).humanoidArmor(
                    ArmorMaterial.MOON_MATERIAL,
                    ArmorType.BOOTS
            )
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.MOON_MATERIAL, ArmorItem.Type.BOOTS, properties.stacksTo(1)),
            new Item.Properties()
                    //? }
                    .attributes(
                            ItemAttributeModifiers.builder()
                                    .add(
                                            Attributes.ARMOR,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_boots.armor"),
                                                    3.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.FEET
                                    )
                                    .add(
                                            Attributes.ARMOR_TOUGHNESS,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_boots.toughness"),
                                                    2.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.FEET
                                    )
                                    .add(
                                            Attributes.KNOCKBACK_RESISTANCE,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.moon_boots.knockback_resistance"),
                                                    0.1,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.FEET
                                    )
                                    .build()
                    ));

    public static final RegistryEntry<Item> SEED_PACKET = ITEMS_REGISTRY.register("seed_packet", SeedPacket::new, new Item.Properties().stacksTo(16));

    public static Item.Properties repairable(Item.Properties properties, TagKey<Item> repairItems) {
        return properties;
    }

    public static Item.Properties tool(
            //? if >= 26.1.2 {
            /*ToolMaterial
            *///?} else {
            Tier
                    //? }
                    material, TagKey<Block> effectiveBlocks, float attackDamage, float attackSpeed, float disableBlockingForSeconds) {
        Item.Properties settings = new Item.Properties();
        return settings.durability(
                        //? if >= 26.1.2 {
                        /*material.durability()
                        *///?} else {
                        material.getUses()
                        //? }
                )
                //? if >= 26.1.2 {
                /*.enchantable(
                        material.enchantmentValue()
                )
                *///? }
                //? if >= 26.1.2 {
                
                /*.delayedComponent(DataComponents.REPAIRABLE, context -> new Repairable(context.getOrThrow(material.repairItems())))
                .delayedComponent(DataComponents.TOOL, context -> new Tool(
                        List.of(
                                Tool.Rule.deniesDrops(context.getOrThrow(material.incorrectBlocksForDrops())),
                                Tool.Rule.minesAndDrops(context.getOrThrow(effectiveBlocks), material.speed())
                        ),
                        1.0f,
                        1,
                        true
                ))
                
                *///?} else {
                .component(DataComponents.TOOL, new Tool(
                        List.of(
                                Tool.Rule.minesAndDrops(effectiveBlocks, material.getSpeed())
                        ),
                        1.0f,
                        1
                ))
                //? }
                .attributes(ItemAttributeModifiers.builder()
                        .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, (double)(attackDamage +
                                //? if >= 26.1.2 {
                                /*material.attackDamageBonus()
                                *///?} else {
                                material.getAttackDamageBonus()
                                //? }
                        ), AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                        .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, (double)attackSpeed, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                        .build()
                );
    }

    public static final RegistryEntry<Item> AMETHYST_HELMET = ITEMS_REGISTRY.register("amethyst_helmet",
            //? if >= 26.1.2 {
            /*Item::new, () -> new Item.Properties().stacksTo(1).humanoidArmor(
                    ArmorMaterial.AMETHYST_MATERIAL,
                    ArmorType.HELMET
            )
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.AMETHYST_MATERIAL, ArmorItem.Type.HELMET, properties.stacksTo(1)),
            new Item.Properties()
                    //? }
                    .attributes(
                            ItemAttributeModifiers.builder()
                                    .add(
                                            Attributes.ARMOR,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_helmet.armor"),
                                                    3.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.HEAD
                                    )
                                    .add(
                                            Attributes.ARMOR_TOUGHNESS,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethhyst_helmet.toughness"),
                                                    2.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.HEAD
                                    )
                                    .add(
                                            Attributes.KNOCKBACK_RESISTANCE,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_helmet.knockback_resistance"),
                                                    0.1,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.HEAD
                                    )
                                    .add(
                                            StargazerAttributes.DASH_LEVEL,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_helmet.dash"),
                                                    0.25,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.HEAD
                                    )
                                    .build()
                    ));

    public static final RegistryEntry<Item> AMETHYST_CHESTPLATE = ITEMS_REGISTRY.register("amethyst_chestplate",
            //? if >= 26.1.2 {
            /*Item::new, () -> new Item.Properties().stacksTo(1).humanoidArmor(
                    ArmorMaterial.AMETHYST_MATERIAL,
                    ArmorType.CHESTPLATE
            )
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.AMETHYST_MATERIAL, ArmorItem.Type.CHESTPLATE, properties.stacksTo(1)),
            new Item.Properties()
                    //? }
                    .attributes(
                            ItemAttributeModifiers.builder()
                                    .add(
                                            Attributes.ARMOR,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_chestplate.armor"),
                                                    8.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.CHEST
                                    )
                                    .add(
                                            Attributes.ARMOR_TOUGHNESS,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_chestplate.toughness"),
                                                    2.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.CHEST
                                    )
                                    .add(
                                            Attributes.KNOCKBACK_RESISTANCE,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_chestplate.knockback_resistance"),
                                                    0.1,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.CHEST
                                    )
                                    .add(
                                            StargazerAttributes.DASH_LEVEL,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_chestplate.dash"),
                                                    0.25,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.CHEST
                                    )
                                    .build()
                    ));

    public static final RegistryEntry<Item> AMETHYST_LEGGINS = ITEMS_REGISTRY.register("amethyst_leggins",
            //? if >= 26.1.2 {
            /*Item::new, () -> new Item.Properties().stacksTo(1).humanoidArmor(
                    ArmorMaterial.AMETHYST_MATERIAL,
                    ArmorType.LEGGINGS
            )
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.AMETHYST_MATERIAL, ArmorItem.Type.LEGGINGS, properties.stacksTo(1)),
            new Item.Properties()
                    //? }
                    .attributes(
                            ItemAttributeModifiers.builder()
                                    .add(
                                            Attributes.ARMOR,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_leggings.armor"),
                                                    6.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.LEGS
                                    )
                                    .add(
                                            Attributes.ARMOR_TOUGHNESS,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethhyst_leggings.toughness"),
                                                    2.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.LEGS
                                    )
                                    .add(
                                            Attributes.KNOCKBACK_RESISTANCE,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_leggings.knockback_resistance"),
                                                    0.1,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.LEGS
                                    )
                                    .add(
                                            StargazerAttributes.DASH_LEVEL,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_leggings.dash"),
                                                    0.25,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.LEGS
                                    )
                                    .build()
                    ));

    public static final RegistryEntry<Item> AMETHYST_BOOTS = ITEMS_REGISTRY.register("amethyst_boots",
            //? if >= 26.1.2 {
            /*Item::new, () -> new Item.Properties().stacksTo(1).humanoidArmor(
                    ArmorMaterial.AMETHYST_MATERIAL,
                    ArmorType.BOOTS
            )
            *///?} else {
            properties -> new ArmorItem(ArmorMaterial.AMETHYST_MATERIAL, ArmorItem.Type.BOOTS, properties.stacksTo(1)),
            new Item.Properties()
                    //? }
                    .attributes(
                            ItemAttributeModifiers.builder()
                                    .add(
                                            Attributes.ARMOR,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_boots.armor"),
                                                    3.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.FEET
                                    )
                                    .add(
                                            Attributes.ARMOR_TOUGHNESS,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_boots.toughness"),
                                                    2.0,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.FEET
                                    )
                                    .add(
                                            Attributes.KNOCKBACK_RESISTANCE,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_boots.knockback_resistance"),
                                                    0.1,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.FEET
                                    )
                                    .add(
                                            StargazerAttributes.DASH_LEVEL,
                                            new AttributeModifier(
                                                  ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "armor.amethyst_boots.dash"),
                                                    0.25,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.FEET
                                    )
                                    .build()
                    ));

    public static Item.Properties star_hammer(
            //? if >= 26.1.2 {
            /*ToolMaterial
            *///?} else {
            Tier
                    //? }
                    material, float attackDamage, float attackSpeed) {
        return tool(material, CustomTags.STAR_HAMMER_MINABLE, attackDamage, attackSpeed, 0.0f);
    }

    public static void init(
            //? if neoforge {
            IEventBus modEventBus
            //? }
    ) {
        WishingStars.init();
        ITEMS.register(
                //? if neoforge {
                modEventBus
                //? }
        );
    }
}
