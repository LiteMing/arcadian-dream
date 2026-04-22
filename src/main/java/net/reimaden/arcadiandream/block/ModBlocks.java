/*
 * Copyright (c) 2022-2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.block;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.block.custom.*;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModBlocks {

    private static final int DRAGON_GEM_MIN_XP = 5;
    private static final int DRAGON_GEM_MAX_XP = 10;
    private static boolean bootstrapped;

    // Blocks
    public static Block ONBASHIRA;
    public static Block ONBASHIRA_PILLAR;
    public static Block RITUAL_SHRINE;
    public static Block DANMAKU_CRAFTING_TABLE;
    public static Block MYSTERIOUS_SEAL;

    // Ores
    public static Block DRAGON_GEM_ORE;
    public static Block DEEPSLATE_DRAGON_GEM_ORE;
    public static Block END_STONE_DRAGON_GEM_ORE;
    public static Block MAKAITE_ORE;
    public static Block HIHIIROKANE_ORE;
    public static Block DEEPSLATE_HIHIIROKANE_ORE;

    // Raw Ore Blocks
    public static Block RAW_MAKAITE_BLOCK;

    public static Block HIHIIROKANE_CHUNK_BLOCK;

    // Metal Blocks
    public static Block DRAGON_GEM_BLOCK;
    public static Block MAKAITE_BLOCK;
    public static Block HIHIIROKANE_BLOCK;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        registerBlock("onbashira", () -> new OnbashiraBlock(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS)
                .mapColor(MapColor.SPRUCE_BROWN).strength(2.0f, 1.5f).nonOpaque()), value -> ONBASHIRA = value);
        registerBlock("onbashira_pillar", () -> new OnbashiraPillarBlock(FabricBlockSettings.copyOf(ONBASHIRA)), value -> ONBASHIRA_PILLAR = value);
        registerBlock("ritual_shrine", () -> new RitualShrineBlock(FabricBlockSettings.create().mapColor(MapColor.PURPLE).strength(4.0f, 6.0F)
                .sounds(BlockSoundGroup.AMETHYST_BLOCK).requiresTool().luminance(7)), value -> RITUAL_SHRINE = value);
        registerBlock("danmaku_crafting_table", () -> new DanmakuCraftingTableBlock(FabricBlockSettings.copyOf(Blocks.CRAFTING_TABLE)
                .mapColor(MapColor.DARK_RED).strength(2.5f)), value -> DANMAKU_CRAFTING_TABLE = value);
        registerWithoutItem("mysterious_seal", () -> new MysteriousSealBlock(FabricBlockSettings.create().strength(0.1f).noCollision()
                .sounds(BlockSoundGroup.AZALEA_LEAVES).luminance(5)), value -> MYSTERIOUS_SEAL = value);

        registerBlock("dragon_gem_ore", () -> new ExperienceDroppingBlock(FabricBlockSettings.copyOf(Blocks.STONE).strength(6.0f, 3.0f)
                .luminance(6).requiresTool(), UniformIntProvider.create(DRAGON_GEM_MIN_XP, DRAGON_GEM_MAX_XP)), value -> DRAGON_GEM_ORE = value);
        registerBlock("deepslate_dragon_gem_ore", () -> new ExperienceDroppingBlock(FabricBlockSettings.copyOf(DRAGON_GEM_ORE).strength(7.5f, 3.0f)
                .mapColor(MapColor.DEEPSLATE_GRAY).sounds(BlockSoundGroup.DEEPSLATE), UniformIntProvider.create(DRAGON_GEM_MIN_XP, DRAGON_GEM_MAX_XP)), value -> DEEPSLATE_DRAGON_GEM_ORE = value);
        registerBlock("end_stone_dragon_gem_ore", () -> new ExperienceDroppingBlock(FabricBlockSettings.copyOf(DRAGON_GEM_ORE).strength(12.0f, 9.0f)
                .mapColor(MapColor.PALE_YELLOW), UniformIntProvider.create(DRAGON_GEM_MIN_XP, DRAGON_GEM_MAX_XP)), value -> END_STONE_DRAGON_GEM_ORE = value);

        registerWithoutItem("makaite_ore", () -> new ExperienceDroppingBlock(FabricBlockSettings.copyOf(Blocks.STONE).mapColor(MapColor.DARK_RED)
                .strength(4.0f, 3.0f).requiresTool().sounds(BlockSoundGroup.NETHER_ORE)), value -> MAKAITE_ORE = value);
        registerBlock("hihiirokane_ore", () -> new ExperienceDroppingBlock(FabricBlockSettings.copyOf(Blocks.STONE)
                .strength(20.0f, 12.0f).requiresTool()), value -> HIHIIROKANE_ORE = value);
        registerBlock("deepslate_hihiirokane_ore", () -> new ExperienceDroppingBlock(FabricBlockSettings.copyOf(HIHIIROKANE_ORE).strength(30.0F, 12.0f)
                .mapColor(MapColor.DEEPSLATE_GRAY).sounds(BlockSoundGroup.DEEPSLATE)), value -> DEEPSLATE_HIHIIROKANE_ORE = value);

        registerWithoutItem("raw_makaite_block", () -> new Block(FabricBlockSettings.copyOf(Blocks.STONE).mapColor(MapColor.ORANGE).strength(5.0f, 6.0f)
                .requiresTool()), value -> RAW_MAKAITE_BLOCK = value);
        registerBlock("hihiirokane_chunk_block", () -> new Block(FabricBlockSettings.copyOf(Blocks.STONE).mapColor(MapColor.DARK_RED).strength(40.0f, 20.0f)
                .requiresTool()), value -> HIHIIROKANE_CHUNK_BLOCK = value);

        registerBlock("dragon_gem_block", () -> new DragonGemBlock(FabricBlockSettings.create().mapColor(MapColor.BRIGHT_TEAL).strength(5.0f, 6.0f)
                .sounds(BlockSoundGroup.METAL).luminance(9).requiresTool()), value -> DRAGON_GEM_BLOCK = value);
        registerWithoutItem("makaite_block", () -> new Block(FabricBlockSettings.create().mapColor(MapColor.ORANGE).strength(5.0f, 6.0f)
                .sounds(BlockSoundGroup.METAL).requiresTool()), value -> MAKAITE_BLOCK = value);
        registerWithoutItem("hihiirokane_block", () -> new Block(FabricBlockSettings.create().mapColor(MapColor.DARK_RED).strength(50.0f, 20.0f)
                .sounds(BlockSoundGroup.NETHERITE).requiresTool()), value -> HIHIIROKANE_BLOCK = value);
    }

    private static <T extends Block> void registerBlock(String name, Supplier<T> factory, Consumer<T> setter) {
        T block = registerWithoutItem(name, factory, setter);

        if (!ArcadianDream.isForgeRuntime()) {
            Registry.register(Registries.ITEM, new Identifier(ArcadianDream.MOD_ID, name), new BlockItem(block, new FabricItemSettings()));
        }
    }

    private static <T extends Block> T registerWithoutItem(String name, Supplier<T> factory, Consumer<T> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerBlock(name, factory, setter);
            return null;
        }

        T block = Registry.register(Registries.BLOCK, new Identifier(ArcadianDream.MOD_ID, name), factory.get());
        setter.accept(block);
        return block;
    }

    public static void register() {
        bootstrap();
        ArcadianDream.LOGGER.debug("Registering blocks for " + ArcadianDream.MOD_ID);
    }
}
