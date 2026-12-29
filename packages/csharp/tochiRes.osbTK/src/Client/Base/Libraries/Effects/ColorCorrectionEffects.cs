#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ColorCorrectionEffects` base client.
/// </summary>
public abstract class ColorCorrectionEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ColorCorrectionEffects` API client bound to the stateless native bridge.</summary>
    protected static ColorCorrectionEffectsAPI Api =>
        new ColorCorrectionEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="temporalSmoothing">Temporal Smoothing (seconds) [range 0..4].</param>
    /// <param name="sceneDetect">Scene Detect.</param>
    /// <param name="blackClip">Black Clip [range 0..49].</param>
    /// <param name="whiteClip">White Clip [range 0..49].</param>
    /// <param name="snapNeutralMidtones">Snap Neutral Midtones.</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAutoColor(double? temporalSmoothing, bool? sceneDetect, double? blackClip, double? whiteClip, bool? snapNeutralMidtones, double? blend) =>
        CreateAutoColor(new CreateAutoColorOptions { TemporalSmoothing = temporalSmoothing, SceneDetect = sceneDetect, BlackClip = blackClip, WhiteClip = whiteClip, SnapNeutralMidtones = snapNeutralMidtones, Blend = blend });

    /// <summary>
    /// Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Auto Color` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAutoColor(CreateAutoColorOptions options) => Api.CreateAutoColor(new Model.CreateAutoColorRequest(blackClip: options.BlackClip, blend: options.Blend, sceneDetect: options.SceneDetect, snapNeutralMidtones: options.SnapNeutralMidtones, temporalSmoothing: options.TemporalSmoothing, whiteClip: options.WhiteClip));

    /// <summary>
    /// Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="temporalSmoothing">Temporal Smoothing (seconds) [range 0..4].</param>
    /// <param name="sceneDetect">Scene Detect.</param>
    /// <param name="blackClip">Black Clip [range 0..49].</param>
    /// <param name="whiteClip">White Clip [range 0..49].</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAutoContrast(double? temporalSmoothing, bool? sceneDetect, double? blackClip, double? whiteClip, double? blend) =>
        CreateAutoContrast(new CreateAutoContrastOptions { TemporalSmoothing = temporalSmoothing, SceneDetect = sceneDetect, BlackClip = blackClip, WhiteClip = whiteClip, Blend = blend });

    /// <summary>
    /// Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Auto Contrast` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAutoContrast(CreateAutoContrastOptions options) => Api.CreateAutoContrast(new Model.CreateAutoContrastRequest(blackClip: options.BlackClip, blend: options.Blend, sceneDetect: options.SceneDetect, temporalSmoothing: options.TemporalSmoothing, whiteClip: options.WhiteClip));

    /// <summary>
    /// Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="temporalSmoothing">Temporal Smoothing (seconds) [range 0..4].</param>
    /// <param name="sceneDetect">Scene Detect.</param>
    /// <param name="blackClip">Black Clip [range 0..49].</param>
    /// <param name="whiteClip">White Clip [range 0..49].</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAutoLevels(double? temporalSmoothing, bool? sceneDetect, double? blackClip, double? whiteClip, double? blend) =>
        CreateAutoLevels(new CreateAutoLevelsOptions { TemporalSmoothing = temporalSmoothing, SceneDetect = sceneDetect, BlackClip = blackClip, WhiteClip = whiteClip, Blend = blend });

    /// <summary>
    /// Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Auto Levels` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAutoLevels(CreateAutoLevelsOptions options) => Api.CreateAutoLevels(new Model.CreateAutoLevelsRequest(blackClip: options.BlackClip, blend: options.Blend, sceneDetect: options.SceneDetect, temporalSmoothing: options.TemporalSmoothing, whiteClip: options.WhiteClip));

    /// <summary>
    /// Create a configured `Black &amp; White` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="reds">Reds [range -200..300].</param>
    /// <param name="yellows">Yellows [range -200..300].</param>
    /// <param name="greens">Greens [range -200..300].</param>
    /// <param name="cyans">Cyans [range -200..300].</param>
    /// <param name="blues">Blues [range -200..300].</param>
    /// <param name="magentas">Magentas [range -200..300].</param>
    /// <param name="tint">Tint.</param>
    /// <param name="tintColor">Tint Color.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBlackWhite(double? reds, double? yellows, double? greens, double? cyans, double? blues, double? magentas, bool? tint, Model.Color4 tintColor) =>
        CreateBlackWhite(new CreateBlackWhiteOptions { Reds = reds, Yellows = yellows, Greens = greens, Cyans = cyans, Blues = blues, Magentas = magentas, Tint = tint, TintColor = tintColor });

    /// <summary>
    /// Create a configured `Black &amp; White` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Black &amp; White` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBlackWhite(CreateBlackWhiteOptions options) => Api.CreateBlackWhite(new Model.CreateBlackWhiteRequest(blues: options.Blues, cyans: options.Cyans, greens: options.Greens, magentas: options.Magentas, reds: options.Reds, tint: options.Tint, tintColor: options.TintColor, yellows: options.Yellows));

    /// <summary>
    /// Create a configured `Brightness &amp; Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="brightness">Brightness [range -150..150].</param>
    /// <param name="contrast">Contrast [range -100..100].</param>
    /// <param name="useLegacy">Use Legacy.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBrightnessContrast(double? brightness, double? contrast, bool? useLegacy) =>
        CreateBrightnessContrast(new CreateBrightnessContrastOptions { Brightness = brightness, Contrast = contrast, UseLegacy = useLegacy });

    /// <summary>
    /// Create a configured `Brightness &amp; Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Brightness &amp; Contrast` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBrightnessContrast(CreateBrightnessContrastOptions options) => Api.CreateBrightnessContrast(new Model.CreateBrightnessContrastRequest(brightness: options.Brightness, contrast: options.Contrast, useLegacy: options.UseLegacy));

    /// <summary>
    /// Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="locale">Broadcast Locale (0: NTSC, 1: PAL).</param>
    /// <param name="howToMakeSafe">How To Make Color Safe (0: Reduce Luminance, 1: Reduce Saturation, 2: Key Out Unsafe, 3: Key Out Safe).</param>
    /// <param name="maxSignal">Maximum Signal Amplitude (IRE) [range 90..120].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBroadcastColors(int? locale, int? howToMakeSafe, double? maxSignal) =>
        CreateBroadcastColors(new CreateBroadcastColorsOptions { Locale = locale, HowToMakeSafe = howToMakeSafe, MaxSignal = maxSignal });

    /// <summary>
    /// Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Broadcast Colors` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBroadcastColors(CreateBroadcastColorsOptions options) => Api.CreateBroadcastColors(new Model.CreateBroadcastColorsRequest(howToMakeSafe: options.HowToMakeSafe, locale: options.Locale, maxSignal: options.MaxSignal));

    /// <summary>
    /// Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="view">View (0: Corrected Layer, 1: Color Correction Mask).</param>
    /// <param name="hueTransform">Hue Transform [range -1800..1800].</param>
    /// <param name="lightnessTransform">Lightness Transform [range -100..100].</param>
    /// <param name="saturationTransform">Saturation Transform [range -100..100].</param>
    /// <param name="colorToChange">Color To Change.</param>
    /// <param name="matchingTolerance">Matching Tolerance [range 0..100].</param>
    /// <param name="matchingSoftness">Matching Softness [range 0..100].</param>
    /// <param name="matchColors">Match Colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).</param>
    /// <param name="invertColorCorrectionMask">Invert Color Correction Mask.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChangeColor(int? view, double? hueTransform, double? lightnessTransform, double? saturationTransform, Model.Color4 colorToChange, double? matchingTolerance, double? matchingSoftness, int? matchColors, bool? invertColorCorrectionMask) =>
        CreateChangeColor(new CreateChangeColorOptions { View = view, HueTransform = hueTransform, LightnessTransform = lightnessTransform, SaturationTransform = saturationTransform, ColorToChange = colorToChange, MatchingTolerance = matchingTolerance, MatchingSoftness = matchingSoftness, MatchColors = matchColors, InvertColorCorrectionMask = invertColorCorrectionMask });

    /// <summary>
    /// Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Change Color` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChangeColor(CreateChangeColorOptions options) => Api.CreateChangeColor(new Model.CreateChangeColorRequest(colorToChange: options.ColorToChange, hueTransform: options.HueTransform, invertColorCorrectionMask: options.InvertColorCorrectionMask, lightnessTransform: options.LightnessTransform, matchColors: options.MatchColors, matchingSoftness: options.MatchingSoftness, matchingTolerance: options.MatchingTolerance, saturationTransform: options.SaturationTransform, view: options.View));

    /// <summary>
    /// Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="from">From.</param>
    /// <param name="to">To.</param>
    /// <param name="change">Change (0: Hue, 1: Hue &amp; Lightness, 2: Hue &amp; Saturation, 3: Hue, Lightness &amp; Saturation).</param>
    /// <param name="changeBy">Change By (0: Setting To Color, 1: Transforming To Color).</param>
    /// <param name="toleranceGroupHue">Hue [range 0..100].</param>
    /// <param name="toleranceGroupLightness">Lightness [range 0..100].</param>
    /// <param name="toleranceGroupSaturation">Saturation [range 0..100].</param>
    /// <param name="softness">Softness [range 0..100].</param>
    /// <param name="viewCorrectionMatte">View Correction Matte.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChangeToColor(Model.Color4 from, Model.Color4 to, int? change, int? changeBy, double? toleranceGroupHue, double? toleranceGroupLightness, double? toleranceGroupSaturation, double? softness, bool? viewCorrectionMatte) =>
        CreateChangeToColor(new CreateChangeToColorOptions { From = from, To = to, Change = change, ChangeBy = changeBy, ToleranceGroupHue = toleranceGroupHue, ToleranceGroupLightness = toleranceGroupLightness, ToleranceGroupSaturation = toleranceGroupSaturation, Softness = softness, ViewCorrectionMatte = viewCorrectionMatte });

    /// <summary>
    /// Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Change to Color` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChangeToColor(CreateChangeToColorOptions options) => Api.CreateChangeToColor(new Model.CreateChangeToColorRequest(change: options.Change, changeBy: options.ChangeBy, from: options.From, softness: options.Softness, to: options.To, toleranceGroupHue: options.ToleranceGroupHue, toleranceGroupLightness: options.ToleranceGroupLightness, toleranceGroupSaturation: options.ToleranceGroupSaturation, viewCorrectionMatte: options.ViewCorrectionMatte));

    /// <summary>
    /// Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="rr">Red-Red [range -200..200].</param>
    /// <param name="rg">Red-Green [range -200..200].</param>
    /// <param name="rb">Red-Blue [range -200..200].</param>
    /// <param name="rc">Red-Const [range -200..200].</param>
    /// <param name="gr">Green-Red [range -200..200].</param>
    /// <param name="gg">Green-Green [range -200..200].</param>
    /// <param name="gb">Green-Blue [range -200..200].</param>
    /// <param name="gc">Green-Const [range -200..200].</param>
    /// <param name="br">Blue-Red [range -200..200].</param>
    /// <param name="bg">Blue-Green [range -200..200].</param>
    /// <param name="bb">Blue-Blue [range -200..200].</param>
    /// <param name="bc">Blue-Const [range -200..200].</param>
    /// <param name="monochrome">Monochrome.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChannelMixer(double? rr, double? rg, double? rb, double? rc, double? gr, double? gg, double? gb, double? gc, double? br, double? bg, double? bb, double? bc, bool? monochrome) =>
        CreateChannelMixer(new CreateChannelMixerOptions { Rr = rr, Rg = rg, Rb = rb, Rc = rc, Gr = gr, Gg = gg, Gb = gb, Gc = gc, Br = br, Bg = bg, Bb = bb, Bc = bc, Monochrome = monochrome });

    /// <summary>
    /// Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Channel Mixer` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChannelMixer(CreateChannelMixerOptions options) => Api.CreateChannelMixer(new Model.CreateChannelMixerRequest(bb: options.Bb, bc: options.Bc, bg: options.Bg, br: options.Br, gb: options.Gb, gc: options.Gc, gg: options.Gg, gr: options.Gr, monochrome: options.Monochrome, rb: options.Rb, rc: options.Rc, rg: options.Rg, rr: options.Rr));

    /// <summary>
    /// Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="redPhase">Red Phase.</param>
    /// <param name="greenPhase">Green Phase.</param>
    /// <param name="bluePhase">Blue Phase.</param>
    /// <param name="overflow">Overflow (0: Wrap, 1: Solarize, 2: Polarize).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChannelOffset(double? redPhase, double? greenPhase, double? bluePhase, int? overflow) =>
        CreateChannelOffset(new CreateChannelOffsetOptions { RedPhase = redPhase, GreenPhase = greenPhase, BluePhase = bluePhase, Overflow = overflow });

    /// <summary>
    /// Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Channel Offset` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChannelOffset(CreateChannelOffsetOptions options) => Api.CreateChannelOffset(new Model.CreateChannelOffsetRequest(bluePhase: options.BluePhase, greenPhase: options.GreenPhase, overflow: options.Overflow, redPhase: options.RedPhase));

    /// <summary>
    /// Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="shadowRed">Shadow Red Balance [range -100..100].</param>
    /// <param name="shadowGreen">Shadow Green Balance [range -100..100].</param>
    /// <param name="shadowBlue">Shadow Blue Balance [range -100..100].</param>
    /// <param name="midRed">Midtone Red Balance [range -100..100].</param>
    /// <param name="midGreen">Midtone Green Balance [range -100..100].</param>
    /// <param name="midBlue">Midtone Blue Balance [range -100..100].</param>
    /// <param name="hiRed">Highlight Red Balance [range -100..100].</param>
    /// <param name="hiGreen">Highlight Green Balance [range -100..100].</param>
    /// <param name="hiBlue">Highlight Blue Balance [range -100..100].</param>
    /// <param name="preserveLuminosity">Preserve Luminosity.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorBalance(double? shadowRed, double? shadowGreen, double? shadowBlue, double? midRed, double? midGreen, double? midBlue, double? hiRed, double? hiGreen, double? hiBlue, bool? preserveLuminosity) =>
        CreateColorBalance(new CreateColorBalanceOptions { ShadowRed = shadowRed, ShadowGreen = shadowGreen, ShadowBlue = shadowBlue, MidRed = midRed, MidGreen = midGreen, MidBlue = midBlue, HiRed = hiRed, HiGreen = hiGreen, HiBlue = hiBlue, PreserveLuminosity = preserveLuminosity });

    /// <summary>
    /// Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Balance` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorBalance(CreateColorBalanceOptions options) => Api.CreateColorBalance(new Model.CreateColorBalanceRequest(hiBlue: options.HiBlue, hiGreen: options.HiGreen, hiRed: options.HiRed, midBlue: options.MidBlue, midGreen: options.MidGreen, midRed: options.MidRed, preserveLuminosity: options.PreserveLuminosity, shadowBlue: options.ShadowBlue, shadowGreen: options.ShadowGreen, shadowRed: options.ShadowRed));

    /// <summary>
    /// Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="hue">Hue.</param>
    /// <param name="lightness">Lightness [range -100..100].</param>
    /// <param name="saturation">Saturation [range -100..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorBalanceHLS(double? hue, double? lightness, double? saturation) =>
        CreateColorBalanceHLS(new CreateColorBalanceHLSOptions { Hue = hue, Lightness = lightness, Saturation = saturation });

    /// <summary>
    /// Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Balance (HLS)` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorBalanceHLS(CreateColorBalanceHLSOptions options) => Api.CreateColorBalanceHLS(new Model.CreateColorBalanceHLSRequest(hue: options.Hue, lightness: options.Lightness, saturation: options.Saturation));

    /// <summary>
    /// Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="highDynamicRange">High Dynamic Range.</param>
    /// <param name="basicCorrectionInputLut">Input LUT (0: None, 1: Custom).</param>
    /// <param name="basicCorrectionInputLutFile">Input LUT File.</param>
    /// <param name="basicCorrectionWhiteBalanceTemperature">Temperature [range -300..300].</param>
    /// <param name="basicCorrectionWhiteBalanceTint">Tint [range -300..300].</param>
    /// <param name="basicCorrectionToneExposure">Exposure [range -7..7].</param>
    /// <param name="basicCorrectionToneContrast">Contrast [range -150..150].</param>
    /// <param name="basicCorrectionToneHighlights">Highlights [range -150..150].</param>
    /// <param name="basicCorrectionToneShadows">Shadows [range -150..150].</param>
    /// <param name="basicCorrectionToneWhites">Whites [range -150..150].</param>
    /// <param name="basicCorrectionToneBlacks">Blacks [range -150..150].</param>
    /// <param name="basicCorrectionToneHdrWhite">HDR White [range 100..10000].</param>
    /// <param name="basicCorrectionToneHdrSpecular">HDR Specular [range -150..150].</param>
    /// <param name="basicCorrectionSaturation">Saturation [range 0..300].</param>
    /// <param name="creativeLook">Look (0: None, 1: Custom, 2: EC Warm Film, 3: EC Cool Night, 4: EC Bleach Bypass, 5: EC Teal &amp; Orange, 6: EC Faded Matte, 7: EC Monochrome).</param>
    /// <param name="creativeLookFile">Look File.</param>
    /// <param name="creativeLookIntensity">Intensity [range 0..200].</param>
    /// <param name="creativeAdjustmentsFadedFilm">Faded Film [range 0..150].</param>
    /// <param name="creativeAdjustmentsSharpen">Sharpen [range -100..100].</param>
    /// <param name="creativeAdjustmentsVibrance">Vibrance [range -100..100].</param>
    /// <param name="creativeAdjustmentsCreativeSaturation">Saturation [range 0..300].</param>
    /// <param name="creativeAdjustmentsShadowTint">Shadow Tint.</param>
    /// <param name="creativeAdjustmentsHighlightTint">Highlight Tint.</param>
    /// <param name="creativeAdjustmentsTintBalance">Tint Balance [range -150..150].</param>
    /// <param name="curvesCurveMasterShadows">RGB Curve Shadows [range -100..100].</param>
    /// <param name="curvesCurveMasterMidtones">RGB Curve Midtones [range -100..100].</param>
    /// <param name="curvesCurveMasterHighlights">RGB Curve Highlights [range -100..100].</param>
    /// <param name="curvesCurveRedShadows">Red Curve Shadows [range -100..100].</param>
    /// <param name="curvesCurveRedMidtones">Red Curve Midtones [range -100..100].</param>
    /// <param name="curvesCurveRedHighlights">Red Curve Highlights [range -100..100].</param>
    /// <param name="curvesCurveGreenShadows">Green Curve Shadows [range -100..100].</param>
    /// <param name="curvesCurveGreenMidtones">Green Curve Midtones [range -100..100].</param>
    /// <param name="curvesCurveGreenHighlights">Green Curve Highlights [range -100..100].</param>
    /// <param name="curvesCurveBlueShadows">Blue Curve Shadows [range -100..100].</param>
    /// <param name="curvesCurveBlueMidtones">Blue Curve Midtones [range -100..100].</param>
    /// <param name="curvesCurveBlueHighlights">Blue Curve Highlights [range -100..100].</param>
    /// <param name="colorWheelsShadowsWheel">Shadows.</param>
    /// <param name="colorWheelsMidtonesWheel">Midtones.</param>
    /// <param name="colorWheelsHighlightsWheel">Highlights.</param>
    /// <param name="hslSecondaryKeyHueEnabled">H.</param>
    /// <param name="hslSecondaryKeyHueCenter">Hue Center.</param>
    /// <param name="hslSecondaryKeyHueRange">Hue Range [range 0..180].</param>
    /// <param name="hslSecondaryKeyHueSoftness">Hue Softness [range 0..180].</param>
    /// <param name="hslSecondaryKeySaturationEnabled">S.</param>
    /// <param name="hslSecondaryKeySaturationLow">Saturation Low [range 0..100].</param>
    /// <param name="hslSecondaryKeySaturationHigh">Saturation High [range 0..100].</param>
    /// <param name="hslSecondaryKeySaturationSoftness">Saturation Softness [range 0..100].</param>
    /// <param name="hslSecondaryKeyLightnessEnabled">L.</param>
    /// <param name="hslSecondaryKeyLightnessLow">Lightness Low [range 0..100].</param>
    /// <param name="hslSecondaryKeyLightnessHigh">Lightness High [range 0..100].</param>
    /// <param name="hslSecondaryKeyLightnessSoftness">Lightness Softness [range 0..100].</param>
    /// <param name="hslSecondaryKeyShowMask">Show Mask.</param>
    /// <param name="hslSecondaryKeyMaskStyle">Mask Style (0: Color/Gray, 1: Color/Black, 2: White/Black).</param>
    /// <param name="hslSecondaryKeyInvertMask">Invert Mask.</param>
    /// <param name="hslSecondaryRefineDenoise">Denoise [range 0..100].</param>
    /// <param name="hslSecondaryRefineBlur">Blur [range 0..1000].</param>
    /// <param name="hslSecondaryCorrectionCorrectionWheel">Correction.</param>
    /// <param name="hslSecondaryCorrectionTemperature">Temperature [range -300..300].</param>
    /// <param name="hslSecondaryCorrectionTint">Tint [range -300..300].</param>
    /// <param name="hslSecondaryCorrectionContrast">Contrast [range -150..150].</param>
    /// <param name="hslSecondaryCorrectionSharpen">Sharpen [range -100..100].</param>
    /// <param name="hslSecondaryCorrectionSaturation">Saturation [range 0..300].</param>
    /// <param name="vignetteVignetteAmount">Amount [range -5..5].</param>
    /// <param name="vignetteVignetteMidpoint">Midpoint [range 0..100].</param>
    /// <param name="vignetteVignetteRoundness">Roundness [range -100..100].</param>
    /// <param name="vignetteVignetteFeather">Feather [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorGrading(bool? highDynamicRange, int? basicCorrectionInputLut, string basicCorrectionInputLutFile, double? basicCorrectionWhiteBalanceTemperature, double? basicCorrectionWhiteBalanceTint, double? basicCorrectionToneExposure, double? basicCorrectionToneContrast, double? basicCorrectionToneHighlights, double? basicCorrectionToneShadows, double? basicCorrectionToneWhites, double? basicCorrectionToneBlacks, double? basicCorrectionToneHdrWhite, double? basicCorrectionToneHdrSpecular, double? basicCorrectionSaturation, int? creativeLook, string creativeLookFile, double? creativeLookIntensity, double? creativeAdjustmentsFadedFilm, double? creativeAdjustmentsSharpen, double? creativeAdjustmentsVibrance, double? creativeAdjustmentsCreativeSaturation, Model.Color4 creativeAdjustmentsShadowTint, Model.Color4 creativeAdjustmentsHighlightTint, double? creativeAdjustmentsTintBalance, double? curvesCurveMasterShadows, double? curvesCurveMasterMidtones, double? curvesCurveMasterHighlights, double? curvesCurveRedShadows, double? curvesCurveRedMidtones, double? curvesCurveRedHighlights, double? curvesCurveGreenShadows, double? curvesCurveGreenMidtones, double? curvesCurveGreenHighlights, double? curvesCurveBlueShadows, double? curvesCurveBlueMidtones, double? curvesCurveBlueHighlights, Model.Color4 colorWheelsShadowsWheel, Model.Color4 colorWheelsMidtonesWheel, Model.Color4 colorWheelsHighlightsWheel, bool? hslSecondaryKeyHueEnabled, double? hslSecondaryKeyHueCenter, double? hslSecondaryKeyHueRange, double? hslSecondaryKeyHueSoftness, bool? hslSecondaryKeySaturationEnabled, double? hslSecondaryKeySaturationLow, double? hslSecondaryKeySaturationHigh, double? hslSecondaryKeySaturationSoftness, bool? hslSecondaryKeyLightnessEnabled, double? hslSecondaryKeyLightnessLow, double? hslSecondaryKeyLightnessHigh, double? hslSecondaryKeyLightnessSoftness, bool? hslSecondaryKeyShowMask, int? hslSecondaryKeyMaskStyle, bool? hslSecondaryKeyInvertMask, double? hslSecondaryRefineDenoise, double? hslSecondaryRefineBlur, Model.Color4 hslSecondaryCorrectionCorrectionWheel, double? hslSecondaryCorrectionTemperature, double? hslSecondaryCorrectionTint, double? hslSecondaryCorrectionContrast, double? hslSecondaryCorrectionSharpen, double? hslSecondaryCorrectionSaturation, double? vignetteVignetteAmount, double? vignetteVignetteMidpoint, double? vignetteVignetteRoundness, double? vignetteVignetteFeather) =>
        CreateColorGrading(new CreateColorGradingOptions { HighDynamicRange = highDynamicRange, BasicCorrectionInputLut = basicCorrectionInputLut, BasicCorrectionInputLutFile = basicCorrectionInputLutFile, BasicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature, BasicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint, BasicCorrectionToneExposure = basicCorrectionToneExposure, BasicCorrectionToneContrast = basicCorrectionToneContrast, BasicCorrectionToneHighlights = basicCorrectionToneHighlights, BasicCorrectionToneShadows = basicCorrectionToneShadows, BasicCorrectionToneWhites = basicCorrectionToneWhites, BasicCorrectionToneBlacks = basicCorrectionToneBlacks, BasicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite, BasicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular, BasicCorrectionSaturation = basicCorrectionSaturation, CreativeLook = creativeLook, CreativeLookFile = creativeLookFile, CreativeLookIntensity = creativeLookIntensity, CreativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm, CreativeAdjustmentsSharpen = creativeAdjustmentsSharpen, CreativeAdjustmentsVibrance = creativeAdjustmentsVibrance, CreativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation, CreativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint, CreativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint, CreativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance, CurvesCurveMasterShadows = curvesCurveMasterShadows, CurvesCurveMasterMidtones = curvesCurveMasterMidtones, CurvesCurveMasterHighlights = curvesCurveMasterHighlights, CurvesCurveRedShadows = curvesCurveRedShadows, CurvesCurveRedMidtones = curvesCurveRedMidtones, CurvesCurveRedHighlights = curvesCurveRedHighlights, CurvesCurveGreenShadows = curvesCurveGreenShadows, CurvesCurveGreenMidtones = curvesCurveGreenMidtones, CurvesCurveGreenHighlights = curvesCurveGreenHighlights, CurvesCurveBlueShadows = curvesCurveBlueShadows, CurvesCurveBlueMidtones = curvesCurveBlueMidtones, CurvesCurveBlueHighlights = curvesCurveBlueHighlights, ColorWheelsShadowsWheel = colorWheelsShadowsWheel, ColorWheelsMidtonesWheel = colorWheelsMidtonesWheel, ColorWheelsHighlightsWheel = colorWheelsHighlightsWheel, HslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled, HslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter, HslSecondaryKeyHueRange = hslSecondaryKeyHueRange, HslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness, HslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled, HslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow, HslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh, HslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness, HslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled, HslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow, HslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh, HslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness, HslSecondaryKeyShowMask = hslSecondaryKeyShowMask, HslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle, HslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask, HslSecondaryRefineDenoise = hslSecondaryRefineDenoise, HslSecondaryRefineBlur = hslSecondaryRefineBlur, HslSecondaryCorrectionCorrectionWheel = hslSecondaryCorrectionCorrectionWheel, HslSecondaryCorrectionTemperature = hslSecondaryCorrectionTemperature, HslSecondaryCorrectionTint = hslSecondaryCorrectionTint, HslSecondaryCorrectionContrast = hslSecondaryCorrectionContrast, HslSecondaryCorrectionSharpen = hslSecondaryCorrectionSharpen, HslSecondaryCorrectionSaturation = hslSecondaryCorrectionSaturation, VignetteVignetteAmount = vignetteVignetteAmount, VignetteVignetteMidpoint = vignetteVignetteMidpoint, VignetteVignetteRoundness = vignetteVignetteRoundness, VignetteVignetteFeather = vignetteVignetteFeather });

    /// <summary>
    /// Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Grading` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorGrading(CreateColorGradingOptions options) => Api.CreateColorGrading(new Model.CreateColorGradingRequest(basicCorrectionInputLut: options.BasicCorrectionInputLut, basicCorrectionInputLutFile: options.BasicCorrectionInputLutFile, basicCorrectionSaturation: options.BasicCorrectionSaturation, basicCorrectionToneBlacks: options.BasicCorrectionToneBlacks, basicCorrectionToneContrast: options.BasicCorrectionToneContrast, basicCorrectionToneExposure: options.BasicCorrectionToneExposure, basicCorrectionToneHdrSpecular: options.BasicCorrectionToneHdrSpecular, basicCorrectionToneHdrWhite: options.BasicCorrectionToneHdrWhite, basicCorrectionToneHighlights: options.BasicCorrectionToneHighlights, basicCorrectionToneShadows: options.BasicCorrectionToneShadows, basicCorrectionToneWhites: options.BasicCorrectionToneWhites, basicCorrectionWhiteBalanceTemperature: options.BasicCorrectionWhiteBalanceTemperature, basicCorrectionWhiteBalanceTint: options.BasicCorrectionWhiteBalanceTint, colorWheelsHighlightsWheel: options.ColorWheelsHighlightsWheel, colorWheelsMidtonesWheel: options.ColorWheelsMidtonesWheel, colorWheelsShadowsWheel: options.ColorWheelsShadowsWheel, creativeAdjustmentsCreativeSaturation: options.CreativeAdjustmentsCreativeSaturation, creativeAdjustmentsFadedFilm: options.CreativeAdjustmentsFadedFilm, creativeAdjustmentsHighlightTint: options.CreativeAdjustmentsHighlightTint, creativeAdjustmentsShadowTint: options.CreativeAdjustmentsShadowTint, creativeAdjustmentsSharpen: options.CreativeAdjustmentsSharpen, creativeAdjustmentsTintBalance: options.CreativeAdjustmentsTintBalance, creativeAdjustmentsVibrance: options.CreativeAdjustmentsVibrance, creativeLook: options.CreativeLook, creativeLookFile: options.CreativeLookFile, creativeLookIntensity: options.CreativeLookIntensity, curvesCurveBlueHighlights: options.CurvesCurveBlueHighlights, curvesCurveBlueMidtones: options.CurvesCurveBlueMidtones, curvesCurveBlueShadows: options.CurvesCurveBlueShadows, curvesCurveGreenHighlights: options.CurvesCurveGreenHighlights, curvesCurveGreenMidtones: options.CurvesCurveGreenMidtones, curvesCurveGreenShadows: options.CurvesCurveGreenShadows, curvesCurveMasterHighlights: options.CurvesCurveMasterHighlights, curvesCurveMasterMidtones: options.CurvesCurveMasterMidtones, curvesCurveMasterShadows: options.CurvesCurveMasterShadows, curvesCurveRedHighlights: options.CurvesCurveRedHighlights, curvesCurveRedMidtones: options.CurvesCurveRedMidtones, curvesCurveRedShadows: options.CurvesCurveRedShadows, highDynamicRange: options.HighDynamicRange, hslSecondaryCorrectionContrast: options.HslSecondaryCorrectionContrast, hslSecondaryCorrectionCorrectionWheel: options.HslSecondaryCorrectionCorrectionWheel, hslSecondaryCorrectionSaturation: options.HslSecondaryCorrectionSaturation, hslSecondaryCorrectionSharpen: options.HslSecondaryCorrectionSharpen, hslSecondaryCorrectionTemperature: options.HslSecondaryCorrectionTemperature, hslSecondaryCorrectionTint: options.HslSecondaryCorrectionTint, hslSecondaryKeyHueCenter: options.HslSecondaryKeyHueCenter, hslSecondaryKeyHueEnabled: options.HslSecondaryKeyHueEnabled, hslSecondaryKeyHueRange: options.HslSecondaryKeyHueRange, hslSecondaryKeyHueSoftness: options.HslSecondaryKeyHueSoftness, hslSecondaryKeyInvertMask: options.HslSecondaryKeyInvertMask, hslSecondaryKeyLightnessEnabled: options.HslSecondaryKeyLightnessEnabled, hslSecondaryKeyLightnessHigh: options.HslSecondaryKeyLightnessHigh, hslSecondaryKeyLightnessLow: options.HslSecondaryKeyLightnessLow, hslSecondaryKeyLightnessSoftness: options.HslSecondaryKeyLightnessSoftness, hslSecondaryKeyMaskStyle: options.HslSecondaryKeyMaskStyle, hslSecondaryKeySaturationEnabled: options.HslSecondaryKeySaturationEnabled, hslSecondaryKeySaturationHigh: options.HslSecondaryKeySaturationHigh, hslSecondaryKeySaturationLow: options.HslSecondaryKeySaturationLow, hslSecondaryKeySaturationSoftness: options.HslSecondaryKeySaturationSoftness, hslSecondaryKeyShowMask: options.HslSecondaryKeyShowMask, hslSecondaryRefineBlur: options.HslSecondaryRefineBlur, hslSecondaryRefineDenoise: options.HslSecondaryRefineDenoise, vignetteVignetteAmount: options.VignetteVignetteAmount, vignetteVignetteFeather: options.VignetteVignetteFeather, vignetteVignetteMidpoint: options.VignetteVignetteMidpoint, vignetteVignetteRoundness: options.VignetteVignetteRoundness));

    /// <summary>
    /// Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="sourceLayer">Source Layer.</param>
    /// <param name="sampleSource">Sample (0: Average, 1: Median, 2: Brightest, 3: Darkest, 4: Max RGB, 5: Min RGB, 6: Average Alpha, 7: Median Alpha, 8: Max Alpha, 9: Min Alpha).</param>
    /// <param name="clip">Clip [range 0..100].</param>
    /// <param name="stencilOriginalAlpha">Stencil Original Alpha.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="blendingMode">Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Hue, 11: Color, 12: Luminosity).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorLink(int? sourceLayer, int? sampleSource, double? clip, bool? stencilOriginalAlpha, double? opacity, int? blendingMode) =>
        CreateColorLink(new CreateColorLinkOptions { SourceLayer = sourceLayer, SampleSource = sampleSource, Clip = clip, StencilOriginalAlpha = stencilOriginalAlpha, Opacity = opacity, BlendingMode = blendingMode });

    /// <summary>
    /// Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Link` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorLink(CreateColorLinkOptions options) => Api.CreateColorLink(new Model.CreateColorLinkRequest(blendingMode: options.BlendingMode, clip: options.Clip, opacity: options.Opacity, sampleSource: options.SampleSource, sourceLayer: options.SourceLayer, stencilOriginalAlpha: options.StencilOriginalAlpha));

    /// <summary>
    /// Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="shadowsUnbalance">Shadows Unbalance.</param>
    /// <param name="shadowsBalance">Shadows Balance.</param>
    /// <param name="midtonesUnbalance">Midtones Unbalance.</param>
    /// <param name="midtonesBalance">Midtones Balance.</param>
    /// <param name="highlightsUnbalance">Highlights Unbalance.</param>
    /// <param name="highlightsBalance">Highlights Balance.</param>
    /// <param name="pinning">Pinning [range 0..100].</param>
    /// <param name="blendWOriginal">Blend w. Original [range 0..100].</param>
    /// <param name="darks">Darks [range -100..100].</param>
    /// <param name="brights">Brights [range -100..100].</param>
    /// <param name="contrast">Contrast [range -100..100].</param>
    /// <param name="view">View (0: Final Output, 1: Correction).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorNeutralizer(Model.Color4 shadowsUnbalance, Model.Color4 shadowsBalance, Model.Color4 midtonesUnbalance, Model.Color4 midtonesBalance, Model.Color4 highlightsUnbalance, Model.Color4 highlightsBalance, double? pinning, double? blendWOriginal, double? darks, double? brights, double? contrast, int? view) =>
        CreateColorNeutralizer(new CreateColorNeutralizerOptions { ShadowsUnbalance = shadowsUnbalance, ShadowsBalance = shadowsBalance, MidtonesUnbalance = midtonesUnbalance, MidtonesBalance = midtonesBalance, HighlightsUnbalance = highlightsUnbalance, HighlightsBalance = highlightsBalance, Pinning = pinning, BlendWOriginal = blendWOriginal, Darks = darks, Brights = brights, Contrast = contrast, View = view });

    /// <summary>
    /// Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Neutralizer` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorNeutralizer(CreateColorNeutralizerOptions options) => Api.CreateColorNeutralizer(new Model.CreateColorNeutralizerRequest(blendWOriginal: options.BlendWOriginal, brights: options.Brights, contrast: options.Contrast, darks: options.Darks, highlightsBalance: options.HighlightsBalance, highlightsUnbalance: options.HighlightsUnbalance, midtonesBalance: options.MidtonesBalance, midtonesUnbalance: options.MidtonesUnbalance, pinning: options.Pinning, shadowsBalance: options.ShadowsBalance, shadowsUnbalance: options.ShadowsUnbalance, view: options.View));

    /// <summary>
    /// Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="referenceFrame">Reference Frame (s) [range -100000..100000].</param>
    /// <param name="stabilize">Stabilize (0: Brightness, 1: Levels, 2: Curves).</param>
    /// <param name="blackPoint">Black Point.</param>
    /// <param name="midPoint">Mid Point.</param>
    /// <param name="whitePoint">White Point.</param>
    /// <param name="sampleSize">Sample Size [range 1..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorStabilizer(double? referenceFrame, int? stabilize, Model.Vector2 blackPoint, Model.Vector2 midPoint, Model.Vector2 whitePoint, double? sampleSize) =>
        CreateColorStabilizer(new CreateColorStabilizerOptions { ReferenceFrame = referenceFrame, Stabilize = stabilize, BlackPoint = blackPoint, MidPoint = midPoint, WhitePoint = whitePoint, SampleSize = sampleSize });

    /// <summary>
    /// Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Stabilizer` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorStabilizer(CreateColorStabilizerOptions options) => Api.CreateColorStabilizer(new Model.CreateColorStabilizerRequest(blackPoint: options.BlackPoint, midPoint: options.MidPoint, referenceFrame: options.ReferenceFrame, sampleSize: options.SampleSize, stabilize: options.Stabilize, whitePoint: options.WhitePoint));

    /// <summary>
    /// Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="inputPhaseMode">Get Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).</param>
    /// <param name="inputPhaseAddPhase">Add Phase.</param>
    /// <param name="inputPhaseAddPhaseFrom">Add Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).</param>
    /// <param name="inputPhaseAddMode">Add Mode (0: Wrap, 1: Clamp, 2: Average, 3: Screen).</param>
    /// <param name="inputPhasePhaseShift">Phase Shift.</param>
    /// <param name="outputCycleUsePresetPalette">Use Preset Palette (0: Hue Cycle, 1: Ramp Grayscale, 2: Fire, 3: Ice, 4: Ramp Red, 5: Ramp Green, 6: Ramp Blue, 7: Pastel Cycle, 8: Custom).</param>
    /// <param name="outputCyclePalette">Output Cycle.</param>
    /// <param name="outputCycleCycles">Cycle Repetitions [range 0..100].</param>
    /// <param name="outputCycleInterpolatePalette">Interpolate Palette.</param>
    /// <param name="modifyModify">Modify (0: All, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Red &amp; Green, 9: Green &amp; Blue, 10: Blue &amp; Red, 11: None).</param>
    /// <param name="modifyModifyAlpha">Modify Alpha.</param>
    /// <param name="modifyChangeEmptyPixels">Change Empty Pixels.</param>
    /// <param name="pixelSelectionMatchingColor">Matching Color.</param>
    /// <param name="pixelSelectionMatchingTolerance">Matching Tolerance [range 0..100].</param>
    /// <param name="pixelSelectionMatchingSoftness">Matching Softness [range 0..100].</param>
    /// <param name="pixelSelectionMatchingMode">Matching Mode (0: Off, 1: RGB, 2: Hue, 3: Chroma).</param>
    /// <param name="maskingMaskLayer">Mask Layer.</param>
    /// <param name="maskingMaskingMode">Masking Mode (0: Off, 1: Luminance, 2: Inverted Luminance, 3: Alpha, 4: Inverted Alpha).</param>
    /// <param name="maskingCompositeOverLayer">Composite Over Layer.</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorama(int? inputPhaseMode, int? inputPhaseAddPhase, int? inputPhaseAddPhaseFrom, int? inputPhaseAddMode, double? inputPhasePhaseShift, int? outputCycleUsePresetPalette, string outputCyclePalette, double? outputCycleCycles, bool? outputCycleInterpolatePalette, int? modifyModify, bool? modifyModifyAlpha, bool? modifyChangeEmptyPixels, Model.Color4 pixelSelectionMatchingColor, double? pixelSelectionMatchingTolerance, double? pixelSelectionMatchingSoftness, int? pixelSelectionMatchingMode, int? maskingMaskLayer, int? maskingMaskingMode, bool? maskingCompositeOverLayer, double? blend) =>
        CreateColorama(new CreateColoramaOptions { InputPhaseMode = inputPhaseMode, InputPhaseAddPhase = inputPhaseAddPhase, InputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom, InputPhaseAddMode = inputPhaseAddMode, InputPhasePhaseShift = inputPhasePhaseShift, OutputCycleUsePresetPalette = outputCycleUsePresetPalette, OutputCyclePalette = outputCyclePalette, OutputCycleCycles = outputCycleCycles, OutputCycleInterpolatePalette = outputCycleInterpolatePalette, ModifyModify = modifyModify, ModifyModifyAlpha = modifyModifyAlpha, ModifyChangeEmptyPixels = modifyChangeEmptyPixels, PixelSelectionMatchingColor = pixelSelectionMatchingColor, PixelSelectionMatchingTolerance = pixelSelectionMatchingTolerance, PixelSelectionMatchingSoftness = pixelSelectionMatchingSoftness, PixelSelectionMatchingMode = pixelSelectionMatchingMode, MaskingMaskLayer = maskingMaskLayer, MaskingMaskingMode = maskingMaskingMode, MaskingCompositeOverLayer = maskingCompositeOverLayer, Blend = blend });

    /// <summary>
    /// Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Colorama` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorama(CreateColoramaOptions options) => Api.CreateColorama(new Model.CreateColoramaRequest(blend: options.Blend, inputPhaseAddMode: options.InputPhaseAddMode, inputPhaseAddPhase: options.InputPhaseAddPhase, inputPhaseAddPhaseFrom: options.InputPhaseAddPhaseFrom, inputPhaseMode: options.InputPhaseMode, inputPhasePhaseShift: options.InputPhasePhaseShift, maskingCompositeOverLayer: options.MaskingCompositeOverLayer, maskingMaskLayer: options.MaskingMaskLayer, maskingMaskingMode: options.MaskingMaskingMode, modifyChangeEmptyPixels: options.ModifyChangeEmptyPixels, modifyModify: options.ModifyModify, modifyModifyAlpha: options.ModifyModifyAlpha, outputCycleCycles: options.OutputCycleCycles, outputCycleInterpolatePalette: options.OutputCycleInterpolatePalette, outputCyclePalette: options.OutputCyclePalette, outputCycleUsePresetPalette: options.OutputCycleUsePresetPalette, pixelSelectionMatchingColor: options.PixelSelectionMatchingColor, pixelSelectionMatchingMode: options.PixelSelectionMatchingMode, pixelSelectionMatchingSoftness: options.PixelSelectionMatchingSoftness, pixelSelectionMatchingTolerance: options.PixelSelectionMatchingTolerance));

    /// <summary>
    /// Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="k1">Top Left [range -100..100].</param>
    /// <param name="k2">Top [range -100..100].</param>
    /// <param name="k3">Top Right [range -100..100].</param>
    /// <param name="k4">Left [range -100..100].</param>
    /// <param name="k5">Center [range -100..100].</param>
    /// <param name="k6">Right [range -100..100].</param>
    /// <param name="k7">Bottom Left [range -100..100].</param>
    /// <param name="k8">Bottom [range -100..100].</param>
    /// <param name="k9">Bottom Right [range -100..100].</param>
    /// <param name="scale">Scale [range -100..100].</param>
    /// <param name="offset">Offset [range -1..1].</param>
    /// <param name="absolute">Absolute Value.</param>
    /// <param name="blendWithOriginal">Blend w. Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateConvolutionKernel(double? k1, double? k2, double? k3, double? k4, double? k5, double? k6, double? k7, double? k8, double? k9, double? scale, double? offset, bool? absolute, double? blendWithOriginal) =>
        CreateConvolutionKernel(new CreateConvolutionKernelOptions { K1 = k1, K2 = k2, K3 = k3, K4 = k4, K5 = k5, K6 = k6, K7 = k7, K8 = k8, K9 = k9, Scale = scale, Offset = offset, Absolute = absolute, BlendWithOriginal = blendWithOriginal });

    /// <summary>
    /// Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Convolution Kernel` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateConvolutionKernel(CreateConvolutionKernelOptions options) => Api.CreateConvolutionKernel(new Model.CreateConvolutionKernelRequest(absolute: options.Absolute, blendWithOriginal: options.BlendWithOriginal, k1: options.K1, k2: options.K2, k3: options.K3, k4: options.K4, k5: options.K5, k6: options.K6, k7: options.K7, k8: options.K8, k9: options.K9, offset: options.Offset, scale: options.Scale));

    /// <summary>
    /// Create a configured `Curves` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCurves() => Api.CreateCurves(new { });

    /// <summary>
    /// Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="style">Equalize (0: RGB, 1: Brightness, 2: Photoshop Style).</param>
    /// <param name="amount">Amount to Equalize [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEqualize(int? style, double? amount) =>
        CreateEqualize(new CreateEqualizeOptions { Style = style, Amount = amount });

    /// <summary>
    /// Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Equalize` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEqualize(CreateEqualizeOptions options) => Api.CreateEqualize(new Model.CreateEqualizeRequest(amount: options.Amount, style: options.Style));

    /// <summary>
    /// Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="channels">Channels (0: Master, 1: Individual Channels).</param>
    /// <param name="masterExposure">Exposure [range -100..100].</param>
    /// <param name="masterOffset">Offset [range -2..2].</param>
    /// <param name="masterGamma">Gamma Correction [range 0.1..10].</param>
    /// <param name="redRedExposure">Exposure [range -100..100].</param>
    /// <param name="redRedOffset">Offset [range -2..2].</param>
    /// <param name="redRedGamma">Gamma Correction [range 0.1..10].</param>
    /// <param name="greenGreenExposure">Exposure [range -100..100].</param>
    /// <param name="greenGreenOffset">Offset [range -2..2].</param>
    /// <param name="greenGreenGamma">Gamma Correction [range 0.1..10].</param>
    /// <param name="blueBlueExposure">Exposure [range -100..100].</param>
    /// <param name="blueBlueOffset">Offset [range -2..2].</param>
    /// <param name="blueBlueGamma">Gamma Correction [range 0.1..10].</param>
    /// <param name="bypassLinearLight">Bypass Linear Light Conversion.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateExposure(int? channels, double? masterExposure, double? masterOffset, double? masterGamma, double? redRedExposure, double? redRedOffset, double? redRedGamma, double? greenGreenExposure, double? greenGreenOffset, double? greenGreenGamma, double? blueBlueExposure, double? blueBlueOffset, double? blueBlueGamma, bool? bypassLinearLight) =>
        CreateExposure(new CreateExposureOptions { Channels = channels, MasterExposure = masterExposure, MasterOffset = masterOffset, MasterGamma = masterGamma, RedRedExposure = redRedExposure, RedRedOffset = redRedOffset, RedRedGamma = redRedGamma, GreenGreenExposure = greenGreenExposure, GreenGreenOffset = greenGreenOffset, GreenGreenGamma = greenGreenGamma, BlueBlueExposure = blueBlueExposure, BlueBlueOffset = blueBlueOffset, BlueBlueGamma = blueBlueGamma, BypassLinearLight = bypassLinearLight });

    /// <summary>
    /// Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Exposure` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateExposure(CreateExposureOptions options) => Api.CreateExposure(new Model.CreateExposureRequest(blueBlueExposure: options.BlueBlueExposure, blueBlueGamma: options.BlueBlueGamma, blueBlueOffset: options.BlueBlueOffset, bypassLinearLight: options.BypassLinearLight, channels: options.Channels, greenGreenExposure: options.GreenGreenExposure, greenGreenGamma: options.GreenGreenGamma, greenGreenOffset: options.GreenGreenOffset, masterExposure: options.MasterExposure, masterGamma: options.MasterGamma, masterOffset: options.MasterOffset, redRedExposure: options.RedRedExposure, redRedGamma: options.RedRedGamma, redRedOffset: options.RedRedOffset));

    /// <summary>
    /// Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="blackStretch">Black Stretch [range 0..4].</param>
    /// <param name="redGamma">Red Gamma [range 0.1..10].</param>
    /// <param name="redPedestal">Red Pedestal [range -2..2].</param>
    /// <param name="redGain">Red Gain [range 0..4].</param>
    /// <param name="greenGamma">Green Gamma [range 0.1..10].</param>
    /// <param name="greenPedestal">Green Pedestal [range -2..2].</param>
    /// <param name="greenGain">Green Gain [range 0..4].</param>
    /// <param name="blueGamma">Blue Gamma [range 0.1..10].</param>
    /// <param name="bluePedestal">Blue Pedestal [range -2..2].</param>
    /// <param name="blueGain">Blue Gain [range 0..4].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGammaPedestalGain(double? blackStretch, double? redGamma, double? redPedestal, double? redGain, double? greenGamma, double? greenPedestal, double? greenGain, double? blueGamma, double? bluePedestal, double? blueGain) =>
        CreateGammaPedestalGain(new CreateGammaPedestalGainOptions { BlackStretch = blackStretch, RedGamma = redGamma, RedPedestal = redPedestal, RedGain = redGain, GreenGamma = greenGamma, GreenPedestal = greenPedestal, GreenGain = greenGain, BlueGamma = blueGamma, BluePedestal = bluePedestal, BlueGain = blueGain });

    /// <summary>
    /// Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Gamma/Pedestal/Gain` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGammaPedestalGain(CreateGammaPedestalGainOptions options) => Api.CreateGammaPedestalGain(new Model.CreateGammaPedestalGainRequest(blackStretch: options.BlackStretch, blueGain: options.BlueGain, blueGamma: options.BlueGamma, bluePedestal: options.BluePedestal, greenGain: options.GreenGain, greenGamma: options.GreenGamma, greenPedestal: options.GreenPedestal, redGain: options.RedGain, redGamma: options.RedGamma, redPedestal: options.RedPedestal));

    /// <summary>
    /// Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="channelControl">Channel Control (0: Master, 1: Reds, 2: Yellows, 3: Greens, 4: Cyans, 5: Blues, 6: Magentas).</param>
    /// <param name="hue">Master Hue.</param>
    /// <param name="saturation">Master Saturation [range -100..100].</param>
    /// <param name="lightness">Master Lightness [range -100..100].</param>
    /// <param name="redsHue">Red Hue.</param>
    /// <param name="redsSaturation">Red Saturation [range -100..100].</param>
    /// <param name="redsLightness">Red Lightness [range -100..100].</param>
    /// <param name="redsRangeStart">Red Range Start [range -360..720].</param>
    /// <param name="redsRangeEnd">Red Range End [range -360..720].</param>
    /// <param name="redsStartFalloff">Red Start Falloff [range 0..180].</param>
    /// <param name="redsEndFalloff">Red End Falloff [range 0..180].</param>
    /// <param name="yellowsHue">Yellow Hue.</param>
    /// <param name="yellowsSaturation">Yellow Saturation [range -100..100].</param>
    /// <param name="yellowsLightness">Yellow Lightness [range -100..100].</param>
    /// <param name="yellowsRangeStart">Yellow Range Start [range -360..720].</param>
    /// <param name="yellowsRangeEnd">Yellow Range End [range -360..720].</param>
    /// <param name="yellowsStartFalloff">Yellow Start Falloff [range 0..180].</param>
    /// <param name="yellowsEndFalloff">Yellow End Falloff [range 0..180].</param>
    /// <param name="greensHue">Green Hue.</param>
    /// <param name="greensSaturation">Green Saturation [range -100..100].</param>
    /// <param name="greensLightness">Green Lightness [range -100..100].</param>
    /// <param name="greensRangeStart">Green Range Start [range -360..720].</param>
    /// <param name="greensRangeEnd">Green Range End [range -360..720].</param>
    /// <param name="greensStartFalloff">Green Start Falloff [range 0..180].</param>
    /// <param name="greensEndFalloff">Green End Falloff [range 0..180].</param>
    /// <param name="cyansHue">Cyan Hue.</param>
    /// <param name="cyansSaturation">Cyan Saturation [range -100..100].</param>
    /// <param name="cyansLightness">Cyan Lightness [range -100..100].</param>
    /// <param name="cyansRangeStart">Cyan Range Start [range -360..720].</param>
    /// <param name="cyansRangeEnd">Cyan Range End [range -360..720].</param>
    /// <param name="cyansStartFalloff">Cyan Start Falloff [range 0..180].</param>
    /// <param name="cyansEndFalloff">Cyan End Falloff [range 0..180].</param>
    /// <param name="bluesHue">Blue Hue.</param>
    /// <param name="bluesSaturation">Blue Saturation [range -100..100].</param>
    /// <param name="bluesLightness">Blue Lightness [range -100..100].</param>
    /// <param name="bluesRangeStart">Blue Range Start [range -360..720].</param>
    /// <param name="bluesRangeEnd">Blue Range End [range -360..720].</param>
    /// <param name="bluesStartFalloff">Blue Start Falloff [range 0..180].</param>
    /// <param name="bluesEndFalloff">Blue End Falloff [range 0..180].</param>
    /// <param name="magentasHue">Magenta Hue.</param>
    /// <param name="magentasSaturation">Magenta Saturation [range -100..100].</param>
    /// <param name="magentasLightness">Magenta Lightness [range -100..100].</param>
    /// <param name="magentasRangeStart">Magenta Range Start [range -360..720].</param>
    /// <param name="magentasRangeEnd">Magenta Range End [range -360..720].</param>
    /// <param name="magentasStartFalloff">Magenta Start Falloff [range 0..180].</param>
    /// <param name="magentasEndFalloff">Magenta End Falloff [range 0..180].</param>
    /// <param name="colorize">Colorize.</param>
    /// <param name="colorizeHue">Colorize Hue.</param>
    /// <param name="colorizeSaturation">Colorize Saturation [range 0..100].</param>
    /// <param name="colorizeLightness">Colorize Lightness [range -100..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateHueSaturation(int? channelControl, double? hue, double? saturation, double? lightness, double? redsHue, double? redsSaturation, double? redsLightness, double? redsRangeStart, double? redsRangeEnd, double? redsStartFalloff, double? redsEndFalloff, double? yellowsHue, double? yellowsSaturation, double? yellowsLightness, double? yellowsRangeStart, double? yellowsRangeEnd, double? yellowsStartFalloff, double? yellowsEndFalloff, double? greensHue, double? greensSaturation, double? greensLightness, double? greensRangeStart, double? greensRangeEnd, double? greensStartFalloff, double? greensEndFalloff, double? cyansHue, double? cyansSaturation, double? cyansLightness, double? cyansRangeStart, double? cyansRangeEnd, double? cyansStartFalloff, double? cyansEndFalloff, double? bluesHue, double? bluesSaturation, double? bluesLightness, double? bluesRangeStart, double? bluesRangeEnd, double? bluesStartFalloff, double? bluesEndFalloff, double? magentasHue, double? magentasSaturation, double? magentasLightness, double? magentasRangeStart, double? magentasRangeEnd, double? magentasStartFalloff, double? magentasEndFalloff, bool? colorize, double? colorizeHue, double? colorizeSaturation, double? colorizeLightness) =>
        CreateHueSaturation(new CreateHueSaturationOptions { ChannelControl = channelControl, Hue = hue, Saturation = saturation, Lightness = lightness, RedsHue = redsHue, RedsSaturation = redsSaturation, RedsLightness = redsLightness, RedsRangeStart = redsRangeStart, RedsRangeEnd = redsRangeEnd, RedsStartFalloff = redsStartFalloff, RedsEndFalloff = redsEndFalloff, YellowsHue = yellowsHue, YellowsSaturation = yellowsSaturation, YellowsLightness = yellowsLightness, YellowsRangeStart = yellowsRangeStart, YellowsRangeEnd = yellowsRangeEnd, YellowsStartFalloff = yellowsStartFalloff, YellowsEndFalloff = yellowsEndFalloff, GreensHue = greensHue, GreensSaturation = greensSaturation, GreensLightness = greensLightness, GreensRangeStart = greensRangeStart, GreensRangeEnd = greensRangeEnd, GreensStartFalloff = greensStartFalloff, GreensEndFalloff = greensEndFalloff, CyansHue = cyansHue, CyansSaturation = cyansSaturation, CyansLightness = cyansLightness, CyansRangeStart = cyansRangeStart, CyansRangeEnd = cyansRangeEnd, CyansStartFalloff = cyansStartFalloff, CyansEndFalloff = cyansEndFalloff, BluesHue = bluesHue, BluesSaturation = bluesSaturation, BluesLightness = bluesLightness, BluesRangeStart = bluesRangeStart, BluesRangeEnd = bluesRangeEnd, BluesStartFalloff = bluesStartFalloff, BluesEndFalloff = bluesEndFalloff, MagentasHue = magentasHue, MagentasSaturation = magentasSaturation, MagentasLightness = magentasLightness, MagentasRangeStart = magentasRangeStart, MagentasRangeEnd = magentasRangeEnd, MagentasStartFalloff = magentasStartFalloff, MagentasEndFalloff = magentasEndFalloff, Colorize = colorize, ColorizeHue = colorizeHue, ColorizeSaturation = colorizeSaturation, ColorizeLightness = colorizeLightness });

    /// <summary>
    /// Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Hue/Saturation` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateHueSaturation(CreateHueSaturationOptions options) => Api.CreateHueSaturation(new Model.CreateHueSaturationRequest(bluesEndFalloff: options.BluesEndFalloff, bluesHue: options.BluesHue, bluesLightness: options.BluesLightness, bluesRangeEnd: options.BluesRangeEnd, bluesRangeStart: options.BluesRangeStart, bluesSaturation: options.BluesSaturation, bluesStartFalloff: options.BluesStartFalloff, channelControl: options.ChannelControl, colorize: options.Colorize, colorizeHue: options.ColorizeHue, colorizeLightness: options.ColorizeLightness, colorizeSaturation: options.ColorizeSaturation, cyansEndFalloff: options.CyansEndFalloff, cyansHue: options.CyansHue, cyansLightness: options.CyansLightness, cyansRangeEnd: options.CyansRangeEnd, cyansRangeStart: options.CyansRangeStart, cyansSaturation: options.CyansSaturation, cyansStartFalloff: options.CyansStartFalloff, greensEndFalloff: options.GreensEndFalloff, greensHue: options.GreensHue, greensLightness: options.GreensLightness, greensRangeEnd: options.GreensRangeEnd, greensRangeStart: options.GreensRangeStart, greensSaturation: options.GreensSaturation, greensStartFalloff: options.GreensStartFalloff, hue: options.Hue, lightness: options.Lightness, magentasEndFalloff: options.MagentasEndFalloff, magentasHue: options.MagentasHue, magentasLightness: options.MagentasLightness, magentasRangeEnd: options.MagentasRangeEnd, magentasRangeStart: options.MagentasRangeStart, magentasSaturation: options.MagentasSaturation, magentasStartFalloff: options.MagentasStartFalloff, redsEndFalloff: options.RedsEndFalloff, redsHue: options.RedsHue, redsLightness: options.RedsLightness, redsRangeEnd: options.RedsRangeEnd, redsRangeStart: options.RedsRangeStart, redsSaturation: options.RedsSaturation, redsStartFalloff: options.RedsStartFalloff, saturation: options.Saturation, yellowsEndFalloff: options.YellowsEndFalloff, yellowsHue: options.YellowsHue, yellowsLightness: options.YellowsLightness, yellowsRangeEnd: options.YellowsRangeEnd, yellowsRangeStart: options.YellowsRangeStart, yellowsSaturation: options.YellowsSaturation, yellowsStartFalloff: options.YellowsStartFalloff));

    /// <summary>
    /// Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="amount">Amount to Decolor [range 0..100].</param>
    /// <param name="color">Color To Leave.</param>
    /// <param name="tolerance">Tolerance [range 0..100].</param>
    /// <param name="edgeSoftness">Edge Softness [range 0..100].</param>
    /// <param name="matchColors">Match Colors (0: Using RGB, 1: Using Hue).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLeaveColor(double? amount, Model.Color4 color, double? tolerance, double? edgeSoftness, int? matchColors) =>
        CreateLeaveColor(new CreateLeaveColorOptions { Amount = amount, Color = color, Tolerance = tolerance, EdgeSoftness = edgeSoftness, MatchColors = matchColors });

    /// <summary>
    /// Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Leave Color` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLeaveColor(CreateLeaveColorOptions options) => Api.CreateLeaveColor(new Model.CreateLeaveColorRequest(amount: options.Amount, color: options.Color, edgeSoftness: options.EdgeSoftness, matchColors: options.MatchColors, tolerance: options.Tolerance));

    /// <summary>
    /// Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="channel">Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha).</param>
    /// <param name="inBlack">Input Black [range -1..2].</param>
    /// <param name="inWhite">Input White [range -1..2].</param>
    /// <param name="gamma">Gamma [range 0.1..10].</param>
    /// <param name="outBlack">Output Black [range -1..2].</param>
    /// <param name="outWhite">Output White [range -1..2].</param>
    /// <param name="clipToOutputBlack">Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <param name="clipToOutputWhite">Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <param name="redInBlack">Red Input Black [range -1..2].</param>
    /// <param name="redInWhite">Red Input White [range -1..2].</param>
    /// <param name="redGamma">Red Gamma [range 0.1..10].</param>
    /// <param name="redOutBlack">Red Output Black [range -1..2].</param>
    /// <param name="redOutWhite">Red Output White [range -1..2].</param>
    /// <param name="redClipToOutputBlack">Red Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <param name="redClipToOutputWhite">Red Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <param name="greenInBlack">Green Input Black [range -1..2].</param>
    /// <param name="greenInWhite">Green Input White [range -1..2].</param>
    /// <param name="greenGamma">Green Gamma [range 0.1..10].</param>
    /// <param name="greenOutBlack">Green Output Black [range -1..2].</param>
    /// <param name="greenOutWhite">Green Output White [range -1..2].</param>
    /// <param name="greenClipToOutputBlack">Green Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <param name="greenClipToOutputWhite">Green Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <param name="blueInBlack">Blue Input Black [range -1..2].</param>
    /// <param name="blueInWhite">Blue Input White [range -1..2].</param>
    /// <param name="blueGamma">Blue Gamma [range 0.1..10].</param>
    /// <param name="blueOutBlack">Blue Output Black [range -1..2].</param>
    /// <param name="blueOutWhite">Blue Output White [range -1..2].</param>
    /// <param name="blueClipToOutputBlack">Blue Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <param name="blueClipToOutputWhite">Blue Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <param name="alphaInBlack">Alpha Input Black [range -1..2].</param>
    /// <param name="alphaInWhite">Alpha Input White [range -1..2].</param>
    /// <param name="alphaGamma">Alpha Gamma [range 0.1..10].</param>
    /// <param name="alphaOutBlack">Alpha Output Black [range -1..2].</param>
    /// <param name="alphaOutWhite">Alpha Output White [range -1..2].</param>
    /// <param name="alphaClipToOutputBlack">Alpha Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <param name="alphaClipToOutputWhite">Alpha Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLevels(int? channel, double? inBlack, double? inWhite, double? gamma, double? outBlack, double? outWhite, int? clipToOutputBlack, int? clipToOutputWhite, double? redInBlack, double? redInWhite, double? redGamma, double? redOutBlack, double? redOutWhite, int? redClipToOutputBlack, int? redClipToOutputWhite, double? greenInBlack, double? greenInWhite, double? greenGamma, double? greenOutBlack, double? greenOutWhite, int? greenClipToOutputBlack, int? greenClipToOutputWhite, double? blueInBlack, double? blueInWhite, double? blueGamma, double? blueOutBlack, double? blueOutWhite, int? blueClipToOutputBlack, int? blueClipToOutputWhite, double? alphaInBlack, double? alphaInWhite, double? alphaGamma, double? alphaOutBlack, double? alphaOutWhite, int? alphaClipToOutputBlack, int? alphaClipToOutputWhite) =>
        CreateLevels(new CreateLevelsOptions { Channel = channel, InBlack = inBlack, InWhite = inWhite, Gamma = gamma, OutBlack = outBlack, OutWhite = outWhite, ClipToOutputBlack = clipToOutputBlack, ClipToOutputWhite = clipToOutputWhite, RedInBlack = redInBlack, RedInWhite = redInWhite, RedGamma = redGamma, RedOutBlack = redOutBlack, RedOutWhite = redOutWhite, RedClipToOutputBlack = redClipToOutputBlack, RedClipToOutputWhite = redClipToOutputWhite, GreenInBlack = greenInBlack, GreenInWhite = greenInWhite, GreenGamma = greenGamma, GreenOutBlack = greenOutBlack, GreenOutWhite = greenOutWhite, GreenClipToOutputBlack = greenClipToOutputBlack, GreenClipToOutputWhite = greenClipToOutputWhite, BlueInBlack = blueInBlack, BlueInWhite = blueInWhite, BlueGamma = blueGamma, BlueOutBlack = blueOutBlack, BlueOutWhite = blueOutWhite, BlueClipToOutputBlack = blueClipToOutputBlack, BlueClipToOutputWhite = blueClipToOutputWhite, AlphaInBlack = alphaInBlack, AlphaInWhite = alphaInWhite, AlphaGamma = alphaGamma, AlphaOutBlack = alphaOutBlack, AlphaOutWhite = alphaOutWhite, AlphaClipToOutputBlack = alphaClipToOutputBlack, AlphaClipToOutputWhite = alphaClipToOutputWhite });

    /// <summary>
    /// Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Levels` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLevels(CreateLevelsOptions options) => Api.CreateLevels(new Model.CreateLevelsRequest(alphaClipToOutputBlack: options.AlphaClipToOutputBlack, alphaClipToOutputWhite: options.AlphaClipToOutputWhite, alphaGamma: options.AlphaGamma, alphaInBlack: options.AlphaInBlack, alphaInWhite: options.AlphaInWhite, alphaOutBlack: options.AlphaOutBlack, alphaOutWhite: options.AlphaOutWhite, blueClipToOutputBlack: options.BlueClipToOutputBlack, blueClipToOutputWhite: options.BlueClipToOutputWhite, blueGamma: options.BlueGamma, blueInBlack: options.BlueInBlack, blueInWhite: options.BlueInWhite, blueOutBlack: options.BlueOutBlack, blueOutWhite: options.BlueOutWhite, channel: options.Channel, clipToOutputBlack: options.ClipToOutputBlack, clipToOutputWhite: options.ClipToOutputWhite, gamma: options.Gamma, greenClipToOutputBlack: options.GreenClipToOutputBlack, greenClipToOutputWhite: options.GreenClipToOutputWhite, greenGamma: options.GreenGamma, greenInBlack: options.GreenInBlack, greenInWhite: options.GreenInWhite, greenOutBlack: options.GreenOutBlack, greenOutWhite: options.GreenOutWhite, inBlack: options.InBlack, inWhite: options.InWhite, outBlack: options.OutBlack, outWhite: options.OutWhite, redClipToOutputBlack: options.RedClipToOutputBlack, redClipToOutputWhite: options.RedClipToOutputWhite, redGamma: options.RedGamma, redInBlack: options.RedInBlack, redInWhite: options.RedInWhite, redOutBlack: options.RedOutBlack, redOutWhite: options.RedOutWhite));

    /// <summary>
    /// Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="rgbRgbInBlack">Input Black [range -10000..10000].</param>
    /// <param name="rgbRgbInWhite">Input White [range -10000..10000].</param>
    /// <param name="rgbRgbGamma">Gamma [range 0..10].</param>
    /// <param name="rgbRgbOutBlack">Output Black [range -10000..10000].</param>
    /// <param name="rgbRgbOutWhite">Output White [range -10000..10000].</param>
    /// <param name="redRedInBlack">Red Input Black [range -10000..10000].</param>
    /// <param name="redRedInWhite">Red Input White [range -10000..10000].</param>
    /// <param name="redRedGamma">Red Gamma [range 0..10].</param>
    /// <param name="redRedOutBlack">Red Output Black [range -10000..10000].</param>
    /// <param name="redRedOutWhite">Red Output White [range -10000..10000].</param>
    /// <param name="greenGreenInBlack">Green Input Black [range -10000..10000].</param>
    /// <param name="greenGreenInWhite">Green Input White [range -10000..10000].</param>
    /// <param name="greenGreenGamma">Green Gamma [range 0..10].</param>
    /// <param name="greenGreenOutBlack">Green Output Black [range -10000..10000].</param>
    /// <param name="greenGreenOutWhite">Green Output White [range -10000..10000].</param>
    /// <param name="blueBlueInBlack">Blue Input Black [range -10000..10000].</param>
    /// <param name="blueBlueInWhite">Blue Input White [range -10000..10000].</param>
    /// <param name="blueBlueGamma">Blue Gamma [range 0..10].</param>
    /// <param name="blueBlueOutBlack">Blue Output Black [range -10000..10000].</param>
    /// <param name="blueBlueOutWhite">Blue Output White [range -10000..10000].</param>
    /// <param name="alphaAlphaInBlack">Alpha Input Black [range -10000..10000].</param>
    /// <param name="alphaAlphaInWhite">Alpha Input White [range -10000..10000].</param>
    /// <param name="alphaAlphaGamma">Alpha Gamma [range 0..10].</param>
    /// <param name="alphaAlphaOutBlack">Alpha Output Black [range -10000..10000].</param>
    /// <param name="alphaAlphaOutWhite">Alpha Output White [range -10000..10000].</param>
    /// <param name="clipToOutputBlack">Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <param name="clipToOutputWhite">Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLevelsIndividualControls(double? rgbRgbInBlack, double? rgbRgbInWhite, double? rgbRgbGamma, double? rgbRgbOutBlack, double? rgbRgbOutWhite, double? redRedInBlack, double? redRedInWhite, double? redRedGamma, double? redRedOutBlack, double? redRedOutWhite, double? greenGreenInBlack, double? greenGreenInWhite, double? greenGreenGamma, double? greenGreenOutBlack, double? greenGreenOutWhite, double? blueBlueInBlack, double? blueBlueInWhite, double? blueBlueGamma, double? blueBlueOutBlack, double? blueBlueOutWhite, double? alphaAlphaInBlack, double? alphaAlphaInWhite, double? alphaAlphaGamma, double? alphaAlphaOutBlack, double? alphaAlphaOutWhite, int? clipToOutputBlack, int? clipToOutputWhite) =>
        CreateLevelsIndividualControls(new CreateLevelsIndividualControlsOptions { RgbRgbInBlack = rgbRgbInBlack, RgbRgbInWhite = rgbRgbInWhite, RgbRgbGamma = rgbRgbGamma, RgbRgbOutBlack = rgbRgbOutBlack, RgbRgbOutWhite = rgbRgbOutWhite, RedRedInBlack = redRedInBlack, RedRedInWhite = redRedInWhite, RedRedGamma = redRedGamma, RedRedOutBlack = redRedOutBlack, RedRedOutWhite = redRedOutWhite, GreenGreenInBlack = greenGreenInBlack, GreenGreenInWhite = greenGreenInWhite, GreenGreenGamma = greenGreenGamma, GreenGreenOutBlack = greenGreenOutBlack, GreenGreenOutWhite = greenGreenOutWhite, BlueBlueInBlack = blueBlueInBlack, BlueBlueInWhite = blueBlueInWhite, BlueBlueGamma = blueBlueGamma, BlueBlueOutBlack = blueBlueOutBlack, BlueBlueOutWhite = blueBlueOutWhite, AlphaAlphaInBlack = alphaAlphaInBlack, AlphaAlphaInWhite = alphaAlphaInWhite, AlphaAlphaGamma = alphaAlphaGamma, AlphaAlphaOutBlack = alphaAlphaOutBlack, AlphaAlphaOutWhite = alphaAlphaOutWhite, ClipToOutputBlack = clipToOutputBlack, ClipToOutputWhite = clipToOutputWhite });

    /// <summary>
    /// Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Levels (Individual Controls)` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLevelsIndividualControls(CreateLevelsIndividualControlsOptions options) => Api.CreateLevelsIndividualControls(new Model.CreateLevelsIndividualControlsRequest(alphaAlphaGamma: options.AlphaAlphaGamma, alphaAlphaInBlack: options.AlphaAlphaInBlack, alphaAlphaInWhite: options.AlphaAlphaInWhite, alphaAlphaOutBlack: options.AlphaAlphaOutBlack, alphaAlphaOutWhite: options.AlphaAlphaOutWhite, blueBlueGamma: options.BlueBlueGamma, blueBlueInBlack: options.BlueBlueInBlack, blueBlueInWhite: options.BlueBlueInWhite, blueBlueOutBlack: options.BlueBlueOutBlack, blueBlueOutWhite: options.BlueBlueOutWhite, clipToOutputBlack: options.ClipToOutputBlack, clipToOutputWhite: options.ClipToOutputWhite, greenGreenGamma: options.GreenGreenGamma, greenGreenInBlack: options.GreenGreenInBlack, greenGreenInWhite: options.GreenGreenInWhite, greenGreenOutBlack: options.GreenGreenOutBlack, greenGreenOutWhite: options.GreenGreenOutWhite, redRedGamma: options.RedRedGamma, redRedInBlack: options.RedRedInBlack, redRedInWhite: options.RedRedInWhite, redRedOutBlack: options.RedRedOutBlack, redRedOutWhite: options.RedRedOutWhite, rgbRgbGamma: options.RgbRgbGamma, rgbRgbInBlack: options.RgbRgbInBlack, rgbRgbInWhite: options.RgbRgbInWhite, rgbRgbOutBlack: options.RgbRgbOutBlack, rgbRgbOutWhite: options.RgbRgbOutWhite));

    /// <summary>
    /// Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="tones">Tones (0: Duotone, 1: Tritone, 2: Pentone, 3: Solid).</param>
    /// <param name="highlights">Highlights.</param>
    /// <param name="brights">Brights.</param>
    /// <param name="midtones">Midtones.</param>
    /// <param name="darktones">Darktones.</param>
    /// <param name="shadows">Shadows.</param>
    /// <param name="blend">Blend w. Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMultiToneTint(int? tones, Model.Color4 highlights, Model.Color4 brights, Model.Color4 midtones, Model.Color4 darktones, Model.Color4 shadows, double? blend) =>
        CreateMultiToneTint(new CreateMultiToneTintOptions { Tones = tones, Highlights = highlights, Brights = brights, Midtones = midtones, Darktones = darktones, Shadows = shadows, Blend = blend });

    /// <summary>
    /// Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Multi-Tone Tint` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMultiToneTint(CreateMultiToneTintOptions options) => Api.CreateMultiToneTint(new Model.CreateMultiToneTintRequest(blend: options.Blend, brights: options.Brights, darktones: options.Darktones, highlights: options.Highlights, midtones: options.Midtones, shadows: options.Shadows, tones: options.Tones));

    /// <summary>
    /// Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="file">File.</param>
    /// <param name="cccId">CCC ID.</param>
    /// <param name="slopeRed">Slope Red [range 0..100].</param>
    /// <param name="slopeGreen">Slope Green [range 0..100].</param>
    /// <param name="slopeBlue">Slope Blue [range 0..100].</param>
    /// <param name="offsetRed">Offset Red [range -100..100].</param>
    /// <param name="offsetGreen">Offset Green [range -100..100].</param>
    /// <param name="offsetBlue">Offset Blue [range -100..100].</param>
    /// <param name="powerRed">Power Red [range 0..100].</param>
    /// <param name="powerGreen">Power Green [range 0..100].</param>
    /// <param name="powerBlue">Power Blue [range 0..100].</param>
    /// <param name="saturation">Saturation [range 0..100].</param>
    /// <param name="style">Style (0: ASC CDL v1.2, 1: No Clamp).</param>
    /// <param name="direction">Direction (0: Forward, 1: Inverse).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOCIOCDLTransform(string file, string cccId, double? slopeRed, double? slopeGreen, double? slopeBlue, double? offsetRed, double? offsetGreen, double? offsetBlue, double? powerRed, double? powerGreen, double? powerBlue, double? saturation, int? style, int? direction) =>
        CreateOCIOCDLTransform(new CreateOCIOCDLTransformOptions { File = file, CccId = cccId, SlopeRed = slopeRed, SlopeGreen = slopeGreen, SlopeBlue = slopeBlue, OffsetRed = offsetRed, OffsetGreen = offsetGreen, OffsetBlue = offsetBlue, PowerRed = powerRed, PowerGreen = powerGreen, PowerBlue = powerBlue, Saturation = saturation, Style = style, Direction = direction });

    /// <summary>
    /// Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `OCIO CDL Transform` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOCIOCDLTransform(CreateOCIOCDLTransformOptions options) => Api.CreateOCIOCDLTransform(new Model.CreateOCIOCDLTransformRequest(cccId: options.CccId, direction: options.Direction, file: options.File, offsetBlue: options.OffsetBlue, offsetGreen: options.OffsetGreen, offsetRed: options.OffsetRed, powerBlue: options.PowerBlue, powerGreen: options.PowerGreen, powerRed: options.PowerRed, saturation: options.Saturation, slopeBlue: options.SlopeBlue, slopeGreen: options.SlopeGreen, slopeRed: options.SlopeRed, style: options.Style));

    /// <summary>
    /// Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="config">Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).</param>
    /// <param name="configFile">Config File (.ocio).</param>
    /// <param name="source">Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).</param>
    /// <param name="sourceName">Source (config name).</param>
    /// <param name="destination">Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).</param>
    /// <param name="destinationName">Destination (config name).</param>
    /// <param name="direction">Direction (0: Forward, 1: Inverse).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOCIOColorSpaceTransform(int? config, string configFile, int? source, string sourceName, int? destination, string destinationName, int? direction) =>
        CreateOCIOColorSpaceTransform(new CreateOCIOColorSpaceTransformOptions { Config = config, ConfigFile = configFile, Source = source, SourceName = sourceName, Destination = destination, DestinationName = destinationName, Direction = direction });

    /// <summary>
    /// Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `OCIO Color Space Transform` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOCIOColorSpaceTransform(CreateOCIOColorSpaceTransformOptions options) => Api.CreateOCIOColorSpaceTransform(new Model.CreateOCIOColorSpaceTransformRequest(config: options.Config, configFile: options.ConfigFile, destination: options.Destination, destinationName: options.DestinationName, direction: options.Direction, source: options.Source, sourceName: options.SourceName));

    /// <summary>
    /// Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="config">Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).</param>
    /// <param name="configFile">Config File (.ocio).</param>
    /// <param name="source">Input Color Space (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).</param>
    /// <param name="sourceName">Source (config name).</param>
    /// <param name="display">Display Device (0: sRGB, 1: Rec.1886 Rec.709, 2: Display P3, 3: Rec.2100-PQ).</param>
    /// <param name="displayName">Display (config name).</param>
    /// <param name="view">View Transform (0: Standard, 1: Tone Mapped, 2: Raw).</param>
    /// <param name="viewName">View (config name).</param>
    /// <param name="direction">Direction (0: Forward, 1: Inverse).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOCIODisplayTransform(int? config, string configFile, int? source, string sourceName, int? display, string displayName, int? view, string viewName, int? direction) =>
        CreateOCIODisplayTransform(new CreateOCIODisplayTransformOptions { Config = config, ConfigFile = configFile, Source = source, SourceName = sourceName, Display = display, DisplayName = displayName, View = view, ViewName = viewName, Direction = direction });

    /// <summary>
    /// Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `OCIO Display Transform` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOCIODisplayTransform(CreateOCIODisplayTransformOptions options) => Api.CreateOCIODisplayTransform(new Model.CreateOCIODisplayTransformRequest(config: options.Config, configFile: options.ConfigFile, direction: options.Direction, display: options.Display, displayName: options.DisplayName, source: options.Source, sourceName: options.SourceName, view: options.View, viewName: options.ViewName));

    /// <summary>
    /// Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="file">File.</param>
    /// <param name="cccId">CCC ID.</param>
    /// <param name="interpolation">Interpolation (0: Nearest, 1: Linear, 2: Tetrahedral, 3: Best).</param>
    /// <param name="direction">Direction (0: Forward, 1: Inverse).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOCIOFileTransform(string file, string cccId, int? interpolation, int? direction) =>
        CreateOCIOFileTransform(new CreateOCIOFileTransformOptions { File = file, CccId = cccId, Interpolation = interpolation, Direction = direction });

    /// <summary>
    /// Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `OCIO File Transform` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOCIOFileTransform(CreateOCIOFileTransformOptions options) => Api.CreateOCIOFileTransform(new Model.CreateOCIOFileTransformRequest(cccId: options.CccId, direction: options.Direction, file: options.File, interpolation: options.Interpolation));

    /// <summary>
    /// Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="config">Configuration (0: Built-in (EffectCraft minimal)).</param>
    /// <param name="source">Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).</param>
    /// <param name="destination">Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).</param>
    /// <param name="look">Look (0: None, 1: Warm, 2: Cool, 3: High Contrast, 4: Low Contrast, 5: Desaturated, 6: Vivid).</param>
    /// <param name="looks">Looks.</param>
    /// <param name="direction">Direction (0: Forward, 1: Inverse).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOCIOLookTransform(int? config, int? source, int? destination, int? look, string looks, int? direction) =>
        CreateOCIOLookTransform(new CreateOCIOLookTransformOptions { Config = config, Source = source, Destination = destination, Look = look, Looks = looks, Direction = direction });

    /// <summary>
    /// Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `OCIO Look Transform` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOCIOLookTransform(CreateOCIOLookTransformOptions options) => Api.CreateOCIOLookTransform(new Model.CreateOCIOLookTransformRequest(config: options.Config, destination: options.Destination, direction: options.Direction, look: options.Look, looks: options.Looks, source: options.Source));

    /// <summary>
    /// Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="phase">Phase [range -1000..1000].</param>
    /// <param name="applyPhaseMapToAlpha">Apply Phase Map To Alpha.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePSArbitraryMap(double? phase, bool? applyPhaseMapToAlpha) =>
        CreatePSArbitraryMap(new CreatePSArbitraryMapOptions { Phase = phase, ApplyPhaseMapToAlpha = applyPhaseMapToAlpha });

    /// <summary>
    /// Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `PS Arbitrary Map` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePSArbitraryMap(CreatePSArbitraryMapOptions options) => Api.CreatePSArbitraryMap(new Model.CreatePSArbitraryMapRequest(applyPhaseMapToAlpha: options.ApplyPhaseMapToAlpha, phase: options.Phase));

    /// <summary>
    /// Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="filter">Filter (0: Warming Filter (85), 1: Warming Filter (LBA), 2: Warming Filter (81), 3: Cooling Filter (80), 4: Cooling Filter (LBB), 5: Cooling Filter (82), 6: Red, 7: Orange, 8: Yellow, 9: Green, 10: Cyan, 11: Blue, 12: Violet, 13: Magenta, 14: Sepia, 15: Deep Red, 16: Deep Blue, 17: Deep Emerald, 18: Deep Yellow, 19: Underwater, 20: Custom).</param>
    /// <param name="color">Color.</param>
    /// <param name="density">Density [range 0..100].</param>
    /// <param name="preserveLuminosity">Preserve Luminosity.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePhotoFilter(int? filter, Model.Color4 color, double? density, bool? preserveLuminosity) =>
        CreatePhotoFilter(new CreatePhotoFilterOptions { Filter = filter, Color = color, Density = density, PreserveLuminosity = preserveLuminosity });

    /// <summary>
    /// Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Photo Filter` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePhotoFilter(CreatePhotoFilterOptions options) => Api.CreatePhotoFilter(new Model.CreatePhotoFilterRequest(color: options.Color, density: options.Density, filter: options.Filter, preserveLuminosity: options.PreserveLuminosity));

    /// <summary>
    /// Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="method">Method (0: Relative, 1: Absolute).</param>
    /// <param name="colors">Colors (0: Reds, 1: Yellows, 2: Greens, 3: Cyans, 4: Blues, 5: Magentas, 6: Whites, 7: Neutrals, 8: Blacks).</param>
    /// <param name="detailsRedsRedsCyan">Reds Cyan [range -100..100].</param>
    /// <param name="detailsRedsRedsMagenta">Reds Magenta [range -100..100].</param>
    /// <param name="detailsRedsRedsYellow">Reds Yellow [range -100..100].</param>
    /// <param name="detailsRedsRedsBlack">Reds Black [range -100..100].</param>
    /// <param name="detailsYellowsYellowsCyan">Yellows Cyan [range -100..100].</param>
    /// <param name="detailsYellowsYellowsMagenta">Yellows Magenta [range -100..100].</param>
    /// <param name="detailsYellowsYellowsYellow">Yellows Yellow [range -100..100].</param>
    /// <param name="detailsYellowsYellowsBlack">Yellows Black [range -100..100].</param>
    /// <param name="detailsGreensGreensCyan">Greens Cyan [range -100..100].</param>
    /// <param name="detailsGreensGreensMagenta">Greens Magenta [range -100..100].</param>
    /// <param name="detailsGreensGreensYellow">Greens Yellow [range -100..100].</param>
    /// <param name="detailsGreensGreensBlack">Greens Black [range -100..100].</param>
    /// <param name="detailsCyansCyansCyan">Cyans Cyan [range -100..100].</param>
    /// <param name="detailsCyansCyansMagenta">Cyans Magenta [range -100..100].</param>
    /// <param name="detailsCyansCyansYellow">Cyans Yellow [range -100..100].</param>
    /// <param name="detailsCyansCyansBlack">Cyans Black [range -100..100].</param>
    /// <param name="detailsBluesBluesCyan">Blues Cyan [range -100..100].</param>
    /// <param name="detailsBluesBluesMagenta">Blues Magenta [range -100..100].</param>
    /// <param name="detailsBluesBluesYellow">Blues Yellow [range -100..100].</param>
    /// <param name="detailsBluesBluesBlack">Blues Black [range -100..100].</param>
    /// <param name="detailsMagentasMagentasCyan">Magentas Cyan [range -100..100].</param>
    /// <param name="detailsMagentasMagentasMagenta">Magentas Magenta [range -100..100].</param>
    /// <param name="detailsMagentasMagentasYellow">Magentas Yellow [range -100..100].</param>
    /// <param name="detailsMagentasMagentasBlack">Magentas Black [range -100..100].</param>
    /// <param name="detailsWhitesWhitesCyan">Whites Cyan [range -100..100].</param>
    /// <param name="detailsWhitesWhitesMagenta">Whites Magenta [range -100..100].</param>
    /// <param name="detailsWhitesWhitesYellow">Whites Yellow [range -100..100].</param>
    /// <param name="detailsWhitesWhitesBlack">Whites Black [range -100..100].</param>
    /// <param name="detailsNeutralsNeutralsCyan">Neutrals Cyan [range -100..100].</param>
    /// <param name="detailsNeutralsNeutralsMagenta">Neutrals Magenta [range -100..100].</param>
    /// <param name="detailsNeutralsNeutralsYellow">Neutrals Yellow [range -100..100].</param>
    /// <param name="detailsNeutralsNeutralsBlack">Neutrals Black [range -100..100].</param>
    /// <param name="detailsBlacksBlacksCyan">Blacks Cyan [range -100..100].</param>
    /// <param name="detailsBlacksBlacksMagenta">Blacks Magenta [range -100..100].</param>
    /// <param name="detailsBlacksBlacksYellow">Blacks Yellow [range -100..100].</param>
    /// <param name="detailsBlacksBlacksBlack">Blacks Black [range -100..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSelectiveColor(int? method, int? colors, double? detailsRedsRedsCyan, double? detailsRedsRedsMagenta, double? detailsRedsRedsYellow, double? detailsRedsRedsBlack, double? detailsYellowsYellowsCyan, double? detailsYellowsYellowsMagenta, double? detailsYellowsYellowsYellow, double? detailsYellowsYellowsBlack, double? detailsGreensGreensCyan, double? detailsGreensGreensMagenta, double? detailsGreensGreensYellow, double? detailsGreensGreensBlack, double? detailsCyansCyansCyan, double? detailsCyansCyansMagenta, double? detailsCyansCyansYellow, double? detailsCyansCyansBlack, double? detailsBluesBluesCyan, double? detailsBluesBluesMagenta, double? detailsBluesBluesYellow, double? detailsBluesBluesBlack, double? detailsMagentasMagentasCyan, double? detailsMagentasMagentasMagenta, double? detailsMagentasMagentasYellow, double? detailsMagentasMagentasBlack, double? detailsWhitesWhitesCyan, double? detailsWhitesWhitesMagenta, double? detailsWhitesWhitesYellow, double? detailsWhitesWhitesBlack, double? detailsNeutralsNeutralsCyan, double? detailsNeutralsNeutralsMagenta, double? detailsNeutralsNeutralsYellow, double? detailsNeutralsNeutralsBlack, double? detailsBlacksBlacksCyan, double? detailsBlacksBlacksMagenta, double? detailsBlacksBlacksYellow, double? detailsBlacksBlacksBlack) =>
        CreateSelectiveColor(new CreateSelectiveColorOptions { Method = method, Colors = colors, DetailsRedsRedsCyan = detailsRedsRedsCyan, DetailsRedsRedsMagenta = detailsRedsRedsMagenta, DetailsRedsRedsYellow = detailsRedsRedsYellow, DetailsRedsRedsBlack = detailsRedsRedsBlack, DetailsYellowsYellowsCyan = detailsYellowsYellowsCyan, DetailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta, DetailsYellowsYellowsYellow = detailsYellowsYellowsYellow, DetailsYellowsYellowsBlack = detailsYellowsYellowsBlack, DetailsGreensGreensCyan = detailsGreensGreensCyan, DetailsGreensGreensMagenta = detailsGreensGreensMagenta, DetailsGreensGreensYellow = detailsGreensGreensYellow, DetailsGreensGreensBlack = detailsGreensGreensBlack, DetailsCyansCyansCyan = detailsCyansCyansCyan, DetailsCyansCyansMagenta = detailsCyansCyansMagenta, DetailsCyansCyansYellow = detailsCyansCyansYellow, DetailsCyansCyansBlack = detailsCyansCyansBlack, DetailsBluesBluesCyan = detailsBluesBluesCyan, DetailsBluesBluesMagenta = detailsBluesBluesMagenta, DetailsBluesBluesYellow = detailsBluesBluesYellow, DetailsBluesBluesBlack = detailsBluesBluesBlack, DetailsMagentasMagentasCyan = detailsMagentasMagentasCyan, DetailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta, DetailsMagentasMagentasYellow = detailsMagentasMagentasYellow, DetailsMagentasMagentasBlack = detailsMagentasMagentasBlack, DetailsWhitesWhitesCyan = detailsWhitesWhitesCyan, DetailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta, DetailsWhitesWhitesYellow = detailsWhitesWhitesYellow, DetailsWhitesWhitesBlack = detailsWhitesWhitesBlack, DetailsNeutralsNeutralsCyan = detailsNeutralsNeutralsCyan, DetailsNeutralsNeutralsMagenta = detailsNeutralsNeutralsMagenta, DetailsNeutralsNeutralsYellow = detailsNeutralsNeutralsYellow, DetailsNeutralsNeutralsBlack = detailsNeutralsNeutralsBlack, DetailsBlacksBlacksCyan = detailsBlacksBlacksCyan, DetailsBlacksBlacksMagenta = detailsBlacksBlacksMagenta, DetailsBlacksBlacksYellow = detailsBlacksBlacksYellow, DetailsBlacksBlacksBlack = detailsBlacksBlacksBlack });

    /// <summary>
    /// Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Selective Color` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSelectiveColor(CreateSelectiveColorOptions options) => Api.CreateSelectiveColor(new Model.CreateSelectiveColorRequest(colors: options.Colors, detailsBlacksBlacksBlack: options.DetailsBlacksBlacksBlack, detailsBlacksBlacksCyan: options.DetailsBlacksBlacksCyan, detailsBlacksBlacksMagenta: options.DetailsBlacksBlacksMagenta, detailsBlacksBlacksYellow: options.DetailsBlacksBlacksYellow, detailsBluesBluesBlack: options.DetailsBluesBluesBlack, detailsBluesBluesCyan: options.DetailsBluesBluesCyan, detailsBluesBluesMagenta: options.DetailsBluesBluesMagenta, detailsBluesBluesYellow: options.DetailsBluesBluesYellow, detailsCyansCyansBlack: options.DetailsCyansCyansBlack, detailsCyansCyansCyan: options.DetailsCyansCyansCyan, detailsCyansCyansMagenta: options.DetailsCyansCyansMagenta, detailsCyansCyansYellow: options.DetailsCyansCyansYellow, detailsGreensGreensBlack: options.DetailsGreensGreensBlack, detailsGreensGreensCyan: options.DetailsGreensGreensCyan, detailsGreensGreensMagenta: options.DetailsGreensGreensMagenta, detailsGreensGreensYellow: options.DetailsGreensGreensYellow, detailsMagentasMagentasBlack: options.DetailsMagentasMagentasBlack, detailsMagentasMagentasCyan: options.DetailsMagentasMagentasCyan, detailsMagentasMagentasMagenta: options.DetailsMagentasMagentasMagenta, detailsMagentasMagentasYellow: options.DetailsMagentasMagentasYellow, detailsNeutralsNeutralsBlack: options.DetailsNeutralsNeutralsBlack, detailsNeutralsNeutralsCyan: options.DetailsNeutralsNeutralsCyan, detailsNeutralsNeutralsMagenta: options.DetailsNeutralsNeutralsMagenta, detailsNeutralsNeutralsYellow: options.DetailsNeutralsNeutralsYellow, detailsRedsRedsBlack: options.DetailsRedsRedsBlack, detailsRedsRedsCyan: options.DetailsRedsRedsCyan, detailsRedsRedsMagenta: options.DetailsRedsRedsMagenta, detailsRedsRedsYellow: options.DetailsRedsRedsYellow, detailsWhitesWhitesBlack: options.DetailsWhitesWhitesBlack, detailsWhitesWhitesCyan: options.DetailsWhitesWhitesCyan, detailsWhitesWhitesMagenta: options.DetailsWhitesWhitesMagenta, detailsWhitesWhitesYellow: options.DetailsWhitesWhitesYellow, detailsYellowsYellowsBlack: options.DetailsYellowsYellowsBlack, detailsYellowsYellowsCyan: options.DetailsYellowsYellowsCyan, detailsYellowsYellowsMagenta: options.DetailsYellowsYellowsMagenta, detailsYellowsYellowsYellow: options.DetailsYellowsYellowsYellow, method: options.Method));

    /// <summary>
    /// Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="autoAmounts">Auto Amounts.</param>
    /// <param name="shadowAmount">Shadow Amount [range 0..100].</param>
    /// <param name="highlightAmount">Highlight Amount [range 0..100].</param>
    /// <param name="temporalSmoothing">Temporal Smoothing (seconds) [range 0..4].</param>
    /// <param name="sceneDetect">Scene Detect.</param>
    /// <param name="moreOptionsShadowTonalWidth">Shadow Tonal Width [range 0..100].</param>
    /// <param name="moreOptionsShadowRadius">Shadow Radius [range 0..2500].</param>
    /// <param name="moreOptionsHighlightTonalWidth">Highlight Tonal Width [range 0..100].</param>
    /// <param name="moreOptionsHighlightRadius">Highlight Radius [range 0..2500].</param>
    /// <param name="moreOptionsColorCorrection">Color Correction [range -100..100].</param>
    /// <param name="moreOptionsMidtoneContrast">Midtone Contrast [range -100..100].</param>
    /// <param name="moreOptionsBlackClip">Black Clip [range 0..49].</param>
    /// <param name="moreOptionsWhiteClip">White Clip [range 0..49].</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateShadowHighlight(bool? autoAmounts, double? shadowAmount, double? highlightAmount, double? temporalSmoothing, bool? sceneDetect, double? moreOptionsShadowTonalWidth, double? moreOptionsShadowRadius, double? moreOptionsHighlightTonalWidth, double? moreOptionsHighlightRadius, double? moreOptionsColorCorrection, double? moreOptionsMidtoneContrast, double? moreOptionsBlackClip, double? moreOptionsWhiteClip, double? blend) =>
        CreateShadowHighlight(new CreateShadowHighlightOptions { AutoAmounts = autoAmounts, ShadowAmount = shadowAmount, HighlightAmount = highlightAmount, TemporalSmoothing = temporalSmoothing, SceneDetect = sceneDetect, MoreOptionsShadowTonalWidth = moreOptionsShadowTonalWidth, MoreOptionsShadowRadius = moreOptionsShadowRadius, MoreOptionsHighlightTonalWidth = moreOptionsHighlightTonalWidth, MoreOptionsHighlightRadius = moreOptionsHighlightRadius, MoreOptionsColorCorrection = moreOptionsColorCorrection, MoreOptionsMidtoneContrast = moreOptionsMidtoneContrast, MoreOptionsBlackClip = moreOptionsBlackClip, MoreOptionsWhiteClip = moreOptionsWhiteClip, Blend = blend });

    /// <summary>
    /// Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Shadow/Highlight` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateShadowHighlight(CreateShadowHighlightOptions options) => Api.CreateShadowHighlight(new Model.CreateShadowHighlightRequest(autoAmounts: options.AutoAmounts, blend: options.Blend, highlightAmount: options.HighlightAmount, moreOptionsBlackClip: options.MoreOptionsBlackClip, moreOptionsColorCorrection: options.MoreOptionsColorCorrection, moreOptionsHighlightRadius: options.MoreOptionsHighlightRadius, moreOptionsHighlightTonalWidth: options.MoreOptionsHighlightTonalWidth, moreOptionsMidtoneContrast: options.MoreOptionsMidtoneContrast, moreOptionsShadowRadius: options.MoreOptionsShadowRadius, moreOptionsShadowTonalWidth: options.MoreOptionsShadowTonalWidth, moreOptionsWhiteClip: options.MoreOptionsWhiteClip, sceneDetect: options.SceneDetect, shadowAmount: options.ShadowAmount, temporalSmoothing: options.TemporalSmoothing));

    /// <summary>
    /// Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="black">Map Black To.</param>
    /// <param name="white">Map White To.</param>
    /// <param name="amount">Amount to Tint [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTint(Model.Color4 black, Model.Color4 white, double? amount) =>
        CreateTint(new CreateTintOptions { Black = black, White = white, Amount = amount });

    /// <summary>
    /// Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Tint` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTint(CreateTintOptions options) => Api.CreateTint(new Model.CreateTintRequest(amount: options.Amount, black: options.Black, white: options.White));

    /// <summary>
    /// Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="highlights">Highlights.</param>
    /// <param name="midtones">Midtones.</param>
    /// <param name="shadows">Shadows.</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTritone(Model.Color4 highlights, Model.Color4 midtones, Model.Color4 shadows, double? blend) =>
        CreateTritone(new CreateTritoneOptions { Highlights = highlights, Midtones = midtones, Shadows = shadows, Blend = blend });

    /// <summary>
    /// Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Tritone` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTritone(CreateTritoneOptions options) => Api.CreateTritone(new Model.CreateTritoneRequest(blend: options.Blend, highlights: options.Highlights, midtones: options.Midtones, shadows: options.Shadows));

    /// <summary>
    /// Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="vibrance">Vibrance [range -100..100].</param>
    /// <param name="saturation">Saturation [range -100..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVibrance(double? vibrance, double? saturation) =>
        CreateVibrance(new CreateVibranceOptions { Vibrance = vibrance, Saturation = saturation });

    /// <summary>
    /// Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Vibrance` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVibrance(CreateVibranceOptions options) => Api.CreateVibrance(new Model.CreateVibranceRequest(saturation: options.Saturation, vibrance: options.Vibrance));

    /// <summary>
    /// Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="clipLevel">Clip Level (0: 90%, 1: 95%, 2: 100%, 3: 105%, 4: 109%).</param>
    /// <param name="clipMethod">Clip Method (0: Luma, 1: Chroma, 2: Smart Limit).</param>
    /// <param name="compressionBeforeClipping">Compression before Clipping (0: None, 1: 3%, 2: 5%, 3: 10%, 4: 20%).</param>
    /// <param name="gamutWarning">Gamut Warning.</param>
    /// <param name="gamutWarningColor">Gamut Warning Color.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVideoLimiter(int? clipLevel, int? clipMethod, int? compressionBeforeClipping, bool? gamutWarning, Model.Color4 gamutWarningColor) =>
        CreateVideoLimiter(new CreateVideoLimiterOptions { ClipLevel = clipLevel, ClipMethod = clipMethod, CompressionBeforeClipping = compressionBeforeClipping, GamutWarning = gamutWarning, GamutWarningColor = gamutWarningColor });

    /// <summary>
    /// Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Video Limiter` Color Correction effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVideoLimiter(CreateVideoLimiterOptions options) => Api.CreateVideoLimiter(new Model.CreateVideoLimiterRequest(clipLevel: options.ClipLevel, clipMethod: options.ClipMethod, compressionBeforeClipping: options.CompressionBeforeClipping, gamutWarning: options.GamutWarning, gamutWarningColor: options.GamutWarningColor));
}
