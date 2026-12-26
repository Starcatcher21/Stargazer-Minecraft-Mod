package com.github.starcatcher21.stargazer.mechanics.star;

import net.minecraft.client.Minecraft;

public class StargazeClient {
    private static int timer = 0;

    public static void clientTick(Minecraft client) {
        if (client.player == null) return;

        if (timer > 0) {
            timer--;
            return;
        }

        if (client.player.getXRot() < -60.0 && client.player.isScoping()) {
            //? if fabric {
            /*net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(new StargazePayload());
            *///? } else if >= 26.1.2 {
            /*net.neoforged.neoforge.client.network.ClientPacketDistributor.sendToServer(new StargazePayload());
            *///? } else {
            net.neoforged.neoforge.network.PacketDistributor.sendToServer(new StargazePayload());
            //? }
            timer = 20;
        }
    }
}