/*
 * Copyright (c) 2022-2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.item.custom.misc;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.advancement.ModCriteria;
import net.reimaden.arcadiandream.entity.custom.danmaku.BaseBulletEntity;
import net.reimaden.arcadiandream.item.ModItems;
import net.reimaden.arcadiandream.sound.ModSounds;
import net.reimaden.arcadiandream.statistic.ModStats;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;
import java.util.*;
import java.util.logging.Level;

/**
 * Enhanced BombItem that combines immediate and continuous bullet cancellation effects.
 * Also provides compatibility with YoukaiHomecoming mod's danmaku systems.
 */
public class BombItem extends Item {
    // Configuration constants
    private static final double INSTANT_RADIUS = 24.0;
    private static final double CONTINUOUS_RADIUS = 16.0;
    private static final int DURATION_TICKS = 500; // 25 seconds (20 ticks/second)
    private static final int COOLDOWN_TICKS = 100;

    // YoukaiHomecoming integration
    private static final String YOUKAI_ENTITY_CLASS = "dev.xkmc.youkaishomecoming.content.entity.youkai.YoukaiEntity";
    private static Method ERASE_ALL_DANMAKU_METHOD = null;
    private static Class<?> youkaiDanmakuClass;
    private static Class<?> youkaiLaserClass;
    private static boolean REFLECTION_INITIALIZED = false;

    // Active bomb effects tracking
    private static final Map<UUID, BombEffectData> activeBombEffects = new HashMap<>();

    /**
     * Stores data for continuous bomb effects
     */
    private static class BombEffectData {
        final Vec3d position;
        int remainingTicks;
        int totalCancelled;

        BombEffectData(Vec3d position) {
            this.position = position;
            this.remainingTicks = DURATION_TICKS;
            this.totalCancelled = 0;
        }
    }

    /**
     * Initialize all YoukaiHomecoming integration methods
     */
    static {
        try {
            // Attempt to load YoukaiEntity class and eraseAllDanmaku method (for boss danmaku)
            Class<?> youkaiEntityClass = Class.forName(YOUKAI_ENTITY_CLASS);
            ERASE_ALL_DANMAKU_METHOD = youkaiEntityClass.getDeclaredMethod("eraseAllDanmaku", PlayerEntity.class);
            ArcadianDream.LOGGER.info("Successfully found YoukaiEntity.eraseAllDanmaku method via reflection");

            // Attempt to load regular danmaku entity classes
            youkaiDanmakuClass = Class.forName("dev.xkmc.youkaishomecoming.content.entity.danmaku.YHBaseDanmakuEntity");
            youkaiLaserClass = Class.forName("dev.xkmc.youkaishomecoming.content.entity.danmaku.YHBaseLaserEntity");
            ArcadianDream.LOGGER.info("Successfully found YH danmaku entity classes");

            REFLECTION_INITIALIZED = true;
        } catch (ClassNotFoundException e) {
            // YoukaiHomecoming mod is not present, this is expected in many cases
            ArcadianDream.LOGGER.info("YoukaiHomecoming mod not detected, integration disabled");
        } catch (NoSuchMethodException e) {

        } catch (Exception e) {

        }
    }

    public BombItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        if (world.isClient()) return TypedActionResult.pass(itemStack);

        // Calculate initial effect area
        Box area = user.getBoundingBox().expand(INSTANT_RADIUS);

        // Immediate effects
        int cancelled = 0;
        boolean triggeredYoukai = false;

        // 1. Try to interact with YoukaiEntity instances if available
        if (ERASE_ALL_DANMAKU_METHOD != null) {
            triggeredYoukai = processYoukaiEntities(world, user);
        }

        // 2. Process all bullet entities and other projectiles
        cancelled = processEntities(world, user, area);

        // Only consume the bomb if something was affected
        if (cancelled > 0 || triggeredYoukai) {
            // Apply effects and consume item
            triggerEffects(world, user, itemStack, cancelled);

            // Activate continuous effect
            activeBombEffects.put(user.getUuid(), new BombEffectData(user.getPos()));

            return TypedActionResult.success(itemStack);
        }

        // Pass if there are no bullets to cancel and no YoukaiEntity danmaku to erase
        return TypedActionResult.pass(itemStack);
    }

    /**
     * Process YoukaiEntity instances to erase their danmaku
     */
    private boolean processYoukaiEntities(World world, PlayerEntity user) {
        try {
            // Get all entities in range and filter them
            List<?> nearbyEntities = world.getOtherEntities(null,
                    user.getBoundingBox().expand(48.0, 48.0, 48.0),
                    entity -> true);

            int youkaiCount = 0;
            // Try to identify and process YoukaiEntity instances
            for (Object entity : nearbyEntities) {
                Class<?> youkaiEntityClass = Class.forName(YOUKAI_ENTITY_CLASS);
                // Check if this entity is a YoukaiEntity
                if (youkaiEntityClass.isInstance(entity)) {
                    // Call eraseAllDanmaku method
                    ERASE_ALL_DANMAKU_METHOD.invoke(entity, user);
                    youkaiCount++;
                }
            }

            if (youkaiCount > 0) {
                ArcadianDream.LOGGER.info("Cancelled danmaku from " + youkaiCount + " YoukaiEntities");
                return true;
            }
        } catch (Exception e) {

        }
        return false;
    }

    /**
     * Process entities for bullet cancellation
     */
    private int processEntities(World world, PlayerEntity user, Box area) {
        int cancelled = 0;

        // Process Arcadian Dream bullets
        for (BaseBulletEntity bullet : world.getNonSpectatingEntities(BaseBulletEntity.class, area)) {
            if (bullet.getOwner() != user) {
                convertToStarItem(world, user, bullet);
                cancelled++;
            }
        }

        // Process standard projectiles (arrows, etc.)
        for (ProjectileEntity proj : world.getNonSpectatingEntities(ProjectileEntity.class, area)) {
            if (!(proj instanceof BaseBulletEntity) && proj.getOwner() != user) {
                proj.discard();
                cancelled++;
            }
        }

        // Process YH danmaku entities if mod is loaded
        if (isYoukaiHomecomingLoaded()) {
            for (Entity entity : world.getNonSpectatingEntities(Entity.class, area)) {
                if (isYoukaiProjectile(entity) && isNotOwnedByPlayer(entity, user)) {
                    entity.discard();
                    cancelled++;
                }
            }
        }

        return cancelled;
    }

    /**
     * Convert a bullet entity to a star item and give it to the player
     */
    private void convertToStarItem(World world, PlayerEntity user, Entity entity) {
        ItemEntity itemEntity = new ItemEntity(world, entity.getX(), entity.getY(), entity.getZ(),
                new ItemStack(ModItems.STAR_ITEM));
        world.spawnEntity(itemEntity);

        // Discard the entity and cancel particles if it's a bullet
        entity.discard();
        if (entity instanceof BaseBulletEntity) {
            ((BaseBulletEntity) entity).cancelParticle((ServerWorld) world);
        }

        // Give star item to player
        user.sendPickup(itemEntity, 1);
        user.getInventory().offerOrDrop(itemEntity.getStack());
        itemEntity.discard();
    }

    /**
     * Trigger effects, update stats, and consume item
     */
    private void triggerEffects(World world, PlayerEntity user, ItemStack stack, int count) {
        // Send message and play sound
        user.sendMessage(Text.translatable("item." + ArcadianDream.MOD_ID + ".bomb_item.cancel", count), true);
        world.playSound(null, user.getX(), user.getY(), user.getZ(),
                ModSounds.ITEM_BOMB_ITEM_USE, user.getSoundCategory(), 1f, 1f);

        // Trigger advancement criteria
        if (user instanceof ServerPlayerEntity) {
            ModCriteria.BULLETS_CANCELLED.trigger((ServerPlayerEntity) user, count, false);
        }

        // Update stats
        user.incrementStat(Stats.USED.getOrCreateStat(this));
        user.increaseStat(ModStats.BULLETS_CANCELLED, count);

        // Consume item if not in creative mode
        if (!user.isCreative()) {
            stack.decrement(1);
        }

        // Set cooldown
        user.getItemCooldownManager().set(this, COOLDOWN_TICKS);
    }

    /**
     * Updates active bomb effects for all players.
     * Should be called from a tick event handler in the main mod class.
     */
    public static void tickActiveBombs(ServerWorld world) {
        Iterator<Map.Entry<UUID, BombEffectData>> iterator = activeBombEffects.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<UUID, BombEffectData> entry = iterator.next();
            UUID playerId = entry.getKey();
            BombEffectData data = entry.getValue();

            // Reduce remaining time
            data.remainingTicks--;

            // Remove expired effects
            if (data.remainingTicks <= 0) {
                iterator.remove();
                continue;
            }

            // Get player if online
            PlayerEntity player = world.getPlayerByUuid(playerId);
            if (player == null) continue;

            // Calculate effect area centered on player's position
            Box area = player.getBoundingBox().expand(CONTINUOUS_RADIUS);

            // Process entities in area
            int cancelled = 0;

            // Process bullets
            for (BaseBulletEntity bullet : world.getNonSpectatingEntities(BaseBulletEntity.class, area)) {
                if (bullet.getOwner() != player) {
                    convertToContinuousStarItem(world, player, bullet);
                    cancelled++;
                }
            }

            // Process YH danmaku if mod is loaded
            if (isYoukaiHomecomingLoaded()) {
                for (Entity entity : world.getNonSpectatingEntities(Entity.class, area)) {
                    if (isYoukaiProjectile(entity) && isNotOwnedByPlayer(entity, player)) {
                        entity.discard();
                        cancelled++;
                    }
                }
            }

            // Update total cancelled count
            if (cancelled > 0) {
                data.totalCancelled += cancelled;
                if (data.totalCancelled % 10 == 0) {  // Only update occasionally to avoid spam
                    player.sendMessage(Text.translatable("item." + ArcadianDream.MOD_ID + ".bomb_item.continuous",
                            data.totalCancelled), true);
                }
            }
        }
    }

    /**
     * Converts a bullet to a star item during continuous effect (no pickup animation)
     */
    private static void convertToContinuousStarItem(World world, PlayerEntity player, Entity entity) {
        ItemEntity itemEntity = new ItemEntity(world, entity.getX(), entity.getY(), entity.getZ(),
                new ItemStack(ModItems.STAR_ITEM));
        world.spawnEntity(itemEntity);

        entity.discard();
        if (entity instanceof BaseBulletEntity) {
            ((BaseBulletEntity) entity).cancelParticle((ServerWorld) world);
        }

        // Auto-collect without animation
        player.getInventory().offerOrDrop(itemEntity.getStack());
        itemEntity.discard();
    }

    /**
     * Check if YoukaiHomecoming mod is loaded
     */
    private static boolean isYoukaiHomecomingLoaded() {
        return youkaiDanmakuClass != null || youkaiLaserClass != null || ERASE_ALL_DANMAKU_METHOD != null;
    }

    /**
     * Check if entity is a YoukaiHomecoming projectile
     */
    private static boolean isYoukaiProjectile(Entity entity) {
        Class<?> cls = entity.getClass();
        return (youkaiDanmakuClass != null && youkaiDanmakuClass.isAssignableFrom(cls)) ||
                (youkaiLaserClass != null && youkaiLaserClass.isAssignableFrom(cls));
    }

    /**
     * Check if entity is not owned by player
     */
    private static boolean isNotOwnedByPlayer(Entity entity, PlayerEntity player) {
        try {
            Object owner = entity.getClass().getMethod("getOwner").invoke(entity);
            return owner != player;
        } catch (Exception e) {
            return true; // Safety policy: remove if can't determine
        }
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.translatable("item." + ArcadianDream.MOD_ID + ".bomb_item.tooltip"));
        tooltip.add(Text.translatable("item." + ArcadianDream.MOD_ID + ".bomb_item.tooltip_extended"));

        if (isYoukaiHomecomingLoaded()) {
            tooltip.add(Text.translatable("item." + ArcadianDream.MOD_ID + ".bomb_item.tooltip_youkai"));
            tooltip.add(Text.translatable("item." + ArcadianDream.MOD_ID + ".bomb_item.tooltip_continuous"));
            tooltip.add(Text.translatable("item." + ArcadianDream.MOD_ID + ".bomb_item.duration", DURATION_TICKS / 20));
        }

        super.appendTooltip(stack, world, tooltip, context);
    }
}