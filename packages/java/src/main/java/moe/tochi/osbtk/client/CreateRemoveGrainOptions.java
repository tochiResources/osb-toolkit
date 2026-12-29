package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Remove Grain` Noise & Grain effect.
 */
public final class CreateRemoveGrainOptions {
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
     * Chroma Suppression [range 0..10].
     */
    public final Double fineTuningChromaSuppression;
    /**
     * Clean Solid Areas [range 0..1].
     */
    public final Double fineTuningCleanSolidAreas;
    /**
     * Noise Size Bias [range -1..1].
     */
    public final Double fineTuningNoiseSizeBias;
    /**
     * Texture [range 0..1].
     */
    public final Double fineTuningTexture;
    /**
     * Blue Noise Reduction [range 0..100].
     */
    public final Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
    /**
     * Green Noise Reduction [range 0..100].
     */
    public final Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
    /**
     * Red Noise Reduction [range 0..100].
     */
    public final Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
    /**
     * Mode (0: Multichannel, 1: Single Channel).
     */
    public final Long noiseReductionSettingsMode;
    /**
     * Noise Reduction [range 0..100].
     */
    public final Double noiseReductionSettingsNoiseReduction;
    /**
     * Passes [range 1..8].
     */
    public final Double noiseReductionSettingsPasses;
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
     * Sample Size [range 3..256].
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
     * Amount [range 0..100].
     */
    public final Double temporalFilteringAmount;
    /**
     * Enabled.
     */
    public final Boolean temporalFilteringEnabled;
    /**
     * Motion Sensitivity [range 0..1].
     */
    public final Double temporalFilteringMotionSensitivity;
    /**
     * Amount [range 0..500].
     */
    public final Double unsharpMaskAmount;
    /**
     * Radius [range 0.1..100].
     */
    public final Double unsharpMaskRadius;
    /**
     * Threshold [range 0..255].
     */
    public final Double unsharpMaskThreshold;
    /**
     * Viewing Mode (0: Preview, 1: Noise Samples, 2: Blending Matte, 3: Final Output).
     */
    public final Long viewingMode;

    private CreateRemoveGrainOptions(Builder builder) {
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
        this.fineTuningChromaSuppression = builder.fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = builder.fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = builder.fineTuningNoiseSizeBias;
        this.fineTuningTexture = builder.fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = builder.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = builder.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = builder.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = builder.noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = builder.noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = builder.noiseReductionSettingsPasses;
        this.previewRegionBoxColor = builder.previewRegionBoxColor;
        this.previewRegionCenter = builder.previewRegionCenter;
        this.previewRegionHeight = builder.previewRegionHeight;
        this.previewRegionShowBox = builder.previewRegionShowBox;
        this.previewRegionWidth = builder.previewRegionWidth;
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
        this.temporalFilteringAmount = builder.temporalFilteringAmount;
        this.temporalFilteringEnabled = builder.temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = builder.temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = builder.unsharpMaskAmount;
        this.unsharpMaskRadius = builder.unsharpMaskRadius;
        this.unsharpMaskThreshold = builder.unsharpMaskThreshold;
        this.viewingMode = builder.viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions() {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = null;
        this.noiseReductionSettingsMode = null;
        this.noiseReductionSettingsNoiseReduction = null;
        this.noiseReductionSettingsPasses = null;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = null;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = null;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = null;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = null;
        this.noiseReductionSettingsMode = null;
        this.noiseReductionSettingsNoiseReduction = null;
        this.noiseReductionSettingsPasses = null;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = null;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = null;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = null;
        this.noiseReductionSettingsMode = null;
        this.noiseReductionSettingsNoiseReduction = null;
        this.noiseReductionSettingsPasses = null;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = null;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = null;
        this.noiseReductionSettingsMode = null;
        this.noiseReductionSettingsNoiseReduction = null;
        this.noiseReductionSettingsPasses = null;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = null;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = null;
        this.noiseReductionSettingsMode = null;
        this.noiseReductionSettingsNoiseReduction = null;
        this.noiseReductionSettingsPasses = null;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = null;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = null;
        this.noiseReductionSettingsMode = null;
        this.noiseReductionSettingsNoiseReduction = null;
        this.noiseReductionSettingsPasses = null;
        this.previewRegionBoxColor = null;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = null;
        this.noiseReductionSettingsMode = null;
        this.noiseReductionSettingsNoiseReduction = null;
        this.noiseReductionSettingsPasses = null;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = null;
        this.noiseReductionSettingsMode = null;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = null;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = null;
        this.noiseReductionSettingsMode = null;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = null;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = null;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction) {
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
        this.fineTuningChromaSuppression = null;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = null;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = null;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = null;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = null;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = null;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = null;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = null;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = null;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = null;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer, Long blendWithOriginalMaskingLayerMaskingMode) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
        this.viewingMode = viewingMode;
    }

    /**
     * Creates options for `CreateRemoveGrainOptions` with positional values.
     */
    public CreateRemoveGrainOptions(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer, Long blendWithOriginalMaskingLayerMaskingMode, Long blendWithOriginalMaskingLayerIfMaskSizeDiffers) {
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
        this.fineTuningChromaSuppression = fineTuningChromaSuppression;
        this.fineTuningCleanSolidAreas = fineTuningCleanSolidAreas;
        this.fineTuningNoiseSizeBias = fineTuningNoiseSizeBias;
        this.fineTuningTexture = fineTuningTexture;
        this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        this.noiseReductionSettingsMode = noiseReductionSettingsMode;
        this.noiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction;
        this.noiseReductionSettingsPasses = noiseReductionSettingsPasses;
        this.previewRegionBoxColor = previewRegionBoxColor;
        this.previewRegionCenter = previewRegionCenter;
        this.previewRegionHeight = previewRegionHeight;
        this.previewRegionShowBox = previewRegionShowBox;
        this.previewRegionWidth = previewRegionWidth;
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
        this.temporalFilteringAmount = temporalFilteringAmount;
        this.temporalFilteringEnabled = temporalFilteringEnabled;
        this.temporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity;
        this.unsharpMaskAmount = unsharpMaskAmount;
        this.unsharpMaskRadius = unsharpMaskRadius;
        this.unsharpMaskThreshold = unsharpMaskThreshold;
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
     * Builder for {@link CreateRemoveGrainOptions}.
     */
    public static final class Builder {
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
        private Double fineTuningChromaSuppression;
        private Double fineTuningCleanSolidAreas;
        private Double fineTuningNoiseSizeBias;
        private Double fineTuningTexture;
        private Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction;
        private Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction;
        private Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction;
        private Long noiseReductionSettingsMode;
        private Double noiseReductionSettingsNoiseReduction;
        private Double noiseReductionSettingsPasses;
        private Color4 previewRegionBoxColor;
        private Vector2 previewRegionCenter;
        private Double previewRegionHeight;
        private Boolean previewRegionShowBox;
        private Double previewRegionWidth;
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
        private Double temporalFilteringAmount;
        private Boolean temporalFilteringEnabled;
        private Double temporalFilteringMotionSensitivity;
        private Double unsharpMaskAmount;
        private Double unsharpMaskRadius;
        private Double unsharpMaskThreshold;
        private Long viewingMode;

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
         * Chroma Suppression [range 0..10].
         */
        public Builder fineTuningChromaSuppression(Double value) {
            this.fineTuningChromaSuppression = value;
            return this;
        }

        /**
         * Clean Solid Areas [range 0..1].
         */
        public Builder fineTuningCleanSolidAreas(Double value) {
            this.fineTuningCleanSolidAreas = value;
            return this;
        }

        /**
         * Noise Size Bias [range -1..1].
         */
        public Builder fineTuningNoiseSizeBias(Double value) {
            this.fineTuningNoiseSizeBias = value;
            return this;
        }

        /**
         * Texture [range 0..1].
         */
        public Builder fineTuningTexture(Double value) {
            this.fineTuningTexture = value;
            return this;
        }

        /**
         * Blue Noise Reduction [range 0..100].
         */
        public Builder noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction(Double value) {
            this.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = value;
            return this;
        }

        /**
         * Green Noise Reduction [range 0..100].
         */
        public Builder noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction(Double value) {
            this.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = value;
            return this;
        }

        /**
         * Red Noise Reduction [range 0..100].
         */
        public Builder noiseReductionSettingsChannelNoiseReductionRedNoiseReduction(Double value) {
            this.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction = value;
            return this;
        }

        /**
         * Mode (0: Multichannel, 1: Single Channel).
         */
        public Builder noiseReductionSettingsMode(Long value) {
            this.noiseReductionSettingsMode = value;
            return this;
        }

        /**
         * Noise Reduction [range 0..100].
         */
        public Builder noiseReductionSettingsNoiseReduction(Double value) {
            this.noiseReductionSettingsNoiseReduction = value;
            return this;
        }

        /**
         * Passes [range 1..8].
         */
        public Builder noiseReductionSettingsPasses(Double value) {
            this.noiseReductionSettingsPasses = value;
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
         * Sample Size [range 3..256].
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
         * Amount [range 0..100].
         */
        public Builder temporalFilteringAmount(Double value) {
            this.temporalFilteringAmount = value;
            return this;
        }

        /**
         * Enabled.
         */
        public Builder temporalFilteringEnabled(Boolean value) {
            this.temporalFilteringEnabled = value;
            return this;
        }

        /**
         * Motion Sensitivity [range 0..1].
         */
        public Builder temporalFilteringMotionSensitivity(Double value) {
            this.temporalFilteringMotionSensitivity = value;
            return this;
        }

        /**
         * Amount [range 0..500].
         */
        public Builder unsharpMaskAmount(Double value) {
            this.unsharpMaskAmount = value;
            return this;
        }

        /**
         * Radius [range 0.1..100].
         */
        public Builder unsharpMaskRadius(Double value) {
            this.unsharpMaskRadius = value;
            return this;
        }

        /**
         * Threshold [range 0..255].
         */
        public Builder unsharpMaskThreshold(Double value) {
            this.unsharpMaskThreshold = value;
            return this;
        }

        /**
         * Viewing Mode (0: Preview, 1: Noise Samples, 2: Blending Matte, 3: Final Output).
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
        public CreateRemoveGrainOptions build() {
            return new CreateRemoveGrainOptions(this);
        }
    }
}
