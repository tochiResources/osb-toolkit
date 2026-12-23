package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Refine Soft Matte` Matte effect.
 */
public final class CreateRefineSoftMatteOptions {
    /**
     * Calculate Edge Details.
     */
    public final Boolean calculateEdgeDetails;
    /**
     * Chatter Reduction [range 1..4].
     */
    public final Double chatterReduction;
    /**
     * Contrast [range 0..100].
     */
    public final Double contrast;
    /**
     * Decontaminate Edge Colors.
     */
    public final Boolean decontaminate;
    /**
     * Decontamination Amount [range 0..100].
     */
    public final Double decontaminationDecontaminationAmount;
    /**
     * Extend Where Smoothed.
     */
    public final Boolean decontaminationExtendWhereSmoothed;
    /**
     * Increase Decontamination Radius [range 0..100].
     */
    public final Double decontaminationIncreaseDecontaminationRadius;
    /**
     * View Decontamination Map.
     */
    public final Boolean decontaminationViewDecontaminationMap;
    /**
     * Feather [range 0..100].
     */
    public final Double feather;
    /**
     * Invert.
     */
    public final Boolean invert;
    /**
     * Higher Quality.
     */
    public final Boolean motionBlurHigherQuality;
    /**
     * Motion Blur Samples [range 1..64].
     */
    public final Double motionBlurMotionBlurSamples;
    /**
     * Shutter Angle [range 0..720].
     */
    public final Double motionBlurShutterAngle;
    /**
     * Additional Edge Radius [range 1..200].
     */
    public final Double radius;
    /**
     * Reduce Chatter [range 0..100].
     */
    public final Double reduceChatter;
    /**
     * Shift Edge [range -100..100].
     */
    public final Double shiftEdge;
    /**
     * Smooth [range 0..100].
     */
    public final Double smooth;
    /**
     * Use Motion Blur.
     */
    public final Boolean useMotionBlur;
    /**
     * View Edge Region.
     */
    public final Boolean viewEdgeRegion;

    private CreateRefineSoftMatteOptions(Builder builder) {
        this.calculateEdgeDetails = builder.calculateEdgeDetails;
        this.chatterReduction = builder.chatterReduction;
        this.contrast = builder.contrast;
        this.decontaminate = builder.decontaminate;
        this.decontaminationDecontaminationAmount = builder.decontaminationDecontaminationAmount;
        this.decontaminationExtendWhereSmoothed = builder.decontaminationExtendWhereSmoothed;
        this.decontaminationIncreaseDecontaminationRadius = builder.decontaminationIncreaseDecontaminationRadius;
        this.decontaminationViewDecontaminationMap = builder.decontaminationViewDecontaminationMap;
        this.feather = builder.feather;
        this.invert = builder.invert;
        this.motionBlurHigherQuality = builder.motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = builder.motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = builder.motionBlurShutterAngle;
        this.radius = builder.radius;
        this.reduceChatter = builder.reduceChatter;
        this.shiftEdge = builder.shiftEdge;
        this.smooth = builder.smooth;
        this.useMotionBlur = builder.useMotionBlur;
        this.viewEdgeRegion = builder.viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions() {
        this.calculateEdgeDetails = null;
        this.chatterReduction = null;
        this.contrast = null;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = null;
        this.reduceChatter = null;
        this.shiftEdge = null;
        this.smooth = null;
        this.useMotionBlur = null;
        this.viewEdgeRegion = null;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = null;
        this.contrast = null;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = null;
        this.reduceChatter = null;
        this.shiftEdge = null;
        this.smooth = null;
        this.useMotionBlur = null;
        this.viewEdgeRegion = null;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = null;
        this.contrast = null;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = radius;
        this.reduceChatter = null;
        this.shiftEdge = null;
        this.smooth = null;
        this.useMotionBlur = null;
        this.viewEdgeRegion = null;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = null;
        this.contrast = null;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = radius;
        this.reduceChatter = null;
        this.shiftEdge = null;
        this.smooth = null;
        this.useMotionBlur = null;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = null;
        this.contrast = null;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = radius;
        this.reduceChatter = null;
        this.shiftEdge = null;
        this.smooth = smooth;
        this.useMotionBlur = null;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = null;
        this.contrast = null;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = radius;
        this.reduceChatter = null;
        this.shiftEdge = null;
        this.smooth = smooth;
        this.useMotionBlur = null;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = null;
        this.contrast = contrast;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = radius;
        this.reduceChatter = null;
        this.shiftEdge = null;
        this.smooth = smooth;
        this.useMotionBlur = null;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = null;
        this.contrast = contrast;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = radius;
        this.reduceChatter = null;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = null;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = radius;
        this.reduceChatter = null;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = null;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = null;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter, Boolean useMotionBlur) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = null;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = null;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = decontaminate;
        this.decontaminationDecontaminationAmount = null;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationDecontaminationAmount) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = decontaminate;
        this.decontaminationDecontaminationAmount = decontaminationDecontaminationAmount;
        this.decontaminationExtendWhereSmoothed = null;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationDecontaminationAmount, Boolean decontaminationExtendWhereSmoothed) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = decontaminate;
        this.decontaminationDecontaminationAmount = decontaminationDecontaminationAmount;
        this.decontaminationExtendWhereSmoothed = decontaminationExtendWhereSmoothed;
        this.decontaminationIncreaseDecontaminationRadius = null;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationDecontaminationAmount, Boolean decontaminationExtendWhereSmoothed, Double decontaminationIncreaseDecontaminationRadius) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = decontaminate;
        this.decontaminationDecontaminationAmount = decontaminationDecontaminationAmount;
        this.decontaminationExtendWhereSmoothed = decontaminationExtendWhereSmoothed;
        this.decontaminationIncreaseDecontaminationRadius = decontaminationIncreaseDecontaminationRadius;
        this.decontaminationViewDecontaminationMap = null;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationDecontaminationAmount, Boolean decontaminationExtendWhereSmoothed, Double decontaminationIncreaseDecontaminationRadius, Boolean decontaminationViewDecontaminationMap) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = decontaminate;
        this.decontaminationDecontaminationAmount = decontaminationDecontaminationAmount;
        this.decontaminationExtendWhereSmoothed = decontaminationExtendWhereSmoothed;
        this.decontaminationIncreaseDecontaminationRadius = decontaminationIncreaseDecontaminationRadius;
        this.decontaminationViewDecontaminationMap = decontaminationViewDecontaminationMap;
        this.feather = feather;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewEdgeRegion = viewEdgeRegion;
    }

    /**
     * Creates options for `CreateRefineSoftMatteOptions` with positional values.
     */
    public CreateRefineSoftMatteOptions(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationDecontaminationAmount, Boolean decontaminationExtendWhereSmoothed, Double decontaminationIncreaseDecontaminationRadius, Boolean decontaminationViewDecontaminationMap, Boolean invert) {
        this.calculateEdgeDetails = calculateEdgeDetails;
        this.chatterReduction = chatterReduction;
        this.contrast = contrast;
        this.decontaminate = decontaminate;
        this.decontaminationDecontaminationAmount = decontaminationDecontaminationAmount;
        this.decontaminationExtendWhereSmoothed = decontaminationExtendWhereSmoothed;
        this.decontaminationIncreaseDecontaminationRadius = decontaminationIncreaseDecontaminationRadius;
        this.decontaminationViewDecontaminationMap = decontaminationViewDecontaminationMap;
        this.feather = feather;
        this.invert = invert;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.shiftEdge = shiftEdge;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewEdgeRegion = viewEdgeRegion;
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
     * Builder for {@link CreateRefineSoftMatteOptions}.
     */
    public static final class Builder {
        private Boolean calculateEdgeDetails;
        private Double chatterReduction;
        private Double contrast;
        private Boolean decontaminate;
        private Double decontaminationDecontaminationAmount;
        private Boolean decontaminationExtendWhereSmoothed;
        private Double decontaminationIncreaseDecontaminationRadius;
        private Boolean decontaminationViewDecontaminationMap;
        private Double feather;
        private Boolean invert;
        private Boolean motionBlurHigherQuality;
        private Double motionBlurMotionBlurSamples;
        private Double motionBlurShutterAngle;
        private Double radius;
        private Double reduceChatter;
        private Double shiftEdge;
        private Double smooth;
        private Boolean useMotionBlur;
        private Boolean viewEdgeRegion;

        /**
         * Calculate Edge Details.
         */
        public Builder calculateEdgeDetails(Boolean value) {
            this.calculateEdgeDetails = value;
            return this;
        }

        /**
         * Chatter Reduction [range 1..4].
         */
        public Builder chatterReduction(Double value) {
            this.chatterReduction = value;
            return this;
        }

        /**
         * Contrast [range 0..100].
         */
        public Builder contrast(Double value) {
            this.contrast = value;
            return this;
        }

        /**
         * Decontaminate Edge Colors.
         */
        public Builder decontaminate(Boolean value) {
            this.decontaminate = value;
            return this;
        }

        /**
         * Decontamination Amount [range 0..100].
         */
        public Builder decontaminationDecontaminationAmount(Double value) {
            this.decontaminationDecontaminationAmount = value;
            return this;
        }

        /**
         * Extend Where Smoothed.
         */
        public Builder decontaminationExtendWhereSmoothed(Boolean value) {
            this.decontaminationExtendWhereSmoothed = value;
            return this;
        }

        /**
         * Increase Decontamination Radius [range 0..100].
         */
        public Builder decontaminationIncreaseDecontaminationRadius(Double value) {
            this.decontaminationIncreaseDecontaminationRadius = value;
            return this;
        }

        /**
         * View Decontamination Map.
         */
        public Builder decontaminationViewDecontaminationMap(Boolean value) {
            this.decontaminationViewDecontaminationMap = value;
            return this;
        }

        /**
         * Feather [range 0..100].
         */
        public Builder feather(Double value) {
            this.feather = value;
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
         * Higher Quality.
         */
        public Builder motionBlurHigherQuality(Boolean value) {
            this.motionBlurHigherQuality = value;
            return this;
        }

        /**
         * Motion Blur Samples [range 1..64].
         */
        public Builder motionBlurMotionBlurSamples(Double value) {
            this.motionBlurMotionBlurSamples = value;
            return this;
        }

        /**
         * Shutter Angle [range 0..720].
         */
        public Builder motionBlurShutterAngle(Double value) {
            this.motionBlurShutterAngle = value;
            return this;
        }

        /**
         * Additional Edge Radius [range 1..200].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Reduce Chatter [range 0..100].
         */
        public Builder reduceChatter(Double value) {
            this.reduceChatter = value;
            return this;
        }

        /**
         * Shift Edge [range -100..100].
         */
        public Builder shiftEdge(Double value) {
            this.shiftEdge = value;
            return this;
        }

        /**
         * Smooth [range 0..100].
         */
        public Builder smooth(Double value) {
            this.smooth = value;
            return this;
        }

        /**
         * Use Motion Blur.
         */
        public Builder useMotionBlur(Boolean value) {
            this.useMotionBlur = value;
            return this;
        }

        /**
         * View Edge Region.
         */
        public Builder viewEdgeRegion(Boolean value) {
            this.viewEdgeRegion = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRefineSoftMatteOptions build() {
            return new CreateRefineSoftMatteOptions(this);
        }
    }
}
