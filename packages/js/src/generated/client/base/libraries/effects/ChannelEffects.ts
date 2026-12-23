import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { ChannelEffectsAPI } from '../../../../api/effects/ChannelEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { CreateArithmeticOptions, CreateBlendOptions, CreateCalculationsOptions, CreateChannelCombinerOptions, CreateCompoundArithmeticOptions, CreateInvertOptions, CreateMinimaxOptions, CreateRemoveColorMattingOptions, CreateSetChannelsOptions, CreateSetMatteOptions, CreateShiftChannelsOptions, CreateSolidCompositeOptions, CreateSourceCompositeOptions } from '../../../options';
import { isCreateArithmeticOptions, isCreateBlendOptions, isCreateCalculationsOptions, isCreateChannelCombinerOptions, isCreateCompoundArithmeticOptions, isCreateInvertOptions, isCreateMinimaxOptions, isCreateRemoveColorMattingOptions, isCreateSetChannelsOptions, isCreateSetMatteOptions, isCreateShiftChannelsOptions, isCreateSolidCompositeOptions, isCreateSourceCompositeOptions } from '../../../options';

/**
 * The stateless osbClient `ChannelEffects` base client.
 */
export abstract class ChannelEffects {
    /** The stateless native bridge configuration resolved by the `ChannelEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `ChannelEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `ChannelEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `ChannelEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param operator Operator (0: And, 1: Or, 2: Xor, 3: Add, 4: Subtract, 5: Difference, 6: Min, 7: Max, 8: Block Above, 9: Block Below, 10: Slice, 11: Multiply, 12: Screen).
     * @param redValue Red Value [range 0..255].
     * @param greenValue Green Value [range 0..255].
     * @param blueValue Blue Value [range 0..255].
     * @param clip Clip Result Values.
     *
     * @returns The configured effect model
     */
    static createArithmetic(operator: number | null, redValue: number | null, greenValue: number | null, blueValue: number | null, clip: boolean | null): Effect;
    /**
     * Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Arithmetic` Channel effect.
     *
     * @returns The configured effect model
     */
    static createArithmetic(options: CreateArithmeticOptions): Effect;
    /**
     * Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Arithmetic` Channel effect.
     *
     * @returns The configured effect model
     */
    static createArithmetic(...args: unknown[]): Effect {
        const options: CreateArithmeticOptions =
            args.length === 1 && isCreateArithmeticOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ operator: args[0], redValue: args[1], greenValue: args[2], blueValue: args[3], clip: args[4] } as CreateArithmeticOptions)
            : (() => {
                  throw new TypeError(`createArithmetic: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createArithmetic(options));
    }

    /**
     * Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param blendWithLayer Blend With Layer.
     * @param mode Mode (0: Crossfade, 1: Color Only, 2: Tint Only, 3: Darken Only, 4: Lighten Only).
     * @param blendWithOriginal Blend With Original [range 0..100].
     * @param ifLayerSizesDiffer If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
     *
     * @returns The configured effect model
     */
    static createBlend(blendWithLayer: number | null, mode: number | null, blendWithOriginal: number | null, ifLayerSizesDiffer: number | null): Effect;
    /**
     * Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Blend` Channel effect.
     *
     * @returns The configured effect model
     */
    static createBlend(options: CreateBlendOptions): Effect;
    /**
     * Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Blend` Channel effect.
     *
     * @returns The configured effect model
     */
    static createBlend(...args: unknown[]): Effect {
        const options: CreateBlendOptions =
            args.length === 1 && isCreateBlendOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ blendWithLayer: args[0], mode: args[1], blendWithOriginal: args[2], ifLayerSizesDiffer: args[3] } as CreateBlendOptions)
            : (() => {
                  throw new TypeError(`createBlend: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createBlend(options));
    }

    /**
     * Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param inputChannel Input Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
     * @param invertInput Invert Input.
     * @param secondLayer Second Layer.
     * @param secondLayerChannel Second Layer Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
     * @param secondLayerOpacity Second Layer Opacity [range 0..100].
     * @param invertSecondLayer Invert Second Layer.
     * @param stretchSecondLayerToFit Stretch Second Layer to Fit.
     * @param blendingMode Blending Mode (0: Normal, 1: Darken, 2: Multiply, 3: Color Burn, 4: Linear Burn, 5: Add, 6: Lighten, 7: Screen, 8: Color Dodge, 9: Linear Dodge, 10: Overlay, 11: Soft Light, 12: Hard Light, 13: Linear Light, 14: Vivid Light, 15: Pin Light, 16: Hard Mix, 17: Difference, 18: Exclusion, 19: Hue, 20: Saturation, 21: Luminosity).
     * @param preserveTransparency Preserve Transparency.
     *
     * @returns The configured effect model
     */
    static createCalculations(inputChannel: number | null, invertInput: boolean | null, secondLayer: number | null, secondLayerChannel: number | null, secondLayerOpacity: number | null, invertSecondLayer: boolean | null, stretchSecondLayerToFit: boolean | null, blendingMode: number | null, preserveTransparency: boolean | null): Effect;
    /**
     * Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Calculations` Channel effect.
     *
     * @returns The configured effect model
     */
    static createCalculations(options: CreateCalculationsOptions): Effect;
    /**
     * Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Calculations` Channel effect.
     *
     * @returns The configured effect model
     */
    static createCalculations(...args: unknown[]): Effect {
        const options: CreateCalculationsOptions =
            args.length === 1 && isCreateCalculationsOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ inputChannel: args[0], invertInput: args[1], secondLayer: args[2], secondLayerChannel: args[3], secondLayerOpacity: args[4], invertSecondLayer: args[5], stretchSecondLayerToFit: args[6], blendingMode: args[7], preserveTransparency: args[8] } as CreateCalculationsOptions)
            : (() => {
                  throw new TypeError(`createCalculations: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createCalculations(options));
    }

    /**
     * Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param useSecondLayer Use 2nd Layer.
     * @param sourceLayer Source Layer.
     * @param from From (0: RGB to HLS, 1: HLS to RGB, 2: RGB to YUV, 3: YUV to RGB, 4: Red, 5: Green, 6: Blue, 7: Alpha, 8: Lightness, 9: Hue, 10: Saturation, 11: Luminance, 12: Max RGB, 13: Min RGB).
     * @param to To (0: Red Only, 1: Green Only, 2: Blue Only, 3: Alpha Only, 4: Lightness Only, 5: Hue Only, 6: Saturation Only, 7: Grayscale, 8: Saturation Multiplied).
     * @param invert Invert.
     * @param solidAlpha Solid Alpha.
     *
     * @returns The configured effect model
     */
    static createChannelCombiner(useSecondLayer: boolean | null, sourceLayer: number | null, from: number | null, to: number | null, invert: boolean | null, solidAlpha: boolean | null): Effect;
    /**
     * Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Combiner` Channel effect.
     *
     * @returns The configured effect model
     */
    static createChannelCombiner(options: CreateChannelCombinerOptions): Effect;
    /**
     * Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Combiner` Channel effect.
     *
     * @returns The configured effect model
     */
    static createChannelCombiner(...args: unknown[]): Effect {
        const options: CreateChannelCombinerOptions =
            args.length === 1 && isCreateChannelCombinerOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ useSecondLayer: args[0], sourceLayer: args[1], from: args[2], to: args[3], invert: args[4], solidAlpha: args[5] } as CreateChannelCombinerOptions)
            : (() => {
                  throw new TypeError(`createChannelCombiner: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createChannelCombiner(options));
    }

    /**
     * Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param secondSource Second Source Layer.
     * @param operator Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: And, 6: Or, 7: Xor, 8: Lighten, 9: Darken, 10: Minimum, 11: Maximum, 12: Screen, 13: Overlay, 14: Hard Light).
     * @param operateOnChannels Operate On Channels (0: RGB, 1: ARGB, 2: Alpha).
     * @param overflowBehavior Overflow Behavior (0: Clip, 1: Wrap, 2: Scale).
     * @param stretchSecondSourceToFit Stretch Second Source to Fit.
     * @param blendWithOriginal Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createCompoundArithmetic(secondSource: number | null, operator: number | null, operateOnChannels: number | null, overflowBehavior: number | null, stretchSecondSourceToFit: boolean | null, blendWithOriginal: number | null): Effect;
    /**
     * Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Compound Arithmetic` Channel effect.
     *
     * @returns The configured effect model
     */
    static createCompoundArithmetic(options: CreateCompoundArithmeticOptions): Effect;
    /**
     * Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Compound Arithmetic` Channel effect.
     *
     * @returns The configured effect model
     */
    static createCompoundArithmetic(...args: unknown[]): Effect {
        const options: CreateCompoundArithmeticOptions =
            args.length === 1 && isCreateCompoundArithmeticOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ secondSource: args[0], operator: args[1], operateOnChannels: args[2], overflowBehavior: args[3], stretchSecondSourceToFit: args[4], blendWithOriginal: args[5] } as CreateCompoundArithmeticOptions)
            : (() => {
                  throw new TypeError(`createCompoundArithmetic: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createCompoundArithmetic(options));
    }

    /**
     * Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param channel Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: HLS, 5: Hue, 6: Lightness, 7: Saturation, 8: YIQ, 9: Luminance, 10: In Phase Chrominance, 11: Quadrature Chrominance, 12: Alpha).
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createInvert(channel: number | null, blend: number | null): Effect;
    /**
     * Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Invert` Channel effect.
     *
     * @returns The configured effect model
     */
    static createInvert(options: CreateInvertOptions): Effect;
    /**
     * Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Invert` Channel effect.
     *
     * @returns The configured effect model
     */
    static createInvert(...args: unknown[]): Effect {
        const options: CreateInvertOptions =
            args.length === 1 && isCreateInvertOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ channel: args[0], blend: args[1] } as CreateInvertOptions)
            : (() => {
                  throw new TypeError(`createInvert: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createInvert(options));
    }

    /**
     * Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param operation Operation (0: Minimum, 1: Maximum, 2: Minimum Then Maximum, 3: Maximum Then Minimum).
     * @param radius Radius [range 0..500].
     * @param channel Channel (0: Color, 1: Alpha, 2: Alpha and Color, 3: Red, 4: Green, 5: Blue).
     * @param direction Direction (0: Horizontal & Vertical, 1: Just Horizontal, 2: Just Vertical).
     * @param dontShrinkEdges Don't Shrink Edges.
     *
     * @returns The configured effect model
     */
    static createMinimax(operation: number | null, radius: number | null, channel: number | null, direction: number | null, dontShrinkEdges: boolean | null): Effect;
    /**
     * Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Minimax` Channel effect.
     *
     * @returns The configured effect model
     */
    static createMinimax(options: CreateMinimaxOptions): Effect;
    /**
     * Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Minimax` Channel effect.
     *
     * @returns The configured effect model
     */
    static createMinimax(...args: unknown[]): Effect {
        const options: CreateMinimaxOptions =
            args.length === 1 && isCreateMinimaxOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ operation: args[0], radius: args[1], channel: args[2], direction: args[3], dontShrinkEdges: args[4] } as CreateMinimaxOptions)
            : (() => {
                  throw new TypeError(`createMinimax: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createMinimax(options));
    }

    /**
     * Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param backgroundColor Background Color.
     * @param clipHdr Clip HDR Values.
     *
     * @returns The configured effect model
     */
    static createRemoveColorMatting(backgroundColor: Color4 | null, clipHdr: boolean | null): Effect;
    /**
     * Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Remove Color Matting` Channel effect.
     *
     * @returns The configured effect model
     */
    static createRemoveColorMatting(options: CreateRemoveColorMattingOptions): Effect;
    /**
     * Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Remove Color Matting` Channel effect.
     *
     * @returns The configured effect model
     */
    static createRemoveColorMatting(...args: unknown[]): Effect {
        const options: CreateRemoveColorMattingOptions =
            args.length === 1 && isCreateRemoveColorMattingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ backgroundColor: args[0], clipHdr: args[1] } as CreateRemoveColorMattingOptions)
            : (() => {
                  throw new TypeError(`createRemoveColorMatting: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createRemoveColorMatting(options));
    }

    /**
     * Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param sourceLayer1 Source Layer 1.
     * @param setRedTo Set Red To Source 1's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     * @param sourceLayer2 Source Layer 2.
     * @param setGreenTo Set Green To Source 2's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     * @param sourceLayer3 Source Layer 3.
     * @param setBlueTo Set Blue To Source 3's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     * @param sourceLayer4 Source Layer 4.
     * @param setAlphaTo Set Alpha To Source 4's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     * @param stretchLayersToFit Stretch Layers to Fit.
     *
     * @returns The configured effect model
     */
    static createSetChannels(sourceLayer1: number | null, setRedTo: number | null, sourceLayer2: number | null, setGreenTo: number | null, sourceLayer3: number | null, setBlueTo: number | null, sourceLayer4: number | null, setAlphaTo: number | null, stretchLayersToFit: boolean | null): Effect;
    /**
     * Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Set Channels` Channel effect.
     *
     * @returns The configured effect model
     */
    static createSetChannels(options: CreateSetChannelsOptions): Effect;
    /**
     * Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Set Channels` Channel effect.
     *
     * @returns The configured effect model
     */
    static createSetChannels(...args: unknown[]): Effect {
        const options: CreateSetChannelsOptions =
            args.length === 1 && isCreateSetChannelsOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ sourceLayer1: args[0], setRedTo: args[1], sourceLayer2: args[2], setGreenTo: args[3], sourceLayer3: args[4], setBlueTo: args[5], sourceLayer4: args[6], setAlphaTo: args[7], stretchLayersToFit: args[8] } as CreateSetChannelsOptions)
            : (() => {
                  throw new TypeError(`createSetChannels: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createSetChannels(options));
    }

    /**
     * Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param takeMatteFromLayer Take Matte From Layer.
     * @param takeMatteFrom Use For Matte (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Off).
     * @param invertMatte Invert Matte.
     * @param stretchMatteToFit Stretch Matte to Fit.
     * @param compositeMatteWithOriginal Composite Matte with Original.
     * @param premultiplyMatteLayer Premultiply Matte Layer.
     *
     * @returns The configured effect model
     */
    static createSetMatte(takeMatteFromLayer: number | null, takeMatteFrom: number | null, invertMatte: boolean | null, stretchMatteToFit: boolean | null, compositeMatteWithOriginal: boolean | null, premultiplyMatteLayer: boolean | null): Effect;
    /**
     * Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Set Matte` Channel effect.
     *
     * @returns The configured effect model
     */
    static createSetMatte(options: CreateSetMatteOptions): Effect;
    /**
     * Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Set Matte` Channel effect.
     *
     * @returns The configured effect model
     */
    static createSetMatte(...args: unknown[]): Effect {
        const options: CreateSetMatteOptions =
            args.length === 1 && isCreateSetMatteOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ takeMatteFromLayer: args[0], takeMatteFrom: args[1], invertMatte: args[2], stretchMatteToFit: args[3], compositeMatteWithOriginal: args[4], premultiplyMatteLayer: args[5] } as CreateSetMatteOptions)
            : (() => {
                  throw new TypeError(`createSetMatte: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createSetMatte(options));
    }

    /**
     * Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param takeAlphaFrom Take Alpha From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     * @param takeRedFrom Take Red From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     * @param takeGreenFrom Take Green From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     * @param takeBlueFrom Take Blue From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     *
     * @returns The configured effect model
     */
    static createShiftChannels(takeAlphaFrom: number | null, takeRedFrom: number | null, takeGreenFrom: number | null, takeBlueFrom: number | null): Effect;
    /**
     * Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Shift Channels` Channel effect.
     *
     * @returns The configured effect model
     */
    static createShiftChannels(options: CreateShiftChannelsOptions): Effect;
    /**
     * Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Shift Channels` Channel effect.
     *
     * @returns The configured effect model
     */
    static createShiftChannels(...args: unknown[]): Effect {
        const options: CreateShiftChannelsOptions =
            args.length === 1 && isCreateShiftChannelsOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ takeAlphaFrom: args[0], takeRedFrom: args[1], takeGreenFrom: args[2], takeBlueFrom: args[3] } as CreateShiftChannelsOptions)
            : (() => {
                  throw new TypeError(`createShiftChannels: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createShiftChannels(options));
    }

    /**
     * Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param sourceOpacity Source Opacity [range 0..100].
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Color, 11: Luminosity).
     *
     * @returns The configured effect model
     */
    static createSolidComposite(sourceOpacity: number | null, color: Color4 | null, opacity: number | null, blendingMode: number | null): Effect;
    /**
     * Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Solid Composite` Channel effect.
     *
     * @returns The configured effect model
     */
    static createSolidComposite(options: CreateSolidCompositeOptions): Effect;
    /**
     * Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Solid Composite` Channel effect.
     *
     * @returns The configured effect model
     */
    static createSolidComposite(...args: unknown[]): Effect {
        const options: CreateSolidCompositeOptions =
            args.length === 1 && isCreateSolidCompositeOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ sourceOpacity: args[0], color: args[1], opacity: args[2], blendingMode: args[3] } as CreateSolidCompositeOptions)
            : (() => {
                  throw new TypeError(`createSolidComposite: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createSolidComposite(options));
    }

    /**
     * Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param topLayer Top Layer.
     * @param opacity Opacity [range 0..100].
     * @param compositeOriginal Composite Original (0: In Front, 1: In Back, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Darken, 9: Lighten, 10: Difference, 11: Hue, 12: Saturation, 13: Color, 14: Luminosity, 15: Stencil Alpha).
     * @param rgbOnly RGB Only.
     *
     * @returns The configured effect model
     */
    static createSourceComposite(topLayer: number | null, opacity: number | null, compositeOriginal: number | null, rgbOnly: boolean | null): Effect;
    /**
     * Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Source Composite` Channel effect.
     *
     * @returns The configured effect model
     */
    static createSourceComposite(options: CreateSourceCompositeOptions): Effect;
    /**
     * Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Source Composite` Channel effect.
     *
     * @returns The configured effect model
     */
    static createSourceComposite(...args: unknown[]): Effect {
        const options: CreateSourceCompositeOptions =
            args.length === 1 && isCreateSourceCompositeOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ topLayer: args[0], opacity: args[1], compositeOriginal: args[2], rgbOnly: args[3] } as CreateSourceCompositeOptions)
            : (() => {
                  throw new TypeError(`createSourceComposite: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ChannelEffectsAPI(this.configuration).createSourceComposite(options));
    }
}
