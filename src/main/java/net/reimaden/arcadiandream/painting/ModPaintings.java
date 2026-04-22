/*
 * Copyright (c) 2022-2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.painting;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.reimaden.arcadiandream.ArcadianDream;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.util.Identifier;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModPaintings {

    private static boolean bootstrapped;

    public static PaintingVariant REIMADEN;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        registerPainting("reimaden", () -> new PaintingVariant(16, 16), value -> REIMADEN = value);
    }

    public static void register() {
        bootstrap();
        ArcadianDream.LOGGER.debug("Registering paintings for " + ArcadianDream.MOD_ID);
    }

    private static void registerPainting(String name, Supplier<PaintingVariant> factory, Consumer<PaintingVariant> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerPaintingVariant(name, factory, setter);
            return;
        }

        setter.accept(Registry.register(Registries.PAINTING_VARIANT, new Identifier(ArcadianDream.MOD_ID, name), factory.get()));
    }
}
