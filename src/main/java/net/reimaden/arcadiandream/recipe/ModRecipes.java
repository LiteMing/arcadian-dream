/*
 * Copyright (c) 2022 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.recipe;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModRecipes {

    private static boolean bootstrapped;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        registerRecipeSerializer(RitualCraftingRecipe.Serializer.ID, () -> RitualCraftingRecipe.Serializer.INSTANCE, serializer -> {});
        registerRecipeType(RitualCraftingRecipe.Type.ID, () -> RitualCraftingRecipe.Type.INSTANCE, type -> {});
    }

    public static void register() {
        bootstrap();
    }

    private static void registerRecipeSerializer(String name, Supplier<RitualCraftingRecipe.Serializer> factory, Consumer<RitualCraftingRecipe.Serializer> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerRecipeSerializer(name, factory, setter);
            return;
        }

        setter.accept(Registry.register(Registries.RECIPE_SERIALIZER, new Identifier(ArcadianDream.MOD_ID, name), factory.get()));
    }

    private static void registerRecipeType(String name, Supplier<RitualCraftingRecipe.Type> factory, Consumer<RitualCraftingRecipe.Type> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerRecipeType(name, factory, setter);
            return;
        }

        setter.accept(Registry.register(Registries.RECIPE_TYPE, new Identifier(ArcadianDream.MOD_ID, name), factory.get()));
    }
}
