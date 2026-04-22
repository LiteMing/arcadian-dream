/*
 * Copyright (c) 2022-2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.statistic;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.stat.StatFormatter;
import net.minecraft.stat.Stats;
import net.minecraft.util.Identifier;
import net.reimaden.arcadiandream.ArcadianDream;
import net.reimaden.arcadiandream.forge.ForgeRegistryBridge;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModStats {

    private static boolean bootstrapped;
    private static boolean statsCreated;

    public static Identifier INTERACT_WITH_RITUAL_SHRINE;
    public static Identifier INTERACT_WITH_ONBASHIRA;
    public static Identifier INTERACT_WITH_DANMAKU_CRAFTING_TABLE;
    public static Identifier BULLETS_CANCELLED;

    public static void bootstrap() {
        if (bootstrapped) {
            return;
        }

        bootstrapped = true;
        registerStat("interact_with_ritual_shrine", StatFormatter.DEFAULT, value -> INTERACT_WITH_RITUAL_SHRINE = value);
        registerStat("interact_with_onbashira", StatFormatter.DEFAULT, value -> INTERACT_WITH_ONBASHIRA = value);
        registerStat("interact_with_danmaku_crafting_table", StatFormatter.DEFAULT, value -> INTERACT_WITH_DANMAKU_CRAFTING_TABLE = value);
        registerStat("bullets_cancelled", StatFormatter.DEFAULT, value -> BULLETS_CANCELLED = value);
    }

    public static void register() {
        bootstrap();
        createStats();
        ArcadianDream.LOGGER.debug("Registering statistics for " + ArcadianDream.MOD_ID);
    }

    private static void registerStat(String id, StatFormatter formatter, Consumer<Identifier> setter) {
        Identifier identifier = new Identifier(ArcadianDream.MOD_ID, id);

        if (ArcadianDream.isForgeRuntime()) {
            ForgeRegistryBridge.registerCustomStat(id, () -> identifier, setter);
            return;
        }

        setter.accept(Registry.register(Registries.CUSTOM_STAT, id, identifier));
    }

    private static void createStats() {
        if (statsCreated) {
            return;
        }

        statsCreated = true;
        Stats.CUSTOM.getOrCreateStat(INTERACT_WITH_RITUAL_SHRINE, StatFormatter.DEFAULT);
        Stats.CUSTOM.getOrCreateStat(INTERACT_WITH_ONBASHIRA, StatFormatter.DEFAULT);
        Stats.CUSTOM.getOrCreateStat(INTERACT_WITH_DANMAKU_CRAFTING_TABLE, StatFormatter.DEFAULT);
        Stats.CUSTOM.getOrCreateStat(BULLETS_CANCELLED, StatFormatter.DEFAULT);
    }
}
