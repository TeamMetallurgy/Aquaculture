package com.teammetallurgy.aquaculture.client;

import com.mojang.serialization.MapCodec;
import com.teammetallurgy.aquaculture.Aquaculture;
import com.teammetallurgy.aquaculture.client.gui.screen.TackleBoxScreen;
import com.teammetallurgy.aquaculture.client.model.NeptunesBountyModel;
import com.teammetallurgy.aquaculture.client.model.TackleBoxModel;
import com.teammetallurgy.aquaculture.client.renderer.blockentity.NeptunesBountyRenderer;
import com.teammetallurgy.aquaculture.client.renderer.blockentity.TackleBoxRenderer;
import com.teammetallurgy.aquaculture.client.renderer.entity.AquaFishRenderer;
import com.teammetallurgy.aquaculture.client.renderer.entity.AquaFishingHookRenderer;
import com.teammetallurgy.aquaculture.client.renderer.entity.FishMountRenderer;
import com.teammetallurgy.aquaculture.client.renderer.entity.TurtleLandRenderer;
import com.teammetallurgy.aquaculture.client.renderer.entity.model.*;
import com.teammetallurgy.aquaculture.client.renderer.special.NeptunesBountySpecialRenderer;
import com.teammetallurgy.aquaculture.client.renderer.special.TackleBoxSpecialRenderer;
import com.teammetallurgy.aquaculture.entity.AquaFishEntity;
import com.teammetallurgy.aquaculture.init.AquaBlockEntities;
import com.teammetallurgy.aquaculture.init.AquaEntities;
import com.teammetallurgy.aquaculture.init.AquaGuis;
import com.teammetallurgy.aquaculture.init.FishRegistry;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SpectralArrowRenderer;
import net.minecraft.client.renderer.entity.TippableArrowRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.standalone.SimpleUnbakedStandaloneModel;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import javax.annotation.Nonnull;

@Mod(value = Aquaculture.MOD_ID, dist = Dist.CLIENT)
public class ClientHandler {
    public static final ModelLayerLocation NEPTUNES_BOUNTY = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "neptunes_bounty"), "neptunes_bounty");
    public static final ModelLayerLocation TACKLE_BOX = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "tackle_box"), "tackle_box");
    public static final ModelLayerLocation TURTLE_LAND_LAYER = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "turtle_land"), "turtle_land");
    public static final ModelLayerLocation TURTLE_LAND_BABY_LAYER = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "turtle_land"), "turtle_land_baby");
    public static final ModelLayerLocation SMALL_MODEL = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "small_model"), "small_model");
    public static final ModelLayerLocation MEDIUM_MODEL = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "medium_model"), "medium_model");
    public static final ModelLayerLocation LARGE_MODEL = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "large_model"), "large_model");
    public static final ModelLayerLocation LONGNOSE_MODEL = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "longnose_model"), "longnose_model");
    public static final ModelLayerLocation CATFISH_MODEL = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "catfish_model"), "catfish_model");
    public static final ModelLayerLocation TROPICAL_FISH_B = new ModelLayerLocation(ModelLayers.TROPICAL_FISH_SMALL.model(), "tropical_fish_b");
    public static final ModelLayerLocation JELLYFISH_MODEL = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "jellyfish_model"), "jellyfish_model");
    public static final Identifier FISH_MOUNT = Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "block/fish_mount");
    public static final StandaloneModelKey<BlockStateModel> FISH_MOUNT_KEY = new StandaloneModelKey<>(() -> "aquaculture: Fish Mount");

    private static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS = DependentDeferredRegister.createBlockEntityRenderers(Aquaculture.MOD_ID);
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(Aquaculture.MOD_ID);
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(Aquaculture.MOD_ID);
    private static final DeferredRegister<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_MODEL_RENDERERS = DeferredRegister.create(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Aquaculture.MOD_ID);

    public ClientHandler(IEventBus modBus) {
        registerBlockEntityRenderers();
        registerEntityRenderers();
        registerMenuScreens();
        registerSpecialModelRenderers();

        BLOCK_ENTITY_RENDERERS.register(modBus);
        ENTITY_RENDERERS.register(modBus);
        MENU_SCREENS.register(modBus);
        SPECIAL_MODEL_RENDERERS.register(modBus);

        modBus.addListener(ClientHandler::registerLayerDefinition);
        modBus.addListener(ClientHandler::registerModels);
    }

    private static void registerBlockEntityRenderers() {
        BLOCK_ENTITY_RENDERERS.registerRenderer(AquaBlockEntities.NEPTUNES_BOUNTY, NeptunesBountyRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(AquaBlockEntities.TACKLE_BOX, TackleBoxRenderer::new);
    }

    private static void registerSpecialModelRenderers() {
        SPECIAL_MODEL_RENDERERS.register("neptunes_bounty", () -> NeptunesBountySpecialRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERERS.register("tackle_box", () -> TackleBoxSpecialRenderer.Unbaked.MAP_CODEC);
    }

    private static void registerMenuScreens() {
        MENU_SCREENS.registerScreen(AquaGuis.TACKLE_BOX, TackleBoxScreen::new);
    }

    private static void registerEntityRenderers() {
        ENTITY_RENDERERS.registerRenderer(AquaEntities.BOBBER, AquaFishingHookRenderer::new);
        for (DeferredHolder<EntityType<?>, EntityType<AquaFishEntity>> fish : FishRegistry.fishEntities) {
            ENTITY_RENDERERS.registerRenderer(fish, new EntityRendererProvider<>() {
                @Override
                @Nonnull
                public EntityRenderer<AquaFishEntity, ?> create(@Nonnull Context context) {
                    return new AquaFishRenderer(context);
                }
            });
        }
        ENTITY_RENDERERS.registerRenderer(AquaEntities.WATER_ARROW, TippableArrowRenderer::new);
        ENTITY_RENDERERS.registerRenderer(AquaEntities.SPECTRAL_WATER_ARROW, SpectralArrowRenderer::new);
        ENTITY_RENDERERS.registerRenderer(AquaEntities.BOX_TURTLE, TurtleLandRenderer::new);
        ENTITY_RENDERERS.registerRenderer(AquaEntities.ARRAU_TURTLE, TurtleLandRenderer::new);
        ENTITY_RENDERERS.registerRenderer(AquaEntities.STARSHELL_TURTLE, TurtleLandRenderer::new);
        ENTITY_RENDERERS.registerRenderer(AquaEntities.FISH_MOUNT, FishMountRenderer::new);
    }

    private static void registerLayerDefinition(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(NEPTUNES_BOUNTY, NeptunesBountyModel::createSingleBodyLayer);
        event.registerLayerDefinition(TACKLE_BOX, TackleBoxModel::createLayer);
        event.registerLayerDefinition(TURTLE_LAND_LAYER, TurtleLandModel::createBodyLayer);
        event.registerLayerDefinition(TURTLE_LAND_BABY_LAYER, () -> TurtleLandModel.createBodyLayer().apply(TurtleLandModel.BABY_TRANSFORMER));
        event.registerLayerDefinition(SMALL_MODEL, FishSmallModel::createBodyLayer);
        event.registerLayerDefinition(MEDIUM_MODEL, FishMediumModel::createBodyLayer);
        event.registerLayerDefinition(LARGE_MODEL, FishLargeModel::createBodyLayer);
        event.registerLayerDefinition(LONGNOSE_MODEL, FishLongnoseModel::createBodyLayer);
        event.registerLayerDefinition(CATFISH_MODEL, FishCathfishModel::createBodyLayer);
        event.registerLayerDefinition(TROPICAL_FISH_B, () -> AquaTropicalFishBModel.createBodyLayer(CubeDeformation.NONE));
        event.registerLayerDefinition(JELLYFISH_MODEL, JellyfishModel::createBodyLayer);
    }

    private static void registerModels(ModelEvent.RegisterStandalone event) {
        event.register(FISH_MOUNT_KEY, SimpleUnbakedStandaloneModel.blockStateModel(FISH_MOUNT));
    }
}