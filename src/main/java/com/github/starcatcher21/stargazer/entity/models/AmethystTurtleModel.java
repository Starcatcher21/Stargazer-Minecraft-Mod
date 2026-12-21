package com.github.starcatcher21.stargazer.entity.models;

import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.entity.AmethystTurtle;
import net.minecraft.resources.ResourceLocation;
//? if >= 26.1.2 {
/*import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.base.GeoRenderState;
*///? } else {
import software.bernie.geckolib.model.GeoModel;
//? }

public class AmethystTurtleModel extends GeoModel<AmethystTurtle> {
    //? if >= 26.1.2 {
    /*private final ResourceLocation animations =ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "animations/entity/amethyst_turtle");
    private final ResourceLocation model =ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "geo/entity/amethyst_turtle");
    *///? } else {
    private final ResourceLocation animations =ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "animations/entity/amethyst_turtle.animation.json");
    private final ResourceLocation model =ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "geo/entity/amethyst_turtle.geo.json");
    //? }
    private final ResourceLocation texture =ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "textures/entity/turtle.png");

    //? if >= 26.1.2 {
    /*@Override
    public ResourceLocation getModelResource(GeoRenderState renderState) {
        return model;
    }

    @Override
    public ResourceLocation getTextureResource(GeoRenderState renderState) {
        return texture;
    }
    *///? } else {

    @Override
    public ResourceLocation getModelResource(AmethystTurtle animatable) {
        return model;
    }

    @Override
    public ResourceLocation getTextureResource(AmethystTurtle animatable) {
        return texture;
    }
    //? }

    @Override
    public ResourceLocation getAnimationResource(AmethystTurtle animatable) {
        return animations;
    }
}
