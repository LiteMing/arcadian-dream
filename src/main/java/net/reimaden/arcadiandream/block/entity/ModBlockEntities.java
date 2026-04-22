/*
 * Copyright (c) 2022-2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.block.entity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.block.ModBlocks;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModBlockEntities {

    private static boolean bootstrapped;

    public static BlockEntityType<OnbashiraBlockEntity> ONBASHIRA;
    public static BlockEntityType<RitualShrineBlockEntity> RITUAL_SHRINE;
    public static BlockEntityType<DanmakuCraftingTableBlockEntity> DANMAKU_CRAFTING_TABLE;
    public static BlockEntityType<MysteriousSealBlockEntity> MYSTERIOUS_SEAL;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        ModBlocks.bootstrap();
        registerBlockEntityType("onbashira", () -> FabricBlockEntityTypeBuilder.create(OnbashiraBlockEntity::new, ModBlocks.ONBASHIRA).build(),
                value -> ONBASHIRA = value);
        registerBlockEntityType("ritual_shrine", () -> FabricBlockEntityTypeBuilder.create(RitualShrineBlockEntity::new, ModBlocks.RITUAL_SHRINE).build(),
                value -> RITUAL_SHRINE = value);
        registerBlockEntityType("danmaku_crafting_table", () -> FabricBlockEntityTypeBuilder.create(DanmakuCraftingTableBlockEntity::new, ModBlocks.DANMAKU_CRAFTING_TABLE).build(),
                value -> DANMAKU_CRAFTING_TABLE = value);
        registerBlockEntityType("mysterious_seal", () -> FabricBlockEntityTypeBuilder.create(MysteriousSealBlockEntity::new, ModBlocks.MYSTERIOUS_SEAL).build(),
                value -> MYSTERIOUS_SEAL = value);
    }

    public static void register() {
        bootstrap();
        ArcadianDream.LOGGER.debug("Registering block entities for " + ArcadianDream.MOD_ID);
    }

    private static <T extends BlockEntityType<?>> void registerBlockEntityType(String name, Supplier<T> factory, Consumer<T> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerBlockEntityType(name, factory, setter);
            return;
        }

        setter.accept(Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(ArcadianDream.MOD_ID, name), factory.get()));
    }
}
