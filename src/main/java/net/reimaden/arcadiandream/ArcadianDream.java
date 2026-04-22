/*
 * Copyright (c) 2022-2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream;

import net.reimaden.arcadiandream.advancement.ModCriteria;
import net.reimaden.arcadiandream.block.ModBlocks;
import net.reimaden.arcadiandream.block.ModDispenserBehavior;
import net.reimaden.arcadiandream.block.entity.ModBlockEntities;
import net.reimaden.arcadiandream.command.ModCommands;
import net.reimaden.arcadiandream.config.ArcadianDreamConfig;
import net.reimaden.arcadiandream.effect.ModEffects;
import net.reimaden.arcadiandream.enchantment.ModEnchantments;
import net.reimaden.arcadiandream.entity.ModAttributes;
import net.reimaden.arcadiandream.entity.ModEntities;
import net.reimaden.arcadiandream.event.ModEvents;
import net.reimaden.arcadiandream.gui.ModScreenHandlers;
import net.reimaden.arcadiandream.integration.curios.CuriosHelper;
import net.reimaden.arcadiandream.item.ModItemGroups;
import net.reimaden.arcadiandream.item.ModItems;
import net.reimaden.arcadiandream.loot.ModLootTableModifiers;
import net.reimaden.arcadiandream.painting.ModPaintings;
import net.reimaden.arcadiandream.particle.ModParticles;
import net.reimaden.arcadiandream.recipe.ModRecipes;
import net.reimaden.arcadiandream.sound.ModSounds;
import net.reimaden.arcadiandream.statistic.ModStats;
import net.reimaden.arcadiandream.villager.ModVillagers;
import net.reimaden.arcadiandream.world.gen.ModWorldGen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.bernie.geckolib.GeckoLib;

public class ArcadianDream {

	public static final String MOD_ID = "arcadiandream";
	public static final String MOD_NAME = "Arcadian Dream";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);
	public static final ArcadianDreamConfig CONFIG = ArcadianDreamConfig.createAndLoad();
	private static final boolean FORGE_RUNTIME = isClassPresent("net.minecraftforge.fml.loading.FMLLoader");

	public static boolean isForgeRuntime() {
		return FORGE_RUNTIME;
	}

	public void onInitialize() {
		LOGGER.info("Initializing, please watch warmly until it is ready.");

		if (!FORGE_RUNTIME) {
			ModItemGroups.register();
		}
		ModItems.register();
		CuriosHelper.registerCurios();
		ModBlocks.register();
		ModPaintings.register();
		ModEntities.register();
		ModBlockEntities.register();
		ModSounds.register();
		ModParticles.register();
		ModDispenserBehavior.register();
		ModRecipes.register();
		ModStats.register();
		ModCriteria.register();
		ModVillagers.register();
		ModCommands.register();
		ModEnchantments.register();
		ModEffects.register();

		ModWorldGen.register();
		ModLootTableModifiers.modify();

		ModEvents.register();
		ModScreenHandlers.register();

		GeckoLib.initialize();
		ModAttributes.register();
	}

	private static boolean isClassPresent(String className) {
		try {
			Class.forName(className, false, ArcadianDream.class.getClassLoader());
			return true;
		} catch (ClassNotFoundException ignored) {
			return false;
		}
	}
}
