package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Timewarp` Time effect.
 */
public final class CreateTimewarpOptions {
    /**
     * Adjust Time By (0: Speed, 1: Source Frame).
     */
    public final Long adjustTimeBy;
    /**
     * Matte Channel (0: Alpha, 1: Inverted Alpha, 2: Luminance, 3: Inverted Luminance).
     */
    public final Long matteChannel;
    /**
     * Matte Layer.
     */
    public final Integer matteLayer;
    /**
     * Method (0: Whole Frames, 1: Frame Mix, 2: Pixel Motion).
     */
    public final Long method;
    /**
     * Enable Motion Blur.
     */
    public final Boolean motionBlurEnableMotionBlur;
    /**
     * Shutter Angle [range 0..720].
     */
    public final Double motionBlurShutterAngle;
    /**
     * Shutter Control (0: Automatic, 1: Manual).
     */
    public final Long motionBlurShutterControl;
    /**
     * Shutter Samples [range 1..64].
     */
    public final Double motionBlurShutterSamples;
    /**
     * Show (0: Normal, 1: Foreground Only, 2: Background Only, 3: Matte).
     */
    public final Long show;
    /**
     * Bottom Crop [range 0..4000].
     */
    public final Double sourceCropsBottomCrop;
    /**
     * Left Crop [range 0..4000].
     */
    public final Double sourceCropsLeftCrop;
    /**
     * Right Crop [range 0..4000].
     */
    public final Double sourceCropsRightCrop;
    /**
     * Top Crop [range 0..4000].
     */
    public final Double sourceCropsTopCrop;
    /**
     * Source Frame [range -100000..100000].
     */
    public final Double sourceFrame;
    /**
     * Speed [range -10000..10000].
     */
    public final Double speed;
    /**
     * Block Size [range 4..64].
     */
    public final Double tuningBlockSize;
    /**
     * Build From One Image.
     */
    public final Boolean tuningBuildFromOneImage;
    /**
     * Correct Luminance Changes.
     */
    public final Boolean tuningCorrectLuminanceChanges;
    /**
     * Error Threshold [range 0..100].
     */
    public final Double tuningErrorThreshold;
    /**
     * Filtering (0: Normal, 1: Extreme).
     */
    public final Long tuningFiltering;
    /**
     * Global Smoothness [range 0..1].
     */
    public final Double tuningSmoothingGlobalSmoothness;
    /**
     * Local Smoothness [range 0..1].
     */
    public final Double tuningSmoothingLocalSmoothness;
    /**
     * Smoothing Iterations [range 0..200].
     */
    public final Double tuningSmoothingSmoothingIterations;
    /**
     * Vector Detail [range 0..100].
     */
    public final Double tuningVectorDetail;
    /**
     * Blue Weighting [range 0..1].
     */
    public final Double tuningWeightingBlueWeighting;
    /**
     * Green Weighting [range 0..1].
     */
    public final Double tuningWeightingGreenWeighting;
    /**
     * Red Weighting [range 0..1].
     */
    public final Double tuningWeightingRedWeighting;
    /**
     * Warp Layer.
     */
    public final Integer warpLayer;

    private CreateTimewarpOptions(Builder builder) {
        this.adjustTimeBy = builder.adjustTimeBy;
        this.matteChannel = builder.matteChannel;
        this.matteLayer = builder.matteLayer;
        this.method = builder.method;
        this.motionBlurEnableMotionBlur = builder.motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = builder.motionBlurShutterAngle;
        this.motionBlurShutterControl = builder.motionBlurShutterControl;
        this.motionBlurShutterSamples = builder.motionBlurShutterSamples;
        this.show = builder.show;
        this.sourceCropsBottomCrop = builder.sourceCropsBottomCrop;
        this.sourceCropsLeftCrop = builder.sourceCropsLeftCrop;
        this.sourceCropsRightCrop = builder.sourceCropsRightCrop;
        this.sourceCropsTopCrop = builder.sourceCropsTopCrop;
        this.sourceFrame = builder.sourceFrame;
        this.speed = builder.speed;
        this.tuningBlockSize = builder.tuningBlockSize;
        this.tuningBuildFromOneImage = builder.tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = builder.tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = builder.tuningErrorThreshold;
        this.tuningFiltering = builder.tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = builder.tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = builder.tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = builder.tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = builder.tuningVectorDetail;
        this.tuningWeightingBlueWeighting = builder.tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = builder.tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = builder.tuningWeightingRedWeighting;
        this.warpLayer = builder.warpLayer;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions() {
        this.adjustTimeBy = null;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = null;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = null;
        this.speed = null;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = null;
        this.tuningCorrectLuminanceChanges = null;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = null;
        this.tuningSmoothingGlobalSmoothness = null;
        this.tuningSmoothingLocalSmoothness = null;
        this.tuningSmoothingSmoothingIterations = null;
        this.tuningVectorDetail = null;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method) {
        this.adjustTimeBy = null;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = null;
        this.speed = null;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = null;
        this.tuningCorrectLuminanceChanges = null;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = null;
        this.tuningSmoothingGlobalSmoothness = null;
        this.tuningSmoothingLocalSmoothness = null;
        this.tuningSmoothingSmoothingIterations = null;
        this.tuningVectorDetail = null;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = null;
        this.speed = null;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = null;
        this.tuningCorrectLuminanceChanges = null;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = null;
        this.tuningSmoothingGlobalSmoothness = null;
        this.tuningSmoothingLocalSmoothness = null;
        this.tuningSmoothingSmoothingIterations = null;
        this.tuningVectorDetail = null;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = null;
        this.speed = speed;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = null;
        this.tuningCorrectLuminanceChanges = null;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = null;
        this.tuningSmoothingGlobalSmoothness = null;
        this.tuningSmoothingLocalSmoothness = null;
        this.tuningSmoothingSmoothingIterations = null;
        this.tuningVectorDetail = null;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = null;
        this.tuningCorrectLuminanceChanges = null;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = null;
        this.tuningSmoothingGlobalSmoothness = null;
        this.tuningSmoothingLocalSmoothness = null;
        this.tuningSmoothingSmoothingIterations = null;
        this.tuningVectorDetail = null;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = null;
        this.tuningCorrectLuminanceChanges = null;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = null;
        this.tuningSmoothingGlobalSmoothness = null;
        this.tuningSmoothingLocalSmoothness = null;
        this.tuningSmoothingSmoothingIterations = null;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = null;
        this.tuningCorrectLuminanceChanges = null;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = null;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = null;
        this.tuningSmoothingSmoothingIterations = null;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = null;
        this.tuningCorrectLuminanceChanges = null;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = null;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = null;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = null;
        this.tuningCorrectLuminanceChanges = null;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = null;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = null;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = null;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = null;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = null;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = null;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = null;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = null;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = null;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = null;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = null;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = null;
        this.motionBlurShutterControl = motionBlurShutterControl;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl, Double motionBlurShutterAngle) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.motionBlurShutterControl = motionBlurShutterControl;
        this.motionBlurShutterSamples = null;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl, Double motionBlurShutterAngle, Double motionBlurShutterSamples) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = null;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.motionBlurShutterControl = motionBlurShutterControl;
        this.motionBlurShutterSamples = motionBlurShutterSamples;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl, Double motionBlurShutterAngle, Double motionBlurShutterSamples, Integer matteLayer) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = null;
        this.matteLayer = matteLayer;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.motionBlurShutterControl = motionBlurShutterControl;
        this.motionBlurShutterSamples = motionBlurShutterSamples;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl, Double motionBlurShutterAngle, Double motionBlurShutterSamples, Integer matteLayer, Long matteChannel) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = matteChannel;
        this.matteLayer = matteLayer;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.motionBlurShutterControl = motionBlurShutterControl;
        this.motionBlurShutterSamples = motionBlurShutterSamples;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = null;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl, Double motionBlurShutterAngle, Double motionBlurShutterSamples, Integer matteLayer, Long matteChannel, Integer warpLayer) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = matteChannel;
        this.matteLayer = matteLayer;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.motionBlurShutterControl = motionBlurShutterControl;
        this.motionBlurShutterSamples = motionBlurShutterSamples;
        this.show = null;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = warpLayer;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl, Double motionBlurShutterAngle, Double motionBlurShutterSamples, Integer matteLayer, Long matteChannel, Integer warpLayer, Long show) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = matteChannel;
        this.matteLayer = matteLayer;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.motionBlurShutterControl = motionBlurShutterControl;
        this.motionBlurShutterSamples = motionBlurShutterSamples;
        this.show = show;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = null;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = warpLayer;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl, Double motionBlurShutterAngle, Double motionBlurShutterSamples, Integer matteLayer, Long matteChannel, Integer warpLayer, Long show, Double sourceCropsLeftCrop) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = matteChannel;
        this.matteLayer = matteLayer;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.motionBlurShutterControl = motionBlurShutterControl;
        this.motionBlurShutterSamples = motionBlurShutterSamples;
        this.show = show;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = sourceCropsLeftCrop;
        this.sourceCropsRightCrop = null;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = warpLayer;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl, Double motionBlurShutterAngle, Double motionBlurShutterSamples, Integer matteLayer, Long matteChannel, Integer warpLayer, Long show, Double sourceCropsLeftCrop, Double sourceCropsRightCrop) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = matteChannel;
        this.matteLayer = matteLayer;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.motionBlurShutterControl = motionBlurShutterControl;
        this.motionBlurShutterSamples = motionBlurShutterSamples;
        this.show = show;
        this.sourceCropsBottomCrop = null;
        this.sourceCropsLeftCrop = sourceCropsLeftCrop;
        this.sourceCropsRightCrop = sourceCropsRightCrop;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = warpLayer;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl, Double motionBlurShutterAngle, Double motionBlurShutterSamples, Integer matteLayer, Long matteChannel, Integer warpLayer, Long show, Double sourceCropsLeftCrop, Double sourceCropsRightCrop, Double sourceCropsBottomCrop) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = matteChannel;
        this.matteLayer = matteLayer;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.motionBlurShutterControl = motionBlurShutterControl;
        this.motionBlurShutterSamples = motionBlurShutterSamples;
        this.show = show;
        this.sourceCropsBottomCrop = sourceCropsBottomCrop;
        this.sourceCropsLeftCrop = sourceCropsLeftCrop;
        this.sourceCropsRightCrop = sourceCropsRightCrop;
        this.sourceCropsTopCrop = null;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = warpLayer;
    }

    /**
     * Creates options for `CreateTimewarpOptions` with positional values.
     */
    public CreateTimewarpOptions(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl, Double motionBlurShutterAngle, Double motionBlurShutterSamples, Integer matteLayer, Long matteChannel, Integer warpLayer, Long show, Double sourceCropsLeftCrop, Double sourceCropsRightCrop, Double sourceCropsBottomCrop, Double sourceCropsTopCrop) {
        this.adjustTimeBy = adjustTimeBy;
        this.matteChannel = matteChannel;
        this.matteLayer = matteLayer;
        this.method = method;
        this.motionBlurEnableMotionBlur = motionBlurEnableMotionBlur;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.motionBlurShutterControl = motionBlurShutterControl;
        this.motionBlurShutterSamples = motionBlurShutterSamples;
        this.show = show;
        this.sourceCropsBottomCrop = sourceCropsBottomCrop;
        this.sourceCropsLeftCrop = sourceCropsLeftCrop;
        this.sourceCropsRightCrop = sourceCropsRightCrop;
        this.sourceCropsTopCrop = sourceCropsTopCrop;
        this.sourceFrame = sourceFrame;
        this.speed = speed;
        this.tuningBlockSize = tuningBlockSize;
        this.tuningBuildFromOneImage = tuningBuildFromOneImage;
        this.tuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges;
        this.tuningErrorThreshold = tuningErrorThreshold;
        this.tuningFiltering = tuningFiltering;
        this.tuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness;
        this.tuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness;
        this.tuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations;
        this.tuningVectorDetail = tuningVectorDetail;
        this.tuningWeightingBlueWeighting = tuningWeightingBlueWeighting;
        this.tuningWeightingGreenWeighting = tuningWeightingGreenWeighting;
        this.tuningWeightingRedWeighting = tuningWeightingRedWeighting;
        this.warpLayer = warpLayer;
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
     * Builder for {@link CreateTimewarpOptions}.
     */
    public static final class Builder {
        private Long adjustTimeBy;
        private Long matteChannel;
        private Integer matteLayer;
        private Long method;
        private Boolean motionBlurEnableMotionBlur;
        private Double motionBlurShutterAngle;
        private Long motionBlurShutterControl;
        private Double motionBlurShutterSamples;
        private Long show;
        private Double sourceCropsBottomCrop;
        private Double sourceCropsLeftCrop;
        private Double sourceCropsRightCrop;
        private Double sourceCropsTopCrop;
        private Double sourceFrame;
        private Double speed;
        private Double tuningBlockSize;
        private Boolean tuningBuildFromOneImage;
        private Boolean tuningCorrectLuminanceChanges;
        private Double tuningErrorThreshold;
        private Long tuningFiltering;
        private Double tuningSmoothingGlobalSmoothness;
        private Double tuningSmoothingLocalSmoothness;
        private Double tuningSmoothingSmoothingIterations;
        private Double tuningVectorDetail;
        private Double tuningWeightingBlueWeighting;
        private Double tuningWeightingGreenWeighting;
        private Double tuningWeightingRedWeighting;
        private Integer warpLayer;

        /**
         * Adjust Time By (0: Speed, 1: Source Frame).
         */
        public Builder adjustTimeBy(Long value) {
            this.adjustTimeBy = value;
            return this;
        }

        /**
         * Matte Channel (0: Alpha, 1: Inverted Alpha, 2: Luminance, 3: Inverted Luminance).
         */
        public Builder matteChannel(Long value) {
            this.matteChannel = value;
            return this;
        }

        /**
         * Matte Layer.
         */
        public Builder matteLayer(Integer value) {
            this.matteLayer = value;
            return this;
        }

        /**
         * Method (0: Whole Frames, 1: Frame Mix, 2: Pixel Motion).
         */
        public Builder method(Long value) {
            this.method = value;
            return this;
        }

        /**
         * Enable Motion Blur.
         */
        public Builder motionBlurEnableMotionBlur(Boolean value) {
            this.motionBlurEnableMotionBlur = value;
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
         * Shutter Control (0: Automatic, 1: Manual).
         */
        public Builder motionBlurShutterControl(Long value) {
            this.motionBlurShutterControl = value;
            return this;
        }

        /**
         * Shutter Samples [range 1..64].
         */
        public Builder motionBlurShutterSamples(Double value) {
            this.motionBlurShutterSamples = value;
            return this;
        }

        /**
         * Show (0: Normal, 1: Foreground Only, 2: Background Only, 3: Matte).
         */
        public Builder show(Long value) {
            this.show = value;
            return this;
        }

        /**
         * Bottom Crop [range 0..4000].
         */
        public Builder sourceCropsBottomCrop(Double value) {
            this.sourceCropsBottomCrop = value;
            return this;
        }

        /**
         * Left Crop [range 0..4000].
         */
        public Builder sourceCropsLeftCrop(Double value) {
            this.sourceCropsLeftCrop = value;
            return this;
        }

        /**
         * Right Crop [range 0..4000].
         */
        public Builder sourceCropsRightCrop(Double value) {
            this.sourceCropsRightCrop = value;
            return this;
        }

        /**
         * Top Crop [range 0..4000].
         */
        public Builder sourceCropsTopCrop(Double value) {
            this.sourceCropsTopCrop = value;
            return this;
        }

        /**
         * Source Frame [range -100000..100000].
         */
        public Builder sourceFrame(Double value) {
            this.sourceFrame = value;
            return this;
        }

        /**
         * Speed [range -10000..10000].
         */
        public Builder speed(Double value) {
            this.speed = value;
            return this;
        }

        /**
         * Block Size [range 4..64].
         */
        public Builder tuningBlockSize(Double value) {
            this.tuningBlockSize = value;
            return this;
        }

        /**
         * Build From One Image.
         */
        public Builder tuningBuildFromOneImage(Boolean value) {
            this.tuningBuildFromOneImage = value;
            return this;
        }

        /**
         * Correct Luminance Changes.
         */
        public Builder tuningCorrectLuminanceChanges(Boolean value) {
            this.tuningCorrectLuminanceChanges = value;
            return this;
        }

        /**
         * Error Threshold [range 0..100].
         */
        public Builder tuningErrorThreshold(Double value) {
            this.tuningErrorThreshold = value;
            return this;
        }

        /**
         * Filtering (0: Normal, 1: Extreme).
         */
        public Builder tuningFiltering(Long value) {
            this.tuningFiltering = value;
            return this;
        }

        /**
         * Global Smoothness [range 0..1].
         */
        public Builder tuningSmoothingGlobalSmoothness(Double value) {
            this.tuningSmoothingGlobalSmoothness = value;
            return this;
        }

        /**
         * Local Smoothness [range 0..1].
         */
        public Builder tuningSmoothingLocalSmoothness(Double value) {
            this.tuningSmoothingLocalSmoothness = value;
            return this;
        }

        /**
         * Smoothing Iterations [range 0..200].
         */
        public Builder tuningSmoothingSmoothingIterations(Double value) {
            this.tuningSmoothingSmoothingIterations = value;
            return this;
        }

        /**
         * Vector Detail [range 0..100].
         */
        public Builder tuningVectorDetail(Double value) {
            this.tuningVectorDetail = value;
            return this;
        }

        /**
         * Blue Weighting [range 0..1].
         */
        public Builder tuningWeightingBlueWeighting(Double value) {
            this.tuningWeightingBlueWeighting = value;
            return this;
        }

        /**
         * Green Weighting [range 0..1].
         */
        public Builder tuningWeightingGreenWeighting(Double value) {
            this.tuningWeightingGreenWeighting = value;
            return this;
        }

        /**
         * Red Weighting [range 0..1].
         */
        public Builder tuningWeightingRedWeighting(Double value) {
            this.tuningWeightingRedWeighting = value;
            return this;
        }

        /**
         * Warp Layer.
         */
        public Builder warpLayer(Integer value) {
            this.warpLayer = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTimewarpOptions build() {
            return new CreateTimewarpOptions(this);
        }
    }
}
