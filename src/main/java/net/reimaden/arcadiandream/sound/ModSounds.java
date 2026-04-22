/*
 * Copyright (c) 2022-2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.sound;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.reimaden.arcadiandream.ArcadianDream;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModSounds {

    private static boolean bootstrapped;

    // SFX
    public static SoundEvent ITEM_BOMB_ITEM_USE;
    public static SoundEvent ITEM_ARMOR_EQUIP_ORDINARY;
    public static SoundEvent ITEM_ARMOR_EQUIP_MAKAITE;
    public static SoundEvent ITEM_EXTEND_ITEM_USE;
    public static SoundEvent ITEM_WALL_PASSING_CHISEL_USE;
    public static SoundEvent ITEM_IBUKI_GOURD_FILL;
    public static SoundEvent ITEM_HEALING_CHARM_USE;
    public static SoundEvent ITEM_DEATH_SCYTHE_TELEPORT;
    public static SoundEvent ITEM_DEATH_SCYTHE_TELEPORT_GENERIC;
    public static SoundEvent ITEM_HOURAI_ELIXIR_USE;
    public static SoundEvent ITEM_MIRACLE_MALLET_USE;
    public static SoundEvent ITEM_GHASTLY_LANTERN_USE;
    public static SoundEvent ITEM_FOLDING_CHAIR_HIT;
    public static SoundEvent ITEM_HIHIIROKANE_AUTOSMELT_ON;
    public static SoundEvent ITEM_HIHIIROKANE_AUTOSMELT_OFF;
    public static SoundEvent ITEM_FAIRY_CHARM_USE;
    public static SoundEvent ITEM_ARMOR_EQUIP_HIHIIROKANE;

    public static SoundEvent BLOCK_ONBASHIRA_ADD_ITEM;
    public static SoundEvent BLOCK_RITUAL_SHRINE_USE;
    public static SoundEvent BLOCK_ONBASHIRA_CREATE;

    public static SoundEvent ENTITY_DANMAKU_FIRE;
    public static SoundEvent ENTITY_DANMAKU_HIT;
    public static SoundEvent ENTITY_GENERIC_RESURRECT;
    public static SoundEvent ENTITY_FAIRY_AMBIENT;
    public static SoundEvent ENTITY_FAIRY_HURT;
    public static SoundEvent ENTITY_FAIRY_DEATH;
    public static SoundEvent ENTITY_VILLAGER_WORK_ANTIQUARIAN;

    // Music
    public static SoundEvent MUSIC_DISC_FAIRY_PLAYGROUND;
    public static SoundEvent MUSIC_DISC_THE_SHRINE_LONG_FORGOTTEN;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        registerSoundEvent("item.bomb_item.use", () -> newSoundEvent("item.bomb_item.use"), value -> ITEM_BOMB_ITEM_USE = value);
        registerSoundEvent("item.armor.equip_ordinary", () -> newSoundEvent("item.armor.equip_ordinary"), value -> ITEM_ARMOR_EQUIP_ORDINARY = value);
        registerSoundEvent("item.armor.equip_makaite", () -> newSoundEvent("item.armor.equip_makaite"), value -> ITEM_ARMOR_EQUIP_MAKAITE = value);
        registerSoundEvent("item.extend_item.use", () -> newSoundEvent("item.extend_item.use"), value -> ITEM_EXTEND_ITEM_USE = value);
        registerSoundEvent("item.wall_passing_chisel.use", () -> newSoundEvent("item.wall_passing_chisel.use"), value -> ITEM_WALL_PASSING_CHISEL_USE = value);
        registerSoundEvent("item.ibuki_gourd.fill", () -> newSoundEvent("item.ibuki_gourd.fill"), value -> ITEM_IBUKI_GOURD_FILL = value);
        registerSoundEvent("item.healing_charm.use", () -> newSoundEvent("item.healing_charm.use"), value -> ITEM_HEALING_CHARM_USE = value);
        registerSoundEvent("item.death_scythe.teleport", () -> newSoundEvent("item.death_scythe.teleport"), value -> ITEM_DEATH_SCYTHE_TELEPORT = value);
        registerSoundEvent("item.death_scythe.teleport_generic", () -> newSoundEvent("item.death_scythe.teleport_generic"), value -> ITEM_DEATH_SCYTHE_TELEPORT_GENERIC = value);
        registerSoundEvent("item.hourai_elixir.use", () -> newSoundEvent("item.hourai_elixir.use"), value -> ITEM_HOURAI_ELIXIR_USE = value);
        registerSoundEvent("item.miracle_mallet.use", () -> newSoundEvent("item.miracle_mallet.use"), value -> ITEM_MIRACLE_MALLET_USE = value);
        registerSoundEvent("item.ghastly_lantern.use", () -> newSoundEvent("item.ghastly_lantern.use"), value -> ITEM_GHASTLY_LANTERN_USE = value);
        registerSoundEvent("item.folding_chair.hit", () -> newSoundEvent("item.folding_chair.hit"), value -> ITEM_FOLDING_CHAIR_HIT = value);
        registerSoundEvent("item.hihiirokane.autosmelt.on", () -> newSoundEvent("item.hihiirokane.autosmelt.on"), value -> ITEM_HIHIIROKANE_AUTOSMELT_ON = value);
        registerSoundEvent("item.hihiirokane.autosmelt.off", () -> newSoundEvent("item.hihiirokane.autosmelt.off"), value -> ITEM_HIHIIROKANE_AUTOSMELT_OFF = value);
        registerSoundEvent("item.fairy_charm.use", () -> newSoundEvent("item.fairy_charm.use"), value -> ITEM_FAIRY_CHARM_USE = value);
        registerSoundEvent("item.armor.equip_hihiirokane", () -> newSoundEvent("item.armor.equip_hihiirokane"), value -> ITEM_ARMOR_EQUIP_HIHIIROKANE = value);

        registerSoundEvent("block.onbashira.add_item", () -> newSoundEvent("block.onbashira.add_item"), value -> BLOCK_ONBASHIRA_ADD_ITEM = value);
        registerSoundEvent("block.ritual_shrine.use", () -> newSoundEvent("block.ritual_shrine.use"), value -> BLOCK_RITUAL_SHRINE_USE = value);
        registerSoundEvent("block.onbashira.create", () -> newSoundEvent("block.onbashira.create"), value -> BLOCK_ONBASHIRA_CREATE = value);

        registerSoundEvent("entity.danmaku.fire", () -> newSoundEvent("entity.danmaku.fire"), value -> ENTITY_DANMAKU_FIRE = value);
        registerSoundEvent("entity.danmaku.hit", () -> newSoundEvent("entity.danmaku.hit"), value -> ENTITY_DANMAKU_HIT = value);
        registerSoundEvent("entity.generic.resurrect", () -> newSoundEvent("entity.generic.resurrect"), value -> ENTITY_GENERIC_RESURRECT = value);
        registerSoundEvent("entity.fairy.ambient", () -> newSoundEvent("entity.fairy.ambient"), value -> ENTITY_FAIRY_AMBIENT = value);
        registerSoundEvent("entity.fairy.hurt", () -> newSoundEvent("entity.fairy.hurt"), value -> ENTITY_FAIRY_HURT = value);
        registerSoundEvent("entity.fairy.death", () -> newSoundEvent("entity.fairy.death"), value -> ENTITY_FAIRY_DEATH = value);
        registerSoundEvent("entity.villager.work_antiquarian", () -> newSoundEvent("entity.villager.work_antiquarian"), value -> ENTITY_VILLAGER_WORK_ANTIQUARIAN = value);

        registerSoundEvent("music_disc.fairy_playground", () -> newSoundEvent("music_disc.fairy_playground"), value -> MUSIC_DISC_FAIRY_PLAYGROUND = value);
        registerSoundEvent("music_disc.the_shrine_long_forgotten", () -> newSoundEvent("music_disc.the_shrine_long_forgotten"), value -> MUSIC_DISC_THE_SHRINE_LONG_FORGOTTEN = value);
    }

    public static void register() {
        bootstrap();
        ArcadianDream.LOGGER.debug("Registering sounds for " + ArcadianDream.MOD_ID);
    }

    private static void registerSoundEvent(String name, Supplier<SoundEvent> factory, Consumer<SoundEvent> setter) {
        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerSoundEvent(name, factory, setter);
            return;
        }

        setter.accept(Registry.register(Registries.SOUND_EVENT, new Identifier(ArcadianDream.MOD_ID, name), factory.get()));
    }

    private static SoundEvent newSoundEvent(String name) {
        return SoundEvent.of(new Identifier(ArcadianDream.MOD_ID, name));
    }
}
