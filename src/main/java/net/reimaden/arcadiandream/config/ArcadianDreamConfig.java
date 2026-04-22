/*
 * Copyright (c) 2026 Maxmani and contributors.
 * Licensed under the EUPL-1.2 or later.
 */

package net.reimaden.arcadiandream.config;

/**
 * Lightweight config wrapper used by the Forge port.
 *
 * <p>The original Fabric build generated this class through owo's config
 * annotation processor. Forge startup currently breaks before that runtime
 * dependency can be resolved, so we keep the same public access pattern with
 * in-memory defaults for now.</p>
 */
public final class ArcadianDreamConfig {

    public final ChiselOptions_ chiselOptions = new ChiselOptions_();
    public final NueTridentOptions_ nueTridentOptions = new NueTridentOptions_();
    public final HisouSwordOptions_ hisouSwordOptions = new HisouSwordOptions_();
    public final MochiMalletOptions_ mochiMalletOptions = new MochiMalletOptions_();
    public final HouraiElixirOptions_ houraiElixirOptions = new HouraiElixirOptions_();
    public final FoldingChairOptions_ foldingChairOptions = new FoldingChairOptions_();
    public final IcicleSwordOptions_ icicleSwordOptions = new IcicleSwordOptions_();
    public final FairyCharmOptions_ fairyCharmOptions = new FairyCharmOptions_();
    public final FairyOptions_ fairyOptions = new FairyOptions_();

    private int danmakuCooldownMultiplier = 1;
    private float danmakuDamageMultiplier = 1.0f;
    private boolean cooldownPerBulletType = true;

    private ArcadianDreamConfig() {}

    public static ArcadianDreamConfig createAndLoad() {
        return new ArcadianDreamConfig();
    }

    public int danmakuCooldownMultiplier() {
        return this.danmakuCooldownMultiplier;
    }

    public void danmakuCooldownMultiplier(int value) {
        this.danmakuCooldownMultiplier = value;
    }

    public float danmakuDamageMultiplier() {
        return this.danmakuDamageMultiplier;
    }

    public void danmakuDamageMultiplier(float value) {
        this.danmakuDamageMultiplier = value;
    }

    public boolean cooldownPerBulletType() {
        return this.cooldownPerBulletType;
    }

    public void cooldownPerBulletType(boolean value) {
        this.cooldownPerBulletType = value;
    }

    public final class ChiselOptions_ {
        private boolean canUse = true;
        private int maxDistance = 16;

        public boolean canUse() {
            return this.canUse;
        }

        public void canUse(boolean value) {
            this.canUse = value;
        }

        public int maxDistance() {
            return this.maxDistance;
        }

        public void maxDistance(int value) {
            this.maxDistance = value;
        }
    }

    public final class NueTridentOptions_ {
        private boolean canHaveImpaling = true;

        public boolean canHaveImpaling() {
            return this.canHaveImpaling;
        }

        public void canHaveImpaling(boolean value) {
            this.canHaveImpaling = value;
        }
    }

    public final class HisouSwordOptions_ {
        private int minHeightForPeaches = 196;
        private boolean canDisableShields = true;

        public int minHeightForPeaches() {
            return this.minHeightForPeaches;
        }

        public void minHeightForPeaches(int value) {
            this.minHeightForPeaches = value;
        }

        public boolean canDisableShields() {
            return this.canDisableShields;
        }

        public void canDisableShields(boolean value) {
            this.canDisableShields = value;
        }
    }

    public final class MochiMalletOptions_ {
        private boolean lowViolence = false;

        public boolean lowViolence() {
            return this.lowViolence;
        }

        public void lowViolence(boolean value) {
            this.lowViolence = value;
        }
    }

    public final class HouraiElixirOptions_ {
        private boolean canDrink = false;
        private boolean nerfElixir = true;
        private boolean allowDying = false;
        private int elixirFatigueThreshold = 1;

        public boolean canDrink() {
            return this.canDrink;
        }

        public void canDrink(boolean value) {
            this.canDrink = value;
        }

        public boolean nerfElixir() {
            return this.nerfElixir;
        }

        public void nerfElixir(boolean value) {
            this.nerfElixir = value;
        }

        public boolean allowDying() {
            return this.allowDying;
        }

        public void allowDying(boolean value) {
            this.allowDying = value;
        }

        public int elixirFatigueThreshold() {
            return this.elixirFatigueThreshold;
        }

        public void elixirFatigueThreshold(int value) {
            this.elixirFatigueThreshold = value;
        }
    }

    public final class FoldingChairOptions_ {
        private double knockbackStrength = 1.5;

        public double knockbackStrength() {
            return this.knockbackStrength;
        }

        public void knockbackStrength(double value) {
            this.knockbackStrength = value;
        }
    }

    public final class IcicleSwordOptions_ {
        private boolean meltsInstantly = true;

        public boolean meltsInstantly() {
            return this.meltsInstantly;
        }

        public void meltsInstantly(boolean value) {
            this.meltsInstantly = value;
        }
    }

    public final class FairyCharmOptions_ {
        private boolean canPreventSpawning = true;
        private double distance = 128.0;

        public boolean canPreventSpawning() {
            return this.canPreventSpawning;
        }

        public void canPreventSpawning(boolean value) {
            this.canPreventSpawning = value;
        }

        public double distance() {
            return this.distance;
        }

        public void distance(double value) {
            this.distance = value;
        }
    }

    public final class FairyOptions_ {
        private boolean spawnFairies = true;
        private boolean spawnSunflowerFairies = true;
        private boolean spawnIceFairies = true;

        public boolean spawnFairies() {
            return this.spawnFairies;
        }

        public void spawnFairies(boolean value) {
            this.spawnFairies = value;
        }

        public boolean spawnSunflowerFairies() {
            return this.spawnSunflowerFairies;
        }

        public void spawnSunflowerFairies(boolean value) {
            this.spawnSunflowerFairies = value;
        }

        public boolean spawnIceFairies() {
            return this.spawnIceFairies;
        }

        public void spawnIceFairies(boolean value) {
            this.spawnIceFairies = value;
        }
    }
}
