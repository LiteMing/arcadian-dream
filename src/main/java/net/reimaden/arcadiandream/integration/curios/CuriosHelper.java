/*
 * Copyright (c) 2026 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.integration.curios;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.reimaden.arcadiandream.item.ModItems;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.capability.ICurioItem;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;

import java.util.Optional;

public final class CuriosHelper {

    private CuriosHelper() {}

    public static void registerCurios() {
        registerCurio(ModItems.EXTEND_ITEM);
        registerCurio(ModItems.FAIRY_CHARM);
        registerCurio(ModItems.MAGATAMA_NECKLACE);
    }

    public static boolean isEquipped(@Nullable LivingEntity entity, Item item) {
        return getInventory(entity)
                .map(inventory -> inventory.isEquipped(item))
                .orElse(false);
    }

    public static ItemStack getFirstEquippedStack(@Nullable LivingEntity entity, Item item) {
        return getInventory(entity)
                .flatMap(inventory -> inventory.findFirstCurio(item))
                .map(slotResult -> slotResult.stack())
                .orElse(ItemStack.EMPTY);
    }

    private static Optional<ICuriosItemHandler> getInventory(@Nullable LivingEntity entity) {
        if (entity == null) {
            return Optional.empty();
        }

        return CuriosApi.getCuriosInventory(entity).resolve();
    }

    private static void registerCurio(Item item) {
        if (item instanceof ICurioItem curioItem) {
            CuriosApi.registerCurio(item, curioItem);
        }
    }
}
