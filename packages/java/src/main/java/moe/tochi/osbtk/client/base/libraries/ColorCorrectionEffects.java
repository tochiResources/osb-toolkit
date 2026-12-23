package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ColorCorrectionEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateAutoColorRequest;
import moe.tochi.osbtk.model.CreateAutoContrastRequest;
import moe.tochi.osbtk.model.CreateAutoLevelsRequest;
import moe.tochi.osbtk.model.CreateBlackWhiteRequest;
import moe.tochi.osbtk.model.CreateBrightnessContrastRequest;
import moe.tochi.osbtk.model.CreateBroadcastColorsRequest;
import moe.tochi.osbtk.model.CreateChangeColorRequest;
import moe.tochi.osbtk.model.CreateChangeToColorRequest;
import moe.tochi.osbtk.model.CreateChannelMixerRequest;
import moe.tochi.osbtk.model.CreateChannelOffsetRequest;
import moe.tochi.osbtk.model.CreateColorBalanceHLSRequest;
import moe.tochi.osbtk.model.CreateColorBalanceRequest;
import moe.tochi.osbtk.model.CreateColorGradingRequest;
import moe.tochi.osbtk.model.CreateColorLinkRequest;
import moe.tochi.osbtk.model.CreateColorNeutralizerRequest;
import moe.tochi.osbtk.model.CreateColorStabilizerRequest;
import moe.tochi.osbtk.model.CreateColoramaRequest;
import moe.tochi.osbtk.model.CreateConvolutionKernelRequest;
import moe.tochi.osbtk.model.CreateEqualizeRequest;
import moe.tochi.osbtk.model.CreateExposureRequest;
import moe.tochi.osbtk.model.CreateGammaPedestalGainRequest;
import moe.tochi.osbtk.model.CreateHueSaturationRequest;
import moe.tochi.osbtk.model.CreateLeaveColorRequest;
import moe.tochi.osbtk.model.CreateLevelsIndividualControlsRequest;
import moe.tochi.osbtk.model.CreateLevelsRequest;
import moe.tochi.osbtk.model.CreateMultiToneTintRequest;
import moe.tochi.osbtk.model.CreateOCIOCDLTransformRequest;
import moe.tochi.osbtk.model.CreateOCIOColorSpaceTransformRequest;
import moe.tochi.osbtk.model.CreateOCIODisplayTransformRequest;
import moe.tochi.osbtk.model.CreateOCIOFileTransformRequest;
import moe.tochi.osbtk.model.CreateOCIOLookTransformRequest;
import moe.tochi.osbtk.model.CreatePSArbitraryMapRequest;
import moe.tochi.osbtk.model.CreatePhotoFilterRequest;
import moe.tochi.osbtk.model.CreateSelectiveColorRequest;
import moe.tochi.osbtk.model.CreateShadowHighlightRequest;
import moe.tochi.osbtk.model.CreateTintRequest;
import moe.tochi.osbtk.model.CreateTritoneRequest;
import moe.tochi.osbtk.model.CreateVibranceRequest;
import moe.tochi.osbtk.model.CreateVideoLimiterRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateAutoColorOptions;
import moe.tochi.osbtk.client.CreateAutoContrastOptions;
import moe.tochi.osbtk.client.CreateAutoLevelsOptions;
import moe.tochi.osbtk.client.CreateBlackWhiteOptions;
import moe.tochi.osbtk.client.CreateBrightnessContrastOptions;
import moe.tochi.osbtk.client.CreateBroadcastColorsOptions;
import moe.tochi.osbtk.client.CreateChangeColorOptions;
import moe.tochi.osbtk.client.CreateChangeToColorOptions;
import moe.tochi.osbtk.client.CreateChannelMixerOptions;
import moe.tochi.osbtk.client.CreateChannelOffsetOptions;
import moe.tochi.osbtk.client.CreateColorBalanceHLSOptions;
import moe.tochi.osbtk.client.CreateColorBalanceOptions;
import moe.tochi.osbtk.client.CreateColorGradingOptions;
import moe.tochi.osbtk.client.CreateColorLinkOptions;
import moe.tochi.osbtk.client.CreateColorNeutralizerOptions;
import moe.tochi.osbtk.client.CreateColorStabilizerOptions;
import moe.tochi.osbtk.client.CreateColoramaOptions;
import moe.tochi.osbtk.client.CreateConvolutionKernelOptions;
import moe.tochi.osbtk.client.CreateEqualizeOptions;
import moe.tochi.osbtk.client.CreateExposureOptions;
import moe.tochi.osbtk.client.CreateGammaPedestalGainOptions;
import moe.tochi.osbtk.client.CreateHueSaturationOptions;
import moe.tochi.osbtk.client.CreateLeaveColorOptions;
import moe.tochi.osbtk.client.CreateLevelsIndividualControlsOptions;
import moe.tochi.osbtk.client.CreateLevelsOptions;
import moe.tochi.osbtk.client.CreateMultiToneTintOptions;
import moe.tochi.osbtk.client.CreateOCIOCDLTransformOptions;
import moe.tochi.osbtk.client.CreateOCIOColorSpaceTransformOptions;
import moe.tochi.osbtk.client.CreateOCIODisplayTransformOptions;
import moe.tochi.osbtk.client.CreateOCIOFileTransformOptions;
import moe.tochi.osbtk.client.CreateOCIOLookTransformOptions;
import moe.tochi.osbtk.client.CreatePSArbitraryMapOptions;
import moe.tochi.osbtk.client.CreatePhotoFilterOptions;
import moe.tochi.osbtk.client.CreateSelectiveColorOptions;
import moe.tochi.osbtk.client.CreateShadowHighlightOptions;
import moe.tochi.osbtk.client.CreateTintOptions;
import moe.tochi.osbtk.client.CreateTritoneOptions;
import moe.tochi.osbtk.client.CreateVibranceOptions;
import moe.tochi.osbtk.client.CreateVideoLimiterOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `ColorCorrectionEffects` base client.
 */
public abstract class ColorCorrectionEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAutoColor(Double temporalSmoothing, Boolean sceneDetect, Double blackClip, Double whiteClip, Boolean snapNeutralMidtones, Double blend) throws ApiException {
        return createAutoColor(CreateAutoColorOptions.builder().temporalSmoothing(temporalSmoothing).sceneDetect(sceneDetect).blackClip(blackClip).whiteClip(whiteClip).snapNeutralMidtones(snapNeutralMidtones).blend(blend).build());
    }

    /**
     * Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Auto Color` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAutoColor(CreateAutoColorOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createAutoColor(new CreateAutoColorRequest()
            .blackClip(options.blackClip)
            .blend(options.blend)
            .sceneDetect(options.sceneDetect)
            .snapNeutralMidtones(options.snapNeutralMidtones)
            .temporalSmoothing(options.temporalSmoothing)
            .whiteClip(options.whiteClip));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAutoContrast(Double temporalSmoothing, Boolean sceneDetect, Double blackClip, Double whiteClip, Double blend) throws ApiException {
        return createAutoContrast(CreateAutoContrastOptions.builder().temporalSmoothing(temporalSmoothing).sceneDetect(sceneDetect).blackClip(blackClip).whiteClip(whiteClip).blend(blend).build());
    }

    /**
     * Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Auto Contrast` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAutoContrast(CreateAutoContrastOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createAutoContrast(new CreateAutoContrastRequest()
            .blackClip(options.blackClip)
            .blend(options.blend)
            .sceneDetect(options.sceneDetect)
            .temporalSmoothing(options.temporalSmoothing)
            .whiteClip(options.whiteClip));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAutoLevels(Double temporalSmoothing, Boolean sceneDetect, Double blackClip, Double whiteClip, Double blend) throws ApiException {
        return createAutoLevels(CreateAutoLevelsOptions.builder().temporalSmoothing(temporalSmoothing).sceneDetect(sceneDetect).blackClip(blackClip).whiteClip(whiteClip).blend(blend).build());
    }

    /**
     * Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Auto Levels` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAutoLevels(CreateAutoLevelsOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createAutoLevels(new CreateAutoLevelsRequest()
            .blackClip(options.blackClip)
            .blend(options.blend)
            .sceneDetect(options.sceneDetect)
            .temporalSmoothing(options.temporalSmoothing)
            .whiteClip(options.whiteClip));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBlackWhite(Double reds, Double yellows, Double greens, Double cyans, Double blues, Double magentas, Boolean tint, Color4 tintColor) throws ApiException {
        return createBlackWhite(CreateBlackWhiteOptions.builder().reds(reds).yellows(yellows).greens(greens).cyans(cyans).blues(blues).magentas(magentas).tint(tint).tintColor(tintColor).build());
    }

    /**
     * Create a configured `Black & White` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Black & White` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBlackWhite(CreateBlackWhiteOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createBlackWhite(new CreateBlackWhiteRequest()
            .blues(options.blues)
            .cyans(options.cyans)
            .greens(options.greens)
            .magentas(options.magentas)
            .reds(options.reds)
            .tint(options.tint)
            .tintColor(options.tintColor)
            .yellows(options.yellows));
    }

    /**
     * Create a configured `Brightness & Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param brightness Brightness [range -150..150].
     * @param contrast Contrast [range -100..100].
     * @param useLegacy Use Legacy.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBrightnessContrast(Double brightness, Double contrast, Boolean useLegacy) throws ApiException {
        return createBrightnessContrast(CreateBrightnessContrastOptions.builder().brightness(brightness).contrast(contrast).useLegacy(useLegacy).build());
    }

    /**
     * Create a configured `Brightness & Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Brightness & Contrast` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBrightnessContrast(CreateBrightnessContrastOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createBrightnessContrast(new CreateBrightnessContrastRequest()
            .brightness(options.brightness)
            .contrast(options.contrast)
            .useLegacy(options.useLegacy));
    }

    /**
     * Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param locale Broadcast Locale (0: NTSC, 1: PAL).
     * @param howToMakeSafe How To Make Color Safe (0: Reduce Luminance, 1: Reduce Saturation, 2: Key Out Unsafe, 3: Key Out Safe).
     * @param maxSignal Maximum Signal Amplitude (IRE) [range 90..120].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBroadcastColors(Long locale, Long howToMakeSafe, Double maxSignal) throws ApiException {
        return createBroadcastColors(CreateBroadcastColorsOptions.builder().locale(locale).howToMakeSafe(howToMakeSafe).maxSignal(maxSignal).build());
    }

    /**
     * Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Broadcast Colors` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBroadcastColors(CreateBroadcastColorsOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createBroadcastColors(new CreateBroadcastColorsRequest()
            .howToMakeSafe(options.howToMakeSafe)
            .locale(options.locale)
            .maxSignal(options.maxSignal));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChangeColor(Long view, Double hueTransform, Double lightnessTransform, Double saturationTransform, Color4 colorToChange, Double matchingTolerance, Double matchingSoftness, Long matchColors, Boolean invertColorCorrectionMask) throws ApiException {
        return createChangeColor(CreateChangeColorOptions.builder().view(view).hueTransform(hueTransform).lightnessTransform(lightnessTransform).saturationTransform(saturationTransform).colorToChange(colorToChange).matchingTolerance(matchingTolerance).matchingSoftness(matchingSoftness).matchColors(matchColors).invertColorCorrectionMask(invertColorCorrectionMask).build());
    }

    /**
     * Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Change Color` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChangeColor(CreateChangeColorOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createChangeColor(new CreateChangeColorRequest()
            .colorToChange(options.colorToChange)
            .hueTransform(options.hueTransform)
            .invertColorCorrectionMask(options.invertColorCorrectionMask)
            .lightnessTransform(options.lightnessTransform)
            .matchColors(options.matchColors)
            .matchingSoftness(options.matchingSoftness)
            .matchingTolerance(options.matchingTolerance)
            .saturationTransform(options.saturationTransform)
            .view(options.view));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChangeToColor(Color4 from, Color4 to, Long change, Long changeBy, Double toleranceGroupHue, Double toleranceGroupLightness, Double toleranceGroupSaturation, Double softness, Boolean viewCorrectionMatte) throws ApiException {
        return createChangeToColor(CreateChangeToColorOptions.builder().from(from).to(to).change(change).changeBy(changeBy).toleranceGroupHue(toleranceGroupHue).toleranceGroupLightness(toleranceGroupLightness).toleranceGroupSaturation(toleranceGroupSaturation).softness(softness).viewCorrectionMatte(viewCorrectionMatte).build());
    }

    /**
     * Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Change to Color` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChangeToColor(CreateChangeToColorOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createChangeToColor(new CreateChangeToColorRequest()
            .change(options.change)
            .changeBy(options.changeBy)
            .from(options.from)
            .softness(options.softness)
            .to(options.to)
            .toleranceGroupHue(options.toleranceGroupHue)
            .toleranceGroupLightness(options.toleranceGroupLightness)
            .toleranceGroupSaturation(options.toleranceGroupSaturation)
            .viewCorrectionMatte(options.viewCorrectionMatte));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChannelMixer(Double rr, Double rg, Double rb, Double rc, Double gr, Double gg, Double gb, Double gc, Double br, Double bg, Double bb, Double bc, Boolean monochrome) throws ApiException {
        return createChannelMixer(CreateChannelMixerOptions.builder().rr(rr).rg(rg).rb(rb).rc(rc).gr(gr).gg(gg).gb(gb).gc(gc).br(br).bg(bg).bb(bb).bc(bc).monochrome(monochrome).build());
    }

    /**
     * Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Mixer` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChannelMixer(CreateChannelMixerOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createChannelMixer(new CreateChannelMixerRequest()
            .bb(options.bb)
            .bc(options.bc)
            .bg(options.bg)
            .br(options.br)
            .gb(options.gb)
            .gc(options.gc)
            .gg(options.gg)
            .gr(options.gr)
            .monochrome(options.monochrome)
            .rb(options.rb)
            .rc(options.rc)
            .rg(options.rg)
            .rr(options.rr));
    }

    /**
     * Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param redPhase Red Phase.
     * @param greenPhase Green Phase.
     * @param bluePhase Blue Phase.
     * @param overflow Overflow (0: Wrap, 1: Solarize, 2: Polarize).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChannelOffset(Double redPhase, Double greenPhase, Double bluePhase, Long overflow) throws ApiException {
        return createChannelOffset(CreateChannelOffsetOptions.builder().redPhase(redPhase).greenPhase(greenPhase).bluePhase(bluePhase).overflow(overflow).build());
    }

    /**
     * Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Offset` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChannelOffset(CreateChannelOffsetOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createChannelOffset(new CreateChannelOffsetRequest()
            .bluePhase(options.bluePhase)
            .greenPhase(options.greenPhase)
            .overflow(options.overflow)
            .redPhase(options.redPhase));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorBalance(Double shadowRed, Double shadowGreen, Double shadowBlue, Double midRed, Double midGreen, Double midBlue, Double hiRed, Double hiGreen, Double hiBlue, Boolean preserveLuminosity) throws ApiException {
        return createColorBalance(CreateColorBalanceOptions.builder().shadowRed(shadowRed).shadowGreen(shadowGreen).shadowBlue(shadowBlue).midRed(midRed).midGreen(midGreen).midBlue(midBlue).hiRed(hiRed).hiGreen(hiGreen).hiBlue(hiBlue).preserveLuminosity(preserveLuminosity).build());
    }

    /**
     * Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Balance` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorBalance(CreateColorBalanceOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createColorBalance(new CreateColorBalanceRequest()
            .hiBlue(options.hiBlue)
            .hiGreen(options.hiGreen)
            .hiRed(options.hiRed)
            .midBlue(options.midBlue)
            .midGreen(options.midGreen)
            .midRed(options.midRed)
            .preserveLuminosity(options.preserveLuminosity)
            .shadowBlue(options.shadowBlue)
            .shadowGreen(options.shadowGreen)
            .shadowRed(options.shadowRed));
    }

    /**
     * Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param hue Hue.
     * @param lightness Lightness [range -100..100].
     * @param saturation Saturation [range -100..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorBalanceHLS(Double hue, Double lightness, Double saturation) throws ApiException {
        return createColorBalanceHLS(CreateColorBalanceHLSOptions.builder().hue(hue).lightness(lightness).saturation(saturation).build());
    }

    /**
     * Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Balance (HLS)` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorBalanceHLS(CreateColorBalanceHLSOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createColorBalanceHLS(new CreateColorBalanceHLSRequest()
            .hue(options.hue)
            .lightness(options.lightness)
            .saturation(options.saturation));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorGrading(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur, Color4 hslSecondaryCorrectionCorrectionWheel, Double hslSecondaryCorrectionTemperature, Double hslSecondaryCorrectionTint, Double hslSecondaryCorrectionContrast, Double hslSecondaryCorrectionSharpen, Double hslSecondaryCorrectionSaturation, Double vignetteVignetteAmount, Double vignetteVignetteMidpoint, Double vignetteVignetteRoundness, Double vignetteVignetteFeather) throws ApiException {
        return createColorGrading(CreateColorGradingOptions.builder().highDynamicRange(highDynamicRange).basicCorrectionInputLut(basicCorrectionInputLut).basicCorrectionInputLutFile(basicCorrectionInputLutFile).basicCorrectionWhiteBalanceTemperature(basicCorrectionWhiteBalanceTemperature).basicCorrectionWhiteBalanceTint(basicCorrectionWhiteBalanceTint).basicCorrectionToneExposure(basicCorrectionToneExposure).basicCorrectionToneContrast(basicCorrectionToneContrast).basicCorrectionToneHighlights(basicCorrectionToneHighlights).basicCorrectionToneShadows(basicCorrectionToneShadows).basicCorrectionToneWhites(basicCorrectionToneWhites).basicCorrectionToneBlacks(basicCorrectionToneBlacks).basicCorrectionToneHdrWhite(basicCorrectionToneHdrWhite).basicCorrectionToneHdrSpecular(basicCorrectionToneHdrSpecular).basicCorrectionSaturation(basicCorrectionSaturation).creativeLook(creativeLook).creativeLookFile(creativeLookFile).creativeLookIntensity(creativeLookIntensity).creativeAdjustmentsFadedFilm(creativeAdjustmentsFadedFilm).creativeAdjustmentsSharpen(creativeAdjustmentsSharpen).creativeAdjustmentsVibrance(creativeAdjustmentsVibrance).creativeAdjustmentsCreativeSaturation(creativeAdjustmentsCreativeSaturation).creativeAdjustmentsShadowTint(creativeAdjustmentsShadowTint).creativeAdjustmentsHighlightTint(creativeAdjustmentsHighlightTint).creativeAdjustmentsTintBalance(creativeAdjustmentsTintBalance).curvesCurveMasterShadows(curvesCurveMasterShadows).curvesCurveMasterMidtones(curvesCurveMasterMidtones).curvesCurveMasterHighlights(curvesCurveMasterHighlights).curvesCurveRedShadows(curvesCurveRedShadows).curvesCurveRedMidtones(curvesCurveRedMidtones).curvesCurveRedHighlights(curvesCurveRedHighlights).curvesCurveGreenShadows(curvesCurveGreenShadows).curvesCurveGreenMidtones(curvesCurveGreenMidtones).curvesCurveGreenHighlights(curvesCurveGreenHighlights).curvesCurveBlueShadows(curvesCurveBlueShadows).curvesCurveBlueMidtones(curvesCurveBlueMidtones).curvesCurveBlueHighlights(curvesCurveBlueHighlights).colorWheelsShadowsWheel(colorWheelsShadowsWheel).colorWheelsMidtonesWheel(colorWheelsMidtonesWheel).colorWheelsHighlightsWheel(colorWheelsHighlightsWheel).hslSecondaryKeyHueEnabled(hslSecondaryKeyHueEnabled).hslSecondaryKeyHueCenter(hslSecondaryKeyHueCenter).hslSecondaryKeyHueRange(hslSecondaryKeyHueRange).hslSecondaryKeyHueSoftness(hslSecondaryKeyHueSoftness).hslSecondaryKeySaturationEnabled(hslSecondaryKeySaturationEnabled).hslSecondaryKeySaturationLow(hslSecondaryKeySaturationLow).hslSecondaryKeySaturationHigh(hslSecondaryKeySaturationHigh).hslSecondaryKeySaturationSoftness(hslSecondaryKeySaturationSoftness).hslSecondaryKeyLightnessEnabled(hslSecondaryKeyLightnessEnabled).hslSecondaryKeyLightnessLow(hslSecondaryKeyLightnessLow).hslSecondaryKeyLightnessHigh(hslSecondaryKeyLightnessHigh).hslSecondaryKeyLightnessSoftness(hslSecondaryKeyLightnessSoftness).hslSecondaryKeyShowMask(hslSecondaryKeyShowMask).hslSecondaryKeyMaskStyle(hslSecondaryKeyMaskStyle).hslSecondaryKeyInvertMask(hslSecondaryKeyInvertMask).hslSecondaryRefineDenoise(hslSecondaryRefineDenoise).hslSecondaryRefineBlur(hslSecondaryRefineBlur).hslSecondaryCorrectionCorrectionWheel(hslSecondaryCorrectionCorrectionWheel).hslSecondaryCorrectionTemperature(hslSecondaryCorrectionTemperature).hslSecondaryCorrectionTint(hslSecondaryCorrectionTint).hslSecondaryCorrectionContrast(hslSecondaryCorrectionContrast).hslSecondaryCorrectionSharpen(hslSecondaryCorrectionSharpen).hslSecondaryCorrectionSaturation(hslSecondaryCorrectionSaturation).vignetteVignetteAmount(vignetteVignetteAmount).vignetteVignetteMidpoint(vignetteVignetteMidpoint).vignetteVignetteRoundness(vignetteVignetteRoundness).vignetteVignetteFeather(vignetteVignetteFeather).build());
    }

    /**
     * Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Grading` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorGrading(CreateColorGradingOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createColorGrading(new CreateColorGradingRequest()
            .basicCorrectionInputLut(options.basicCorrectionInputLut)
            .basicCorrectionInputLutFile(options.basicCorrectionInputLutFile)
            .basicCorrectionSaturation(options.basicCorrectionSaturation)
            .basicCorrectionToneBlacks(options.basicCorrectionToneBlacks)
            .basicCorrectionToneContrast(options.basicCorrectionToneContrast)
            .basicCorrectionToneExposure(options.basicCorrectionToneExposure)
            .basicCorrectionToneHdrSpecular(options.basicCorrectionToneHdrSpecular)
            .basicCorrectionToneHdrWhite(options.basicCorrectionToneHdrWhite)
            .basicCorrectionToneHighlights(options.basicCorrectionToneHighlights)
            .basicCorrectionToneShadows(options.basicCorrectionToneShadows)
            .basicCorrectionToneWhites(options.basicCorrectionToneWhites)
            .basicCorrectionWhiteBalanceTemperature(options.basicCorrectionWhiteBalanceTemperature)
            .basicCorrectionWhiteBalanceTint(options.basicCorrectionWhiteBalanceTint)
            .colorWheelsHighlightsWheel(options.colorWheelsHighlightsWheel)
            .colorWheelsMidtonesWheel(options.colorWheelsMidtonesWheel)
            .colorWheelsShadowsWheel(options.colorWheelsShadowsWheel)
            .creativeAdjustmentsCreativeSaturation(options.creativeAdjustmentsCreativeSaturation)
            .creativeAdjustmentsFadedFilm(options.creativeAdjustmentsFadedFilm)
            .creativeAdjustmentsHighlightTint(options.creativeAdjustmentsHighlightTint)
            .creativeAdjustmentsShadowTint(options.creativeAdjustmentsShadowTint)
            .creativeAdjustmentsSharpen(options.creativeAdjustmentsSharpen)
            .creativeAdjustmentsTintBalance(options.creativeAdjustmentsTintBalance)
            .creativeAdjustmentsVibrance(options.creativeAdjustmentsVibrance)
            .creativeLook(options.creativeLook)
            .creativeLookFile(options.creativeLookFile)
            .creativeLookIntensity(options.creativeLookIntensity)
            .curvesCurveBlueHighlights(options.curvesCurveBlueHighlights)
            .curvesCurveBlueMidtones(options.curvesCurveBlueMidtones)
            .curvesCurveBlueShadows(options.curvesCurveBlueShadows)
            .curvesCurveGreenHighlights(options.curvesCurveGreenHighlights)
            .curvesCurveGreenMidtones(options.curvesCurveGreenMidtones)
            .curvesCurveGreenShadows(options.curvesCurveGreenShadows)
            .curvesCurveMasterHighlights(options.curvesCurveMasterHighlights)
            .curvesCurveMasterMidtones(options.curvesCurveMasterMidtones)
            .curvesCurveMasterShadows(options.curvesCurveMasterShadows)
            .curvesCurveRedHighlights(options.curvesCurveRedHighlights)
            .curvesCurveRedMidtones(options.curvesCurveRedMidtones)
            .curvesCurveRedShadows(options.curvesCurveRedShadows)
            .highDynamicRange(options.highDynamicRange)
            .hslSecondaryCorrectionContrast(options.hslSecondaryCorrectionContrast)
            .hslSecondaryCorrectionCorrectionWheel(options.hslSecondaryCorrectionCorrectionWheel)
            .hslSecondaryCorrectionSaturation(options.hslSecondaryCorrectionSaturation)
            .hslSecondaryCorrectionSharpen(options.hslSecondaryCorrectionSharpen)
            .hslSecondaryCorrectionTemperature(options.hslSecondaryCorrectionTemperature)
            .hslSecondaryCorrectionTint(options.hslSecondaryCorrectionTint)
            .hslSecondaryKeyHueCenter(options.hslSecondaryKeyHueCenter)
            .hslSecondaryKeyHueEnabled(options.hslSecondaryKeyHueEnabled)
            .hslSecondaryKeyHueRange(options.hslSecondaryKeyHueRange)
            .hslSecondaryKeyHueSoftness(options.hslSecondaryKeyHueSoftness)
            .hslSecondaryKeyInvertMask(options.hslSecondaryKeyInvertMask)
            .hslSecondaryKeyLightnessEnabled(options.hslSecondaryKeyLightnessEnabled)
            .hslSecondaryKeyLightnessHigh(options.hslSecondaryKeyLightnessHigh)
            .hslSecondaryKeyLightnessLow(options.hslSecondaryKeyLightnessLow)
            .hslSecondaryKeyLightnessSoftness(options.hslSecondaryKeyLightnessSoftness)
            .hslSecondaryKeyMaskStyle(options.hslSecondaryKeyMaskStyle)
            .hslSecondaryKeySaturationEnabled(options.hslSecondaryKeySaturationEnabled)
            .hslSecondaryKeySaturationHigh(options.hslSecondaryKeySaturationHigh)
            .hslSecondaryKeySaturationLow(options.hslSecondaryKeySaturationLow)
            .hslSecondaryKeySaturationSoftness(options.hslSecondaryKeySaturationSoftness)
            .hslSecondaryKeyShowMask(options.hslSecondaryKeyShowMask)
            .hslSecondaryRefineBlur(options.hslSecondaryRefineBlur)
            .hslSecondaryRefineDenoise(options.hslSecondaryRefineDenoise)
            .vignetteVignetteAmount(options.vignetteVignetteAmount)
            .vignetteVignetteFeather(options.vignetteVignetteFeather)
            .vignetteVignetteMidpoint(options.vignetteVignetteMidpoint)
            .vignetteVignetteRoundness(options.vignetteVignetteRoundness));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorLink(Integer sourceLayer, Long sampleSource, Double clip, Boolean stencilOriginalAlpha, Double opacity, Long blendingMode) throws ApiException {
        return createColorLink(CreateColorLinkOptions.builder().sourceLayer(sourceLayer).sampleSource(sampleSource).clip(clip).stencilOriginalAlpha(stencilOriginalAlpha).opacity(opacity).blendingMode(blendingMode).build());
    }

    /**
     * Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Link` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorLink(CreateColorLinkOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createColorLink(new CreateColorLinkRequest()
            .blendingMode(options.blendingMode)
            .clip(options.clip)
            .opacity(options.opacity)
            .sampleSource(options.sampleSource)
            .sourceLayer(options.sourceLayer)
            .stencilOriginalAlpha(options.stencilOriginalAlpha));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorNeutralizer(Color4 shadowsUnbalance, Color4 shadowsBalance, Color4 midtonesUnbalance, Color4 midtonesBalance, Color4 highlightsUnbalance, Color4 highlightsBalance, Double pinning, Double blendWOriginal, Double darks, Double brights, Double contrast, Long view) throws ApiException {
        return createColorNeutralizer(CreateColorNeutralizerOptions.builder().shadowsUnbalance(shadowsUnbalance).shadowsBalance(shadowsBalance).midtonesUnbalance(midtonesUnbalance).midtonesBalance(midtonesBalance).highlightsUnbalance(highlightsUnbalance).highlightsBalance(highlightsBalance).pinning(pinning).blendWOriginal(blendWOriginal).darks(darks).brights(brights).contrast(contrast).view(view).build());
    }

    /**
     * Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Neutralizer` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorNeutralizer(CreateColorNeutralizerOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createColorNeutralizer(new CreateColorNeutralizerRequest()
            .blendWOriginal(options.blendWOriginal)
            .brights(options.brights)
            .contrast(options.contrast)
            .darks(options.darks)
            .highlightsBalance(options.highlightsBalance)
            .highlightsUnbalance(options.highlightsUnbalance)
            .midtonesBalance(options.midtonesBalance)
            .midtonesUnbalance(options.midtonesUnbalance)
            .pinning(options.pinning)
            .shadowsBalance(options.shadowsBalance)
            .shadowsUnbalance(options.shadowsUnbalance)
            .view(options.view));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorStabilizer(Double referenceFrame, Long stabilize, Vector2 blackPoint, Vector2 midPoint, Vector2 whitePoint, Double sampleSize) throws ApiException {
        return createColorStabilizer(CreateColorStabilizerOptions.builder().referenceFrame(referenceFrame).stabilize(stabilize).blackPoint(blackPoint).midPoint(midPoint).whitePoint(whitePoint).sampleSize(sampleSize).build());
    }

    /**
     * Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Stabilizer` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorStabilizer(CreateColorStabilizerOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createColorStabilizer(new CreateColorStabilizerRequest()
            .blackPoint(options.blackPoint)
            .midPoint(options.midPoint)
            .referenceFrame(options.referenceFrame)
            .sampleSize(options.sampleSize)
            .stabilize(options.stabilize)
            .whitePoint(options.whitePoint));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorama(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify, Boolean modifyModifyAlpha, Boolean modifyChangeEmptyPixels, Color4 pixelSelectionMatchingColor, Double pixelSelectionMatchingTolerance, Double pixelSelectionMatchingSoftness, Long pixelSelectionMatchingMode, Integer maskingMaskLayer, Long maskingMaskingMode, Boolean maskingCompositeOverLayer, Double blend) throws ApiException {
        return createColorama(CreateColoramaOptions.builder().inputPhaseMode(inputPhaseMode).inputPhaseAddPhase(inputPhaseAddPhase).inputPhaseAddPhaseFrom(inputPhaseAddPhaseFrom).inputPhaseAddMode(inputPhaseAddMode).inputPhasePhaseShift(inputPhasePhaseShift).outputCycleUsePresetPalette(outputCycleUsePresetPalette).outputCyclePalette(outputCyclePalette).outputCycleCycles(outputCycleCycles).outputCycleInterpolatePalette(outputCycleInterpolatePalette).modifyModify(modifyModify).modifyModifyAlpha(modifyModifyAlpha).modifyChangeEmptyPixels(modifyChangeEmptyPixels).pixelSelectionMatchingColor(pixelSelectionMatchingColor).pixelSelectionMatchingTolerance(pixelSelectionMatchingTolerance).pixelSelectionMatchingSoftness(pixelSelectionMatchingSoftness).pixelSelectionMatchingMode(pixelSelectionMatchingMode).maskingMaskLayer(maskingMaskLayer).maskingMaskingMode(maskingMaskingMode).maskingCompositeOverLayer(maskingCompositeOverLayer).blend(blend).build());
    }

    /**
     * Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Colorama` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorama(CreateColoramaOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createColorama(new CreateColoramaRequest()
            .blend(options.blend)
            .inputPhaseAddMode(options.inputPhaseAddMode)
            .inputPhaseAddPhase(options.inputPhaseAddPhase)
            .inputPhaseAddPhaseFrom(options.inputPhaseAddPhaseFrom)
            .inputPhaseMode(options.inputPhaseMode)
            .inputPhasePhaseShift(options.inputPhasePhaseShift)
            .maskingCompositeOverLayer(options.maskingCompositeOverLayer)
            .maskingMaskLayer(options.maskingMaskLayer)
            .maskingMaskingMode(options.maskingMaskingMode)
            .modifyChangeEmptyPixels(options.modifyChangeEmptyPixels)
            .modifyModify(options.modifyModify)
            .modifyModifyAlpha(options.modifyModifyAlpha)
            .outputCycleCycles(options.outputCycleCycles)
            .outputCycleInterpolatePalette(options.outputCycleInterpolatePalette)
            .outputCyclePalette(options.outputCyclePalette)
            .outputCycleUsePresetPalette(options.outputCycleUsePresetPalette)
            .pixelSelectionMatchingColor(options.pixelSelectionMatchingColor)
            .pixelSelectionMatchingMode(options.pixelSelectionMatchingMode)
            .pixelSelectionMatchingSoftness(options.pixelSelectionMatchingSoftness)
            .pixelSelectionMatchingTolerance(options.pixelSelectionMatchingTolerance));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createConvolutionKernel(Double k1, Double k2, Double k3, Double k4, Double k5, Double k6, Double k7, Double k8, Double k9, Double scale, Double offset, Boolean absolute, Double blendWithOriginal) throws ApiException {
        return createConvolutionKernel(CreateConvolutionKernelOptions.builder().k1(k1).k2(k2).k3(k3).k4(k4).k5(k5).k6(k6).k7(k7).k8(k8).k9(k9).scale(scale).offset(offset).absolute(absolute).blendWithOriginal(blendWithOriginal).build());
    }

    /**
     * Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Convolution Kernel` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createConvolutionKernel(CreateConvolutionKernelOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createConvolutionKernel(new CreateConvolutionKernelRequest()
            .absolute(options.absolute)
            .blendWithOriginal(options.blendWithOriginal)
            .k1(options.k1)
            .k2(options.k2)
            .k3(options.k3)
            .k4(options.k4)
            .k5(options.k5)
            .k6(options.k6)
            .k7(options.k7)
            .k8(options.k8)
            .k9(options.k9)
            .offset(options.offset)
            .scale(options.scale));
    }

    /**
     * Create a configured `Curves` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCurves() throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createCurves(new java.util.HashMap<String, Object>());
    }

    /**
     * Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param style Equalize (0: RGB, 1: Brightness, 2: Photoshop Style).
     * @param amount Amount to Equalize [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEqualize(Long style, Double amount) throws ApiException {
        return createEqualize(CreateEqualizeOptions.builder().style(style).amount(amount).build());
    }

    /**
     * Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Equalize` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEqualize(CreateEqualizeOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createEqualize(new CreateEqualizeRequest()
            .amount(options.amount)
            .style(options.style));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createExposure(Long channels, Double masterExposure, Double masterOffset, Double masterGamma, Double redRedExposure, Double redRedOffset, Double redRedGamma, Double greenGreenExposure, Double greenGreenOffset, Double greenGreenGamma, Double blueBlueExposure, Double blueBlueOffset, Double blueBlueGamma, Boolean bypassLinearLight) throws ApiException {
        return createExposure(CreateExposureOptions.builder().channels(channels).masterExposure(masterExposure).masterOffset(masterOffset).masterGamma(masterGamma).redRedExposure(redRedExposure).redRedOffset(redRedOffset).redRedGamma(redRedGamma).greenGreenExposure(greenGreenExposure).greenGreenOffset(greenGreenOffset).greenGreenGamma(greenGreenGamma).blueBlueExposure(blueBlueExposure).blueBlueOffset(blueBlueOffset).blueBlueGamma(blueBlueGamma).bypassLinearLight(bypassLinearLight).build());
    }

    /**
     * Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Exposure` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createExposure(CreateExposureOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createExposure(new CreateExposureRequest()
            .blueBlueExposure(options.blueBlueExposure)
            .blueBlueGamma(options.blueBlueGamma)
            .blueBlueOffset(options.blueBlueOffset)
            .bypassLinearLight(options.bypassLinearLight)
            .channels(options.channels)
            .greenGreenExposure(options.greenGreenExposure)
            .greenGreenGamma(options.greenGreenGamma)
            .greenGreenOffset(options.greenGreenOffset)
            .masterExposure(options.masterExposure)
            .masterGamma(options.masterGamma)
            .masterOffset(options.masterOffset)
            .redRedExposure(options.redRedExposure)
            .redRedGamma(options.redRedGamma)
            .redRedOffset(options.redRedOffset));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGammaPedestalGain(Double blackStretch, Double redGamma, Double redPedestal, Double redGain, Double greenGamma, Double greenPedestal, Double greenGain, Double blueGamma, Double bluePedestal, Double blueGain) throws ApiException {
        return createGammaPedestalGain(CreateGammaPedestalGainOptions.builder().blackStretch(blackStretch).redGamma(redGamma).redPedestal(redPedestal).redGain(redGain).greenGamma(greenGamma).greenPedestal(greenPedestal).greenGain(greenGain).blueGamma(blueGamma).bluePedestal(bluePedestal).blueGain(blueGain).build());
    }

    /**
     * Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gamma/Pedestal/Gain` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGammaPedestalGain(CreateGammaPedestalGainOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createGammaPedestalGain(new CreateGammaPedestalGainRequest()
            .blackStretch(options.blackStretch)
            .blueGain(options.blueGain)
            .blueGamma(options.blueGamma)
            .bluePedestal(options.bluePedestal)
            .greenGain(options.greenGain)
            .greenGamma(options.greenGamma)
            .greenPedestal(options.greenPedestal)
            .redGain(options.redGain)
            .redGamma(options.redGamma)
            .redPedestal(options.redPedestal));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createHueSaturation(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue, Double magentasSaturation, Double magentasLightness, Double magentasRangeStart, Double magentasRangeEnd, Double magentasStartFalloff, Double magentasEndFalloff, Boolean colorize, Double colorizeHue, Double colorizeSaturation, Double colorizeLightness) throws ApiException {
        return createHueSaturation(CreateHueSaturationOptions.builder().channelControl(channelControl).hue(hue).saturation(saturation).lightness(lightness).redsHue(redsHue).redsSaturation(redsSaturation).redsLightness(redsLightness).redsRangeStart(redsRangeStart).redsRangeEnd(redsRangeEnd).redsStartFalloff(redsStartFalloff).redsEndFalloff(redsEndFalloff).yellowsHue(yellowsHue).yellowsSaturation(yellowsSaturation).yellowsLightness(yellowsLightness).yellowsRangeStart(yellowsRangeStart).yellowsRangeEnd(yellowsRangeEnd).yellowsStartFalloff(yellowsStartFalloff).yellowsEndFalloff(yellowsEndFalloff).greensHue(greensHue).greensSaturation(greensSaturation).greensLightness(greensLightness).greensRangeStart(greensRangeStart).greensRangeEnd(greensRangeEnd).greensStartFalloff(greensStartFalloff).greensEndFalloff(greensEndFalloff).cyansHue(cyansHue).cyansSaturation(cyansSaturation).cyansLightness(cyansLightness).cyansRangeStart(cyansRangeStart).cyansRangeEnd(cyansRangeEnd).cyansStartFalloff(cyansStartFalloff).cyansEndFalloff(cyansEndFalloff).bluesHue(bluesHue).bluesSaturation(bluesSaturation).bluesLightness(bluesLightness).bluesRangeStart(bluesRangeStart).bluesRangeEnd(bluesRangeEnd).bluesStartFalloff(bluesStartFalloff).bluesEndFalloff(bluesEndFalloff).magentasHue(magentasHue).magentasSaturation(magentasSaturation).magentasLightness(magentasLightness).magentasRangeStart(magentasRangeStart).magentasRangeEnd(magentasRangeEnd).magentasStartFalloff(magentasStartFalloff).magentasEndFalloff(magentasEndFalloff).colorize(colorize).colorizeHue(colorizeHue).colorizeSaturation(colorizeSaturation).colorizeLightness(colorizeLightness).build());
    }

    /**
     * Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Hue/Saturation` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createHueSaturation(CreateHueSaturationOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createHueSaturation(new CreateHueSaturationRequest()
            .bluesEndFalloff(options.bluesEndFalloff)
            .bluesHue(options.bluesHue)
            .bluesLightness(options.bluesLightness)
            .bluesRangeEnd(options.bluesRangeEnd)
            .bluesRangeStart(options.bluesRangeStart)
            .bluesSaturation(options.bluesSaturation)
            .bluesStartFalloff(options.bluesStartFalloff)
            .channelControl(options.channelControl)
            .colorize(options.colorize)
            .colorizeHue(options.colorizeHue)
            .colorizeLightness(options.colorizeLightness)
            .colorizeSaturation(options.colorizeSaturation)
            .cyansEndFalloff(options.cyansEndFalloff)
            .cyansHue(options.cyansHue)
            .cyansLightness(options.cyansLightness)
            .cyansRangeEnd(options.cyansRangeEnd)
            .cyansRangeStart(options.cyansRangeStart)
            .cyansSaturation(options.cyansSaturation)
            .cyansStartFalloff(options.cyansStartFalloff)
            .greensEndFalloff(options.greensEndFalloff)
            .greensHue(options.greensHue)
            .greensLightness(options.greensLightness)
            .greensRangeEnd(options.greensRangeEnd)
            .greensRangeStart(options.greensRangeStart)
            .greensSaturation(options.greensSaturation)
            .greensStartFalloff(options.greensStartFalloff)
            .hue(options.hue)
            .lightness(options.lightness)
            .magentasEndFalloff(options.magentasEndFalloff)
            .magentasHue(options.magentasHue)
            .magentasLightness(options.magentasLightness)
            .magentasRangeEnd(options.magentasRangeEnd)
            .magentasRangeStart(options.magentasRangeStart)
            .magentasSaturation(options.magentasSaturation)
            .magentasStartFalloff(options.magentasStartFalloff)
            .redsEndFalloff(options.redsEndFalloff)
            .redsHue(options.redsHue)
            .redsLightness(options.redsLightness)
            .redsRangeEnd(options.redsRangeEnd)
            .redsRangeStart(options.redsRangeStart)
            .redsSaturation(options.redsSaturation)
            .redsStartFalloff(options.redsStartFalloff)
            .saturation(options.saturation)
            .yellowsEndFalloff(options.yellowsEndFalloff)
            .yellowsHue(options.yellowsHue)
            .yellowsLightness(options.yellowsLightness)
            .yellowsRangeEnd(options.yellowsRangeEnd)
            .yellowsRangeStart(options.yellowsRangeStart)
            .yellowsSaturation(options.yellowsSaturation)
            .yellowsStartFalloff(options.yellowsStartFalloff));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLeaveColor(Double amount, Color4 color, Double tolerance, Double edgeSoftness, Long matchColors) throws ApiException {
        return createLeaveColor(CreateLeaveColorOptions.builder().amount(amount).color(color).tolerance(tolerance).edgeSoftness(edgeSoftness).matchColors(matchColors).build());
    }

    /**
     * Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Leave Color` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLeaveColor(CreateLeaveColorOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createLeaveColor(new CreateLeaveColorRequest()
            .amount(options.amount)
            .color(options.color)
            .edgeSoftness(options.edgeSoftness)
            .matchColors(options.matchColors)
            .tolerance(options.tolerance));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLevels(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack, Double blueOutWhite, Long blueClipToOutputBlack, Long blueClipToOutputWhite, Double alphaInBlack, Double alphaInWhite, Double alphaGamma, Double alphaOutBlack, Double alphaOutWhite, Long alphaClipToOutputBlack, Long alphaClipToOutputWhite) throws ApiException {
        return createLevels(CreateLevelsOptions.builder().channel(channel).inBlack(inBlack).inWhite(inWhite).gamma(gamma).outBlack(outBlack).outWhite(outWhite).clipToOutputBlack(clipToOutputBlack).clipToOutputWhite(clipToOutputWhite).redInBlack(redInBlack).redInWhite(redInWhite).redGamma(redGamma).redOutBlack(redOutBlack).redOutWhite(redOutWhite).redClipToOutputBlack(redClipToOutputBlack).redClipToOutputWhite(redClipToOutputWhite).greenInBlack(greenInBlack).greenInWhite(greenInWhite).greenGamma(greenGamma).greenOutBlack(greenOutBlack).greenOutWhite(greenOutWhite).greenClipToOutputBlack(greenClipToOutputBlack).greenClipToOutputWhite(greenClipToOutputWhite).blueInBlack(blueInBlack).blueInWhite(blueInWhite).blueGamma(blueGamma).blueOutBlack(blueOutBlack).blueOutWhite(blueOutWhite).blueClipToOutputBlack(blueClipToOutputBlack).blueClipToOutputWhite(blueClipToOutputWhite).alphaInBlack(alphaInBlack).alphaInWhite(alphaInWhite).alphaGamma(alphaGamma).alphaOutBlack(alphaOutBlack).alphaOutWhite(alphaOutWhite).alphaClipToOutputBlack(alphaClipToOutputBlack).alphaClipToOutputWhite(alphaClipToOutputWhite).build());
    }

    /**
     * Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Levels` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLevels(CreateLevelsOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createLevels(new CreateLevelsRequest()
            .alphaClipToOutputBlack(options.alphaClipToOutputBlack)
            .alphaClipToOutputWhite(options.alphaClipToOutputWhite)
            .alphaGamma(options.alphaGamma)
            .alphaInBlack(options.alphaInBlack)
            .alphaInWhite(options.alphaInWhite)
            .alphaOutBlack(options.alphaOutBlack)
            .alphaOutWhite(options.alphaOutWhite)
            .blueClipToOutputBlack(options.blueClipToOutputBlack)
            .blueClipToOutputWhite(options.blueClipToOutputWhite)
            .blueGamma(options.blueGamma)
            .blueInBlack(options.blueInBlack)
            .blueInWhite(options.blueInWhite)
            .blueOutBlack(options.blueOutBlack)
            .blueOutWhite(options.blueOutWhite)
            .channel(options.channel)
            .clipToOutputBlack(options.clipToOutputBlack)
            .clipToOutputWhite(options.clipToOutputWhite)
            .gamma(options.gamma)
            .greenClipToOutputBlack(options.greenClipToOutputBlack)
            .greenClipToOutputWhite(options.greenClipToOutputWhite)
            .greenGamma(options.greenGamma)
            .greenInBlack(options.greenInBlack)
            .greenInWhite(options.greenInWhite)
            .greenOutBlack(options.greenOutBlack)
            .greenOutWhite(options.greenOutWhite)
            .inBlack(options.inBlack)
            .inWhite(options.inWhite)
            .outBlack(options.outBlack)
            .outWhite(options.outWhite)
            .redClipToOutputBlack(options.redClipToOutputBlack)
            .redClipToOutputWhite(options.redClipToOutputWhite)
            .redGamma(options.redGamma)
            .redInBlack(options.redInBlack)
            .redInWhite(options.redInWhite)
            .redOutBlack(options.redOutBlack)
            .redOutWhite(options.redOutWhite));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLevelsIndividualControls(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite, Double blueBlueGamma, Double blueBlueOutBlack, Double blueBlueOutWhite, Double alphaAlphaInBlack, Double alphaAlphaInWhite, Double alphaAlphaGamma, Double alphaAlphaOutBlack, Double alphaAlphaOutWhite, Long clipToOutputBlack, Long clipToOutputWhite) throws ApiException {
        return createLevelsIndividualControls(CreateLevelsIndividualControlsOptions.builder().rgbRgbInBlack(rgbRgbInBlack).rgbRgbInWhite(rgbRgbInWhite).rgbRgbGamma(rgbRgbGamma).rgbRgbOutBlack(rgbRgbOutBlack).rgbRgbOutWhite(rgbRgbOutWhite).redRedInBlack(redRedInBlack).redRedInWhite(redRedInWhite).redRedGamma(redRedGamma).redRedOutBlack(redRedOutBlack).redRedOutWhite(redRedOutWhite).greenGreenInBlack(greenGreenInBlack).greenGreenInWhite(greenGreenInWhite).greenGreenGamma(greenGreenGamma).greenGreenOutBlack(greenGreenOutBlack).greenGreenOutWhite(greenGreenOutWhite).blueBlueInBlack(blueBlueInBlack).blueBlueInWhite(blueBlueInWhite).blueBlueGamma(blueBlueGamma).blueBlueOutBlack(blueBlueOutBlack).blueBlueOutWhite(blueBlueOutWhite).alphaAlphaInBlack(alphaAlphaInBlack).alphaAlphaInWhite(alphaAlphaInWhite).alphaAlphaGamma(alphaAlphaGamma).alphaAlphaOutBlack(alphaAlphaOutBlack).alphaAlphaOutWhite(alphaAlphaOutWhite).clipToOutputBlack(clipToOutputBlack).clipToOutputWhite(clipToOutputWhite).build());
    }

    /**
     * Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Levels (Individual Controls)` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLevelsIndividualControls(CreateLevelsIndividualControlsOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createLevelsIndividualControls(new CreateLevelsIndividualControlsRequest()
            .alphaAlphaGamma(options.alphaAlphaGamma)
            .alphaAlphaInBlack(options.alphaAlphaInBlack)
            .alphaAlphaInWhite(options.alphaAlphaInWhite)
            .alphaAlphaOutBlack(options.alphaAlphaOutBlack)
            .alphaAlphaOutWhite(options.alphaAlphaOutWhite)
            .blueBlueGamma(options.blueBlueGamma)
            .blueBlueInBlack(options.blueBlueInBlack)
            .blueBlueInWhite(options.blueBlueInWhite)
            .blueBlueOutBlack(options.blueBlueOutBlack)
            .blueBlueOutWhite(options.blueBlueOutWhite)
            .clipToOutputBlack(options.clipToOutputBlack)
            .clipToOutputWhite(options.clipToOutputWhite)
            .greenGreenGamma(options.greenGreenGamma)
            .greenGreenInBlack(options.greenGreenInBlack)
            .greenGreenInWhite(options.greenGreenInWhite)
            .greenGreenOutBlack(options.greenGreenOutBlack)
            .greenGreenOutWhite(options.greenGreenOutWhite)
            .redRedGamma(options.redRedGamma)
            .redRedInBlack(options.redRedInBlack)
            .redRedInWhite(options.redRedInWhite)
            .redRedOutBlack(options.redRedOutBlack)
            .redRedOutWhite(options.redRedOutWhite)
            .rgbRgbGamma(options.rgbRgbGamma)
            .rgbRgbInBlack(options.rgbRgbInBlack)
            .rgbRgbInWhite(options.rgbRgbInWhite)
            .rgbRgbOutBlack(options.rgbRgbOutBlack)
            .rgbRgbOutWhite(options.rgbRgbOutWhite));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMultiToneTint(Long tones, Color4 highlights, Color4 brights, Color4 midtones, Color4 darktones, Color4 shadows, Double blend) throws ApiException {
        return createMultiToneTint(CreateMultiToneTintOptions.builder().tones(tones).highlights(highlights).brights(brights).midtones(midtones).darktones(darktones).shadows(shadows).blend(blend).build());
    }

    /**
     * Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Multi-Tone Tint` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMultiToneTint(CreateMultiToneTintOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createMultiToneTint(new CreateMultiToneTintRequest()
            .blend(options.blend)
            .brights(options.brights)
            .darktones(options.darktones)
            .highlights(options.highlights)
            .midtones(options.midtones)
            .shadows(options.shadows)
            .tones(options.tones));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOCIOCDLTransform(String file, String cccId, Double slopeRed, Double slopeGreen, Double slopeBlue, Double offsetRed, Double offsetGreen, Double offsetBlue, Double powerRed, Double powerGreen, Double powerBlue, Double saturation, Long style, Long direction) throws ApiException {
        return createOCIOCDLTransform(CreateOCIOCDLTransformOptions.builder().file(file).cccId(cccId).slopeRed(slopeRed).slopeGreen(slopeGreen).slopeBlue(slopeBlue).offsetRed(offsetRed).offsetGreen(offsetGreen).offsetBlue(offsetBlue).powerRed(powerRed).powerGreen(powerGreen).powerBlue(powerBlue).saturation(saturation).style(style).direction(direction).build());
    }

    /**
     * Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO CDL Transform` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOCIOCDLTransform(CreateOCIOCDLTransformOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createOCIOCDLTransform(new CreateOCIOCDLTransformRequest()
            .cccId(options.cccId)
            .direction(options.direction)
            ._file(options.file)
            .offsetBlue(options.offsetBlue)
            .offsetGreen(options.offsetGreen)
            .offsetRed(options.offsetRed)
            .powerBlue(options.powerBlue)
            .powerGreen(options.powerGreen)
            .powerRed(options.powerRed)
            .saturation(options.saturation)
            .slopeBlue(options.slopeBlue)
            .slopeGreen(options.slopeGreen)
            .slopeRed(options.slopeRed)
            .style(options.style));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOCIOColorSpaceTransform(Long config, String configFile, Long source, String sourceName, Long destination, String destinationName, Long direction) throws ApiException {
        return createOCIOColorSpaceTransform(CreateOCIOColorSpaceTransformOptions.builder().config(config).configFile(configFile).source(source).sourceName(sourceName).destination(destination).destinationName(destinationName).direction(direction).build());
    }

    /**
     * Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO Color Space Transform` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOCIOColorSpaceTransform(CreateOCIOColorSpaceTransformOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createOCIOColorSpaceTransform(new CreateOCIOColorSpaceTransformRequest()
            .config(options.config)
            .configFile(options.configFile)
            .destination(options.destination)
            .destinationName(options.destinationName)
            .direction(options.direction)
            .source(options.source)
            .sourceName(options.sourceName));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOCIODisplayTransform(Long config, String configFile, Long source, String sourceName, Long display, String displayName, Long view, String viewName, Long direction) throws ApiException {
        return createOCIODisplayTransform(CreateOCIODisplayTransformOptions.builder().config(config).configFile(configFile).source(source).sourceName(sourceName).display(display).displayName(displayName).view(view).viewName(viewName).direction(direction).build());
    }

    /**
     * Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO Display Transform` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOCIODisplayTransform(CreateOCIODisplayTransformOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createOCIODisplayTransform(new CreateOCIODisplayTransformRequest()
            .config(options.config)
            .configFile(options.configFile)
            .direction(options.direction)
            .display(options.display)
            .displayName(options.displayName)
            .source(options.source)
            .sourceName(options.sourceName)
            .view(options.view)
            .viewName(options.viewName));
    }

    /**
     * Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param file File.
     * @param cccId CCC ID.
     * @param interpolation Interpolation (0: Nearest, 1: Linear, 2: Tetrahedral, 3: Best).
     * @param direction Direction (0: Forward, 1: Inverse).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOCIOFileTransform(String file, String cccId, Long interpolation, Long direction) throws ApiException {
        return createOCIOFileTransform(CreateOCIOFileTransformOptions.builder().file(file).cccId(cccId).interpolation(interpolation).direction(direction).build());
    }

    /**
     * Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO File Transform` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOCIOFileTransform(CreateOCIOFileTransformOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createOCIOFileTransform(new CreateOCIOFileTransformRequest()
            .cccId(options.cccId)
            .direction(options.direction)
            ._file(options.file)
            .interpolation(options.interpolation));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOCIOLookTransform(Long config, Long source, Long destination, Long look, String looks, Long direction) throws ApiException {
        return createOCIOLookTransform(CreateOCIOLookTransformOptions.builder().config(config).source(source).destination(destination).look(look).looks(looks).direction(direction).build());
    }

    /**
     * Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `OCIO Look Transform` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOCIOLookTransform(CreateOCIOLookTransformOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createOCIOLookTransform(new CreateOCIOLookTransformRequest()
            .config(options.config)
            .destination(options.destination)
            .direction(options.direction)
            .look(options.look)
            .looks(options.looks)
            .source(options.source));
    }

    /**
     * Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param phase Phase [range -1000..1000].
     * @param applyPhaseMapToAlpha Apply Phase Map To Alpha.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPSArbitraryMap(Double phase, Boolean applyPhaseMapToAlpha) throws ApiException {
        return createPSArbitraryMap(CreatePSArbitraryMapOptions.builder().phase(phase).applyPhaseMapToAlpha(applyPhaseMapToAlpha).build());
    }

    /**
     * Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `PS Arbitrary Map` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPSArbitraryMap(CreatePSArbitraryMapOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createPSArbitraryMap(new CreatePSArbitraryMapRequest()
            .applyPhaseMapToAlpha(options.applyPhaseMapToAlpha)
            .phase(options.phase));
    }

    /**
     * Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param filter Filter (0: Warming Filter (85), 1: Warming Filter (LBA), 2: Warming Filter (81), 3: Cooling Filter (80), 4: Cooling Filter (LBB), 5: Cooling Filter (82), 6: Red, 7: Orange, 8: Yellow, 9: Green, 10: Cyan, 11: Blue, 12: Violet, 13: Magenta, 14: Sepia, 15: Deep Red, 16: Deep Blue, 17: Deep Emerald, 18: Deep Yellow, 19: Underwater, 20: Custom).
     * @param color Color.
     * @param density Density [range 0..100].
     * @param preserveLuminosity Preserve Luminosity.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPhotoFilter(Long filter, Color4 color, Double density, Boolean preserveLuminosity) throws ApiException {
        return createPhotoFilter(CreatePhotoFilterOptions.builder().filter(filter).color(color).density(density).preserveLuminosity(preserveLuminosity).build());
    }

    /**
     * Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Photo Filter` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPhotoFilter(CreatePhotoFilterOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createPhotoFilter(new CreatePhotoFilterRequest()
            .color(options.color)
            .density(options.density)
            .filter(options.filter)
            .preserveLuminosity(options.preserveLuminosity));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSelectiveColor(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta, Double detailsWhitesWhitesYellow, Double detailsWhitesWhitesBlack, Double detailsNeutralsNeutralsCyan, Double detailsNeutralsNeutralsMagenta, Double detailsNeutralsNeutralsYellow, Double detailsNeutralsNeutralsBlack, Double detailsBlacksBlacksCyan, Double detailsBlacksBlacksMagenta, Double detailsBlacksBlacksYellow, Double detailsBlacksBlacksBlack) throws ApiException {
        return createSelectiveColor(CreateSelectiveColorOptions.builder().method(method).colors(colors).detailsRedsRedsCyan(detailsRedsRedsCyan).detailsRedsRedsMagenta(detailsRedsRedsMagenta).detailsRedsRedsYellow(detailsRedsRedsYellow).detailsRedsRedsBlack(detailsRedsRedsBlack).detailsYellowsYellowsCyan(detailsYellowsYellowsCyan).detailsYellowsYellowsMagenta(detailsYellowsYellowsMagenta).detailsYellowsYellowsYellow(detailsYellowsYellowsYellow).detailsYellowsYellowsBlack(detailsYellowsYellowsBlack).detailsGreensGreensCyan(detailsGreensGreensCyan).detailsGreensGreensMagenta(detailsGreensGreensMagenta).detailsGreensGreensYellow(detailsGreensGreensYellow).detailsGreensGreensBlack(detailsGreensGreensBlack).detailsCyansCyansCyan(detailsCyansCyansCyan).detailsCyansCyansMagenta(detailsCyansCyansMagenta).detailsCyansCyansYellow(detailsCyansCyansYellow).detailsCyansCyansBlack(detailsCyansCyansBlack).detailsBluesBluesCyan(detailsBluesBluesCyan).detailsBluesBluesMagenta(detailsBluesBluesMagenta).detailsBluesBluesYellow(detailsBluesBluesYellow).detailsBluesBluesBlack(detailsBluesBluesBlack).detailsMagentasMagentasCyan(detailsMagentasMagentasCyan).detailsMagentasMagentasMagenta(detailsMagentasMagentasMagenta).detailsMagentasMagentasYellow(detailsMagentasMagentasYellow).detailsMagentasMagentasBlack(detailsMagentasMagentasBlack).detailsWhitesWhitesCyan(detailsWhitesWhitesCyan).detailsWhitesWhitesMagenta(detailsWhitesWhitesMagenta).detailsWhitesWhitesYellow(detailsWhitesWhitesYellow).detailsWhitesWhitesBlack(detailsWhitesWhitesBlack).detailsNeutralsNeutralsCyan(detailsNeutralsNeutralsCyan).detailsNeutralsNeutralsMagenta(detailsNeutralsNeutralsMagenta).detailsNeutralsNeutralsYellow(detailsNeutralsNeutralsYellow).detailsNeutralsNeutralsBlack(detailsNeutralsNeutralsBlack).detailsBlacksBlacksCyan(detailsBlacksBlacksCyan).detailsBlacksBlacksMagenta(detailsBlacksBlacksMagenta).detailsBlacksBlacksYellow(detailsBlacksBlacksYellow).detailsBlacksBlacksBlack(detailsBlacksBlacksBlack).build());
    }

    /**
     * Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Selective Color` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSelectiveColor(CreateSelectiveColorOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createSelectiveColor(new CreateSelectiveColorRequest()
            .colors(options.colors)
            .detailsBlacksBlacksBlack(options.detailsBlacksBlacksBlack)
            .detailsBlacksBlacksCyan(options.detailsBlacksBlacksCyan)
            .detailsBlacksBlacksMagenta(options.detailsBlacksBlacksMagenta)
            .detailsBlacksBlacksYellow(options.detailsBlacksBlacksYellow)
            .detailsBluesBluesBlack(options.detailsBluesBluesBlack)
            .detailsBluesBluesCyan(options.detailsBluesBluesCyan)
            .detailsBluesBluesMagenta(options.detailsBluesBluesMagenta)
            .detailsBluesBluesYellow(options.detailsBluesBluesYellow)
            .detailsCyansCyansBlack(options.detailsCyansCyansBlack)
            .detailsCyansCyansCyan(options.detailsCyansCyansCyan)
            .detailsCyansCyansMagenta(options.detailsCyansCyansMagenta)
            .detailsCyansCyansYellow(options.detailsCyansCyansYellow)
            .detailsGreensGreensBlack(options.detailsGreensGreensBlack)
            .detailsGreensGreensCyan(options.detailsGreensGreensCyan)
            .detailsGreensGreensMagenta(options.detailsGreensGreensMagenta)
            .detailsGreensGreensYellow(options.detailsGreensGreensYellow)
            .detailsMagentasMagentasBlack(options.detailsMagentasMagentasBlack)
            .detailsMagentasMagentasCyan(options.detailsMagentasMagentasCyan)
            .detailsMagentasMagentasMagenta(options.detailsMagentasMagentasMagenta)
            .detailsMagentasMagentasYellow(options.detailsMagentasMagentasYellow)
            .detailsNeutralsNeutralsBlack(options.detailsNeutralsNeutralsBlack)
            .detailsNeutralsNeutralsCyan(options.detailsNeutralsNeutralsCyan)
            .detailsNeutralsNeutralsMagenta(options.detailsNeutralsNeutralsMagenta)
            .detailsNeutralsNeutralsYellow(options.detailsNeutralsNeutralsYellow)
            .detailsRedsRedsBlack(options.detailsRedsRedsBlack)
            .detailsRedsRedsCyan(options.detailsRedsRedsCyan)
            .detailsRedsRedsMagenta(options.detailsRedsRedsMagenta)
            .detailsRedsRedsYellow(options.detailsRedsRedsYellow)
            .detailsWhitesWhitesBlack(options.detailsWhitesWhitesBlack)
            .detailsWhitesWhitesCyan(options.detailsWhitesWhitesCyan)
            .detailsWhitesWhitesMagenta(options.detailsWhitesWhitesMagenta)
            .detailsWhitesWhitesYellow(options.detailsWhitesWhitesYellow)
            .detailsYellowsYellowsBlack(options.detailsYellowsYellowsBlack)
            .detailsYellowsYellowsCyan(options.detailsYellowsYellowsCyan)
            .detailsYellowsYellowsMagenta(options.detailsYellowsYellowsMagenta)
            .detailsYellowsYellowsYellow(options.detailsYellowsYellowsYellow)
            .method(options.method));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createShadowHighlight(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing, Boolean sceneDetect, Double moreOptionsShadowTonalWidth, Double moreOptionsShadowRadius, Double moreOptionsHighlightTonalWidth, Double moreOptionsHighlightRadius, Double moreOptionsColorCorrection, Double moreOptionsMidtoneContrast, Double moreOptionsBlackClip, Double moreOptionsWhiteClip, Double blend) throws ApiException {
        return createShadowHighlight(CreateShadowHighlightOptions.builder().autoAmounts(autoAmounts).shadowAmount(shadowAmount).highlightAmount(highlightAmount).temporalSmoothing(temporalSmoothing).sceneDetect(sceneDetect).moreOptionsShadowTonalWidth(moreOptionsShadowTonalWidth).moreOptionsShadowRadius(moreOptionsShadowRadius).moreOptionsHighlightTonalWidth(moreOptionsHighlightTonalWidth).moreOptionsHighlightRadius(moreOptionsHighlightRadius).moreOptionsColorCorrection(moreOptionsColorCorrection).moreOptionsMidtoneContrast(moreOptionsMidtoneContrast).moreOptionsBlackClip(moreOptionsBlackClip).moreOptionsWhiteClip(moreOptionsWhiteClip).blend(blend).build());
    }

    /**
     * Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Shadow/Highlight` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createShadowHighlight(CreateShadowHighlightOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createShadowHighlight(new CreateShadowHighlightRequest()
            .autoAmounts(options.autoAmounts)
            .blend(options.blend)
            .highlightAmount(options.highlightAmount)
            .moreOptionsBlackClip(options.moreOptionsBlackClip)
            .moreOptionsColorCorrection(options.moreOptionsColorCorrection)
            .moreOptionsHighlightRadius(options.moreOptionsHighlightRadius)
            .moreOptionsHighlightTonalWidth(options.moreOptionsHighlightTonalWidth)
            .moreOptionsMidtoneContrast(options.moreOptionsMidtoneContrast)
            .moreOptionsShadowRadius(options.moreOptionsShadowRadius)
            .moreOptionsShadowTonalWidth(options.moreOptionsShadowTonalWidth)
            .moreOptionsWhiteClip(options.moreOptionsWhiteClip)
            .sceneDetect(options.sceneDetect)
            .shadowAmount(options.shadowAmount)
            .temporalSmoothing(options.temporalSmoothing));
    }

    /**
     * Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param black Map Black To.
     * @param white Map White To.
     * @param amount Amount to Tint [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTint(Color4 black, Color4 white, Double amount) throws ApiException {
        return createTint(CreateTintOptions.builder().black(black).white(white).amount(amount).build());
    }

    /**
     * Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tint` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTint(CreateTintOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createTint(new CreateTintRequest()
            .amount(options.amount)
            .black(options.black)
            .white(options.white));
    }

    /**
     * Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param highlights Highlights.
     * @param midtones Midtones.
     * @param shadows Shadows.
     * @param blend Blend With Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTritone(Color4 highlights, Color4 midtones, Color4 shadows, Double blend) throws ApiException {
        return createTritone(CreateTritoneOptions.builder().highlights(highlights).midtones(midtones).shadows(shadows).blend(blend).build());
    }

    /**
     * Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tritone` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTritone(CreateTritoneOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createTritone(new CreateTritoneRequest()
            .blend(options.blend)
            .highlights(options.highlights)
            .midtones(options.midtones)
            .shadows(options.shadows));
    }

    /**
     * Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param vibrance Vibrance [range -100..100].
     * @param saturation Saturation [range -100..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVibrance(Double vibrance, Double saturation) throws ApiException {
        return createVibrance(CreateVibranceOptions.builder().vibrance(vibrance).saturation(saturation).build());
    }

    /**
     * Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vibrance` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVibrance(CreateVibranceOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createVibrance(new CreateVibranceRequest()
            .saturation(options.saturation)
            .vibrance(options.vibrance));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVideoLimiter(Long clipLevel, Long clipMethod, Long compressionBeforeClipping, Boolean gamutWarning, Color4 gamutWarningColor) throws ApiException {
        return createVideoLimiter(CreateVideoLimiterOptions.builder().clipLevel(clipLevel).clipMethod(clipMethod).compressionBeforeClipping(compressionBeforeClipping).gamutWarning(gamutWarning).gamutWarningColor(gamutWarningColor).build());
    }

    /**
     * Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Video Limiter` Color Correction effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVideoLimiter(CreateVideoLimiterOptions options) throws ApiException {
        return new ColorCorrectionEffectsAPI(configuration()).createVideoLimiter(new CreateVideoLimiterRequest()
            .clipLevel(options.clipLevel)
            .clipMethod(options.clipMethod)
            .compressionBeforeClipping(options.compressionBeforeClipping)
            .gamutWarning(options.gamutWarning)
            .gamutWarningColor(options.gamutWarningColor));
    }
}
