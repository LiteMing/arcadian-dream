/*
 * Copyright (c) 2022-2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityGroup;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.entity.custom.danmaku.*;
import net.reimaden.arcadiandream.entity.custom.mob.FairyEntity;
import net.reimaden.arcadiandream.entity.custom.mob.IceFairyEntity;
import net.reimaden.arcadiandream.entity.custom.mob.SunflowerFairyEntity;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModEntities {

    private static final int DANMAKU_RANGE = 4;
    private static final int DANMAKU_RATE = 10;
    private static boolean bootstrapped;

    // Danmaku
    public static EntityType<CircleBulletEntity> CIRCLE_BULLET;
    public static EntityType<BubbleBulletEntity> BUBBLE_BULLET;
    public static EntityType<AmuletBulletEntity> AMULET_BULLET;
    public static EntityType<StarBulletEntity> STAR_BULLET;
    public static EntityType<KunaiBulletEntity> KUNAI_BULLET;
    public static EntityType<PelletBulletEntity> PELLET_BULLET;

    // Mobs
    public static EntityType<FairyEntity> FAIRY;
    public static EntityType<SunflowerFairyEntity> SUNFLOWER_FAIRY;
    public static EntityType<IceFairyEntity> ICE_FAIRY;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        registerEntityType("circle_bullet", () -> FabricEntityTypeBuilder.<CircleBulletEntity>create(SpawnGroup.MISC, CircleBulletEntity::new)
                .dimensions(EntityDimensions.changing(0.25f, 0.25f))
                .trackRangeChunks(DANMAKU_RANGE).trackedUpdateRate(DANMAKU_RATE)
                .build(), value -> CIRCLE_BULLET = value);
        registerEntityType("bubble_bullet", () -> FabricEntityTypeBuilder.<BubbleBulletEntity>create(SpawnGroup.MISC, BubbleBulletEntity::new)
                .dimensions(EntityDimensions.changing(0.75f, 0.75f))
                .trackRangeChunks(DANMAKU_RANGE).trackedUpdateRate(DANMAKU_RATE)
                .build(), value -> BUBBLE_BULLET = value);
        registerEntityType("amulet_bullet", () -> FabricEntityTypeBuilder.<AmuletBulletEntity>create(SpawnGroup.MISC, AmuletBulletEntity::new)
                .dimensions(EntityDimensions.changing(0.25f, 0.25f))
                .trackRangeChunks(DANMAKU_RANGE).trackedUpdateRate(DANMAKU_RATE)
                .build(), value -> AMULET_BULLET = value);
        registerEntityType("star_bullet", () -> FabricEntityTypeBuilder.<StarBulletEntity>create(SpawnGroup.MISC, StarBulletEntity::new)
                .dimensions(EntityDimensions.changing(0.50f, 0.50f))
                .trackRangeChunks(DANMAKU_RANGE).trackedUpdateRate(DANMAKU_RATE)
                .build(), value -> STAR_BULLET = value);
        registerEntityType("kunai_bullet", () -> FabricEntityTypeBuilder.<KunaiBulletEntity>create(SpawnGroup.MISC, KunaiBulletEntity::new)
                .dimensions(EntityDimensions.changing(0.25f, 0.25f))
                .trackRangeChunks(DANMAKU_RANGE).trackedUpdateRate(DANMAKU_RATE)
                .build(), value -> KUNAI_BULLET = value);
        registerEntityType("pellet_bullet", () -> FabricEntityTypeBuilder.<PelletBulletEntity>create(SpawnGroup.MISC, PelletBulletEntity::new)
                .dimensions(EntityDimensions.changing(0.15f, 0.15f))
                .trackRangeChunks(DANMAKU_RANGE).trackedUpdateRate(DANMAKU_RATE)
                .build(), value -> PELLET_BULLET = value);

        registerEntityType("fairy", () -> FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, FairyEntity::new)
                .dimensions(EntityDimensions.fixed(0.55f, 1.55f))
                .build(), value -> FAIRY = value);
        registerEntityType("sunflower_fairy", () -> FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, SunflowerFairyEntity::new)
                .dimensions(EntityDimensions.fixed(0.7f, 1.7f))
                .build(), value -> SUNFLOWER_FAIRY = value);
        registerEntityType("ice_fairy", () -> FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, IceFairyEntity::new)
                .dimensions(EntityDimensions.fixed(0.55f, 1.55f))
                .build(), value -> ICE_FAIRY = value);
    }

    public static void register() {
        bootstrap();
        ArcadianDream.LOGGER.debug("Registering entities for " + ArcadianDream.MOD_ID);
    }

    private static <T extends EntityType<?>> void registerEntityType(String name, Supplier<T> factory, Consumer<T> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerEntityType(name, factory, setter);
            return;
        }

        setter.accept(Registry.register(Registries.ENTITY_TYPE, new Identifier(ArcadianDream.MOD_ID, name), factory.get()));
    }

    @SuppressWarnings("InstantiationOfUtilityClass")
    public static class EntityGroups {
        // Dunno if there's a better way to do this
        public static final EntityGroup YOUKAI = new EntityGroup();
    }
}
