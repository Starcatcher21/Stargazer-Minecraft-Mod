package com.github.starcatcher21.stargazer;

import com.github.starcatcher21.stargazer.block.BlockTypes;
import com.github.starcatcher21.stargazer.block.clases.crystalizer.CrystalizerRenderer;
import com.github.starcatcher21.stargazer.block.clases.grave.GraveRenderer;
import com.github.starcatcher21.stargazer.block.clases.eyes.eyejar.EyeJarModel;
import com.github.starcatcher21.stargazer.block.clases.moon.star_trap.StarTrapModel;
import com.github.starcatcher21.stargazer.block.clases.negative.NegativeBlockEntityRenderer;
import com.github.starcatcher21.stargazer.block.clases.star.aurora.AuroraEntityRenderer;
import com.github.starcatcher21.stargazer.block.clases.star.barrier.StarBarrierBlockEntityRenderer;
import com.github.starcatcher21.stargazer.block.clases.star.cosmic.CosmicBlockEntity;
import com.github.starcatcher21.stargazer.block.clases.star.cosmic.CosmicBlockEntityRenderer;
import com.github.starcatcher21.stargazer.block.clases.star.leaves.StarLeavesEntityRenderer;
import com.github.starcatcher21.stargazer.block.clases.star.star_display.StarDisplay;
import com.github.starcatcher21.stargazer.block.clases.star.star_display.StarDisplayModel;
import com.github.starcatcher21.stargazer.block.clases.star.star_display.StarDisplayRenderer;
import com.github.starcatcher21.stargazer.entity.EntityRegistry;
import com.github.starcatcher21.stargazer.entity.renderers.*;
import com.github.starcatcher21.stargazer.mechanics.dash.DashClient;
import com.github.starcatcher21.stargazer.mechanics.star.StargazeClient;
import com.github.starcatcher21.stargazer.particle.ParticlesClient;
import com.github.starcatcher21.stargazer.screens.recipe.RecipeTypes;
import software.bernie.geckolib.renderer.GeoBlockRenderer;
import com.github.starcatcher21.starlib.events.CommonClientEvents;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

//? if fabric {
/*import com.github.starcatcher21.stargazer.FabricSkyStarRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
*///? }

//? if neoforge {
import net.neoforged.bus.api.IEventBus;
import net.neoforged.api.distmarker.Dist;
//? }

public final class StargazerClient /*? if fabric {*//*implements ClientModInitializer *//*? } */{

    // NeoForge: call from mod constructor. Fabric: call from onInitializeClient.
    public static void initClient(
            //? if neoforge {
            IEventBus modBus
            //? }
    ) {
        Stargazer.LOGGER.info("Loading Block Rendering");

        // ---- Block entity renderers ----
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.COSMIC_BLOCK, (BlockEntityRendererProvider) CosmicBlockEntityRenderer::new);
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.STAR_BARRIER_BLOCK, (BlockEntityRendererProvider) StarBarrierBlockEntityRenderer::new);
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.NEGATIVE_BLOCK, (BlockEntityRendererProvider) NegativeBlockEntityRenderer::new);
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.AURORA, (BlockEntityRendererProvider) AuroraEntityRenderer::new);
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.STAR_LEAVES, (BlockEntityRendererProvider) StarLeavesEntityRenderer::new);
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.GRAVE, (BlockEntityRendererProvider) GraveRenderer::new);
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.CRYSTALIZER, (BlockEntityRendererProvider) CrystalizerRenderer::new);

        Stargazer.LOGGER.info("Loading GeckoLib Block Rendering");

        //? if >= 26.2 {
        /*CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.STAR_TRAP, ctx -> new GeoBlockRenderer<>(ctx, new StarTrapModel()));
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.EYE_JAR, ctx -> new GeoBlockRenderer<>(ctx, new EyeJarModel()));
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.STAR_DISPLAY, (BlockEntityRendererProvider) (ctx -> new StarDisplayRenderer<>(ctx, new StarDisplayModel())));
        *///? } else {
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.STAR_TRAP, ctx -> new GeoBlockRenderer<>(new StarTrapModel()));
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.EYE_JAR, ctx -> new GeoBlockRenderer<>(new EyeJarModel()));
        CommonClientEvents.registerBlockEntityRenderer(
                BlockTypes.STAR_DISPLAY, ctx -> new StarDisplayRenderer(new StarDisplayModel()));
        //? }

        // ---- Entity renderers ----
        CommonClientEvents.registerEntityRenderer(
                EntityRegistry.GHOST_ENTITY, GhostRenderer::new);
        CommonClientEvents.registerEntityRenderer(
                EntityRegistry.AMETHYST_TURTLE_ENTITY, AmethystTurtleRenderer::new);
        CommonClientEvents.registerEntityRenderer(
                EntityRegistry.EYE_BAT_ENTITY, EyeBatRenderer::new);
        CommonClientEvents.registerEntityRenderer(
                EntityRegistry.STAR_ENTITY, StarRenderer::new);
        CommonClientEvents.registerEntityRenderer(
                EntityRegistry.THROWABLE_STAR_ENTITY, ThrownItemRenderer::new);
        CommonClientEvents.registerEntityRenderer(
                EntityRegistry.ROOK_ENTITY, RookRenderer::new);
        CommonClientEvents.registerEntityRenderer(
                EntityRegistry.BLACK_ROOK_ENTITY, BlackRookRenderer::new);
        CommonClientEvents.registerEntityRenderer(
                EntityRegistry.SCRUBY_ENTITY, ScrubyRenderer::new);
        CommonClientEvents.registerEntityRenderer(
                EntityRegistry.BLACK_FOX_ENTITY, BlackFoxRenderer::new);

        // ---- Setup callbacks (safe to .get() anything) ----
        CommonClientEvents.onClientSetup(() -> {
            ParticlesClient.init();
            Keybinds.init();
        });

        CommonClientEvents.onClientTickEnd(client -> {
            if (client != null && client.level != null && client.player != null) {
                DashClient.tick();
                StargazeClient.clientTick(client);
            }
        });

        // ---- Bootstrap the event system ----
        CommonClientEvents.init(
                //? if neoforge {
                modBus
                //? }
        );
    }

    //? if fabric {
    /*@Override
    public void onInitializeClient() {
        initClient();
        RecipeSynchronization.synchronizeRecipeSerializer(RecipeTypes.STAR_CRUSHER_SERIALIZER.get());
        RecipeSynchronization.synchronizeRecipeSerializer(RecipeTypes.MOON_WELDER_SERIALIZER.get());
        RecipeSynchronization.synchronizeRecipeSerializer(RecipeTypes.STARFORGE_SERIALIZER.get());
        RecipeSynchronization.synchronizeRecipeSerializer(RecipeTypes.CRYSTALIZER_SERIALIZER.get());
        FabricSkyStarRenderer.init();
    }
    *///?}
}
