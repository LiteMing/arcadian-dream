/*
 * Copyright (c) 2022-2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.block.ModBlocks;
import net.reimaden.arcadiandream.entity.ModEntities;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;
import net.reimaden.arcadiandream.item.custom.armor.OrdinaryHatItem;
import net.reimaden.arcadiandream.item.custom.consumables.GhastlyLanternItem;
import net.reimaden.arcadiandream.item.custom.consumables.HealingCharmItem;
import net.reimaden.arcadiandream.item.custom.consumables.HouraiElixirItem;
import net.reimaden.arcadiandream.item.custom.danmaku.*;
import net.reimaden.arcadiandream.item.custom.misc.*;
import net.reimaden.arcadiandream.item.custom.tools.*;
import net.reimaden.arcadiandream.sound.ModSounds;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModItems {

    public static final int SWORD_ATTACK_DAMAGE = 3;
    public static final float SWORD_ATTACK_SPEED = -2.4f;
    public static final int PICKAXE_ATTACK_DAMAGE = 1;
    public static final float PICKAXE_ATTACK_SPEED = -2.8f;
    public static final int AXE_ATTACK_DAMAGE = 6;
    public static final float AXE_ATTACK_SPEED = -3.1f;
    public static final float SHOVEL_ATTACK_DAMAGE = 1.5f;
    public static final float SHOVEL_ATTACK_SPEED = -3.0f;
    public static final int HOE_ATTACK_DAMAGE = -2;
    public static final float HOE_ATTACK_SPEED = -1.0f;

    private static boolean bootstrapped;

    // Items ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Item POWER_ITEM;
    public static Item BIG_POWER_ITEM;
    public static Item POINT_ITEM;
    public static Item MAX_POINT_ITEM;
    public static Item BOMB_ITEM;
    public static Item LIFE_FRAGMENT;
    public static Item EXTEND_ITEM;
    public static Item STAR_ITEM;
    public static Item FAITH_ITEM;
    public static Item TIME_ORB;

    public static Item DRAGON_GEM;
    public static Item RAW_MAKAITE;
    public static Item MAKAITE_INGOT;
    public static Item ENCHANTED_ICE;
    public static Item HIHIIROKANE_CHUNK;
    public static Item HIHIIROKANE_INGOT;

    public static Item WALL_PASSING_CHISEL;
    public static Item IBUKI_GOURD;
    public static Item HEALING_CHARM;
    public static Item HOURAI_ELIXIR;
    public static Item MAGATAMA_NECKLACE;
    public static Item GHASTLY_LANTERN;
    public static Item FAIRY_CHARM;

    public static Item SPREAD_PATTERN_TEMPLATE;
    public static Item RAY_PATTERN_TEMPLATE;
    public static Item RING_PATTERN_TEMPLATE;
    public static Item ARC_PATTERN_TEMPLATE;
    public static Item DOUBLE_PATTERN_TEMPLATE;
    public static Item TRIPLE_PATTERN_TEMPLATE;
    public static Item SPREAD_PATTERN;
    public static Item RAY_PATTERN;
    public static Item RING_PATTERN;
    public static Item ARC_PATTERN;
    public static Item DOUBLE_PATTERN;
    public static Item TRIPLE_PATTERN;

    public static Item HIHIIROKANE_UPGRADE_SMITHING_TEMPLATE;
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Food ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Item HEAVENLY_PEACH;
    public static Item LAMPREY;
    public static Item COOKED_LAMPREY;
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Armor ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Item ORDINARY_HAT;

    public static Item MAKAITE_HELMET;
    public static Item MAKAITE_CHESTPLATE;
    public static Item MAKAITE_LEGGINGS;
    public static Item MAKAITE_BOOTS;

    public static Item HIHIIROKANE_HELMET;
    public static Item HIHIIROKANE_CHESTPLATE;
    public static Item HIHIIROKANE_LEGGINGS;
    public static Item HIHIIROKANE_BOOTS;
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Tools ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Item MAKAITE_SWORD;
    public static Item MAKAITE_PICKAXE;
    public static Item MAKAITE_AXE;
    public static Item MAKAITE_SHOVEL;
    public static Item MAKAITE_HOE;

    public static Item HIHIIROKANE_SWORD;
    public static Item HIHIIROKANE_PICKAXE;
    public static Item HIHIIROKANE_AXE;
    public static Item HIHIIROKANE_SHOVEL;
    public static Item HIHIIROKANE_HOE;
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Weapons /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Item NUE_TRIDENT;
    public static Item HISOU_SWORD;
    public static Item MOCHI_MALLET;
    public static Item DEATH_SCYTHE;
    public static Item MIRACLE_MALLET;
    public static Item FOLDING_CHAIR;
    public static Item ICICLE_SWORD;
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Danmaku /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Item CIRCLE_BULLET_CORE;
    public static Item BUBBLE_BULLET_CORE;
    public static Item AMULET_BULLET_CORE;
    public static Item STAR_BULLET_CORE;
    public static Item KUNAI_BULLET_CORE;
    public static Item PELLET_BULLET_CORE;

    public static Item CIRCLE_SHOT;
    public static Item BUBBLE_SHOT;
    public static Item AMULET_SHOT;
    public static Item STAR_SHOT;
    public static Item KUNAI_SHOT;
    public static Item PELLET_SHOT;
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Music Discs /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Item MUSIC_DISC_FAIRY_PLAYGROUND;
    public static Item MUSIC_DISC_THE_SHRINE_LONG_FORGOTTEN;
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Spawn Eggs //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Item FAIRY_SPAWN_EGG;
    public static Item SUNFLOWER_FAIRY_SPAWN_EGG;
    public static Item ICE_FAIRY_SPAWN_EGG;
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Block Items
    // The ones that don't require any special settings are in the ModBlocks class
    public static Item MYSTERIOUS_SEAL;
    public static Item MAKAITE_ORE;
    public static Item RAW_MAKAITE_BLOCK;
    public static Item MAKAITE_BLOCK;
    public static Item HIHIIROKANE_BLOCK;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        ModSounds.bootstrap();
        ModBlocks.bootstrap();
        ModEntities.bootstrap();

        registerItem("power_item", () -> new Item(new FabricItemSettings()), value -> POWER_ITEM = value);
        registerItem("big_power_item", () -> new Item(new FabricItemSettings()), value -> BIG_POWER_ITEM = value);
        registerItem("point_item", () -> new Item(new FabricItemSettings()), value -> POINT_ITEM = value);
        registerItem("max_point_item", () -> new Item(new FabricItemSettings()), value -> MAX_POINT_ITEM = value);
        registerItem("bomb_item", () -> new BombItem(new FabricItemSettings().maxCount(8).rarity(Rarity.UNCOMMON)), value -> BOMB_ITEM = value);
        registerItem("life_fragment", () -> new Item(new FabricItemSettings()), value -> LIFE_FRAGMENT = value);
        registerItem("extend_item", () -> new ExtendItem(new FabricItemSettings().maxCount(8).rarity(Rarity.UNCOMMON)), value -> EXTEND_ITEM = value);
        registerItem("star_item", () -> new Item(new FabricItemSettings()), value -> STAR_ITEM = value);
        registerItem("faith_item", () -> new Item(new FabricItemSettings()), value -> FAITH_ITEM = value);
        registerItem("time_orb", () -> new Item(new FabricItemSettings().rarity(Rarity.RARE)), value -> TIME_ORB = value);

        registerItem("dragon_gem", () -> new Item(new FabricItemSettings()), value -> DRAGON_GEM = value);
        registerItem("raw_makaite", () -> new Item(new FabricItemSettings().fireproof()), value -> RAW_MAKAITE = value);
        registerItem("makaite_ingot", () -> new Item(new FabricItemSettings().fireproof()), value -> MAKAITE_INGOT = value);
        registerItem("enchanted_ice", () -> new EnchantedIceItem(new FabricItemSettings().rarity(Rarity.UNCOMMON)), value -> ENCHANTED_ICE = value);
        registerItem("hihiirokane_chunk", () -> new Item(new FabricItemSettings()), value -> HIHIIROKANE_CHUNK = value);
        registerItem("hihiirokane_ingot", () -> new Item(new FabricItemSettings().fireproof()), value -> HIHIIROKANE_INGOT = value);

        registerItem("wall_passing_chisel", () -> new WallPassingChiselItem(new FabricItemSettings().maxDamage(100)), value -> WALL_PASSING_CHISEL = value);
        registerItem("ibuki_gourd", () -> new IbukiGourdItem(new FabricItemSettings().maxCount(1)), value -> IBUKI_GOURD = value);
        registerItem("healing_charm", () -> new HealingCharmItem(new FabricItemSettings().maxCount(16)), value -> HEALING_CHARM = value);
        registerItem("hourai_elixir", () -> new HouraiElixirItem(new FabricItemSettings().maxCount(1).maxDamage(3).rarity(Rarity.EPIC)), value -> HOURAI_ELIXIR = value);
        registerItem("magatama_necklace", () -> new MagatamaNecklaceItem(new FabricItemSettings().maxCount(1).rarity(Rarity.UNCOMMON)), value -> MAGATAMA_NECKLACE = value);
        registerItem("ghastly_lantern", () -> new GhastlyLanternItem(new FabricItemSettings().maxCount(1)), value -> GHASTLY_LANTERN = value);
        registerItem("fairy_charm", () -> new FairyCharmItem(new FabricItemSettings().maxCount(1).rarity(Rarity.UNCOMMON)), value -> FAIRY_CHARM = value);

        registerItem("spread_pattern_template", () -> new PatternTemplateItem(new FabricItemSettings().maxCount(16)), value -> SPREAD_PATTERN_TEMPLATE = value);
        registerItem("ray_pattern_template", () -> new PatternTemplateItem(new FabricItemSettings().maxCount(16)), value -> RAY_PATTERN_TEMPLATE = value);
        registerItem("ring_pattern_template", () -> new PatternTemplateItem(new FabricItemSettings().maxCount(16)), value -> RING_PATTERN_TEMPLATE = value);
        registerItem("arc_pattern_template", () -> new PatternTemplateItem(new FabricItemSettings().maxCount(16)), value -> ARC_PATTERN_TEMPLATE = value);
        registerItem("double_pattern_template", () -> new PatternTemplateItem(new FabricItemSettings().maxCount(16)), value -> DOUBLE_PATTERN_TEMPLATE = value);
        registerItem("triple_pattern_template", () -> new PatternTemplateItem(new FabricItemSettings().maxCount(16)), value -> TRIPLE_PATTERN_TEMPLATE = value);
        registerItem("spread_pattern", () -> new PatternItem(new FabricItemSettings().maxCount(16)), value -> SPREAD_PATTERN = value);
        registerItem("ray_pattern", () -> new PatternItem(new FabricItemSettings().maxCount(16)), value -> RAY_PATTERN = value);
        registerItem("ring_pattern", () -> new PatternItem(new FabricItemSettings().maxCount(16)), value -> RING_PATTERN = value);
        registerItem("arc_pattern", () -> new PatternItem(new FabricItemSettings().maxCount(16)), value -> ARC_PATTERN = value);
        registerItem("double_pattern", () -> new PatternItem(new FabricItemSettings().maxCount(16)), value -> DOUBLE_PATTERN = value);
        registerItem("triple_pattern", () -> new PatternItem(new FabricItemSettings().maxCount(16)), value -> TRIPLE_PATTERN = value);

        registerItem("hihiirokane_upgrade_smithing_template", ModSmithingTemplateItem::createHihiirokaneUpgrade,
                value -> HIHIIROKANE_UPGRADE_SMITHING_TEMPLATE = value);

        registerItem("heavenly_peach", () -> new Item(new FabricItemSettings().maxCount(16).food(ModFoodComponents.HEAVENLY_PEACH)),
                value -> HEAVENLY_PEACH = value);
        registerItem("lamprey", () -> new Item(new FabricItemSettings().food(ModFoodComponents.LAMPREY)), value -> LAMPREY = value);
        registerItem("cooked_lamprey", () -> new Item(new FabricItemSettings().food(ModFoodComponents.COOKED_LAMPREY)),
                value -> COOKED_LAMPREY = value);

        registerItem("ordinary_hat", () -> new OrdinaryHatItem(ModArmorMaterials.ORDINARY, ArmorItem.Type.HELMET, new FabricItemSettings()),
                value -> ORDINARY_HAT = value);
        registerItem("makaite_helmet", () -> new ArmorItem(ModArmorMaterials.MAKAITE, ArmorItem.Type.HELMET, new FabricItemSettings().fireproof()),
                value -> MAKAITE_HELMET = value);
        registerItem("makaite_chestplate", () -> new ArmorItem(ModArmorMaterials.MAKAITE, ArmorItem.Type.CHESTPLATE, new FabricItemSettings().fireproof()),
                value -> MAKAITE_CHESTPLATE = value);
        registerItem("makaite_leggings", () -> new ArmorItem(ModArmorMaterials.MAKAITE, ArmorItem.Type.LEGGINGS, new FabricItemSettings().fireproof()),
                value -> MAKAITE_LEGGINGS = value);
        registerItem("makaite_boots", () -> new ArmorItem(ModArmorMaterials.MAKAITE, ArmorItem.Type.BOOTS, new FabricItemSettings().fireproof()),
                value -> MAKAITE_BOOTS = value);

        registerItem("hihiirokane_helmet", () -> new ArmorItem(ModArmorMaterials.HIHIIROKANE, ArmorItem.Type.HELMET, new FabricItemSettings().fireproof()),
                value -> HIHIIROKANE_HELMET = value);
        registerItem("hihiirokane_chestplate", () -> new ArmorItem(ModArmorMaterials.HIHIIROKANE, ArmorItem.Type.CHESTPLATE, new FabricItemSettings().fireproof()),
                value -> HIHIIROKANE_CHESTPLATE = value);
        registerItem("hihiirokane_leggings", () -> new ArmorItem(ModArmorMaterials.HIHIIROKANE, ArmorItem.Type.LEGGINGS, new FabricItemSettings().fireproof()),
                value -> HIHIIROKANE_LEGGINGS = value);
        registerItem("hihiirokane_boots", () -> new ArmorItem(ModArmorMaterials.HIHIIROKANE, ArmorItem.Type.BOOTS, new FabricItemSettings().fireproof()),
                value -> HIHIIROKANE_BOOTS = value);

        registerItem("makaite_sword", () -> new SwordItem(ModToolMaterials.MAKAITE, SWORD_ATTACK_DAMAGE, SWORD_ATTACK_SPEED, new FabricItemSettings().fireproof()),
                value -> MAKAITE_SWORD = value);
        registerItem("makaite_pickaxe", () -> new PickaxeItem(ModToolMaterials.MAKAITE, PICKAXE_ATTACK_DAMAGE, PICKAXE_ATTACK_SPEED, new FabricItemSettings().fireproof()),
                value -> MAKAITE_PICKAXE = value);
        registerItem("makaite_axe", () -> new AxeItem(ModToolMaterials.MAKAITE, AXE_ATTACK_DAMAGE, AXE_ATTACK_SPEED, new FabricItemSettings().fireproof()),
                value -> MAKAITE_AXE = value);
        registerItem("makaite_shovel", () -> new ShovelItem(ModToolMaterials.MAKAITE, SHOVEL_ATTACK_DAMAGE, SHOVEL_ATTACK_SPEED, new FabricItemSettings().fireproof()),
                value -> MAKAITE_SHOVEL = value);
        registerItem("makaite_hoe", () -> new HoeItem(ModToolMaterials.MAKAITE, HOE_ATTACK_DAMAGE, HOE_ATTACK_SPEED, new FabricItemSettings().fireproof()),
                value -> MAKAITE_HOE = value);

        registerItem("hihiirokane_sword", () -> new HihiirokaneSwordItem(ModToolMaterials.HIHIIROKANE, SWORD_ATTACK_DAMAGE, SWORD_ATTACK_SPEED,
                new FabricItemSettings().fireproof()), value -> HIHIIROKANE_SWORD = value);
        registerItem("hihiirokane_pickaxe", () -> new HihiirokanePickaxeItem(ModToolMaterials.HIHIIROKANE, PICKAXE_ATTACK_DAMAGE, PICKAXE_ATTACK_SPEED,
                new FabricItemSettings().fireproof()), value -> HIHIIROKANE_PICKAXE = value);
        registerItem("hihiirokane_axe", () -> new HihiirokaneAxeItem(ModToolMaterials.HIHIIROKANE, AXE_ATTACK_DAMAGE, AXE_ATTACK_SPEED,
                new FabricItemSettings().fireproof()), value -> HIHIIROKANE_AXE = value);
        registerItem("hihiirokane_shovel", () -> new HihiirokaneShovelItem(ModToolMaterials.HIHIIROKANE, SHOVEL_ATTACK_DAMAGE, SHOVEL_ATTACK_SPEED,
                new FabricItemSettings().fireproof()), value -> HIHIIROKANE_SHOVEL = value);
        registerItem("hihiirokane_hoe", () -> new HihiirokaneHoeItem(ModToolMaterials.HIHIIROKANE, HOE_ATTACK_DAMAGE, HOE_ATTACK_SPEED,
                new FabricItemSettings().fireproof()), value -> HIHIIROKANE_HOE = value);

        registerItem("nue_trident", () -> new NueTridentItem(ToolMaterials.NETHERITE, 5, -2.9f, new FabricItemSettings().fireproof()),
                value -> NUE_TRIDENT = value);
        registerItem("hisou_sword", () -> new SwordItem(ModToolMaterials.HISOU, 3, -2.0f, new FabricItemSettings()), value -> HISOU_SWORD = value);
        registerItem("mochi_mallet", () -> new MochiMalletItem(ModToolMaterials.MOCHI_MALLET, 3, -3.2f, new FabricItemSettings()),
                value -> MOCHI_MALLET = value);
        registerItem("death_scythe", () -> new DeathScytheItem(ToolMaterials.IRON, 4, -3.0f, new FabricItemSettings()),
                value -> DEATH_SCYTHE = value);
        registerItem("miracle_mallet", () -> new MiracleMalletItem(ToolMaterials.DIAMOND, 3, -3.2f,
                new FabricItemSettings().rarity(Rarity.RARE)), value -> MIRACLE_MALLET = value);
        registerItem("folding_chair", () -> new FoldingChairItem(ToolMaterials.IRON, 1, -3.1f,
                new FabricItemSettings().maxDamage(ToolMaterials.IRON.getDurability() - 50)), value -> FOLDING_CHAIR = value);
        registerItem("icicle_sword", () -> new IcicleSwordItem(ModToolMaterials.ENCHANTED_ICE, 3, -2.4f,
                new FabricItemSettings().rarity(Rarity.UNCOMMON)), value -> ICICLE_SWORD = value);

        registerItem("circle_bullet_core", () -> new BulletCoreItem(new FabricItemSettings()), value -> CIRCLE_BULLET_CORE = value);
        registerItem("bubble_bullet_core", () -> new BulletCoreItem(new FabricItemSettings()), value -> BUBBLE_BULLET_CORE = value);
        registerItem("amulet_bullet_core", () -> new BulletCoreItem(new FabricItemSettings()), value -> AMULET_BULLET_CORE = value);
        registerItem("star_bullet_core", () -> new BulletCoreItem(new FabricItemSettings()), value -> STAR_BULLET_CORE = value);
        registerItem("kunai_bullet_core", () -> new BulletCoreItem(new FabricItemSettings()), value -> KUNAI_BULLET_CORE = value);
        registerItem("pellet_bullet_core", () -> new BulletCoreItem(new FabricItemSettings()), value -> PELLET_BULLET_CORE = value);

        registerItem("circle_shot", () -> new CircleShotItem(new FabricItemSettings().maxDamage(100),
                2, 0.8f, 100, 2, 0.0f, 0.0f, "spread", 1, 12, 2.0f, 200, 100, 90, 25), value -> CIRCLE_SHOT = value);
        registerItem("bubble_shot", () -> new BubbleShotItem(new FabricItemSettings().maxDamage(250),
                4, 0.4f, 100, 10, 0.0f, 0.0f, "spread", 1, 15, 0.8f, 200, 200, 90, 12), value -> BUBBLE_SHOT = value);
        registerItem("amulet_shot", () -> new AmuletShotItem(new FabricItemSettings().maxDamage(100),
                1, 0.8f, 100, 5, 0.0f, 0.0f, "spread", 1, 10, 1.8f, 200, 150, 90, 20), value -> AMULET_SHOT = value);
        registerItem("star_shot", () -> new StarShotItem(new FabricItemSettings().maxDamage(150),
                1, 0.65f, 100, 5, 0.0f, 0.0f, "spread", 1, 10, 2.0f, 200, 120, 90, 25), value -> STAR_SHOT = value);
        registerItem("kunai_shot", () -> new KunaiShotItem(new FabricItemSettings().maxDamage(125),
                1, 0.8f, 100, 5, 0.0f, 0.0f, "spread", 1, 8, 1.8f, 200, 100, 90, 18), value -> KUNAI_SHOT = value);
        registerItem("pellet_shot", () -> new PelletShotItem(new FabricItemSettings().maxDamage(100),
                1, 1.2f, 80, 2, 0.0f, 0.0f, "spread", 1, 6, 2.0f, 200, 100, 90, 40), value -> PELLET_SHOT = value);

        registerItem("music_disc_fairy_playground", () -> new MusicDiscItem(10, ModSounds.MUSIC_DISC_FAIRY_PLAYGROUND,
                new FabricItemSettings().maxCount(1).rarity(Rarity.RARE), 180), value -> MUSIC_DISC_FAIRY_PLAYGROUND = value);
        registerItem("music_disc_the_shrine_long_forgotten", () -> new MusicDiscItem(14, ModSounds.MUSIC_DISC_THE_SHRINE_LONG_FORGOTTEN,
                new FabricItemSettings().maxCount(1).rarity(Rarity.RARE), 134), value -> MUSIC_DISC_THE_SHRINE_LONG_FORGOTTEN = value);

        registerItem("fairy_spawn_egg", () -> createSpawnEggItem(() -> ModEntities.FAIRY, 0x004BCC, 0xF6FF5F),
                value -> FAIRY_SPAWN_EGG = value);
        registerItem("sunflower_fairy_spawn_egg", () -> createSpawnEggItem(() -> ModEntities.SUNFLOWER_FAIRY, 0xEFEFEF, 0xFBD405),
                value -> SUNFLOWER_FAIRY_SPAWN_EGG = value);
        registerItem("ice_fairy_spawn_egg", () -> createSpawnEggItem(() -> ModEntities.ICE_FAIRY, 0xABF0FF, 0xC6FBFF),
                value -> ICE_FAIRY_SPAWN_EGG = value);

        registerBlockItem("mysterious_seal", () -> new BlockItem(ModBlocks.MYSTERIOUS_SEAL, new FabricItemSettings().rarity(Rarity.RARE)),
                value -> MYSTERIOUS_SEAL = value);
        registerBlockItem("makaite_ore", () -> new BlockItem(ModBlocks.MAKAITE_ORE, new FabricItemSettings().fireproof()), value -> MAKAITE_ORE = value);
        registerBlockItem("raw_makaite_block", () -> new BlockItem(ModBlocks.RAW_MAKAITE_BLOCK, new FabricItemSettings().fireproof()),
                value -> RAW_MAKAITE_BLOCK = value);
        registerBlockItem("makaite_block", () -> new BlockItem(ModBlocks.MAKAITE_BLOCK, new FabricItemSettings().fireproof()), value -> MAKAITE_BLOCK = value);
        registerBlockItem("hihiirokane_block", () -> new BlockItem(ModBlocks.HIHIIROKANE_BLOCK, new FabricItemSettings().fireproof()),
                value -> HIHIIROKANE_BLOCK = value);

        registerDefaultBlockItem("onbashira", () -> ModBlocks.ONBASHIRA);
        registerDefaultBlockItem("onbashira_pillar", () -> ModBlocks.ONBASHIRA_PILLAR);
        registerDefaultBlockItem("ritual_shrine", () -> ModBlocks.RITUAL_SHRINE);
        registerDefaultBlockItem("danmaku_crafting_table", () -> ModBlocks.DANMAKU_CRAFTING_TABLE);
        registerDefaultBlockItem("dragon_gem_ore", () -> ModBlocks.DRAGON_GEM_ORE);
        registerDefaultBlockItem("deepslate_dragon_gem_ore", () -> ModBlocks.DEEPSLATE_DRAGON_GEM_ORE);
        registerDefaultBlockItem("end_stone_dragon_gem_ore", () -> ModBlocks.END_STONE_DRAGON_GEM_ORE);
        registerDefaultBlockItem("hihiirokane_ore", () -> ModBlocks.HIHIIROKANE_ORE);
        registerDefaultBlockItem("deepslate_hihiirokane_ore", () -> ModBlocks.DEEPSLATE_HIHIIROKANE_ORE);
        registerDefaultBlockItem("hihiirokane_chunk_block", () -> ModBlocks.HIHIIROKANE_CHUNK_BLOCK);
        registerDefaultBlockItem("dragon_gem_block", () -> ModBlocks.DRAGON_GEM_BLOCK);
    }

    private static void registerItem(String name, Supplier<? extends Item> factory, Consumer<Item> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerItem(name, factory::get, setter);
            return;
        }

        setter.accept(Registry.register(Registries.ITEM, new Identifier(ArcadianDream.MOD_ID, name), factory.get()));
    }

    private static void registerBlockItem(String name, Supplier<BlockItem> factory, Consumer<Item> setter) {
        registerItem(name, factory::get, setter);
    }

    private static Item createSpawnEggItem(Supplier<? extends EntityType<? extends MobEntity>> typeSupplier, int primaryColor, int secondaryColor) {
        FabricItemSettings settings = new FabricItemSettings();

        if (ArcadianDream.isForgeRuntime()) {
            return ForgeRegistryBridge.createSpawnEggItem(typeSupplier, primaryColor, secondaryColor, settings);
        }

        return new SpawnEggItem(typeSupplier.get(), primaryColor, secondaryColor, settings);
    }

    private static void registerDefaultBlockItem(String name, Supplier<Block> blockSupplier) {
        if (!ArcadianDream.isForgeRuntime()) {
            return;
        }

        ForgeRegistryBridge.registerItem(name, () -> new BlockItem(blockSupplier.get(), new FabricItemSettings()), item -> {});
    }

    private static void addCompostables() {
        addToComposterRegistry(HEAVENLY_PEACH, 0.65f);
    }

    @SuppressWarnings("SameParameterValue")
    private static void addToComposterRegistry(Item item, float chance) {
        CompostingChanceRegistry.INSTANCE.add(item, chance);
    }

    private static void addFuel() {
        addToFuelRegistry(ModBlocks.ONBASHIRA.asItem(), 300);
        addToFuelRegistry(ModBlocks.ONBASHIRA_PILLAR.asItem(), 300);
        addToFuelRegistry(ModBlocks.DANMAKU_CRAFTING_TABLE.asItem(), 300);
        addToFuelRegistry(MOCHI_MALLET, 200);
        addToFuelRegistry(ORDINARY_HAT, 100);
    }

    private static void addToFuelRegistry(Item item, int fuelTime) {
        FuelRegistry.INSTANCE.add(item, fuelTime);
    }

    public static void register() {
        bootstrap();
        ArcadianDream.LOGGER.debug("Registering items for " + ArcadianDream.MOD_ID);

        addCompostables();
        addFuel();
    }
}
