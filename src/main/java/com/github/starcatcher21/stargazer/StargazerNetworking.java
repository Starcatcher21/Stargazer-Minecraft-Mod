package com.github.starcatcher21.stargazer;

import com.github.starcatcher21.stargazer.mechanics.dash.DashPayload;
import com.github.starcatcher21.stargazer.mechanics.dash.DashServer;
import com.github.starcatcher21.stargazer.mechanics.star.StargazePayload;
import com.github.starcatcher21.stargazer.mechanics.star.StargazeServer;
import com.github.starcatcher21.stargazer.network.MoonRulePayload;
import net.minecraft.server.level.ServerPlayer;

//? if fabric {
/*import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
*///? } else {
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
//? }

//? if neoforge {
@EventBusSubscriber(modid = Stargazer.MOD_ID)
//? }
public class StargazerNetworking {
    private static boolean cachedMoonRule = true;

    public static boolean isMoonRuleEnabled() {
        return cachedMoonRule;
    }

    public static void registerPackets() {
        //? if fabric {
        /*PayloadTypeRegistry.serverboundPlay().register(StargazePayload.TYPE, StargazePayload.STREAM_CODEC);
        PayloadTypeRegistry.serverboundPlay().register(DashPayload.TYPE, DashPayload.STREAM_CODEC);
        PayloadTypeRegistry.clientboundPlay().register(MoonRulePayload.TYPE, MoonRulePayload.STREAM_CODEC);
        ServerPlayNetworking.registerGlobalReceiver(StargazePayload.TYPE, (payload, context) ->
                StargazeServer.handleStarCatchRequest(context.player()));
        ServerPlayNetworking.registerGlobalReceiver(DashPayload.TYPE, (payload, context) ->
                DashServer.handleDashRequest(context.player()));
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            registerFabricClientReceiver();
        }
        Stargazer.LOGGER.info("Stargazer packets registered");
        *///? }
    }

    //? if fabric {
    /*private static void registerFabricClientReceiver() {
        ClientPlayNetworking.registerGlobalReceiver(MoonRulePayload.TYPE, (payload, context) ->
                cachedMoonRule = payload.moonRuleEnabled());
    }
    *///? } else {
    @SubscribeEvent
    public static void registerNativePackets(RegisterPayloadHandlersEvent event) {
        var registrar = event.registrar("1").optional();
        registrar.playToServer(StargazePayload.TYPE, StargazePayload.STREAM_CODEC, (payload, context) ->
                StargazeServer.handleStarCatchRequest((ServerPlayer) context.player()));
        registrar.playToServer(DashPayload.TYPE, DashPayload.STREAM_CODEC, (payload, context) ->
                DashServer.handleDashRequest((ServerPlayer) context.player()));
        registrar.playToClient(MoonRulePayload.TYPE, MoonRulePayload.STREAM_CODEC, (payload, context) ->
                cachedMoonRule = payload.moonRuleEnabled());
        Stargazer.LOGGER.info("Stargazer packets registered");
    }
    //? }
}
