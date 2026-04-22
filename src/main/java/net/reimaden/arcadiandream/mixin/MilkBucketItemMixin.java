/*
 * Copyright (c) 2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MilkBucketItem;
import net.minecraft.registry.Registries;
import net.minecraft.world.World;
import net.reimaden.arcadiandream.util.ModTags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(MilkBucketItem.class)
public class MilkBucketItemMixin {

    @Unique
    private final ThreadLocal<List<StatusEffectInstance>> arcadiandream$storedEffects = new ThreadLocal<>();

    @Inject(method = "finishUsing", at = @At("HEAD"))
    private void arcadiandream$storeEffects(ItemStack stack, World world, LivingEntity user, CallbackInfoReturnable<ItemStack> cir) {
        ArrayList<StatusEffectInstance> list = new ArrayList<>();

        for (StatusEffectInstance effect : user.getStatusEffects()) {
            if (Registries.STATUS_EFFECT.getEntry(effect.getEffectType()).isIn(ModTags.StatusEffects.UNREMOVABLE)) {
                list.add(effect);
            }
        }

        this.arcadiandream$storedEffects.set(list);
    }

    @Inject(method = "finishUsing", at = @At("RETURN"))
    private void arcadiandream$restoreEffects(ItemStack stack, World world, LivingEntity user, CallbackInfoReturnable<ItemStack> cir) {
        List<StatusEffectInstance> storedEffects = this.arcadiandream$storedEffects.get();
        if (storedEffects == null || storedEffects.isEmpty()) {
            this.arcadiandream$storedEffects.remove();
            return;
        }

        for (StatusEffectInstance effect : storedEffects) {
            user.addStatusEffect(effect);
        }

        this.arcadiandream$storedEffects.remove();
    }
}
