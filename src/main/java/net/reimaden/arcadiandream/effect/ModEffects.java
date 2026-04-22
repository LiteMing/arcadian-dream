/*
 * Copyright (c) 2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.effect;

import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModEffects {

    private static boolean bootstrapped;

    public static StatusEffect ETHEREAL;
    public static StatusEffect ELIXIR_FATIGUE;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        registerStatusEffect("ethereal", () -> new EtherealEffect(StatusEffectCategory.BENEFICIAL, 0x96F1FF), value -> ETHEREAL = value);
        registerStatusEffect("elixir_fatigue", () -> new ElixirFatigueEffect(StatusEffectCategory.HARMFUL, 0xEB4034)
                .addAttributeModifier(EntityAttributes.GENERIC_ATTACK_DAMAGE, "EC250697-07AC-48A4-BE85-F56501DF64B3", -0.2, EntityAttributeModifier.Operation.MULTIPLY_TOTAL)
                .addAttributeModifier(EntityAttributes.GENERIC_MOVEMENT_SPEED, "BAD32E34-9947-4046-864A-BCF0F4406FF7", -0.1f, EntityAttributeModifier.Operation.MULTIPLY_TOTAL)
                .addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, "367ADDF1-00E0-4006-A93B-0ED98FC4F6B5", -2, EntityAttributeModifier.Operation.ADDITION),
                value -> ELIXIR_FATIGUE = value);
    }

    public static void register() {
        bootstrap();
        ArcadianDream.LOGGER.debug("Registering status effects for " + ArcadianDream.MOD_ID);
    }

    private static void registerStatusEffect(String name, Supplier<StatusEffect> factory, Consumer<StatusEffect> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerStatusEffect(name, factory, setter);
            return;
        }

        setter.accept(Registry.register(Registries.STATUS_EFFECT, new Identifier(ArcadianDream.MOD_ID, name), factory.get()));
    }
}
