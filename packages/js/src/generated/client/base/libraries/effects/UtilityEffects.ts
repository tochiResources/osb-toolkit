import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { UtilityEffectsAPI } from '../../../../api/effects/UtilityEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateApplyColorLUTOptions, CreateCineonConverterOptions, CreateColorProfileConverterOptions, CreateFaceMeasurementsOptions, CreateFaceTrackPointsOptions, CreateGrowBoundsOptions, CreateHDRCompanderOptions, CreateHDRHighlightCompressionOptions, CreateOutOfRangeDisplayOptions } from '../../../options';
import { isCreateApplyColorLUTOptions, isCreateCineonConverterOptions, isCreateColorProfileConverterOptions, isCreateFaceMeasurementsOptions, isCreateFaceTrackPointsOptions, isCreateGrowBoundsOptions, isCreateHDRCompanderOptions, isCreateHDRHighlightCompressionOptions, isCreateOutOfRangeDisplayOptions } from '../../../options';

/**
 * The stateless osbClient `UtilityEffects` base client.
 */
export abstract class UtilityEffects {
    /** The stateless native bridge configuration resolved by the `UtilityEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `UtilityEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `UtilityEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `UtilityEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param lut LUT.
     *
     * @returns The configured effect model
     */
    static createApplyColorLUT(lut: string | null): Effect;
    /**
     * Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Apply Color LUT` Utility effect.
     *
     * @returns The configured effect model
     */
    static createApplyColorLUT(options: CreateApplyColorLUTOptions): Effect;
    /**
     * Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Apply Color LUT` Utility effect.
     *
     * @returns The configured effect model
     */
    static createApplyColorLUT(...args: unknown[]): Effect {
        const options: CreateApplyColorLUTOptions =
            args.length === 1 && isCreateApplyColorLUTOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ lut: args[0] } as CreateApplyColorLUTOptions)
            : (() => {
                  throw new TypeError(`createApplyColorLUT: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new UtilityEffectsAPI(this.configuration).createApplyColorLUT(options));
    }

    /**
     * Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param conversionType Conversion Type (0: Linear to Log, 1: Log to Linear, 2: Log to Log).
     * @param tenBitBlackPoint 10 Bit Black Point [range 0..1023].
     * @param internalBlackPoint Internal Black Point [range -1..2].
     * @param tenBitWhitePoint 10 Bit White Point [range 0..1023].
     * @param internalWhitePoint Internal White Point [range -1..2].
     * @param gamma Gamma [range 0.05..5].
     * @param highlightRolloff Highlight Rolloff [range 0..100].
     *
     * @returns The configured effect model
     */
    static createCineonConverter(conversionType: number | null, tenBitBlackPoint: number | null, internalBlackPoint: number | null, tenBitWhitePoint: number | null, internalWhitePoint: number | null, gamma: number | null, highlightRolloff: number | null): Effect;
    /**
     * Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cineon Converter` Utility effect.
     *
     * @returns The configured effect model
     */
    static createCineonConverter(options: CreateCineonConverterOptions): Effect;
    /**
     * Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cineon Converter` Utility effect.
     *
     * @returns The configured effect model
     */
    static createCineonConverter(...args: unknown[]): Effect {
        const options: CreateCineonConverterOptions =
            args.length === 1 && isCreateCineonConverterOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ conversionType: args[0], tenBitBlackPoint: args[1], internalBlackPoint: args[2], tenBitWhitePoint: args[3], internalWhitePoint: args[4], gamma: args[5], highlightRolloff: args[6] } as CreateCineonConverterOptions)
            : (() => {
                  throw new TypeError(`createCineonConverter: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new UtilityEffectsAPI(this.configuration).createCineonConverter(options));
    }

    /**
     * Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param inputProfile Input Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
     * @param linearizeInputProfile Linearize Input Profile.
     * @param outputProfile Output Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
     * @param linearizeOutputProfile Linearize Output Profile.
     * @param intent Intent (0: Perceptual, 1: Relative Colorimetric, 2: Saturation, 3: Absolute Colorimetric).
     * @param useBlackPointCompensation Use Black Point Compensation.
     * @param sceneRefCompensation Scene-ref. Profile Compensation (0: On, 1: Off, 2: Use Project Setting).
     *
     * @returns The configured effect model
     */
    static createColorProfileConverter(inputProfile: number | null, linearizeInputProfile: boolean | null, outputProfile: number | null, linearizeOutputProfile: boolean | null, intent: number | null, useBlackPointCompensation: boolean | null, sceneRefCompensation: number | null): Effect;
    /**
     * Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Profile Converter` Utility effect.
     *
     * @returns The configured effect model
     */
    static createColorProfileConverter(options: CreateColorProfileConverterOptions): Effect;
    /**
     * Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Profile Converter` Utility effect.
     *
     * @returns The configured effect model
     */
    static createColorProfileConverter(...args: unknown[]): Effect {
        const options: CreateColorProfileConverterOptions =
            args.length === 1 && isCreateColorProfileConverterOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ inputProfile: args[0], linearizeInputProfile: args[1], outputProfile: args[2], linearizeOutputProfile: args[3], intent: args[4], useBlackPointCompensation: args[5], sceneRefCompensation: args[6] } as CreateColorProfileConverterOptions)
            : (() => {
                  throw new TypeError(`createColorProfileConverter: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new UtilityEffectsAPI(this.configuration).createColorProfileConverter(options));
    }

    /**
     * Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param headPositionX Head Position X [range -100000..100000].
     * @param headPositionY Head Position Y [range -100000..100000].
     * @param headScale Head Scale [range -100000..100000].
     * @param headOrientationX Head Orientation X [range -180..180].
     * @param headOrientationY Head Orientation Y [range -180..180].
     * @param headOrientationZ Head Orientation Z [range -180..180].
     * @param leftEyeOpenness Left Eye Openness [range -100000..100000].
     * @param rightEyeOpenness Right Eye Openness [range -100000..100000].
     * @param leftEyebrowRaise Left Eyebrow Distance from Eye [range -100000..100000].
     * @param rightEyebrowRaise Right Eyebrow Distance from Eye [range -100000..100000].
     * @param mouthOpenness Mouth Openness [range -100000..100000].
     * @param mouthWidth Mouth Width [range -100000..100000].
     * @param mouthOffsetX Mouth Offset X [range -100000..100000].
     * @param mouthOffsetY Mouth Offset Y [range -100000..100000].
     *
     * @returns The configured effect model
     */
    static createFaceMeasurements(headPositionX: number | null, headPositionY: number | null, headScale: number | null, headOrientationX: number | null, headOrientationY: number | null, headOrientationZ: number | null, leftEyeOpenness: number | null, rightEyeOpenness: number | null, leftEyebrowRaise: number | null, rightEyebrowRaise: number | null, mouthOpenness: number | null, mouthWidth: number | null, mouthOffsetX: number | null, mouthOffsetY: number | null): Effect;
    /**
     * Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Face Measurements` Utility effect.
     *
     * @returns The configured effect model
     */
    static createFaceMeasurements(options: CreateFaceMeasurementsOptions): Effect;
    /**
     * Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Face Measurements` Utility effect.
     *
     * @returns The configured effect model
     */
    static createFaceMeasurements(...args: unknown[]): Effect {
        const options: CreateFaceMeasurementsOptions =
            args.length === 1 && isCreateFaceMeasurementsOptions(args[0])
            ? args[0]
            : args.length === 14
            ? ({ headPositionX: args[0], headPositionY: args[1], headScale: args[2], headOrientationX: args[3], headOrientationY: args[4], headOrientationZ: args[5], leftEyeOpenness: args[6], rightEyeOpenness: args[7], leftEyebrowRaise: args[8], rightEyebrowRaise: args[9], mouthOpenness: args[10], mouthWidth: args[11], mouthOffsetX: args[12], mouthOffsetY: args[13] } as CreateFaceMeasurementsOptions)
            : (() => {
                  throw new TypeError(`createFaceMeasurements: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new UtilityEffectsAPI(this.configuration).createFaceMeasurements(options));
    }

    /**
     * Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param leftEyebrowInner Left Eyebrow Inner.
     * @param leftEyebrowMiddle Left Eyebrow Middle.
     * @param leftEyebrowOuter Left Eyebrow Outer.
     * @param rightEyebrowInner Right Eyebrow Inner.
     * @param rightEyebrowMiddle Right Eyebrow Middle.
     * @param rightEyebrowOuter Right Eyebrow Outer.
     * @param leftEyeInner Left Eye Inner.
     * @param leftEyeOuter Left Eye Outer.
     * @param leftEyeTop Left Eye Top.
     * @param leftEyeBottom Left Eye Bottom.
     * @param leftPupil Left Pupil.
     * @param rightEyeInner Right Eye Inner.
     * @param rightEyeOuter Right Eye Outer.
     * @param rightEyeTop Right Eye Top.
     * @param rightEyeBottom Right Eye Bottom.
     * @param rightPupil Right Pupil.
     * @param noseTip Nose Tip.
     * @param leftNostril Left Nostril.
     * @param rightNostril Right Nostril.
     * @param mouthLeft Mouth Left.
     * @param mouthRight Mouth Right.
     * @param mouthTop Mouth Top.
     * @param mouthBottom Mouth Bottom.
     * @param chin Chin.
     * @param leftJaw Left Jaw.
     * @param rightJaw Right Jaw.
     *
     * @returns The configured effect model
     */
    static createFaceTrackPoints(leftEyebrowInner: Vector2 | null, leftEyebrowMiddle: Vector2 | null, leftEyebrowOuter: Vector2 | null, rightEyebrowInner: Vector2 | null, rightEyebrowMiddle: Vector2 | null, rightEyebrowOuter: Vector2 | null, leftEyeInner: Vector2 | null, leftEyeOuter: Vector2 | null, leftEyeTop: Vector2 | null, leftEyeBottom: Vector2 | null, leftPupil: Vector2 | null, rightEyeInner: Vector2 | null, rightEyeOuter: Vector2 | null, rightEyeTop: Vector2 | null, rightEyeBottom: Vector2 | null, rightPupil: Vector2 | null, noseTip: Vector2 | null, leftNostril: Vector2 | null, rightNostril: Vector2 | null, mouthLeft: Vector2 | null, mouthRight: Vector2 | null, mouthTop: Vector2 | null, mouthBottom: Vector2 | null, chin: Vector2 | null, leftJaw: Vector2 | null, rightJaw: Vector2 | null): Effect;
    /**
     * Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Face Track Points` Utility effect.
     *
     * @returns The configured effect model
     */
    static createFaceTrackPoints(options: CreateFaceTrackPointsOptions): Effect;
    /**
     * Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Face Track Points` Utility effect.
     *
     * @returns The configured effect model
     */
    static createFaceTrackPoints(...args: unknown[]): Effect {
        const options: CreateFaceTrackPointsOptions =
            args.length === 1 && isCreateFaceTrackPointsOptions(args[0])
            ? args[0]
            : args.length === 26
            ? ({ leftEyebrowInner: args[0], leftEyebrowMiddle: args[1], leftEyebrowOuter: args[2], rightEyebrowInner: args[3], rightEyebrowMiddle: args[4], rightEyebrowOuter: args[5], leftEyeInner: args[6], leftEyeOuter: args[7], leftEyeTop: args[8], leftEyeBottom: args[9], leftPupil: args[10], rightEyeInner: args[11], rightEyeOuter: args[12], rightEyeTop: args[13], rightEyeBottom: args[14], rightPupil: args[15], noseTip: args[16], leftNostril: args[17], rightNostril: args[18], mouthLeft: args[19], mouthRight: args[20], mouthTop: args[21], mouthBottom: args[22], chin: args[23], leftJaw: args[24], rightJaw: args[25] } as CreateFaceTrackPointsOptions)
            : (() => {
                  throw new TypeError(`createFaceTrackPoints: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new UtilityEffectsAPI(this.configuration).createFaceTrackPoints(options));
    }

    /**
     * Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param pixels Pixels [range 0..4000].
     *
     * @returns The configured effect model
     */
    static createGrowBounds(pixels: number | null): Effect;
    /**
     * Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Grow Bounds` Utility effect.
     *
     * @returns The configured effect model
     */
    static createGrowBounds(options: CreateGrowBoundsOptions): Effect;
    /**
     * Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Grow Bounds` Utility effect.
     *
     * @returns The configured effect model
     */
    static createGrowBounds(...args: unknown[]): Effect {
        const options: CreateGrowBoundsOptions =
            args.length === 1 && isCreateGrowBoundsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ pixels: args[0] } as CreateGrowBoundsOptions)
            : (() => {
                  throw new TypeError(`createGrowBounds: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new UtilityEffectsAPI(this.configuration).createGrowBounds(options));
    }

    /**
     * Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param mode Mode (0: Compress Range, 1: Expand Range).
     * @param gain Gain [range 1..100].
     * @param gamma Gamma [range 0.1..10].
     *
     * @returns The configured effect model
     */
    static createHDRCompander(mode: number | null, gain: number | null, gamma: number | null): Effect;
    /**
     * Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `HDR Compander` Utility effect.
     *
     * @returns The configured effect model
     */
    static createHDRCompander(options: CreateHDRCompanderOptions): Effect;
    /**
     * Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `HDR Compander` Utility effect.
     *
     * @returns The configured effect model
     */
    static createHDRCompander(...args: unknown[]): Effect {
        const options: CreateHDRCompanderOptions =
            args.length === 1 && isCreateHDRCompanderOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ mode: args[0], gain: args[1], gamma: args[2] } as CreateHDRCompanderOptions)
            : (() => {
                  throw new TypeError(`createHDRCompander: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new UtilityEffectsAPI(this.configuration).createHDRCompander(options));
    }

    /**
     * Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount [range 0..100].
     *
     * @returns The configured effect model
     */
    static createHDRHighlightCompression(amount: number | null): Effect;
    /**
     * Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `HDR Highlight Compression` Utility effect.
     *
     * @returns The configured effect model
     */
    static createHDRHighlightCompression(options: CreateHDRHighlightCompressionOptions): Effect;
    /**
     * Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `HDR Highlight Compression` Utility effect.
     *
     * @returns The configured effect model
     */
    static createHDRHighlightCompression(...args: unknown[]): Effect {
        const options: CreateHDRHighlightCompressionOptions =
            args.length === 1 && isCreateHDRHighlightCompressionOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ amount: args[0] } as CreateHDRHighlightCompressionOptions)
            : (() => {
                  throw new TypeError(`createHDRHighlightCompression: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new UtilityEffectsAPI(this.configuration).createHDRHighlightCompression(options));
    }

    /**
     * Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param channel Channel (0: Max RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha, 5: Luminance).
     * @param highlightColor Highlight Color.
     *
     * @returns The configured effect model
     */
    static createOutOfRangeDisplay(channel: number | null, highlightColor: Color4 | null): Effect;
    /**
     * Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Out-of-Range Display` Utility effect.
     *
     * @returns The configured effect model
     */
    static createOutOfRangeDisplay(options: CreateOutOfRangeDisplayOptions): Effect;
    /**
     * Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Out-of-Range Display` Utility effect.
     *
     * @returns The configured effect model
     */
    static createOutOfRangeDisplay(...args: unknown[]): Effect {
        const options: CreateOutOfRangeDisplayOptions =
            args.length === 1 && isCreateOutOfRangeDisplayOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ channel: args[0], highlightColor: args[1] } as CreateOutOfRangeDisplayOptions)
            : (() => {
                  throw new TypeError(`createOutOfRangeDisplay: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new UtilityEffectsAPI(this.configuration).createOutOfRangeDisplay(options));
    }
}
