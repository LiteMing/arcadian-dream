/*
 * Copyright (c) 2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.gui;

import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModScreenHandlers {

    private static boolean bootstrapped;

    public static ScreenHandlerType<DanmakuCraftingScreenHandler> DANMAKU_CRAFTING_SCREEN_HANDLER;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        registerScreenHandler("danmaku_crafting",
                () -> new ScreenHandlerType<>(DanmakuCraftingScreenHandler::new, FeatureFlags.VANILLA_FEATURES),
                value -> DANMAKU_CRAFTING_SCREEN_HANDLER = value);
    }

    public static void register() {
        bootstrap();
    }

    private static <T extends ScreenHandlerType<?>> void registerScreenHandler(String name, Supplier<T> factory, Consumer<T> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerScreenHandlerType(name, factory, setter);
            return;
        }

        setter.accept(Registry.register(Registries.SCREEN_HANDLER, new Identifier(ArcadianDream.MOD_ID, name), factory.get()));
    }

    public static void registerClient() {
        bootstrap();
        HandledScreens.register(DANMAKU_CRAFTING_SCREEN_HANDLER, DanmakuCraftingScreen::new);
    }
}
