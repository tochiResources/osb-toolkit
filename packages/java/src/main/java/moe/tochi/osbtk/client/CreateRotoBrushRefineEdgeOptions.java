package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Roto Brush & Refine Edge` Matte effect.
 */
public final class CreateRotoBrushRefineEdgeOptions {
    /**
     * Quality (0: Standard, 1: Best).
     */
    public final Long quality;
    /**
     * Contrast [range 0..100].
     */
    public final Double refineEdgeMatteContrast;
    /**
     * Decontaminate Edge Colors.
     */
    public final Boolean refineEdgeMatteDecontaminateEdgeColors;
    /**
     * Decontamination Amount [range 0..100].
     */
    public final Double refineEdgeMatteDecontaminationDecontaminationAmount;
    /**
     * Extend Where Smoothed.
     */
    public final Boolean refineEdgeMatteDecontaminationExtendWhereSmoothed;
    /**
     * Increase Decontamination Radius [range 0..100].
     */
    public final Double refineEdgeMatteDecontaminationIncreaseDecontaminationRadius;
    /**
     * View Decontamination Map.
     */
    public final Boolean refineEdgeMatteDecontaminationViewDecontaminationMap;
    /**
     * Feather [range 0..100].
     */
    public final Double refineEdgeMatteFeather;
    /**
     * Higher Quality.
     */
    public final Boolean refineEdgeMatteMotionBlurHigherQuality;
    /**
     * Samples [range 1..64].
     */
    public final Double refineEdgeMatteMotionBlurMotionBlurSamples;
    /**
     * Shutter Angle [range 0..720].
     */
    public final Double refineEdgeMatteMotionBlurShutterAngle;
    /**
     * Reduce Chatter [range 0..100].
     */
    public final Double refineEdgeMatteReduceChatter;
    /**
     * Shift Edge [range -100..100].
     */
    public final Double refineEdgeMatteShiftEdge;
    /**
     * Smooth [range 0..100].
     */
    public final Double refineEdgeMatteSmooth;
    /**
     * Use Motion Blur.
     */
    public final Boolean refineEdgeMatteUseMotionBlur;
    /**
     * Contrast [range 0..100].
     */
    public final Double rotoBrushMatteContrast;
    /**
     * Feather [range 0..100].
     */
    public final Double rotoBrushMatteFeather;
    /**
     * Show Object [range 0..32].
     */
    public final Double rotoBrushMatteObject;
    /**
     * Reduce Chatter [range 0..100].
     */
    public final Double rotoBrushMatteReduceChatter;
    /**
     * Shift Edge [range -100..100].
     */
    public final Double rotoBrushMatteShiftEdge;
    /**
     * Motion Damping [range 0..100].
     */
    public final Double rotoBrushPropagationMotionDamping;
    /**
     * Motion Threshold [range 0..100].
     */
    public final Double rotoBrushPropagationMotionThreshold;
    /**
     * Search Radius [range 0..100].
     */
    public final Double rotoBrushPropagationSearchRadius;
    /**
     * View Search Region.
     */
    public final Boolean rotoBrushPropagationViewSearchRegion;
    /**
     * Version (0: 1.0, 1: 2.0, 2: 3.0).
     */
    public final Long version;

    private CreateRotoBrushRefineEdgeOptions(Builder builder) {
        this.quality = builder.quality;
        this.refineEdgeMatteContrast = builder.refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = builder.refineEdgeMatteDecontaminateEdgeColors;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = builder.refineEdgeMatteDecontaminationDecontaminationAmount;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = builder.refineEdgeMatteDecontaminationExtendWhereSmoothed;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = builder.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = builder.refineEdgeMatteDecontaminationViewDecontaminationMap;
        this.refineEdgeMatteFeather = builder.refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = builder.refineEdgeMatteMotionBlurHigherQuality;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = builder.refineEdgeMatteMotionBlurMotionBlurSamples;
        this.refineEdgeMatteMotionBlurShutterAngle = builder.refineEdgeMatteMotionBlurShutterAngle;
        this.refineEdgeMatteReduceChatter = builder.refineEdgeMatteReduceChatter;
        this.refineEdgeMatteShiftEdge = builder.refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = builder.refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = builder.refineEdgeMatteUseMotionBlur;
        this.rotoBrushMatteContrast = builder.rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = builder.rotoBrushMatteFeather;
        this.rotoBrushMatteObject = builder.rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = builder.rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = builder.rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = builder.rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = builder.rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = builder.rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = builder.rotoBrushPropagationViewSearchRegion;
        this.version = builder.version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions() {
        this.quality = null;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = null;
        this.rotoBrushMatteFeather = null;
        this.rotoBrushMatteObject = null;
        this.rotoBrushMatteReduceChatter = null;
        this.rotoBrushMatteShiftEdge = null;
        this.rotoBrushPropagationMotionDamping = null;
        this.rotoBrushPropagationMotionThreshold = null;
        this.rotoBrushPropagationSearchRadius = null;
        this.rotoBrushPropagationViewSearchRegion = null;
        this.version = null;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version) {
        this.quality = null;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = null;
        this.rotoBrushMatteFeather = null;
        this.rotoBrushMatteObject = null;
        this.rotoBrushMatteReduceChatter = null;
        this.rotoBrushMatteShiftEdge = null;
        this.rotoBrushPropagationMotionDamping = null;
        this.rotoBrushPropagationMotionThreshold = null;
        this.rotoBrushPropagationSearchRadius = null;
        this.rotoBrushPropagationViewSearchRegion = null;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = null;
        this.rotoBrushMatteFeather = null;
        this.rotoBrushMatteObject = null;
        this.rotoBrushMatteReduceChatter = null;
        this.rotoBrushMatteShiftEdge = null;
        this.rotoBrushPropagationMotionDamping = null;
        this.rotoBrushPropagationMotionThreshold = null;
        this.rotoBrushPropagationSearchRadius = null;
        this.rotoBrushPropagationViewSearchRegion = null;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = null;
        this.rotoBrushMatteFeather = null;
        this.rotoBrushMatteObject = null;
        this.rotoBrushMatteReduceChatter = null;
        this.rotoBrushMatteShiftEdge = null;
        this.rotoBrushPropagationMotionDamping = null;
        this.rotoBrushPropagationMotionThreshold = null;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = null;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = null;
        this.rotoBrushMatteFeather = null;
        this.rotoBrushMatteObject = null;
        this.rotoBrushMatteReduceChatter = null;
        this.rotoBrushMatteShiftEdge = null;
        this.rotoBrushPropagationMotionDamping = null;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = null;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = null;
        this.rotoBrushMatteFeather = null;
        this.rotoBrushMatteObject = null;
        this.rotoBrushMatteReduceChatter = null;
        this.rotoBrushMatteShiftEdge = null;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = null;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = null;
        this.rotoBrushMatteFeather = null;
        this.rotoBrushMatteObject = null;
        this.rotoBrushMatteReduceChatter = null;
        this.rotoBrushMatteShiftEdge = null;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = null;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = null;
        this.rotoBrushMatteReduceChatter = null;
        this.rotoBrushMatteShiftEdge = null;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = null;
        this.rotoBrushMatteReduceChatter = null;
        this.rotoBrushMatteShiftEdge = null;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = null;
        this.rotoBrushMatteReduceChatter = null;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = null;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = null;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = null;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather) {
        this.quality = quality;
        this.refineEdgeMatteContrast = null;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = null;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = null;
        this.refineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge, Double refineEdgeMatteReduceChatter) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = refineEdgeMatteReduceChatter;
        this.refineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = null;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge, Double refineEdgeMatteReduceChatter, Boolean refineEdgeMatteUseMotionBlur) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = null;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = refineEdgeMatteReduceChatter;
        this.refineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = refineEdgeMatteUseMotionBlur;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge, Double refineEdgeMatteReduceChatter, Boolean refineEdgeMatteUseMotionBlur, Double refineEdgeMatteMotionBlurMotionBlurSamples) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = refineEdgeMatteMotionBlurMotionBlurSamples;
        this.refineEdgeMatteMotionBlurShutterAngle = null;
        this.refineEdgeMatteReduceChatter = refineEdgeMatteReduceChatter;
        this.refineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = refineEdgeMatteUseMotionBlur;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge, Double refineEdgeMatteReduceChatter, Boolean refineEdgeMatteUseMotionBlur, Double refineEdgeMatteMotionBlurMotionBlurSamples, Double refineEdgeMatteMotionBlurShutterAngle) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = null;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = refineEdgeMatteMotionBlurMotionBlurSamples;
        this.refineEdgeMatteMotionBlurShutterAngle = refineEdgeMatteMotionBlurShutterAngle;
        this.refineEdgeMatteReduceChatter = refineEdgeMatteReduceChatter;
        this.refineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = refineEdgeMatteUseMotionBlur;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge, Double refineEdgeMatteReduceChatter, Boolean refineEdgeMatteUseMotionBlur, Double refineEdgeMatteMotionBlurMotionBlurSamples, Double refineEdgeMatteMotionBlurShutterAngle, Boolean refineEdgeMatteMotionBlurHigherQuality) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = null;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = refineEdgeMatteMotionBlurHigherQuality;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = refineEdgeMatteMotionBlurMotionBlurSamples;
        this.refineEdgeMatteMotionBlurShutterAngle = refineEdgeMatteMotionBlurShutterAngle;
        this.refineEdgeMatteReduceChatter = refineEdgeMatteReduceChatter;
        this.refineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = refineEdgeMatteUseMotionBlur;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge, Double refineEdgeMatteReduceChatter, Boolean refineEdgeMatteUseMotionBlur, Double refineEdgeMatteMotionBlurMotionBlurSamples, Double refineEdgeMatteMotionBlurShutterAngle, Boolean refineEdgeMatteMotionBlurHigherQuality, Boolean refineEdgeMatteDecontaminateEdgeColors) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = refineEdgeMatteDecontaminateEdgeColors;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = null;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = refineEdgeMatteMotionBlurHigherQuality;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = refineEdgeMatteMotionBlurMotionBlurSamples;
        this.refineEdgeMatteMotionBlurShutterAngle = refineEdgeMatteMotionBlurShutterAngle;
        this.refineEdgeMatteReduceChatter = refineEdgeMatteReduceChatter;
        this.refineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = refineEdgeMatteUseMotionBlur;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge, Double refineEdgeMatteReduceChatter, Boolean refineEdgeMatteUseMotionBlur, Double refineEdgeMatteMotionBlurMotionBlurSamples, Double refineEdgeMatteMotionBlurShutterAngle, Boolean refineEdgeMatteMotionBlurHigherQuality, Boolean refineEdgeMatteDecontaminateEdgeColors, Double refineEdgeMatteDecontaminationDecontaminationAmount) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = refineEdgeMatteDecontaminateEdgeColors;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = refineEdgeMatteDecontaminationDecontaminationAmount;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = null;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = refineEdgeMatteMotionBlurHigherQuality;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = refineEdgeMatteMotionBlurMotionBlurSamples;
        this.refineEdgeMatteMotionBlurShutterAngle = refineEdgeMatteMotionBlurShutterAngle;
        this.refineEdgeMatteReduceChatter = refineEdgeMatteReduceChatter;
        this.refineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = refineEdgeMatteUseMotionBlur;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge, Double refineEdgeMatteReduceChatter, Boolean refineEdgeMatteUseMotionBlur, Double refineEdgeMatteMotionBlurMotionBlurSamples, Double refineEdgeMatteMotionBlurShutterAngle, Boolean refineEdgeMatteMotionBlurHigherQuality, Boolean refineEdgeMatteDecontaminateEdgeColors, Double refineEdgeMatteDecontaminationDecontaminationAmount, Boolean refineEdgeMatteDecontaminationExtendWhereSmoothed) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = refineEdgeMatteDecontaminateEdgeColors;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = refineEdgeMatteDecontaminationDecontaminationAmount;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = refineEdgeMatteDecontaminationExtendWhereSmoothed;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = null;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = refineEdgeMatteMotionBlurHigherQuality;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = refineEdgeMatteMotionBlurMotionBlurSamples;
        this.refineEdgeMatteMotionBlurShutterAngle = refineEdgeMatteMotionBlurShutterAngle;
        this.refineEdgeMatteReduceChatter = refineEdgeMatteReduceChatter;
        this.refineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = refineEdgeMatteUseMotionBlur;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge, Double refineEdgeMatteReduceChatter, Boolean refineEdgeMatteUseMotionBlur, Double refineEdgeMatteMotionBlurMotionBlurSamples, Double refineEdgeMatteMotionBlurShutterAngle, Boolean refineEdgeMatteMotionBlurHigherQuality, Boolean refineEdgeMatteDecontaminateEdgeColors, Double refineEdgeMatteDecontaminationDecontaminationAmount, Boolean refineEdgeMatteDecontaminationExtendWhereSmoothed, Double refineEdgeMatteDecontaminationIncreaseDecontaminationRadius) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = refineEdgeMatteDecontaminateEdgeColors;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = refineEdgeMatteDecontaminationDecontaminationAmount;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = refineEdgeMatteDecontaminationExtendWhereSmoothed;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = refineEdgeMatteDecontaminationIncreaseDecontaminationRadius;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = null;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = refineEdgeMatteMotionBlurHigherQuality;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = refineEdgeMatteMotionBlurMotionBlurSamples;
        this.refineEdgeMatteMotionBlurShutterAngle = refineEdgeMatteMotionBlurShutterAngle;
        this.refineEdgeMatteReduceChatter = refineEdgeMatteReduceChatter;
        this.refineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = refineEdgeMatteUseMotionBlur;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
    }

    /**
     * Creates options for `CreateRotoBrushRefineEdgeOptions` with positional values.
     */
    public CreateRotoBrushRefineEdgeOptions(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge, Double refineEdgeMatteReduceChatter, Boolean refineEdgeMatteUseMotionBlur, Double refineEdgeMatteMotionBlurMotionBlurSamples, Double refineEdgeMatteMotionBlurShutterAngle, Boolean refineEdgeMatteMotionBlurHigherQuality, Boolean refineEdgeMatteDecontaminateEdgeColors, Double refineEdgeMatteDecontaminationDecontaminationAmount, Boolean refineEdgeMatteDecontaminationExtendWhereSmoothed, Double refineEdgeMatteDecontaminationIncreaseDecontaminationRadius, Boolean refineEdgeMatteDecontaminationViewDecontaminationMap) {
        this.quality = quality;
        this.refineEdgeMatteContrast = refineEdgeMatteContrast;
        this.refineEdgeMatteDecontaminateEdgeColors = refineEdgeMatteDecontaminateEdgeColors;
        this.refineEdgeMatteDecontaminationDecontaminationAmount = refineEdgeMatteDecontaminationDecontaminationAmount;
        this.refineEdgeMatteDecontaminationExtendWhereSmoothed = refineEdgeMatteDecontaminationExtendWhereSmoothed;
        this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = refineEdgeMatteDecontaminationIncreaseDecontaminationRadius;
        this.refineEdgeMatteDecontaminationViewDecontaminationMap = refineEdgeMatteDecontaminationViewDecontaminationMap;
        this.refineEdgeMatteFeather = refineEdgeMatteFeather;
        this.refineEdgeMatteMotionBlurHigherQuality = refineEdgeMatteMotionBlurHigherQuality;
        this.refineEdgeMatteMotionBlurMotionBlurSamples = refineEdgeMatteMotionBlurMotionBlurSamples;
        this.refineEdgeMatteMotionBlurShutterAngle = refineEdgeMatteMotionBlurShutterAngle;
        this.refineEdgeMatteReduceChatter = refineEdgeMatteReduceChatter;
        this.refineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge;
        this.refineEdgeMatteSmooth = refineEdgeMatteSmooth;
        this.refineEdgeMatteUseMotionBlur = refineEdgeMatteUseMotionBlur;
        this.rotoBrushMatteContrast = rotoBrushMatteContrast;
        this.rotoBrushMatteFeather = rotoBrushMatteFeather;
        this.rotoBrushMatteObject = rotoBrushMatteObject;
        this.rotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter;
        this.rotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge;
        this.rotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping;
        this.rotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold;
        this.rotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius;
        this.rotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion;
        this.version = version;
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
     * Builder for {@link CreateRotoBrushRefineEdgeOptions}.
     */
    public static final class Builder {
        private Long quality;
        private Double refineEdgeMatteContrast;
        private Boolean refineEdgeMatteDecontaminateEdgeColors;
        private Double refineEdgeMatteDecontaminationDecontaminationAmount;
        private Boolean refineEdgeMatteDecontaminationExtendWhereSmoothed;
        private Double refineEdgeMatteDecontaminationIncreaseDecontaminationRadius;
        private Boolean refineEdgeMatteDecontaminationViewDecontaminationMap;
        private Double refineEdgeMatteFeather;
        private Boolean refineEdgeMatteMotionBlurHigherQuality;
        private Double refineEdgeMatteMotionBlurMotionBlurSamples;
        private Double refineEdgeMatteMotionBlurShutterAngle;
        private Double refineEdgeMatteReduceChatter;
        private Double refineEdgeMatteShiftEdge;
        private Double refineEdgeMatteSmooth;
        private Boolean refineEdgeMatteUseMotionBlur;
        private Double rotoBrushMatteContrast;
        private Double rotoBrushMatteFeather;
        private Double rotoBrushMatteObject;
        private Double rotoBrushMatteReduceChatter;
        private Double rotoBrushMatteShiftEdge;
        private Double rotoBrushPropagationMotionDamping;
        private Double rotoBrushPropagationMotionThreshold;
        private Double rotoBrushPropagationSearchRadius;
        private Boolean rotoBrushPropagationViewSearchRegion;
        private Long version;

        /**
         * Quality (0: Standard, 1: Best).
         */
        public Builder quality(Long value) {
            this.quality = value;
            return this;
        }

        /**
         * Contrast [range 0..100].
         */
        public Builder refineEdgeMatteContrast(Double value) {
            this.refineEdgeMatteContrast = value;
            return this;
        }

        /**
         * Decontaminate Edge Colors.
         */
        public Builder refineEdgeMatteDecontaminateEdgeColors(Boolean value) {
            this.refineEdgeMatteDecontaminateEdgeColors = value;
            return this;
        }

        /**
         * Decontamination Amount [range 0..100].
         */
        public Builder refineEdgeMatteDecontaminationDecontaminationAmount(Double value) {
            this.refineEdgeMatteDecontaminationDecontaminationAmount = value;
            return this;
        }

        /**
         * Extend Where Smoothed.
         */
        public Builder refineEdgeMatteDecontaminationExtendWhereSmoothed(Boolean value) {
            this.refineEdgeMatteDecontaminationExtendWhereSmoothed = value;
            return this;
        }

        /**
         * Increase Decontamination Radius [range 0..100].
         */
        public Builder refineEdgeMatteDecontaminationIncreaseDecontaminationRadius(Double value) {
            this.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius = value;
            return this;
        }

        /**
         * View Decontamination Map.
         */
        public Builder refineEdgeMatteDecontaminationViewDecontaminationMap(Boolean value) {
            this.refineEdgeMatteDecontaminationViewDecontaminationMap = value;
            return this;
        }

        /**
         * Feather [range 0..100].
         */
        public Builder refineEdgeMatteFeather(Double value) {
            this.refineEdgeMatteFeather = value;
            return this;
        }

        /**
         * Higher Quality.
         */
        public Builder refineEdgeMatteMotionBlurHigherQuality(Boolean value) {
            this.refineEdgeMatteMotionBlurHigherQuality = value;
            return this;
        }

        /**
         * Samples [range 1..64].
         */
        public Builder refineEdgeMatteMotionBlurMotionBlurSamples(Double value) {
            this.refineEdgeMatteMotionBlurMotionBlurSamples = value;
            return this;
        }

        /**
         * Shutter Angle [range 0..720].
         */
        public Builder refineEdgeMatteMotionBlurShutterAngle(Double value) {
            this.refineEdgeMatteMotionBlurShutterAngle = value;
            return this;
        }

        /**
         * Reduce Chatter [range 0..100].
         */
        public Builder refineEdgeMatteReduceChatter(Double value) {
            this.refineEdgeMatteReduceChatter = value;
            return this;
        }

        /**
         * Shift Edge [range -100..100].
         */
        public Builder refineEdgeMatteShiftEdge(Double value) {
            this.refineEdgeMatteShiftEdge = value;
            return this;
        }

        /**
         * Smooth [range 0..100].
         */
        public Builder refineEdgeMatteSmooth(Double value) {
            this.refineEdgeMatteSmooth = value;
            return this;
        }

        /**
         * Use Motion Blur.
         */
        public Builder refineEdgeMatteUseMotionBlur(Boolean value) {
            this.refineEdgeMatteUseMotionBlur = value;
            return this;
        }

        /**
         * Contrast [range 0..100].
         */
        public Builder rotoBrushMatteContrast(Double value) {
            this.rotoBrushMatteContrast = value;
            return this;
        }

        /**
         * Feather [range 0..100].
         */
        public Builder rotoBrushMatteFeather(Double value) {
            this.rotoBrushMatteFeather = value;
            return this;
        }

        /**
         * Show Object [range 0..32].
         */
        public Builder rotoBrushMatteObject(Double value) {
            this.rotoBrushMatteObject = value;
            return this;
        }

        /**
         * Reduce Chatter [range 0..100].
         */
        public Builder rotoBrushMatteReduceChatter(Double value) {
            this.rotoBrushMatteReduceChatter = value;
            return this;
        }

        /**
         * Shift Edge [range -100..100].
         */
        public Builder rotoBrushMatteShiftEdge(Double value) {
            this.rotoBrushMatteShiftEdge = value;
            return this;
        }

        /**
         * Motion Damping [range 0..100].
         */
        public Builder rotoBrushPropagationMotionDamping(Double value) {
            this.rotoBrushPropagationMotionDamping = value;
            return this;
        }

        /**
         * Motion Threshold [range 0..100].
         */
        public Builder rotoBrushPropagationMotionThreshold(Double value) {
            this.rotoBrushPropagationMotionThreshold = value;
            return this;
        }

        /**
         * Search Radius [range 0..100].
         */
        public Builder rotoBrushPropagationSearchRadius(Double value) {
            this.rotoBrushPropagationSearchRadius = value;
            return this;
        }

        /**
         * View Search Region.
         */
        public Builder rotoBrushPropagationViewSearchRegion(Boolean value) {
            this.rotoBrushPropagationViewSearchRegion = value;
            return this;
        }

        /**
         * Version (0: 1.0, 1: 2.0, 2: 3.0).
         */
        public Builder version(Long value) {
            this.version = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRotoBrushRefineEdgeOptions build() {
            return new CreateRotoBrushRefineEdgeOptions(this);
        }
    }
}
