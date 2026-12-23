package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Add Grain` Noise & Grain effect.
 */
public final class CreateAddGrainOptions {
    /**
     * Animate Smoothly.
     */
    public final Boolean animationAnimateSmoothly;
    /**
     * Animation Speed [range 0..100].
     */
    public final Double animationAnimationSpeed;
    /**
     * Random Seed [range 0..100000].
     */
    public final Double animationRandomSeed;
    /**
     * Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).
     */
    public final Long applicationBlendingMode;
    /**
     * Blue Highlights [range 0..10].
     */
    public final Double applicationChannelBalanceBlueHighlights;
    /**
     * Blue Midtones [range 0..10].
     */
    public final Double applicationChannelBalanceBlueMidtones;
    /**
     * Blue Shadows [range 0..10].
     */
    public final Double applicationChannelBalanceBlueShadows;
    /**
     * Green Highlights [range 0..10].
     */
    public final Double applicationChannelBalanceGreenHighlights;
    /**
     * Green Midtones [range 0..10].
     */
    public final Double applicationChannelBalanceGreenMidtones;
    /**
     * Green Shadows [range 0..10].
     */
    public final Double applicationChannelBalanceGreenShadows;
    /**
     * Red Highlights [range 0..10].
     */
    public final Double applicationChannelBalanceRedHighlights;
    /**
     * Red Midtones [range 0..10].
     */
    public final Double applicationChannelBalanceRedMidtones;
    /**
     * Red Shadows [range 0..10].
     */
    public final Double applicationChannelBalanceRedShadows;
    /**
     * Highlights [range 0..10].
     */
    public final Double applicationHighlights;
    /**
     * Midpoint [range 0..1].
     */
    public final Double applicationMidpoint;
    /**
     * Midtones [range 0..10].
     */
    public final Double applicationMidtones;
    /**
     * Shadows [range 0..10].
     */
    public final Double applicationShadows;
    /**
     * Amount [range 0..100].
     */
    public final Double blendWithOriginalAmount;
    /**
     * Blur Matte [range 0..1000].
     */
    public final Double blendWithOriginalBlurMatte;
    /**
     * Invert Match.
     */
    public final Boolean blendWithOriginalColorMatchingInvertMatch;
    /**
     * Match Color Using (0: RGB, 1: Hue, 2: Chroma).
     */
    public final Long blendWithOriginalColorMatchingMatchColorUsing;
    /**
     * Matching Color.
     */
    public final Color4 blendWithOriginalColorMatchingMatchingColor;
    /**
     * Matching Softness [range 0..100].
     */
    public final Double blendWithOriginalColorMatchingMatchingSoftness;
    /**
     * Matching Tolerance [range 0..100].
     */
    public final Double blendWithOriginalColorMatchingMatchingTolerance;
    /**
     * Combine Match and Mask Using (0: Add, 1: Multiply).
     */
    public final Long blendWithOriginalCombineMatchAndMaskUsing;
    /**
     * If Mask Size Differs (0: Center, 1: Stretch to Fit).
     */
    public final Long blendWithOriginalMaskingLayerIfMaskSizeDiffers;
    /**
     * Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
     */
    public final Long blendWithOriginalMaskingLayerMaskingMode;
    /**
     * Mask Layer.
     */
    public final Integer blendWithOriginalMaskingLayerMaskLayer;
    /**
     * Blue Balance [range 0..10].
     */
    public final Double colorBlueBalance;
    /**
     * Green Balance [range 0..10].
     */
    public final Double colorGreenBalance;
    /**
     * Monochromatic.
     */
    public final Boolean colorMonochromatic;
    /**
     * Red Balance [range 0..10].
     */
    public final Double colorRedBalance;
    /**
     * Saturation [range 0..10].
     */
    public final Double colorSaturation;
    /**
     * Tint Amount [range 0..1].
     */
    public final Double colorTintAmount;
    /**
     * Tint Color.
     */
    public final Color4 colorTintColor;
    /**
     * Preset (0: None, 1: Fine 35mm, 2: Coarse 16mm, 3: Vintage 8mm, 4: Video Noise, 5: Monochrome High Speed).
     */
    public final Long preset;
    /**
     * Box Color.
     */
    public final Color4 previewRegionBoxColor;
    /**
     * Center.
     */
    public final Vector2 previewRegionCenter;
    /**
     * Height [range 1..10000].
     */
    public final Double previewRegionHeight;
    /**
     * Show Box.
     */
    public final Boolean previewRegionShowBox;
    /**
     * Width [range 1..10000].
     */
    public final Double previewRegionWidth;
    /**
     * Aspect Ratio [range 0.05..20].
     */
    public final Double tweakingAspectRatio;
    /**
     * Blue Intensity [range 0..10].
     */
    public final Double tweakingChannelIntensitiesBlueIntensity;
    /**
     * Green Intensity [range 0..10].
     */
    public final Double tweakingChannelIntensitiesGreenIntensity;
    /**
     * Red Intensity [range 0..10].
     */
    public final Double tweakingChannelIntensitiesRedIntensity;
    /**
     * Blue Size [range 0..10].
     */
    public final Double tweakingChannelSizeBlueSize;
    /**
     * Green Size [range 0..10].
     */
    public final Double tweakingChannelSizeGreenSize;
    /**
     * Red Size [range 0..10].
     */
    public final Double tweakingChannelSizeRedSize;
    /**
     * Intensity [range 0..100].
     */
    public final Double tweakingIntensity;
    /**
     * Size [range 0.05..100].
     */
    public final Double tweakingSize;
    /**
     * Softness [range 0..100].
     */
    public final Double tweakingSoftness;
    /**
     * Viewing Mode (0: Preview, 1: Blending Matte, 2: Final Output).
     */
    public final Long viewingMode;

    private CreateAddGrainOptions(Builder builder) {
        this.animationAnimateSmoothly = builder.animationAnimateSmoothly;
        this.animationAnimationSpeed = builder.animationAnimationSpeed;
        this.animationRandomSeed = builder.animationRandomSeed;
        this.applicationBlendingMode = builder.applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = builder.applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = builder.applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = builder.applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = builder.applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = builder.applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = builder.applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = builder.applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = builder.applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = builder.applicationChannelBalanceRedShadows;
        this.applicationHighlights = builder.applicationHighlights;
        this.applicationMidpoint = builder.applicationMidpoint;
        this.applicationMidtones = builder.applicationMidtones;
        this.applicationShadows = builder.applicationShadows;
        this.blendWithOriginalAmount = builder.blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = builder.blendWithOriginalBlurMatte;
        this.blendWithOriginalColorMatchingInvertMatch = builder.blendWithOriginalColorMatchingInvertMatch;
        this.blendWithOriginalColorMatchingMatchColorUsing = builder.blendWithOriginalColorMatchingMatchColorUsing;
        this.blendWithOriginalColorMatchingMatchingColor = builder.blendWithOriginalColorMatchingMatchingColor;
        this.blendWithOriginalColorMatchingMatchingSoftness = builder.blendWithOriginalColorMatchingMatchingSoftness;
        this.blendWithOriginalColorMatchingMatchingTolerance = builder.blendWithOriginalColorMatchingMatchingTolerance;
        this.blendWithOriginalCombineMatchAndMaskUsing = builder.blendWithOriginalCombineMatchAndMaskUsing;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = builder.blendWithOriginalMaskingLayerIfMaskSizeDiffers;
        this.blendWithOriginalMaskingLayerMaskingMode = builder.blendWithOriginalMaskingLayerMaskingMode;
        this.blendWithOriginalMaskingLayerMaskLayer = builder.blendWithOriginalMaskingLayerMaskLayer;
        this.colorBlueBalance = builder.colorBlueBalance;
        this.colorGreenBalance = builder.colorGreenBalance;
        this.colorMonochromatic = builder.colorMonochromatic;
        this.colorRedBalance = builder.colorRedBalance;
        this.colorSaturation = builder.colorSaturation;
        this.colorTintAmount = builder.colorTintAmount;
        this.colorTintColor = builder.colorTintColor;
        this.preset = builder.preset;
        this.previewRegionBoxColor = builder.previewRegionBoxColor;
        this.previewRegionCenter = builder.previewRegionCenter;
        this.previewRegionHeight = builder.previewRegionHeight;
        this.previewRegionShowBox = builder.previewRegionShowBox;
        this.previewRegionWidth = builder.previewRegionWidth;
        this.tweakingAspectRatio = builder.tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = builder.tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = builder.tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = builder.tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = builder.tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = builder.tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = builder.tweakingChannelSizeRedSize;
        this.tweakingIntensity = builder.tweakingIntensity;
        this.tweakingSize = builder.tweakingSize;
        this.tweakingSoftness = builder.tweakingSoftness;
        this.viewingMode = builder.viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions() {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = null;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = null;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = null;
        this.tweakingAspectRatio = null;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = null;
        this.tweakingSize = null;
        this.tweakingSoftness = null;
        this.viewingMode = null;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = null;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = null;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = null;
        this.tweakingAspectRatio = null;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = null;
        this.tweakingSize = null;
        this.tweakingSoftness = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = null;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = null;
        this.tweakingAspectRatio = null;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = null;
        this.tweakingSize = null;
        this.tweakingSoftness = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = null;
        this.tweakingAspectRatio = null;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = null;
        this.tweakingSize = null;
        this.tweakingSoftness = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = null;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = null;
        this.tweakingSize = null;
        this.tweakingSoftness = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = null;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = null;
        this.tweakingSize = null;
        this.tweakingSoftness = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = null;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = null;
        this.tweakingSize = null;
        this.tweakingSoftness = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = null;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = null;
        this.tweakingSize = null;
        this.tweakingSoftness = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = null;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = null;
        this.tweakingSoftness = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = null;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = null;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = null;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = null;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = null;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = null;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = null;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = null;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = null;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = null;
        this.colorSaturation = null;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = null;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = null;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = null;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = null;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = null;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = null;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = null;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = null;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = null;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = null;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = null;
        this.applicationMidpoint = null;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = null;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = null;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = null;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = null;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = null;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = null;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = null;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = null;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = null;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = null;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = null;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed) {
        this.animationAnimateSmoothly = null;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = null;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = null;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = null;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = null;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = blendWithOriginalBlurMatte;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = null;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = blendWithOriginalBlurMatte;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = blendWithOriginalColorMatchingMatchColorUsing;
        this.blendWithOriginalColorMatchingMatchingColor = null;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = blendWithOriginalBlurMatte;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = blendWithOriginalColorMatchingMatchColorUsing;
        this.blendWithOriginalColorMatchingMatchingColor = blendWithOriginalColorMatchingMatchingColor;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = null;
        this.blendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = blendWithOriginalBlurMatte;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = blendWithOriginalColorMatchingMatchColorUsing;
        this.blendWithOriginalColorMatchingMatchingColor = blendWithOriginalColorMatchingMatchingColor;
        this.blendWithOriginalColorMatchingMatchingSoftness = null;
        this.blendWithOriginalColorMatchingMatchingTolerance = blendWithOriginalColorMatchingMatchingTolerance;
        this.blendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = blendWithOriginalBlurMatte;
        this.blendWithOriginalColorMatchingInvertMatch = null;
        this.blendWithOriginalColorMatchingMatchColorUsing = blendWithOriginalColorMatchingMatchColorUsing;
        this.blendWithOriginalColorMatchingMatchingColor = blendWithOriginalColorMatchingMatchingColor;
        this.blendWithOriginalColorMatchingMatchingSoftness = blendWithOriginalColorMatchingMatchingSoftness;
        this.blendWithOriginalColorMatchingMatchingTolerance = blendWithOriginalColorMatchingMatchingTolerance;
        this.blendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = blendWithOriginalBlurMatte;
        this.blendWithOriginalColorMatchingInvertMatch = blendWithOriginalColorMatchingInvertMatch;
        this.blendWithOriginalColorMatchingMatchColorUsing = blendWithOriginalColorMatchingMatchColorUsing;
        this.blendWithOriginalColorMatchingMatchingColor = blendWithOriginalColorMatchingMatchingColor;
        this.blendWithOriginalColorMatchingMatchingSoftness = blendWithOriginalColorMatchingMatchingSoftness;
        this.blendWithOriginalColorMatchingMatchingTolerance = blendWithOriginalColorMatchingMatchingTolerance;
        this.blendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = null;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = blendWithOriginalBlurMatte;
        this.blendWithOriginalColorMatchingInvertMatch = blendWithOriginalColorMatchingInvertMatch;
        this.blendWithOriginalColorMatchingMatchColorUsing = blendWithOriginalColorMatchingMatchColorUsing;
        this.blendWithOriginalColorMatchingMatchingColor = blendWithOriginalColorMatchingMatchingColor;
        this.blendWithOriginalColorMatchingMatchingSoftness = blendWithOriginalColorMatchingMatchingSoftness;
        this.blendWithOriginalColorMatchingMatchingTolerance = blendWithOriginalColorMatchingMatchingTolerance;
        this.blendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = null;
        this.blendWithOriginalMaskingLayerMaskLayer = blendWithOriginalMaskingLayerMaskLayer;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer, Long blendWithOriginalMaskingLayerMaskingMode) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = blendWithOriginalBlurMatte;
        this.blendWithOriginalColorMatchingInvertMatch = blendWithOriginalColorMatchingInvertMatch;
        this.blendWithOriginalColorMatchingMatchColorUsing = blendWithOriginalColorMatchingMatchColorUsing;
        this.blendWithOriginalColorMatchingMatchingColor = blendWithOriginalColorMatchingMatchingColor;
        this.blendWithOriginalColorMatchingMatchingSoftness = blendWithOriginalColorMatchingMatchingSoftness;
        this.blendWithOriginalColorMatchingMatchingTolerance = blendWithOriginalColorMatchingMatchingTolerance;
        this.blendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = null;
        this.blendWithOriginalMaskingLayerMaskingMode = blendWithOriginalMaskingLayerMaskingMode;
        this.blendWithOriginalMaskingLayerMaskLayer = blendWithOriginalMaskingLayerMaskLayer;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateAddGrainOptions` with positional values.
     */
    public CreateAddGrainOptions(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer, Long blendWithOriginalMaskingLayerMaskingMode, Long blendWithOriginalMaskingLayerIfMaskSizeDiffers) {
        this.animationAnimateSmoothly = animationAnimateSmoothly;
        this.animationAnimationSpeed = animationAnimationSpeed;
        this.animationRandomSeed = animationRandomSeed;
        this.applicationBlendingMode = applicationBlendingMode;
        this.applicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights;
        this.applicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones;
        this.applicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows;
        this.applicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights;
        this.applicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones;
        this.applicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows;
        this.applicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights;
        this.applicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones;
        this.applicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows;
        this.applicationHighlights = applicationHighlights;
        this.applicationMidpoint = applicationMidpoint;
        this.applicationMidtones = applicationMidtones;
        this.applicationShadows = applicationShadows;
        this.blendWithOriginalAmount = blendWithOriginalAmount;
        this.blendWithOriginalBlurMatte = blendWithOriginalBlurMatte;
        this.blendWithOriginalColorMatchingInvertMatch = blendWithOriginalColorMatchingInvertMatch;
        this.blendWithOriginalColorMatchingMatchColorUsing = blendWithOriginalColorMatchingMatchColorUsing;
        this.blendWithOriginalColorMatchingMatchingColor = blendWithOriginalColorMatchingMatchingColor;
        this.blendWithOriginalColorMatchingMatchingSoftness = blendWithOriginalColorMatchingMatchingSoftness;
        this.blendWithOriginalColorMatchingMatchingTolerance = blendWithOriginalColorMatchingMatchingTolerance;
        this.blendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing;
        this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = blendWithOriginalMaskingLayerIfMaskSizeDiffers;
        this.blendWithOriginalMaskingLayerMaskingMode = blendWithOriginalMaskingLayerMaskingMode;
        this.blendWithOriginalMaskingLayerMaskLayer = blendWithOriginalMaskingLayerMaskLayer;
        this.colorBlueBalance = colorBlueBalance;
        this.colorGreenBalance = colorGreenBalance;
        this.colorMonochromatic = colorMonochromatic;
        this.colorRedBalance = colorRedBalance;
        this.colorSaturation = colorSaturation;
        this.colorTintAmount = colorTintAmount;
        this.colorTintColor = colorTintColor;
        this.preset = preset;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.tweakingAspectRatio = tweakingAspectRatio;
        this.tweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity;
        this.tweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity;
        this.tweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity;
        this.tweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize;
        this.tweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize;
        this.tweakingChannelSizeRedSize = tweakingChannelSizeRedSize;
        this.tweakingIntensity = tweakingIntensity;
        this.tweakingSize = tweakingSize;
        this.tweakingSoftness = tweakingSoftness;
        this.viewingMode = viewingMode;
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
     * Builder for {@link CreateAddGrainOptions}.
     */
    public static final class Builder {
        private Boolean animationAnimateSmoothly;
        private Double animationAnimationSpeed;
        private Double animationRandomSeed;
        private Long applicationBlendingMode;
        private Double applicationChannelBalanceBlueHighlights;
        private Double applicationChannelBalanceBlueMidtones;
        private Double applicationChannelBalanceBlueShadows;
        private Double applicationChannelBalanceGreenHighlights;
        private Double applicationChannelBalanceGreenMidtones;
        private Double applicationChannelBalanceGreenShadows;
        private Double applicationChannelBalanceRedHighlights;
        private Double applicationChannelBalanceRedMidtones;
        private Double applicationChannelBalanceRedShadows;
        private Double applicationHighlights;
        private Double applicationMidpoint;
        private Double applicationMidtones;
        private Double applicationShadows;
        private Double blendWithOriginalAmount;
        private Double blendWithOriginalBlurMatte;
        private Boolean blendWithOriginalColorMatchingInvertMatch;
        private Long blendWithOriginalColorMatchingMatchColorUsing;
        private Color4 blendWithOriginalColorMatchingMatchingColor;
        private Double blendWithOriginalColorMatchingMatchingSoftness;
        private Double blendWithOriginalColorMatchingMatchingTolerance;
        private Long blendWithOriginalCombineMatchAndMaskUsing;
        private Long blendWithOriginalMaskingLayerIfMaskSizeDiffers;
        private Long blendWithOriginalMaskingLayerMaskingMode;
        private Integer blendWithOriginalMaskingLayerMaskLayer;
        private Double colorBlueBalance;
        private Double colorGreenBalance;
        private Boolean colorMonochromatic;
        private Double colorRedBalance;
        private Double colorSaturation;
        private Double colorTintAmount;
        private Color4 colorTintColor;
        private Long preset;
        private Color4 previewRegionBoxColor;
        private Vector2 previewRegionCenter;
        private Double previewRegionHeight;
        private Boolean previewRegionShowBox;
        private Double previewRegionWidth;
        private Double tweakingAspectRatio;
        private Double tweakingChannelIntensitiesBlueIntensity;
        private Double tweakingChannelIntensitiesGreenIntensity;
        private Double tweakingChannelIntensitiesRedIntensity;
        private Double tweakingChannelSizeBlueSize;
        private Double tweakingChannelSizeGreenSize;
        private Double tweakingChannelSizeRedSize;
        private Double tweakingIntensity;
        private Double tweakingSize;
        private Double tweakingSoftness;
        private Long viewingMode;

        /**
         * Animate Smoothly.
         */
        public Builder animationAnimateSmoothly(Boolean value) {
            this.animationAnimateSmoothly = value;
            return this;
        }

        /**
         * Animation Speed [range 0..100].
         */
        public Builder animationAnimationSpeed(Double value) {
            this.animationAnimationSpeed = value;
            return this;
        }

        /**
         * Random Seed [range 0..100000].
         */
        public Builder animationRandomSeed(Double value) {
            this.animationRandomSeed = value;
            return this;
        }

        /**
         * Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).
         */
        public Builder applicationBlendingMode(Long value) {
            this.applicationBlendingMode = value;
            return this;
        }

        /**
         * Blue Highlights [range 0..10].
         */
        public Builder applicationChannelBalanceBlueHighlights(Double value) {
            this.applicationChannelBalanceBlueHighlights = value;
            return this;
        }

        /**
         * Blue Midtones [range 0..10].
         */
        public Builder applicationChannelBalanceBlueMidtones(Double value) {
            this.applicationChannelBalanceBlueMidtones = value;
            return this;
        }

        /**
         * Blue Shadows [range 0..10].
         */
        public Builder applicationChannelBalanceBlueShadows(Double value) {
            this.applicationChannelBalanceBlueShadows = value;
            return this;
        }

        /**
         * Green Highlights [range 0..10].
         */
        public Builder applicationChannelBalanceGreenHighlights(Double value) {
            this.applicationChannelBalanceGreenHighlights = value;
            return this;
        }

        /**
         * Green Midtones [range 0..10].
         */
        public Builder applicationChannelBalanceGreenMidtones(Double value) {
            this.applicationChannelBalanceGreenMidtones = value;
            return this;
        }

        /**
         * Green Shadows [range 0..10].
         */
        public Builder applicationChannelBalanceGreenShadows(Double value) {
            this.applicationChannelBalanceGreenShadows = value;
            return this;
        }

        /**
         * Red Highlights [range 0..10].
         */
        public Builder applicationChannelBalanceRedHighlights(Double value) {
            this.applicationChannelBalanceRedHighlights = value;
            return this;
        }

        /**
         * Red Midtones [range 0..10].
         */
        public Builder applicationChannelBalanceRedMidtones(Double value) {
            this.applicationChannelBalanceRedMidtones = value;
            return this;
        }

        /**
         * Red Shadows [range 0..10].
         */
        public Builder applicationChannelBalanceRedShadows(Double value) {
            this.applicationChannelBalanceRedShadows = value;
            return this;
        }

        /**
         * Highlights [range 0..10].
         */
        public Builder applicationHighlights(Double value) {
            this.applicationHighlights = value;
            return this;
        }

        /**
         * Midpoint [range 0..1].
         */
        public Builder applicationMidpoint(Double value) {
            this.applicationMidpoint = value;
            return this;
        }

        /**
         * Midtones [range 0..10].
         */
        public Builder applicationMidtones(Double value) {
            this.applicationMidtones = value;
            return this;
        }

        /**
         * Shadows [range 0..10].
         */
        public Builder applicationShadows(Double value) {
            this.applicationShadows = value;
            return this;
        }

        /**
         * Amount [range 0..100].
         */
        public Builder blendWithOriginalAmount(Double value) {
            this.blendWithOriginalAmount = value;
            return this;
        }

        /**
         * Blur Matte [range 0..1000].
         */
        public Builder blendWithOriginalBlurMatte(Double value) {
            this.blendWithOriginalBlurMatte = value;
            return this;
        }

        /**
         * Invert Match.
         */
        public Builder blendWithOriginalColorMatchingInvertMatch(Boolean value) {
            this.blendWithOriginalColorMatchingInvertMatch = value;
            return this;
        }

        /**
         * Match Color Using (0: RGB, 1: Hue, 2: Chroma).
         */
        public Builder blendWithOriginalColorMatchingMatchColorUsing(Long value) {
            this.blendWithOriginalColorMatchingMatchColorUsing = value;
            return this;
        }

        /**
         * Matching Color.
         */
        public Builder blendWithOriginalColorMatchingMatchingColor(Color4 value) {
            this.blendWithOriginalColorMatchingMatchingColor = value;
            return this;
        }

        /**
         * Matching Softness [range 0..100].
         */
        public Builder blendWithOriginalColorMatchingMatchingSoftness(Double value) {
            this.blendWithOriginalColorMatchingMatchingSoftness = value;
            return this;
        }

        /**
         * Matching Tolerance [range 0..100].
         */
        public Builder blendWithOriginalColorMatchingMatchingTolerance(Double value) {
            this.blendWithOriginalColorMatchingMatchingTolerance = value;
            return this;
        }

        /**
         * Combine Match and Mask Using (0: Add, 1: Multiply).
         */
        public Builder blendWithOriginalCombineMatchAndMaskUsing(Long value) {
            this.blendWithOriginalCombineMatchAndMaskUsing = value;
            return this;
        }

        /**
         * If Mask Size Differs (0: Center, 1: Stretch to Fit).
         */
        public Builder blendWithOriginalMaskingLayerIfMaskSizeDiffers(Long value) {
            this.blendWithOriginalMaskingLayerIfMaskSizeDiffers = value;
            return this;
        }

        /**
         * Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
         */
        public Builder blendWithOriginalMaskingLayerMaskingMode(Long value) {
            this.blendWithOriginalMaskingLayerMaskingMode = value;
            return this;
        }

        /**
         * Mask Layer.
         */
        public Builder blendWithOriginalMaskingLayerMaskLayer(Integer value) {
            this.blendWithOriginalMaskingLayerMaskLayer = value;
            return this;
        }

        /**
         * Blue Balance [range 0..10].
         */
        public Builder colorBlueBalance(Double value) {
            this.colorBlueBalance = value;
            return this;
        }

        /**
         * Green Balance [range 0..10].
         */
        public Builder colorGreenBalance(Double value) {
            this.colorGreenBalance = value;
            return this;
        }

        /**
         * Monochromatic.
         */
        public Builder colorMonochromatic(Boolean value) {
            this.colorMonochromatic = value;
            return this;
        }

        /**
         * Red Balance [range 0..10].
         */
        public Builder colorRedBalance(Double value) {
            this.colorRedBalance = value;
            return this;
        }

        /**
         * Saturation [range 0..10].
         */
        public Builder colorSaturation(Double value) {
            this.colorSaturation = value;
            return this;
        }

        /**
         * Tint Amount [range 0..1].
         */
        public Builder colorTintAmount(Double value) {
            this.colorTintAmount = value;
            return this;
        }

        /**
         * Tint Color.
         */
        public Builder colorTintColor(Color4 value) {
            this.colorTintColor = value;
            return this;
        }

        /**
         * Preset (0: None, 1: Fine 35mm, 2: Coarse 16mm, 3: Vintage 8mm, 4: Video Noise, 5: Monochrome High Speed).
         */
        public Builder preset(Long value) {
            this.preset = value;
            return this;
        }

        /**
         * Box Color.
         */
        public Builder previewRegionBoxColor(Color4 value) {
            this.previewRegionBoxColor = value;
            return this;
        }

        /**
         * Center.
         */
        public Builder previewRegionCenter(Vector2 value) {
            this.previewRegionCenter = value;
            return this;
        }

        /**
         * Height [range 1..10000].
         */
        public Builder previewRegionHeight(Double value) {
            this.previewRegionHeight = value;
            return this;
        }

        /**
         * Show Box.
         */
        public Builder previewRegionShowBox(Boolean value) {
            this.previewRegionShowBox = value;
            return this;
        }

        /**
         * Width [range 1..10000].
         */
        public Builder previewRegionWidth(Double value) {
            this.previewRegionWidth = value;
            return this;
        }

        /**
         * Aspect Ratio [range 0.05..20].
         */
        public Builder tweakingAspectRatio(Double value) {
            this.tweakingAspectRatio = value;
            return this;
        }

        /**
         * Blue Intensity [range 0..10].
         */
        public Builder tweakingChannelIntensitiesBlueIntensity(Double value) {
            this.tweakingChannelIntensitiesBlueIntensity = value;
            return this;
        }

        /**
         * Green Intensity [range 0..10].
         */
        public Builder tweakingChannelIntensitiesGreenIntensity(Double value) {
            this.tweakingChannelIntensitiesGreenIntensity = value;
            return this;
        }

        /**
         * Red Intensity [range 0..10].
         */
        public Builder tweakingChannelIntensitiesRedIntensity(Double value) {
            this.tweakingChannelIntensitiesRedIntensity = value;
            return this;
        }

        /**
         * Blue Size [range 0..10].
         */
        public Builder tweakingChannelSizeBlueSize(Double value) {
            this.tweakingChannelSizeBlueSize = value;
            return this;
        }

        /**
         * Green Size [range 0..10].
         */
        public Builder tweakingChannelSizeGreenSize(Double value) {
            this.tweakingChannelSizeGreenSize = value;
            return this;
        }

        /**
         * Red Size [range 0..10].
         */
        public Builder tweakingChannelSizeRedSize(Double value) {
            this.tweakingChannelSizeRedSize = value;
            return this;
        }

        /**
         * Intensity [range 0..100].
         */
        public Builder tweakingIntensity(Double value) {
            this.tweakingIntensity = value;
            return this;
        }

        /**
         * Size [range 0.05..100].
         */
        public Builder tweakingSize(Double value) {
            this.tweakingSize = value;
            return this;
        }

        /**
         * Softness [range 0..100].
         */
        public Builder tweakingSoftness(Double value) {
            this.tweakingSoftness = value;
            return this;
        }

        /**
         * Viewing Mode (0: Preview, 1: Blending Matte, 2: Final Output).
         */
        public Builder viewingMode(Long value) {
            this.viewingMode = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateAddGrainOptions build() {
            return new CreateAddGrainOptions(this);
        }
    }
}
