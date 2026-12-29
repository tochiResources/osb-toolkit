package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ChannelEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateArithmeticRequest;
import moe.tochi.osbtk.model.CreateBlendRequest;
import moe.tochi.osbtk.model.CreateCalculationsRequest;
import moe.tochi.osbtk.model.CreateChannelCombinerRequest;
import moe.tochi.osbtk.model.CreateCompoundArithmeticRequest;
import moe.tochi.osbtk.model.CreateInvertRequest;
import moe.tochi.osbtk.model.CreateMinimaxRequest;
import moe.tochi.osbtk.model.CreateRemoveColorMattingRequest;
import moe.tochi.osbtk.model.CreateSetChannelsRequest;
import moe.tochi.osbtk.model.CreateSetMatteRequest;
import moe.tochi.osbtk.model.CreateShiftChannelsRequest;
import moe.tochi.osbtk.model.CreateSolidCompositeRequest;
import moe.tochi.osbtk.model.CreateSourceCompositeRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.client.CreateArithmeticOptions;
import moe.tochi.osbtk.client.CreateBlendOptions;
import moe.tochi.osbtk.client.CreateCalculationsOptions;
import moe.tochi.osbtk.client.CreateChannelCombinerOptions;
import moe.tochi.osbtk.client.CreateCompoundArithmeticOptions;
import moe.tochi.osbtk.client.CreateInvertOptions;
import moe.tochi.osbtk.client.CreateMinimaxOptions;
import moe.tochi.osbtk.client.CreateRemoveColorMattingOptions;
import moe.tochi.osbtk.client.CreateSetChannelsOptions;
import moe.tochi.osbtk.client.CreateSetMatteOptions;
import moe.tochi.osbtk.client.CreateShiftChannelsOptions;
import moe.tochi.osbtk.client.CreateSolidCompositeOptions;
import moe.tochi.osbtk.client.CreateSourceCompositeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `ChannelEffects` base client.
 */
public abstract class ChannelEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createArithmetic(Long operator, Double redValue, Double greenValue, Double blueValue, Boolean clip) throws ApiException {
        return createArithmetic(CreateArithmeticOptions.builder().operator(operator).redValue(redValue).greenValue(greenValue).blueValue(blueValue).clip(clip).build());
    }

    /**
     * Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Arithmetic` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createArithmetic(CreateArithmeticOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createArithmetic(new CreateArithmeticRequest()
            .blueValue(options.blueValue)
            .clip(options.clip)
            .greenValue(options.greenValue)
            .operator(options.operator)
            .redValue(options.redValue));
    }

    /**
     * Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param blendWithLayer Blend With Layer.
     * @param mode Mode (0: Crossfade, 1: Color Only, 2: Tint Only, 3: Darken Only, 4: Lighten Only).
     * @param blendWithOriginal Blend With Original [range 0..100].
     * @param ifLayerSizesDiffer If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBlend(Integer blendWithLayer, Long mode, Double blendWithOriginal, Long ifLayerSizesDiffer) throws ApiException {
        return createBlend(CreateBlendOptions.builder().blendWithLayer(blendWithLayer).mode(mode).blendWithOriginal(blendWithOriginal).ifLayerSizesDiffer(ifLayerSizesDiffer).build());
    }

    /**
     * Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Blend` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBlend(CreateBlendOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createBlend(new CreateBlendRequest()
            .blendWithLayer(options.blendWithLayer)
            .blendWithOriginal(options.blendWithOriginal)
            .ifLayerSizesDiffer(options.ifLayerSizesDiffer)
            .mode(options.mode));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCalculations(Long inputChannel, Boolean invertInput, Integer secondLayer, Long secondLayerChannel, Double secondLayerOpacity, Boolean invertSecondLayer, Boolean stretchSecondLayerToFit, Long blendingMode, Boolean preserveTransparency) throws ApiException {
        return createCalculations(CreateCalculationsOptions.builder().inputChannel(inputChannel).invertInput(invertInput).secondLayer(secondLayer).secondLayerChannel(secondLayerChannel).secondLayerOpacity(secondLayerOpacity).invertSecondLayer(invertSecondLayer).stretchSecondLayerToFit(stretchSecondLayerToFit).blendingMode(blendingMode).preserveTransparency(preserveTransparency).build());
    }

    /**
     * Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Calculations` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCalculations(CreateCalculationsOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createCalculations(new CreateCalculationsRequest()
            .blendingMode(options.blendingMode)
            .inputChannel(options.inputChannel)
            .invertInput(options.invertInput)
            .invertSecondLayer(options.invertSecondLayer)
            .preserveTransparency(options.preserveTransparency)
            .secondLayer(options.secondLayer)
            .secondLayerChannel(options.secondLayerChannel)
            .secondLayerOpacity(options.secondLayerOpacity)
            .stretchSecondLayerToFit(options.stretchSecondLayerToFit));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChannelCombiner(Boolean useSecondLayer, Integer sourceLayer, Long from, Long to, Boolean invert, Boolean solidAlpha) throws ApiException {
        return createChannelCombiner(CreateChannelCombinerOptions.builder().useSecondLayer(useSecondLayer).sourceLayer(sourceLayer).from(from).to(to).invert(invert).solidAlpha(solidAlpha).build());
    }

    /**
     * Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Combiner` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChannelCombiner(CreateChannelCombinerOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createChannelCombiner(new CreateChannelCombinerRequest()
            .from(options.from)
            .invert(options.invert)
            .solidAlpha(options.solidAlpha)
            .sourceLayer(options.sourceLayer)
            .to(options.to)
            .useSecondLayer(options.useSecondLayer));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCompoundArithmetic(Integer secondSource, Long operator, Long operateOnChannels, Long overflowBehavior, Boolean stretchSecondSourceToFit, Double blendWithOriginal) throws ApiException {
        return createCompoundArithmetic(CreateCompoundArithmeticOptions.builder().secondSource(secondSource).operator(operator).operateOnChannels(operateOnChannels).overflowBehavior(overflowBehavior).stretchSecondSourceToFit(stretchSecondSourceToFit).blendWithOriginal(blendWithOriginal).build());
    }

    /**
     * Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Compound Arithmetic` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCompoundArithmetic(CreateCompoundArithmeticOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createCompoundArithmetic(new CreateCompoundArithmeticRequest()
            .blendWithOriginal(options.blendWithOriginal)
            .operateOnChannels(options.operateOnChannels)
            .operator(options.operator)
            .overflowBehavior(options.overflowBehavior)
            .secondSource(options.secondSource)
            .stretchSecondSourceToFit(options.stretchSecondSourceToFit));
    }

    /**
     * Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param channel Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: HLS, 5: Hue, 6: Lightness, 7: Saturation, 8: YIQ, 9: Luminance, 10: In Phase Chrominance, 11: Quadrature Chrominance, 12: Alpha).
     * @param blend Blend With Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createInvert(Long channel, Double blend) throws ApiException {
        return createInvert(CreateInvertOptions.builder().channel(channel).blend(blend).build());
    }

    /**
     * Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Invert` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createInvert(CreateInvertOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createInvert(new CreateInvertRequest()
            .blend(options.blend)
            .channel(options.channel));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMinimax(Long operation, Double radius, Long channel, Long direction, Boolean dontShrinkEdges) throws ApiException {
        return createMinimax(CreateMinimaxOptions.builder().operation(operation).radius(radius).channel(channel).direction(direction).dontShrinkEdges(dontShrinkEdges).build());
    }

    /**
     * Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Minimax` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMinimax(CreateMinimaxOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createMinimax(new CreateMinimaxRequest()
            .channel(options.channel)
            .direction(options.direction)
            .dontShrinkEdges(options.dontShrinkEdges)
            .operation(options.operation)
            .radius(options.radius));
    }

    /**
     * Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param backgroundColor Background Color.
     * @param clipHdr Clip HDR Values.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRemoveColorMatting(Color4 backgroundColor, Boolean clipHdr) throws ApiException {
        return createRemoveColorMatting(CreateRemoveColorMattingOptions.builder().backgroundColor(backgroundColor).clipHdr(clipHdr).build());
    }

    /**
     * Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Remove Color Matting` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRemoveColorMatting(CreateRemoveColorMattingOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createRemoveColorMatting(new CreateRemoveColorMattingRequest()
            .backgroundColor(options.backgroundColor)
            .clipHdr(options.clipHdr));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSetChannels(Integer sourceLayer1, Long setRedTo, Integer sourceLayer2, Long setGreenTo, Integer sourceLayer3, Long setBlueTo, Integer sourceLayer4, Long setAlphaTo, Boolean stretchLayersToFit) throws ApiException {
        return createSetChannels(CreateSetChannelsOptions.builder().sourceLayer1(sourceLayer1).setRedTo(setRedTo).sourceLayer2(sourceLayer2).setGreenTo(setGreenTo).sourceLayer3(sourceLayer3).setBlueTo(setBlueTo).sourceLayer4(sourceLayer4).setAlphaTo(setAlphaTo).stretchLayersToFit(stretchLayersToFit).build());
    }

    /**
     * Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Set Channels` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSetChannels(CreateSetChannelsOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createSetChannels(new CreateSetChannelsRequest()
            .setAlphaTo(options.setAlphaTo)
            .setBlueTo(options.setBlueTo)
            .setGreenTo(options.setGreenTo)
            .setRedTo(options.setRedTo)
            .sourceLayer1(options.sourceLayer1)
            .sourceLayer2(options.sourceLayer2)
            .sourceLayer3(options.sourceLayer3)
            .sourceLayer4(options.sourceLayer4)
            .stretchLayersToFit(options.stretchLayersToFit));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSetMatte(Integer takeMatteFromLayer, Long takeMatteFrom, Boolean invertMatte, Boolean stretchMatteToFit, Boolean compositeMatteWithOriginal, Boolean premultiplyMatteLayer) throws ApiException {
        return createSetMatte(CreateSetMatteOptions.builder().takeMatteFromLayer(takeMatteFromLayer).takeMatteFrom(takeMatteFrom).invertMatte(invertMatte).stretchMatteToFit(stretchMatteToFit).compositeMatteWithOriginal(compositeMatteWithOriginal).premultiplyMatteLayer(premultiplyMatteLayer).build());
    }

    /**
     * Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Set Matte` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSetMatte(CreateSetMatteOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createSetMatte(new CreateSetMatteRequest()
            .compositeMatteWithOriginal(options.compositeMatteWithOriginal)
            .invertMatte(options.invertMatte)
            .premultiplyMatteLayer(options.premultiplyMatteLayer)
            .stretchMatteToFit(options.stretchMatteToFit)
            .takeMatteFrom(options.takeMatteFrom)
            .takeMatteFromLayer(options.takeMatteFromLayer));
    }

    /**
     * Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param takeAlphaFrom Take Alpha From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     * @param takeRedFrom Take Red From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     * @param takeGreenFrom Take Green From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     * @param takeBlueFrom Take Blue From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createShiftChannels(Long takeAlphaFrom, Long takeRedFrom, Long takeGreenFrom, Long takeBlueFrom) throws ApiException {
        return createShiftChannels(CreateShiftChannelsOptions.builder().takeAlphaFrom(takeAlphaFrom).takeRedFrom(takeRedFrom).takeGreenFrom(takeGreenFrom).takeBlueFrom(takeBlueFrom).build());
    }

    /**
     * Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Shift Channels` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createShiftChannels(CreateShiftChannelsOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createShiftChannels(new CreateShiftChannelsRequest()
            .takeAlphaFrom(options.takeAlphaFrom)
            .takeBlueFrom(options.takeBlueFrom)
            .takeGreenFrom(options.takeGreenFrom)
            .takeRedFrom(options.takeRedFrom));
    }

    /**
     * Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param sourceOpacity Source Opacity [range 0..100].
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Color, 11: Luminosity).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSolidComposite(Double sourceOpacity, Color4 color, Double opacity, Long blendingMode) throws ApiException {
        return createSolidComposite(CreateSolidCompositeOptions.builder().sourceOpacity(sourceOpacity).color(color).opacity(opacity).blendingMode(blendingMode).build());
    }

    /**
     * Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Solid Composite` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSolidComposite(CreateSolidCompositeOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createSolidComposite(new CreateSolidCompositeRequest()
            .blendingMode(options.blendingMode)
            .color(options.color)
            .opacity(options.opacity)
            .sourceOpacity(options.sourceOpacity));
    }

    /**
     * Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param topLayer Top Layer.
     * @param opacity Opacity [range 0..100].
     * @param compositeOriginal Composite Original (0: In Front, 1: In Back, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Darken, 9: Lighten, 10: Difference, 11: Hue, 12: Saturation, 13: Color, 14: Luminosity, 15: Stencil Alpha).
     * @param rgbOnly RGB Only.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSourceComposite(Integer topLayer, Double opacity, Long compositeOriginal, Boolean rgbOnly) throws ApiException {
        return createSourceComposite(CreateSourceCompositeOptions.builder().topLayer(topLayer).opacity(opacity).compositeOriginal(compositeOriginal).rgbOnly(rgbOnly).build());
    }

    /**
     * Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Source Composite` Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSourceComposite(CreateSourceCompositeOptions options) throws ApiException {
        return new ChannelEffectsAPI(configuration()).createSourceComposite(new CreateSourceCompositeRequest()
            .compositeOriginal(options.compositeOriginal)
            .opacity(options.opacity)
            .rgbOnly(options.rgbOnly)
            .topLayer(options.topLayer));
    }
}
