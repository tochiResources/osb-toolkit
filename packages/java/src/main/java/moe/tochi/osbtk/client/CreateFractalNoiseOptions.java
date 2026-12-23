package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Fractal Noise` Noise & Grain effect.
 */
public final class CreateFractalNoiseOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blend;
    /**
     * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).
     */
    public final Long blendingMode;
    /**
     * Brightness [range -10000..10000].
     */
    public final Double brightness;
    /**
     * Complexity [range 1..20].
     */
    public final Double complexity;
    /**
     * Contrast [range 0..10000].
     */
    public final Double contrast;
    /**
     * Evolution.
     */
    public final Double evolution;
    /**
     * Cycle (in Revolutions) [range 1..1000].
     */
    public final Double evolutionOptionsCycle;
    /**
     * Cycle Evolution.
     */
    public final Boolean evolutionOptionsCycleEvolution;
    /**
     * Random Seed [range 0..100000].
     */
    public final Double evolutionOptionsSeed;
    /**
     * Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).
     */
    public final Long fractalType;
    /**
     * Invert.
     */
    public final Boolean invert;
    /**
     * Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).
     */
    public final Long noiseType;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).
     */
    public final Long overflow;
    /**
     * Center Subscale.
     */
    public final Boolean subSettingsCenterSubscale;
    /**
     * Sub Influence (%) [range 0..100].
     */
    public final Double subSettingsSubInfluence;
    /**
     * Sub Offset.
     */
    public final Vector2 subSettingsSubOffset;
    /**
     * Sub Rotation.
     */
    public final Double subSettingsSubRotation;
    /**
     * Sub Scaling [range 10..10000].
     */
    public final Double subSettingsSubScaling;
    /**
     * Offset Turbulence.
     */
    public final Vector2 transformOffset;
    /**
     * Perspective Offset.
     */
    public final Boolean transformPerspectiveOffset;
    /**
     * Rotation.
     */
    public final Double transformRotation;
    /**
     * Scale [range 1..10000].
     */
    public final Double transformScale;
    /**
     * Scale Height [range 1..10000].
     */
    public final Double transformScaleHeight;
    /**
     * Scale Width [range 1..10000].
     */
    public final Double transformScaleWidth;
    /**
     * Uniform Scaling.
     */
    public final Boolean transformUniformScaling;

    private CreateFractalNoiseOptions(Builder builder) {
        this.blend = builder.blend;
        this.blendingMode = builder.blendingMode;
        this.brightness = builder.brightness;
        this.complexity = builder.complexity;
        this.contrast = builder.contrast;
        this.evolution = builder.evolution;
        this.evolutionOptionsCycle = builder.evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = builder.evolutionOptionsCycleEvolution;
        this.evolutionOptionsSeed = builder.evolutionOptionsSeed;
        this.fractalType = builder.fractalType;
        this.invert = builder.invert;
        this.noiseType = builder.noiseType;
        this.opacity = builder.opacity;
        this.overflow = builder.overflow;
        this.subSettingsCenterSubscale = builder.subSettingsCenterSubscale;
        this.subSettingsSubInfluence = builder.subSettingsSubInfluence;
        this.subSettingsSubOffset = builder.subSettingsSubOffset;
        this.subSettingsSubRotation = builder.subSettingsSubRotation;
        this.subSettingsSubScaling = builder.subSettingsSubScaling;
        this.transformOffset = builder.transformOffset;
        this.transformPerspectiveOffset = builder.transformPerspectiveOffset;
        this.transformRotation = builder.transformRotation;
        this.transformScale = builder.transformScale;
        this.transformScaleHeight = builder.transformScaleHeight;
        this.transformScaleWidth = builder.transformScaleWidth;
        this.transformUniformScaling = builder.transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions() {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = null;
        this.complexity = null;
        this.contrast = null;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = null;
        this.invert = null;
        this.noiseType = null;
        this.opacity = null;
        this.overflow = null;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = null;
        this.transformScale = null;
        this.transformScaleHeight = null;
        this.transformScaleWidth = null;
        this.transformUniformScaling = null;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = null;
        this.complexity = null;
        this.contrast = null;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = null;
        this.noiseType = null;
        this.opacity = null;
        this.overflow = null;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = null;
        this.transformScale = null;
        this.transformScaleHeight = null;
        this.transformScaleWidth = null;
        this.transformUniformScaling = null;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = null;
        this.complexity = null;
        this.contrast = null;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = null;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = null;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = null;
        this.transformScale = null;
        this.transformScaleHeight = null;
        this.transformScaleWidth = null;
        this.transformUniformScaling = null;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = null;
        this.complexity = null;
        this.contrast = null;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = null;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = null;
        this.transformScale = null;
        this.transformScaleHeight = null;
        this.transformScaleWidth = null;
        this.transformUniformScaling = null;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = null;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = null;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = null;
        this.transformScale = null;
        this.transformScaleHeight = null;
        this.transformScaleWidth = null;
        this.transformUniformScaling = null;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = null;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = null;
        this.transformScale = null;
        this.transformScaleHeight = null;
        this.transformScaleWidth = null;
        this.transformUniformScaling = null;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = null;
        this.transformScale = null;
        this.transformScaleHeight = null;
        this.transformScaleWidth = null;
        this.transformUniformScaling = null;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = transformRotation;
        this.transformScale = null;
        this.transformScaleHeight = null;
        this.transformScaleWidth = null;
        this.transformUniformScaling = null;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = transformRotation;
        this.transformScale = null;
        this.transformScaleHeight = null;
        this.transformScaleWidth = null;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = null;
        this.transformScaleWidth = null;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = null;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = null;
        this.transformPerspectiveOffset = null;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = null;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = null;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = null;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubRotation) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = null;
        this.subSettingsSubRotation = subSettingsSubRotation;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubRotation, Vector2 subSettingsSubOffset) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = null;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = subSettingsSubOffset;
        this.subSettingsSubRotation = subSettingsSubRotation;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubRotation, Vector2 subSettingsSubOffset, Boolean subSettingsCenterSubscale) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = subSettingsCenterSubscale;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = subSettingsSubOffset;
        this.subSettingsSubRotation = subSettingsSubRotation;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubRotation, Vector2 subSettingsSubOffset, Boolean subSettingsCenterSubscale, Double evolution) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = subSettingsCenterSubscale;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = subSettingsSubOffset;
        this.subSettingsSubRotation = subSettingsSubRotation;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubRotation, Vector2 subSettingsSubOffset, Boolean subSettingsCenterSubscale, Double evolution, Boolean evolutionOptionsCycleEvolution) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = subSettingsCenterSubscale;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = subSettingsSubOffset;
        this.subSettingsSubRotation = subSettingsSubRotation;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubRotation, Vector2 subSettingsSubOffset, Boolean subSettingsCenterSubscale, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsSeed = null;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = subSettingsCenterSubscale;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = subSettingsSubOffset;
        this.subSettingsSubRotation = subSettingsSubRotation;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubRotation, Vector2 subSettingsSubOffset, Boolean subSettingsCenterSubscale, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsSeed) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsSeed = evolutionOptionsSeed;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = null;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = subSettingsCenterSubscale;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = subSettingsSubOffset;
        this.subSettingsSubRotation = subSettingsSubRotation;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubRotation, Vector2 subSettingsSubOffset, Boolean subSettingsCenterSubscale, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsSeed, Double opacity) {
        this.blend = null;
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsSeed = evolutionOptionsSeed;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = opacity;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = subSettingsCenterSubscale;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = subSettingsSubOffset;
        this.subSettingsSubRotation = subSettingsSubRotation;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubRotation, Vector2 subSettingsSubOffset, Boolean subSettingsCenterSubscale, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsSeed, Double opacity, Long blendingMode) {
        this.blend = null;
        this.blendingMode = blendingMode;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsSeed = evolutionOptionsSeed;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = opacity;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = subSettingsCenterSubscale;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = subSettingsSubOffset;
        this.subSettingsSubRotation = subSettingsSubRotation;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
    }

    /**
     * Creates options for `CreateFractalNoiseOptions` with positional values.
     */
    public CreateFractalNoiseOptions(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubRotation, Vector2 subSettingsSubOffset, Boolean subSettingsCenterSubscale, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsSeed, Double opacity, Long blendingMode, Double blend) {
        this.blend = blend;
        this.blendingMode = blendingMode;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsSeed = evolutionOptionsSeed;
        this.fractalType = fractalType;
        this.invert = invert;
        this.noiseType = noiseType;
        this.opacity = opacity;
        this.overflow = overflow;
        this.subSettingsCenterSubscale = subSettingsCenterSubscale;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubOffset = subSettingsSubOffset;
        this.subSettingsSubRotation = subSettingsSubRotation;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.transformOffset = transformOffset;
        this.transformPerspectiveOffset = transformPerspectiveOffset;
        this.transformRotation = transformRotation;
        this.transformScale = transformScale;
        this.transformScaleHeight = transformScaleHeight;
        this.transformScaleWidth = transformScaleWidth;
        this.transformUniformScaling = transformUniformScaling;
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
     * Builder for {@link CreateFractalNoiseOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Long blendingMode;
        private Double brightness;
        private Double complexity;
        private Double contrast;
        private Double evolution;
        private Double evolutionOptionsCycle;
        private Boolean evolutionOptionsCycleEvolution;
        private Double evolutionOptionsSeed;
        private Long fractalType;
        private Boolean invert;
        private Long noiseType;
        private Double opacity;
        private Long overflow;
        private Boolean subSettingsCenterSubscale;
        private Double subSettingsSubInfluence;
        private Vector2 subSettingsSubOffset;
        private Double subSettingsSubRotation;
        private Double subSettingsSubScaling;
        private Vector2 transformOffset;
        private Boolean transformPerspectiveOffset;
        private Double transformRotation;
        private Double transformScale;
        private Double transformScaleHeight;
        private Double transformScaleWidth;
        private Boolean transformUniformScaling;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).
         */
        public Builder blendingMode(Long value) {
            this.blendingMode = value;
            return this;
        }

        /**
         * Brightness [range -10000..10000].
         */
        public Builder brightness(Double value) {
            this.brightness = value;
            return this;
        }

        /**
         * Complexity [range 1..20].
         */
        public Builder complexity(Double value) {
            this.complexity = value;
            return this;
        }

        /**
         * Contrast [range 0..10000].
         */
        public Builder contrast(Double value) {
            this.contrast = value;
            return this;
        }

        /**
         * Evolution.
         */
        public Builder evolution(Double value) {
            this.evolution = value;
            return this;
        }

        /**
         * Cycle (in Revolutions) [range 1..1000].
         */
        public Builder evolutionOptionsCycle(Double value) {
            this.evolutionOptionsCycle = value;
            return this;
        }

        /**
         * Cycle Evolution.
         */
        public Builder evolutionOptionsCycleEvolution(Boolean value) {
            this.evolutionOptionsCycleEvolution = value;
            return this;
        }

        /**
         * Random Seed [range 0..100000].
         */
        public Builder evolutionOptionsSeed(Double value) {
            this.evolutionOptionsSeed = value;
            return this;
        }

        /**
         * Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).
         */
        public Builder fractalType(Long value) {
            this.fractalType = value;
            return this;
        }

        /**
         * Invert.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
            return this;
        }

        /**
         * Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).
         */
        public Builder noiseType(Long value) {
            this.noiseType = value;
            return this;
        }

        /**
         * Opacity [range 0..100].
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).
         */
        public Builder overflow(Long value) {
            this.overflow = value;
            return this;
        }

        /**
         * Center Subscale.
         */
        public Builder subSettingsCenterSubscale(Boolean value) {
            this.subSettingsCenterSubscale = value;
            return this;
        }

        /**
         * Sub Influence (%) [range 0..100].
         */
        public Builder subSettingsSubInfluence(Double value) {
            this.subSettingsSubInfluence = value;
            return this;
        }

        /**
         * Sub Offset.
         */
        public Builder subSettingsSubOffset(Vector2 value) {
            this.subSettingsSubOffset = value;
            return this;
        }

        /**
         * Sub Rotation.
         */
        public Builder subSettingsSubRotation(Double value) {
            this.subSettingsSubRotation = value;
            return this;
        }

        /**
         * Sub Scaling [range 10..10000].
         */
        public Builder subSettingsSubScaling(Double value) {
            this.subSettingsSubScaling = value;
            return this;
        }

        /**
         * Offset Turbulence.
         */
        public Builder transformOffset(Vector2 value) {
            this.transformOffset = value;
            return this;
        }

        /**
         * Perspective Offset.
         */
        public Builder transformPerspectiveOffset(Boolean value) {
            this.transformPerspectiveOffset = value;
            return this;
        }

        /**
         * Rotation.
         */
        public Builder transformRotation(Double value) {
            this.transformRotation = value;
            return this;
        }

        /**
         * Scale [range 1..10000].
         */
        public Builder transformScale(Double value) {
            this.transformScale = value;
            return this;
        }

        /**
         * Scale Height [range 1..10000].
         */
        public Builder transformScaleHeight(Double value) {
            this.transformScaleHeight = value;
            return this;
        }

        /**
         * Scale Width [range 1..10000].
         */
        public Builder transformScaleWidth(Double value) {
            this.transformScaleWidth = value;
            return this;
        }

        /**
         * Uniform Scaling.
         */
        public Builder transformUniformScaling(Boolean value) {
            this.transformUniformScaling = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFractalNoiseOptions build() {
            return new CreateFractalNoiseOptions(this);
        }
    }
}
