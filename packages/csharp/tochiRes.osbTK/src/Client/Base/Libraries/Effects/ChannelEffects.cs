#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ChannelEffects` base client.
/// </summary>
public abstract class ChannelEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ChannelEffects` API client bound to the stateless native bridge.</summary>
    protected static ChannelEffectsAPI Api =>
        new ChannelEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="operator">Operator (0: And, 1: Or, 2: Xor, 3: Add, 4: Subtract, 5: Difference, 6: Min, 7: Max, 8: Block Above, 9: Block Below, 10: Slice, 11: Multiply, 12: Screen).</param>
    /// <param name="redValue">Red Value [range 0..255].</param>
    /// <param name="greenValue">Green Value [range 0..255].</param>
    /// <param name="blueValue">Blue Value [range 0..255].</param>
    /// <param name="clip">Clip Result Values.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateArithmetic(int? @operator, double? redValue, double? greenValue, double? blueValue, bool? clip) =>
        CreateArithmetic(new CreateArithmeticOptions { Operator = @operator, RedValue = redValue, GreenValue = greenValue, BlueValue = blueValue, Clip = clip });

    /// <summary>
    /// Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Arithmetic` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateArithmetic(CreateArithmeticOptions options) => Api.CreateArithmetic(new Model.CreateArithmeticRequest(blueValue: options.BlueValue, clip: options.Clip, greenValue: options.GreenValue, varOperator: options.Operator, redValue: options.RedValue));

    /// <summary>
    /// Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="blendWithLayer">Blend With Layer.</param>
    /// <param name="mode">Mode (0: Crossfade, 1: Color Only, 2: Tint Only, 3: Darken Only, 4: Lighten Only).</param>
    /// <param name="blendWithOriginal">Blend With Original [range 0..100].</param>
    /// <param name="ifLayerSizesDiffer">If Layer Sizes Differ (0: Center, 1: Stretch to Fit).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBlend(int? blendWithLayer, int? mode, double? blendWithOriginal, int? ifLayerSizesDiffer) =>
        CreateBlend(new CreateBlendOptions { BlendWithLayer = blendWithLayer, Mode = mode, BlendWithOriginal = blendWithOriginal, IfLayerSizesDiffer = ifLayerSizesDiffer });

    /// <summary>
    /// Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Blend` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBlend(CreateBlendOptions options) => Api.CreateBlend(new Model.CreateBlendRequest(blendWithLayer: options.BlendWithLayer, blendWithOriginal: options.BlendWithOriginal, ifLayerSizesDiffer: options.IfLayerSizesDiffer, mode: options.Mode));

    /// <summary>
    /// Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="inputChannel">Input Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).</param>
    /// <param name="invertInput">Invert Input.</param>
    /// <param name="secondLayer">Second Layer.</param>
    /// <param name="secondLayerChannel">Second Layer Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).</param>
    /// <param name="secondLayerOpacity">Second Layer Opacity [range 0..100].</param>
    /// <param name="invertSecondLayer">Invert Second Layer.</param>
    /// <param name="stretchSecondLayerToFit">Stretch Second Layer to Fit.</param>
    /// <param name="blendingMode">Blending Mode (0: Normal, 1: Darken, 2: Multiply, 3: Color Burn, 4: Linear Burn, 5: Add, 6: Lighten, 7: Screen, 8: Color Dodge, 9: Linear Dodge, 10: Overlay, 11: Soft Light, 12: Hard Light, 13: Linear Light, 14: Vivid Light, 15: Pin Light, 16: Hard Mix, 17: Difference, 18: Exclusion, 19: Hue, 20: Saturation, 21: Luminosity).</param>
    /// <param name="preserveTransparency">Preserve Transparency.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCalculations(int? inputChannel, bool? invertInput, int? secondLayer, int? secondLayerChannel, double? secondLayerOpacity, bool? invertSecondLayer, bool? stretchSecondLayerToFit, int? blendingMode, bool? preserveTransparency) =>
        CreateCalculations(new CreateCalculationsOptions { InputChannel = inputChannel, InvertInput = invertInput, SecondLayer = secondLayer, SecondLayerChannel = secondLayerChannel, SecondLayerOpacity = secondLayerOpacity, InvertSecondLayer = invertSecondLayer, StretchSecondLayerToFit = stretchSecondLayerToFit, BlendingMode = blendingMode, PreserveTransparency = preserveTransparency });

    /// <summary>
    /// Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Calculations` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCalculations(CreateCalculationsOptions options) => Api.CreateCalculations(new Model.CreateCalculationsRequest(blendingMode: options.BlendingMode, inputChannel: options.InputChannel, invertInput: options.InvertInput, invertSecondLayer: options.InvertSecondLayer, preserveTransparency: options.PreserveTransparency, secondLayer: options.SecondLayer, secondLayerChannel: options.SecondLayerChannel, secondLayerOpacity: options.SecondLayerOpacity, stretchSecondLayerToFit: options.StretchSecondLayerToFit));

    /// <summary>
    /// Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="useSecondLayer">Use 2nd Layer.</param>
    /// <param name="sourceLayer">Source Layer.</param>
    /// <param name="from">From (0: RGB to HLS, 1: HLS to RGB, 2: RGB to YUV, 3: YUV to RGB, 4: Red, 5: Green, 6: Blue, 7: Alpha, 8: Lightness, 9: Hue, 10: Saturation, 11: Luminance, 12: Max RGB, 13: Min RGB).</param>
    /// <param name="to">To (0: Red Only, 1: Green Only, 2: Blue Only, 3: Alpha Only, 4: Lightness Only, 5: Hue Only, 6: Saturation Only, 7: Grayscale, 8: Saturation Multiplied).</param>
    /// <param name="invert">Invert.</param>
    /// <param name="solidAlpha">Solid Alpha.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChannelCombiner(bool? useSecondLayer, int? sourceLayer, int? from, int? to, bool? invert, bool? solidAlpha) =>
        CreateChannelCombiner(new CreateChannelCombinerOptions { UseSecondLayer = useSecondLayer, SourceLayer = sourceLayer, From = from, To = to, Invert = invert, SolidAlpha = solidAlpha });

    /// <summary>
    /// Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Channel Combiner` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChannelCombiner(CreateChannelCombinerOptions options) => Api.CreateChannelCombiner(new Model.CreateChannelCombinerRequest(from: options.From, invert: options.Invert, solidAlpha: options.SolidAlpha, sourceLayer: options.SourceLayer, to: options.To, useSecondLayer: options.UseSecondLayer));

    /// <summary>
    /// Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="secondSource">Second Source Layer.</param>
    /// <param name="operator">Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: And, 6: Or, 7: Xor, 8: Lighten, 9: Darken, 10: Minimum, 11: Maximum, 12: Screen, 13: Overlay, 14: Hard Light).</param>
    /// <param name="operateOnChannels">Operate On Channels (0: RGB, 1: ARGB, 2: Alpha).</param>
    /// <param name="overflowBehavior">Overflow Behavior (0: Clip, 1: Wrap, 2: Scale).</param>
    /// <param name="stretchSecondSourceToFit">Stretch Second Source to Fit.</param>
    /// <param name="blendWithOriginal">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCompoundArithmetic(int? secondSource, int? @operator, int? operateOnChannels, int? overflowBehavior, bool? stretchSecondSourceToFit, double? blendWithOriginal) =>
        CreateCompoundArithmetic(new CreateCompoundArithmeticOptions { SecondSource = secondSource, Operator = @operator, OperateOnChannels = operateOnChannels, OverflowBehavior = overflowBehavior, StretchSecondSourceToFit = stretchSecondSourceToFit, BlendWithOriginal = blendWithOriginal });

    /// <summary>
    /// Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Compound Arithmetic` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCompoundArithmetic(CreateCompoundArithmeticOptions options) => Api.CreateCompoundArithmetic(new Model.CreateCompoundArithmeticRequest(blendWithOriginal: options.BlendWithOriginal, operateOnChannels: options.OperateOnChannels, varOperator: options.Operator, overflowBehavior: options.OverflowBehavior, secondSource: options.SecondSource, stretchSecondSourceToFit: options.StretchSecondSourceToFit));

    /// <summary>
    /// Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="channel">Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: HLS, 5: Hue, 6: Lightness, 7: Saturation, 8: YIQ, 9: Luminance, 10: In Phase Chrominance, 11: Quadrature Chrominance, 12: Alpha).</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateInvert(int? channel, double? blend) =>
        CreateInvert(new CreateInvertOptions { Channel = channel, Blend = blend });

    /// <summary>
    /// Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Invert` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateInvert(CreateInvertOptions options) => Api.CreateInvert(new Model.CreateInvertRequest(blend: options.Blend, channel: options.Channel));

    /// <summary>
    /// Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="operation">Operation (0: Minimum, 1: Maximum, 2: Minimum Then Maximum, 3: Maximum Then Minimum).</param>
    /// <param name="radius">Radius [range 0..500].</param>
    /// <param name="channel">Channel (0: Color, 1: Alpha, 2: Alpha and Color, 3: Red, 4: Green, 5: Blue).</param>
    /// <param name="direction">Direction (0: Horizontal &amp; Vertical, 1: Just Horizontal, 2: Just Vertical).</param>
    /// <param name="dontShrinkEdges">Don't Shrink Edges.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMinimax(int? operation, double? radius, int? channel, int? direction, bool? dontShrinkEdges) =>
        CreateMinimax(new CreateMinimaxOptions { Operation = operation, Radius = radius, Channel = channel, Direction = direction, DontShrinkEdges = dontShrinkEdges });

    /// <summary>
    /// Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Minimax` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMinimax(CreateMinimaxOptions options) => Api.CreateMinimax(new Model.CreateMinimaxRequest(channel: options.Channel, direction: options.Direction, dontShrinkEdges: options.DontShrinkEdges, operation: options.Operation, radius: options.Radius));

    /// <summary>
    /// Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="backgroundColor">Background Color.</param>
    /// <param name="clipHdr">Clip HDR Values.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRemoveColorMatting(Model.Color4 backgroundColor, bool? clipHdr) =>
        CreateRemoveColorMatting(new CreateRemoveColorMattingOptions { BackgroundColor = backgroundColor, ClipHdr = clipHdr });

    /// <summary>
    /// Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Remove Color Matting` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRemoveColorMatting(CreateRemoveColorMattingOptions options) => Api.CreateRemoveColorMatting(new Model.CreateRemoveColorMattingRequest(backgroundColor: options.BackgroundColor, clipHdr: options.ClipHdr));

    /// <summary>
    /// Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="sourceLayer1">Source Layer 1.</param>
    /// <param name="setRedTo">Set Red To Source 1's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).</param>
    /// <param name="sourceLayer2">Source Layer 2.</param>
    /// <param name="setGreenTo">Set Green To Source 2's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).</param>
    /// <param name="sourceLayer3">Source Layer 3.</param>
    /// <param name="setBlueTo">Set Blue To Source 3's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).</param>
    /// <param name="sourceLayer4">Source Layer 4.</param>
    /// <param name="setAlphaTo">Set Alpha To Source 4's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).</param>
    /// <param name="stretchLayersToFit">Stretch Layers to Fit.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSetChannels(int? sourceLayer1, int? setRedTo, int? sourceLayer2, int? setGreenTo, int? sourceLayer3, int? setBlueTo, int? sourceLayer4, int? setAlphaTo, bool? stretchLayersToFit) =>
        CreateSetChannels(new CreateSetChannelsOptions { SourceLayer1 = sourceLayer1, SetRedTo = setRedTo, SourceLayer2 = sourceLayer2, SetGreenTo = setGreenTo, SourceLayer3 = sourceLayer3, SetBlueTo = setBlueTo, SourceLayer4 = sourceLayer4, SetAlphaTo = setAlphaTo, StretchLayersToFit = stretchLayersToFit });

    /// <summary>
    /// Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Set Channels` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSetChannels(CreateSetChannelsOptions options) => Api.CreateSetChannels(new Model.CreateSetChannelsRequest(setAlphaTo: options.SetAlphaTo, setBlueTo: options.SetBlueTo, setGreenTo: options.SetGreenTo, setRedTo: options.SetRedTo, sourceLayer1: options.SourceLayer1, sourceLayer2: options.SourceLayer2, sourceLayer3: options.SourceLayer3, sourceLayer4: options.SourceLayer4, stretchLayersToFit: options.StretchLayersToFit));

    /// <summary>
    /// Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="takeMatteFromLayer">Take Matte From Layer.</param>
    /// <param name="takeMatteFrom">Use For Matte (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Off).</param>
    /// <param name="invertMatte">Invert Matte.</param>
    /// <param name="stretchMatteToFit">Stretch Matte to Fit.</param>
    /// <param name="compositeMatteWithOriginal">Composite Matte with Original.</param>
    /// <param name="premultiplyMatteLayer">Premultiply Matte Layer.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSetMatte(int? takeMatteFromLayer, int? takeMatteFrom, bool? invertMatte, bool? stretchMatteToFit, bool? compositeMatteWithOriginal, bool? premultiplyMatteLayer) =>
        CreateSetMatte(new CreateSetMatteOptions { TakeMatteFromLayer = takeMatteFromLayer, TakeMatteFrom = takeMatteFrom, InvertMatte = invertMatte, StretchMatteToFit = stretchMatteToFit, CompositeMatteWithOriginal = compositeMatteWithOriginal, PremultiplyMatteLayer = premultiplyMatteLayer });

    /// <summary>
    /// Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Set Matte` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSetMatte(CreateSetMatteOptions options) => Api.CreateSetMatte(new Model.CreateSetMatteRequest(compositeMatteWithOriginal: options.CompositeMatteWithOriginal, invertMatte: options.InvertMatte, premultiplyMatteLayer: options.PremultiplyMatteLayer, stretchMatteToFit: options.StretchMatteToFit, takeMatteFrom: options.TakeMatteFrom, takeMatteFromLayer: options.TakeMatteFromLayer));

    /// <summary>
    /// Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="takeAlphaFrom">Take Alpha From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).</param>
    /// <param name="takeRedFrom">Take Red From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).</param>
    /// <param name="takeGreenFrom">Take Green From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).</param>
    /// <param name="takeBlueFrom">Take Blue From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateShiftChannels(int? takeAlphaFrom, int? takeRedFrom, int? takeGreenFrom, int? takeBlueFrom) =>
        CreateShiftChannels(new CreateShiftChannelsOptions { TakeAlphaFrom = takeAlphaFrom, TakeRedFrom = takeRedFrom, TakeGreenFrom = takeGreenFrom, TakeBlueFrom = takeBlueFrom });

    /// <summary>
    /// Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Shift Channels` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateShiftChannels(CreateShiftChannelsOptions options) => Api.CreateShiftChannels(new Model.CreateShiftChannelsRequest(takeAlphaFrom: options.TakeAlphaFrom, takeBlueFrom: options.TakeBlueFrom, takeGreenFrom: options.TakeGreenFrom, takeRedFrom: options.TakeRedFrom));

    /// <summary>
    /// Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="sourceOpacity">Source Opacity [range 0..100].</param>
    /// <param name="color">Color.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="blendingMode">Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Color, 11: Luminosity).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSolidComposite(double? sourceOpacity, Model.Color4 color, double? opacity, int? blendingMode) =>
        CreateSolidComposite(new CreateSolidCompositeOptions { SourceOpacity = sourceOpacity, Color = color, Opacity = opacity, BlendingMode = blendingMode });

    /// <summary>
    /// Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Solid Composite` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSolidComposite(CreateSolidCompositeOptions options) => Api.CreateSolidComposite(new Model.CreateSolidCompositeRequest(blendingMode: options.BlendingMode, color: options.Color, opacity: options.Opacity, sourceOpacity: options.SourceOpacity));

    /// <summary>
    /// Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="topLayer">Top Layer.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="compositeOriginal">Composite Original (0: In Front, 1: In Back, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Darken, 9: Lighten, 10: Difference, 11: Hue, 12: Saturation, 13: Color, 14: Luminosity, 15: Stencil Alpha).</param>
    /// <param name="rgbOnly">RGB Only.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSourceComposite(int? topLayer, double? opacity, int? compositeOriginal, bool? rgbOnly) =>
        CreateSourceComposite(new CreateSourceCompositeOptions { TopLayer = topLayer, Opacity = opacity, CompositeOriginal = compositeOriginal, RgbOnly = rgbOnly });

    /// <summary>
    /// Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Source Composite` Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSourceComposite(CreateSourceCompositeOptions options) => Api.CreateSourceComposite(new Model.CreateSourceCompositeRequest(compositeOriginal: options.CompositeOriginal, opacity: options.Opacity, rgbOnly: options.RgbOnly, topLayer: options.TopLayer));
}
