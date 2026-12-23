package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Advanced Lightning` Generate effect.
 */
public final class CreateAdvancedLightningOptions {
    /**
     * Alpha Obstacle [range -10..10].
     */
    public final Double alphaObstacle;
    /**
     * Composite On Original.
     */
    public final Boolean compositeOnOriginal;
    /**
     * Conductivity State [range 0..100000].
     */
    public final Double conductivityState;
    /**
     * Core Color.
     */
    public final Color4 coreSettingsCoreColor;
    /**
     * Core Opacity [range 0..100].
     */
    public final Double coreSettingsCoreOpacity;
    /**
     * Core Radius [range 0..100].
     */
    public final Double coreSettingsCoreRadius;
    /**
     * Decay [range 0..1].
     */
    public final Double decay;
    /**
     * Decay Main Core.
     */
    public final Boolean decayMainCore;
    /**
     * Direction.
     */
    public final Vector2 direction;
    /**
     * Complexity [range 1..12].
     */
    public final Double expertSettingsComplexity;
    /**
     * Core Drain [range 0..100].
     */
    public final Double expertSettingsCoreDrain;
    /**
     * Fork Strength [range 0..100].
     */
    public final Double expertSettingsForkStrength;
    /**
     * Fork Variation [range 0..100].
     */
    public final Double expertSettingsForkVariation;
    /**
     * Fractal Type (0: Linear, 1: Semi-Linear, 2: Spline).
     */
    public final Long expertSettingsFractalType;
    /**
     * Main Core Collision Only.
     */
    public final Boolean expertSettingsMainCoreCollisionOnly;
    /**
     * Min Fork Distance [range 0..1000].
     */
    public final Double expertSettingsMinForkDistance;
    /**
     * Termination Threshold [range 0..100].
     */
    public final Double expertSettingsTerminationThreshold;
    /**
     * Forking [range 0..100].
     */
    public final Double forking;
    /**
     * Glow Color.
     */
    public final Color4 glowSettingsGlowColor;
    /**
     * Glow Opacity [range 0..100].
     */
    public final Double glowSettingsGlowOpacity;
    /**
     * Glow Radius [range 0..1000].
     */
    public final Double glowSettingsGlowRadius;
    /**
     * Lightning Type (0: Direction, 1: Strike, 2: Breaking, 3: Bouncy, 4: Omni, 5: Anywhere, 6: Vertical, 7: Two-Way Strike).
     */
    public final Long lightningType;
    /**
     * Origin.
     */
    public final Vector2 origin;
    /**
     * Turbulence [range 0..10].
     */
    public final Double turbulence;

    private CreateAdvancedLightningOptions(Builder builder) {
        this.alphaObstacle = builder.alphaObstacle;
        this.compositeOnOriginal = builder.compositeOnOriginal;
        this.conductivityState = builder.conductivityState;
        this.coreSettingsCoreColor = builder.coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = builder.coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = builder.coreSettingsCoreRadius;
        this.decay = builder.decay;
        this.decayMainCore = builder.decayMainCore;
        this.direction = builder.direction;
        this.expertSettingsComplexity = builder.expertSettingsComplexity;
        this.expertSettingsCoreDrain = builder.expertSettingsCoreDrain;
        this.expertSettingsForkStrength = builder.expertSettingsForkStrength;
        this.expertSettingsForkVariation = builder.expertSettingsForkVariation;
        this.expertSettingsFractalType = builder.expertSettingsFractalType;
        this.expertSettingsMainCoreCollisionOnly = builder.expertSettingsMainCoreCollisionOnly;
        this.expertSettingsMinForkDistance = builder.expertSettingsMinForkDistance;
        this.expertSettingsTerminationThreshold = builder.expertSettingsTerminationThreshold;
        this.forking = builder.forking;
        this.glowSettingsGlowColor = builder.glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = builder.glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = builder.glowSettingsGlowRadius;
        this.lightningType = builder.lightningType;
        this.origin = builder.origin;
        this.turbulence = builder.turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions() {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = null;
        this.coreSettingsCoreColor = null;
        this.coreSettingsCoreOpacity = null;
        this.coreSettingsCoreRadius = null;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = null;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = null;
        this.glowSettingsGlowOpacity = null;
        this.glowSettingsGlowRadius = null;
        this.lightningType = null;
        this.origin = null;
        this.turbulence = null;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = null;
        this.coreSettingsCoreColor = null;
        this.coreSettingsCoreOpacity = null;
        this.coreSettingsCoreRadius = null;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = null;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = null;
        this.glowSettingsGlowOpacity = null;
        this.glowSettingsGlowRadius = null;
        this.lightningType = lightningType;
        this.origin = null;
        this.turbulence = null;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = null;
        this.coreSettingsCoreColor = null;
        this.coreSettingsCoreOpacity = null;
        this.coreSettingsCoreRadius = null;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = null;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = null;
        this.glowSettingsGlowOpacity = null;
        this.glowSettingsGlowRadius = null;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = null;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = null;
        this.coreSettingsCoreColor = null;
        this.coreSettingsCoreOpacity = null;
        this.coreSettingsCoreRadius = null;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = null;
        this.glowSettingsGlowOpacity = null;
        this.glowSettingsGlowRadius = null;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = null;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = null;
        this.coreSettingsCoreOpacity = null;
        this.coreSettingsCoreRadius = null;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = null;
        this.glowSettingsGlowOpacity = null;
        this.glowSettingsGlowRadius = null;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = null;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = null;
        this.coreSettingsCoreOpacity = null;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = null;
        this.glowSettingsGlowOpacity = null;
        this.glowSettingsGlowRadius = null;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = null;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = null;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = null;
        this.glowSettingsGlowOpacity = null;
        this.glowSettingsGlowRadius = null;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = null;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = null;
        this.glowSettingsGlowOpacity = null;
        this.glowSettingsGlowRadius = null;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = null;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = null;
        this.glowSettingsGlowOpacity = null;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = null;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = null;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = null;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = null;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = null;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = null;
        this.decayMainCore = null;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = null;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore) {
        this.alphaObstacle = null;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = decayMainCore;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore, Double alphaObstacle) {
        this.alphaObstacle = alphaObstacle;
        this.compositeOnOriginal = null;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = decayMainCore;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore, Double alphaObstacle, Boolean compositeOnOriginal) {
        this.alphaObstacle = alphaObstacle;
        this.compositeOnOriginal = compositeOnOriginal;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = decayMainCore;
        this.direction = direction;
        this.expertSettingsComplexity = null;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore, Double alphaObstacle, Boolean compositeOnOriginal, Double expertSettingsComplexity) {
        this.alphaObstacle = alphaObstacle;
        this.compositeOnOriginal = compositeOnOriginal;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = decayMainCore;
        this.direction = direction;
        this.expertSettingsComplexity = expertSettingsComplexity;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = null;
        this.expertSettingsTerminationThreshold = null;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore, Double alphaObstacle, Boolean compositeOnOriginal, Double expertSettingsComplexity, Double expertSettingsMinForkDistance) {
        this.alphaObstacle = alphaObstacle;
        this.compositeOnOriginal = compositeOnOriginal;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = decayMainCore;
        this.direction = direction;
        this.expertSettingsComplexity = expertSettingsComplexity;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = expertSettingsMinForkDistance;
        this.expertSettingsTerminationThreshold = null;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore, Double alphaObstacle, Boolean compositeOnOriginal, Double expertSettingsComplexity, Double expertSettingsMinForkDistance, Double expertSettingsTerminationThreshold) {
        this.alphaObstacle = alphaObstacle;
        this.compositeOnOriginal = compositeOnOriginal;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = decayMainCore;
        this.direction = direction;
        this.expertSettingsComplexity = expertSettingsComplexity;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = null;
        this.expertSettingsMinForkDistance = expertSettingsMinForkDistance;
        this.expertSettingsTerminationThreshold = expertSettingsTerminationThreshold;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore, Double alphaObstacle, Boolean compositeOnOriginal, Double expertSettingsComplexity, Double expertSettingsMinForkDistance, Double expertSettingsTerminationThreshold, Boolean expertSettingsMainCoreCollisionOnly) {
        this.alphaObstacle = alphaObstacle;
        this.compositeOnOriginal = compositeOnOriginal;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = decayMainCore;
        this.direction = direction;
        this.expertSettingsComplexity = expertSettingsComplexity;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = null;
        this.expertSettingsMainCoreCollisionOnly = expertSettingsMainCoreCollisionOnly;
        this.expertSettingsMinForkDistance = expertSettingsMinForkDistance;
        this.expertSettingsTerminationThreshold = expertSettingsTerminationThreshold;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore, Double alphaObstacle, Boolean compositeOnOriginal, Double expertSettingsComplexity, Double expertSettingsMinForkDistance, Double expertSettingsTerminationThreshold, Boolean expertSettingsMainCoreCollisionOnly, Long expertSettingsFractalType) {
        this.alphaObstacle = alphaObstacle;
        this.compositeOnOriginal = compositeOnOriginal;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = decayMainCore;
        this.direction = direction;
        this.expertSettingsComplexity = expertSettingsComplexity;
        this.expertSettingsCoreDrain = null;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = expertSettingsFractalType;
        this.expertSettingsMainCoreCollisionOnly = expertSettingsMainCoreCollisionOnly;
        this.expertSettingsMinForkDistance = expertSettingsMinForkDistance;
        this.expertSettingsTerminationThreshold = expertSettingsTerminationThreshold;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore, Double alphaObstacle, Boolean compositeOnOriginal, Double expertSettingsComplexity, Double expertSettingsMinForkDistance, Double expertSettingsTerminationThreshold, Boolean expertSettingsMainCoreCollisionOnly, Long expertSettingsFractalType, Double expertSettingsCoreDrain) {
        this.alphaObstacle = alphaObstacle;
        this.compositeOnOriginal = compositeOnOriginal;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = decayMainCore;
        this.direction = direction;
        this.expertSettingsComplexity = expertSettingsComplexity;
        this.expertSettingsCoreDrain = expertSettingsCoreDrain;
        this.expertSettingsForkStrength = null;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = expertSettingsFractalType;
        this.expertSettingsMainCoreCollisionOnly = expertSettingsMainCoreCollisionOnly;
        this.expertSettingsMinForkDistance = expertSettingsMinForkDistance;
        this.expertSettingsTerminationThreshold = expertSettingsTerminationThreshold;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore, Double alphaObstacle, Boolean compositeOnOriginal, Double expertSettingsComplexity, Double expertSettingsMinForkDistance, Double expertSettingsTerminationThreshold, Boolean expertSettingsMainCoreCollisionOnly, Long expertSettingsFractalType, Double expertSettingsCoreDrain, Double expertSettingsForkStrength) {
        this.alphaObstacle = alphaObstacle;
        this.compositeOnOriginal = compositeOnOriginal;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = decayMainCore;
        this.direction = direction;
        this.expertSettingsComplexity = expertSettingsComplexity;
        this.expertSettingsCoreDrain = expertSettingsCoreDrain;
        this.expertSettingsForkStrength = expertSettingsForkStrength;
        this.expertSettingsForkVariation = null;
        this.expertSettingsFractalType = expertSettingsFractalType;
        this.expertSettingsMainCoreCollisionOnly = expertSettingsMainCoreCollisionOnly;
        this.expertSettingsMinForkDistance = expertSettingsMinForkDistance;
        this.expertSettingsTerminationThreshold = expertSettingsTerminationThreshold;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates options for `CreateAdvancedLightningOptions` with positional values.
     */
    public CreateAdvancedLightningOptions(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore, Double alphaObstacle, Boolean compositeOnOriginal, Double expertSettingsComplexity, Double expertSettingsMinForkDistance, Double expertSettingsTerminationThreshold, Boolean expertSettingsMainCoreCollisionOnly, Long expertSettingsFractalType, Double expertSettingsCoreDrain, Double expertSettingsForkStrength, Double expertSettingsForkVariation) {
        this.alphaObstacle = alphaObstacle;
        this.compositeOnOriginal = compositeOnOriginal;
        this.conductivityState = conductivityState;
        this.coreSettingsCoreColor = coreSettingsCoreColor;
        this.coreSettingsCoreOpacity = coreSettingsCoreOpacity;
        this.coreSettingsCoreRadius = coreSettingsCoreRadius;
        this.decay = decay;
        this.decayMainCore = decayMainCore;
        this.direction = direction;
        this.expertSettingsComplexity = expertSettingsComplexity;
        this.expertSettingsCoreDrain = expertSettingsCoreDrain;
        this.expertSettingsForkStrength = expertSettingsForkStrength;
        this.expertSettingsForkVariation = expertSettingsForkVariation;
        this.expertSettingsFractalType = expertSettingsFractalType;
        this.expertSettingsMainCoreCollisionOnly = expertSettingsMainCoreCollisionOnly;
        this.expertSettingsMinForkDistance = expertSettingsMinForkDistance;
        this.expertSettingsTerminationThreshold = expertSettingsTerminationThreshold;
        this.forking = forking;
        this.glowSettingsGlowColor = glowSettingsGlowColor;
        this.glowSettingsGlowOpacity = glowSettingsGlowOpacity;
        this.glowSettingsGlowRadius = glowSettingsGlowRadius;
        this.lightningType = lightningType;
        this.origin = origin;
        this.turbulence = turbulence;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link CreateAdvancedLightningOptions}.
     */
    public static final class Builder {
        private Double alphaObstacle;
        private Boolean compositeOnOriginal;
        private Double conductivityState;
        private Color4 coreSettingsCoreColor;
        private Double coreSettingsCoreOpacity;
        private Double coreSettingsCoreRadius;
        private Double decay;
        private Boolean decayMainCore;
        private Vector2 direction;
        private Double expertSettingsComplexity;
        private Double expertSettingsCoreDrain;
        private Double expertSettingsForkStrength;
        private Double expertSettingsForkVariation;
        private Long expertSettingsFractalType;
        private Boolean expertSettingsMainCoreCollisionOnly;
        private Double expertSettingsMinForkDistance;
        private Double expertSettingsTerminationThreshold;
        private Double forking;
        private Color4 glowSettingsGlowColor;
        private Double glowSettingsGlowOpacity;
        private Double glowSettingsGlowRadius;
        private Long lightningType;
        private Vector2 origin;
        private Double turbulence;

        /**
         * Alpha Obstacle [range -10..10].
         */
        public Builder alphaObstacle(Double value) {
            this.alphaObstacle = value;
            return this;
        }

        /**
         * Composite On Original.
         */
        public Builder compositeOnOriginal(Boolean value) {
            this.compositeOnOriginal = value;
            return this;
        }

        /**
         * Conductivity State [range 0..100000].
         */
        public Builder conductivityState(Double value) {
            this.conductivityState = value;
            return this;
        }

        /**
         * Core Color.
         */
        public Builder coreSettingsCoreColor(Color4 value) {
            this.coreSettingsCoreColor = value;
            return this;
        }

        /**
         * Core Opacity [range 0..100].
         */
        public Builder coreSettingsCoreOpacity(Double value) {
            this.coreSettingsCoreOpacity = value;
            return this;
        }

        /**
         * Core Radius [range 0..100].
         */
        public Builder coreSettingsCoreRadius(Double value) {
            this.coreSettingsCoreRadius = value;
            return this;
        }

        /**
         * Decay [range 0..1].
         */
        public Builder decay(Double value) {
            this.decay = value;
            return this;
        }

        /**
         * Decay Main Core.
         */
        public Builder decayMainCore(Boolean value) {
            this.decayMainCore = value;
            return this;
        }

        /**
         * Direction.
         */
        public Builder direction(Vector2 value) {
            this.direction = value;
            return this;
        }

        /**
         * Complexity [range 1..12].
         */
        public Builder expertSettingsComplexity(Double value) {
            this.expertSettingsComplexity = value;
            return this;
        }

        /**
         * Core Drain [range 0..100].
         */
        public Builder expertSettingsCoreDrain(Double value) {
            this.expertSettingsCoreDrain = value;
            return this;
        }

        /**
         * Fork Strength [range 0..100].
         */
        public Builder expertSettingsForkStrength(Double value) {
            this.expertSettingsForkStrength = value;
            return this;
        }

        /**
         * Fork Variation [range 0..100].
         */
        public Builder expertSettingsForkVariation(Double value) {
            this.expertSettingsForkVariation = value;
            return this;
        }

        /**
         * Fractal Type (0: Linear, 1: Semi-Linear, 2: Spline).
         */
        public Builder expertSettingsFractalType(Long value) {
            this.expertSettingsFractalType = value;
            return this;
        }

        /**
         * Main Core Collision Only.
         */
        public Builder expertSettingsMainCoreCollisionOnly(Boolean value) {
            this.expertSettingsMainCoreCollisionOnly = value;
            return this;
        }

        /**
         * Min Fork Distance [range 0..1000].
         */
        public Builder expertSettingsMinForkDistance(Double value) {
            this.expertSettingsMinForkDistance = value;
            return this;
        }

        /**
         * Termination Threshold [range 0..100].
         */
        public Builder expertSettingsTerminationThreshold(Double value) {
            this.expertSettingsTerminationThreshold = value;
            return this;
        }

        /**
         * Forking [range 0..100].
         */
        public Builder forking(Double value) {
            this.forking = value;
            return this;
        }

        /**
         * Glow Color.
         */
        public Builder glowSettingsGlowColor(Color4 value) {
            this.glowSettingsGlowColor = value;
            return this;
        }

        /**
         * Glow Opacity [range 0..100].
         */
        public Builder glowSettingsGlowOpacity(Double value) {
            this.glowSettingsGlowOpacity = value;
            return this;
        }

        /**
         * Glow Radius [range 0..1000].
         */
        public Builder glowSettingsGlowRadius(Double value) {
            this.glowSettingsGlowRadius = value;
            return this;
        }

        /**
         * Lightning Type (0: Direction, 1: Strike, 2: Breaking, 3: Bouncy, 4: Omni, 5: Anywhere, 6: Vertical, 7: Two-Way Strike).
         */
        public Builder lightningType(Long value) {
            this.lightningType = value;
            return this;
        }

        /**
         * Origin.
         */
        public Builder origin(Vector2 value) {
            this.origin = value;
            return this;
        }

        /**
         * Turbulence [range 0..10].
         */
        public Builder turbulence(Double value) {
            this.turbulence = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateAdvancedLightningOptions build() {
            return new CreateAdvancedLightningOptions(this);
        }
    }
}
