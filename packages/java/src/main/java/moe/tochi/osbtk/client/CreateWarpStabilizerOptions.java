package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Warp Stabilizer` Distort effect.
 */
public final class CreateWarpStabilizerOptions {
    /**
     * Auto-delete Points Across Time.
     */
    public final Boolean advancedAutoDeletePoints;
    /**
     * Crop Less <-> Smooth More [range 0..100].
     */
    public final Double advancedCropLessSmoothMore;
    /**
     * Detailed Analysis.
     */
    public final Boolean advancedDetailedAnalysis;
    /**
     * Bottom [range 0..1000].
     */
    public final Double advancedEdgeCroppingBottom;
    /**
     * Left [range 0..1000].
     */
    public final Double advancedEdgeCroppingLeft;
    /**
     * Right [range 0..1000].
     */
    public final Double advancedEdgeCroppingRight;
    /**
     * Top [range 0..1000].
     */
    public final Double advancedEdgeCroppingTop;
    /**
     * Fast Analysis.
     */
    public final Boolean advancedFastAnalysis;
    /**
     * Hide Warning Banner.
     */
    public final Boolean advancedHideWarningBanner;
    /**
     * Objective (0: Stabilize This Layer, 1: Stabilize Target Layer).
     */
    public final Long advancedObjective;
    /**
     * Rolling Shutter Ripple (0: Automatic Reduction, 1: Enhanced Reduction).
     */
    public final Long advancedRollingShutterRipple;
    /**
     * Show Track Points.
     */
    public final Boolean advancedShowTrackPoints;
    /**
     * Synthesis Edge Feather [range 0..100].
     */
    public final Double advancedSynthesizeEdgeFeather;
    /**
     * Synthesis Input Range (seconds) [range 0..10].
     */
    public final Double advancedSynthesizeInputRange;
    /**
     * Target Layer.
     */
    public final Integer advancedTargetLayer;
    /**
     * Track Point Size [range 0..1000].
     */
    public final Double advancedTrackPointSize;
    /**
     * Additional Scale [range 1..1000].
     */
    public final Double bordersAdditionalScale;
    /**
     * Action-safe Margin [range 0..45].
     */
    public final Double bordersAutoScaleActionSafeMargin;
    /**
     * Maximum Scale [range 100..1000].
     */
    public final Double bordersAutoScaleMaximumScale;
    /**
     * Framing (0: Stabilize Only, 1: Stabilize, Crop, 2: Stabilize, Crop, Auto-scale, 3: Stabilize, Synthesize Edges).
     */
    public final Long bordersFraming;
    /**
     * Method (0: Position, 1: Position, Scale, Rotation, 2: Perspective, 3: Subspace Warp).
     */
    public final Long stabilizationMethod;
    /**
     * Preserve Scale.
     */
    public final Boolean stabilizationPreserveScale;
    /**
     * Result (0: Smooth Motion, 1: No Motion).
     */
    public final Long stabilizationResult;
    /**
     * Smoothness [range 0..1000].
     */
    public final Double stabilizationSmoothness;

    private CreateWarpStabilizerOptions(Builder builder) {
        this.advancedAutoDeletePoints = builder.advancedAutoDeletePoints;
        this.advancedCropLessSmoothMore = builder.advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = builder.advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = builder.advancedEdgeCroppingBottom;
        this.advancedEdgeCroppingLeft = builder.advancedEdgeCroppingLeft;
        this.advancedEdgeCroppingRight = builder.advancedEdgeCroppingRight;
        this.advancedEdgeCroppingTop = builder.advancedEdgeCroppingTop;
        this.advancedFastAnalysis = builder.advancedFastAnalysis;
        this.advancedHideWarningBanner = builder.advancedHideWarningBanner;
        this.advancedObjective = builder.advancedObjective;
        this.advancedRollingShutterRipple = builder.advancedRollingShutterRipple;
        this.advancedShowTrackPoints = builder.advancedShowTrackPoints;
        this.advancedSynthesizeEdgeFeather = builder.advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = builder.advancedSynthesizeInputRange;
        this.advancedTargetLayer = builder.advancedTargetLayer;
        this.advancedTrackPointSize = builder.advancedTrackPointSize;
        this.bordersAdditionalScale = builder.bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = builder.bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = builder.bordersAutoScaleMaximumScale;
        this.bordersFraming = builder.bordersFraming;
        this.stabilizationMethod = builder.stabilizationMethod;
        this.stabilizationPreserveScale = builder.stabilizationPreserveScale;
        this.stabilizationResult = builder.stabilizationResult;
        this.stabilizationSmoothness = builder.stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions() {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = null;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = null;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = null;
        this.bordersAutoScaleActionSafeMargin = null;
        this.bordersAutoScaleMaximumScale = null;
        this.bordersFraming = null;
        this.stabilizationMethod = null;
        this.stabilizationPreserveScale = null;
        this.stabilizationResult = null;
        this.stabilizationSmoothness = null;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = null;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = null;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = null;
        this.bordersAutoScaleActionSafeMargin = null;
        this.bordersAutoScaleMaximumScale = null;
        this.bordersFraming = null;
        this.stabilizationMethod = null;
        this.stabilizationPreserveScale = null;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = null;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = null;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = null;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = null;
        this.bordersAutoScaleActionSafeMargin = null;
        this.bordersAutoScaleMaximumScale = null;
        this.bordersFraming = null;
        this.stabilizationMethod = null;
        this.stabilizationPreserveScale = null;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = null;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = null;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = null;
        this.bordersAutoScaleActionSafeMargin = null;
        this.bordersAutoScaleMaximumScale = null;
        this.bordersFraming = null;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = null;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = null;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = null;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = null;
        this.bordersAutoScaleActionSafeMargin = null;
        this.bordersAutoScaleMaximumScale = null;
        this.bordersFraming = null;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = null;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = null;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = null;
        this.bordersAutoScaleActionSafeMargin = null;
        this.bordersAutoScaleMaximumScale = null;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = null;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = null;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = null;
        this.bordersAutoScaleActionSafeMargin = null;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = null;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = null;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = null;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = null;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = null;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = null;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = null;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = null;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = null;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = null;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = null;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather, Double advancedEdgeCroppingLeft) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = advancedEdgeCroppingLeft;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = null;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather, Double advancedEdgeCroppingLeft, Double advancedEdgeCroppingTop) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = advancedEdgeCroppingLeft;
        this.advancedEdgeCroppingRight = null;
        this.advancedEdgeCroppingTop = advancedEdgeCroppingTop;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather, Double advancedEdgeCroppingLeft, Double advancedEdgeCroppingTop, Double advancedEdgeCroppingRight) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = null;
        this.advancedEdgeCroppingLeft = advancedEdgeCroppingLeft;
        this.advancedEdgeCroppingRight = advancedEdgeCroppingRight;
        this.advancedEdgeCroppingTop = advancedEdgeCroppingTop;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather, Double advancedEdgeCroppingLeft, Double advancedEdgeCroppingTop, Double advancedEdgeCroppingRight, Double advancedEdgeCroppingBottom) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = advancedEdgeCroppingBottom;
        this.advancedEdgeCroppingLeft = advancedEdgeCroppingLeft;
        this.advancedEdgeCroppingRight = advancedEdgeCroppingRight;
        this.advancedEdgeCroppingTop = advancedEdgeCroppingTop;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = null;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather, Double advancedEdgeCroppingLeft, Double advancedEdgeCroppingTop, Double advancedEdgeCroppingRight, Double advancedEdgeCroppingBottom, Long advancedObjective) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = advancedEdgeCroppingBottom;
        this.advancedEdgeCroppingLeft = advancedEdgeCroppingLeft;
        this.advancedEdgeCroppingRight = advancedEdgeCroppingRight;
        this.advancedEdgeCroppingTop = advancedEdgeCroppingTop;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = advancedObjective;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = null;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather, Double advancedEdgeCroppingLeft, Double advancedEdgeCroppingTop, Double advancedEdgeCroppingRight, Double advancedEdgeCroppingBottom, Long advancedObjective, Integer advancedTargetLayer) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = advancedEdgeCroppingBottom;
        this.advancedEdgeCroppingLeft = advancedEdgeCroppingLeft;
        this.advancedEdgeCroppingRight = advancedEdgeCroppingRight;
        this.advancedEdgeCroppingTop = advancedEdgeCroppingTop;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedObjective = advancedObjective;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = advancedTargetLayer;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather, Double advancedEdgeCroppingLeft, Double advancedEdgeCroppingTop, Double advancedEdgeCroppingRight, Double advancedEdgeCroppingBottom, Long advancedObjective, Integer advancedTargetLayer, Boolean advancedHideWarningBanner) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = advancedEdgeCroppingBottom;
        this.advancedEdgeCroppingLeft = advancedEdgeCroppingLeft;
        this.advancedEdgeCroppingRight = advancedEdgeCroppingRight;
        this.advancedEdgeCroppingTop = advancedEdgeCroppingTop;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = advancedHideWarningBanner;
        this.advancedObjective = advancedObjective;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = null;
        this.advancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = advancedTargetLayer;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather, Double advancedEdgeCroppingLeft, Double advancedEdgeCroppingTop, Double advancedEdgeCroppingRight, Double advancedEdgeCroppingBottom, Long advancedObjective, Integer advancedTargetLayer, Boolean advancedHideWarningBanner, Boolean advancedShowTrackPoints) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = advancedEdgeCroppingBottom;
        this.advancedEdgeCroppingLeft = advancedEdgeCroppingLeft;
        this.advancedEdgeCroppingRight = advancedEdgeCroppingRight;
        this.advancedEdgeCroppingTop = advancedEdgeCroppingTop;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = advancedHideWarningBanner;
        this.advancedObjective = advancedObjective;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = advancedShowTrackPoints;
        this.advancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = advancedTargetLayer;
        this.advancedTrackPointSize = null;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather, Double advancedEdgeCroppingLeft, Double advancedEdgeCroppingTop, Double advancedEdgeCroppingRight, Double advancedEdgeCroppingBottom, Long advancedObjective, Integer advancedTargetLayer, Boolean advancedHideWarningBanner, Boolean advancedShowTrackPoints, Double advancedTrackPointSize) {
        this.advancedAutoDeletePoints = null;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = advancedEdgeCroppingBottom;
        this.advancedEdgeCroppingLeft = advancedEdgeCroppingLeft;
        this.advancedEdgeCroppingRight = advancedEdgeCroppingRight;
        this.advancedEdgeCroppingTop = advancedEdgeCroppingTop;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = advancedHideWarningBanner;
        this.advancedObjective = advancedObjective;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = advancedShowTrackPoints;
        this.advancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = advancedTargetLayer;
        this.advancedTrackPointSize = advancedTrackPointSize;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
    }

    /**
     * Creates options for `CreateWarpStabilizerOptions` with positional values.
     */
    public CreateWarpStabilizerOptions(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather, Double advancedEdgeCroppingLeft, Double advancedEdgeCroppingTop, Double advancedEdgeCroppingRight, Double advancedEdgeCroppingBottom, Long advancedObjective, Integer advancedTargetLayer, Boolean advancedHideWarningBanner, Boolean advancedShowTrackPoints, Double advancedTrackPointSize, Boolean advancedAutoDeletePoints) {
        this.advancedAutoDeletePoints = advancedAutoDeletePoints;
        this.advancedCropLessSmoothMore = advancedCropLessSmoothMore;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedEdgeCroppingBottom = advancedEdgeCroppingBottom;
        this.advancedEdgeCroppingLeft = advancedEdgeCroppingLeft;
        this.advancedEdgeCroppingRight = advancedEdgeCroppingRight;
        this.advancedEdgeCroppingTop = advancedEdgeCroppingTop;
        this.advancedFastAnalysis = advancedFastAnalysis;
        this.advancedHideWarningBanner = advancedHideWarningBanner;
        this.advancedObjective = advancedObjective;
        this.advancedRollingShutterRipple = advancedRollingShutterRipple;
        this.advancedShowTrackPoints = advancedShowTrackPoints;
        this.advancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather;
        this.advancedSynthesizeInputRange = advancedSynthesizeInputRange;
        this.advancedTargetLayer = advancedTargetLayer;
        this.advancedTrackPointSize = advancedTrackPointSize;
        this.bordersAdditionalScale = bordersAdditionalScale;
        this.bordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin;
        this.bordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale;
        this.bordersFraming = bordersFraming;
        this.stabilizationMethod = stabilizationMethod;
        this.stabilizationPreserveScale = stabilizationPreserveScale;
        this.stabilizationResult = stabilizationResult;
        this.stabilizationSmoothness = stabilizationSmoothness;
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
     * Builder for {@link CreateWarpStabilizerOptions}.
     */
    public static final class Builder {
        private Boolean advancedAutoDeletePoints;
        private Double advancedCropLessSmoothMore;
        private Boolean advancedDetailedAnalysis;
        private Double advancedEdgeCroppingBottom;
        private Double advancedEdgeCroppingLeft;
        private Double advancedEdgeCroppingRight;
        private Double advancedEdgeCroppingTop;
        private Boolean advancedFastAnalysis;
        private Boolean advancedHideWarningBanner;
        private Long advancedObjective;
        private Long advancedRollingShutterRipple;
        private Boolean advancedShowTrackPoints;
        private Double advancedSynthesizeEdgeFeather;
        private Double advancedSynthesizeInputRange;
        private Integer advancedTargetLayer;
        private Double advancedTrackPointSize;
        private Double bordersAdditionalScale;
        private Double bordersAutoScaleActionSafeMargin;
        private Double bordersAutoScaleMaximumScale;
        private Long bordersFraming;
        private Long stabilizationMethod;
        private Boolean stabilizationPreserveScale;
        private Long stabilizationResult;
        private Double stabilizationSmoothness;

        /**
         * Auto-delete Points Across Time.
         */
        public Builder advancedAutoDeletePoints(Boolean value) {
            this.advancedAutoDeletePoints = value;
            return this;
        }

        /**
         * Crop Less <-> Smooth More [range 0..100].
         */
        public Builder advancedCropLessSmoothMore(Double value) {
            this.advancedCropLessSmoothMore = value;
            return this;
        }

        /**
         * Detailed Analysis.
         */
        public Builder advancedDetailedAnalysis(Boolean value) {
            this.advancedDetailedAnalysis = value;
            return this;
        }

        /**
         * Bottom [range 0..1000].
         */
        public Builder advancedEdgeCroppingBottom(Double value) {
            this.advancedEdgeCroppingBottom = value;
            return this;
        }

        /**
         * Left [range 0..1000].
         */
        public Builder advancedEdgeCroppingLeft(Double value) {
            this.advancedEdgeCroppingLeft = value;
            return this;
        }

        /**
         * Right [range 0..1000].
         */
        public Builder advancedEdgeCroppingRight(Double value) {
            this.advancedEdgeCroppingRight = value;
            return this;
        }

        /**
         * Top [range 0..1000].
         */
        public Builder advancedEdgeCroppingTop(Double value) {
            this.advancedEdgeCroppingTop = value;
            return this;
        }

        /**
         * Fast Analysis.
         */
        public Builder advancedFastAnalysis(Boolean value) {
            this.advancedFastAnalysis = value;
            return this;
        }

        /**
         * Hide Warning Banner.
         */
        public Builder advancedHideWarningBanner(Boolean value) {
            this.advancedHideWarningBanner = value;
            return this;
        }

        /**
         * Objective (0: Stabilize This Layer, 1: Stabilize Target Layer).
         */
        public Builder advancedObjective(Long value) {
            this.advancedObjective = value;
            return this;
        }

        /**
         * Rolling Shutter Ripple (0: Automatic Reduction, 1: Enhanced Reduction).
         */
        public Builder advancedRollingShutterRipple(Long value) {
            this.advancedRollingShutterRipple = value;
            return this;
        }

        /**
         * Show Track Points.
         */
        public Builder advancedShowTrackPoints(Boolean value) {
            this.advancedShowTrackPoints = value;
            return this;
        }

        /**
         * Synthesis Edge Feather [range 0..100].
         */
        public Builder advancedSynthesizeEdgeFeather(Double value) {
            this.advancedSynthesizeEdgeFeather = value;
            return this;
        }

        /**
         * Synthesis Input Range (seconds) [range 0..10].
         */
        public Builder advancedSynthesizeInputRange(Double value) {
            this.advancedSynthesizeInputRange = value;
            return this;
        }

        /**
         * Target Layer.
         */
        public Builder advancedTargetLayer(Integer value) {
            this.advancedTargetLayer = value;
            return this;
        }

        /**
         * Track Point Size [range 0..1000].
         */
        public Builder advancedTrackPointSize(Double value) {
            this.advancedTrackPointSize = value;
            return this;
        }

        /**
         * Additional Scale [range 1..1000].
         */
        public Builder bordersAdditionalScale(Double value) {
            this.bordersAdditionalScale = value;
            return this;
        }

        /**
         * Action-safe Margin [range 0..45].
         */
        public Builder bordersAutoScaleActionSafeMargin(Double value) {
            this.bordersAutoScaleActionSafeMargin = value;
            return this;
        }

        /**
         * Maximum Scale [range 100..1000].
         */
        public Builder bordersAutoScaleMaximumScale(Double value) {
            this.bordersAutoScaleMaximumScale = value;
            return this;
        }

        /**
         * Framing (0: Stabilize Only, 1: Stabilize, Crop, 2: Stabilize, Crop, Auto-scale, 3: Stabilize, Synthesize Edges).
         */
        public Builder bordersFraming(Long value) {
            this.bordersFraming = value;
            return this;
        }

        /**
         * Method (0: Position, 1: Position, Scale, Rotation, 2: Perspective, 3: Subspace Warp).
         */
        public Builder stabilizationMethod(Long value) {
            this.stabilizationMethod = value;
            return this;
        }

        /**
         * Preserve Scale.
         */
        public Builder stabilizationPreserveScale(Boolean value) {
            this.stabilizationPreserveScale = value;
            return this;
        }

        /**
         * Result (0: Smooth Motion, 1: No Motion).
         */
        public Builder stabilizationResult(Long value) {
            this.stabilizationResult = value;
            return this;
        }

        /**
         * Smoothness [range 0..1000].
         */
        public Builder stabilizationSmoothness(Double value) {
            this.stabilizationSmoothness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateWarpStabilizerOptions build() {
            return new CreateWarpStabilizerOptions(this);
        }
    }
}
