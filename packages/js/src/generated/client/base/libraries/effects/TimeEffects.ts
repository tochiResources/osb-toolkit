import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { TimeEffectsAPI } from '../../../../api/effects/TimeEffectsAPI';
import type { Effect } from '../../../../models/effects/Effect';
import type { CreateEchoOptions, CreatePixelMotionBlurOptions, CreatePosterizeTimeOptions, CreateTemporalBlendOptions, CreateTemporalMotionBlurOptions, CreateTimeDifferenceOptions, CreateTimeDisplacementOptions, CreateTimewarpOptions } from '../../../options';
import { isCreateEchoOptions, isCreatePixelMotionBlurOptions, isCreatePosterizeTimeOptions, isCreateTemporalBlendOptions, isCreateTemporalMotionBlurOptions, isCreateTimeDifferenceOptions, isCreateTimeDisplacementOptions, isCreateTimewarpOptions } from '../../../options';

/**
 * The stateless osbClient `TimeEffects` base client.
 */
export abstract class TimeEffects {
    /** The stateless native bridge configuration resolved by the `TimeEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `TimeEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `TimeEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `TimeEffects` must be bound to a stateless native bridge.');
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
     * @returns The configured effect model
     */
    static createEcho(echoTime: number | null, numberOfEchoes: number | null, startingIntensity: number | null, decay: number | null, echoOperator: number | null): Effect;
    /**
     * Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Echo` Time effect.
     *
     * @returns The configured effect model
     */
    static createEcho(options: CreateEchoOptions): Effect;
    /**
     * Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Echo` Time effect.
     *
     * @returns The configured effect model
     */
    static createEcho(...args: unknown[]): Effect {
        const options: CreateEchoOptions =
            args.length === 1 && isCreateEchoOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ echoTime: args[0], numberOfEchoes: args[1], startingIntensity: args[2], decay: args[3], echoOperator: args[4] } as CreateEchoOptions)
            : (() => {
                  throw new TypeError(`createEcho: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimeEffectsAPI(this.configuration).createEcho(options));
    }

    /**
     * Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param shutterControl Shutter Control (0: Automatic, 1: Manual).
     * @param shutterAngle Shutter Angle [range 0..720].
     * @param shutterSamples Shutter Samples [range 1..64].
     * @param vectorDetail Vector Detail [range 0..100].
     *
     * @returns The configured effect model
     */
    static createPixelMotionBlur(shutterControl: number | null, shutterAngle: number | null, shutterSamples: number | null, vectorDetail: number | null): Effect;
    /**
     * Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pixel Motion Blur` Time effect.
     *
     * @returns The configured effect model
     */
    static createPixelMotionBlur(options: CreatePixelMotionBlurOptions): Effect;
    /**
     * Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pixel Motion Blur` Time effect.
     *
     * @returns The configured effect model
     */
    static createPixelMotionBlur(...args: unknown[]): Effect {
        const options: CreatePixelMotionBlurOptions =
            args.length === 1 && isCreatePixelMotionBlurOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ shutterControl: args[0], shutterAngle: args[1], shutterSamples: args[2], vectorDetail: args[3] } as CreatePixelMotionBlurOptions)
            : (() => {
                  throw new TypeError(`createPixelMotionBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimeEffectsAPI(this.configuration).createPixelMotionBlur(options));
    }

    /**
     * Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param frameRate Frame Rate [range 0.1..99].
     *
     * @returns The configured effect model
     */
    static createPosterizeTime(frameRate: number | null): Effect;
    /**
     * Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Posterize Time` Time effect.
     *
     * @returns The configured effect model
     */
    static createPosterizeTime(options: CreatePosterizeTimeOptions): Effect;
    /**
     * Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Posterize Time` Time effect.
     *
     * @returns The configured effect model
     */
    static createPosterizeTime(...args: unknown[]): Effect {
        const options: CreatePosterizeTimeOptions =
            args.length === 1 && isCreatePosterizeTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ frameRate: args[0] } as CreatePosterizeTimeOptions)
            : (() => {
                  throw new TypeError(`createPosterizeTime: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimeEffectsAPI(this.configuration).createPosterizeTime(options));
    }

    /**
     * Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param forwardSteps Forward Steps [range 0..45].
     * @param backwardSteps Backward Steps [range 0..45].
     * @param nativeMotionBlur Native Motion Blur (0: Off, 1: On).
     *
     * @returns The configured effect model
     */
    static createTemporalBlend(forwardSteps: number | null, backwardSteps: number | null, nativeMotionBlur: number | null): Effect;
    /**
     * Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Temporal Blend` Time effect.
     *
     * @returns The configured effect model
     */
    static createTemporalBlend(options: CreateTemporalBlendOptions): Effect;
    /**
     * Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Temporal Blend` Time effect.
     *
     * @returns The configured effect model
     */
    static createTemporalBlend(...args: unknown[]): Effect {
        const options: CreateTemporalBlendOptions =
            args.length === 1 && isCreateTemporalBlendOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ forwardSteps: args[0], backwardSteps: args[1], nativeMotionBlur: args[2] } as CreateTemporalBlendOptions)
            : (() => {
                  throw new TypeError(`createTemporalBlend: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimeEffectsAPI(this.configuration).createTemporalBlend(options));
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
     * @returns The configured effect model
     */
    static createTemporalMotionBlur(motionBlurLevels: number | null, overrideShutterAngle: boolean | null, shutterAngle: number | null, shutterPhase: number | null, nativeMotionBlur: number | null): Effect;
    /**
     * Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Temporal Motion Blur` Time effect.
     *
     * @returns The configured effect model
     */
    static createTemporalMotionBlur(options: CreateTemporalMotionBlurOptions): Effect;
    /**
     * Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Temporal Motion Blur` Time effect.
     *
     * @returns The configured effect model
     */
    static createTemporalMotionBlur(...args: unknown[]): Effect {
        const options: CreateTemporalMotionBlurOptions =
            args.length === 1 && isCreateTemporalMotionBlurOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ motionBlurLevels: args[0], overrideShutterAngle: args[1], shutterAngle: args[2], shutterPhase: args[3], nativeMotionBlur: args[4] } as CreateTemporalMotionBlurOptions)
            : (() => {
                  throw new TypeError(`createTemporalMotionBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimeEffectsAPI(this.configuration).createTemporalMotionBlur(options));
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
     * @returns The configured effect model
     */
    static createTimeDifference(targetLayer: number | null, timeOffset: number | null, contrast: number | null, absoluteDifference: boolean | null, alphaChannel: number | null): Effect;
    /**
     * Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Time Difference` Time effect.
     *
     * @returns The configured effect model
     */
    static createTimeDifference(options: CreateTimeDifferenceOptions): Effect;
    /**
     * Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Time Difference` Time effect.
     *
     * @returns The configured effect model
     */
    static createTimeDifference(...args: unknown[]): Effect {
        const options: CreateTimeDifferenceOptions =
            args.length === 1 && isCreateTimeDifferenceOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ targetLayer: args[0], timeOffset: args[1], contrast: args[2], absoluteDifference: args[3], alphaChannel: args[4] } as CreateTimeDifferenceOptions)
            : (() => {
                  throw new TypeError(`createTimeDifference: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimeEffectsAPI(this.configuration).createTimeDifference(options));
    }

    /**
     * Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param displacementMapLayer Time Displacement Layer.
     * @param maxDisplacementTime Max Displacement Time (sec) [range -30..30].
     * @param timeResolution Time Resolution (fps) [range 1..999].
     * @param stretchMap Stretch Map To Fit.
     *
     * @returns The configured effect model
     */
    static createTimeDisplacement(displacementMapLayer: number | null, maxDisplacementTime: number | null, timeResolution: number | null, stretchMap: boolean | null): Effect;
    /**
     * Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Time Displacement` Time effect.
     *
     * @returns The configured effect model
     */
    static createTimeDisplacement(options: CreateTimeDisplacementOptions): Effect;
    /**
     * Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Time Displacement` Time effect.
     *
     * @returns The configured effect model
     */
    static createTimeDisplacement(...args: unknown[]): Effect {
        const options: CreateTimeDisplacementOptions =
            args.length === 1 && isCreateTimeDisplacementOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ displacementMapLayer: args[0], maxDisplacementTime: args[1], timeResolution: args[2], stretchMap: args[3] } as CreateTimeDisplacementOptions)
            : (() => {
                  throw new TypeError(`createTimeDisplacement: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimeEffectsAPI(this.configuration).createTimeDisplacement(options));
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
     * @returns The configured effect model
     */
    static createTimewarp(method: number | null, adjustTimeBy: number | null, speed: number | null, sourceFrame: number | null, tuningVectorDetail: number | null, tuningSmoothingGlobalSmoothness: number | null, tuningSmoothingLocalSmoothness: number | null, tuningSmoothingSmoothingIterations: number | null, tuningBuildFromOneImage: boolean | null, tuningCorrectLuminanceChanges: boolean | null, tuningFiltering: number | null, tuningErrorThreshold: number | null, tuningBlockSize: number | null, tuningWeightingRedWeighting: number | null, tuningWeightingGreenWeighting: number | null, tuningWeightingBlueWeighting: number | null, motionBlurEnableMotionBlur: boolean | null, motionBlurShutterControl: number | null, motionBlurShutterAngle: number | null, motionBlurShutterSamples: number | null, matteLayer: number | null, matteChannel: number | null, warpLayer: number | null, show: number | null, sourceCropsLeftCrop: number | null, sourceCropsRightCrop: number | null, sourceCropsBottomCrop: number | null, sourceCropsTopCrop: number | null): Effect;
    /**
     * Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Timewarp` Time effect.
     *
     * @returns The configured effect model
     */
    static createTimewarp(options: CreateTimewarpOptions): Effect;
    /**
     * Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Timewarp` Time effect.
     *
     * @returns The configured effect model
     */
    static createTimewarp(...args: unknown[]): Effect {
        const options: CreateTimewarpOptions =
            args.length === 1 && isCreateTimewarpOptions(args[0])
            ? args[0]
            : args.length === 28
            ? ({ method: args[0], adjustTimeBy: args[1], speed: args[2], sourceFrame: args[3], tuningVectorDetail: args[4], tuningSmoothingGlobalSmoothness: args[5], tuningSmoothingLocalSmoothness: args[6], tuningSmoothingSmoothingIterations: args[7], tuningBuildFromOneImage: args[8], tuningCorrectLuminanceChanges: args[9], tuningFiltering: args[10], tuningErrorThreshold: args[11], tuningBlockSize: args[12], tuningWeightingRedWeighting: args[13], tuningWeightingGreenWeighting: args[14], tuningWeightingBlueWeighting: args[15], motionBlurEnableMotionBlur: args[16], motionBlurShutterControl: args[17], motionBlurShutterAngle: args[18], motionBlurShutterSamples: args[19], matteLayer: args[20], matteChannel: args[21], warpLayer: args[22], show: args[23], sourceCropsLeftCrop: args[24], sourceCropsRightCrop: args[25], sourceCropsBottomCrop: args[26], sourceCropsTopCrop: args[27] } as CreateTimewarpOptions)
            : (() => {
                  throw new TypeError(`createTimewarp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimeEffectsAPI(this.configuration).createTimewarp(options));
    }
}
