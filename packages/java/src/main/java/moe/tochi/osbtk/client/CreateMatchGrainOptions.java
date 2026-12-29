package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Match Grain` Noise & Grain effect.
 */
public final class CreateMatchGrainOptions {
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
     * Compensate for Existing Noise [range 0..100].
     */
    public final Double compensateForExistingNoise;
    /**
     * Noise Source Layer.
     */
    public final Integer noiseSourceLayer;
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
     * 1 [range 0..10].
     */
    public final Double samplingIntensityIntensity1;
    /**
     * 10 [range 0..10].
     */
    public final Double samplingIntensityIntensity10;
    /**
     * 2 [range 0..10].
     */
    public final Double samplingIntensityIntensity2;
    /**
     * 3 [range 0..10].
     */
    public final Double samplingIntensityIntensity3;
    /**
     * 4 [range 0..10].
     */
    public final Double samplingIntensityIntensity4;
    /**
     * 5 [range 0..10].
     */
    public final Double samplingIntensityIntensity5;
    /**
     * 6 [range 0..10].
     */
    public final Double samplingIntensityIntensity6;
    /**
     * 7 [range 0..10].
     */
    public final Double samplingIntensityIntensity7;
    /**
     * 8 [range 0..10].
     */
    public final Double samplingIntensityIntensity8;
    /**
     * 9 [range 0..10].
     */
    public final Double samplingIntensityIntensity9;
    /**
     * 1.
     */
    public final Vector2 samplingNoiseSamplePointsPoint1;
    /**
     * 10.
     */
    public final Vector2 samplingNoiseSamplePointsPoint10;
    /**
     * 2.
     */
    public final Vector2 samplingNoiseSamplePointsPoint2;
    /**
     * 3.
     */
    public final Vector2 samplingNoiseSamplePointsPoint3;
    /**
     * 4.
     */
    public final Vector2 samplingNoiseSamplePointsPoint4;
    /**
     * 5.
     */
    public final Vector2 samplingNoiseSamplePointsPoint5;
    /**
     * 6.
     */
    public final Vector2 samplingNoiseSamplePointsPoint6;
    /**
     * 7.
     */
    public final Vector2 samplingNoiseSamplePointsPoint7;
    /**
     * 8.
     */
    public final Vector2 samplingNoiseSamplePointsPoint8;
    /**
     * 9.
     */
    public final Vector2 samplingNoiseSamplePointsPoint9;
    /**
     * Number of Samples [range 1..500].
     */
    public final Double samplingNumberOfSamples;
    /**
     * Sample Box Color.
     */
    public final Color4 samplingSampleBoxColor;
    /**
     * Sample Size [range 3..64].
     */
    public final Double samplingSampleSize;
    /**
     * Sampling Process (0: Automatic, 1: Manual).
     */
    public final Long samplingSamplingProcess;
    /**
     * Source Frame [range -1..100000].
     */
    public final Double samplingSourceFrame;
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
     * Viewing Mode (0: Preview, 1: Noise Samples, 2: Compensation Samples, 3: Blending Matte, 4: Final Output).
     */
    public final Long viewingMode;

    private CreateMatchGrainOptions(Builder builder) {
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
        this.compensateForExistingNoise = builder.compensateForExistingNoise;
        this.noiseSourceLayer = builder.noiseSourceLayer;
        this.previewRegionBoxColor = builder.previewRegionBoxColor;
        this.previewRegionCenter = builder.previewRegionCenter;
        this.previewRegionHeight = builder.previewRegionHeight;
        this.previewRegionShowBox = builder.previewRegionShowBox;
        this.previewRegionWidth = builder.previewRegionWidth;
        this.samplingIntensityIntensity1 = builder.samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = builder.samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = builder.samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = builder.samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = builder.samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = builder.samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = builder.samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = builder.samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = builder.samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = builder.samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = builder.samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = builder.samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = builder.samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = builder.samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = builder.samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = builder.samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = builder.samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = builder.samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = builder.samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = builder.samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = builder.samplingNumberOfSamples;
        this.samplingSampleBoxColor = builder.samplingSampleBoxColor;
        this.samplingSampleSize = builder.samplingSampleSize;
        this.samplingSamplingProcess = builder.samplingSamplingProcess;
        this.samplingSourceFrame = builder.samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions() {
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
        this.compensateForExistingNoise = null;
        this.noiseSourceLayer = null;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = null;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = null;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode) {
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
        this.compensateForExistingNoise = null;
        this.noiseSourceLayer = null;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = null;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = null;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer) {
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
        this.compensateForExistingNoise = null;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = null;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = null;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter) {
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
        this.compensateForExistingNoise = null;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = null;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth) {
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
        this.compensateForExistingNoise = null;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight) {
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
        this.compensateForExistingNoise = null;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox) {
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
        this.compensateForExistingNoise = null;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor) {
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
        this.compensateForExistingNoise = null;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = null;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = null;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = null;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = null;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = null;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = null;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = null;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = null;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = null;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = null;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = null;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = null;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = null;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = null;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = null;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = null;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = null;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = null;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = null;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = null;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = null;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = null;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = null;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = null;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = null;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer, Long blendWithOriginalMaskingLayerMaskingMode) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Creates options for `CreateMatchGrainOptions` with positional values.
     */
    public CreateMatchGrainOptions(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer, Long blendWithOriginalMaskingLayerMaskingMode, Long blendWithOriginalMaskingLayerIfMaskSizeDiffers) {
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
        this.compensateForExistingNoise = compensateForExistingNoise;
        this.noiseSourceLayer = noiseSourceLayer;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
        this.samplingIntensityIntensity1 = samplingIntensityIntensity1;
        this.samplingIntensityIntensity10 = samplingIntensityIntensity10;
        this.samplingIntensityIntensity2 = samplingIntensityIntensity2;
        this.samplingIntensityIntensity3 = samplingIntensityIntensity3;
        this.samplingIntensityIntensity4 = samplingIntensityIntensity4;
        this.samplingIntensityIntensity5 = samplingIntensityIntensity5;
        this.samplingIntensityIntensity6 = samplingIntensityIntensity6;
        this.samplingIntensityIntensity7 = samplingIntensityIntensity7;
        this.samplingIntensityIntensity8 = samplingIntensityIntensity8;
        this.samplingIntensityIntensity9 = samplingIntensityIntensity9;
        this.samplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1;
        this.samplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10;
        this.samplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2;
        this.samplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3;
        this.samplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4;
        this.samplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5;
        this.samplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6;
        this.samplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7;
        this.samplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8;
        this.samplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9;
        this.samplingNumberOfSamples = samplingNumberOfSamples;
        this.samplingSampleBoxColor = samplingSampleBoxColor;
        this.samplingSampleSize = samplingSampleSize;
        this.samplingSamplingProcess = samplingSamplingProcess;
        this.samplingSourceFrame = samplingSourceFrame;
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
     * Builder for {@link CreateMatchGrainOptions}.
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
        private Double compensateForExistingNoise;
        private Integer noiseSourceLayer;
        private Color4 previewRegionBoxColor;
        private Vector2 previewRegionCenter;
        private Double previewRegionHeight;
        private Boolean previewRegionShowBox;
        private Double previewRegionWidth;
        private Double samplingIntensityIntensity1;
        private Double samplingIntensityIntensity10;
        private Double samplingIntensityIntensity2;
        private Double samplingIntensityIntensity3;
        private Double samplingIntensityIntensity4;
        private Double samplingIntensityIntensity5;
        private Double samplingIntensityIntensity6;
        private Double samplingIntensityIntensity7;
        private Double samplingIntensityIntensity8;
        private Double samplingIntensityIntensity9;
        private Vector2 samplingNoiseSamplePointsPoint1;
        private Vector2 samplingNoiseSamplePointsPoint10;
        private Vector2 samplingNoiseSamplePointsPoint2;
        private Vector2 samplingNoiseSamplePointsPoint3;
        private Vector2 samplingNoiseSamplePointsPoint4;
        private Vector2 samplingNoiseSamplePointsPoint5;
        private Vector2 samplingNoiseSamplePointsPoint6;
        private Vector2 samplingNoiseSamplePointsPoint7;
        private Vector2 samplingNoiseSamplePointsPoint8;
        private Vector2 samplingNoiseSamplePointsPoint9;
        private Double samplingNumberOfSamples;
        private Color4 samplingSampleBoxColor;
        private Double samplingSampleSize;
        private Long samplingSamplingProcess;
        private Double samplingSourceFrame;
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
         * Compensate for Existing Noise [range 0..100].
         */
        public Builder compensateForExistingNoise(Double value) {
            this.compensateForExistingNoise = value;
            return this;
        }

        /**
         * Noise Source Layer.
         */
        public Builder noiseSourceLayer(Integer value) {
            this.noiseSourceLayer = value;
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
         * 1 [range 0..10].
         */
        public Builder samplingIntensityIntensity1(Double value) {
            this.samplingIntensityIntensity1 = value;
            return this;
        }

        /**
         * 10 [range 0..10].
         */
        public Builder samplingIntensityIntensity10(Double value) {
            this.samplingIntensityIntensity10 = value;
            return this;
        }

        /**
         * 2 [range 0..10].
         */
        public Builder samplingIntensityIntensity2(Double value) {
            this.samplingIntensityIntensity2 = value;
            return this;
        }

        /**
         * 3 [range 0..10].
         */
        public Builder samplingIntensityIntensity3(Double value) {
            this.samplingIntensityIntensity3 = value;
            return this;
        }

        /**
         * 4 [range 0..10].
         */
        public Builder samplingIntensityIntensity4(Double value) {
            this.samplingIntensityIntensity4 = value;
            return this;
        }

        /**
         * 5 [range 0..10].
         */
        public Builder samplingIntensityIntensity5(Double value) {
            this.samplingIntensityIntensity5 = value;
            return this;
        }

        /**
         * 6 [range 0..10].
         */
        public Builder samplingIntensityIntensity6(Double value) {
            this.samplingIntensityIntensity6 = value;
            return this;
        }

        /**
         * 7 [range 0..10].
         */
        public Builder samplingIntensityIntensity7(Double value) {
            this.samplingIntensityIntensity7 = value;
            return this;
        }

        /**
         * 8 [range 0..10].
         */
        public Builder samplingIntensityIntensity8(Double value) {
            this.samplingIntensityIntensity8 = value;
            return this;
        }

        /**
         * 9 [range 0..10].
         */
        public Builder samplingIntensityIntensity9(Double value) {
            this.samplingIntensityIntensity9 = value;
            return this;
        }

        /**
         * 1.
         */
        public Builder samplingNoiseSamplePointsPoint1(Vector2 value) {
            this.samplingNoiseSamplePointsPoint1 = value;
            return this;
        }

        /**
         * 10.
         */
        public Builder samplingNoiseSamplePointsPoint10(Vector2 value) {
            this.samplingNoiseSamplePointsPoint10 = value;
            return this;
        }

        /**
         * 2.
         */
        public Builder samplingNoiseSamplePointsPoint2(Vector2 value) {
            this.samplingNoiseSamplePointsPoint2 = value;
            return this;
        }

        /**
         * 3.
         */
        public Builder samplingNoiseSamplePointsPoint3(Vector2 value) {
            this.samplingNoiseSamplePointsPoint3 = value;
            return this;
        }

        /**
         * 4.
         */
        public Builder samplingNoiseSamplePointsPoint4(Vector2 value) {
            this.samplingNoiseSamplePointsPoint4 = value;
            return this;
        }

        /**
         * 5.
         */
        public Builder samplingNoiseSamplePointsPoint5(Vector2 value) {
            this.samplingNoiseSamplePointsPoint5 = value;
            return this;
        }

        /**
         * 6.
         */
        public Builder samplingNoiseSamplePointsPoint6(Vector2 value) {
            this.samplingNoiseSamplePointsPoint6 = value;
            return this;
        }

        /**
         * 7.
         */
        public Builder samplingNoiseSamplePointsPoint7(Vector2 value) {
            this.samplingNoiseSamplePointsPoint7 = value;
            return this;
        }

        /**
         * 8.
         */
        public Builder samplingNoiseSamplePointsPoint8(Vector2 value) {
            this.samplingNoiseSamplePointsPoint8 = value;
            return this;
        }

        /**
         * 9.
         */
        public Builder samplingNoiseSamplePointsPoint9(Vector2 value) {
            this.samplingNoiseSamplePointsPoint9 = value;
            return this;
        }

        /**
         * Number of Samples [range 1..500].
         */
        public Builder samplingNumberOfSamples(Double value) {
            this.samplingNumberOfSamples = value;
            return this;
        }

        /**
         * Sample Box Color.
         */
        public Builder samplingSampleBoxColor(Color4 value) {
            this.samplingSampleBoxColor = value;
            return this;
        }

        /**
         * Sample Size [range 3..64].
         */
        public Builder samplingSampleSize(Double value) {
            this.samplingSampleSize = value;
            return this;
        }

        /**
         * Sampling Process (0: Automatic, 1: Manual).
         */
        public Builder samplingSamplingProcess(Long value) {
            this.samplingSamplingProcess = value;
            return this;
        }

        /**
         * Source Frame [range -1..100000].
         */
        public Builder samplingSourceFrame(Double value) {
            this.samplingSourceFrame = value;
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
         * Viewing Mode (0: Preview, 1: Noise Samples, 2: Compensation Samples, 3: Blending Matte, 4: Final Output).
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
        public CreateMatchGrainOptions build() {
            return new CreateMatchGrainOptions(this);
        }
    }
}
