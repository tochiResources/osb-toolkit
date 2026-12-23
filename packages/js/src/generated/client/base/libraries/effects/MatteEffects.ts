import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { MatteEffectsAPI } from '../../../../api/effects/MatteEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateMatteChokerOptions, CreateObjectMatteOptions, CreateRefineHardMatteOptions, CreateRefineSoftMatteOptions, CreateRotoBrushRefineEdgeOptions, CreateSimpleChokerOptions, CreateTrackedShapeMatteOptions } from '../../../options';
import { isCreateMatteChokerOptions, isCreateObjectMatteOptions, isCreateRefineHardMatteOptions, isCreateRefineSoftMatteOptions, isCreateRotoBrushRefineEdgeOptions, isCreateSimpleChokerOptions, isCreateTrackedShapeMatteOptions } from '../../../options';

/**
 * The stateless osbClient `MatteEffects` base client.
 */
export abstract class MatteEffects {
    /** The stateless native bridge configuration resolved by the `MatteEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `MatteEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `MatteEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `MatteEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param geometricSoftness1 Geometric Softness 1 [range 0..1000].
     * @param choke1 Choke 1 [range -127..127].
     * @param grayLevelSoftness1 Gray Level Softness 1 [range 0..100].
     * @param geometricSoftness2 Geometric Softness 2 [range 0..1000].
     * @param choke2 Choke 2 [range -127..127].
     * @param grayLevelSoftness2 Gray Level Softness 2 [range 0..100].
     * @param iterations Iterations [range 1..100].
     *
     * @returns The configured effect model
     */
    static createMatteChoker(geometricSoftness1: number | null, choke1: number | null, grayLevelSoftness1: number | null, geometricSoftness2: number | null, choke2: number | null, grayLevelSoftness2: number | null, iterations: number | null): Effect;
    /**
     * Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Matte Choker` Matte effect.
     *
     * @returns The configured effect model
     */
    static createMatteChoker(options: CreateMatteChokerOptions): Effect;
    /**
     * Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Matte Choker` Matte effect.
     *
     * @returns The configured effect model
     */
    static createMatteChoker(...args: unknown[]): Effect {
        const options: CreateMatteChokerOptions =
            args.length === 1 && isCreateMatteChokerOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ geometricSoftness1: args[0], choke1: args[1], grayLevelSoftness1: args[2], geometricSoftness2: args[3], choke2: args[4], grayLevelSoftness2: args[5], iterations: args[6] } as CreateMatteChokerOptions)
            : (() => {
                  throw new TypeError(`createMatteChoker: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MatteEffectsAPI(this.configuration).createMatteChoker(options));
    }

    /**
     * Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param objectPoint Object Point.
     * @param useBox Use Box.
     * @param boxTopLeft Box Top Left.
     * @param boxBottomRight Box Bottom Right.
     * @param objectTrackingTrackObject Track Object.
     * @param objectTrackingReferenceFrame Reference Frame.
     * @param objectTrackingFramesBefore Frames Before [range 0..600].
     * @param objectTrackingFramesAfter Frames After [range 0..600].
     * @param objectMatteFeather Feather [range 0..100].
     * @param objectMatteContrast Contrast [range 0..100].
     * @param objectMatteShiftEdge Shift Edge [range -100..100].
     * @param invert Invert.
     * @param view View (0: Final Output, 1: Matte).
     *
     * @returns The configured effect model
     */
    static createObjectMatte(objectPoint: Vector2 | null, useBox: boolean | null, boxTopLeft: Vector2 | null, boxBottomRight: Vector2 | null, objectTrackingTrackObject: boolean | null, objectTrackingReferenceFrame: number | null, objectTrackingFramesBefore: number | null, objectTrackingFramesAfter: number | null, objectMatteFeather: number | null, objectMatteContrast: number | null, objectMatteShiftEdge: number | null, invert: boolean | null, view: number | null): Effect;
    /**
     * Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Object Matte` Matte effect.
     *
     * @returns The configured effect model
     */
    static createObjectMatte(options: CreateObjectMatteOptions): Effect;
    /**
     * Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Object Matte` Matte effect.
     *
     * @returns The configured effect model
     */
    static createObjectMatte(...args: unknown[]): Effect {
        const options: CreateObjectMatteOptions =
            args.length === 1 && isCreateObjectMatteOptions(args[0])
            ? args[0]
            : args.length === 13
            ? ({ objectPoint: args[0], useBox: args[1], boxTopLeft: args[2], boxBottomRight: args[3], objectTrackingTrackObject: args[4], objectTrackingReferenceFrame: args[5], objectTrackingFramesBefore: args[6], objectTrackingFramesAfter: args[7], objectMatteFeather: args[8], objectMatteContrast: args[9], objectMatteShiftEdge: args[10], invert: args[11], view: args[12] } as CreateObjectMatteOptions)
            : (() => {
                  throw new TypeError(`createObjectMatte: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MatteEffectsAPI(this.configuration).createObjectMatte(options));
    }

    /**
     * Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param smooth Smooth [range 0..100].
     * @param feather Feather [range 0..100].
     * @param choke Choke [range -100..100].
     * @param reduceChatter Reduce Chatter [range 0..100].
     * @param useMotionBlur Use Motion Blur.
     * @param motionBlurMotionBlurSamples Motion Blur Samples [range 1..64].
     * @param motionBlurShutterAngle Shutter Angle [range 0..720].
     * @param motionBlurHigherQuality Higher Quality.
     * @param decontaminate Decontaminate Edge Colors.
     * @param decontaminationAmount Decontamination Amount [range 0..100].
     * @param extendWhereSmoothed Extend Where Smoothed.
     * @param increaseDecontaminationRadius Increase Decontamination Radius [range 0..100].
     * @param viewDecontaminationMap View Decontamination Map.
     * @param radius Additional Edge Radius [range 1..200].
     * @param alphaContrast Alpha Contrast [range 100..1000].
     * @param invert Invert.
     *
     * @returns The configured effect model
     */
    static createRefineHardMatte(smooth: number | null, feather: number | null, choke: number | null, reduceChatter: number | null, useMotionBlur: boolean | null, motionBlurMotionBlurSamples: number | null, motionBlurShutterAngle: number | null, motionBlurHigherQuality: boolean | null, decontaminate: boolean | null, decontaminationAmount: number | null, extendWhereSmoothed: boolean | null, increaseDecontaminationRadius: number | null, viewDecontaminationMap: boolean | null, radius: number | null, alphaContrast: number | null, invert: boolean | null): Effect;
    /**
     * Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Refine Hard Matte` Matte effect.
     *
     * @returns The configured effect model
     */
    static createRefineHardMatte(options: CreateRefineHardMatteOptions): Effect;
    /**
     * Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Refine Hard Matte` Matte effect.
     *
     * @returns The configured effect model
     */
    static createRefineHardMatte(...args: unknown[]): Effect {
        const options: CreateRefineHardMatteOptions =
            args.length === 1 && isCreateRefineHardMatteOptions(args[0])
            ? args[0]
            : args.length === 16
            ? ({ smooth: args[0], feather: args[1], choke: args[2], reduceChatter: args[3], useMotionBlur: args[4], motionBlurMotionBlurSamples: args[5], motionBlurShutterAngle: args[6], motionBlurHigherQuality: args[7], decontaminate: args[8], decontaminationAmount: args[9], extendWhereSmoothed: args[10], increaseDecontaminationRadius: args[11], viewDecontaminationMap: args[12], radius: args[13], alphaContrast: args[14], invert: args[15] } as CreateRefineHardMatteOptions)
            : (() => {
                  throw new TypeError(`createRefineHardMatte: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MatteEffectsAPI(this.configuration).createRefineHardMatte(options));
    }

    /**
     * Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param calculateEdgeDetails Calculate Edge Details.
     * @param radius Additional Edge Radius [range 1..200].
     * @param viewEdgeRegion View Edge Region.
     * @param smooth Smooth [range 0..100].
     * @param feather Feather [range 0..100].
     * @param contrast Contrast [range 0..100].
     * @param shiftEdge Shift Edge [range -100..100].
     * @param chatterReduction Chatter Reduction [range 1..4].
     * @param reduceChatter Reduce Chatter [range 0..100].
     * @param useMotionBlur Use Motion Blur.
     * @param motionBlurMotionBlurSamples Motion Blur Samples [range 1..64].
     * @param motionBlurShutterAngle Shutter Angle [range 0..720].
     * @param motionBlurHigherQuality Higher Quality.
     * @param decontaminate Decontaminate Edge Colors.
     * @param decontaminationDecontaminationAmount Decontamination Amount [range 0..100].
     * @param decontaminationExtendWhereSmoothed Extend Where Smoothed.
     * @param decontaminationIncreaseDecontaminationRadius Increase Decontamination Radius [range 0..100].
     * @param decontaminationViewDecontaminationMap View Decontamination Map.
     * @param invert Invert.
     *
     * @returns The configured effect model
     */
    static createRefineSoftMatte(calculateEdgeDetails: boolean | null, radius: number | null, viewEdgeRegion: boolean | null, smooth: number | null, feather: number | null, contrast: number | null, shiftEdge: number | null, chatterReduction: number | null, reduceChatter: number | null, useMotionBlur: boolean | null, motionBlurMotionBlurSamples: number | null, motionBlurShutterAngle: number | null, motionBlurHigherQuality: boolean | null, decontaminate: boolean | null, decontaminationDecontaminationAmount: number | null, decontaminationExtendWhereSmoothed: boolean | null, decontaminationIncreaseDecontaminationRadius: number | null, decontaminationViewDecontaminationMap: boolean | null, invert: boolean | null): Effect;
    /**
     * Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Refine Soft Matte` Matte effect.
     *
     * @returns The configured effect model
     */
    static createRefineSoftMatte(options: CreateRefineSoftMatteOptions): Effect;
    /**
     * Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Refine Soft Matte` Matte effect.
     *
     * @returns The configured effect model
     */
    static createRefineSoftMatte(...args: unknown[]): Effect {
        const options: CreateRefineSoftMatteOptions =
            args.length === 1 && isCreateRefineSoftMatteOptions(args[0])
            ? args[0]
            : args.length === 19
            ? ({ calculateEdgeDetails: args[0], radius: args[1], viewEdgeRegion: args[2], smooth: args[3], feather: args[4], contrast: args[5], shiftEdge: args[6], chatterReduction: args[7], reduceChatter: args[8], useMotionBlur: args[9], motionBlurMotionBlurSamples: args[10], motionBlurShutterAngle: args[11], motionBlurHigherQuality: args[12], decontaminate: args[13], decontaminationDecontaminationAmount: args[14], decontaminationExtendWhereSmoothed: args[15], decontaminationIncreaseDecontaminationRadius: args[16], decontaminationViewDecontaminationMap: args[17], invert: args[18] } as CreateRefineSoftMatteOptions)
            : (() => {
                  throw new TypeError(`createRefineSoftMatte: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MatteEffectsAPI(this.configuration).createRefineSoftMatte(options));
    }

    /**
     * Create a configured `Roto Brush & Refine Edge` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param version Version (0: 1.0, 1: 2.0, 2: 3.0).
     * @param quality Quality (0: Standard, 1: Best).
     * @param rotoBrushPropagationSearchRadius Search Radius [range 0..100].
     * @param rotoBrushPropagationMotionThreshold Motion Threshold [range 0..100].
     * @param rotoBrushPropagationMotionDamping Motion Damping [range 0..100].
     * @param rotoBrushPropagationViewSearchRegion View Search Region.
     * @param rotoBrushMatteFeather Feather [range 0..100].
     * @param rotoBrushMatteContrast Contrast [range 0..100].
     * @param rotoBrushMatteShiftEdge Shift Edge [range -100..100].
     * @param rotoBrushMatteReduceChatter Reduce Chatter [range 0..100].
     * @param rotoBrushMatteObject Show Object [range 0..32].
     * @param refineEdgeMatteSmooth Smooth [range 0..100].
     * @param refineEdgeMatteFeather Feather [range 0..100].
     * @param refineEdgeMatteContrast Contrast [range 0..100].
     * @param refineEdgeMatteShiftEdge Shift Edge [range -100..100].
     * @param refineEdgeMatteReduceChatter Reduce Chatter [range 0..100].
     * @param refineEdgeMatteUseMotionBlur Use Motion Blur.
     * @param refineEdgeMatteMotionBlurMotionBlurSamples Samples [range 1..64].
     * @param refineEdgeMatteMotionBlurShutterAngle Shutter Angle [range 0..720].
     * @param refineEdgeMatteMotionBlurHigherQuality Higher Quality.
     * @param refineEdgeMatteDecontaminateEdgeColors Decontaminate Edge Colors.
     * @param refineEdgeMatteDecontaminationDecontaminationAmount Decontamination Amount [range 0..100].
     * @param refineEdgeMatteDecontaminationExtendWhereSmoothed Extend Where Smoothed.
     * @param refineEdgeMatteDecontaminationIncreaseDecontaminationRadius Increase Decontamination Radius [range 0..100].
     * @param refineEdgeMatteDecontaminationViewDecontaminationMap View Decontamination Map.
     *
     * @returns The configured effect model
     */
    static createRotoBrushRefineEdge(version: number | null, quality: number | null, rotoBrushPropagationSearchRadius: number | null, rotoBrushPropagationMotionThreshold: number | null, rotoBrushPropagationMotionDamping: number | null, rotoBrushPropagationViewSearchRegion: boolean | null, rotoBrushMatteFeather: number | null, rotoBrushMatteContrast: number | null, rotoBrushMatteShiftEdge: number | null, rotoBrushMatteReduceChatter: number | null, rotoBrushMatteObject: number | null, refineEdgeMatteSmooth: number | null, refineEdgeMatteFeather: number | null, refineEdgeMatteContrast: number | null, refineEdgeMatteShiftEdge: number | null, refineEdgeMatteReduceChatter: number | null, refineEdgeMatteUseMotionBlur: boolean | null, refineEdgeMatteMotionBlurMotionBlurSamples: number | null, refineEdgeMatteMotionBlurShutterAngle: number | null, refineEdgeMatteMotionBlurHigherQuality: boolean | null, refineEdgeMatteDecontaminateEdgeColors: boolean | null, refineEdgeMatteDecontaminationDecontaminationAmount: number | null, refineEdgeMatteDecontaminationExtendWhereSmoothed: boolean | null, refineEdgeMatteDecontaminationIncreaseDecontaminationRadius: number | null, refineEdgeMatteDecontaminationViewDecontaminationMap: boolean | null): Effect;
    /**
     * Create a configured `Roto Brush & Refine Edge` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Roto Brush & Refine Edge` Matte effect.
     *
     * @returns The configured effect model
     */
    static createRotoBrushRefineEdge(options: CreateRotoBrushRefineEdgeOptions): Effect;
    /**
     * Create a configured `Roto Brush & Refine Edge` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Roto Brush & Refine Edge` Matte effect.
     *
     * @returns The configured effect model
     */
    static createRotoBrushRefineEdge(...args: unknown[]): Effect {
        const options: CreateRotoBrushRefineEdgeOptions =
            args.length === 1 && isCreateRotoBrushRefineEdgeOptions(args[0])
            ? args[0]
            : args.length === 25
            ? ({ version: args[0], quality: args[1], rotoBrushPropagationSearchRadius: args[2], rotoBrushPropagationMotionThreshold: args[3], rotoBrushPropagationMotionDamping: args[4], rotoBrushPropagationViewSearchRegion: args[5], rotoBrushMatteFeather: args[6], rotoBrushMatteContrast: args[7], rotoBrushMatteShiftEdge: args[8], rotoBrushMatteReduceChatter: args[9], rotoBrushMatteObject: args[10], refineEdgeMatteSmooth: args[11], refineEdgeMatteFeather: args[12], refineEdgeMatteContrast: args[13], refineEdgeMatteShiftEdge: args[14], refineEdgeMatteReduceChatter: args[15], refineEdgeMatteUseMotionBlur: args[16], refineEdgeMatteMotionBlurMotionBlurSamples: args[17], refineEdgeMatteMotionBlurShutterAngle: args[18], refineEdgeMatteMotionBlurHigherQuality: args[19], refineEdgeMatteDecontaminateEdgeColors: args[20], refineEdgeMatteDecontaminationDecontaminationAmount: args[21], refineEdgeMatteDecontaminationExtendWhereSmoothed: args[22], refineEdgeMatteDecontaminationIncreaseDecontaminationRadius: args[23], refineEdgeMatteDecontaminationViewDecontaminationMap: args[24] } as CreateRotoBrushRefineEdgeOptions)
            : (() => {
                  throw new TypeError(`createRotoBrushRefineEdge: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MatteEffectsAPI(this.configuration).createRotoBrushRefineEdge(options));
    }

    /**
     * Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Final Output, 1: Matte).
     * @param chokeMatte Choke Matte [range -100..100].
     *
     * @returns The configured effect model
     */
    static createSimpleChoker(view: number | null, chokeMatte: number | null): Effect;
    /**
     * Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Simple Choker` Matte effect.
     *
     * @returns The configured effect model
     */
    static createSimpleChoker(options: CreateSimpleChokerOptions): Effect;
    /**
     * Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Simple Choker` Matte effect.
     *
     * @returns The configured effect model
     */
    static createSimpleChoker(...args: unknown[]): Effect {
        const options: CreateSimpleChokerOptions =
            args.length === 1 && isCreateSimpleChokerOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ view: args[0], chokeMatte: args[1] } as CreateSimpleChokerOptions)
            : (() => {
                  throw new TypeError(`createSimpleChoker: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MatteEffectsAPI(this.configuration).createSimpleChoker(options));
    }

    /**
     * Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param blendMode Blend mode (0: Add, 1: Subtract, 2: Intersect, 3: Difference).
     * @param invert Invert.
     * @param renderEdgeWidth Render edge width.
     * @param renderType Render type (0: Shape cutout, 1: Color composite, 2: Color shape cutout).
     * @param shapeColour Shape colour.
     * @param opacity Opacity [range 0..100].
     *
     * @returns The configured effect model
     */
    static createTrackedShapeMatte(blendMode: number | null, invert: boolean | null, renderEdgeWidth: boolean | null, renderType: number | null, shapeColour: Color4 | null, opacity: number | null): Effect;
    /**
     * Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tracked Shape Matte` Matte effect.
     *
     * @returns The configured effect model
     */
    static createTrackedShapeMatte(options: CreateTrackedShapeMatteOptions): Effect;
    /**
     * Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tracked Shape Matte` Matte effect.
     *
     * @returns The configured effect model
     */
    static createTrackedShapeMatte(...args: unknown[]): Effect {
        const options: CreateTrackedShapeMatteOptions =
            args.length === 1 && isCreateTrackedShapeMatteOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ blendMode: args[0], invert: args[1], renderEdgeWidth: args[2], renderType: args[3], shapeColour: args[4], opacity: args[5] } as CreateTrackedShapeMatteOptions)
            : (() => {
                  throw new TypeError(`createTrackedShapeMatte: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MatteEffectsAPI(this.configuration).createTrackedShapeMatte(options));
    }
}
