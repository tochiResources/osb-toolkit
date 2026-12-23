import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { ObsoleteEffectsAPI } from '../../../../api/effects/ObsoleteEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateBasic3DOptions, CreateBasicTextOptions, CreateColorKeyOptions, CreateGaussianBlurLegacyOptions, CreateLightningOptions, CreateLumaKeyOptions, CreatePathTextOptions, CreateReduceInterlaceFlickerOptions, CreateSpillSuppressorOptions } from '../../../options';
import { isCreateBasic3DOptions, isCreateBasicTextOptions, isCreateColorKeyOptions, isCreateGaussianBlurLegacyOptions, isCreateLightningOptions, isCreateLumaKeyOptions, isCreatePathTextOptions, isCreateReduceInterlaceFlickerOptions, isCreateSpillSuppressorOptions } from '../../../options';

/**
 * The stateless osbClient `ObsoleteEffects` base client.
 */
export abstract class ObsoleteEffects {
    /** The stateless native bridge configuration resolved by the `ObsoleteEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `ObsoleteEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `ObsoleteEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `ObsoleteEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param swivel Swivel.
     * @param tilt Tilt.
     * @param distanceToImage Distance to Image [range -1000..30000].
     * @param specularHighlight Specular Highlight.
     * @param previewDrawPreviewWireframe Draw Preview Wireframe.
     *
     * @returns The configured effect model
     */
    static createBasic3D(swivel: number | null, tilt: number | null, distanceToImage: number | null, specularHighlight: boolean | null, previewDrawPreviewWireframe: boolean | null): Effect;
    /**
     * Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Basic 3D` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createBasic3D(options: CreateBasic3DOptions): Effect;
    /**
     * Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Basic 3D` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createBasic3D(...args: unknown[]): Effect {
        const options: CreateBasic3DOptions =
            args.length === 1 && isCreateBasic3DOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ swivel: args[0], tilt: args[1], distanceToImage: args[2], specularHighlight: args[3], previewDrawPreviewWireframe: args[4] } as CreateBasic3DOptions)
            : (() => {
                  throw new TypeError(`createBasic3D: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ObsoleteEffectsAPI(this.configuration).createBasic3D(options));
    }

    /**
     * Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param text Text.
     * @param alignment Alignment (0: Left, 1: Center, 2: Right).
     * @param position Position.
     * @param fillAndStrokeDisplayOptions Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
     * @param fillAndStrokeFillColor Fill Color.
     * @param fillAndStrokeStrokeColor Stroke Color.
     * @param fillAndStrokeStrokeWidth Stroke Width [range 0..50].
     * @param size Size [range 0..512].
     * @param tracking Tracking [range -100..100].
     * @param lineSpacing Line Spacing [range 0..1000].
     * @param compositeOnOriginal Composite On Original.
     *
     * @returns The configured effect model
     */
    static createBasicText(text: string | null, alignment: number | null, position: Vector2 | null, fillAndStrokeDisplayOptions: number | null, fillAndStrokeFillColor: Color4 | null, fillAndStrokeStrokeColor: Color4 | null, fillAndStrokeStrokeWidth: number | null, size: number | null, tracking: number | null, lineSpacing: number | null, compositeOnOriginal: boolean | null): Effect;
    /**
     * Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Basic Text` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createBasicText(options: CreateBasicTextOptions): Effect;
    /**
     * Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Basic Text` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createBasicText(...args: unknown[]): Effect {
        const options: CreateBasicTextOptions =
            args.length === 1 && isCreateBasicTextOptions(args[0])
            ? args[0]
            : args.length === 11
            ? ({ text: args[0], alignment: args[1], position: args[2], fillAndStrokeDisplayOptions: args[3], fillAndStrokeFillColor: args[4], fillAndStrokeStrokeColor: args[5], fillAndStrokeStrokeWidth: args[6], size: args[7], tracking: args[8], lineSpacing: args[9], compositeOnOriginal: args[10] } as CreateBasicTextOptions)
            : (() => {
                  throw new TypeError(`createBasicText: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ObsoleteEffectsAPI(this.configuration).createBasicText(options));
    }

    /**
     * Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param keyColor Key Color.
     * @param colorTolerance Color Tolerance [range 0..255].
     * @param edgeThin Edge Thin [range -5..5].
     * @param edgeFeather Edge Feather [range 0..100].
     *
     * @returns The configured effect model
     */
    static createColorKey(keyColor: Color4 | null, colorTolerance: number | null, edgeThin: number | null, edgeFeather: number | null): Effect;
    /**
     * Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Key` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createColorKey(options: CreateColorKeyOptions): Effect;
    /**
     * Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Key` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createColorKey(...args: unknown[]): Effect {
        const options: CreateColorKeyOptions =
            args.length === 1 && isCreateColorKeyOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ keyColor: args[0], colorTolerance: args[1], edgeThin: args[2], edgeFeather: args[3] } as CreateColorKeyOptions)
            : (() => {
                  throw new TypeError(`createColorKey: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ObsoleteEffectsAPI(this.configuration).createColorKey(options));
    }

    /**
     * Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param blurriness Blurriness [range 0..1000].
     * @param blurDimensions Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     *
     * @returns The configured effect model
     */
    static createGaussianBlurLegacy(blurriness: number | null, blurDimensions: number | null): Effect;
    /**
     * Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gaussian Blur (Legacy)` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createGaussianBlurLegacy(options: CreateGaussianBlurLegacyOptions): Effect;
    /**
     * Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gaussian Blur (Legacy)` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createGaussianBlurLegacy(...args: unknown[]): Effect {
        const options: CreateGaussianBlurLegacyOptions =
            args.length === 1 && isCreateGaussianBlurLegacyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ blurriness: args[0], blurDimensions: args[1] } as CreateGaussianBlurLegacyOptions)
            : (() => {
                  throw new TypeError(`createGaussianBlurLegacy: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ObsoleteEffectsAPI(this.configuration).createGaussianBlurLegacy(options));
    }

    /**
     * Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param startPoint Start Point.
     * @param endPoint End Point.
     * @param segments Segments [range 1..64].
     * @param amplitude Amplitude [range 0..1000].
     * @param detailLevel Detail Level [range 0..6].
     * @param detailAmplitude Detail Amplitude [range 0..1].
     * @param branching Branching [range 0..1].
     * @param rebranching Rebranching [range 0..1].
     * @param branchAngle Branch Angle.
     * @param branchSegLength Branch Seg. Length [range 0..2].
     * @param branchSegments Branch Segments [range 1..32].
     * @param branchWidth Branch Width [range 0..1].
     * @param speed Speed [range -100..100].
     * @param stability Stability [range 0..1].
     * @param fixedEndpoint Fixed Endpoint.
     * @param width Width [range 0..100].
     * @param widthVariation Width Variation [range 0..1].
     * @param coreWidth Core Width [range 0..1].
     * @param outsideColor Outside Color.
     * @param insideColor Inside Color.
     * @param pullForce Pull Force [range -100..100].
     * @param pullDirection Pull Direction.
     * @param randomSeed Random Seed [range 0..10000].
     * @param blendingMode Blending Mode (0: Normal, 1: Add, 2: Screen).
     * @param rerunAtEachFrame Rerun At Each Frame.
     *
     * @returns The configured effect model
     */
    static createLightning(startPoint: Vector2 | null, endPoint: Vector2 | null, segments: number | null, amplitude: number | null, detailLevel: number | null, detailAmplitude: number | null, branching: number | null, rebranching: number | null, branchAngle: number | null, branchSegLength: number | null, branchSegments: number | null, branchWidth: number | null, speed: number | null, stability: number | null, fixedEndpoint: boolean | null, width: number | null, widthVariation: number | null, coreWidth: number | null, outsideColor: Color4 | null, insideColor: Color4 | null, pullForce: number | null, pullDirection: number | null, randomSeed: number | null, blendingMode: number | null, rerunAtEachFrame: boolean | null): Effect;
    /**
     * Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Lightning` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createLightning(options: CreateLightningOptions): Effect;
    /**
     * Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Lightning` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createLightning(...args: unknown[]): Effect {
        const options: CreateLightningOptions =
            args.length === 1 && isCreateLightningOptions(args[0])
            ? args[0]
            : args.length === 25
            ? ({ startPoint: args[0], endPoint: args[1], segments: args[2], amplitude: args[3], detailLevel: args[4], detailAmplitude: args[5], branching: args[6], rebranching: args[7], branchAngle: args[8], branchSegLength: args[9], branchSegments: args[10], branchWidth: args[11], speed: args[12], stability: args[13], fixedEndpoint: args[14], width: args[15], widthVariation: args[16], coreWidth: args[17], outsideColor: args[18], insideColor: args[19], pullForce: args[20], pullDirection: args[21], randomSeed: args[22], blendingMode: args[23], rerunAtEachFrame: args[24] } as CreateLightningOptions)
            : (() => {
                  throw new TypeError(`createLightning: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ObsoleteEffectsAPI(this.configuration).createLightning(options));
    }

    /**
     * Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param keyType Key Type (0: Key Out Brighter, 1: Key Out Darker, 2: Key Out Similar, 3: Key Out Dissimilar).
     * @param threshold Threshold [range 0..255].
     * @param tolerance Tolerance [range 0..255].
     * @param edgeThin Edge Thin [range -5..5].
     * @param edgeFeather Edge Feather [range 0..100].
     *
     * @returns The configured effect model
     */
    static createLumaKey(keyType: number | null, threshold: number | null, tolerance: number | null, edgeThin: number | null, edgeFeather: number | null): Effect;
    /**
     * Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Luma Key` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createLumaKey(options: CreateLumaKeyOptions): Effect;
    /**
     * Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Luma Key` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createLumaKey(...args: unknown[]): Effect {
        const options: CreateLumaKeyOptions =
            args.length === 1 && isCreateLumaKeyOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ keyType: args[0], threshold: args[1], tolerance: args[2], edgeThin: args[3], edgeFeather: args[4] } as CreateLumaKeyOptions)
            : (() => {
                  throw new TypeError(`createLumaKey: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ObsoleteEffectsAPI(this.configuration).createLumaKey(options));
    }

    /**
     * Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param text Text.
     * @param pathOptionsShapeType Shape Type (0: Bezier, 1: Circle, 2: Loop, 3: Line).
     * @param pathOptionsControlPointsTangent1 Tangent 1/Circle Point.
     * @param pathOptionsControlPointsVertex1 Vertex 1/Circle Center.
     * @param pathOptionsControlPointsTangent2 Tangent 2.
     * @param pathOptionsControlPointsVertex2 Vertex 2/Line Right.
     * @param pathOptionsCustomPath Custom Path [range 0..32].
     * @param pathOptionsReversePath Reverse Path.
     * @param fillAndStrokeDisplayOptions Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
     * @param fillAndStrokeFillColor Fill Color.
     * @param fillAndStrokeStrokeColor Stroke Color.
     * @param fillAndStrokeStrokeWidth Stroke Width [range 0..50].
     * @param characterSize Size [range 0..512].
     * @param characterTracking Tracking [range -100..100].
     * @param characterKerning Kerning.
     * @param characterOrientationCharacterRotation Character Rotation.
     * @param characterOrientationCharacterShear Character Shear [range -70..70].
     * @param characterHorizontalShear Horizontal Shear [range -70..70].
     * @param characterHorizontalScale Horizontal Scale [range 1..1000].
     * @param characterVerticalScale Vertical Scale [range 1..1000].
     * @param paragraphAlignment Alignment (0: Left, 1: Right, 2: Center, 3: Force).
     * @param paragraphLeftMargin Left Margin [range -10000..10000].
     * @param paragraphRightMargin Right Margin [range -10000..10000].
     * @param paragraphLineSpacing Line Spacing [range -1000..1000].
     * @param paragraphBaselineShift Baseline Shift [range -1000..1000].
     * @param advancedVisibleCharacters Visible Characters [range 0..1024].
     * @param advancedFadeTime Fade Time [range 0..100].
     * @param advancedJitterSettingsBaselineJitterMax Baseline Jitter Max [range 0..1000].
     * @param advancedJitterSettingsKerningJitterMax Kerning Jitter Max [range 0..1000].
     * @param advancedJitterSettingsRotationJitterMax Rotation Jitter Max [range 0..360].
     * @param advancedJitterSettingsScaleJitterMax Scale Jitter Max [range 0..1000].
     * @param compositeOnOriginal Composite On Original.
     *
     * @returns The configured effect model
     */
    static createPathText(text: string | null, pathOptionsShapeType: number | null, pathOptionsControlPointsTangent1: Vector2 | null, pathOptionsControlPointsVertex1: Vector2 | null, pathOptionsControlPointsTangent2: Vector2 | null, pathOptionsControlPointsVertex2: Vector2 | null, pathOptionsCustomPath: number | null, pathOptionsReversePath: boolean | null, fillAndStrokeDisplayOptions: number | null, fillAndStrokeFillColor: Color4 | null, fillAndStrokeStrokeColor: Color4 | null, fillAndStrokeStrokeWidth: number | null, characterSize: number | null, characterTracking: number | null, characterKerning: string | null, characterOrientationCharacterRotation: number | null, characterOrientationCharacterShear: number | null, characterHorizontalShear: number | null, characterHorizontalScale: number | null, characterVerticalScale: number | null, paragraphAlignment: number | null, paragraphLeftMargin: number | null, paragraphRightMargin: number | null, paragraphLineSpacing: number | null, paragraphBaselineShift: number | null, advancedVisibleCharacters: number | null, advancedFadeTime: number | null, advancedJitterSettingsBaselineJitterMax: number | null, advancedJitterSettingsKerningJitterMax: number | null, advancedJitterSettingsRotationJitterMax: number | null, advancedJitterSettingsScaleJitterMax: number | null, compositeOnOriginal: boolean | null): Effect;
    /**
     * Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Path Text` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createPathText(options: CreatePathTextOptions): Effect;
    /**
     * Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Path Text` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createPathText(...args: unknown[]): Effect {
        const options: CreatePathTextOptions =
            args.length === 1 && isCreatePathTextOptions(args[0])
            ? args[0]
            : args.length === 32
            ? ({ text: args[0], pathOptionsShapeType: args[1], pathOptionsControlPointsTangent1: args[2], pathOptionsControlPointsVertex1: args[3], pathOptionsControlPointsTangent2: args[4], pathOptionsControlPointsVertex2: args[5], pathOptionsCustomPath: args[6], pathOptionsReversePath: args[7], fillAndStrokeDisplayOptions: args[8], fillAndStrokeFillColor: args[9], fillAndStrokeStrokeColor: args[10], fillAndStrokeStrokeWidth: args[11], characterSize: args[12], characterTracking: args[13], characterKerning: args[14], characterOrientationCharacterRotation: args[15], characterOrientationCharacterShear: args[16], characterHorizontalShear: args[17], characterHorizontalScale: args[18], characterVerticalScale: args[19], paragraphAlignment: args[20], paragraphLeftMargin: args[21], paragraphRightMargin: args[22], paragraphLineSpacing: args[23], paragraphBaselineShift: args[24], advancedVisibleCharacters: args[25], advancedFadeTime: args[26], advancedJitterSettingsBaselineJitterMax: args[27], advancedJitterSettingsKerningJitterMax: args[28], advancedJitterSettingsRotationJitterMax: args[29], advancedJitterSettingsScaleJitterMax: args[30], compositeOnOriginal: args[31] } as CreatePathTextOptions)
            : (() => {
                  throw new TypeError(`createPathText: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ObsoleteEffectsAPI(this.configuration).createPathText(options));
    }

    /**
     * Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param softness Softness [range 0..100].
     *
     * @returns The configured effect model
     */
    static createReduceInterlaceFlicker(softness: number | null): Effect;
    /**
     * Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Reduce Interlace Flicker` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createReduceInterlaceFlicker(options: CreateReduceInterlaceFlickerOptions): Effect;
    /**
     * Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Reduce Interlace Flicker` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createReduceInterlaceFlicker(...args: unknown[]): Effect {
        const options: CreateReduceInterlaceFlickerOptions =
            args.length === 1 && isCreateReduceInterlaceFlickerOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ softness: args[0] } as CreateReduceInterlaceFlickerOptions)
            : (() => {
                  throw new TypeError(`createReduceInterlaceFlicker: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ObsoleteEffectsAPI(this.configuration).createReduceInterlaceFlicker(options));
    }

    /**
     * Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param colorToSuppress Color To Suppress.
     * @param colorAccuracy Color Accuracy (0: Faster, 1: Better).
     * @param suppression Suppression [range 0..200].
     *
     * @returns The configured effect model
     */
    static createSpillSuppressor(colorToSuppress: Color4 | null, colorAccuracy: number | null, suppression: number | null): Effect;
    /**
     * Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Spill Suppressor` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createSpillSuppressor(options: CreateSpillSuppressorOptions): Effect;
    /**
     * Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Spill Suppressor` Obsolete effect.
     *
     * @returns The configured effect model
     */
    static createSpillSuppressor(...args: unknown[]): Effect {
        const options: CreateSpillSuppressorOptions =
            args.length === 1 && isCreateSpillSuppressorOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ colorToSuppress: args[0], colorAccuracy: args[1], suppression: args[2] } as CreateSpillSuppressorOptions)
            : (() => {
                  throw new TypeError(`createSpillSuppressor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ObsoleteEffectsAPI(this.configuration).createSpillSuppressor(options));
    }
}
