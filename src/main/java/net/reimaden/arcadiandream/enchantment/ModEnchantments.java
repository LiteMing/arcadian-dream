/*
 * Copyright (c) 2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentTarget;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModEnchantments {

    private static boolean bootstrapped;

    public static Enchantment DANMAKU_PROTECTION;
    public static Enchantment YOUKAI_BUSTER;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        registerEnchantment("danmaku_protection",
                () -> new DanmakuProtectionEnchantment(Enchantment.Rarity.RARE, EnchantmentTarget.ARMOR,
                        EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET),
                value -> DANMAKU_PROTECTION = value);
        registerEnchantment("youkai_buster",
                () -> new YoukaiBusterEnchantment(Enchantment.Rarity.RARE, EnchantmentTarget.WEAPON, EquipmentSlot.MAINHAND),
                value -> YOUKAI_BUSTER = value);
    }

    public static void register() {
        bootstrap();
        ArcadianDream.LOGGER.debug("Registering enchantments for " + ArcadianDream.MOD_ID);
    }

    private static void registerEnchantment(String name, Supplier<Enchantment> factory, Consumer<Enchantment> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerEnchantment(name, factory, setter);
            return;
        }

        setter.accept(Registry.register(Registries.ENCHANTMENT, new Identifier(ArcadianDream.MOD_ID, name), factory.get()));
    }
}
