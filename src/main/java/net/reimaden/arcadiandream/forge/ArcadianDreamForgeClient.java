/*
 * Copyright (c) 2026 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.forge;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.block.ModBlocks;
import net.reimaden.arcadiandream.block.entity.ModBlockEntities;
import net.reimaden.arcadiandream.block.entity.client.OnbashiraBlockEntityRenderer;
import net.reimaden.arcadiandream.block.entity.client.RitualShrineBlockEntityRenderer;
import net.reimaden.arcadiandream.entity.ModEntities;
import net.reimaden.arcadiandream.entity.client.renderers.*;
import net.reimaden.arcadiandream.gui.ModScreenHandlers;
import net.reimaden.arcadiandream.item.custom.danmaku.DyeableBullet;
import net.reimaden.arcadiandream.model.ModEntityModelLayers;
import net.reimaden.arcadiandream.model.ModModelProviders;
import net.reimaden.arcadiandream.model.trinket.MagatamaNecklaceModel;
import net.reimaden.arcadiandream.model.trinket.ModTrinketRenderers;
import net.reimaden.arcadiandream.networking.ModMessages;
import net.reimaden.arcadiandream.particle.ModParticles;
import net.reimaden.arcadiandream.particle.custom.BulletCancelParticle;
import net.reimaden.arcadiandream.particle.custom.BulletDespawnParticle;
import net.reimaden.arcadiandream.particle.custom.ExtendParticle;
import net.reimaden.arcadiandream.particle.custom.RitualParticle;
import net.reimaden.arcadiandream.util.ModTags;
import net.reimaden.arcadiandream.util.client.ModModelPredicateProvider;

@Mod.EventBusSubscriber(modid = ArcadianDream.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ArcadianDreamForgeClient {

    private ArcadianDreamForgeClient() {}

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ModMessages.registerS2CPackets();
            ModModelPredicateProvider.register();
            ModScreenHandlers.registerClient();
            ModTrinketRenderers.register();
            RenderLayers.setRenderLayer(ModBlocks.MYSTERIOUS_SEAL, RenderLayer.getCutout());
        });
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.CIRCLE_BULLET, ctx -> new BulletEntityRenderer(ctx, 1.0f));
        event.registerEntityRenderer(ModEntities.BUBBLE_BULLET, ctx -> new BulletEntityRenderer(ctx, 4.0f));
        event.registerEntityRenderer(ModEntities.AMULET_BULLET, ctx -> new FlatBulletEntityRenderer(ctx, 1.0f));
        event.registerEntityRenderer(ModEntities.STAR_BULLET, ctx -> new StarBulletEntityRenderer(ctx, 2.0f));
        event.registerEntityRenderer(ModEntities.KUNAI_BULLET, ctx -> new FlatBulletEntityRenderer(ctx, 1.0f));
        event.registerEntityRenderer(ModEntities.PELLET_BULLET, ctx -> new BulletEntityRenderer(ctx, 1.0f));

        event.registerEntityRenderer(ModEntities.FAIRY, FairyEntityRenderer::new);
        event.registerEntityRenderer(ModEntities.SUNFLOWER_FAIRY, SunflowerFairyEntityRenderer::new);
        event.registerEntityRenderer(ModEntities.ICE_FAIRY, IceFairyEntityRenderer::new);

        event.registerBlockEntityRenderer(ModBlockEntities.ONBASHIRA, OnbashiraBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.RITUAL_SHRINE, RitualShrineBlockEntityRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModEntityModelLayers.MAGATAMA_NECKLACE, MagatamaNecklaceModel::getTexturedModelData);
    }

    @SubscribeEvent
    public static void onRegisterItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> tintIndex > 0 ? -1 : ((DyeableBullet) stack.getItem()).getColor(stack), ModTags.SHOTS.toArray(Item[]::new));
    }

    @SubscribeEvent
    public static void onRegisterAdditionalModels(ModelEvent.RegisterAdditional event) {
        event.register(ModModelProviders.NUE_TRIDENT);
        event.register(ModModelProviders.FOLDING_CHAIR);
    }

    @SubscribeEvent
    public static void onRegisterParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.BULLET_DESPAWN, BulletDespawnParticle.Factory::new);
        event.registerSpriteSet(ModParticles.BULLET_CANCEL, BulletCancelParticle.Factory::new);
        event.registerSpriteSet(ModParticles.EXTEND, ExtendParticle.Factory::new);
        event.registerSpriteSet(ModParticles.RITUAL, RitualParticle.Factory::new);
    }
}
