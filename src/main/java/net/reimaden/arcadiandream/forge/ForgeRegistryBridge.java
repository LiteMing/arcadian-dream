/*
 * Copyright (c) 2026 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.forge;

import net.minecraft.block.Block;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.item.Item;
import net.minecraft.particle.ParticleType;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.village.VillagerProfession;
import net.minecraft.world.poi.PointOfInterestType;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.reimaden.arcadiandream.ArcadianDream;

import java.util.function.Consumer;
import java.util.function.Supplier;

public final class ForgeRegistryBridge {

    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(RegistryKeys.BLOCK, ArcadianDream.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(RegistryKeys.ITEM, ArcadianDream.MOD_ID);
    private static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(RegistryKeys.ENTITY_TYPE, ArcadianDream.MOD_ID);
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(RegistryKeys.BLOCK_ENTITY_TYPE, ArcadianDream.MOD_ID);
    private static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(RegistryKeys.SOUND_EVENT, ArcadianDream.MOD_ID);
    private static final DeferredRegister<StatusEffect> STATUS_EFFECTS = DeferredRegister.create(RegistryKeys.STATUS_EFFECT, ArcadianDream.MOD_ID);
    private static final DeferredRegister<Enchantment> ENCHANTMENTS = DeferredRegister.create(RegistryKeys.ENCHANTMENT, ArcadianDream.MOD_ID);
    private static final DeferredRegister<PaintingVariant> PAINTING_VARIANTS = DeferredRegister.create(RegistryKeys.PAINTING_VARIANT, ArcadianDream.MOD_ID);
    private static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(RegistryKeys.PARTICLE_TYPE, ArcadianDream.MOD_ID);
    private static final DeferredRegister<ScreenHandlerType<?>> SCREEN_HANDLERS = DeferredRegister.create(RegistryKeys.SCREEN_HANDLER, ArcadianDream.MOD_ID);
    private static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(RegistryKeys.RECIPE_SERIALIZER, ArcadianDream.MOD_ID);
    private static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(RegistryKeys.RECIPE_TYPE, ArcadianDream.MOD_ID);
    private static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSIONS = DeferredRegister.create(RegistryKeys.VILLAGER_PROFESSION, ArcadianDream.MOD_ID);
    private static final DeferredRegister<PointOfInterestType> POINT_OF_INTEREST_TYPES = DeferredRegister.create(RegistryKeys.POINT_OF_INTEREST_TYPE, ArcadianDream.MOD_ID);
    private static final DeferredRegister<Identifier> CUSTOM_STATS = DeferredRegister.create(RegistryKeys.CUSTOM_STAT, ArcadianDream.MOD_ID);

    private static boolean registered;

    private ForgeRegistryBridge() {}

    public static void register(IEventBus modBus) {
        if (registered) {
            return;
        }

        registered = true;
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        ENTITY_TYPES.register(modBus);
        BLOCK_ENTITY_TYPES.register(modBus);
        SOUND_EVENTS.register(modBus);
        STATUS_EFFECTS.register(modBus);
        ENCHANTMENTS.register(modBus);
        PAINTING_VARIANTS.register(modBus);
        PARTICLE_TYPES.register(modBus);
        SCREEN_HANDLERS.register(modBus);
        RECIPE_SERIALIZERS.register(modBus);
        RECIPE_TYPES.register(modBus);
        VILLAGER_PROFESSIONS.register(modBus);
        POINT_OF_INTEREST_TYPES.register(modBus);
        CUSTOM_STATS.register(modBus);
    }

    public static <T extends Block> void registerBlock(String name, Supplier<T> factory, Consumer<? super T> setter) {
        BLOCKS.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends Item> void registerItem(String name, Supplier<T> factory, Consumer<? super T> setter) {
        ITEMS.register(name, () -> assign(factory.get(), setter));
    }

    public static Item createSpawnEggItem(Supplier<? extends EntityType<? extends MobEntity>> typeSupplier, int primaryColor,
                                          int secondaryColor, Item.Settings settings) {
        return new ForgeSpawnEggItem(typeSupplier, primaryColor, secondaryColor, settings);
    }

    public static <T extends EntityType<?>> void registerEntityType(String name, Supplier<T> factory, Consumer<? super T> setter) {
        ENTITY_TYPES.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends BlockEntityType<?>> void registerBlockEntityType(String name, Supplier<T> factory, Consumer<? super T> setter) {
        BLOCK_ENTITY_TYPES.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends SoundEvent> void registerSoundEvent(String name, Supplier<T> factory, Consumer<? super T> setter) {
        SOUND_EVENTS.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends StatusEffect> void registerStatusEffect(String name, Supplier<T> factory, Consumer<? super T> setter) {
        STATUS_EFFECTS.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends Enchantment> void registerEnchantment(String name, Supplier<T> factory, Consumer<? super T> setter) {
        ENCHANTMENTS.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends PaintingVariant> void registerPaintingVariant(String name, Supplier<T> factory, Consumer<? super T> setter) {
        PAINTING_VARIANTS.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends ParticleType<?>> void registerParticleType(String name, Supplier<T> factory, Consumer<? super T> setter) {
        PARTICLE_TYPES.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends ScreenHandlerType<?>> void registerScreenHandlerType(String name, Supplier<T> factory, Consumer<? super T> setter) {
        SCREEN_HANDLERS.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends RecipeSerializer<?>> void registerRecipeSerializer(String name, Supplier<T> factory, Consumer<? super T> setter) {
        RECIPE_SERIALIZERS.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends RecipeType<?>> void registerRecipeType(String name, Supplier<T> factory, Consumer<? super T> setter) {
        RECIPE_TYPES.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends VillagerProfession> void registerVillagerProfession(String name, Supplier<T> factory, Consumer<? super T> setter) {
        VILLAGER_PROFESSIONS.register(name, () -> assign(factory.get(), setter));
    }

    public static <T extends PointOfInterestType> void registerPointOfInterestType(String name, Supplier<T> factory, Consumer<? super T> setter) {
        POINT_OF_INTEREST_TYPES.register(name, () -> assign(factory.get(), setter));
    }

    public static void registerCustomStat(String name, Supplier<Identifier> factory, Consumer<? super Identifier> setter) {
        CUSTOM_STATS.register(name, () -> assign(factory.get(), setter));
    }

    private static <T> T assign(T value, Consumer<? super T> setter) {
        setter.accept(value);
        return value;
    }
}
