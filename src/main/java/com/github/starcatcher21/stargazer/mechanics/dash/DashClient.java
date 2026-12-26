package com.github.starcatcher21.stargazer.mechanics.dash;

import com.github.starcatcher21.stargazer.Keybinds;
import com.github.starcatcher21.stargazer.StargazerAttributes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.Vec3;

public class DashClient {

    public static final double DASH_SPEED = 1.0;
    private static final double HYPER_H_SPEED  = 3.0;
    private static final double HYPER_V_SPEED  = 0.5;
    private static final double SUPER_H_SPEED  = 0.8;
    private static final double SUPER_V_SPEED  = 1.0;
    private static final double BOUNCE_H_SPEED = 0.8;
    private static final double BOUNCE_V_SPEED = 1.5;

    private static boolean isOnCooldown = false;

    public static int groundCooldown = 2;
    private static int dashCooldown = 2;
    private static int dashes = 0;

    private static Vec3 dashDirection = null;
    private static double dashXRot = 0.0;

    private static boolean willHyper = false;
    private static boolean willSuper = false;
    private static boolean willBounce = false;
    private static Direction bounceDirection = null;

    public static void tick() {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) return;

        if ((canRefresh(player) && groundCooldown == 0) || player.hasInfiniteMaterials()) {
            groundCooldown = 6;
            refresh(player);
        }

        groundCooldown--;
        if (groundCooldown < 0) groundCooldown = 0;

        // Hyper
        if (willHyper) {
            willHyper = false;
            player.setDeltaMovement(new Vec3(
                    player.getLookAngle().x * HYPER_H_SPEED,
                    -HYPER_V_SPEED * 4,
                    player.getLookAngle().z * HYPER_H_SPEED));
            dashCooldown = 2;
        }
        // Super
        if (willSuper) {
            willSuper = false;
            player.setDeltaMovement(new Vec3(
                    player.getLookAngle().x * SUPER_H_SPEED,
                    -SUPER_V_SPEED * 4,
                    player.getLookAngle().z * SUPER_H_SPEED));
            dashCooldown = 2;
        }
        // Wall Bounce
        if (willBounce) {
            willBounce = false;
            if (bounceDirection != null) {
                // 1.21.1 + 26.2: getStepX()/getStepZ() return int (-1, 0, 1).
                player.setDeltaMovement(
                        bounceDirection.getStepX() * BOUNCE_H_SPEED,
                        BOUNCE_V_SPEED,
                        bounceDirection.getStepZ() * BOUNCE_H_SPEED);
            } else {
                player.setDeltaMovement(0, BOUNCE_V_SPEED, 0);
            }
            dashCooldown = 2;
        }

        // During Dash
        Dash:
        if (dashCooldown > 0) {
            dashCooldown--;

            if (dashDirection != null) {
                if (dashCooldown == 0) {
                    Dash.removeDashing(player.getUUID());
                    break Dash;
                }

                player.setDeltaMovement(dashDirection.scale(DASH_SPEED));

                if (Minecraft.getInstance().options.keyJump.isDown()) {
                    if (player.onGround()) {
                        if (dashXRot > 60.0 && dashXRot < 90.0) willHyper = true;
                        if (dashXRot > 15.0 && dashXRot < 60.0) willSuper = true;
                    } else if (dashXRot < -60.0 && player.horizontalCollision) {
                        bounceDirection = player.getMotionDirection().getOpposite();
                        willBounce = true;
                    }
                }
            }
        }

        isOnCooldown = dashCooldown > 0 || dashes == 0;

        // Trigger Dash & send packet to server
        if (Keybinds.DASH_KEY.isDown() && !isOnCooldown()) {
            Dash.setDashing(player.getUUID());

            //? if fabric {
            /*net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(DashPayload.empty());
            *///? } else if >= 26.1.2 {
            /*net.neoforged.neoforge.client.network.ClientPacketDistributor.sendToServer(DashPayload.empty());
            *///? } else {
            net.neoforged.neoforge.network.PacketDistributor.sendToServer(DashPayload.empty());
            //? }

            dashCooldown = 5;
            dashes--;

            dashXRot = player.getYRot();
            dashDirection = player.getLookAngle();
            player.setSprinting(true);
        }
    }

    public static void reset() {
        dashes = 0;
        isOnCooldown = false;
        dashCooldown = 0;
    }

    public static void refresh(LocalPlayer player) {
        dashes = (int) player.getAttributeValue(StargazerAttributes.DASH_LEVEL);
    }

    public static void refresh(LocalPlayer player, int amount) {
        dashes = amount;
    }

    public static boolean canRefresh(LocalPlayer player) {
        return player.onGround()
                || player.getInBlockState().getBlock() instanceof LiquidBlock;
    }

    public static boolean isOnCooldown() {
        return isOnCooldown;
    }
}
