/*
 * Copyright (c) 2023 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.reimaden.arcadiandream.entity.custom.danmaku.BaseBulletEntity;
import net.reimaden.arcadiandream.integration.curios.CuriosHelper;
import net.reimaden.arcadiandream.item.ModItems;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Predicate;

@Mixin(GameRenderer.class)
public class GameRendererMixin {

    @Shadow @Final MinecraftClient client;

    @WrapOperation(method = "updateTargetedEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/projectile/ProjectileUtil;raycast(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Box;Ljava/util/function/Predicate;D)Lnet/minecraft/util/hit/EntityHitResult;"))
    private EntityHitResult arcadiandream$ignoreBullets(Entity entity, Vec3d min, Vec3d max, Box box, Predicate<Entity> predicate, double maxDistance, Operation<EntityHitResult> original) {
        final ClientPlayerEntity player = client.player;
        if (player == null) {
            return original.call(entity, min, max, box, predicate, maxDistance);
        }

        if (CuriosHelper.isEquipped(player, ModItems.MAGATAMA_NECKLACE)
                && player.getItemCooldownManager().getCooldownProgress(ModItems.MAGATAMA_NECKLACE, 0.0f) == 0) {
            return original.call(entity, min, max, box, predicate, maxDistance);
        }

        Predicate<Entity> filteredPredicate = hitEntity -> !hitEntity.isSpectator() && hitEntity.canHit() && !(hitEntity instanceof BaseBulletEntity);
        return original.call(entity, min, max, box, filteredPredicate, maxDistance);
    }
}
