import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { ColorCorrectionEffectsAPI } from '../../../../api/effects/ColorCorrectionEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateAutoColorOptions, CreateAutoContrastOptions, CreateAutoLevelsOptions, CreateBlackWhiteOptions, CreateBrightnessContrastOptions, CreateBroadcastColorsOptions, CreateChangeColorOptions, CreateChangeToColorOptions, CreateChannelMixerOptions, CreateChannelOffsetOptions, CreateColorBalanceHLSOptions, CreateColorBalanceOptions, CreateColorGradingOptions, CreateColorLinkOptions, CreateColorNeutralizerOptions, CreateColorStabilizerOptions, CreateColoramaOptions, CreateConvolutionKernelOptions, CreateEqualizeOptions, CreateExposureOptions, CreateGammaPedestalGainOptions, CreateHueSaturationOptions, CreateLeaveColorOptions, CreateLevelsIndividualControlsOptions, CreateLevelsOptions, CreateMultiToneTintOptions, CreateOCIOCDLTransformOptions, CreateOCIOColorSpaceTransformOptions, CreateOCIODisplayTransformOptions, CreateOCIOFileTransformOptions, CreateOCIOLookTransformOptions, CreatePSArbitraryMapOptions, CreatePhotoFilterOptions, CreateSelectiveColorOptions, CreateShadowHighlightOptions, CreateTintOptions, CreateTritoneOptions, CreateVibranceOptions, CreateVideoLimiterOptions } from '../../../options';
import { isCreateAutoColorOptions, isCreateAutoContrastOptions, isCreateAutoLevelsOptions, isCreateBlackWhiteOptions, isCreateBrightnessContrastOptions, isCreateBroadcastColorsOptions, isCreateChangeColorOptions, isCreateChangeToColorOptions, isCreateChannelMixerOptions, isCreateChannelOffsetOptions, isCreateColorBalanceHLSOptions, isCreateColorBalanceOptions, isCreateColorGradingOptions, isCreateColorLinkOptions, isCreateColorNeutralizerOptions, isCreateColorStabilizerOptions, isCreateColoramaOptions, isCreateConvolutionKernelOptions, isCreateEqualizeOptions, isCreateExposureOptions, isCreateGammaPedestalGainOptions, isCreateHueSaturationOptions, isCreateLeaveColorOptions, isCreateLevelsIndividualControlsOptions, isCreateLevelsOptions, isCreateMultiToneTintOptions, isCreateOCIOCDLTransformOptions, isCreateOCIOColorSpaceTransformOptions, isCreateOCIODisplayTransformOptions, isCreateOCIOFileTransformOptions, isCreateOCIOLookTransformOptions, isCreatePSArbitraryMapOptions, isCreatePhotoFilterOptions, isCreateSelectiveColorOptions, isCreateShadowHighlightOptions, isCreateTintOptions, isCreateTritoneOptions, isCreateVibranceOptions, isCreateVideoLimiterOptions } from '../../../options';

/**
 * The stateless osbClient `ColorCorrectionEffects` base client.
 */
export abstract class ColorCorrectionEffects {
    /** The stateless native bridge configuration resolved by the `ColorCorrectionEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `ColorCorrectionEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `ColorCorrectionEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `ColorCorrectionEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param temporalSmoothing Temporal Smoothing (seconds) [range 0..4].
     * @param sceneDetect Scene Detect.
     * @param blackClip Black Clip [range 0..49].
     * @param whiteClip White Clip [range 0..49].
     * @param snapNeutralMidtones Snap Neutral Midtones.
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createAutoColor(temporalSmoothing: number | null, sceneDetect: boolean | null, blackClip: number | null, whiteClip: number | null, snapNeutralMidtones: boolean | null, blend: number | null): Effect;
    /**
     * Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Auto Color` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createAutoColor(options: CreateAutoColorOptions): Effect;
    /**
     * Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Auto Color` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createAutoColor(...args: unknown[]): Effect {
        const options: CreateAutoColorOptions =
            args.length === 1 && isCreateAutoColorOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ temporalSmoothing: args[0], sceneDetect: args[1], blackClip: args[2], whiteClip: args[3], snapNeutralMidtones: args[4], blend: args[5] } as CreateAutoColorOptions)
            : (() => {
                  throw new TypeError(`createAutoColor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createAutoColor(options));
    }

    /**
     * Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param temporalSmoothing Temporal Smoothing (seconds) [range 0..4].
     * @param sceneDetect Scene Detect.
     * @param blackClip Black Clip [range 0..49].
     * @param whiteClip White Clip [range 0..49].
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createAutoContrast(temporalSmoothing: number | null, sceneDetect: boolean | null, blackClip: number | null, whiteClip: number | null, blend: number | null): Effect;
    /**
     * Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Auto Contrast` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createAutoContrast(options: CreateAutoContrastOptions): Effect;
    /**
     * Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Auto Contrast` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createAutoContrast(...args: unknown[]): Effect {
        const options: CreateAutoContrastOptions =
            args.length === 1 && isCreateAutoContrastOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ temporalSmoothing: args[0], sceneDetect: args[1], blackClip: args[2], whiteClip: args[3], blend: args[4] } as CreateAutoContrastOptions)
            : (() => {
                  throw new TypeError(`createAutoContrast: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createAutoContrast(options));
    }

    /**
     * Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param temporalSmoothing Temporal Smoothing (seconds) [range 0..4].
     * @param sceneDetect Scene Detect.
     * @param blackClip Black Clip [range 0..49].
     * @param whiteClip White Clip [range 0..49].
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createAutoLevels(temporalSmoothing: number | null, sceneDetect: boolean | null, blackClip: number | null, whiteClip: number | null, blend: number | null): Effect;
    /**
     * Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Auto Levels` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createAutoLevels(options: CreateAutoLevelsOptions): Effect;
    /**
     * Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Auto Levels` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createAutoLevels(...args: unknown[]): Effect {
        const options: CreateAutoLevelsOptions =
            args.length === 1 && isCreateAutoLevelsOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ temporalSmoothing: args[0], sceneDetect: args[1], blackClip: args[2], whiteClip: args[3], blend: args[4] } as CreateAutoLevelsOptions)
            : (() => {
                  throw new TypeError(`createAutoLevels: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createAutoLevels(options));
    }

    /**
     * Create a configured `Black & White` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param reds Reds [range -200..300].
     * @param yellows Yellows [range -200..300].
     * @param greens Greens [range -200..300].
     * @param cyans Cyans [range -200..300].
     * @param blues Blues [range -200..300].
     * @param magentas Magentas [range -200..300].
     * @param tint Tint.
     * @param tintColor Tint Color.
     *
     * @returns The configured effect model
     */
    static createBlackWhite(reds: number | null, yellows: number | null, greens: number | null, cyans: number | null, blues: number | null, magentas: number | null, tint: boolean | null, tintColor: Color4 | null): Effect;
    /**
     * Create a configured `Black & White` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Black & White` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createBlackWhite(options: CreateBlackWhiteOptions): Effect;
    /**
     * Create a configured `Black & White` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Black & White` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createBlackWhite(...args: unknown[]): Effect {
        const options: CreateBlackWhiteOptions =
            args.length === 1 && isCreateBlackWhiteOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ reds: args[0], yellows: args[1], greens: args[2], cyans: args[3], blues: args[4], magentas: args[5], tint: args[6], tintColor: args[7] } as CreateBlackWhiteOptions)
            : (() => {
                  throw new TypeError(`createBlackWhite: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createBlackWhite(options));
    }

    /**
     * Create a configured `Brightness & Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param brightness Brightness [range -150..150].
     * @param contrast Contrast [range -100..100].
     * @param useLegacy Use Legacy.
     *
     * @returns The configured effect model
     */
    static createBrightnessContrast(brightness: number | null, contrast: number | null, useLegacy: boolean | null): Effect;
    /**
     * Create a configured `Brightness & Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Brightness & Contrast` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createBrightnessContrast(options: CreateBrightnessContrastOptions): Effect;
    /**
     * Create a configured `Brightness & Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Brightness & Contrast` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createBrightnessContrast(...args: unknown[]): Effect {
        const options: CreateBrightnessContrastOptions =
            args.length === 1 && isCreateBrightnessContrastOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ brightness: args[0], contrast: args[1], useLegacy: args[2] } as CreateBrightnessContrastOptions)
            : (() => {
                  throw new TypeError(`createBrightnessContrast: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createBrightnessContrast(options));
    }

    /**
     * Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param locale Broadcast Locale (0: NTSC, 1: PAL).
     * @param howToMakeSafe How To Make Color Safe (0: Reduce Luminance, 1: Reduce Saturation, 2: Key Out Unsafe, 3: Key Out Safe).
     * @param maxSignal Maximum Signal Amplitude (IRE) [range 90..120].
     *
     * @returns The configured effect model
     */
    static createBroadcastColors(locale: number | null, howToMakeSafe: number | null, maxSignal: number | null): Effect;
    /**
     * Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Broadcast Colors` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createBroadcastColors(options: CreateBroadcastColorsOptions): Effect;
    /**
     * Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Broadcast Colors` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createBroadcastColors(...args: unknown[]): Effect {
        const options: CreateBroadcastColorsOptions =
            args.length === 1 && isCreateBroadcastColorsOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ locale: args[0], howToMakeSafe: args[1], maxSignal: args[2] } as CreateBroadcastColorsOptions)
            : (() => {
                  throw new TypeError(`createBroadcastColors: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createBroadcastColors(options));
    }

    /**
     * Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Corrected Layer, 1: Color Correction Mask).
     * @param hueTransform Hue Transform [range -1800..1800].
     * @param lightnessTransform Lightness Transform [range -100..100].
     * @param saturationTransform Saturation Transform [range -100..100].
     * @param colorToChange Color To Change.
     * @param matchingTolerance Matching Tolerance [range 0..100].
     * @param matchingSoftness Matching Softness [range 0..100].
     * @param matchColors Match Colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
     * @param invertColorCorrectionMask Invert Color Correction Mask.
     *
     * @returns The configured effect model
     */
    static createChangeColor(view: number | null, hueTransform: number | null, lightnessTransform: number | null, saturationTransform: number | null, colorToChange: Color4 | null, matchingTolerance: number | null, matchingSoftness: number | null, matchColors: number | null, invertColorCorrectionMask: boolean | null): Effect;
    /**
     * Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Change Color` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createChangeColor(options: CreateChangeColorOptions): Effect;
    /**
     * Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Change Color` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createChangeColor(...args: unknown[]): Effect {
        const options: CreateChangeColorOptions =
            args.length === 1 && isCreateChangeColorOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ view: args[0], hueTransform: args[1], lightnessTransform: args[2], saturationTransform: args[3], colorToChange: args[4], matchingTolerance: args[5], matchingSoftness: args[6], matchColors: args[7], invertColorCorrectionMask: args[8] } as CreateChangeColorOptions)
            : (() => {
                  throw new TypeError(`createChangeColor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createChangeColor(options));
    }

    /**
     * Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param from From.
     * @param to To.
     * @param change Change (0: Hue, 1: Hue & Lightness, 2: Hue & Saturation, 3: Hue, Lightness & Saturation).
     * @param changeBy Change By (0: Setting To Color, 1: Transforming To Color).
     * @param toleranceGroupHue Hue [range 0..100].
     * @param toleranceGroupLightness Lightness [range 0..100].
     * @param toleranceGroupSaturation Saturation [range 0..100].
     * @param softness Softness [range 0..100].
     * @param viewCorrectionMatte View Correction Matte.
     *
     * @returns The configured effect model
     */
    static createChangeToColor(from: Color4 | null, to: Color4 | null, change: number | null, changeBy: number | null, toleranceGroupHue: number | null, toleranceGroupLightness: number | null, toleranceGroupSaturation: number | null, softness: number | null, viewCorrectionMatte: boolean | null): Effect;
    /**
     * Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Change to Color` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createChangeToColor(options: CreateChangeToColorOptions): Effect;
    /**
     * Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Change to Color` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createChangeToColor(...args: unknown[]): Effect {
        const options: CreateChangeToColorOptions =
            args.length === 1 && isCreateChangeToColorOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ from: args[0], to: args[1], change: args[2], changeBy: args[3], toleranceGroupHue: args[4], toleranceGroupLightness: args[5], toleranceGroupSaturation: args[6], softness: args[7], viewCorrectionMatte: args[8] } as CreateChangeToColorOptions)
            : (() => {
                  throw new TypeError(`createChangeToColor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createChangeToColor(options));
    }

    /**
     * Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param rr Red-Red [range -200..200].
     * @param rg Red-Green [range -200..200].
     * @param rb Red-Blue [range -200..200].
     * @param rc Red-Const [range -200..200].
     * @param gr Green-Red [range -200..200].
     * @param gg Green-Green [range -200..200].
     * @param gb Green-Blue [range -200..200].
     * @param gc Green-Const [range -200..200].
     * @param br Blue-Red [range -200..200].
     * @param bg Blue-Green [range -200..200].
     * @param bb Blue-Blue [range -200..200].
     * @param bc Blue-Const [range -200..200].
     * @param monochrome Monochrome.
     *
     * @returns The configured effect model
     */
    static createChannelMixer(rr: number | null, rg: number | null, rb: number | null, rc: number | null, gr: number | null, gg: number | null, gb: number | null, gc: number | null, br: number | null, bg: number | null, bb: number | null, bc: number | null, monochrome: boolean | null): Effect;
    /**
     * Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Mixer` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createChannelMixer(options: CreateChannelMixerOptions): Effect;
    /**
     * Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Mixer` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createChannelMixer(...args: unknown[]): Effect {
        const options: CreateChannelMixerOptions =
            args.length === 1 && isCreateChannelMixerOptions(args[0])
            ? args[0]
            : args.length === 13
            ? ({ rr: args[0], rg: args[1], rb: args[2], rc: args[3], gr: args[4], gg: args[5], gb: args[6], gc: args[7], br: args[8], bg: args[9], bb: args[10], bc: args[11], monochrome: args[12] } as CreateChannelMixerOptions)
            : (() => {
                  throw new TypeError(`createChannelMixer: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createChannelMixer(options));
    }

    /**
     * Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param redPhase Red Phase.
     * @param greenPhase Green Phase.
     * @param bluePhase Blue Phase.
     * @param overflow Overflow (0: Wrap, 1: Solarize, 2: Polarize).
     *
     * @returns The configured effect model
     */
    static createChannelOffset(redPhase: number | null, greenPhase: number | null, bluePhase: number | null, overflow: number | null): Effect;
    /**
     * Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Offset` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createChannelOffset(options: CreateChannelOffsetOptions): Effect;
    /**
     * Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Offset` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createChannelOffset(...args: unknown[]): Effect {
        const options: CreateChannelOffsetOptions =
            args.length === 1 && isCreateChannelOffsetOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ redPhase: args[0], greenPhase: args[1], bluePhase: args[2], overflow: args[3] } as CreateChannelOffsetOptions)
            : (() => {
                  throw new TypeError(`createChannelOffset: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createChannelOffset(options));
    }

    /**
     * Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param shadowRed Shadow Red Balance [range -100..100].
     * @param shadowGreen Shadow Green Balance [range -100..100].
     * @param shadowBlue Shadow Blue Balance [range -100..100].
     * @param midRed Midtone Red Balance [range -100..100].
     * @param midGreen Midtone Green Balance [range -100..100].
     * @param midBlue Midtone Blue Balance [range -100..100].
     * @param hiRed Highlight Red Balance [range -100..100].
     * @param hiGreen Highlight Green Balance [range -100..100].
     * @param hiBlue Highlight Blue Balance [range -100..100].
     * @param preserveLuminosity Preserve Luminosity.
     *
     * @returns The configured effect model
     */
    static createColorBalance(shadowRed: number | null, shadowGreen: number | null, shadowBlue: number | null, midRed: number | null, midGreen: number | null, midBlue: number | null, hiRed: number | null, hiGreen: number | null, hiBlue: number | null, preserveLuminosity: boolean | null): Effect;
    /**
     * Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Balance` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorBalance(options: CreateColorBalanceOptions): Effect;
    /**
     * Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Balance` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorBalance(...args: unknown[]): Effect {
        const options: CreateColorBalanceOptions =
            args.length === 1 && isCreateColorBalanceOptions(args[0])
            ? args[0]
            : args.length === 10
            ? ({ shadowRed: args[0], shadowGreen: args[1], shadowBlue: args[2], midRed: args[3], midGreen: args[4], midBlue: args[5], hiRed: args[6], hiGreen: args[7], hiBlue: args[8], preserveLuminosity: args[9] } as CreateColorBalanceOptions)
            : (() => {
                  throw new TypeError(`createColorBalance: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createColorBalance(options));
    }

    /**
     * Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param hue Hue.
     * @param lightness Lightness [range -100..100].
     * @param saturation Saturation [range -100..100].
     *
     * @returns The configured effect model
     */
    static createColorBalanceHLS(hue: number | null, lightness: number | null, saturation: number | null): Effect;
    /**
     * Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Balance (HLS)` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorBalanceHLS(options: CreateColorBalanceHLSOptions): Effect;
    /**
     * Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Balance (HLS)` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorBalanceHLS(...args: unknown[]): Effect {
        const options: CreateColorBalanceHLSOptions =
            args.length === 1 && isCreateColorBalanceHLSOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ hue: args[0], lightness: args[1], saturation: args[2] } as CreateColorBalanceHLSOptions)
            : (() => {
                  throw new TypeError(`createColorBalanceHLS: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createColorBalanceHLS(options));
    }

    /**
     * Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param highDynamicRange High Dynamic Range.
     * @param basicCorrectionInputLut Input LUT (0: None, 1: Custom).
     * @param basicCorrectionInputLutFile Input LUT File.
     * @param basicCorrectionWhiteBalanceTemperature Temperature [range -300..300].
     * @param basicCorrectionWhiteBalanceTint Tint [range -300..300].
     * @param basicCorrectionToneExposure Exposure [range -7..7].
     * @param basicCorrectionToneContrast Contrast [range -150..150].
     * @param basicCorrectionToneHighlights Highlights [range -150..150].
     * @param basicCorrectionToneShadows Shadows [range -150..150].
     * @param basicCorrectionToneWhites Whites [range -150..150].
     * @param basicCorrectionToneBlacks Blacks [range -150..150].
     * @param basicCorrectionToneHdrWhite HDR White [range 100..10000].
     * @param basicCorrectionToneHdrSpecular HDR Specular [range -150..150].
     * @param basicCorrectionSaturation Saturation [range 0..300].
     * @param creativeLook Look (0: None, 1: Custom, 2: EC Warm Film, 3: EC Cool Night, 4: EC Bleach Bypass, 5: EC Teal & Orange, 6: EC Faded Matte, 7: EC Monochrome).
     * @param creativeLookFile Look File.
     * @param creativeLookIntensity Intensity [range 0..200].
     * @param creativeAdjustmentsFadedFilm Faded Film [range 0..150].
     * @param creativeAdjustmentsSharpen Sharpen [range -100..100].
     * @param creativeAdjustmentsVibrance Vibrance [range -100..100].
     * @param creativeAdjustmentsCreativeSaturation Saturation [range 0..300].
     * @param creativeAdjustmentsShadowTint Shadow Tint.
     * @param creativeAdjustmentsHighlightTint Highlight Tint.
     * @param creativeAdjustmentsTintBalance Tint Balance [range -150..150].
     * @param curvesCurveMasterShadows RGB Curve Shadows [range -100..100].
     * @param curvesCurveMasterMidtones RGB Curve Midtones [range -100..100].
     * @param curvesCurveMasterHighlights RGB Curve Highlights [range -100..100].
     * @param curvesCurveRedShadows Red Curve Shadows [range -100..100].
     * @param curvesCurveRedMidtones Red Curve Midtones [range -100..100].
     * @param curvesCurveRedHighlights Red Curve Highlights [range -100..100].
     * @param curvesCurveGreenShadows Green Curve Shadows [range -100..100].
     * @param curvesCurveGreenMidtones Green Curve Midtones [range -100..100].
     * @param curvesCurveGreenHighlights Green Curve Highlights [range -100..100].
     * @param curvesCurveBlueShadows Blue Curve Shadows [range -100..100].
     * @param curvesCurveBlueMidtones Blue Curve Midtones [range -100..100].
     * @param curvesCurveBlueHighlights Blue Curve Highlights [range -100..100].
     * @param colorWheelsShadowsWheel Shadows.
     * @param colorWheelsMidtonesWheel Midtones.
     * @param colorWheelsHighlightsWheel Highlights.
     * @param hslSecondaryKeyHueEnabled H.
     * @param hslSecondaryKeyHueCenter Hue Center.
     * @param hslSecondaryKeyHueRange Hue Range [range 0..180].
     * @param hslSecondaryKeyHueSoftness Hue Softness [range 0..180].
     * @param hslSecondaryKeySaturationEnabled S.
     * @param hslSecondaryKeySaturationLow Saturation Low [range 0..100].
     * @param hslSecondaryKeySaturationHigh Saturation High [range 0..100].
     * @param hslSecondaryKeySaturationSoftness Saturation Softness [range 0..100].
     * @param hslSecondaryKeyLightnessEnabled L.
     * @param hslSecondaryKeyLightnessLow Lightness Low [range 0..100].
     * @param hslSecondaryKeyLightnessHigh Lightness High [range 0..100].
     * @param hslSecondaryKeyLightnessSoftness Lightness Softness [range 0..100].
     * @param hslSecondaryKeyShowMask Show Mask.
     * @param hslSecondaryKeyMaskStyle Mask Style (0: Color/Gray, 1: Color/Black, 2: White/Black).
     * @param hslSecondaryKeyInvertMask Invert Mask.
     * @param hslSecondaryRefineDenoise Denoise [range 0..100].
     * @param hslSecondaryRefineBlur Blur [range 0..1000].
     * @param hslSecondaryCorrectionCorrectionWheel Correction.
     * @param hslSecondaryCorrectionTemperature Temperature [range -300..300].
     * @param hslSecondaryCorrectionTint Tint [range -300..300].
     * @param hslSecondaryCorrectionContrast Contrast [range -150..150].
     * @param hslSecondaryCorrectionSharpen Sharpen [range -100..100].
     * @param hslSecondaryCorrectionSaturation Saturation [range 0..300].
     * @param vignetteVignetteAmount Amount [range -5..5].
     * @param vignetteVignetteMidpoint Midpoint [range 0..100].
     * @param vignetteVignetteRoundness Roundness [range -100..100].
     * @param vignetteVignetteFeather Feather [range 0..100].
     *
     * @returns The configured effect model
     */
    static createColorGrading(highDynamicRange: boolean | null, basicCorrectionInputLut: number | null, basicCorrectionInputLutFile: string | null, basicCorrectionWhiteBalanceTemperature: number | null, basicCorrectionWhiteBalanceTint: number | null, basicCorrectionToneExposure: number | null, basicCorrectionToneContrast: number | null, basicCorrectionToneHighlights: number | null, basicCorrectionToneShadows: number | null, basicCorrectionToneWhites: number | null, basicCorrectionToneBlacks: number | null, basicCorrectionToneHdrWhite: number | null, basicCorrectionToneHdrSpecular: number | null, basicCorrectionSaturation: number | null, creativeLook: number | null, creativeLookFile: string | null, creativeLookIntensity: number | null, creativeAdjustmentsFadedFilm: number | null, creativeAdjustmentsSharpen: number | null, creativeAdjustmentsVibrance: number | null, creativeAdjustmentsCreativeSaturation: number | null, creativeAdjustmentsShadowTint: Color4 | null, creativeAdjustmentsHighlightTint: Color4 | null, creativeAdjustmentsTintBalance: number | null, curvesCurveMasterShadows: number | null, curvesCurveMasterMidtones: number | null, curvesCurveMasterHighlights: number | null, curvesCurveRedShadows: number | null, curvesCurveRedMidtones: number | null, curvesCurveRedHighlights: number | null, curvesCurveGreenShadows: number | null, curvesCurveGreenMidtones: number | null, curvesCurveGreenHighlights: number | null, curvesCurveBlueShadows: number | null, curvesCurveBlueMidtones: number | null, curvesCurveBlueHighlights: number | null, colorWheelsShadowsWheel: Color4 | null, colorWheelsMidtonesWheel: Color4 | null, colorWheelsHighlightsWheel: Color4 | null, hslSecondaryKeyHueEnabled: boolean | null, hslSecondaryKeyHueCenter: number | null, hslSecondaryKeyHueRange: number | null, hslSecondaryKeyHueSoftness: number | null, hslSecondaryKeySaturationEnabled: boolean | null, hslSecondaryKeySaturationLow: number | null, hslSecondaryKeySaturationHigh: number | null, hslSecondaryKeySaturationSoftness: number | null, hslSecondaryKeyLightnessEnabled: boolean | null, hslSecondaryKeyLightnessLow: number | null, hslSecondaryKeyLightnessHigh: number | null, hslSecondaryKeyLightnessSoftness: number | null, hslSecondaryKeyShowMask: boolean | null, hslSecondaryKeyMaskStyle: number | null, hslSecondaryKeyInvertMask: boolean | null, hslSecondaryRefineDenoise: number | null, hslSecondaryRefineBlur: number | null, hslSecondaryCorrectionCorrectionWheel: Color4 | null, hslSecondaryCorrectionTemperature: number | null, hslSecondaryCorrectionTint: number | null, hslSecondaryCorrectionContrast: number | null, hslSecondaryCorrectionSharpen: number | null, hslSecondaryCorrectionSaturation: number | null, vignetteVignetteAmount: number | null, vignetteVignetteMidpoint: number | null, vignetteVignetteRoundness: number | null, vignetteVignetteFeather: number | null): Effect;
    /**
     * Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Grading` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorGrading(options: CreateColorGradingOptions): Effect;
    /**
     * Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Grading` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorGrading(...args: unknown[]): Effect {
        const options: CreateColorGradingOptions =
            args.length === 1 && isCreateColorGradingOptions(args[0])
            ? args[0]
            : args.length === 66
            ? ({ highDynamicRange: args[0], basicCorrectionInputLut: args[1], basicCorrectionInputLutFile: args[2], basicCorrectionWhiteBalanceTemperature: args[3], basicCorrectionWhiteBalanceTint: args[4], basicCorrectionToneExposure: args[5], basicCorrectionToneContrast: args[6], basicCorrectionToneHighlights: args[7], basicCorrectionToneShadows: args[8], basicCorrectionToneWhites: args[9], basicCorrectionToneBlacks: args[10], basicCorrectionToneHdrWhite: args[11], basicCorrectionToneHdrSpecular: args[12], basicCorrectionSaturation: args[13], creativeLook: args[14], creativeLookFile: args[15], creativeLookIntensity: args[16], creativeAdjustmentsFadedFilm: args[17], creativeAdjustmentsSharpen: args[18], creativeAdjustmentsVibrance: args[19], creativeAdjustmentsCreativeSaturation: args[20], creativeAdjustmentsShadowTint: args[21], creativeAdjustmentsHighlightTint: args[22], creativeAdjustmentsTintBalance: args[23], curvesCurveMasterShadows: args[24], curvesCurveMasterMidtones: args[25], curvesCurveMasterHighlights: args[26], curvesCurveRedShadows: args[27], curvesCurveRedMidtones: args[28], curvesCurveRedHighlights: args[29], curvesCurveGreenShadows: args[30], curvesCurveGreenMidtones: args[31], curvesCurveGreenHighlights: args[32], curvesCurveBlueShadows: args[33], curvesCurveBlueMidtones: args[34], curvesCurveBlueHighlights: args[35], colorWheelsShadowsWheel: args[36], colorWheelsMidtonesWheel: args[37], colorWheelsHighlightsWheel: args[38], hslSecondaryKeyHueEnabled: args[39], hslSecondaryKeyHueCenter: args[40], hslSecondaryKeyHueRange: args[41], hslSecondaryKeyHueSoftness: args[42], hslSecondaryKeySaturationEnabled: args[43], hslSecondaryKeySaturationLow: args[44], hslSecondaryKeySaturationHigh: args[45], hslSecondaryKeySaturationSoftness: args[46], hslSecondaryKeyLightnessEnabled: args[47], hslSecondaryKeyLightnessLow: args[48], hslSecondaryKeyLightnessHigh: args[49], hslSecondaryKeyLightnessSoftness: args[50], hslSecondaryKeyShowMask: args[51], hslSecondaryKeyMaskStyle: args[52], hslSecondaryKeyInvertMask: args[53], hslSecondaryRefineDenoise: args[54], hslSecondaryRefineBlur: args[55], hslSecondaryCorrectionCorrectionWheel: args[56], hslSecondaryCorrectionTemperature: args[57], hslSecondaryCorrectionTint: args[58], hslSecondaryCorrectionContrast: args[59], hslSecondaryCorrectionSharpen: args[60], hslSecondaryCorrectionSaturation: args[61], vignetteVignetteAmount: args[62], vignetteVignetteMidpoint: args[63], vignetteVignetteRoundness: args[64], vignetteVignetteFeather: args[65] } as CreateColorGradingOptions)
            : (() => {
                  throw new TypeError(`createColorGrading: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createColorGrading(options));
    }

    /**
     * Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param sourceLayer Source Layer.
     * @param sampleSource Sample (0: Average, 1: Median, 2: Brightest, 3: Darkest, 4: Max RGB, 5: Min RGB, 6: Average Alpha, 7: Median Alpha, 8: Max Alpha, 9: Min Alpha).
     * @param clip Clip [range 0..100].
     * @param stencilOriginalAlpha Stencil Original Alpha.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Hue, 11: Color, 12: Luminosity).
     *
     * @returns The configured effect model
     */
    static createColorLink(sourceLayer: number | null, sampleSource: number | null, clip: number | null, stencilOriginalAlpha: boolean | null, opacity: number | null, blendingMode: number | null): Effect;
    /**
     * Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Link` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorLink(options: CreateColorLinkOptions): Effect;
    /**
     * Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Link` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorLink(...args: unknown[]): Effect {
        const options: CreateColorLinkOptions =
            args.length === 1 && isCreateColorLinkOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ sourceLayer: args[0], sampleSource: args[1], clip: args[2], stencilOriginalAlpha: args[3], opacity: args[4], blendingMode: args[5] } as CreateColorLinkOptions)
            : (() => {
                  throw new TypeError(`createColorLink: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createColorLink(options));
    }

    /**
     * Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param shadowsUnbalance Shadows Unbalance.
     * @param shadowsBalance Shadows Balance.
     * @param midtonesUnbalance Midtones Unbalance.
     * @param midtonesBalance Midtones Balance.
     * @param highlightsUnbalance Highlights Unbalance.
     * @param highlightsBalance Highlights Balance.
     * @param pinning Pinning [range 0..100].
     * @param blendWOriginal Blend w. Original [range 0..100].
     * @param darks Darks [range -100..100].
     * @param brights Brights [range -100..100].
     * @param contrast Contrast [range -100..100].
     * @param view View (0: Final Output, 1: Correction).
     *
     * @returns The configured effect model
     */
    static createColorNeutralizer(shadowsUnbalance: Color4 | null, shadowsBalance: Color4 | null, midtonesUnbalance: Color4 | null, midtonesBalance: Color4 | null, highlightsUnbalance: Color4 | null, highlightsBalance: Color4 | null, pinning: number | null, blendWOriginal: number | null, darks: number | null, brights: number | null, contrast: number | null, view: number | null): Effect;
    /**
     * Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Neutralizer` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorNeutralizer(options: CreateColorNeutralizerOptions): Effect;
    /**
     * Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Neutralizer` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorNeutralizer(...args: unknown[]): Effect {
        const options: CreateColorNeutralizerOptions =
            args.length === 1 && isCreateColorNeutralizerOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ shadowsUnbalance: args[0], shadowsBalance: args[1], midtonesUnbalance: args[2], midtonesBalance: args[3], highlightsUnbalance: args[4], highlightsBalance: args[5], pinning: args[6], blendWOriginal: args[7], darks: args[8], brights: args[9], contrast: args[10], view: args[11] } as CreateColorNeutralizerOptions)
            : (() => {
                  throw new TypeError(`createColorNeutralizer: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createColorNeutralizer(options));
    }

    /**
     * Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param referenceFrame Reference Frame (s) [range -100000..100000].
     * @param stabilize Stabilize (0: Brightness, 1: Levels, 2: Curves).
     * @param blackPoint Black Point.
     * @param midPoint Mid Point.
     * @param whitePoint White Point.
     * @param sampleSize Sample Size [range 1..100].
     *
     * @returns The configured effect model
     */
    static createColorStabilizer(referenceFrame: number | null, stabilize: number | null, blackPoint: Vector2 | null, midPoint: Vector2 | null, whitePoint: Vector2 | null, sampleSize: number | null): Effect;
    /**
     * Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Stabilizer` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorStabilizer(options: CreateColorStabilizerOptions): Effect;
    /**
     * Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Stabilizer` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorStabilizer(...args: unknown[]): Effect {
        const options: CreateColorStabilizerOptions =
            args.length === 1 && isCreateColorStabilizerOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ referenceFrame: args[0], stabilize: args[1], blackPoint: args[2], midPoint: args[3], whitePoint: args[4], sampleSize: args[5] } as CreateColorStabilizerOptions)
            : (() => {
                  throw new TypeError(`createColorStabilizer: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createColorStabilizer(options));
    }

    /**
     * Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param inputPhaseMode Get Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
     * @param inputPhaseAddPhase Add Phase.
     * @param inputPhaseAddPhaseFrom Add Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
     * @param inputPhaseAddMode Add Mode (0: Wrap, 1: Clamp, 2: Average, 3: Screen).
     * @param inputPhasePhaseShift Phase Shift.
     * @param outputCycleUsePresetPalette Use Preset Palette (0: Hue Cycle, 1: Ramp Grayscale, 2: Fire, 3: Ice, 4: Ramp Red, 5: Ramp Green, 6: Ramp Blue, 7: Pastel Cycle, 8: Custom).
     * @param outputCyclePalette Output Cycle.
     * @param outputCycleCycles Cycle Repetitions [range 0..100].
     * @param outputCycleInterpolatePalette Interpolate Palette.
     * @param modifyModify Modify (0: All, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Red & Green, 9: Green & Blue, 10: Blue & Red, 11: None).
     * @param modifyModifyAlpha Modify Alpha.
     * @param modifyChangeEmptyPixels Change Empty Pixels.
     * @param pixelSelectionMatchingColor Matching Color.
     * @param pixelSelectionMatchingTolerance Matching Tolerance [range 0..100].
     * @param pixelSelectionMatchingSoftness Matching Softness [range 0..100].
     * @param pixelSelectionMatchingMode Matching Mode (0: Off, 1: RGB, 2: Hue, 3: Chroma).
     * @param maskingMaskLayer Mask Layer.
     * @param maskingMaskingMode Masking Mode (0: Off, 1: Luminance, 2: Inverted Luminance, 3: Alpha, 4: Inverted Alpha).
     * @param maskingCompositeOverLayer Composite Over Layer.
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createColorama(inputPhaseMode: number | null, inputPhaseAddPhase: number | null, inputPhaseAddPhaseFrom: number | null, inputPhaseAddMode: number | null, inputPhasePhaseShift: number | null, outputCycleUsePresetPalette: number | null, outputCyclePalette: string | null, outputCycleCycles: number | null, outputCycleInterpolatePalette: boolean | null, modifyModify: number | null, modifyModifyAlpha: boolean | null, modifyChangeEmptyPixels: boolean | null, pixelSelectionMatchingColor: Color4 | null, pixelSelectionMatchingTolerance: number | null, pixelSelectionMatchingSoftness: number | null, pixelSelectionMatchingMode: number | null, maskingMaskLayer: number | null, maskingMaskingMode: number | null, maskingCompositeOverLayer: boolean | null, blend: number | null): Effect;
    /**
     * Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Colorama` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorama(options: CreateColoramaOptions): Effect;
    /**
     * Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Colorama` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createColorama(...args: unknown[]): Effect {
        const options: CreateColoramaOptions =
            args.length === 1 && isCreateColoramaOptions(args[0])
            ? args[0]
            : args.length === 20
            ? ({ inputPhaseMode: args[0], inputPhaseAddPhase: args[1], inputPhaseAddPhaseFrom: args[2], inputPhaseAddMode: args[3], inputPhasePhaseShift: args[4], outputCycleUsePresetPalette: args[5], outputCyclePalette: args[6], outputCycleCycles: args[7], outputCycleInterpolatePalette: args[8], modifyModify: args[9], modifyModifyAlpha: args[10], modifyChangeEmptyPixels: args[11], pixelSelectionMatchingColor: args[12], pixelSelectionMatchingTolerance: args[13], pixelSelectionMatchingSoftness: args[14], pixelSelectionMatchingMode: args[15], maskingMaskLayer: args[16], maskingMaskingMode: args[17], maskingCompositeOverLayer: args[18], blend: args[19] } as CreateColoramaOptions)
            : (() => {
                  throw new TypeError(`createColorama: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createColorama(options));
    }

    /**
     * Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param k1 Top Left [range -100..100].
     * @param k2 Top [range -100..100].
     * @param k3 Top Right [range -100..100].
     * @param k4 Left [range -100..100].
     * @param k5 Center [range -100..100].
     * @param k6 Right [range -100..100].
     * @param k7 Bottom Left [range -100..100].
     * @param k8 Bottom [range -100..100].
     * @param k9 Bottom Right [range -100..100].
     * @param scale Scale [range -100..100].
     * @param offset Offset [range -1..1].
     * @param absolute Absolute Value.
     * @param blendWithOriginal Blend w. Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createConvolutionKernel(k1: number | null, k2: number | null, k3: number | null, k4: number | null, k5: number | null, k6: number | null, k7: number | null, k8: number | null, k9: number | null, scale: number | null, offset: number | null, absolute: boolean | null, blendWithOriginal: number | null): Effect;
    /**
     * Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Convolution Kernel` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createConvolutionKernel(options: CreateConvolutionKernelOptions): Effect;
    /**
     * Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Convolution Kernel` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createConvolutionKernel(...args: unknown[]): Effect {
        const options: CreateConvolutionKernelOptions =
            args.length === 1 && isCreateConvolutionKernelOptions(args[0])
            ? args[0]
            : args.length === 13
            ? ({ k1: args[0], k2: args[1], k3: args[2], k4: args[3], k5: args[4], k6: args[5], k7: args[6], k8: args[7], k9: args[8], scale: args[9], offset: args[10], absolute: args[11], blendWithOriginal: args[12] } as CreateConvolutionKernelOptions)
            : (() => {
                  throw new TypeError(`createConvolutionKernel: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createConvolutionKernel(options));
    }

    /**
     * Create a configured `Curves` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @returns The configured effect model
     */
    static createCurves(): Effect {
        return new ColorCorrectionEffectsAPI(this.configuration).createCurves({});
    }

    /**
     * Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param style Equalize (0: RGB, 1: Brightness, 2: Photoshop Style).
     * @param amount Amount to Equalize [range 0..100].
     *
     * @returns The configured effect model
     */
    static createEqualize(style: number | null, amount: number | null): Effect;
    /**
     * Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Equalize` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createEqualize(options: CreateEqualizeOptions): Effect;
    /**
     * Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Equalize` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createEqualize(...args: unknown[]): Effect {
        const options: CreateEqualizeOptions =
            args.length === 1 && isCreateEqualizeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ style: args[0], amount: args[1] } as CreateEqualizeOptions)
            : (() => {
                  throw new TypeError(`createEqualize: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createEqualize(options));
    }

    /**
     * Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param channels Channels (0: Master, 1: Individual Channels).
     * @param masterExposure Exposure [range -100..100].
     * @param masterOffset Offset [range -2..2].
     * @param masterGamma Gamma Correction [range 0.1..10].
     * @param redRedExposure Exposure [range -100..100].
     * @param redRedOffset Offset [range -2..2].
     * @param redRedGamma Gamma Correction [range 0.1..10].
     * @param greenGreenExposure Exposure [range -100..100].
     * @param greenGreenOffset Offset [range -2..2].
     * @param greenGreenGamma Gamma Correction [range 0.1..10].
     * @param blueBlueExposure Exposure [range -100..100].
     * @param blueBlueOffset Offset [range -2..2].
     * @param blueBlueGamma Gamma Correction [range 0.1..10].
     * @param bypassLinearLight Bypass Linear Light Conversion.
     *
     * @returns The configured effect model
     */
    static createExposure(channels: number | null, masterExposure: number | null, masterOffset: number | null, masterGamma: number | null, redRedExposure: number | null, redRedOffset: number | null, redRedGamma: number | null, greenGreenExposure: number | null, greenGreenOffset: number | null, greenGreenGamma: number | null, blueBlueExposure: number | null, blueBlueOffset: number | null, blueBlueGamma: number | null, bypassLinearLight: boolean | null): Effect;
    /**
     * Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Exposure` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createExposure(options: CreateExposureOptions): Effect;
    /**
     * Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Exposure` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createExposure(...args: unknown[]): Effect {
        const options: CreateExposureOptions =
            args.length === 1 && isCreateExposureOptions(args[0])
            ? args[0]
            : args.length === 14
            ? ({ channels: args[0], masterExposure: args[1], masterOffset: args[2], masterGamma: args[3], redRedExposure: args[4], redRedOffset: args[5], redRedGamma: args[6], greenGreenExposure: args[7], greenGreenOffset: args[8], greenGreenGamma: args[9], blueBlueExposure: args[10], blueBlueOffset: args[11], blueBlueGamma: args[12], bypassLinearLight: args[13] } as CreateExposureOptions)
            : (() => {
                  throw new TypeError(`createExposure: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createExposure(options));
    }

    /**
     * Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param blackStretch Black Stretch [range 0..4].
     * @param redGamma Red Gamma [range 0.1..10].
     * @param redPedestal Red Pedestal [range -2..2].
     * @param redGain Red Gain [range 0..4].
     * @param greenGamma Green Gamma [range 0.1..10].
     * @param greenPedestal Green Pedestal [range -2..2].
     * @param greenGain Green Gain [range 0..4].
     * @param blueGamma Blue Gamma [range 0.1..10].
     * @param bluePedestal Blue Pedestal [range -2..2].
     * @param blueGain Blue Gain [range 0..4].
     *
     * @returns The configured effect model
     */
    static createGammaPedestalGain(blackStretch: number | null, redGamma: number | null, redPedestal: number | null, redGain: number | null, greenGamma: number | null, greenPedestal: number | null, greenGain: number | null, blueGamma: number | null, bluePedestal: number | null, blueGain: number | null): Effect;
    /**
     * Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gamma/Pedestal/Gain` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createGammaPedestalGain(options: CreateGammaPedestalGainOptions): Effect;
    /**
     * Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gamma/Pedestal/Gain` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createGammaPedestalGain(...args: unknown[]): Effect {
        const options: CreateGammaPedestalGainOptions =
            args.length === 1 && isCreateGammaPedestalGainOptions(args[0])
            ? args[0]
            : args.length === 10
            ? ({ blackStretch: args[0], redGamma: args[1], redPedestal: args[2], redGain: args[3], greenGamma: args[4], greenPedestal: args[5], greenGain: args[6], blueGamma: args[7], bluePedestal: args[8], blueGain: args[9] } as CreateGammaPedestalGainOptions)
            : (() => {
                  throw new TypeError(`createGammaPedestalGain: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createGammaPedestalGain(options));
    }

    /**
     * Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param channelControl Channel Control (0: Master, 1: Reds, 2: Yellows, 3: Greens, 4: Cyans, 5: Blues, 6: Magentas).
     * @param hue Master Hue.
     * @param saturation Master Saturation [range -100..100].
     * @param lightness Master Lightness [range -100..100].
     * @param redsHue Red Hue.
     * @param redsSaturation Red Saturation [range -100..100].
     * @param redsLightness Red Lightness [range -100..100].
     * @param redsRangeStart Red Range Start [range -360..720].
     * @param redsRangeEnd Red Range End [range -360..720].
     * @param redsStartFalloff Red Start Falloff [range 0..180].
     * @param redsEndFalloff Red End Falloff [range 0..180].
     * @param yellowsHue Yellow Hue.
     * @param yellowsSaturation Yellow Saturation [range -100..100].
     * @param yellowsLightness Yellow Lightness [range -100..100].
     * @param yellowsRangeStart Yellow Range Start [range -360..720].
     * @param yellowsRangeEnd Yellow Range End [range -360..720].
     * @param yellowsStartFalloff Yellow Start Falloff [range 0..180].
     * @param yellowsEndFalloff Yellow End Falloff [range 0..180].
     * @param greensHue Green Hue.
     * @param greensSaturation Green Saturation [range -100..100].
     * @param greensLightness Green Lightness [range -100..100].
     * @param greensRangeStart Green Range Start [range -360..720].
     * @param greensRangeEnd Green Range End [range -360..720].
     * @param greensStartFalloff Green Start Falloff [range 0..180].
     * @param greensEndFalloff Green End Falloff [range 0..180].
     * @param cyansHue Cyan Hue.
     * @param cyansSaturation Cyan Saturation [range -100..100].
     * @param cyansLightness Cyan Lightness [range -100..100].
     * @param cyansRangeStart Cyan Range Start [range -360..720].
     * @param cyansRangeEnd Cyan Range End [range -360..720].
     * @param cyansStartFalloff Cyan Start Falloff [range 0..180].
     * @param cyansEndFalloff Cyan End Falloff [range 0..180].
     * @param bluesHue Blue Hue.
     * @param bluesSaturation Blue Saturation [range -100..100].
     * @param bluesLightness Blue Lightness [range -100..100].
     * @param bluesRangeStart Blue Range Start [range -360..720].
     * @param bluesRangeEnd Blue Range End [range -360..720].
     * @param bluesStartFalloff Blue Start Falloff [range 0..180].
     * @param bluesEndFalloff Blue End Falloff [range 0..180].
     * @param magentasHue Magenta Hue.
     * @param magentasSaturation Magenta Saturation [range -100..100].
     * @param magentasLightness Magenta Lightness [range -100..100].
     * @param magentasRangeStart Magenta Range Start [range -360..720].
     * @param magentasRangeEnd Magenta Range End [range -360..720].
     * @param magentasStartFalloff Magenta Start Falloff [range 0..180].
     * @param magentasEndFalloff Magenta End Falloff [range 0..180].
     * @param colorize Colorize.
     * @param colorizeHue Colorize Hue.
     * @param colorizeSaturation Colorize Saturation [range 0..100].
     * @param colorizeLightness Colorize Lightness [range -100..100].
     *
     * @returns The configured effect model
     */
    static createHueSaturation(channelControl: number | null, hue: number | null, saturation: number | null, lightness: number | null, redsHue: number | null, redsSaturation: number | null, redsLightness: number | null, redsRangeStart: number | null, redsRangeEnd: number | null, redsStartFalloff: number | null, redsEndFalloff: number | null, yellowsHue: number | null, yellowsSaturation: number | null, yellowsLightness: number | null, yellowsRangeStart: number | null, yellowsRangeEnd: number | null, yellowsStartFalloff: number | null, yellowsEndFalloff: number | null, greensHue: number | null, greensSaturation: number | null, greensLightness: number | null, greensRangeStart: number | null, greensRangeEnd: number | null, greensStartFalloff: number | null, greensEndFalloff: number | null, cyansHue: number | null, cyansSaturation: number | null, cyansLightness: number | null, cyansRangeStart: number | null, cyansRangeEnd: number | null, cyansStartFalloff: number | null, cyansEndFalloff: number | null, bluesHue: number | null, bluesSaturation: number | null, bluesLightness: number | null, bluesRangeStart: number | null, bluesRangeEnd: number | null, bluesStartFalloff: number | null, bluesEndFalloff: number | null, magentasHue: number | null, magentasSaturation: number | null, magentasLightness: number | null, magentasRangeStart: number | null, magentasRangeEnd: number | null, magentasStartFalloff: number | null, magentasEndFalloff: number | null, colorize: boolean | null, colorizeHue: number | null, colorizeSaturation: number | null, colorizeLightness: number | null): Effect;
    /**
     * Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Hue/Saturation` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createHueSaturation(options: CreateHueSaturationOptions): Effect;
    /**
     * Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Hue/Saturation` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createHueSaturation(...args: unknown[]): Effect {
        const options: CreateHueSaturationOptions =
            args.length === 1 && isCreateHueSaturationOptions(args[0])
            ? args[0]
            : args.length === 50
            ? ({ channelControl: args[0], hue: args[1], saturation: args[2], lightness: args[3], redsHue: args[4], redsSaturation: args[5], redsLightness: args[6], redsRangeStart: args[7], redsRangeEnd: args[8], redsStartFalloff: args[9], redsEndFalloff: args[10], yellowsHue: args[11], yellowsSaturation: args[12], yellowsLightness: args[13], yellowsRangeStart: args[14], yellowsRangeEnd: args[15], yellowsStartFalloff: args[16], yellowsEndFalloff: args[17], greensHue: args[18], greensSaturation: args[19], greensLightness: args[20], greensRangeStart: args[21], greensRangeEnd: args[22], greensStartFalloff: args[23], greensEndFalloff: args[24], cyansHue: args[25], cyansSaturation: args[26], cyansLightness: args[27], cyansRangeStart: args[28], cyansRangeEnd: args[29], cyansStartFalloff: args[30], cyansEndFalloff: args[31], bluesHue: args[32], bluesSaturation: args[33], bluesLightness: args[34], bluesRangeStart: args[35], bluesRangeEnd: args[36], bluesStartFalloff: args[37], bluesEndFalloff: args[38], magentasHue: args[39], magentasSaturation: args[40], magentasLightness: args[41], magentasRangeStart: args[42], magentasRangeEnd: args[43], magentasStartFalloff: args[44], magentasEndFalloff: args[45], colorize: args[46], colorizeHue: args[47], colorizeSaturation: args[48], colorizeLightness: args[49] } as CreateHueSaturationOptions)
            : (() => {
                  throw new TypeError(`createHueSaturation: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createHueSaturation(options));
    }

    /**
     * Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount to Decolor [range 0..100].
     * @param color Color To Leave.
     * @param tolerance Tolerance [range 0..100].
     * @param edgeSoftness Edge Softness [range 0..100].
     * @param matchColors Match Colors (0: Using RGB, 1: Using Hue).
     *
     * @returns The configured effect model
     */
    static createLeaveColor(amount: number | null, color: Color4 | null, tolerance: number | null, edgeSoftness: number | null, matchColors: number | null): Effect;
    /**
     * Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Leave Color` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createLeaveColor(options: CreateLeaveColorOptions): Effect;
    /**
     * Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Leave Color` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createLeaveColor(...args: unknown[]): Effect {
        const options: CreateLeaveColorOptions =
            args.length === 1 && isCreateLeaveColorOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ amount: args[0], color: args[1], tolerance: args[2], edgeSoftness: args[3], matchColors: args[4] } as CreateLeaveColorOptions)
            : (() => {
                  throw new TypeError(`createLeaveColor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createLeaveColor(options));
    }

    /**
     * Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param channel Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha).
     * @param inBlack Input Black [range -1..2].
     * @param inWhite Input White [range -1..2].
     * @param gamma Gamma [range 0.1..10].
     * @param outBlack Output Black [range -1..2].
     * @param outWhite Output White [range -1..2].
     * @param clipToOutputBlack Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     * @param clipToOutputWhite Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     * @param redInBlack Red Input Black [range -1..2].
     * @param redInWhite Red Input White [range -1..2].
     * @param redGamma Red Gamma [range 0.1..10].
     * @param redOutBlack Red Output Black [range -1..2].
     * @param redOutWhite Red Output White [range -1..2].
     * @param redClipToOutputBlack Red Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     * @param redClipToOutputWhite Red Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     * @param greenInBlack Green Input Black [range -1..2].
     * @param greenInWhite Green Input White [range -1..2].
     * @param greenGamma Green Gamma [range 0.1..10].
     * @param greenOutBlack Green Output Black [range -1..2].
     * @param greenOutWhite Green Output White [range -1..2].
     * @param greenClipToOutputBlack Green Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     * @param greenClipToOutputWhite Green Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     * @param blueInBlack Blue Input Black [range -1..2].
     * @param blueInWhite Blue Input White [range -1..2].
     * @param blueGamma Blue Gamma [range 0.1..10].
     * @param blueOutBlack Blue Output Black [range -1..2].
     * @param blueOutWhite Blue Output White [range -1..2].
     * @param blueClipToOutputBlack Blue Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     * @param blueClipToOutputWhite Blue Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     * @param alphaInBlack Alpha Input Black [range -1..2].
     * @param alphaInWhite Alpha Input White [range -1..2].
     * @param alphaGamma Alpha Gamma [range 0.1..10].
     * @param alphaOutBlack Alpha Output Black [range -1..2].
     * @param alphaOutWhite Alpha Output White [range -1..2].
     * @param alphaClipToOutputBlack Alpha Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     * @param alphaClipToOutputWhite Alpha Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     *
     * @returns The configured effect model
     */
    static createLevels(channel: number | null, inBlack: number | null, inWhite: number | null, gamma: number | null, outBlack: number | null, outWhite: number | null, clipToOutputBlack: number | null, clipToOutputWhite: number | null, redInBlack: number | null, redInWhite: number | null, redGamma: number | null, redOutBlack: number | null, redOutWhite: number | null, redClipToOutputBlack: number | null, redClipToOutputWhite: number | null, greenInBlack: number | null, greenInWhite: number | null, greenGamma: number | null, greenOutBlack: number | null, greenOutWhite: number | null, greenClipToOutputBlack: number | null, greenClipToOutputWhite: number | null, blueInBlack: number | null, blueInWhite: number | null, blueGamma: number | null, blueOutBlack: number | null, blueOutWhite: number | null, blueClipToOutputBlack: number | null, blueClipToOutputWhite: number | null, alphaInBlack: number | null, alphaInWhite: number | null, alphaGamma: number | null, alphaOutBlack: number | null, alphaOutWhite: number | null, alphaClipToOutputBlack: number | null, alphaClipToOutputWhite: number | null): Effect;
    /**
     * Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Levels` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createLevels(options: CreateLevelsOptions): Effect;
    /**
     * Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Levels` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createLevels(...args: unknown[]): Effect {
        const options: CreateLevelsOptions =
            args.length === 1 && isCreateLevelsOptions(args[0])
            ? args[0]
            : args.length === 36
            ? ({ channel: args[0], inBlack: args[1], inWhite: args[2], gamma: args[3], outBlack: args[4], outWhite: args[5], clipToOutputBlack: args[6], clipToOutputWhite: args[7], redInBlack: args[8], redInWhite: args[9], redGamma: args[10], redOutBlack: args[11], redOutWhite: args[12], redClipToOutputBlack: args[13], redClipToOutputWhite: args[14], greenInBlack: args[15], greenInWhite: args[16], greenGamma: args[17], greenOutBlack: args[18], greenOutWhite: args[19], greenClipToOutputBlack: args[20], greenClipToOutputWhite: args[21], blueInBlack: args[22], blueInWhite: args[23], blueGamma: args[24], blueOutBlack: args[25], blueOutWhite: args[26], blueClipToOutputBlack: args[27], blueClipToOutputWhite: args[28], alphaInBlack: args[29], alphaInWhite: args[30], alphaGamma: args[31], alphaOutBlack: args[32], alphaOutWhite: args[33], alphaClipToOutputBlack: args[34], alphaClipToOutputWhite: args[35] } as CreateLevelsOptions)
            : (() => {
                  throw new TypeError(`createLevels: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createLevels(options));
    }

    /**
     * Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param rgbRgbInBlack Input Black [range -10000..10000].
     * @param rgbRgbInWhite Input White [range -10000..10000].
     * @param rgbRgbGamma Gamma [range 0..10].
     * @param rgbRgbOutBlack Output Black [range -10000..10000].
     * @param rgbRgbOutWhite Output White [range -10000..10000].
     * @param redRedInBlack Red Input Black [range -10000..10000].
     * @param redRedInWhite Red Input White [range -10000..10000].
     * @param redRedGamma Red Gamma [range 0..10].
     * @param redRedOutBlack Red Output Black [range -10000..10000].
     * @param redRedOutWhite Red Output White [range -10000..10000].
     * @param greenGreenInBlack Green Input Black [range -10000..10000].
     * @param greenGreenInWhite Green Input White [range -10000..10000].
     * @param greenGreenGamma Green Gamma [range 0..10].
     * @param greenGreenOutBlack Green Output Black [range -10000..10000].
     * @param greenGreenOutWhite Green Output White [range -10000..10000].
     * @param blueBlueInBlack Blue Input Black [range -10000..10000].
     * @param blueBlueInWhite Blue Input White [range -10000..10000].
     * @param blueBlueGamma Blue Gamma [range 0..10].
     * @param blueBlueOutBlack Blue Output Black [range -10000..10000].
     * @param blueBlueOutWhite Blue Output White [range -10000..10000].
     * @param alphaAlphaInBlack Alpha Input Black [range -10000..10000].
     * @param alphaAlphaInWhite Alpha Input White [range -10000..10000].
     * @param alphaAlphaGamma Alpha Gamma [range 0..10].
     * @param alphaAlphaOutBlack Alpha Output Black [range -10000..10000].
     * @param alphaAlphaOutWhite Alpha Output White [range -10000..10000].
     * @param clipToOutputBlack Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     * @param clipToOutputWhite Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     *
     * @returns The configured effect model
     */
    static createLevelsIndividualControls(rgbRgbInBlack: number | null, rgbRgbInWhite: number | null, rgbRgbGamma: number | null, rgbRgbOutBlack: number | null, rgbRgbOutWhite: number | null, redRedInBlack: number | null, redRedInWhite: number | null, redRedGamma: number | null, redRedOutBlack: number | null, redRedOutWhite: number | null, greenGreenInBlack: number | null, greenGreenInWhite: number | null, greenGreenGamma: number | null, greenGreenOutBlack: number | null, greenGreenOutWhite: number | null, blueBlueInBlack: number | null, blueBlueInWhite: number | null, blueBlueGamma: number | null, blueBlueOutBlack: number | null, blueBlueOutWhite: number | null, alphaAlphaInBlack: number | null, alphaAlphaInWhite: number | null, alphaAlphaGamma: number | null, alphaAlphaOutBlack: number | null, alphaAlphaOutWhite: number | null, clipToOutputBlack: number | null, clipToOutputWhite: number | null): Effect;
    /**
     * Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Levels (Individual Controls)` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createLevelsIndividualControls(options: CreateLevelsIndividualControlsOptions): Effect;
    /**
     * Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Levels (Individual Controls)` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createLevelsIndividualControls(...args: unknown[]): Effect {
        const options: CreateLevelsIndividualControlsOptions =
            args.length === 1 && isCreateLevelsIndividualControlsOptions(args[0])
            ? args[0]
            : args.length === 27
            ? ({ rgbRgbInBlack: args[0], rgbRgbInWhite: args[1], rgbRgbGamma: args[2], rgbRgbOutBlack: args[3], rgbRgbOutWhite: args[4], redRedInBlack: args[5], redRedInWhite: args[6], redRedGamma: args[7], redRedOutBlack: args[8], redRedOutWhite: args[9], greenGreenInBlack: args[10], greenGreenInWhite: args[11], greenGreenGamma: args[12], greenGreenOutBlack: args[13], greenGreenOutWhite: args[14], blueBlueInBlack: args[15], blueBlueInWhite: args[16], blueBlueGamma: args[17], blueBlueOutBlack: args[18], blueBlueOutWhite: args[19], alphaAlphaInBlack: args[20], alphaAlphaInWhite: args[21], alphaAlphaGamma: args[22], alphaAlphaOutBlack: args[23], alphaAlphaOutWhite: args[24], clipToOutputBlack: args[25], clipToOutputWhite: args[26] } as CreateLevelsIndividualControlsOptions)
            : (() => {
                  throw new TypeError(`createLevelsIndividualControls: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createLevelsIndividualControls(options));
    }

    /**
     * Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param tones Tones (0: Duotone, 1: Tritone, 2: Pentone, 3: Solid).
     * @param highlights Highlights.
     * @param brights Brights.
     * @param midtones Midtones.
     * @param darktones Darktones.
     * @param shadows Shadows.
     * @param blend Blend w. Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createMultiToneTint(tones: number | null, highlights: Color4 | null, brights: Color4 | null, midtones: Color4 | null, darktones: Color4 | null, shadows: Color4 | null, blend: number | null): Effect;
    /**
     * Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Multi-Tone Tint` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createMultiToneTint(options: CreateMultiToneTintOptions): Effect;
    /**
     * Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Multi-Tone Tint` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createMultiToneTint(...args: unknown[]): Effect {
        const options: CreateMultiToneTintOptions =
            args.length === 1 && isCreateMultiToneTintOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ tones: args[0], highlights: args[1], brights: args[2], midtones: args[3], darktones: args[4], shadows: args[5], blend: args[6] } as CreateMultiToneTintOptions)
            : (() => {
                  throw new TypeError(`createMultiToneTint: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createMultiToneTint(options));
    }

    /**
     * Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param file File.
     * @param cccId CCC ID.
     * @param slopeRed Slope Red [range 0..100].
     * @param slopeGreen Slope Green [range 0..100].
     * @param slopeBlue Slope Blue [range 0..100].
     * @param offsetRed Offset Red [range -100..100].
     * @param offsetGreen Offset Green [range -100..100].
     * @param offsetBlue Offset Blue [range -100..100].
     * @param powerRed Power Red [range 0..100].
     * @param powerGreen Power Green [range 0..100].
     * @param powerBlue Power Blue [range 0..100].
     * @param saturation Saturation [range 0..100].
     * @param style Style (0: ASC CDL v1.2, 1: No Clamp).
     * @param direction Direction (0: Forward, 1: Inverse).
     *
     * @returns The configured effect model
     */
    static createOCIOCDLTransform(file: string | null, cccId: string | null, slopeRed: number | null, slopeGreen: number | null, slopeBlue: number | null, offsetRed: number | null, offsetGreen: number | null, offsetBlue: number | null, powerRed: number | null, powerGreen: number | null, powerBlue: number | null, saturation: number | null, style: number | null, direction: number | null): Effect;
    /**
     * Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO CDL Transform` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createOCIOCDLTransform(options: CreateOCIOCDLTransformOptions): Effect;
    /**
     * Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO CDL Transform` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createOCIOCDLTransform(...args: unknown[]): Effect {
        const options: CreateOCIOCDLTransformOptions =
            args.length === 1 && isCreateOCIOCDLTransformOptions(args[0])
            ? args[0]
            : args.length === 14
            ? ({ file: args[0], cccId: args[1], slopeRed: args[2], slopeGreen: args[3], slopeBlue: args[4], offsetRed: args[5], offsetGreen: args[6], offsetBlue: args[7], powerRed: args[8], powerGreen: args[9], powerBlue: args[10], saturation: args[11], style: args[12], direction: args[13] } as CreateOCIOCDLTransformOptions)
            : (() => {
                  throw new TypeError(`createOCIOCDLTransform: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createOCIOCDLTransform(options));
    }

    /**
     * Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param config Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
     * @param configFile Config File (.ocio).
     * @param source Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
     * @param sourceName Source (config name).
     * @param destination Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
     * @param destinationName Destination (config name).
     * @param direction Direction (0: Forward, 1: Inverse).
     *
     * @returns The configured effect model
     */
    static createOCIOColorSpaceTransform(config: number | null, configFile: string | null, source: number | null, sourceName: string | null, destination: number | null, destinationName: string | null, direction: number | null): Effect;
    /**
     * Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO Color Space Transform` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createOCIOColorSpaceTransform(options: CreateOCIOColorSpaceTransformOptions): Effect;
    /**
     * Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO Color Space Transform` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createOCIOColorSpaceTransform(...args: unknown[]): Effect {
        const options: CreateOCIOColorSpaceTransformOptions =
            args.length === 1 && isCreateOCIOColorSpaceTransformOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ config: args[0], configFile: args[1], source: args[2], sourceName: args[3], destination: args[4], destinationName: args[5], direction: args[6] } as CreateOCIOColorSpaceTransformOptions)
            : (() => {
                  throw new TypeError(`createOCIOColorSpaceTransform: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createOCIOColorSpaceTransform(options));
    }

    /**
     * Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param config Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
     * @param configFile Config File (.ocio).
     * @param source Input Color Space (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
     * @param sourceName Source (config name).
     * @param display Display Device (0: sRGB, 1: Rec.1886 Rec.709, 2: Display P3, 3: Rec.2100-PQ).
     * @param displayName Display (config name).
     * @param view View Transform (0: Standard, 1: Tone Mapped, 2: Raw).
     * @param viewName View (config name).
     * @param direction Direction (0: Forward, 1: Inverse).
     *
     * @returns The configured effect model
     */
    static createOCIODisplayTransform(config: number | null, configFile: string | null, source: number | null, sourceName: string | null, display: number | null, displayName: string | null, view: number | null, viewName: string | null, direction: number | null): Effect;
    /**
     * Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO Display Transform` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createOCIODisplayTransform(options: CreateOCIODisplayTransformOptions): Effect;
    /**
     * Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO Display Transform` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createOCIODisplayTransform(...args: unknown[]): Effect {
        const options: CreateOCIODisplayTransformOptions =
            args.length === 1 && isCreateOCIODisplayTransformOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ config: args[0], configFile: args[1], source: args[2], sourceName: args[3], display: args[4], displayName: args[5], view: args[6], viewName: args[7], direction: args[8] } as CreateOCIODisplayTransformOptions)
            : (() => {
                  throw new TypeError(`createOCIODisplayTransform: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createOCIODisplayTransform(options));
    }

    /**
     * Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param file File.
     * @param cccId CCC ID.
     * @param interpolation Interpolation (0: Nearest, 1: Linear, 2: Tetrahedral, 3: Best).
     * @param direction Direction (0: Forward, 1: Inverse).
     *
     * @returns The configured effect model
     */
    static createOCIOFileTransform(file: string | null, cccId: string | null, interpolation: number | null, direction: number | null): Effect;
    /**
     * Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO File Transform` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createOCIOFileTransform(options: CreateOCIOFileTransformOptions): Effect;
    /**
     * Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO File Transform` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createOCIOFileTransform(...args: unknown[]): Effect {
        const options: CreateOCIOFileTransformOptions =
            args.length === 1 && isCreateOCIOFileTransformOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ file: args[0], cccId: args[1], interpolation: args[2], direction: args[3] } as CreateOCIOFileTransformOptions)
            : (() => {
                  throw new TypeError(`createOCIOFileTransform: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createOCIOFileTransform(options));
    }

    /**
     * Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param config Configuration (0: Built-in (EffectCraft minimal)).
     * @param source Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
     * @param destination Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
     * @param look Look (0: None, 1: Warm, 2: Cool, 3: High Contrast, 4: Low Contrast, 5: Desaturated, 6: Vivid).
     * @param looks Looks.
     * @param direction Direction (0: Forward, 1: Inverse).
     *
     * @returns The configured effect model
     */
    static createOCIOLookTransform(config: number | null, source: number | null, destination: number | null, look: number | null, looks: string | null, direction: number | null): Effect;
    /**
     * Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO Look Transform` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createOCIOLookTransform(options: CreateOCIOLookTransformOptions): Effect;
    /**
     * Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO Look Transform` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createOCIOLookTransform(...args: unknown[]): Effect {
        const options: CreateOCIOLookTransformOptions =
            args.length === 1 && isCreateOCIOLookTransformOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ config: args[0], source: args[1], destination: args[2], look: args[3], looks: args[4], direction: args[5] } as CreateOCIOLookTransformOptions)
            : (() => {
                  throw new TypeError(`createOCIOLookTransform: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createOCIOLookTransform(options));
    }

    /**
     * Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param phase Phase [range -1000..1000].
     * @param applyPhaseMapToAlpha Apply Phase Map To Alpha.
     *
     * @returns The configured effect model
     */
    static createPSArbitraryMap(phase: number | null, applyPhaseMapToAlpha: boolean | null): Effect;
    /**
     * Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `PS Arbitrary Map` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createPSArbitraryMap(options: CreatePSArbitraryMapOptions): Effect;
    /**
     * Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `PS Arbitrary Map` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createPSArbitraryMap(...args: unknown[]): Effect {
        const options: CreatePSArbitraryMapOptions =
            args.length === 1 && isCreatePSArbitraryMapOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ phase: args[0], applyPhaseMapToAlpha: args[1] } as CreatePSArbitraryMapOptions)
            : (() => {
                  throw new TypeError(`createPSArbitraryMap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createPSArbitraryMap(options));
    }

    /**
     * Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param filter Filter (0: Warming Filter (85), 1: Warming Filter (LBA), 2: Warming Filter (81), 3: Cooling Filter (80), 4: Cooling Filter (LBB), 5: Cooling Filter (82), 6: Red, 7: Orange, 8: Yellow, 9: Green, 10: Cyan, 11: Blue, 12: Violet, 13: Magenta, 14: Sepia, 15: Deep Red, 16: Deep Blue, 17: Deep Emerald, 18: Deep Yellow, 19: Underwater, 20: Custom).
     * @param color Color.
     * @param density Density [range 0..100].
     * @param preserveLuminosity Preserve Luminosity.
     *
     * @returns The configured effect model
     */
    static createPhotoFilter(filter: number | null, color: Color4 | null, density: number | null, preserveLuminosity: boolean | null): Effect;
    /**
     * Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Photo Filter` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createPhotoFilter(options: CreatePhotoFilterOptions): Effect;
    /**
     * Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Photo Filter` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createPhotoFilter(...args: unknown[]): Effect {
        const options: CreatePhotoFilterOptions =
            args.length === 1 && isCreatePhotoFilterOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ filter: args[0], color: args[1], density: args[2], preserveLuminosity: args[3] } as CreatePhotoFilterOptions)
            : (() => {
                  throw new TypeError(`createPhotoFilter: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createPhotoFilter(options));
    }

    /**
     * Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param method Method (0: Relative, 1: Absolute).
     * @param colors Colors (0: Reds, 1: Yellows, 2: Greens, 3: Cyans, 4: Blues, 5: Magentas, 6: Whites, 7: Neutrals, 8: Blacks).
     * @param detailsRedsRedsCyan Reds Cyan [range -100..100].
     * @param detailsRedsRedsMagenta Reds Magenta [range -100..100].
     * @param detailsRedsRedsYellow Reds Yellow [range -100..100].
     * @param detailsRedsRedsBlack Reds Black [range -100..100].
     * @param detailsYellowsYellowsCyan Yellows Cyan [range -100..100].
     * @param detailsYellowsYellowsMagenta Yellows Magenta [range -100..100].
     * @param detailsYellowsYellowsYellow Yellows Yellow [range -100..100].
     * @param detailsYellowsYellowsBlack Yellows Black [range -100..100].
     * @param detailsGreensGreensCyan Greens Cyan [range -100..100].
     * @param detailsGreensGreensMagenta Greens Magenta [range -100..100].
     * @param detailsGreensGreensYellow Greens Yellow [range -100..100].
     * @param detailsGreensGreensBlack Greens Black [range -100..100].
     * @param detailsCyansCyansCyan Cyans Cyan [range -100..100].
     * @param detailsCyansCyansMagenta Cyans Magenta [range -100..100].
     * @param detailsCyansCyansYellow Cyans Yellow [range -100..100].
     * @param detailsCyansCyansBlack Cyans Black [range -100..100].
     * @param detailsBluesBluesCyan Blues Cyan [range -100..100].
     * @param detailsBluesBluesMagenta Blues Magenta [range -100..100].
     * @param detailsBluesBluesYellow Blues Yellow [range -100..100].
     * @param detailsBluesBluesBlack Blues Black [range -100..100].
     * @param detailsMagentasMagentasCyan Magentas Cyan [range -100..100].
     * @param detailsMagentasMagentasMagenta Magentas Magenta [range -100..100].
     * @param detailsMagentasMagentasYellow Magentas Yellow [range -100..100].
     * @param detailsMagentasMagentasBlack Magentas Black [range -100..100].
     * @param detailsWhitesWhitesCyan Whites Cyan [range -100..100].
     * @param detailsWhitesWhitesMagenta Whites Magenta [range -100..100].
     * @param detailsWhitesWhitesYellow Whites Yellow [range -100..100].
     * @param detailsWhitesWhitesBlack Whites Black [range -100..100].
     * @param detailsNeutralsNeutralsCyan Neutrals Cyan [range -100..100].
     * @param detailsNeutralsNeutralsMagenta Neutrals Magenta [range -100..100].
     * @param detailsNeutralsNeutralsYellow Neutrals Yellow [range -100..100].
     * @param detailsNeutralsNeutralsBlack Neutrals Black [range -100..100].
     * @param detailsBlacksBlacksCyan Blacks Cyan [range -100..100].
     * @param detailsBlacksBlacksMagenta Blacks Magenta [range -100..100].
     * @param detailsBlacksBlacksYellow Blacks Yellow [range -100..100].
     * @param detailsBlacksBlacksBlack Blacks Black [range -100..100].
     *
     * @returns The configured effect model
     */
    static createSelectiveColor(method: number | null, colors: number | null, detailsRedsRedsCyan: number | null, detailsRedsRedsMagenta: number | null, detailsRedsRedsYellow: number | null, detailsRedsRedsBlack: number | null, detailsYellowsYellowsCyan: number | null, detailsYellowsYellowsMagenta: number | null, detailsYellowsYellowsYellow: number | null, detailsYellowsYellowsBlack: number | null, detailsGreensGreensCyan: number | null, detailsGreensGreensMagenta: number | null, detailsGreensGreensYellow: number | null, detailsGreensGreensBlack: number | null, detailsCyansCyansCyan: number | null, detailsCyansCyansMagenta: number | null, detailsCyansCyansYellow: number | null, detailsCyansCyansBlack: number | null, detailsBluesBluesCyan: number | null, detailsBluesBluesMagenta: number | null, detailsBluesBluesYellow: number | null, detailsBluesBluesBlack: number | null, detailsMagentasMagentasCyan: number | null, detailsMagentasMagentasMagenta: number | null, detailsMagentasMagentasYellow: number | null, detailsMagentasMagentasBlack: number | null, detailsWhitesWhitesCyan: number | null, detailsWhitesWhitesMagenta: number | null, detailsWhitesWhitesYellow: number | null, detailsWhitesWhitesBlack: number | null, detailsNeutralsNeutralsCyan: number | null, detailsNeutralsNeutralsMagenta: number | null, detailsNeutralsNeutralsYellow: number | null, detailsNeutralsNeutralsBlack: number | null, detailsBlacksBlacksCyan: number | null, detailsBlacksBlacksMagenta: number | null, detailsBlacksBlacksYellow: number | null, detailsBlacksBlacksBlack: number | null): Effect;
    /**
     * Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Selective Color` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createSelectiveColor(options: CreateSelectiveColorOptions): Effect;
    /**
     * Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Selective Color` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createSelectiveColor(...args: unknown[]): Effect {
        const options: CreateSelectiveColorOptions =
            args.length === 1 && isCreateSelectiveColorOptions(args[0])
            ? args[0]
            : args.length === 38
            ? ({ method: args[0], colors: args[1], detailsRedsRedsCyan: args[2], detailsRedsRedsMagenta: args[3], detailsRedsRedsYellow: args[4], detailsRedsRedsBlack: args[5], detailsYellowsYellowsCyan: args[6], detailsYellowsYellowsMagenta: args[7], detailsYellowsYellowsYellow: args[8], detailsYellowsYellowsBlack: args[9], detailsGreensGreensCyan: args[10], detailsGreensGreensMagenta: args[11], detailsGreensGreensYellow: args[12], detailsGreensGreensBlack: args[13], detailsCyansCyansCyan: args[14], detailsCyansCyansMagenta: args[15], detailsCyansCyansYellow: args[16], detailsCyansCyansBlack: args[17], detailsBluesBluesCyan: args[18], detailsBluesBluesMagenta: args[19], detailsBluesBluesYellow: args[20], detailsBluesBluesBlack: args[21], detailsMagentasMagentasCyan: args[22], detailsMagentasMagentasMagenta: args[23], detailsMagentasMagentasYellow: args[24], detailsMagentasMagentasBlack: args[25], detailsWhitesWhitesCyan: args[26], detailsWhitesWhitesMagenta: args[27], detailsWhitesWhitesYellow: args[28], detailsWhitesWhitesBlack: args[29], detailsNeutralsNeutralsCyan: args[30], detailsNeutralsNeutralsMagenta: args[31], detailsNeutralsNeutralsYellow: args[32], detailsNeutralsNeutralsBlack: args[33], detailsBlacksBlacksCyan: args[34], detailsBlacksBlacksMagenta: args[35], detailsBlacksBlacksYellow: args[36], detailsBlacksBlacksBlack: args[37] } as CreateSelectiveColorOptions)
            : (() => {
                  throw new TypeError(`createSelectiveColor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createSelectiveColor(options));
    }

    /**
     * Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param autoAmounts Auto Amounts.
     * @param shadowAmount Shadow Amount [range 0..100].
     * @param highlightAmount Highlight Amount [range 0..100].
     * @param temporalSmoothing Temporal Smoothing (seconds) [range 0..4].
     * @param sceneDetect Scene Detect.
     * @param moreOptionsShadowTonalWidth Shadow Tonal Width [range 0..100].
     * @param moreOptionsShadowRadius Shadow Radius [range 0..2500].
     * @param moreOptionsHighlightTonalWidth Highlight Tonal Width [range 0..100].
     * @param moreOptionsHighlightRadius Highlight Radius [range 0..2500].
     * @param moreOptionsColorCorrection Color Correction [range -100..100].
     * @param moreOptionsMidtoneContrast Midtone Contrast [range -100..100].
     * @param moreOptionsBlackClip Black Clip [range 0..49].
     * @param moreOptionsWhiteClip White Clip [range 0..49].
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createShadowHighlight(autoAmounts: boolean | null, shadowAmount: number | null, highlightAmount: number | null, temporalSmoothing: number | null, sceneDetect: boolean | null, moreOptionsShadowTonalWidth: number | null, moreOptionsShadowRadius: number | null, moreOptionsHighlightTonalWidth: number | null, moreOptionsHighlightRadius: number | null, moreOptionsColorCorrection: number | null, moreOptionsMidtoneContrast: number | null, moreOptionsBlackClip: number | null, moreOptionsWhiteClip: number | null, blend: number | null): Effect;
    /**
     * Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Shadow/Highlight` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createShadowHighlight(options: CreateShadowHighlightOptions): Effect;
    /**
     * Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Shadow/Highlight` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createShadowHighlight(...args: unknown[]): Effect {
        const options: CreateShadowHighlightOptions =
            args.length === 1 && isCreateShadowHighlightOptions(args[0])
            ? args[0]
            : args.length === 14
            ? ({ autoAmounts: args[0], shadowAmount: args[1], highlightAmount: args[2], temporalSmoothing: args[3], sceneDetect: args[4], moreOptionsShadowTonalWidth: args[5], moreOptionsShadowRadius: args[6], moreOptionsHighlightTonalWidth: args[7], moreOptionsHighlightRadius: args[8], moreOptionsColorCorrection: args[9], moreOptionsMidtoneContrast: args[10], moreOptionsBlackClip: args[11], moreOptionsWhiteClip: args[12], blend: args[13] } as CreateShadowHighlightOptions)
            : (() => {
                  throw new TypeError(`createShadowHighlight: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createShadowHighlight(options));
    }

    /**
     * Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param black Map Black To.
     * @param white Map White To.
     * @param amount Amount to Tint [range 0..100].
     *
     * @returns The configured effect model
     */
    static createTint(black: Color4 | null, white: Color4 | null, amount: number | null): Effect;
    /**
     * Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tint` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createTint(options: CreateTintOptions): Effect;
    /**
     * Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tint` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createTint(...args: unknown[]): Effect {
        const options: CreateTintOptions =
            args.length === 1 && isCreateTintOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ black: args[0], white: args[1], amount: args[2] } as CreateTintOptions)
            : (() => {
                  throw new TypeError(`createTint: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createTint(options));
    }

    /**
     * Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param highlights Highlights.
     * @param midtones Midtones.
     * @param shadows Shadows.
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createTritone(highlights: Color4 | null, midtones: Color4 | null, shadows: Color4 | null, blend: number | null): Effect;
    /**
     * Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tritone` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createTritone(options: CreateTritoneOptions): Effect;
    /**
     * Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tritone` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createTritone(...args: unknown[]): Effect {
        const options: CreateTritoneOptions =
            args.length === 1 && isCreateTritoneOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ highlights: args[0], midtones: args[1], shadows: args[2], blend: args[3] } as CreateTritoneOptions)
            : (() => {
                  throw new TypeError(`createTritone: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createTritone(options));
    }

    /**
     * Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param vibrance Vibrance [range -100..100].
     * @param saturation Saturation [range -100..100].
     *
     * @returns The configured effect model
     */
    static createVibrance(vibrance: number | null, saturation: number | null): Effect;
    /**
     * Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vibrance` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createVibrance(options: CreateVibranceOptions): Effect;
    /**
     * Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vibrance` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createVibrance(...args: unknown[]): Effect {
        const options: CreateVibranceOptions =
            args.length === 1 && isCreateVibranceOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ vibrance: args[0], saturation: args[1] } as CreateVibranceOptions)
            : (() => {
                  throw new TypeError(`createVibrance: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createVibrance(options));
    }

    /**
     * Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param clipLevel Clip Level (0: 90%, 1: 95%, 2: 100%, 3: 105%, 4: 109%).
     * @param clipMethod Clip Method (0: Luma, 1: Chroma, 2: Smart Limit).
     * @param compressionBeforeClipping Compression before Clipping (0: None, 1: 3%, 2: 5%, 3: 10%, 4: 20%).
     * @param gamutWarning Gamut Warning.
     * @param gamutWarningColor Gamut Warning Color.
     *
     * @returns The configured effect model
     */
    static createVideoLimiter(clipLevel: number | null, clipMethod: number | null, compressionBeforeClipping: number | null, gamutWarning: boolean | null, gamutWarningColor: Color4 | null): Effect;
    /**
     * Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Video Limiter` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createVideoLimiter(options: CreateVideoLimiterOptions): Effect;
    /**
     * Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Video Limiter` Color Correction effect.
     *
     * @returns The configured effect model
     */
    static createVideoLimiter(...args: unknown[]): Effect {
        const options: CreateVideoLimiterOptions =
            args.length === 1 && isCreateVideoLimiterOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ clipLevel: args[0], clipMethod: args[1], compressionBeforeClipping: args[2], gamutWarning: args[3], gamutWarningColor: args[4] } as CreateVideoLimiterOptions)
            : (() => {
                  throw new TypeError(`createVideoLimiter: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorCorrectionEffectsAPI(this.configuration).createVideoLimiter(options));
    }
}
