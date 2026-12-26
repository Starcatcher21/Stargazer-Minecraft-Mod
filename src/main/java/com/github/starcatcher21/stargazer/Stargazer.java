package com.github.starcatcher21.stargazer;

import com.github.starcatcher21.stargazer.CreativeTab.ItemGroup;
import com.github.starcatcher21.stargazer.block.BlockTypes;
import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.stargazer.compat.jei.ClientRecipes;
import com.github.starcatcher21.stargazer.energy.EnergyCapabilities;
//? if neoforge {
import com.github.starcatcher21.stargazer.item.armor.ArmorMaterial;
import com.github.starcatcher21.stargazer.datagen.NeoForgeDataGenerator;
import com.github.starcatcher21.stargazer.particle.NeoforgeParticleRegistration;
//? }
import com.github.starcatcher21.stargazer.effects.Potions;
import com.github.starcatcher21.stargazer.effects.StatusEffects;
import com.github.starcatcher21.stargazer.entity.EntityRegistry;
//? if >= 26.1.2 {
/*import com.github.starcatcher21.stargazer.item.ConsumeEffectsRegistry;
*///? }
import com.github.starcatcher21.stargazer.item.ModItems;
import com.github.starcatcher21.stargazer.mechanics.DamageTypeRegistry;
import com.github.starcatcher21.stargazer.mechanics.PlayerCosmicGrav;
import com.github.starcatcher21.stargazer.mechanics.PlayerRedOrbGrav;
import com.github.starcatcher21.stargazer.mechanics.PointOfIntrests;
import com.github.starcatcher21.stargazer.mechanics.advancements.Criterias;
import com.github.starcatcher21.stargazer.nbt.ComponentTypes;
import com.github.starcatcher21.stargazer.nbt.Patterns;
import com.github.starcatcher21.stargazer.nbt.StarPattern;
import com.github.starcatcher21.stargazer.network.MoonRulePayload;
import com.github.starcatcher21.stargazer.particle.Particles;
import com.github.starcatcher21.stargazer.renderer.CustomRederPipelines;
import com.github.starcatcher21.stargazer.screens.ScreenHandlerTypes;
import com.github.starcatcher21.stargazer.screens.recipe.RecipeTypes;
import com.github.starcatcher21.stargazer.sound.SoundEffects;
import com.github.starcatcher21.stargazer.stats.ModStats;
import com.github.starcatcher21.stargazer.villager.ModTraids;
import com.github.starcatcher21.stargazer.world.SpaceStationDimensions;
import com.github.starcatcher21.stargazer.worldgen.BiomeReg;
import com.github.starcatcher21.stargazer.worldgen.BiomeTags;
import com.github.starcatcher21.stargazer.worldgen.CustomFeatures;
import com.github.starcatcher21.stargazer.worldgen.features.PlacedFeatures;
import com.github.starcatcher21.stargazer.worldgen.features.trees.TreesRegistry;
import com.github.starcatcher21.starlib.events.CommonEvents;
import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.github.starcatcher21.stargazer.villager.ModVillagers.init;

//? if fabric {
/*import com.github.starcatcher21.stargazer.GameRules;
import com.github.starcatcher21.stargazer.StargazerAttributes;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;
*///?}

import java.util.concurrent.atomic.AtomicBoolean;

//? if neoforge {
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
//?}

//? if neoforge && < 26.1.2 {
import com.github.starcatcher21.stargazer.renderer.NeoforgeEffects;
//? }

//? if neoforge {
@Mod(Stargazer.MOD_ID)
//?}
public final class Stargazer
//? if fabric {
        /*implements ModInitializer
*///?}
{
    public static final String MOD_ID = "stargazer";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    //? if fabric {
    /*@Override
    public void onInitialize() {
        initCommon();
        PlacedFeatures.init();
        EnergyCapabilities.registerEnergyStorages();
        FabricDefaultAttributeRegistry.register(
                EntityTypes.PLAYER,
                Player.createAttributes().add(StargazerAttributes.DASH_LEVEL, 0.0)
        );
    }
    *///?}

    //? if neoforge {
    public Stargazer(IEventBus modEventBus, Dist dist) {
        modEventBus.addListener(this::commonSetup);
        //? if >= 26.1.2 {
        /*modEventBus.addListener(
                net.neoforged.neoforge.data.event.GatherDataEvent.Server.class,
                com.github.starcatcher21.stargazer.datagen.NeoForgeDataGenerator::gatherServerData
        );
        modEventBus.addListener(
                net.neoforged.neoforge.data.event.GatherDataEvent.Client.class,
                com.github.starcatcher21.stargazer.datagen.NeoForgeDataGenerator::gatherClientData
        );
        *///?} else {
        modEventBus.addListener(NeoForgeDataGenerator::gatherData);
        ArmorMaterial.register(modEventBus);
        //?}

        RegistryKeys.ENTITY_DATA_SERIALIZERS.register(modEventBus);
        StargazerAttributes.init(modEventBus);
        //? if < 26.1.2 {
        Criterias.init(modEventBus);
        //?}

        initCommon(modEventBus);
        //? if < 26.1.2 {
        modEventBus.addListener(CustomRederPipelines::onRegisterShaders);
        //? } else {
        
        //? }
//        modEventBus.addListener(CustomRederPipelines::onRegisterRenderPipelines);
//        modEventBus.addListener(RegistryKeys::onNewRegistry);
        if (dist.isClient()) {
            modEventBus.addListener(NeoForgeClientScreensEvents::registerScreens);
            //? if < 26.1.2 {
            modEventBus.addListener(NeoforgeEffects::onRegisterEffects);
            //?} else {
            /*NeoForge.EVENT_BUS.register(ClientRecipes.Sync.class);
            NeoForge.EVENT_BUS.register(ClientRecipes.Receive.class);
            *///? }
            modEventBus.addListener(NeoforgeParticleRegistration::register);
            StargazerClient.initClient(modEventBus);
            NeoForge.EVENT_BUS.addListener(StargazerNeoForgeRenderEvents::onRenderLevelStage);
        }
        modEventBus.addListener(StargazerNeoForgeAttributes::onEntityAttributeModification);
        EnergyCapabilities.init(modEventBus);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }
    //?}

    private static boolean lastMoonRule = true;

    public static void initCommon(
            //? if neoforge {
            IEventBus modEventBus
            //? }
    ) {
        EntityRegistry.init(
                //? if neoforge {
                modEventBus
                //? }
        );
        StargazerNetworking.registerPackets();
        SoundEffects.init(
                //? if neoforge {
                modEventBus
                //? }
        );
        StatusEffects.init(
                //? if neoforge {
                modEventBus
                //? }
        );
        ModBlock.init(
                //? if neoforge {
                modEventBus
                //? }
        );
        ModItems.init(
                //? if neoforge {
                modEventBus
                //? }
        );
        RegistryKeys.init();
        ComponentTypes.init(
                //? if neoforge {
                modEventBus
                //? }
        );
        StarPattern.init();
        Patterns.init();
        ScreenHandlerTypes.init(
                //? if neoforge {
                modEventBus
                //? }
        );
        CustomFeatures.init();
        Potions.init(
                //? if neoforge {
                modEventBus
                //? }
        );
        GameRules.init();
        DamageTypeRegistry.init();
        BiomeReg.init();
        BiomeTags.init();
        //? if >= 26.1.2 {
        /*ConsumeEffectsRegistry.init();
        *///? }
        BlockTypes.init(
                //? if neoforge {
                modEventBus
                //? }
        );
        PointOfIntrests.init();
        ItemGroup.init();
        CustomTags.init();
        Particles.init(
                //? if neoforge {
                modEventBus
                //? }
        );
        CommonEvents.onServerAboutToStart(server -> {
            TreesRegistry.init();
        });
        PlacedFeatures.init();
        ModStats.init();
        init();
        Criterias.init();

        CommonEvents.onServerAboutToStart(server -> {
            var registryManager = server.registryAccess();
            //? if >= 26.1.2 {
            /*long patternCount = registryManager.lookupOrThrow(RegistryKeys.STAR_PATTERN).size();
             *///?} else {
            long patternCount = registryManager.lookupOrThrow(RegistryKeys.STAR_PATTERN).listElements().count();
            //?}
            LOGGER.info("Loaded: " + patternCount + " Star Patterns");
        });

        CommonEvents.onSetup(() -> {
            ModStats.setup();
        });

        CommonEvents.onServerLevelTickPost( level -> {
            for (ServerPlayer player : level.players()) {
                PlayerCosmicGrav.tick(player);
                PlayerRedOrbGrav.tick(player);
            }
        });
        CommonEvents.onServerTickPost(server -> {
            AtomicBoolean current = new AtomicBoolean(true);
            //? if < 26.1.2 {
            current.set(server.overworld()
                    .getGameRules()
                    .getBoolean(GameRules.MOON));
            //? } else {
            /*GameRules.MOON.listen(rule -> {
                current.set(server.overworld()
                        .getGameRules()
                        .get(rule));
            });
            *///? }

            if (current.get() != lastMoonRule) {
                lastMoonRule = current.get();

                for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                    //? if fabric {
                    /*if (net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking.canSend(player, MoonRulePayload.TYPE)) {
                        net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking.send(player, new MoonRulePayload(current.get()));
                    }
                    *///? } else {
                    if (player.connection.hasChannel(MoonRulePayload.TYPE)) {
                        net.neoforged.neoforge.network.PacketDistributor.sendToPlayer(player, new MoonRulePayload(current.get()));
                    }
                    //? }
                }
            }
        });

        ModTraids.init();
        RecipeTypes.init();
        SpaceStationDimensions.init();
        CommonEvents.init(
                //? if neoforge {
                modEventBus
                //? }
        );
    }
}
