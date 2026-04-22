/*
 * Copyright (c) 2026 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.forge;

import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.block.ModBlocks;
import net.reimaden.arcadiandream.block.entity.ModBlockEntities;
import net.reimaden.arcadiandream.effect.ModEffects;
import net.reimaden.arcadiandream.enchantment.ModEnchantments;
import net.reimaden.arcadiandream.entity.ModAttributes;
import net.reimaden.arcadiandream.entity.ModEntities;
import net.reimaden.arcadiandream.gui.ModScreenHandlers;
import net.reimaden.arcadiandream.item.ModItems;
import net.reimaden.arcadiandream.painting.ModPaintings;
import net.reimaden.arcadiandream.particle.ModParticles;
import net.reimaden.arcadiandream.recipe.ModRecipes;
import net.reimaden.arcadiandream.sound.ModSounds;
import net.reimaden.arcadiandream.statistic.ModStats;
import net.reimaden.arcadiandream.villager.ModVillagers;

@Mod(ArcadianDream.MOD_ID)
public class ArcadianDreamForge {

    public ArcadianDreamForge() {
        var modBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModSounds.bootstrap();
        ModBlocks.bootstrap();
        ModEntities.bootstrap();
        ModItems.bootstrap();
        ModBlockEntities.bootstrap();
        ModPaintings.bootstrap();
        ModParticles.bootstrap();
        ModScreenHandlers.bootstrap();
        ModRecipes.bootstrap();
        ModEnchantments.bootstrap();
        ModEffects.bootstrap();
        ModVillagers.bootstrap();
        ModStats.bootstrap();

        ForgeRegistryBridge.register(modBus);
        ModItemGroupsForge.register(modBus);
        modBus.addListener(this::onCommonSetup);
        modBus.addListener(this::onEntityAttributeCreation);
    }

    private void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> new ArcadianDream().onInitialize());
    }

    private void onEntityAttributeCreation(EntityAttributeCreationEvent event) {
        ModAttributes.registerForge(event);
    }
}
