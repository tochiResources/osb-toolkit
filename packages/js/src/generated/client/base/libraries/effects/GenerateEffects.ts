import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { GenerateEffectsAPI } from '../../../../api/effects/GenerateEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Create4ColorGradientOptions, CreateAdvancedLightningOptions, CreateAudioSpectrumOptions, CreateAudioWaveformOptions, CreateBeamOptions, CreateCellPatternOptions, CreateCheckerboardOptions, CreateCircleOptions, CreateEllipseOptions, CreateEyedropperFillOptions, CreateFillOptions, CreateFractalOptions, CreateGradientRampOptions, CreateGridOptions, CreateLensFlareOptions, CreateLightRaysOptions, CreateLightSweepOptions, CreatePaintBeadsOptions, CreatePaintBucketOptions, CreateRadialLightBurstOptions, CreateRadioWavesOptions, CreateScribbleOptions, CreateStrokeOptions, CreateVegasOptions, CreateWovenThreadsOptions, CreateWriteOnOptions } from '../../../options';
import { isCreate4ColorGradientOptions, isCreateAdvancedLightningOptions, isCreateAudioSpectrumOptions, isCreateAudioWaveformOptions, isCreateBeamOptions, isCreateCellPatternOptions, isCreateCheckerboardOptions, isCreateCircleOptions, isCreateEllipseOptions, isCreateEyedropperFillOptions, isCreateFillOptions, isCreateFractalOptions, isCreateGradientRampOptions, isCreateGridOptions, isCreateLensFlareOptions, isCreateLightRaysOptions, isCreateLightSweepOptions, isCreatePaintBeadsOptions, isCreatePaintBucketOptions, isCreateRadialLightBurstOptions, isCreateRadioWavesOptions, isCreateScribbleOptions, isCreateStrokeOptions, isCreateVegasOptions, isCreateWovenThreadsOptions, isCreateWriteOnOptions } from '../../../options';

/**
 * The stateless osbClient `GenerateEffects` base client.
 */
export abstract class GenerateEffects {
    /** The stateless native bridge configuration resolved by the `GenerateEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `GenerateEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `GenerateEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `GenerateEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param positionsColorsPoint1 Point 1.
     * @param positionsColorsColor1 Color 1.
     * @param positionsColorsPoint2 Point 2.
     * @param positionsColorsColor2 Color 2.
     * @param positionsColorsPoint3 Point 3.
     * @param positionsColorsColor3 Color 3.
     * @param positionsColorsPoint4 Point 4.
     * @param positionsColorsColor4 Color 4.
     * @param blend Blend [range 1..10000].
     * @param jitter Jitter [range 0..500].
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
     *
     * @returns The configured effect model
     */
    static create4ColorGradient(positionsColorsPoint1: Vector2 | null, positionsColorsColor1: Color4 | null, positionsColorsPoint2: Vector2 | null, positionsColorsColor2: Color4 | null, positionsColorsPoint3: Vector2 | null, positionsColorsColor3: Color4 | null, positionsColorsPoint4: Vector2 | null, positionsColorsColor4: Color4 | null, blend: number | null, jitter: number | null, opacity: number | null, blendingMode: number | null): Effect;
    /**
     * Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `4-Color Gradient` Generate effect.
     *
     * @returns The configured effect model
     */
    static create4ColorGradient(options: Create4ColorGradientOptions): Effect;
    /**
     * Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `4-Color Gradient` Generate effect.
     *
     * @returns The configured effect model
     */
    static create4ColorGradient(...args: unknown[]): Effect {
        const options: Create4ColorGradientOptions =
            args.length === 1 && isCreate4ColorGradientOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ positionsColorsPoint1: args[0], positionsColorsColor1: args[1], positionsColorsPoint2: args[2], positionsColorsColor2: args[3], positionsColorsPoint3: args[4], positionsColorsColor3: args[5], positionsColorsPoint4: args[6], positionsColorsColor4: args[7], blend: args[8], jitter: args[9], opacity: args[10], blendingMode: args[11] } as Create4ColorGradientOptions)
            : (() => {
                  throw new TypeError(`create4ColorGradient: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).create4ColorGradient(options));
    }

    /**
     * Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param lightningType Lightning Type (0: Direction, 1: Strike, 2: Breaking, 3: Bouncy, 4: Omni, 5: Anywhere, 6: Vertical, 7: Two-Way Strike).
     * @param origin Origin.
     * @param direction Direction.
     * @param conductivityState Conductivity State [range 0..100000].
     * @param coreSettingsCoreRadius Core Radius [range 0..100].
     * @param coreSettingsCoreOpacity Core Opacity [range 0..100].
     * @param coreSettingsCoreColor Core Color.
     * @param glowSettingsGlowRadius Glow Radius [range 0..1000].
     * @param glowSettingsGlowOpacity Glow Opacity [range 0..100].
     * @param glowSettingsGlowColor Glow Color.
     * @param turbulence Turbulence [range 0..10].
     * @param forking Forking [range 0..100].
     * @param decay Decay [range 0..1].
     * @param decayMainCore Decay Main Core.
     * @param alphaObstacle Alpha Obstacle [range -10..10].
     * @param compositeOnOriginal Composite On Original.
     * @param expertSettingsComplexity Complexity [range 1..12].
     * @param expertSettingsMinForkDistance Min Fork Distance [range 0..1000].
     * @param expertSettingsTerminationThreshold Termination Threshold [range 0..100].
     * @param expertSettingsMainCoreCollisionOnly Main Core Collision Only.
     * @param expertSettingsFractalType Fractal Type (0: Linear, 1: Semi-Linear, 2: Spline).
     * @param expertSettingsCoreDrain Core Drain [range 0..100].
     * @param expertSettingsForkStrength Fork Strength [range 0..100].
     * @param expertSettingsForkVariation Fork Variation [range 0..100].
     *
     * @returns The configured effect model
     */
    static createAdvancedLightning(lightningType: number | null, origin: Vector2 | null, direction: Vector2 | null, conductivityState: number | null, coreSettingsCoreRadius: number | null, coreSettingsCoreOpacity: number | null, coreSettingsCoreColor: Color4 | null, glowSettingsGlowRadius: number | null, glowSettingsGlowOpacity: number | null, glowSettingsGlowColor: Color4 | null, turbulence: number | null, forking: number | null, decay: number | null, decayMainCore: boolean | null, alphaObstacle: number | null, compositeOnOriginal: boolean | null, expertSettingsComplexity: number | null, expertSettingsMinForkDistance: number | null, expertSettingsTerminationThreshold: number | null, expertSettingsMainCoreCollisionOnly: boolean | null, expertSettingsFractalType: number | null, expertSettingsCoreDrain: number | null, expertSettingsForkStrength: number | null, expertSettingsForkVariation: number | null): Effect;
    /**
     * Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Advanced Lightning` Generate effect.
     *
     * @returns The configured effect model
     */
    static createAdvancedLightning(options: CreateAdvancedLightningOptions): Effect;
    /**
     * Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Advanced Lightning` Generate effect.
     *
     * @returns The configured effect model
     */
    static createAdvancedLightning(...args: unknown[]): Effect {
        const options: CreateAdvancedLightningOptions =
            args.length === 1 && isCreateAdvancedLightningOptions(args[0])
            ? args[0]
            : args.length === 24
            ? ({ lightningType: args[0], origin: args[1], direction: args[2], conductivityState: args[3], coreSettingsCoreRadius: args[4], coreSettingsCoreOpacity: args[5], coreSettingsCoreColor: args[6], glowSettingsGlowRadius: args[7], glowSettingsGlowOpacity: args[8], glowSettingsGlowColor: args[9], turbulence: args[10], forking: args[11], decay: args[12], decayMainCore: args[13], alphaObstacle: args[14], compositeOnOriginal: args[15], expertSettingsComplexity: args[16], expertSettingsMinForkDistance: args[17], expertSettingsTerminationThreshold: args[18], expertSettingsMainCoreCollisionOnly: args[19], expertSettingsFractalType: args[20], expertSettingsCoreDrain: args[21], expertSettingsForkStrength: args[22], expertSettingsForkVariation: args[23] } as CreateAdvancedLightningOptions)
            : (() => {
                  throw new TypeError(`createAdvancedLightning: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createAdvancedLightning(options));
    }

    /**
     * Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param audioLayer Audio Layer.
     * @param startPoint Start Point.
     * @param endPoint End Point.
     * @param path Path.
     * @param usePolarPath Use Polar Path.
     * @param startFrequency Start Frequency [range 1..20000].
     * @param endFrequency End Frequency [range 1..20000].
     * @param frequencyBands Frequency bands [range 1..4096].
     * @param maximumHeight Maximum Height [range 0..10000].
     * @param audioDuration Audio Duration (milliseconds) [range 1..30000].
     * @param audioOffset Audio Offset (milliseconds) [range -30000..30000].
     * @param thickness Thickness [range 0..1000].
     * @param softness Softness [range 0..100].
     * @param insideColor Inside Color.
     * @param outsideColor Outside Color.
     * @param blendOverlappingColors Blend Overlapping Colors.
     * @param hueInterpolation Hue Interpolation.
     * @param dynamicHuePhase Dynamic Hue Phase.
     * @param colorSymmetry Color Symmetry.
     * @param displayOptions Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
     * @param sideOptions Side Options (0: Side A, 1: Side B, 2: Side A & B).
     * @param durationAveraging Duration Averaging.
     * @param compositeOnOriginal Composite On Original.
     *
     * @returns The configured effect model
     */
    static createAudioSpectrum(audioLayer: number | null, startPoint: Vector2 | null, endPoint: Vector2 | null, path: number | null, usePolarPath: boolean | null, startFrequency: number | null, endFrequency: number | null, frequencyBands: number | null, maximumHeight: number | null, audioDuration: number | null, audioOffset: number | null, thickness: number | null, softness: number | null, insideColor: Color4 | null, outsideColor: Color4 | null, blendOverlappingColors: boolean | null, hueInterpolation: number | null, dynamicHuePhase: boolean | null, colorSymmetry: boolean | null, displayOptions: number | null, sideOptions: number | null, durationAveraging: boolean | null, compositeOnOriginal: boolean | null): Effect;
    /**
     * Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Audio Spectrum` Generate effect.
     *
     * @returns The configured effect model
     */
    static createAudioSpectrum(options: CreateAudioSpectrumOptions): Effect;
    /**
     * Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Audio Spectrum` Generate effect.
     *
     * @returns The configured effect model
     */
    static createAudioSpectrum(...args: unknown[]): Effect {
        const options: CreateAudioSpectrumOptions =
            args.length === 1 && isCreateAudioSpectrumOptions(args[0])
            ? args[0]
            : args.length === 23
            ? ({ audioLayer: args[0], startPoint: args[1], endPoint: args[2], path: args[3], usePolarPath: args[4], startFrequency: args[5], endFrequency: args[6], frequencyBands: args[7], maximumHeight: args[8], audioDuration: args[9], audioOffset: args[10], thickness: args[11], softness: args[12], insideColor: args[13], outsideColor: args[14], blendOverlappingColors: args[15], hueInterpolation: args[16], dynamicHuePhase: args[17], colorSymmetry: args[18], displayOptions: args[19], sideOptions: args[20], durationAveraging: args[21], compositeOnOriginal: args[22] } as CreateAudioSpectrumOptions)
            : (() => {
                  throw new TypeError(`createAudioSpectrum: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createAudioSpectrum(options));
    }

    /**
     * Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param audioLayer Audio Layer.
     * @param startPoint Start Point.
     * @param endPoint End Point.
     * @param path Path.
     * @param usePolarPath Use Polar Path.
     * @param displayedSamples Displayed Samples [range 2..4096].
     * @param maximumHeight Maximum Height [range 0..10000].
     * @param audioDuration Audio Duration (milliseconds) [range 1..30000].
     * @param audioOffset Audio Offset (milliseconds) [range -30000..30000].
     * @param thickness Thickness [range 0..1000].
     * @param softness Softness [range 0..100].
     * @param randomSeed Random Seed (Analog) [range 1..10000].
     * @param insideColor Inside Color.
     * @param outsideColor Outside Color.
     * @param waveformOptions Waveform Options (0: Mono, 1: Left, 2: Right).
     * @param displayOptions Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
     * @param compositeOnOriginal Composite On Original.
     *
     * @returns The configured effect model
     */
    static createAudioWaveform(audioLayer: number | null, startPoint: Vector2 | null, endPoint: Vector2 | null, path: number | null, usePolarPath: boolean | null, displayedSamples: number | null, maximumHeight: number | null, audioDuration: number | null, audioOffset: number | null, thickness: number | null, softness: number | null, randomSeed: number | null, insideColor: Color4 | null, outsideColor: Color4 | null, waveformOptions: number | null, displayOptions: number | null, compositeOnOriginal: boolean | null): Effect;
    /**
     * Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Audio Waveform` Generate effect.
     *
     * @returns The configured effect model
     */
    static createAudioWaveform(options: CreateAudioWaveformOptions): Effect;
    /**
     * Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Audio Waveform` Generate effect.
     *
     * @returns The configured effect model
     */
    static createAudioWaveform(...args: unknown[]): Effect {
        const options: CreateAudioWaveformOptions =
            args.length === 1 && isCreateAudioWaveformOptions(args[0])
            ? args[0]
            : args.length === 17
            ? ({ audioLayer: args[0], startPoint: args[1], endPoint: args[2], path: args[3], usePolarPath: args[4], displayedSamples: args[5], maximumHeight: args[6], audioDuration: args[7], audioOffset: args[8], thickness: args[9], softness: args[10], randomSeed: args[11], insideColor: args[12], outsideColor: args[13], waveformOptions: args[14], displayOptions: args[15], compositeOnOriginal: args[16] } as CreateAudioWaveformOptions)
            : (() => {
                  throw new TypeError(`createAudioWaveform: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createAudioWaveform(options));
    }

    /**
     * Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param startPoint Starting Point.
     * @param endPoint Ending Point.
     * @param length Length [range 0..100].
     * @param time Time [range 0..100].
     * @param startThickness Starting Thickness [range 0..4000].
     * @param endThickness Ending Thickness [range 0..4000].
     * @param softness Softness [range 0..100].
     * @param insideColor Inside Color.
     * @param outsideColor Outside Color.
     * @param perspective3d 3D Perspective.
     * @param compositeOnOriginal Composite On Original.
     *
     * @returns The configured effect model
     */
    static createBeam(startPoint: Vector2 | null, endPoint: Vector2 | null, length: number | null, time: number | null, startThickness: number | null, endThickness: number | null, softness: number | null, insideColor: Color4 | null, outsideColor: Color4 | null, perspective3d: boolean | null, compositeOnOriginal: boolean | null): Effect;
    /**
     * Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Beam` Generate effect.
     *
     * @returns The configured effect model
     */
    static createBeam(options: CreateBeamOptions): Effect;
    /**
     * Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Beam` Generate effect.
     *
     * @returns The configured effect model
     */
    static createBeam(...args: unknown[]): Effect {
        const options: CreateBeamOptions =
            args.length === 1 && isCreateBeamOptions(args[0])
            ? args[0]
            : args.length === 11
            ? ({ startPoint: args[0], endPoint: args[1], length: args[2], time: args[3], startThickness: args[4], endThickness: args[5], softness: args[6], insideColor: args[7], outsideColor: args[8], perspective3d: args[9], compositeOnOriginal: args[10] } as CreateBeamOptions)
            : (() => {
                  throw new TypeError(`createBeam: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createBeam(options));
    }

    /**
     * Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param cellPattern Cell Pattern (0: Bubbles, 1: Crystals, 2: Plates, 3: Static Plates, 4: Crystallize, 5: Pillow, 6: Crystals HQ, 7: Plates HQ, 8: Static Plates HQ, 9: Crystallize HQ, 10: Mixed Crystals HQ, 11: Tubular).
     * @param invert Invert.
     * @param contrast Contrast [range 0..10000].
     * @param overflow Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back).
     * @param disperse Disperse [range 0..1.5].
     * @param size Size [range 2..4000].
     * @param offset Offset.
     * @param tilingOptionsEnableTiling Enable Tiling.
     * @param tilingOptionsCellsHorizontal Cells Horizontal [range 1..1000].
     * @param tilingOptionsCellsVertical Cells Vertical [range 1..1000].
     * @param evolution Evolution.
     * @param evolutionOptionsCycleEvolution Cycle Evolution.
     * @param evolutionOptionsCycle Cycle (in Revolutions) [range 1..1000].
     * @param evolutionOptionsRandomSeed Random Seed [range 0..100000].
     *
     * @returns The configured effect model
     */
    static createCellPattern(cellPattern: number | null, invert: boolean | null, contrast: number | null, overflow: number | null, disperse: number | null, size: number | null, offset: Vector2 | null, tilingOptionsEnableTiling: boolean | null, tilingOptionsCellsHorizontal: number | null, tilingOptionsCellsVertical: number | null, evolution: number | null, evolutionOptionsCycleEvolution: boolean | null, evolutionOptionsCycle: number | null, evolutionOptionsRandomSeed: number | null): Effect;
    /**
     * Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cell Pattern` Generate effect.
     *
     * @returns The configured effect model
     */
    static createCellPattern(options: CreateCellPatternOptions): Effect;
    /**
     * Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cell Pattern` Generate effect.
     *
     * @returns The configured effect model
     */
    static createCellPattern(...args: unknown[]): Effect {
        const options: CreateCellPatternOptions =
            args.length === 1 && isCreateCellPatternOptions(args[0])
            ? args[0]
            : args.length === 14
            ? ({ cellPattern: args[0], invert: args[1], contrast: args[2], overflow: args[3], disperse: args[4], size: args[5], offset: args[6], tilingOptionsEnableTiling: args[7], tilingOptionsCellsHorizontal: args[8], tilingOptionsCellsVertical: args[9], evolution: args[10], evolutionOptionsCycleEvolution: args[11], evolutionOptionsCycle: args[12], evolutionOptionsRandomSeed: args[13] } as CreateCellPatternOptions)
            : (() => {
                  throw new TypeError(`createCellPattern: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createCellPattern(options));
    }

    /**
     * Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param anchor Anchor.
     * @param sizeFrom Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
     * @param corner Corner.
     * @param width Width [range 1..4000].
     * @param height Height [range 1..4000].
     * @param featherFeatherWidth Width [range 0..1000].
     * @param featherFeatherHeight Height [range 0..1000].
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
     *
     * @returns The configured effect model
     */
    static createCheckerboard(anchor: Vector2 | null, sizeFrom: number | null, corner: Vector2 | null, width: number | null, height: number | null, featherFeatherWidth: number | null, featherFeatherHeight: number | null, color: Color4 | null, opacity: number | null, blendingMode: number | null): Effect;
    /**
     * Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Checkerboard` Generate effect.
     *
     * @returns The configured effect model
     */
    static createCheckerboard(options: CreateCheckerboardOptions): Effect;
    /**
     * Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Checkerboard` Generate effect.
     *
     * @returns The configured effect model
     */
    static createCheckerboard(...args: unknown[]): Effect {
        const options: CreateCheckerboardOptions =
            args.length === 1 && isCreateCheckerboardOptions(args[0])
            ? args[0]
            : args.length === 10
            ? ({ anchor: args[0], sizeFrom: args[1], corner: args[2], width: args[3], height: args[4], featherFeatherWidth: args[5], featherFeatherHeight: args[6], color: args[7], opacity: args[8], blendingMode: args[9] } as CreateCheckerboardOptions)
            : (() => {
                  throw new TypeError(`createCheckerboard: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createCheckerboard(options));
    }

    /**
     * Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param radius Radius [range 0..4000].
     * @param edge Edge (0: None, 1: Edge Radius, 2: Thickness, 3: Thickness * Radius, 4: Thickness & Feather * Radius).
     * @param edgeRadius Edge Radius [range 0..4000].
     * @param thickness Thickness [range 0..4000].
     * @param featherFeather Feather Outer Edge [range 0..1000].
     * @param featherFeatherInner Feather Inner Edge [range 0..1000].
     * @param invert Invert Circle.
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
     *
     * @returns The configured effect model
     */
    static createCircle(center: Vector2 | null, radius: number | null, edge: number | null, edgeRadius: number | null, thickness: number | null, featherFeather: number | null, featherFeatherInner: number | null, invert: boolean | null, color: Color4 | null, opacity: number | null, blendingMode: number | null): Effect;
    /**
     * Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Circle` Generate effect.
     *
     * @returns The configured effect model
     */
    static createCircle(options: CreateCircleOptions): Effect;
    /**
     * Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Circle` Generate effect.
     *
     * @returns The configured effect model
     */
    static createCircle(...args: unknown[]): Effect {
        const options: CreateCircleOptions =
            args.length === 1 && isCreateCircleOptions(args[0])
            ? args[0]
            : args.length === 11
            ? ({ center: args[0], radius: args[1], edge: args[2], edgeRadius: args[3], thickness: args[4], featherFeather: args[5], featherFeatherInner: args[6], invert: args[7], color: args[8], opacity: args[9], blendingMode: args[10] } as CreateCircleOptions)
            : (() => {
                  throw new TypeError(`createCircle: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createCircle(options));
    }

    /**
     * Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param width Width [range 0..30000].
     * @param height Height [range 0..30000].
     * @param thickness Thickness [range 0..3000].
     * @param softness Softness [range 0..100].
     * @param insideColor Inside Color.
     * @param outsideColor Outside Color.
     * @param compositeOnOriginal Composite On Original.
     *
     * @returns The configured effect model
     */
    static createEllipse(center: Vector2 | null, width: number | null, height: number | null, thickness: number | null, softness: number | null, insideColor: Color4 | null, outsideColor: Color4 | null, compositeOnOriginal: boolean | null): Effect;
    /**
     * Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Ellipse` Generate effect.
     *
     * @returns The configured effect model
     */
    static createEllipse(options: CreateEllipseOptions): Effect;
    /**
     * Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Ellipse` Generate effect.
     *
     * @returns The configured effect model
     */
    static createEllipse(...args: unknown[]): Effect {
        const options: CreateEllipseOptions =
            args.length === 1 && isCreateEllipseOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ center: args[0], width: args[1], height: args[2], thickness: args[3], softness: args[4], insideColor: args[5], outsideColor: args[6], compositeOnOriginal: args[7] } as CreateEllipseOptions)
            : (() => {
                  throw new TypeError(`createEllipse: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createEllipse(options));
    }

    /**
     * Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param samplePoint Sample Point.
     * @param sampleRadius Sample Radius [range 0..1000].
     * @param averagePixelColors Average Pixel Colors (0: Skip Empty, 1: All, 2: All Premultiplied, 3: Including Alpha).
     * @param maintainOriginalAlpha Maintain Original Alpha.
     * @param blendWithOriginal Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createEyedropperFill(samplePoint: Vector2 | null, sampleRadius: number | null, averagePixelColors: number | null, maintainOriginalAlpha: boolean | null, blendWithOriginal: number | null): Effect;
    /**
     * Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Eyedropper Fill` Generate effect.
     *
     * @returns The configured effect model
     */
    static createEyedropperFill(options: CreateEyedropperFillOptions): Effect;
    /**
     * Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Eyedropper Fill` Generate effect.
     *
     * @returns The configured effect model
     */
    static createEyedropperFill(...args: unknown[]): Effect {
        const options: CreateEyedropperFillOptions =
            args.length === 1 && isCreateEyedropperFillOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ samplePoint: args[0], sampleRadius: args[1], averagePixelColors: args[2], maintainOriginalAlpha: args[3], blendWithOriginal: args[4] } as CreateEyedropperFillOptions)
            : (() => {
                  throw new TypeError(`createEyedropperFill: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createEyedropperFill(options));
    }

    /**
     * Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param fillMask Fill Mask.
     * @param allMasks All Masks.
     * @param color Color.
     * @param invert Invert.
     * @param horizontalFeather Horizontal Feather [range 0..5000].
     * @param verticalFeather Vertical Feather [range 0..5000].
     * @param opacity Opacity [range 0..100].
     *
     * @returns The configured effect model
     */
    static createFill(fillMask: number | null, allMasks: boolean | null, color: Color4 | null, invert: boolean | null, horizontalFeather: number | null, verticalFeather: number | null, opacity: number | null): Effect;
    /**
     * Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fill` Generate effect.
     *
     * @returns The configured effect model
     */
    static createFill(options: CreateFillOptions): Effect;
    /**
     * Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fill` Generate effect.
     *
     * @returns The configured effect model
     */
    static createFill(...args: unknown[]): Effect {
        const options: CreateFillOptions =
            args.length === 1 && isCreateFillOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ fillMask: args[0], allMasks: args[1], color: args[2], invert: args[3], horizontalFeather: args[4], verticalFeather: args[5], opacity: args[6] } as CreateFillOptions)
            : (() => {
                  throw new TypeError(`createFill: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createFill(options));
    }

    /**
     * Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param setChoice Set Choice (0: Mandelbrot, 1: Mandelbrot Inverse, 2: Mandelbrot Over Julia, 3: Mandelbrot Inverse Over Julia, 4: Julia, 5: Julia Inverse).
     * @param equation Equation (0: z = z^2 + c, 1: z = z^3 + c, 2: z = z^4 + c).
     * @param mandelbrotMandelbrotX X (Real) [range -2..2].
     * @param mandelbrotMandelbrotY Y (Imaginary) [range -2..2].
     * @param mandelbrotMandelbrotMagnification Magnification [range -5..30].
     * @param mandelbrotMandelbrotEscapeLimit Escape Limit [range 1..1000].
     * @param juliaJuliaX X (Real) [range -2..2].
     * @param juliaJuliaY Y (Imaginary) [range -2..2].
     * @param juliaJuliaMagnification Magnification [range -5..30].
     * @param juliaJuliaEscapeLimit Escape Limit [range 1..1000].
     * @param postInversionOffsetPostInversionX X Offset [range -2..2].
     * @param postInversionOffsetPostInversionY Y Offset [range -2..2].
     * @param fractalColorOverlay Overlay.
     * @param fractalColorTransparency Transparency.
     * @param fractalColorPalette Palette (0: Lightness Gradient, 1: Hue Wheel, 2: Black And White, 3: Solid Color).
     * @param fractalColorHue Hue.
     * @param fractalColorCycleSteps Cycle Steps [range 1..1000].
     * @param fractalColorCycleOffset Cycle Offset.
     * @param fractalColorEdgeHighlight Edge Highlight.
     * @param highQualitySettingsSamplingMethod Oversample Method (0: Edge Detect-Fast-May Miss Pixels, 1: Brute Force-Slow-Every Pixel).
     * @param highQualitySettingsSamplingFactor Oversample Factor [range 1..9].
     *
     * @returns The configured effect model
     */
    static createFractal(setChoice: number | null, equation: number | null, mandelbrotMandelbrotX: number | null, mandelbrotMandelbrotY: number | null, mandelbrotMandelbrotMagnification: number | null, mandelbrotMandelbrotEscapeLimit: number | null, juliaJuliaX: number | null, juliaJuliaY: number | null, juliaJuliaMagnification: number | null, juliaJuliaEscapeLimit: number | null, postInversionOffsetPostInversionX: number | null, postInversionOffsetPostInversionY: number | null, fractalColorOverlay: boolean | null, fractalColorTransparency: boolean | null, fractalColorPalette: number | null, fractalColorHue: number | null, fractalColorCycleSteps: number | null, fractalColorCycleOffset: number | null, fractalColorEdgeHighlight: boolean | null, highQualitySettingsSamplingMethod: number | null, highQualitySettingsSamplingFactor: number | null): Effect;
    /**
     * Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fractal` Generate effect.
     *
     * @returns The configured effect model
     */
    static createFractal(options: CreateFractalOptions): Effect;
    /**
     * Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fractal` Generate effect.
     *
     * @returns The configured effect model
     */
    static createFractal(...args: unknown[]): Effect {
        const options: CreateFractalOptions =
            args.length === 1 && isCreateFractalOptions(args[0])
            ? args[0]
            : args.length === 21
            ? ({ setChoice: args[0], equation: args[1], mandelbrotMandelbrotX: args[2], mandelbrotMandelbrotY: args[3], mandelbrotMandelbrotMagnification: args[4], mandelbrotMandelbrotEscapeLimit: args[5], juliaJuliaX: args[6], juliaJuliaY: args[7], juliaJuliaMagnification: args[8], juliaJuliaEscapeLimit: args[9], postInversionOffsetPostInversionX: args[10], postInversionOffsetPostInversionY: args[11], fractalColorOverlay: args[12], fractalColorTransparency: args[13], fractalColorPalette: args[14], fractalColorHue: args[15], fractalColorCycleSteps: args[16], fractalColorCycleOffset: args[17], fractalColorEdgeHighlight: args[18], highQualitySettingsSamplingMethod: args[19], highQualitySettingsSamplingFactor: args[20] } as CreateFractalOptions)
            : (() => {
                  throw new TypeError(`createFractal: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createFractal(options));
    }

    /**
     * Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param start Start of Ramp.
     * @param startColor Start Color.
     * @param end End of Ramp.
     * @param endColor End Color.
     * @param shape Ramp Shape (0: Linear Ramp, 1: Radial Ramp).
     * @param scatter Ramp Scatter [range 0..512].
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createGradientRamp(start: Vector2 | null, startColor: Color4 | null, end: Vector2 | null, endColor: Color4 | null, shape: number | null, scatter: number | null, blend: number | null): Effect;
    /**
     * Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gradient Ramp` Generate effect.
     *
     * @returns The configured effect model
     */
    static createGradientRamp(options: CreateGradientRampOptions): Effect;
    /**
     * Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gradient Ramp` Generate effect.
     *
     * @returns The configured effect model
     */
    static createGradientRamp(...args: unknown[]): Effect {
        const options: CreateGradientRampOptions =
            args.length === 1 && isCreateGradientRampOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ start: args[0], startColor: args[1], end: args[2], endColor: args[3], shape: args[4], scatter: args[5], blend: args[6] } as CreateGradientRampOptions)
            : (() => {
                  throw new TypeError(`createGradientRamp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createGradientRamp(options));
    }

    /**
     * Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param anchor Anchor.
     * @param sizeFrom Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
     * @param corner Corner.
     * @param width Width [range 1..4000].
     * @param height Height [range 1..4000].
     * @param border Border [range 0..2000].
     * @param featherFeatherWidth Width [range 0..1000].
     * @param featherFeatherHeight Height [range 0..1000].
     * @param invertGrid Invert Grid.
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
     *
     * @returns The configured effect model
     */
    static createGrid(anchor: Vector2 | null, sizeFrom: number | null, corner: Vector2 | null, width: number | null, height: number | null, border: number | null, featherFeatherWidth: number | null, featherFeatherHeight: number | null, invertGrid: boolean | null, color: Color4 | null, opacity: number | null, blendingMode: number | null): Effect;
    /**
     * Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Grid` Generate effect.
     *
     * @returns The configured effect model
     */
    static createGrid(options: CreateGridOptions): Effect;
    /**
     * Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Grid` Generate effect.
     *
     * @returns The configured effect model
     */
    static createGrid(...args: unknown[]): Effect {
        const options: CreateGridOptions =
            args.length === 1 && isCreateGridOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ anchor: args[0], sizeFrom: args[1], corner: args[2], width: args[3], height: args[4], border: args[5], featherFeatherWidth: args[6], featherFeatherHeight: args[7], invertGrid: args[8], color: args[9], opacity: args[10], blendingMode: args[11] } as CreateGridOptions)
            : (() => {
                  throw new TypeError(`createGrid: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createGrid(options));
    }

    /**
     * Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param flareCenter Flare Center.
     * @param flareBrightness Flare Brightness [range 0..300].
     * @param lensType Lens Type (0: 50-300mm Zoom, 1: 35mm Prime, 2: 105mm Prime).
     * @param blendWithOriginal Blend With Original [range 0..100].
     * @param spikeRotation Spike Rotation.
     * @param spikeLength Spike Length [range 0..400].
     * @param flareColor Flare Color.
     * @param spikeColor Spike Color.
     *
     * @returns The configured effect model
     */
    static createLensFlare(flareCenter: Vector2 | null, flareBrightness: number | null, lensType: number | null, blendWithOriginal: number | null, spikeRotation: number | null, spikeLength: number | null, flareColor: Color4 | null, spikeColor: Color4 | null): Effect;
    /**
     * Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Lens Flare` Generate effect.
     *
     * @returns The configured effect model
     */
    static createLensFlare(options: CreateLensFlareOptions): Effect;
    /**
     * Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Lens Flare` Generate effect.
     *
     * @returns The configured effect model
     */
    static createLensFlare(...args: unknown[]): Effect {
        const options: CreateLensFlareOptions =
            args.length === 1 && isCreateLensFlareOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ flareCenter: args[0], flareBrightness: args[1], lensType: args[2], blendWithOriginal: args[3], spikeRotation: args[4], spikeLength: args[5], flareColor: args[6], spikeColor: args[7] } as CreateLensFlareOptions)
            : (() => {
                  throw new TypeError(`createLensFlare: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createLensFlare(options));
    }

    /**
     * Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param intensity Intensity [range 0..600].
     * @param center Center.
     * @param radius Radius [range 0..4000].
     * @param warpSoftness Warp Softness [range 0..400].
     * @param shape Shape (0: Round, 1: Square).
     * @param direction Direction (0: Away From Center, 1: Toward Center).
     * @param colorFromSource Color from Source.
     * @param allowBrightening Allow Brightening.
     * @param color Color.
     * @param transferMode Transfer Mode (0: Add, 1: Lighten, 2: Screen, 3: None).
     *
     * @returns The configured effect model
     */
    static createLightRays(intensity: number | null, center: Vector2 | null, radius: number | null, warpSoftness: number | null, shape: number | null, direction: number | null, colorFromSource: boolean | null, allowBrightening: boolean | null, color: Color4 | null, transferMode: number | null): Effect;
    /**
     * Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Light Rays` Generate effect.
     *
     * @returns The configured effect model
     */
    static createLightRays(options: CreateLightRaysOptions): Effect;
    /**
     * Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Light Rays` Generate effect.
     *
     * @returns The configured effect model
     */
    static createLightRays(...args: unknown[]): Effect {
        const options: CreateLightRaysOptions =
            args.length === 1 && isCreateLightRaysOptions(args[0])
            ? args[0]
            : args.length === 10
            ? ({ intensity: args[0], center: args[1], radius: args[2], warpSoftness: args[3], shape: args[4], direction: args[5], colorFromSource: args[6], allowBrightening: args[7], color: args[8], transferMode: args[9] } as CreateLightRaysOptions)
            : (() => {
                  throw new TypeError(`createLightRays: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createLightRays(options));
    }

    /**
     * Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param direction Direction.
     * @param shape Shape (0: Linear, 1: Smooth, 2: Sharp).
     * @param width Width [range 0..4000].
     * @param sweepIntensity Sweep Intensity [range 0..500].
     * @param edgeIntensity Edge Intensity [range 0..500].
     * @param edgeThickness Edge Thickness [range 0..100].
     * @param lightColor Light Color.
     * @param lightReceptionMode Light Reception (0: Add, 1: Composite, 2: Cutout).
     *
     * @returns The configured effect model
     */
    static createLightSweep(center: Vector2 | null, direction: number | null, shape: number | null, width: number | null, sweepIntensity: number | null, edgeIntensity: number | null, edgeThickness: number | null, lightColor: Color4 | null, lightReceptionMode: number | null): Effect;
    /**
     * Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Light Sweep` Generate effect.
     *
     * @returns The configured effect model
     */
    static createLightSweep(options: CreateLightSweepOptions): Effect;
    /**
     * Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Light Sweep` Generate effect.
     *
     * @returns The configured effect model
     */
    static createLightSweep(...args: unknown[]): Effect {
        const options: CreateLightSweepOptions =
            args.length === 1 && isCreateLightSweepOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ center: args[0], direction: args[1], shape: args[2], width: args[3], sweepIntensity: args[4], edgeIntensity: args[5], edgeThickness: args[6], lightColor: args[7], lightReceptionMode: args[8] } as CreateLightSweepOptions)
            : (() => {
                  throw new TypeError(`createLightSweep: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createLightSweep(options));
    }

    /**
     * Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param brushPosition Brush Position.
     * @param strokeWidth Stroke Width [range 0..500].
     * @param density Density [range 0..32].
     * @param timeSpan Time Span (sec) [range 0..60].
     * @param reflection Reflection.
     * @param strength Strength [range 0..100].
     * @param style Style (0: Over Layer, 1: Glue Only).
     * @param wobbleWidth Wobble Width [range 0..1000].
     * @param wobbleHeight Wobble Height [range 0..1000].
     * @param wobbleSpeed Wobble Speed [range -100..100].
     * @param lightUsing Using (0: Effect Light, 1: AE Lights).
     * @param lightLightIntensity Light Intensity [range 0..1000].
     * @param lightLightColor Light Color.
     * @param lightLightType Light Type (0: Distant Light, 1: Point Light).
     * @param lightLightHeight Light Height [range -100..100].
     * @param lightLightPosition Light Position.
     * @param lightLightDirection Light Direction.
     * @param shadingAmbient Ambient [range 0..200].
     * @param shadingDiffuse Diffuse [range 0..200].
     * @param shadingSpecular Specular [range 0..200].
     * @param shadingRoughness Roughness [range 0.001..1].
     * @param shadingMetal Metal [range 0..100].
     *
     * @returns The configured effect model
     */
    static createPaintBeads(brushPosition: Vector2 | null, strokeWidth: number | null, density: number | null, timeSpan: number | null, reflection: number | null, strength: number | null, style: number | null, wobbleWidth: number | null, wobbleHeight: number | null, wobbleSpeed: number | null, lightUsing: number | null, lightLightIntensity: number | null, lightLightColor: Color4 | null, lightLightType: number | null, lightLightHeight: number | null, lightLightPosition: Vector2 | null, lightLightDirection: number | null, shadingAmbient: number | null, shadingDiffuse: number | null, shadingSpecular: number | null, shadingRoughness: number | null, shadingMetal: number | null): Effect;
    /**
     * Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Paint Beads` Generate effect.
     *
     * @returns The configured effect model
     */
    static createPaintBeads(options: CreatePaintBeadsOptions): Effect;
    /**
     * Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Paint Beads` Generate effect.
     *
     * @returns The configured effect model
     */
    static createPaintBeads(...args: unknown[]): Effect {
        const options: CreatePaintBeadsOptions =
            args.length === 1 && isCreatePaintBeadsOptions(args[0])
            ? args[0]
            : args.length === 22
            ? ({ brushPosition: args[0], strokeWidth: args[1], density: args[2], timeSpan: args[3], reflection: args[4], strength: args[5], style: args[6], wobbleWidth: args[7], wobbleHeight: args[8], wobbleSpeed: args[9], lightUsing: args[10], lightLightIntensity: args[11], lightLightColor: args[12], lightLightType: args[13], lightLightHeight: args[14], lightLightPosition: args[15], lightLightDirection: args[16], shadingAmbient: args[17], shadingDiffuse: args[18], shadingSpecular: args[19], shadingRoughness: args[20], shadingMetal: args[21] } as CreatePaintBeadsOptions)
            : (() => {
                  throw new TypeError(`createPaintBeads: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createPaintBeads(options));
    }

    /**
     * Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param fillPoint Fill Point.
     * @param fillSelector Fill Selector (0: Color & Alpha, 1: Straight Color, 2: Transparency, 3: Opacity, 4: Alpha Channel).
     * @param tolerance Tolerance [range 0..255].
     * @param viewThreshold View Threshold.
     * @param stroke Stroke (0: Antialias, 1: Feather, 2: Spread, 3: Choke, 4: Stroke).
     * @param featherSoftness Feather Softness [range 0..100].
     * @param spreadRadius Spread Radius [range 0..100].
     * @param strokeWidth Stroke Width [range 0..100].
     * @param invertFill Invert Fill.
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Hue, 5: Saturation, 6: Color, 7: Luminosity, 8: Behind, 9: Fill Only).
     *
     * @returns The configured effect model
     */
    static createPaintBucket(fillPoint: Vector2 | null, fillSelector: number | null, tolerance: number | null, viewThreshold: boolean | null, stroke: number | null, featherSoftness: number | null, spreadRadius: number | null, strokeWidth: number | null, invertFill: boolean | null, color: Color4 | null, opacity: number | null, blendingMode: number | null): Effect;
    /**
     * Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Paint Bucket` Generate effect.
     *
     * @returns The configured effect model
     */
    static createPaintBucket(options: CreatePaintBucketOptions): Effect;
    /**
     * Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Paint Bucket` Generate effect.
     *
     * @returns The configured effect model
     */
    static createPaintBucket(...args: unknown[]): Effect {
        const options: CreatePaintBucketOptions =
            args.length === 1 && isCreatePaintBucketOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ fillPoint: args[0], fillSelector: args[1], tolerance: args[2], viewThreshold: args[3], stroke: args[4], featherSoftness: args[5], spreadRadius: args[6], strokeWidth: args[7], invertFill: args[8], color: args[9], opacity: args[10], blendingMode: args[11] } as CreatePaintBucketOptions)
            : (() => {
                  throw new TypeError(`createPaintBucket: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createPaintBucket(options));
    }

    /**
     * Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param intensity Intensity [range 0..600].
     * @param rayLength Ray Length [range 0..100].
     * @param burst Burst (0: Straight, 1: Fade, 2: Center).
     * @param haloAlpha Halo Alpha.
     * @param setColor Set Color.
     * @param color Color.
     *
     * @returns The configured effect model
     */
    static createRadialLightBurst(center: Vector2 | null, intensity: number | null, rayLength: number | null, burst: number | null, haloAlpha: boolean | null, setColor: boolean | null, color: Color4 | null): Effect;
    /**
     * Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Light Burst` Generate effect.
     *
     * @returns The configured effect model
     */
    static createRadialLightBurst(options: CreateRadialLightBurstOptions): Effect;
    /**
     * Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Light Burst` Generate effect.
     *
     * @returns The configured effect model
     */
    static createRadialLightBurst(...args: unknown[]): Effect {
        const options: CreateRadialLightBurstOptions =
            args.length === 1 && isCreateRadialLightBurstOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ center: args[0], intensity: args[1], rayLength: args[2], burst: args[3], haloAlpha: args[4], setColor: args[5], color: args[6] } as CreateRadialLightBurstOptions)
            : (() => {
                  throw new TypeError(`createRadialLightBurst: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createRadialLightBurst(options));
    }

    /**
     * Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param producerPoint Producer Point.
     * @param parametersAreSetAt Parameters Are Set At (0: Birth, 1: Each Frame).
     * @param renderQuality Render Quality [range 1..10].
     * @param waveType Wave Type (0: Polygon, 1: Image Contours, 2: Mask).
     * @param polygonSides Sides [range 3..64].
     * @param polygonCurveSize Curve Size [range 0..100].
     * @param polygonCurvyness Curvyness [range -100..100].
     * @param polygonStar Star.
     * @param polygonStarDepth Star Depth [range -1..1].
     * @param imageContourSourceLayer Source Layer.
     * @param imageContourSourceCenter Source Center.
     * @param imageContourValueChannel Value Channel (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
     * @param imageContourInvertInput Invert Input.
     * @param imageContourValueThreshold Value Threshold [range 0..255].
     * @param imageContourPreBlur Pre-Blur [range 0..100].
     * @param imageContourTolerance Tolerance [range 0..100].
     * @param imageContourContour Contour [range 0..100].
     * @param waveMaskMask Mask.
     * @param waveMotionFrequency Frequency [range 0.01..100].
     * @param waveMotionExpansion Expansion [range 0..10000].
     * @param waveMotionOrientation Orientation.
     * @param waveMotionDirection Direction.
     * @param waveMotionVelocity Velocity [range 0..10000].
     * @param waveMotionSpin Spin [range -3600..3600].
     * @param waveMotionLifespan Lifespan (sec) [range 0.01..100].
     * @param waveMotionReflection Reflection.
     * @param waveStrokeProfile Profile (0: Square, 1: Taper Front, 2: Taper Back, 3: Taper Both, 4: Sine, 5: Sawtooth Out, 6: Sawtooth In).
     * @param waveStrokeColor Color.
     * @param waveStrokeOpacity Opacity [range 0..100].
     * @param waveStrokeFadeInTime Fade-in Time [range 0..100].
     * @param waveStrokeFadeOutTime Fade-out Time [range 0..100].
     * @param waveStrokeStartWidth Start Width [range 0..1000].
     * @param waveStrokeEndWidth End Width [range 0..1000].
     *
     * @returns The configured effect model
     */
    static createRadioWaves(producerPoint: Vector2 | null, parametersAreSetAt: number | null, renderQuality: number | null, waveType: number | null, polygonSides: number | null, polygonCurveSize: number | null, polygonCurvyness: number | null, polygonStar: boolean | null, polygonStarDepth: number | null, imageContourSourceLayer: number | null, imageContourSourceCenter: Vector2 | null, imageContourValueChannel: number | null, imageContourInvertInput: boolean | null, imageContourValueThreshold: number | null, imageContourPreBlur: number | null, imageContourTolerance: number | null, imageContourContour: number | null, waveMaskMask: number | null, waveMotionFrequency: number | null, waveMotionExpansion: number | null, waveMotionOrientation: number | null, waveMotionDirection: number | null, waveMotionVelocity: number | null, waveMotionSpin: number | null, waveMotionLifespan: number | null, waveMotionReflection: boolean | null, waveStrokeProfile: number | null, waveStrokeColor: Color4 | null, waveStrokeOpacity: number | null, waveStrokeFadeInTime: number | null, waveStrokeFadeOutTime: number | null, waveStrokeStartWidth: number | null, waveStrokeEndWidth: number | null): Effect;
    /**
     * Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radio Waves` Generate effect.
     *
     * @returns The configured effect model
     */
    static createRadioWaves(options: CreateRadioWavesOptions): Effect;
    /**
     * Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radio Waves` Generate effect.
     *
     * @returns The configured effect model
     */
    static createRadioWaves(...args: unknown[]): Effect {
        const options: CreateRadioWavesOptions =
            args.length === 1 && isCreateRadioWavesOptions(args[0])
            ? args[0]
            : args.length === 33
            ? ({ producerPoint: args[0], parametersAreSetAt: args[1], renderQuality: args[2], waveType: args[3], polygonSides: args[4], polygonCurveSize: args[5], polygonCurvyness: args[6], polygonStar: args[7], polygonStarDepth: args[8], imageContourSourceLayer: args[9], imageContourSourceCenter: args[10], imageContourValueChannel: args[11], imageContourInvertInput: args[12], imageContourValueThreshold: args[13], imageContourPreBlur: args[14], imageContourTolerance: args[15], imageContourContour: args[16], waveMaskMask: args[17], waveMotionFrequency: args[18], waveMotionExpansion: args[19], waveMotionOrientation: args[20], waveMotionDirection: args[21], waveMotionVelocity: args[22], waveMotionSpin: args[23], waveMotionLifespan: args[24], waveMotionReflection: args[25], waveStrokeProfile: args[26], waveStrokeColor: args[27], waveStrokeOpacity: args[28], waveStrokeFadeInTime: args[29], waveStrokeFadeOutTime: args[30], waveStrokeStartWidth: args[31], waveStrokeEndWidth: args[32] } as CreateRadioWavesOptions)
            : (() => {
                  throw new TypeError(`createRadioWaves: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createRadioWaves(options));
    }

    /**
     * Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param scribble Scribble (0: Single Mask, 1: All Masks, 2: All Masks Using Modes).
     * @param mask Mask.
     * @param fillType Fill Type (0: Inside, 1: Centered Edge, 2: Inside Edge, 3: Outside Edge, 4: Left Edge, 5: Right Edge).
     * @param edgeOptionsEdgeWidth Edge Width [range 0..1000].
     * @param edgeOptionsEndCap End Cap (0: Round, 1: Butt, 2: Projecting).
     * @param edgeOptionsJoin Join (0: Round, 1: Miter, 2: Bevel).
     * @param edgeOptionsMiterLimit Miter Limit [range 1..100].
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param angle Angle.
     * @param strokeWidth Stroke Width [range 0.1..50].
     * @param strokeOptionsCurviness Curviness [range 0..100].
     * @param strokeOptionsCurvinessVariation Curviness Variation [range 0..100].
     * @param strokeOptionsSpacing Spacing [range 0.1..100].
     * @param strokeOptionsSpacingVariation Spacing Variation [range 0..100].
     * @param strokeOptionsPathOverlap Path Overlap [range -100..100].
     * @param strokeOptionsPathOverlapVariation Path Overlap Variation [range 0..100].
     * @param start Start [range 0..100].
     * @param end End [range 0..100].
     * @param startEndApplyTo Start/End Apply To (0: All Strokes, 1: Each Stroke).
     * @param fillPathsSequentially Fill Paths Sequentially.
     * @param wiggleType Wiggle Type (0: Static, 1: Jumpy, 2: Smooth).
     * @param wigglesPerSecond Wiggles/Second [range 0..100].
     * @param randomSeed Random Seed [range 0..10000].
     * @param composite Composite (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
     *
     * @returns The configured effect model
     */
    static createScribble(scribble: number | null, mask: number | null, fillType: number | null, edgeOptionsEdgeWidth: number | null, edgeOptionsEndCap: number | null, edgeOptionsJoin: number | null, edgeOptionsMiterLimit: number | null, color: Color4 | null, opacity: number | null, angle: number | null, strokeWidth: number | null, strokeOptionsCurviness: number | null, strokeOptionsCurvinessVariation: number | null, strokeOptionsSpacing: number | null, strokeOptionsSpacingVariation: number | null, strokeOptionsPathOverlap: number | null, strokeOptionsPathOverlapVariation: number | null, start: number | null, end: number | null, startEndApplyTo: number | null, fillPathsSequentially: boolean | null, wiggleType: number | null, wigglesPerSecond: number | null, randomSeed: number | null, composite: number | null): Effect;
    /**
     * Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scribble` Generate effect.
     *
     * @returns The configured effect model
     */
    static createScribble(options: CreateScribbleOptions): Effect;
    /**
     * Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scribble` Generate effect.
     *
     * @returns The configured effect model
     */
    static createScribble(...args: unknown[]): Effect {
        const options: CreateScribbleOptions =
            args.length === 1 && isCreateScribbleOptions(args[0])
            ? args[0]
            : args.length === 25
            ? ({ scribble: args[0], mask: args[1], fillType: args[2], edgeOptionsEdgeWidth: args[3], edgeOptionsEndCap: args[4], edgeOptionsJoin: args[5], edgeOptionsMiterLimit: args[6], color: args[7], opacity: args[8], angle: args[9], strokeWidth: args[10], strokeOptionsCurviness: args[11], strokeOptionsCurvinessVariation: args[12], strokeOptionsSpacing: args[13], strokeOptionsSpacingVariation: args[14], strokeOptionsPathOverlap: args[15], strokeOptionsPathOverlapVariation: args[16], start: args[17], end: args[18], startEndApplyTo: args[19], fillPathsSequentially: args[20], wiggleType: args[21], wigglesPerSecond: args[22], randomSeed: args[23], composite: args[24] } as CreateScribbleOptions)
            : (() => {
                  throw new TypeError(`createScribble: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createScribble(options));
    }

    /**
     * Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param path Path.
     * @param allMasks All Masks.
     * @param strokeSequentially Stroke Sequentially.
     * @param color Color.
     * @param brushSize Brush Size [range 0..200].
     * @param brushHardness Brush Hardness [range 0..100].
     * @param opacity Opacity [range 0..100].
     * @param start Start [range 0..100].
     * @param end End [range 0..100].
     * @param spacing Spacing [range 0..100].
     * @param paintStyle Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
     *
     * @returns The configured effect model
     */
    static createStroke(path: number | null, allMasks: boolean | null, strokeSequentially: boolean | null, color: Color4 | null, brushSize: number | null, brushHardness: number | null, opacity: number | null, start: number | null, end: number | null, spacing: number | null, paintStyle: number | null): Effect;
    /**
     * Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Stroke` Generate effect.
     *
     * @returns The configured effect model
     */
    static createStroke(options: CreateStrokeOptions): Effect;
    /**
     * Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Stroke` Generate effect.
     *
     * @returns The configured effect model
     */
    static createStroke(...args: unknown[]): Effect {
        const options: CreateStrokeOptions =
            args.length === 1 && isCreateStrokeOptions(args[0])
            ? args[0]
            : args.length === 11
            ? ({ path: args[0], allMasks: args[1], strokeSequentially: args[2], color: args[3], brushSize: args[4], brushHardness: args[5], opacity: args[6], start: args[7], end: args[8], spacing: args[9], paintStyle: args[10] } as CreateStrokeOptions)
            : (() => {
                  throw new TypeError(`createStroke: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createStroke(options));
    }

    /**
     * Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param stroke Stroke (0: Image Contours, 1: Mask/Path).
     * @param inputLayer Image Contours: Input Layer.
     * @param invertInput Image Contours: Invert Input.
     * @param ifLayerSizesDiffer Image Contours: If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
     * @param channel Image Contours: Channel (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Alpha).
     * @param threshold Image Contours: Threshold [range 0..100].
     * @param preBlur Image Contours: Pre-Blur [range 0..100].
     * @param tolerance Image Contours: Tolerance [range 0..1].
     * @param renderMode Image Contours: Render (0: All Contours, 1: Selected Contour).
     * @param selectedContour Image Contours: Selected Contour [range 1..1000].
     * @param shorterContoursHave Image Contours: Shorter Contours Have (0: Same Number of Segments, 1: Fewer Segments).
     * @param path Mask/Path: Path.
     * @param segments Segments: Segments [range 1..1000].
     * @param length Segments: Length [range 0..1].
     * @param segmentDistribution Segments: Segment Distribution (0: Bunched, 1: Even).
     * @param rotation Segments: Rotation.
     * @param randomPhase Segments: Random Phase.
     * @param randomSeed Segments: Random Seed [range 1..10000].
     * @param blendMode Rendering: Blend Mode (0: Transparent, 1: Over, 2: Under, 3: Stencil).
     * @param color Rendering: Color.
     * @param width Rendering: Width [range 0..100].
     * @param hardness Rendering: Hardness [range 0..1].
     * @param startOpacity Rendering: Start Opacity [range 0..1].
     * @param midpointOpacity Rendering: Mid-point Opacity [range 0..1].
     * @param midpointPosition Rendering: Mid-point Position [range 0..1].
     * @param endOpacity Rendering: End Opacity [range 0..1].
     *
     * @returns The configured effect model
     */
    static createVegas(stroke: number | null, inputLayer: number | null, invertInput: boolean | null, ifLayerSizesDiffer: number | null, channel: number | null, threshold: number | null, preBlur: number | null, tolerance: number | null, renderMode: number | null, selectedContour: number | null, shorterContoursHave: number | null, path: number | null, segments: number | null, length: number | null, segmentDistribution: number | null, rotation: number | null, randomPhase: boolean | null, randomSeed: number | null, blendMode: number | null, color: Color4 | null, width: number | null, hardness: number | null, startOpacity: number | null, midpointOpacity: number | null, midpointPosition: number | null, endOpacity: number | null): Effect;
    /**
     * Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vegas` Generate effect.
     *
     * @returns The configured effect model
     */
    static createVegas(options: CreateVegasOptions): Effect;
    /**
     * Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vegas` Generate effect.
     *
     * @returns The configured effect model
     */
    static createVegas(...args: unknown[]): Effect {
        const options: CreateVegasOptions =
            args.length === 1 && isCreateVegasOptions(args[0])
            ? args[0]
            : args.length === 26
            ? ({ stroke: args[0], inputLayer: args[1], invertInput: args[2], ifLayerSizesDiffer: args[3], channel: args[4], threshold: args[5], preBlur: args[6], tolerance: args[7], renderMode: args[8], selectedContour: args[9], shorterContoursHave: args[10], path: args[11], segments: args[12], length: args[13], segmentDistribution: args[14], rotation: args[15], randomPhase: args[16], randomSeed: args[17], blendMode: args[18], color: args[19], width: args[20], hardness: args[21], startOpacity: args[22], midpointOpacity: args[23], midpointPosition: args[24], endOpacity: args[25] } as CreateVegasOptions)
            : (() => {
                  throw new TypeError(`createVegas: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createVegas(options));
    }

    /**
     * Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param width Width [range 1..1000].
     * @param height Height [range 1..1000].
     * @param overlaps Overlaps [range 1..20].
     * @param direction Direction.
     * @param center Center.
     * @param coverage Coverage [range 0..100].
     * @param shadowing Shadowing [range 0..100].
     * @param texture Texture [range 0..100].
     *
     * @returns The configured effect model
     */
    static createWovenThreads(width: number | null, height: number | null, overlaps: number | null, direction: number | null, center: Vector2 | null, coverage: number | null, shadowing: number | null, texture: number | null): Effect;
    /**
     * Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Woven Threads` Generate effect.
     *
     * @returns The configured effect model
     */
    static createWovenThreads(options: CreateWovenThreadsOptions): Effect;
    /**
     * Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Woven Threads` Generate effect.
     *
     * @returns The configured effect model
     */
    static createWovenThreads(...args: unknown[]): Effect {
        const options: CreateWovenThreadsOptions =
            args.length === 1 && isCreateWovenThreadsOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ width: args[0], height: args[1], overlaps: args[2], direction: args[3], center: args[4], coverage: args[5], shadowing: args[6], texture: args[7] } as CreateWovenThreadsOptions)
            : (() => {
                  throw new TypeError(`createWovenThreads: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createWovenThreads(options));
    }

    /**
     * Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param brushPosition Brush Position.
     * @param color Color.
     * @param brushSize Brush Size [range 0..200].
     * @param brushHardness Brush Hardness [range 0..100].
     * @param brushOpacity Brush Opacity [range 0..100].
     * @param strokeLength Stroke Length (secs) [range 0..30].
     * @param brushSpacing Brush Spacing (secs) [range 0.001..5].
     * @param paintTimeProperties Paint Time Properties (0: None, 1: Opacity, 2: Color).
     * @param brushTimeProperties Brush Time Properties (0: None, 1: Size, 2: Hardness, 3: Size & Hardness).
     * @param paintStyle Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
     *
     * @returns The configured effect model
     */
    static createWriteOn(brushPosition: Vector2 | null, color: Color4 | null, brushSize: number | null, brushHardness: number | null, brushOpacity: number | null, strokeLength: number | null, brushSpacing: number | null, paintTimeProperties: number | null, brushTimeProperties: number | null, paintStyle: number | null): Effect;
    /**
     * Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Write-on` Generate effect.
     *
     * @returns The configured effect model
     */
    static createWriteOn(options: CreateWriteOnOptions): Effect;
    /**
     * Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Write-on` Generate effect.
     *
     * @returns The configured effect model
     */
    static createWriteOn(...args: unknown[]): Effect {
        const options: CreateWriteOnOptions =
            args.length === 1 && isCreateWriteOnOptions(args[0])
            ? args[0]
            : args.length === 10
            ? ({ brushPosition: args[0], color: args[1], brushSize: args[2], brushHardness: args[3], brushOpacity: args[4], strokeLength: args[5], brushSpacing: args[6], paintTimeProperties: args[7], brushTimeProperties: args[8], paintStyle: args[9] } as CreateWriteOnOptions)
            : (() => {
                  throw new TypeError(`createWriteOn: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new GenerateEffectsAPI(this.configuration).createWriteOn(options));
    }
}
