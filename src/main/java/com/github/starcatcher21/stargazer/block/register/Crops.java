package com.github.starcatcher21.stargazer.block.register;

import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.stargazer.block.clases.StarBerryBushBlock;
import com.github.starcatcher21.stargazer.block.clases.moon.plants.MoonCrop;
import com.github.starcatcher21.stargazer.item.ModItems;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

//? if >= 26.2 {
/*import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.level.Level;
*///?}

public class Crops {
    public static final RegistrySupplier<Block> DRAGON_CARROT_BLOCK = ModBlock.BLOCK_REGISTRY.registerWoItem(
            "dragon_carrot_block",
            (settings) -> new MoonCrop(settings, null),
            BlockBehaviour.Properties.of()
                    //? if >= 26.2 {
                    /*.noCollision()
                     *///?} else {
                    .noCollission()
                    //?}
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY));

    public static final RegistrySupplier<Item> DRAGON_CARROT = ModItems.ITEMS_REGISTRY.register(
            "dragon_carrot",
            ModItems.ITEMS_REGISTRY.createBlockItemWithUniqueName(DRAGON_CARROT_BLOCK),
            new Item.Properties().food(
                    //? if >= 26.2 {
                    /*new FoodProperties(6, 12, false)
                     *///?} else {
                    new FoodProperties.Builder()
                            .nutrition(6)
                            .saturationModifier(12)
                            .build()
                    //?}
            ));

    public static final RegistrySupplier<Block> BROODY_BLOCK = ModBlock.BLOCK_REGISTRY.registerWoItem(
            "broody_block",
            (settings) -> new MoonCrop(settings, null),
            BlockBehaviour.Properties.of()
                    //? if >= 26.2 {
                    /*.noCollision()
                     *///?} else {
                    .noCollission()
                    //?}
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY));

    public static RegistrySupplier<Item> BROODY = ModItems.ITEMS_REGISTRY.register(
            "broody",
            ModItems.ITEMS_REGISTRY.createBlockItemWithUniqueName(BROODY_BLOCK),
            new Item.Properties().food(
                    //? if >= 26.2 {
                    /*new FoodProperties(2, 4, false)
                     *///?} else {
                    new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationModifier(4)
                            .build()
                    //?}
            ));

    public static final RegistrySupplier<Block> EYE_BALLS_BLOCK = ModBlock.BLOCK_REGISTRY.registerWoItem(
            "eye_balls_block",
            (settings) -> new MoonCrop(settings, null),
            BlockBehaviour.Properties.of()
                    //? if >= 26.2 {
                    /*.noCollision()
                     *///?} else {
                    .noCollission()
                    //?}
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY));

    public static RegistrySupplier<Item> EYE_BALLS = ModItems.ITEMS_REGISTRY.register(
            "eye_balls",
            ModItems.ITEMS_REGISTRY.createBlockItemWithUniqueName(EYE_BALLS_BLOCK),
            //? if >= 26.2 {
            /*new Item.Properties()
                    .food(new FoodProperties(6, 8, false), Consumable.builder()
                            .onConsume(new ConsumeEffect() {
                                @Override
                                public Type<? extends ConsumeEffect> getType() {
                                    return Type.APPLY_EFFECTS;
                                }

                                @Override
                                public boolean apply(Level world, ItemStack stack, LivingEntity user) {
                                    user.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 200));
                                    return true;
                                }
                            })
                            .build())
            *///?} else {
            new Item.Properties().food(
                    new FoodProperties.Builder()
                            .nutrition(6)
                            .saturationModifier(8)
                            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 200), 1.0f)
                            .build()
            )
            //?}
    );
    public static final RegistrySupplier<Block> BRUNT_BLOCK = ModBlock.BLOCK_REGISTRY.registerWoItem(
            "brunt_block",
            (settings) -> new MoonCrop(settings, null),
            BlockBehaviour.Properties.of()
                    //? if >= 26.2 {
                    /*.noCollision()
                    *///?} else {
                    .noCollission()
                     //?}
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY));

    public static final RegistrySupplier<Item> BRUNT_SEEDS = ModItems.ITEMS_REGISTRY.register(
            "brunt_seeds",
            ModItems.ITEMS_REGISTRY.createBlockItemWithUniqueName(BRUNT_BLOCK),
            new Item.Properties());


    public static final RegistrySupplier<Block> SPINNY_BLOCK = ModBlock.BLOCK_REGISTRY.registerWoItem(
            "spinny_block",
            (settings) -> new MoonCrop(settings, null),
            BlockBehaviour.Properties.of()
                    //? if >= 26.2 {
                    /*.noCollision()
                    *///?} else {
                    .noCollission()
                     //?}
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY));

    public static final RegistrySupplier<Item> SPINNY_SEEDS = ModItems.ITEMS_REGISTRY.register(
            "spinny_seeds",
            ModItems.ITEMS_REGISTRY.createBlockItemWithUniqueName(SPINNY_BLOCK),
            new Item.Properties());

    public static final RegistrySupplier<Block> STARBERRY_BUSH = ModBlock.BLOCK_REGISTRY.registerWoItem("starberry_bush", StarBerryBushBlock::new, BlockBehaviour.Properties.of()
            //? if >= 26.2 {
            /*.noCollision()
            *///?} else {
            .noCollission()
            //?}
            .instabreak()
            .randomTicks()
            .sound(SoundType.GRASS)
            .pushReaction(PushReaction.DESTROY)
    );
    public static final RegistrySupplier<Item> STARBERRY = ModItems.ITEMS_REGISTRY.register(
            "starberry",
            ModItems.ITEMS_REGISTRY.createBlockItemWithUniqueName(STARBERRY_BUSH),
            new Item.Properties()
                    .food(Foods.SWEET_BERRIES)
    );


    public static void init() {
    }
}
