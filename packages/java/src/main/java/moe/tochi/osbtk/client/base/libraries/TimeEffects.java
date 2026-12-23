package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.TimeEffectsAPI;
import moe.tochi.osbtk.model.CreateEchoRequest;
import moe.tochi.osbtk.model.CreatePixelMotionBlurRequest;
import moe.tochi.osbtk.model.CreatePosterizeTimeRequest;
import moe.tochi.osbtk.model.CreateTemporalBlendRequest;
import moe.tochi.osbtk.model.CreateTemporalMotionBlurRequest;
import moe.tochi.osbtk.model.CreateTimeDifferenceRequest;
import moe.tochi.osbtk.model.CreateTimeDisplacementRequest;
import moe.tochi.osbtk.model.CreateTimewarpRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.client.CreateEchoOptions;
import moe.tochi.osbtk.client.CreatePixelMotionBlurOptions;
import moe.tochi.osbtk.client.CreatePosterizeTimeOptions;
import moe.tochi.osbtk.client.CreateTemporalBlendOptions;
import moe.tochi.osbtk.client.CreateTemporalMotionBlurOptions;
import moe.tochi.osbtk.client.CreateTimeDifferenceOptions;
import moe.tochi.osbtk.client.CreateTimeDisplacementOptions;
import moe.tochi.osbtk.client.CreateTimewarpOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `TimeEffects` base client.
 */
public abstract class TimeEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param echoTime Echo Time (seconds) [range -30..30].
     * @param numberOfEchoes Number Of Echoes [range 0..255].
     * @param startingIntensity Starting Intensity [range 0..1].
     * @param decay Decay [range 0..1].
     * @param echoOperator Echo Operator (0: Add, 1: Maximum, 2: Minimum, 3: Screen, 4: Composite In Back, 5: Composite In Front, 6: Blend).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEcho(Double echoTime, Double numberOfEchoes, Double startingIntensity, Double decay, Long echoOperator) throws ApiException {
        return createEcho(CreateEchoOptions.builder().echoTime(echoTime).numberOfEchoes(numberOfEchoes).startingIntensity(startingIntensity).decay(decay).echoOperator(echoOperator).build());
    }

    /**
     * Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Echo` Time effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEcho(CreateEchoOptions options) throws ApiException {
        return new TimeEffectsAPI(configuration()).createEcho(new CreateEchoRequest()
            .decay(options.decay)
            .echoOperator(options.echoOperator)
            .echoTime(options.echoTime)
            .numberOfEchoes(options.numberOfEchoes)
            .startingIntensity(options.startingIntensity));
    }

    /**
     * Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param shutterControl Shutter Control (0: Automatic, 1: Manual).
     * @param shutterAngle Shutter Angle [range 0..720].
     * @param shutterSamples Shutter Samples [range 1..64].
     * @param vectorDetail Vector Detail [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPixelMotionBlur(Long shutterControl, Double shutterAngle, Double shutterSamples, Double vectorDetail) throws ApiException {
        return createPixelMotionBlur(CreatePixelMotionBlurOptions.builder().shutterControl(shutterControl).shutterAngle(shutterAngle).shutterSamples(shutterSamples).vectorDetail(vectorDetail).build());
    }

    /**
     * Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pixel Motion Blur` Time effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPixelMotionBlur(CreatePixelMotionBlurOptions options) throws ApiException {
        return new TimeEffectsAPI(configuration()).createPixelMotionBlur(new CreatePixelMotionBlurRequest()
            .shutterAngle(options.shutterAngle)
            .shutterControl(options.shutterControl)
            .shutterSamples(options.shutterSamples)
            .vectorDetail(options.vectorDetail));
    }

    /**
     * Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param frameRate Frame Rate [range 0.1..99].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPosterizeTime(Double frameRate) throws ApiException {
        return createPosterizeTime(CreatePosterizeTimeOptions.builder().frameRate(frameRate).build());
    }

    /**
     * Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Posterize Time` Time effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPosterizeTime(CreatePosterizeTimeOptions options) throws ApiException {
        return new TimeEffectsAPI(configuration()).createPosterizeTime(new CreatePosterizeTimeRequest()
            .frameRate(options.frameRate));
    }

    /**
     * Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param forwardSteps Forward Steps [range 0..45].
     * @param backwardSteps Backward Steps [range 0..45].
     * @param nativeMotionBlur Native Motion Blur (0: Off, 1: On).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTemporalBlend(Double forwardSteps, Double backwardSteps, Long nativeMotionBlur) throws ApiException {
        return createTemporalBlend(CreateTemporalBlendOptions.builder().forwardSteps(forwardSteps).backwardSteps(backwardSteps).nativeMotionBlur(nativeMotionBlur).build());
    }

    /**
     * Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Temporal Blend` Time effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTemporalBlend(CreateTemporalBlendOptions options) throws ApiException {
        return new TimeEffectsAPI(configuration()).createTemporalBlend(new CreateTemporalBlendRequest()
            .backwardSteps(options.backwardSteps)
            .forwardSteps(options.forwardSteps)
            .nativeMotionBlur(options.nativeMotionBlur));
    }

    /**
     * Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param motionBlurLevels Motion Blur Levels [range 2..64].
     * @param overrideShutterAngle Override Shutter Angle.
     * @param shutterAngle Shutter Angle [range 0..3600].
     * @param shutterPhase Shutter Phase [range -3600..3600].
     * @param nativeMotionBlur Native Motion Blur (0: Off, 1: On).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTemporalMotionBlur(Double motionBlurLevels, Boolean overrideShutterAngle, Double shutterAngle, Double shutterPhase, Long nativeMotionBlur) throws ApiException {
        return createTemporalMotionBlur(CreateTemporalMotionBlurOptions.builder().motionBlurLevels(motionBlurLevels).overrideShutterAngle(overrideShutterAngle).shutterAngle(shutterAngle).shutterPhase(shutterPhase).nativeMotionBlur(nativeMotionBlur).build());
    }

    /**
     * Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Temporal Motion Blur` Time effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTemporalMotionBlur(CreateTemporalMotionBlurOptions options) throws ApiException {
        return new TimeEffectsAPI(configuration()).createTemporalMotionBlur(new CreateTemporalMotionBlurRequest()
            .motionBlurLevels(options.motionBlurLevels)
            .nativeMotionBlur(options.nativeMotionBlur)
            .overrideShutterAngle(options.overrideShutterAngle)
            .shutterAngle(options.shutterAngle)
            .shutterPhase(options.shutterPhase));
    }

    /**
     * Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param targetLayer Target.
     * @param timeOffset Time Offset (sec) [range -30..30].
     * @param contrast Contrast [range 0..100].
     * @param absoluteDifference Absolute Difference.
     * @param alphaChannel Alpha Channel (0: Original, 1: Target, 2: Blend, 3: Max, 4: Full On, 5: Lightness Of Result, 6: Max Of Result, 7: Alpha Difference, 8: Alpha Difference Only).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTimeDifference(Integer targetLayer, Double timeOffset, Double contrast, Boolean absoluteDifference, Long alphaChannel) throws ApiException {
        return createTimeDifference(CreateTimeDifferenceOptions.builder().targetLayer(targetLayer).timeOffset(timeOffset).contrast(contrast).absoluteDifference(absoluteDifference).alphaChannel(alphaChannel).build());
    }

    /**
     * Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Time Difference` Time effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTimeDifference(CreateTimeDifferenceOptions options) throws ApiException {
        return new TimeEffectsAPI(configuration()).createTimeDifference(new CreateTimeDifferenceRequest()
            .absoluteDifference(options.absoluteDifference)
            .alphaChannel(options.alphaChannel)
            .contrast(options.contrast)
            .targetLayer(options.targetLayer)
            .timeOffset(options.timeOffset));
    }

    /**
     * Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param displacementMapLayer Time Displacement Layer.
     * @param maxDisplacementTime Max Displacement Time (sec) [range -30..30].
     * @param timeResolution Time Resolution (fps) [range 1..999].
     * @param stretchMap Stretch Map To Fit.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTimeDisplacement(Integer displacementMapLayer, Double maxDisplacementTime, Double timeResolution, Boolean stretchMap) throws ApiException {
        return createTimeDisplacement(CreateTimeDisplacementOptions.builder().displacementMapLayer(displacementMapLayer).maxDisplacementTime(maxDisplacementTime).timeResolution(timeResolution).stretchMap(stretchMap).build());
    }

    /**
     * Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Time Displacement` Time effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTimeDisplacement(CreateTimeDisplacementOptions options) throws ApiException {
        return new TimeEffectsAPI(configuration()).createTimeDisplacement(new CreateTimeDisplacementRequest()
            .displacementMapLayer(options.displacementMapLayer)
            .maxDisplacementTime(options.maxDisplacementTime)
            .stretchMap(options.stretchMap)
            .timeResolution(options.timeResolution));
    }

    /**
     * Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param method Method (0: Whole Frames, 1: Frame Mix, 2: Pixel Motion).
     * @param adjustTimeBy Adjust Time By (0: Speed, 1: Source Frame).
     * @param speed Speed [range -10000..10000].
     * @param sourceFrame Source Frame [range -100000..100000].
     * @param tuningVectorDetail Vector Detail [range 0..100].
     * @param tuningSmoothingGlobalSmoothness Global Smoothness [range 0..1].
     * @param tuningSmoothingLocalSmoothness Local Smoothness [range 0..1].
     * @param tuningSmoothingSmoothingIterations Smoothing Iterations [range 0..200].
     * @param tuningBuildFromOneImage Build From One Image.
     * @param tuningCorrectLuminanceChanges Correct Luminance Changes.
     * @param tuningFiltering Filtering (0: Normal, 1: Extreme).
     * @param tuningErrorThreshold Error Threshold [range 0..100].
     * @param tuningBlockSize Block Size [range 4..64].
     * @param tuningWeightingRedWeighting Red Weighting [range 0..1].
     * @param tuningWeightingGreenWeighting Green Weighting [range 0..1].
     * @param tuningWeightingBlueWeighting Blue Weighting [range 0..1].
     * @param motionBlurEnableMotionBlur Enable Motion Blur.
     * @param motionBlurShutterControl Shutter Control (0: Automatic, 1: Manual).
     * @param motionBlurShutterAngle Shutter Angle [range 0..720].
     * @param motionBlurShutterSamples Shutter Samples [range 1..64].
     * @param matteLayer Matte Layer.
     * @param matteChannel Matte Channel (0: Alpha, 1: Inverted Alpha, 2: Luminance, 3: Inverted Luminance).
     * @param warpLayer Warp Layer.
     * @param show Show (0: Normal, 1: Foreground Only, 2: Background Only, 3: Matte).
     * @param sourceCropsLeftCrop Left Crop [range 0..4000].
     * @param sourceCropsRightCrop Right Crop [range 0..4000].
     * @param sourceCropsBottomCrop Bottom Crop [range 0..4000].
     * @param sourceCropsTopCrop Top Crop [range 0..4000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTimewarp(Long method, Long adjustTimeBy, Double speed, Double sourceFrame, Double tuningVectorDetail, Double tuningSmoothingGlobalSmoothness, Double tuningSmoothingLocalSmoothness, Double tuningSmoothingSmoothingIterations, Boolean tuningBuildFromOneImage, Boolean tuningCorrectLuminanceChanges, Long tuningFiltering, Double tuningErrorThreshold, Double tuningBlockSize, Double tuningWeightingRedWeighting, Double tuningWeightingGreenWeighting, Double tuningWeightingBlueWeighting, Boolean motionBlurEnableMotionBlur, Long motionBlurShutterControl, Double motionBlurShutterAngle, Double motionBlurShutterSamples, Integer matteLayer, Long matteChannel, Integer warpLayer, Long show, Double sourceCropsLeftCrop, Double sourceCropsRightCrop, Double sourceCropsBottomCrop, Double sourceCropsTopCrop) throws ApiException {
        return createTimewarp(CreateTimewarpOptions.builder().method(method).adjustTimeBy(adjustTimeBy).speed(speed).sourceFrame(sourceFrame).tuningVectorDetail(tuningVectorDetail).tuningSmoothingGlobalSmoothness(tuningSmoothingGlobalSmoothness).tuningSmoothingLocalSmoothness(tuningSmoothingLocalSmoothness).tuningSmoothingSmoothingIterations(tuningSmoothingSmoothingIterations).tuningBuildFromOneImage(tuningBuildFromOneImage).tuningCorrectLuminanceChanges(tuningCorrectLuminanceChanges).tuningFiltering(tuningFiltering).tuningErrorThreshold(tuningErrorThreshold).tuningBlockSize(tuningBlockSize).tuningWeightingRedWeighting(tuningWeightingRedWeighting).tuningWeightingGreenWeighting(tuningWeightingGreenWeighting).tuningWeightingBlueWeighting(tuningWeightingBlueWeighting).motionBlurEnableMotionBlur(motionBlurEnableMotionBlur).motionBlurShutterControl(motionBlurShutterControl).motionBlurShutterAngle(motionBlurShutterAngle).motionBlurShutterSamples(motionBlurShutterSamples).matteLayer(matteLayer).matteChannel(matteChannel).warpLayer(warpLayer).show(show).sourceCropsLeftCrop(sourceCropsLeftCrop).sourceCropsRightCrop(sourceCropsRightCrop).sourceCropsBottomCrop(sourceCropsBottomCrop).sourceCropsTopCrop(sourceCropsTopCrop).build());
    }

    /**
     * Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Timewarp` Time effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTimewarp(CreateTimewarpOptions options) throws ApiException {
        return new TimeEffectsAPI(configuration()).createTimewarp(new CreateTimewarpRequest()
            .adjustTimeBy(options.adjustTimeBy)
            .matteChannel(options.matteChannel)
            .matteLayer(options.matteLayer)
            .method(options.method)
            .motionBlurEnableMotionBlur(options.motionBlurEnableMotionBlur)
            .motionBlurShutterAngle(options.motionBlurShutterAngle)
            .motionBlurShutterControl(options.motionBlurShutterControl)
            .motionBlurShutterSamples(options.motionBlurShutterSamples)
            .show(options.show)
            .sourceCropsBottomCrop(options.sourceCropsBottomCrop)
            .sourceCropsLeftCrop(options.sourceCropsLeftCrop)
            .sourceCropsRightCrop(options.sourceCropsRightCrop)
            .sourceCropsTopCrop(options.sourceCropsTopCrop)
            .sourceFrame(options.sourceFrame)
            .speed(options.speed)
            .tuningBlockSize(options.tuningBlockSize)
            .tuningBuildFromOneImage(options.tuningBuildFromOneImage)
            .tuningCorrectLuminanceChanges(options.tuningCorrectLuminanceChanges)
            .tuningErrorThreshold(options.tuningErrorThreshold)
            .tuningFiltering(options.tuningFiltering)
            .tuningSmoothingGlobalSmoothness(options.tuningSmoothingGlobalSmoothness)
            .tuningSmoothingLocalSmoothness(options.tuningSmoothingLocalSmoothness)
            .tuningSmoothingSmoothingIterations(options.tuningSmoothingSmoothingIterations)
            .tuningVectorDetail(options.tuningVectorDetail)
            .tuningWeightingBlueWeighting(options.tuningWeightingBlueWeighting)
            .tuningWeightingGreenWeighting(options.tuningWeightingGreenWeighting)
            .tuningWeightingRedWeighting(options.tuningWeightingRedWeighting)
            .warpLayer(options.warpLayer));
    }
}
