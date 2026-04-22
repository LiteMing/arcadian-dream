/*
 * Copyright (c) 2022-2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.particle;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;
import net.reimaden.arcadiandream.particle.custom.*;
import net.minecraft.particle.DefaultParticleType;
import net.minecraft.util.Identifier;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModParticles {

    private static boolean bootstrapped;

    public static DefaultParticleType BULLET_DESPAWN;
    public static DefaultParticleType BULLET_CANCEL;
    public static DefaultParticleType EXTEND;
    public static DefaultParticleType RITUAL;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        registerParticle("bullet_despawn", () -> new DefaultParticleType(false), value -> BULLET_DESPAWN = value);
        registerParticle("bullet_cancel", () -> new DefaultParticleType(false), value -> BULLET_CANCEL = value);
        registerParticle("extend", () -> new DefaultParticleType(false), value -> EXTEND = value);
        registerParticle("ritual", () -> new DefaultParticleType(false), value -> RITUAL = value);
    }

    public static void register() {
        bootstrap();
        ArcadianDream.LOGGER.debug("Registering particles for " + ArcadianDream.MOD_ID);
    }

    public static void registerClient() {
        bootstrap();
        ParticleFactoryRegistry.getInstance().register(ModParticles.BULLET_DESPAWN, BulletDespawnParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.BULLET_CANCEL, BulletCancelParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.EXTEND, ExtendParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.RITUAL, RitualParticle.Factory::new);
    }

    private static void registerParticle(String name, Supplier<DefaultParticleType> factory, Consumer<DefaultParticleType> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerParticleType(name, factory, setter);
            return;
        }

        setter.accept(Registry.register(Registries.PARTICLE_TYPE, new Identifier(ArcadianDream.MOD_ID, name), factory.get()));
    }
}
