package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR Fractal Noise` Immersive Video effect.
 */
public final class CreateVRFractalNoiseOptions {
    /**
     * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).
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
     * Fractal Type (0: Basic, 1: Turbulent Sharp, 2: Max, 3: Strings).
     */
    public final Long fractalType;
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Horizontal Field of View [range 1..360].
     */
    public final Double horizontalFieldOfView;
    /**
     * Invert.
     */
    public final Boolean invert;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double randomSeed;
    /**
     * Sub Influence [range 0..100].
     */
    public final Double subSettingsSubInfluence;
    /**
     * Sub Pan (Y Axis).
     */
    public final Double subSettingsSubPan;
    /**
     * Sub Roll (Z Axis).
     */
    public final Double subSettingsSubRoll;
    /**
     * Sub Scaling [range 10..100].
     */
    public final Double subSettingsSubScaling;
    /**
     * Sub Tilt (X Axis).
     */
    public final Double subSettingsSubTilt;
    /**
     * Pan (Y Axis).
     */
    public final Double transformPan;
    /**
     * Roll (Z Axis).
     */
    public final Double transformRoll;
    /**
     * Scale [range 1..10000].
     */
    public final Double transformScale;
    /**
     * Tilt (X Axis).
     */
    public final Double transformTilt;
    /**
     * Vertical Field of View [range 1..180].
     */
    public final Double verticalFieldOfView;

    private CreateVRFractalNoiseOptions(Builder builder) {
        this.blendingMode = builder.blendingMode;
        this.brightness = builder.brightness;
        this.complexity = builder.complexity;
        this.contrast = builder.contrast;
        this.evolution = builder.evolution;
        this.fractalType = builder.fractalType;
        this.frameLayout = builder.frameLayout;
        this.horizontalFieldOfView = builder.horizontalFieldOfView;
        this.invert = builder.invert;
        this.opacity = builder.opacity;
        this.randomSeed = builder.randomSeed;
        this.subSettingsSubInfluence = builder.subSettingsSubInfluence;
        this.subSettingsSubPan = builder.subSettingsSubPan;
        this.subSettingsSubRoll = builder.subSettingsSubRoll;
        this.subSettingsSubScaling = builder.subSettingsSubScaling;
        this.subSettingsSubTilt = builder.subSettingsSubTilt;
        this.transformPan = builder.transformPan;
        this.transformRoll = builder.transformRoll;
        this.transformScale = builder.transformScale;
        this.transformTilt = builder.transformTilt;
        this.verticalFieldOfView = builder.verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions() {
        this.blendingMode = null;
        this.brightness = null;
        this.complexity = null;
        this.contrast = null;
        this.evolution = null;
        this.fractalType = null;
        this.frameLayout = null;
        this.horizontalFieldOfView = null;
        this.invert = null;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = null;
        this.transformTilt = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout) {
        this.blendingMode = null;
        this.brightness = null;
        this.complexity = null;
        this.contrast = null;
        this.evolution = null;
        this.fractalType = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = null;
        this.invert = null;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = null;
        this.transformTilt = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView) {
        this.blendingMode = null;
        this.brightness = null;
        this.complexity = null;
        this.contrast = null;
        this.evolution = null;
        this.fractalType = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = null;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = null;
        this.transformTilt = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView) {
        this.blendingMode = null;
        this.brightness = null;
        this.complexity = null;
        this.contrast = null;
        this.evolution = null;
        this.fractalType = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = null;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = null;
        this.transformTilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType) {
        this.blendingMode = null;
        this.brightness = null;
        this.complexity = null;
        this.contrast = null;
        this.evolution = null;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = null;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = null;
        this.transformTilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast) {
        this.blendingMode = null;
        this.brightness = null;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = null;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = null;
        this.transformTilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = null;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = null;
        this.transformTilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = null;
        this.contrast = contrast;
        this.evolution = null;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = null;
        this.transformTilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = null;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = null;
        this.transformTilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = null;
        this.transformTilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = transformScale;
        this.transformTilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = null;
        this.transformRoll = null;
        this.transformScale = transformScale;
        this.transformTilt = transformTilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt, Double transformPan) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = transformPan;
        this.transformRoll = null;
        this.transformScale = transformScale;
        this.transformTilt = transformTilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt, Double transformPan, Double transformRoll) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = transformPan;
        this.transformRoll = transformRoll;
        this.transformScale = transformScale;
        this.transformTilt = transformTilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt, Double transformPan, Double transformRoll, Double subSettingsSubInfluence) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = null;
        this.subSettingsSubTilt = null;
        this.transformPan = transformPan;
        this.transformRoll = transformRoll;
        this.transformScale = transformScale;
        this.transformTilt = transformTilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt, Double transformPan, Double transformRoll, Double subSettingsSubInfluence, Double subSettingsSubScaling) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.subSettingsSubTilt = null;
        this.transformPan = transformPan;
        this.transformRoll = transformRoll;
        this.transformScale = transformScale;
        this.transformTilt = transformTilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt, Double transformPan, Double transformRoll, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubTilt) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubPan = null;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.subSettingsSubTilt = subSettingsSubTilt;
        this.transformPan = transformPan;
        this.transformRoll = transformRoll;
        this.transformScale = transformScale;
        this.transformTilt = transformTilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt, Double transformPan, Double transformRoll, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubTilt, Double subSettingsSubPan) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubPan = subSettingsSubPan;
        this.subSettingsSubRoll = null;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.subSettingsSubTilt = subSettingsSubTilt;
        this.transformPan = transformPan;
        this.transformRoll = transformRoll;
        this.transformScale = transformScale;
        this.transformTilt = transformTilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt, Double transformPan, Double transformRoll, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubTilt, Double subSettingsSubPan, Double subSettingsSubRoll) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = null;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubPan = subSettingsSubPan;
        this.subSettingsSubRoll = subSettingsSubRoll;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.subSettingsSubTilt = subSettingsSubTilt;
        this.transformPan = transformPan;
        this.transformRoll = transformRoll;
        this.transformScale = transformScale;
        this.transformTilt = transformTilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt, Double transformPan, Double transformRoll, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubTilt, Double subSettingsSubPan, Double subSettingsSubRoll, Double randomSeed) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = null;
        this.randomSeed = randomSeed;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubPan = subSettingsSubPan;
        this.subSettingsSubRoll = subSettingsSubRoll;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.subSettingsSubTilt = subSettingsSubTilt;
        this.transformPan = transformPan;
        this.transformRoll = transformRoll;
        this.transformScale = transformScale;
        this.transformTilt = transformTilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt, Double transformPan, Double transformRoll, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubTilt, Double subSettingsSubPan, Double subSettingsSubRoll, Double randomSeed, Double opacity) {
        this.blendingMode = null;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = opacity;
        this.randomSeed = randomSeed;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubPan = subSettingsSubPan;
        this.subSettingsSubRoll = subSettingsSubRoll;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.subSettingsSubTilt = subSettingsSubTilt;
        this.transformPan = transformPan;
        this.transformRoll = transformRoll;
        this.transformScale = transformScale;
        this.transformTilt = transformTilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRFractalNoiseOptions` with positional values.
     */
    public CreateVRFractalNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt, Double transformPan, Double transformRoll, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubTilt, Double subSettingsSubPan, Double subSettingsSubRoll, Double randomSeed, Double opacity, Long blendingMode) {
        this.blendingMode = blendingMode;
        this.brightness = brightness;
        this.complexity = complexity;
        this.contrast = contrast;
        this.evolution = evolution;
        this.fractalType = fractalType;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invert = invert;
        this.opacity = opacity;
        this.randomSeed = randomSeed;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubPan = subSettingsSubPan;
        this.subSettingsSubRoll = subSettingsSubRoll;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.subSettingsSubTilt = subSettingsSubTilt;
        this.transformPan = transformPan;
        this.transformRoll = transformRoll;
        this.transformScale = transformScale;
        this.transformTilt = transformTilt;
        this.verticalFieldOfView = verticalFieldOfView;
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
     * Builder for {@link CreateVRFractalNoiseOptions}.
     */
    public static final class Builder {
        private Long blendingMode;
        private Double brightness;
        private Double complexity;
        private Double contrast;
        private Double evolution;
        private Long fractalType;
        private Long frameLayout;
        private Double horizontalFieldOfView;
        private Boolean invert;
        private Double opacity;
        private Double randomSeed;
        private Double subSettingsSubInfluence;
        private Double subSettingsSubPan;
        private Double subSettingsSubRoll;
        private Double subSettingsSubScaling;
        private Double subSettingsSubTilt;
        private Double transformPan;
        private Double transformRoll;
        private Double transformScale;
        private Double transformTilt;
        private Double verticalFieldOfView;

        /**
         * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).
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
         * Fractal Type (0: Basic, 1: Turbulent Sharp, 2: Max, 3: Strings).
         */
        public Builder fractalType(Long value) {
            this.fractalType = value;
            return this;
        }

        /**
         * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
         */
        public Builder frameLayout(Long value) {
            this.frameLayout = value;
            return this;
        }

        /**
         * Horizontal Field of View [range 1..360].
         */
        public Builder horizontalFieldOfView(Double value) {
            this.horizontalFieldOfView = value;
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
         * Opacity [range 0..100].
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * Random Seed [range 0..10000].
         */
        public Builder randomSeed(Double value) {
            this.randomSeed = value;
            return this;
        }

        /**
         * Sub Influence [range 0..100].
         */
        public Builder subSettingsSubInfluence(Double value) {
            this.subSettingsSubInfluence = value;
            return this;
        }

        /**
         * Sub Pan (Y Axis).
         */
        public Builder subSettingsSubPan(Double value) {
            this.subSettingsSubPan = value;
            return this;
        }

        /**
         * Sub Roll (Z Axis).
         */
        public Builder subSettingsSubRoll(Double value) {
            this.subSettingsSubRoll = value;
            return this;
        }

        /**
         * Sub Scaling [range 10..100].
         */
        public Builder subSettingsSubScaling(Double value) {
            this.subSettingsSubScaling = value;
            return this;
        }

        /**
         * Sub Tilt (X Axis).
         */
        public Builder subSettingsSubTilt(Double value) {
            this.subSettingsSubTilt = value;
            return this;
        }

        /**
         * Pan (Y Axis).
         */
        public Builder transformPan(Double value) {
            this.transformPan = value;
            return this;
        }

        /**
         * Roll (Z Axis).
         */
        public Builder transformRoll(Double value) {
            this.transformRoll = value;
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
         * Tilt (X Axis).
         */
        public Builder transformTilt(Double value) {
            this.transformTilt = value;
            return this;
        }

        /**
         * Vertical Field of View [range 1..180].
         */
        public Builder verticalFieldOfView(Double value) {
            this.verticalFieldOfView = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVRFractalNoiseOptions build() {
            return new CreateVRFractalNoiseOptions(this);
        }
    }
}
