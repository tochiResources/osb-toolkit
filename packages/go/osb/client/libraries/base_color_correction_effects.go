package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// colorCorrectionEffectsBase is the stateless generated base client for ColorCorrectionEffects.
type colorCorrectionEffectsBase struct{}

// api returns the generated ColorCorrectionEffects service bound to the shared stateless native bridge.
func (c colorCorrectionEffectsBase) api() *osb.ColorCorrectionEffectsService {
	return osb.StatelessAPI().ColorCorrectionEffectsAPI
}

// CreateAutoColor: Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Auto Color` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateAutoColor(ctx context.Context, options osbClient.CreateAutoColorOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateAutoColorRequest()
	if options.BlackClip != nil {
		body.SetBlackClip(*options.BlackClip)
	}
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.SceneDetect != nil {
		body.SetSceneDetect(*options.SceneDetect)
	}
	if options.SnapNeutralMidtones != nil {
		body.SetSnapNeutralMidtones(*options.SnapNeutralMidtones)
	}
	if options.TemporalSmoothing != nil {
		body.SetTemporalSmoothing(*options.TemporalSmoothing)
	}
	if options.WhiteClip != nil {
		body.SetWhiteClip(*options.WhiteClip)
	}
	return c.api().CreateAutoColor(ctx).CreateAutoColorRequest(*body).Execute()
}

// CreateAutoContrast: Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Auto Contrast` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateAutoContrast(ctx context.Context, options osbClient.CreateAutoContrastOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateAutoContrastRequest()
	if options.BlackClip != nil {
		body.SetBlackClip(*options.BlackClip)
	}
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.SceneDetect != nil {
		body.SetSceneDetect(*options.SceneDetect)
	}
	if options.TemporalSmoothing != nil {
		body.SetTemporalSmoothing(*options.TemporalSmoothing)
	}
	if options.WhiteClip != nil {
		body.SetWhiteClip(*options.WhiteClip)
	}
	return c.api().CreateAutoContrast(ctx).CreateAutoContrastRequest(*body).Execute()
}

// CreateAutoLevels: Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Auto Levels` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateAutoLevels(ctx context.Context, options osbClient.CreateAutoLevelsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateAutoLevelsRequest()
	if options.BlackClip != nil {
		body.SetBlackClip(*options.BlackClip)
	}
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.SceneDetect != nil {
		body.SetSceneDetect(*options.SceneDetect)
	}
	if options.TemporalSmoothing != nil {
		body.SetTemporalSmoothing(*options.TemporalSmoothing)
	}
	if options.WhiteClip != nil {
		body.SetWhiteClip(*options.WhiteClip)
	}
	return c.api().CreateAutoLevels(ctx).CreateAutoLevelsRequest(*body).Execute()
}

// CreateBlackWhite: Create a configured `Black & White` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Black & White` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateBlackWhite(ctx context.Context, options osbClient.CreateBlackWhiteOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBlackWhiteRequest()
	if options.Blues != nil {
		body.SetBlues(*options.Blues)
	}
	if options.Cyans != nil {
		body.SetCyans(*options.Cyans)
	}
	if options.Greens != nil {
		body.SetGreens(*options.Greens)
	}
	if options.Magentas != nil {
		body.SetMagentas(*options.Magentas)
	}
	if options.Reds != nil {
		body.SetReds(*options.Reds)
	}
	if options.Tint != nil {
		body.SetTint(*options.Tint)
	}
	if options.TintColor != nil {
		body.SetTintColor(*options.TintColor)
	}
	if options.Yellows != nil {
		body.SetYellows(*options.Yellows)
	}
	return c.api().CreateBlackWhite(ctx).CreateBlackWhiteRequest(*body).Execute()
}

// CreateBrightnessContrast: Create a configured `Brightness & Contrast` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Brightness & Contrast` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateBrightnessContrast(ctx context.Context, options osbClient.CreateBrightnessContrastOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBrightnessContrastRequest()
	if options.Brightness != nil {
		body.SetBrightness(*options.Brightness)
	}
	if options.Contrast != nil {
		body.SetContrast(*options.Contrast)
	}
	if options.UseLegacy != nil {
		body.SetUseLegacy(*options.UseLegacy)
	}
	return c.api().CreateBrightnessContrast(ctx).CreateBrightnessContrastRequest(*body).Execute()
}

// CreateBroadcastColors: Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Broadcast Colors` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateBroadcastColors(ctx context.Context, options osbClient.CreateBroadcastColorsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBroadcastColorsRequest()
	if options.HowToMakeSafe != nil {
		body.SetHowToMakeSafe(*options.HowToMakeSafe)
	}
	if options.Locale != nil {
		body.SetLocale(*options.Locale)
	}
	if options.MaxSignal != nil {
		body.SetMaxSignal(*options.MaxSignal)
	}
	return c.api().CreateBroadcastColors(ctx).CreateBroadcastColorsRequest(*body).Execute()
}

// CreateChangeColor: Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Change Color` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateChangeColor(ctx context.Context, options osbClient.CreateChangeColorOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateChangeColorRequest()
	if options.ColorToChange != nil {
		body.SetColorToChange(*options.ColorToChange)
	}
	if options.HueTransform != nil {
		body.SetHueTransform(*options.HueTransform)
	}
	if options.InvertColorCorrectionMask != nil {
		body.SetInvertColorCorrectionMask(*options.InvertColorCorrectionMask)
	}
	if options.LightnessTransform != nil {
		body.SetLightnessTransform(*options.LightnessTransform)
	}
	if options.MatchColors != nil {
		body.SetMatchColors(*options.MatchColors)
	}
	if options.MatchingSoftness != nil {
		body.SetMatchingSoftness(*options.MatchingSoftness)
	}
	if options.MatchingTolerance != nil {
		body.SetMatchingTolerance(*options.MatchingTolerance)
	}
	if options.SaturationTransform != nil {
		body.SetSaturationTransform(*options.SaturationTransform)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	return c.api().CreateChangeColor(ctx).CreateChangeColorRequest(*body).Execute()
}

// CreateChangeToColor: Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Change to Color` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateChangeToColor(ctx context.Context, options osbClient.CreateChangeToColorOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateChangeToColorRequest()
	if options.Change != nil {
		body.SetChange(*options.Change)
	}
	if options.ChangeBy != nil {
		body.SetChangeBy(*options.ChangeBy)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.ToleranceGroupHue != nil {
		body.SetToleranceGroupHue(*options.ToleranceGroupHue)
	}
	if options.ToleranceGroupLightness != nil {
		body.SetToleranceGroupLightness(*options.ToleranceGroupLightness)
	}
	if options.ToleranceGroupSaturation != nil {
		body.SetToleranceGroupSaturation(*options.ToleranceGroupSaturation)
	}
	if options.ViewCorrectionMatte != nil {
		body.SetViewCorrectionMatte(*options.ViewCorrectionMatte)
	}
	return c.api().CreateChangeToColor(ctx).CreateChangeToColorRequest(*body).Execute()
}

// CreateChannelMixer: Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Channel Mixer` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateChannelMixer(ctx context.Context, options osbClient.CreateChannelMixerOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateChannelMixerRequest()
	if options.Bb != nil {
		body.SetBb(*options.Bb)
	}
	if options.Bc != nil {
		body.SetBc(*options.Bc)
	}
	if options.Bg != nil {
		body.SetBg(*options.Bg)
	}
	if options.Br != nil {
		body.SetBr(*options.Br)
	}
	if options.Gb != nil {
		body.SetGb(*options.Gb)
	}
	if options.Gc != nil {
		body.SetGc(*options.Gc)
	}
	if options.Gg != nil {
		body.SetGg(*options.Gg)
	}
	if options.Gr != nil {
		body.SetGr(*options.Gr)
	}
	if options.Monochrome != nil {
		body.SetMonochrome(*options.Monochrome)
	}
	if options.Rb != nil {
		body.SetRb(*options.Rb)
	}
	if options.Rc != nil {
		body.SetRc(*options.Rc)
	}
	if options.Rg != nil {
		body.SetRg(*options.Rg)
	}
	if options.Rr != nil {
		body.SetRr(*options.Rr)
	}
	return c.api().CreateChannelMixer(ctx).CreateChannelMixerRequest(*body).Execute()
}

// CreateChannelOffset: Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Channel Offset` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateChannelOffset(ctx context.Context, options osbClient.CreateChannelOffsetOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateChannelOffsetRequest()
	if options.BluePhase != nil {
		body.SetBluePhase(*options.BluePhase)
	}
	if options.GreenPhase != nil {
		body.SetGreenPhase(*options.GreenPhase)
	}
	if options.Overflow != nil {
		body.SetOverflow(*options.Overflow)
	}
	if options.RedPhase != nil {
		body.SetRedPhase(*options.RedPhase)
	}
	return c.api().CreateChannelOffset(ctx).CreateChannelOffsetRequest(*body).Execute()
}

// CreateColorBalance: Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Balance` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateColorBalance(ctx context.Context, options osbClient.CreateColorBalanceOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorBalanceRequest()
	if options.HiBlue != nil {
		body.SetHiBlue(*options.HiBlue)
	}
	if options.HiGreen != nil {
		body.SetHiGreen(*options.HiGreen)
	}
	if options.HiRed != nil {
		body.SetHiRed(*options.HiRed)
	}
	if options.MidBlue != nil {
		body.SetMidBlue(*options.MidBlue)
	}
	if options.MidGreen != nil {
		body.SetMidGreen(*options.MidGreen)
	}
	if options.MidRed != nil {
		body.SetMidRed(*options.MidRed)
	}
	if options.PreserveLuminosity != nil {
		body.SetPreserveLuminosity(*options.PreserveLuminosity)
	}
	if options.ShadowBlue != nil {
		body.SetShadowBlue(*options.ShadowBlue)
	}
	if options.ShadowGreen != nil {
		body.SetShadowGreen(*options.ShadowGreen)
	}
	if options.ShadowRed != nil {
		body.SetShadowRed(*options.ShadowRed)
	}
	return c.api().CreateColorBalance(ctx).CreateColorBalanceRequest(*body).Execute()
}

// CreateColorBalanceHLS: Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Balance (HLS)` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateColorBalanceHLS(ctx context.Context, options osbClient.CreateColorBalanceHLSOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorBalanceHLSRequest()
	if options.Hue != nil {
		body.SetHue(*options.Hue)
	}
	if options.Lightness != nil {
		body.SetLightness(*options.Lightness)
	}
	if options.Saturation != nil {
		body.SetSaturation(*options.Saturation)
	}
	return c.api().CreateColorBalanceHLS(ctx).CreateColorBalanceHLSRequest(*body).Execute()
}

// CreateColorGrading: Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Grading` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateColorGrading(ctx context.Context, options osbClient.CreateColorGradingOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorGradingRequest()
	if options.BasicCorrectionInputLut != nil {
		body.SetBasicCorrectionInputLut(*options.BasicCorrectionInputLut)
	}
	if options.BasicCorrectionInputLutFile != nil {
		body.SetBasicCorrectionInputLutFile(*options.BasicCorrectionInputLutFile)
	}
	if options.BasicCorrectionSaturation != nil {
		body.SetBasicCorrectionSaturation(*options.BasicCorrectionSaturation)
	}
	if options.BasicCorrectionToneBlacks != nil {
		body.SetBasicCorrectionToneBlacks(*options.BasicCorrectionToneBlacks)
	}
	if options.BasicCorrectionToneContrast != nil {
		body.SetBasicCorrectionToneContrast(*options.BasicCorrectionToneContrast)
	}
	if options.BasicCorrectionToneExposure != nil {
		body.SetBasicCorrectionToneExposure(*options.BasicCorrectionToneExposure)
	}
	if options.BasicCorrectionToneHdrSpecular != nil {
		body.SetBasicCorrectionToneHdrSpecular(*options.BasicCorrectionToneHdrSpecular)
	}
	if options.BasicCorrectionToneHdrWhite != nil {
		body.SetBasicCorrectionToneHdrWhite(*options.BasicCorrectionToneHdrWhite)
	}
	if options.BasicCorrectionToneHighlights != nil {
		body.SetBasicCorrectionToneHighlights(*options.BasicCorrectionToneHighlights)
	}
	if options.BasicCorrectionToneShadows != nil {
		body.SetBasicCorrectionToneShadows(*options.BasicCorrectionToneShadows)
	}
	if options.BasicCorrectionToneWhites != nil {
		body.SetBasicCorrectionToneWhites(*options.BasicCorrectionToneWhites)
	}
	if options.BasicCorrectionWhiteBalanceTemperature != nil {
		body.SetBasicCorrectionWhiteBalanceTemperature(*options.BasicCorrectionWhiteBalanceTemperature)
	}
	if options.BasicCorrectionWhiteBalanceTint != nil {
		body.SetBasicCorrectionWhiteBalanceTint(*options.BasicCorrectionWhiteBalanceTint)
	}
	if options.ColorWheelsHighlightsWheel != nil {
		body.SetColorWheelsHighlightsWheel(*options.ColorWheelsHighlightsWheel)
	}
	if options.ColorWheelsMidtonesWheel != nil {
		body.SetColorWheelsMidtonesWheel(*options.ColorWheelsMidtonesWheel)
	}
	if options.ColorWheelsShadowsWheel != nil {
		body.SetColorWheelsShadowsWheel(*options.ColorWheelsShadowsWheel)
	}
	if options.CreativeAdjustmentsCreativeSaturation != nil {
		body.SetCreativeAdjustmentsCreativeSaturation(*options.CreativeAdjustmentsCreativeSaturation)
	}
	if options.CreativeAdjustmentsFadedFilm != nil {
		body.SetCreativeAdjustmentsFadedFilm(*options.CreativeAdjustmentsFadedFilm)
	}
	if options.CreativeAdjustmentsHighlightTint != nil {
		body.SetCreativeAdjustmentsHighlightTint(*options.CreativeAdjustmentsHighlightTint)
	}
	if options.CreativeAdjustmentsShadowTint != nil {
		body.SetCreativeAdjustmentsShadowTint(*options.CreativeAdjustmentsShadowTint)
	}
	if options.CreativeAdjustmentsSharpen != nil {
		body.SetCreativeAdjustmentsSharpen(*options.CreativeAdjustmentsSharpen)
	}
	if options.CreativeAdjustmentsTintBalance != nil {
		body.SetCreativeAdjustmentsTintBalance(*options.CreativeAdjustmentsTintBalance)
	}
	if options.CreativeAdjustmentsVibrance != nil {
		body.SetCreativeAdjustmentsVibrance(*options.CreativeAdjustmentsVibrance)
	}
	if options.CreativeLook != nil {
		body.SetCreativeLook(*options.CreativeLook)
	}
	if options.CreativeLookFile != nil {
		body.SetCreativeLookFile(*options.CreativeLookFile)
	}
	if options.CreativeLookIntensity != nil {
		body.SetCreativeLookIntensity(*options.CreativeLookIntensity)
	}
	if options.CurvesCurveBlueHighlights != nil {
		body.SetCurvesCurveBlueHighlights(*options.CurvesCurveBlueHighlights)
	}
	if options.CurvesCurveBlueMidtones != nil {
		body.SetCurvesCurveBlueMidtones(*options.CurvesCurveBlueMidtones)
	}
	if options.CurvesCurveBlueShadows != nil {
		body.SetCurvesCurveBlueShadows(*options.CurvesCurveBlueShadows)
	}
	if options.CurvesCurveGreenHighlights != nil {
		body.SetCurvesCurveGreenHighlights(*options.CurvesCurveGreenHighlights)
	}
	if options.CurvesCurveGreenMidtones != nil {
		body.SetCurvesCurveGreenMidtones(*options.CurvesCurveGreenMidtones)
	}
	if options.CurvesCurveGreenShadows != nil {
		body.SetCurvesCurveGreenShadows(*options.CurvesCurveGreenShadows)
	}
	if options.CurvesCurveMasterHighlights != nil {
		body.SetCurvesCurveMasterHighlights(*options.CurvesCurveMasterHighlights)
	}
	if options.CurvesCurveMasterMidtones != nil {
		body.SetCurvesCurveMasterMidtones(*options.CurvesCurveMasterMidtones)
	}
	if options.CurvesCurveMasterShadows != nil {
		body.SetCurvesCurveMasterShadows(*options.CurvesCurveMasterShadows)
	}
	if options.CurvesCurveRedHighlights != nil {
		body.SetCurvesCurveRedHighlights(*options.CurvesCurveRedHighlights)
	}
	if options.CurvesCurveRedMidtones != nil {
		body.SetCurvesCurveRedMidtones(*options.CurvesCurveRedMidtones)
	}
	if options.CurvesCurveRedShadows != nil {
		body.SetCurvesCurveRedShadows(*options.CurvesCurveRedShadows)
	}
	if options.HighDynamicRange != nil {
		body.SetHighDynamicRange(*options.HighDynamicRange)
	}
	if options.HslSecondaryCorrectionContrast != nil {
		body.SetHslSecondaryCorrectionContrast(*options.HslSecondaryCorrectionContrast)
	}
	if options.HslSecondaryCorrectionCorrectionWheel != nil {
		body.SetHslSecondaryCorrectionCorrectionWheel(*options.HslSecondaryCorrectionCorrectionWheel)
	}
	if options.HslSecondaryCorrectionSaturation != nil {
		body.SetHslSecondaryCorrectionSaturation(*options.HslSecondaryCorrectionSaturation)
	}
	if options.HslSecondaryCorrectionSharpen != nil {
		body.SetHslSecondaryCorrectionSharpen(*options.HslSecondaryCorrectionSharpen)
	}
	if options.HslSecondaryCorrectionTemperature != nil {
		body.SetHslSecondaryCorrectionTemperature(*options.HslSecondaryCorrectionTemperature)
	}
	if options.HslSecondaryCorrectionTint != nil {
		body.SetHslSecondaryCorrectionTint(*options.HslSecondaryCorrectionTint)
	}
	if options.HslSecondaryKeyHueCenter != nil {
		body.SetHslSecondaryKeyHueCenter(*options.HslSecondaryKeyHueCenter)
	}
	if options.HslSecondaryKeyHueEnabled != nil {
		body.SetHslSecondaryKeyHueEnabled(*options.HslSecondaryKeyHueEnabled)
	}
	if options.HslSecondaryKeyHueRange != nil {
		body.SetHslSecondaryKeyHueRange(*options.HslSecondaryKeyHueRange)
	}
	if options.HslSecondaryKeyHueSoftness != nil {
		body.SetHslSecondaryKeyHueSoftness(*options.HslSecondaryKeyHueSoftness)
	}
	if options.HslSecondaryKeyInvertMask != nil {
		body.SetHslSecondaryKeyInvertMask(*options.HslSecondaryKeyInvertMask)
	}
	if options.HslSecondaryKeyLightnessEnabled != nil {
		body.SetHslSecondaryKeyLightnessEnabled(*options.HslSecondaryKeyLightnessEnabled)
	}
	if options.HslSecondaryKeyLightnessHigh != nil {
		body.SetHslSecondaryKeyLightnessHigh(*options.HslSecondaryKeyLightnessHigh)
	}
	if options.HslSecondaryKeyLightnessLow != nil {
		body.SetHslSecondaryKeyLightnessLow(*options.HslSecondaryKeyLightnessLow)
	}
	if options.HslSecondaryKeyLightnessSoftness != nil {
		body.SetHslSecondaryKeyLightnessSoftness(*options.HslSecondaryKeyLightnessSoftness)
	}
	if options.HslSecondaryKeyMaskStyle != nil {
		body.SetHslSecondaryKeyMaskStyle(*options.HslSecondaryKeyMaskStyle)
	}
	if options.HslSecondaryKeySaturationEnabled != nil {
		body.SetHslSecondaryKeySaturationEnabled(*options.HslSecondaryKeySaturationEnabled)
	}
	if options.HslSecondaryKeySaturationHigh != nil {
		body.SetHslSecondaryKeySaturationHigh(*options.HslSecondaryKeySaturationHigh)
	}
	if options.HslSecondaryKeySaturationLow != nil {
		body.SetHslSecondaryKeySaturationLow(*options.HslSecondaryKeySaturationLow)
	}
	if options.HslSecondaryKeySaturationSoftness != nil {
		body.SetHslSecondaryKeySaturationSoftness(*options.HslSecondaryKeySaturationSoftness)
	}
	if options.HslSecondaryKeyShowMask != nil {
		body.SetHslSecondaryKeyShowMask(*options.HslSecondaryKeyShowMask)
	}
	if options.HslSecondaryRefineBlur != nil {
		body.SetHslSecondaryRefineBlur(*options.HslSecondaryRefineBlur)
	}
	if options.HslSecondaryRefineDenoise != nil {
		body.SetHslSecondaryRefineDenoise(*options.HslSecondaryRefineDenoise)
	}
	if options.VignetteVignetteAmount != nil {
		body.SetVignetteVignetteAmount(*options.VignetteVignetteAmount)
	}
	if options.VignetteVignetteFeather != nil {
		body.SetVignetteVignetteFeather(*options.VignetteVignetteFeather)
	}
	if options.VignetteVignetteMidpoint != nil {
		body.SetVignetteVignetteMidpoint(*options.VignetteVignetteMidpoint)
	}
	if options.VignetteVignetteRoundness != nil {
		body.SetVignetteVignetteRoundness(*options.VignetteVignetteRoundness)
	}
	return c.api().CreateColorGrading(ctx).CreateColorGradingRequest(*body).Execute()
}

// CreateColorLink: Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Link` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateColorLink(ctx context.Context, options osbClient.CreateColorLinkOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorLinkRequest()
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.Clip != nil {
		body.SetClip(*options.Clip)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.SampleSource != nil {
		body.SetSampleSource(*options.SampleSource)
	}
	if options.SourceLayer != nil {
		body.SetSourceLayer(*options.SourceLayer)
	}
	if options.StencilOriginalAlpha != nil {
		body.SetStencilOriginalAlpha(*options.StencilOriginalAlpha)
	}
	return c.api().CreateColorLink(ctx).CreateColorLinkRequest(*body).Execute()
}

// CreateColorNeutralizer: Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Neutralizer` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateColorNeutralizer(ctx context.Context, options osbClient.CreateColorNeutralizerOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorNeutralizerRequest()
	if options.BlendWOriginal != nil {
		body.SetBlendWOriginal(*options.BlendWOriginal)
	}
	if options.Brights != nil {
		body.SetBrights(*options.Brights)
	}
	if options.Contrast != nil {
		body.SetContrast(*options.Contrast)
	}
	if options.Darks != nil {
		body.SetDarks(*options.Darks)
	}
	if options.HighlightsBalance != nil {
		body.SetHighlightsBalance(*options.HighlightsBalance)
	}
	if options.HighlightsUnbalance != nil {
		body.SetHighlightsUnbalance(*options.HighlightsUnbalance)
	}
	if options.MidtonesBalance != nil {
		body.SetMidtonesBalance(*options.MidtonesBalance)
	}
	if options.MidtonesUnbalance != nil {
		body.SetMidtonesUnbalance(*options.MidtonesUnbalance)
	}
	if options.Pinning != nil {
		body.SetPinning(*options.Pinning)
	}
	if options.ShadowsBalance != nil {
		body.SetShadowsBalance(*options.ShadowsBalance)
	}
	if options.ShadowsUnbalance != nil {
		body.SetShadowsUnbalance(*options.ShadowsUnbalance)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	return c.api().CreateColorNeutralizer(ctx).CreateColorNeutralizerRequest(*body).Execute()
}

// CreateColorStabilizer: Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Stabilizer` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateColorStabilizer(ctx context.Context, options osbClient.CreateColorStabilizerOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorStabilizerRequest()
	if options.BlackPoint != nil {
		body.SetBlackPoint(*options.BlackPoint)
	}
	if options.MidPoint != nil {
		body.SetMidPoint(*options.MidPoint)
	}
	if options.ReferenceFrame != nil {
		body.SetReferenceFrame(*options.ReferenceFrame)
	}
	if options.SampleSize != nil {
		body.SetSampleSize(*options.SampleSize)
	}
	if options.Stabilize != nil {
		body.SetStabilize(*options.Stabilize)
	}
	if options.WhitePoint != nil {
		body.SetWhitePoint(*options.WhitePoint)
	}
	return c.api().CreateColorStabilizer(ctx).CreateColorStabilizerRequest(*body).Execute()
}

// CreateColorama: Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Colorama` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateColorama(ctx context.Context, options osbClient.CreateColoramaOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColoramaRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.InputPhaseAddMode != nil {
		body.SetInputPhaseAddMode(*options.InputPhaseAddMode)
	}
	if options.InputPhaseAddPhase != nil {
		body.SetInputPhaseAddPhase(*options.InputPhaseAddPhase)
	}
	if options.InputPhaseAddPhaseFrom != nil {
		body.SetInputPhaseAddPhaseFrom(*options.InputPhaseAddPhaseFrom)
	}
	if options.InputPhaseMode != nil {
		body.SetInputPhaseMode(*options.InputPhaseMode)
	}
	if options.InputPhasePhaseShift != nil {
		body.SetInputPhasePhaseShift(*options.InputPhasePhaseShift)
	}
	if options.MaskingCompositeOverLayer != nil {
		body.SetMaskingCompositeOverLayer(*options.MaskingCompositeOverLayer)
	}
	if options.MaskingMaskLayer != nil {
		body.SetMaskingMaskLayer(*options.MaskingMaskLayer)
	}
	if options.MaskingMaskingMode != nil {
		body.SetMaskingMaskingMode(*options.MaskingMaskingMode)
	}
	if options.ModifyChangeEmptyPixels != nil {
		body.SetModifyChangeEmptyPixels(*options.ModifyChangeEmptyPixels)
	}
	if options.ModifyModify != nil {
		body.SetModifyModify(*options.ModifyModify)
	}
	if options.ModifyModifyAlpha != nil {
		body.SetModifyModifyAlpha(*options.ModifyModifyAlpha)
	}
	if options.OutputCycleCycles != nil {
		body.SetOutputCycleCycles(*options.OutputCycleCycles)
	}
	if options.OutputCycleInterpolatePalette != nil {
		body.SetOutputCycleInterpolatePalette(*options.OutputCycleInterpolatePalette)
	}
	if options.OutputCyclePalette != nil {
		body.SetOutputCyclePalette(*options.OutputCyclePalette)
	}
	if options.OutputCycleUsePresetPalette != nil {
		body.SetOutputCycleUsePresetPalette(*options.OutputCycleUsePresetPalette)
	}
	if options.PixelSelectionMatchingColor != nil {
		body.SetPixelSelectionMatchingColor(*options.PixelSelectionMatchingColor)
	}
	if options.PixelSelectionMatchingMode != nil {
		body.SetPixelSelectionMatchingMode(*options.PixelSelectionMatchingMode)
	}
	if options.PixelSelectionMatchingSoftness != nil {
		body.SetPixelSelectionMatchingSoftness(*options.PixelSelectionMatchingSoftness)
	}
	if options.PixelSelectionMatchingTolerance != nil {
		body.SetPixelSelectionMatchingTolerance(*options.PixelSelectionMatchingTolerance)
	}
	return c.api().CreateColorama(ctx).CreateColoramaRequest(*body).Execute()
}

// CreateConvolutionKernel: Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Convolution Kernel` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateConvolutionKernel(ctx context.Context, options osbClient.CreateConvolutionKernelOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateConvolutionKernelRequest()
	if options.Absolute != nil {
		body.SetAbsolute(*options.Absolute)
	}
	if options.BlendWithOriginal != nil {
		body.SetBlendWithOriginal(*options.BlendWithOriginal)
	}
	if options.K1 != nil {
		body.SetK1(*options.K1)
	}
	if options.K2 != nil {
		body.SetK2(*options.K2)
	}
	if options.K3 != nil {
		body.SetK3(*options.K3)
	}
	if options.K4 != nil {
		body.SetK4(*options.K4)
	}
	if options.K5 != nil {
		body.SetK5(*options.K5)
	}
	if options.K6 != nil {
		body.SetK6(*options.K6)
	}
	if options.K7 != nil {
		body.SetK7(*options.K7)
	}
	if options.K8 != nil {
		body.SetK8(*options.K8)
	}
	if options.K9 != nil {
		body.SetK9(*options.K9)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	return c.api().CreateConvolutionKernel(ctx).CreateConvolutionKernelRequest(*body).Execute()
}

// CreateCurves: Create a configured `Curves` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateCurves(ctx context.Context) (*osb.Effect, *http.Response, error) {
	body := map[string]interface{}{}
	return c.api().CreateCurves(ctx).Body(body).Execute()
}

// CreateEqualize: Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Equalize` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateEqualize(ctx context.Context, options osbClient.CreateEqualizeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateEqualizeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Style != nil {
		body.SetStyle(*options.Style)
	}
	return c.api().CreateEqualize(ctx).CreateEqualizeRequest(*body).Execute()
}

// CreateExposure: Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Exposure` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateExposure(ctx context.Context, options osbClient.CreateExposureOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateExposureRequest()
	if options.BlueBlueExposure != nil {
		body.SetBlueBlueExposure(*options.BlueBlueExposure)
	}
	if options.BlueBlueGamma != nil {
		body.SetBlueBlueGamma(*options.BlueBlueGamma)
	}
	if options.BlueBlueOffset != nil {
		body.SetBlueBlueOffset(*options.BlueBlueOffset)
	}
	if options.BypassLinearLight != nil {
		body.SetBypassLinearLight(*options.BypassLinearLight)
	}
	if options.Channels != nil {
		body.SetChannels(*options.Channels)
	}
	if options.GreenGreenExposure != nil {
		body.SetGreenGreenExposure(*options.GreenGreenExposure)
	}
	if options.GreenGreenGamma != nil {
		body.SetGreenGreenGamma(*options.GreenGreenGamma)
	}
	if options.GreenGreenOffset != nil {
		body.SetGreenGreenOffset(*options.GreenGreenOffset)
	}
	if options.MasterExposure != nil {
		body.SetMasterExposure(*options.MasterExposure)
	}
	if options.MasterGamma != nil {
		body.SetMasterGamma(*options.MasterGamma)
	}
	if options.MasterOffset != nil {
		body.SetMasterOffset(*options.MasterOffset)
	}
	if options.RedRedExposure != nil {
		body.SetRedRedExposure(*options.RedRedExposure)
	}
	if options.RedRedGamma != nil {
		body.SetRedRedGamma(*options.RedRedGamma)
	}
	if options.RedRedOffset != nil {
		body.SetRedRedOffset(*options.RedRedOffset)
	}
	return c.api().CreateExposure(ctx).CreateExposureRequest(*body).Execute()
}

// CreateGammaPedestalGain: Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Gamma/Pedestal/Gain` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateGammaPedestalGain(ctx context.Context, options osbClient.CreateGammaPedestalGainOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGammaPedestalGainRequest()
	if options.BlackStretch != nil {
		body.SetBlackStretch(*options.BlackStretch)
	}
	if options.BlueGain != nil {
		body.SetBlueGain(*options.BlueGain)
	}
	if options.BlueGamma != nil {
		body.SetBlueGamma(*options.BlueGamma)
	}
	if options.BluePedestal != nil {
		body.SetBluePedestal(*options.BluePedestal)
	}
	if options.GreenGain != nil {
		body.SetGreenGain(*options.GreenGain)
	}
	if options.GreenGamma != nil {
		body.SetGreenGamma(*options.GreenGamma)
	}
	if options.GreenPedestal != nil {
		body.SetGreenPedestal(*options.GreenPedestal)
	}
	if options.RedGain != nil {
		body.SetRedGain(*options.RedGain)
	}
	if options.RedGamma != nil {
		body.SetRedGamma(*options.RedGamma)
	}
	if options.RedPedestal != nil {
		body.SetRedPedestal(*options.RedPedestal)
	}
	return c.api().CreateGammaPedestalGain(ctx).CreateGammaPedestalGainRequest(*body).Execute()
}

// CreateHueSaturation: Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Hue/Saturation` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateHueSaturation(ctx context.Context, options osbClient.CreateHueSaturationOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateHueSaturationRequest()
	if options.BluesEndFalloff != nil {
		body.SetBluesEndFalloff(*options.BluesEndFalloff)
	}
	if options.BluesHue != nil {
		body.SetBluesHue(*options.BluesHue)
	}
	if options.BluesLightness != nil {
		body.SetBluesLightness(*options.BluesLightness)
	}
	if options.BluesRangeEnd != nil {
		body.SetBluesRangeEnd(*options.BluesRangeEnd)
	}
	if options.BluesRangeStart != nil {
		body.SetBluesRangeStart(*options.BluesRangeStart)
	}
	if options.BluesSaturation != nil {
		body.SetBluesSaturation(*options.BluesSaturation)
	}
	if options.BluesStartFalloff != nil {
		body.SetBluesStartFalloff(*options.BluesStartFalloff)
	}
	if options.ChannelControl != nil {
		body.SetChannelControl(*options.ChannelControl)
	}
	if options.Colorize != nil {
		body.SetColorize(*options.Colorize)
	}
	if options.ColorizeHue != nil {
		body.SetColorizeHue(*options.ColorizeHue)
	}
	if options.ColorizeLightness != nil {
		body.SetColorizeLightness(*options.ColorizeLightness)
	}
	if options.ColorizeSaturation != nil {
		body.SetColorizeSaturation(*options.ColorizeSaturation)
	}
	if options.CyansEndFalloff != nil {
		body.SetCyansEndFalloff(*options.CyansEndFalloff)
	}
	if options.CyansHue != nil {
		body.SetCyansHue(*options.CyansHue)
	}
	if options.CyansLightness != nil {
		body.SetCyansLightness(*options.CyansLightness)
	}
	if options.CyansRangeEnd != nil {
		body.SetCyansRangeEnd(*options.CyansRangeEnd)
	}
	if options.CyansRangeStart != nil {
		body.SetCyansRangeStart(*options.CyansRangeStart)
	}
	if options.CyansSaturation != nil {
		body.SetCyansSaturation(*options.CyansSaturation)
	}
	if options.CyansStartFalloff != nil {
		body.SetCyansStartFalloff(*options.CyansStartFalloff)
	}
	if options.GreensEndFalloff != nil {
		body.SetGreensEndFalloff(*options.GreensEndFalloff)
	}
	if options.GreensHue != nil {
		body.SetGreensHue(*options.GreensHue)
	}
	if options.GreensLightness != nil {
		body.SetGreensLightness(*options.GreensLightness)
	}
	if options.GreensRangeEnd != nil {
		body.SetGreensRangeEnd(*options.GreensRangeEnd)
	}
	if options.GreensRangeStart != nil {
		body.SetGreensRangeStart(*options.GreensRangeStart)
	}
	if options.GreensSaturation != nil {
		body.SetGreensSaturation(*options.GreensSaturation)
	}
	if options.GreensStartFalloff != nil {
		body.SetGreensStartFalloff(*options.GreensStartFalloff)
	}
	if options.Hue != nil {
		body.SetHue(*options.Hue)
	}
	if options.Lightness != nil {
		body.SetLightness(*options.Lightness)
	}
	if options.MagentasEndFalloff != nil {
		body.SetMagentasEndFalloff(*options.MagentasEndFalloff)
	}
	if options.MagentasHue != nil {
		body.SetMagentasHue(*options.MagentasHue)
	}
	if options.MagentasLightness != nil {
		body.SetMagentasLightness(*options.MagentasLightness)
	}
	if options.MagentasRangeEnd != nil {
		body.SetMagentasRangeEnd(*options.MagentasRangeEnd)
	}
	if options.MagentasRangeStart != nil {
		body.SetMagentasRangeStart(*options.MagentasRangeStart)
	}
	if options.MagentasSaturation != nil {
		body.SetMagentasSaturation(*options.MagentasSaturation)
	}
	if options.MagentasStartFalloff != nil {
		body.SetMagentasStartFalloff(*options.MagentasStartFalloff)
	}
	if options.RedsEndFalloff != nil {
		body.SetRedsEndFalloff(*options.RedsEndFalloff)
	}
	if options.RedsHue != nil {
		body.SetRedsHue(*options.RedsHue)
	}
	if options.RedsLightness != nil {
		body.SetRedsLightness(*options.RedsLightness)
	}
	if options.RedsRangeEnd != nil {
		body.SetRedsRangeEnd(*options.RedsRangeEnd)
	}
	if options.RedsRangeStart != nil {
		body.SetRedsRangeStart(*options.RedsRangeStart)
	}
	if options.RedsSaturation != nil {
		body.SetRedsSaturation(*options.RedsSaturation)
	}
	if options.RedsStartFalloff != nil {
		body.SetRedsStartFalloff(*options.RedsStartFalloff)
	}
	if options.Saturation != nil {
		body.SetSaturation(*options.Saturation)
	}
	if options.YellowsEndFalloff != nil {
		body.SetYellowsEndFalloff(*options.YellowsEndFalloff)
	}
	if options.YellowsHue != nil {
		body.SetYellowsHue(*options.YellowsHue)
	}
	if options.YellowsLightness != nil {
		body.SetYellowsLightness(*options.YellowsLightness)
	}
	if options.YellowsRangeEnd != nil {
		body.SetYellowsRangeEnd(*options.YellowsRangeEnd)
	}
	if options.YellowsRangeStart != nil {
		body.SetYellowsRangeStart(*options.YellowsRangeStart)
	}
	if options.YellowsSaturation != nil {
		body.SetYellowsSaturation(*options.YellowsSaturation)
	}
	if options.YellowsStartFalloff != nil {
		body.SetYellowsStartFalloff(*options.YellowsStartFalloff)
	}
	return c.api().CreateHueSaturation(ctx).CreateHueSaturationRequest(*body).Execute()
}

// CreateLeaveColor: Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Leave Color` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateLeaveColor(ctx context.Context, options osbClient.CreateLeaveColorOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLeaveColorRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.EdgeSoftness != nil {
		body.SetEdgeSoftness(*options.EdgeSoftness)
	}
	if options.MatchColors != nil {
		body.SetMatchColors(*options.MatchColors)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api().CreateLeaveColor(ctx).CreateLeaveColorRequest(*body).Execute()
}

// CreateLevels: Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Levels` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateLevels(ctx context.Context, options osbClient.CreateLevelsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLevelsRequest()
	if options.AlphaClipToOutputBlack != nil {
		body.SetAlphaClipToOutputBlack(*options.AlphaClipToOutputBlack)
	}
	if options.AlphaClipToOutputWhite != nil {
		body.SetAlphaClipToOutputWhite(*options.AlphaClipToOutputWhite)
	}
	if options.AlphaGamma != nil {
		body.SetAlphaGamma(*options.AlphaGamma)
	}
	if options.AlphaInBlack != nil {
		body.SetAlphaInBlack(*options.AlphaInBlack)
	}
	if options.AlphaInWhite != nil {
		body.SetAlphaInWhite(*options.AlphaInWhite)
	}
	if options.AlphaOutBlack != nil {
		body.SetAlphaOutBlack(*options.AlphaOutBlack)
	}
	if options.AlphaOutWhite != nil {
		body.SetAlphaOutWhite(*options.AlphaOutWhite)
	}
	if options.BlueClipToOutputBlack != nil {
		body.SetBlueClipToOutputBlack(*options.BlueClipToOutputBlack)
	}
	if options.BlueClipToOutputWhite != nil {
		body.SetBlueClipToOutputWhite(*options.BlueClipToOutputWhite)
	}
	if options.BlueGamma != nil {
		body.SetBlueGamma(*options.BlueGamma)
	}
	if options.BlueInBlack != nil {
		body.SetBlueInBlack(*options.BlueInBlack)
	}
	if options.BlueInWhite != nil {
		body.SetBlueInWhite(*options.BlueInWhite)
	}
	if options.BlueOutBlack != nil {
		body.SetBlueOutBlack(*options.BlueOutBlack)
	}
	if options.BlueOutWhite != nil {
		body.SetBlueOutWhite(*options.BlueOutWhite)
	}
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.ClipToOutputBlack != nil {
		body.SetClipToOutputBlack(*options.ClipToOutputBlack)
	}
	if options.ClipToOutputWhite != nil {
		body.SetClipToOutputWhite(*options.ClipToOutputWhite)
	}
	if options.Gamma != nil {
		body.SetGamma(*options.Gamma)
	}
	if options.GreenClipToOutputBlack != nil {
		body.SetGreenClipToOutputBlack(*options.GreenClipToOutputBlack)
	}
	if options.GreenClipToOutputWhite != nil {
		body.SetGreenClipToOutputWhite(*options.GreenClipToOutputWhite)
	}
	if options.GreenGamma != nil {
		body.SetGreenGamma(*options.GreenGamma)
	}
	if options.GreenInBlack != nil {
		body.SetGreenInBlack(*options.GreenInBlack)
	}
	if options.GreenInWhite != nil {
		body.SetGreenInWhite(*options.GreenInWhite)
	}
	if options.GreenOutBlack != nil {
		body.SetGreenOutBlack(*options.GreenOutBlack)
	}
	if options.GreenOutWhite != nil {
		body.SetGreenOutWhite(*options.GreenOutWhite)
	}
	if options.InBlack != nil {
		body.SetInBlack(*options.InBlack)
	}
	if options.InWhite != nil {
		body.SetInWhite(*options.InWhite)
	}
	if options.OutBlack != nil {
		body.SetOutBlack(*options.OutBlack)
	}
	if options.OutWhite != nil {
		body.SetOutWhite(*options.OutWhite)
	}
	if options.RedClipToOutputBlack != nil {
		body.SetRedClipToOutputBlack(*options.RedClipToOutputBlack)
	}
	if options.RedClipToOutputWhite != nil {
		body.SetRedClipToOutputWhite(*options.RedClipToOutputWhite)
	}
	if options.RedGamma != nil {
		body.SetRedGamma(*options.RedGamma)
	}
	if options.RedInBlack != nil {
		body.SetRedInBlack(*options.RedInBlack)
	}
	if options.RedInWhite != nil {
		body.SetRedInWhite(*options.RedInWhite)
	}
	if options.RedOutBlack != nil {
		body.SetRedOutBlack(*options.RedOutBlack)
	}
	if options.RedOutWhite != nil {
		body.SetRedOutWhite(*options.RedOutWhite)
	}
	return c.api().CreateLevels(ctx).CreateLevelsRequest(*body).Execute()
}

// CreateLevelsIndividualControls: Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Levels (Individual Controls)` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateLevelsIndividualControls(ctx context.Context, options osbClient.CreateLevelsIndividualControlsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLevelsIndividualControlsRequest()
	if options.AlphaAlphaGamma != nil {
		body.SetAlphaAlphaGamma(*options.AlphaAlphaGamma)
	}
	if options.AlphaAlphaInBlack != nil {
		body.SetAlphaAlphaInBlack(*options.AlphaAlphaInBlack)
	}
	if options.AlphaAlphaInWhite != nil {
		body.SetAlphaAlphaInWhite(*options.AlphaAlphaInWhite)
	}
	if options.AlphaAlphaOutBlack != nil {
		body.SetAlphaAlphaOutBlack(*options.AlphaAlphaOutBlack)
	}
	if options.AlphaAlphaOutWhite != nil {
		body.SetAlphaAlphaOutWhite(*options.AlphaAlphaOutWhite)
	}
	if options.BlueBlueGamma != nil {
		body.SetBlueBlueGamma(*options.BlueBlueGamma)
	}
	if options.BlueBlueInBlack != nil {
		body.SetBlueBlueInBlack(*options.BlueBlueInBlack)
	}
	if options.BlueBlueInWhite != nil {
		body.SetBlueBlueInWhite(*options.BlueBlueInWhite)
	}
	if options.BlueBlueOutBlack != nil {
		body.SetBlueBlueOutBlack(*options.BlueBlueOutBlack)
	}
	if options.BlueBlueOutWhite != nil {
		body.SetBlueBlueOutWhite(*options.BlueBlueOutWhite)
	}
	if options.ClipToOutputBlack != nil {
		body.SetClipToOutputBlack(*options.ClipToOutputBlack)
	}
	if options.ClipToOutputWhite != nil {
		body.SetClipToOutputWhite(*options.ClipToOutputWhite)
	}
	if options.GreenGreenGamma != nil {
		body.SetGreenGreenGamma(*options.GreenGreenGamma)
	}
	if options.GreenGreenInBlack != nil {
		body.SetGreenGreenInBlack(*options.GreenGreenInBlack)
	}
	if options.GreenGreenInWhite != nil {
		body.SetGreenGreenInWhite(*options.GreenGreenInWhite)
	}
	if options.GreenGreenOutBlack != nil {
		body.SetGreenGreenOutBlack(*options.GreenGreenOutBlack)
	}
	if options.GreenGreenOutWhite != nil {
		body.SetGreenGreenOutWhite(*options.GreenGreenOutWhite)
	}
	if options.RedRedGamma != nil {
		body.SetRedRedGamma(*options.RedRedGamma)
	}
	if options.RedRedInBlack != nil {
		body.SetRedRedInBlack(*options.RedRedInBlack)
	}
	if options.RedRedInWhite != nil {
		body.SetRedRedInWhite(*options.RedRedInWhite)
	}
	if options.RedRedOutBlack != nil {
		body.SetRedRedOutBlack(*options.RedRedOutBlack)
	}
	if options.RedRedOutWhite != nil {
		body.SetRedRedOutWhite(*options.RedRedOutWhite)
	}
	if options.RgbRgbGamma != nil {
		body.SetRgbRgbGamma(*options.RgbRgbGamma)
	}
	if options.RgbRgbInBlack != nil {
		body.SetRgbRgbInBlack(*options.RgbRgbInBlack)
	}
	if options.RgbRgbInWhite != nil {
		body.SetRgbRgbInWhite(*options.RgbRgbInWhite)
	}
	if options.RgbRgbOutBlack != nil {
		body.SetRgbRgbOutBlack(*options.RgbRgbOutBlack)
	}
	if options.RgbRgbOutWhite != nil {
		body.SetRgbRgbOutWhite(*options.RgbRgbOutWhite)
	}
	return c.api().CreateLevelsIndividualControls(ctx).CreateLevelsIndividualControlsRequest(*body).Execute()
}

// CreateMultiToneTint: Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Multi-Tone Tint` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateMultiToneTint(ctx context.Context, options osbClient.CreateMultiToneTintOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateMultiToneTintRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.Brights != nil {
		body.SetBrights(*options.Brights)
	}
	if options.Darktones != nil {
		body.SetDarktones(*options.Darktones)
	}
	if options.Highlights != nil {
		body.SetHighlights(*options.Highlights)
	}
	if options.Midtones != nil {
		body.SetMidtones(*options.Midtones)
	}
	if options.Shadows != nil {
		body.SetShadows(*options.Shadows)
	}
	if options.Tones != nil {
		body.SetTones(*options.Tones)
	}
	return c.api().CreateMultiToneTint(ctx).CreateMultiToneTintRequest(*body).Execute()
}

// CreateOCIOCDLTransform: Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `OCIO CDL Transform` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateOCIOCDLTransform(ctx context.Context, options osbClient.CreateOCIOCDLTransformOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateOCIOCDLTransformRequest()
	if options.CccId != nil {
		body.SetCccId(*options.CccId)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.File != nil {
		body.SetFile(*options.File)
	}
	if options.OffsetBlue != nil {
		body.SetOffsetBlue(*options.OffsetBlue)
	}
	if options.OffsetGreen != nil {
		body.SetOffsetGreen(*options.OffsetGreen)
	}
	if options.OffsetRed != nil {
		body.SetOffsetRed(*options.OffsetRed)
	}
	if options.PowerBlue != nil {
		body.SetPowerBlue(*options.PowerBlue)
	}
	if options.PowerGreen != nil {
		body.SetPowerGreen(*options.PowerGreen)
	}
	if options.PowerRed != nil {
		body.SetPowerRed(*options.PowerRed)
	}
	if options.Saturation != nil {
		body.SetSaturation(*options.Saturation)
	}
	if options.SlopeBlue != nil {
		body.SetSlopeBlue(*options.SlopeBlue)
	}
	if options.SlopeGreen != nil {
		body.SetSlopeGreen(*options.SlopeGreen)
	}
	if options.SlopeRed != nil {
		body.SetSlopeRed(*options.SlopeRed)
	}
	if options.Style != nil {
		body.SetStyle(*options.Style)
	}
	return c.api().CreateOCIOCDLTransform(ctx).CreateOCIOCDLTransformRequest(*body).Execute()
}

// CreateOCIOColorSpaceTransform: Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `OCIO Color Space Transform` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateOCIOColorSpaceTransform(ctx context.Context, options osbClient.CreateOCIOColorSpaceTransformOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateOCIOColorSpaceTransformRequest()
	if options.Config != nil {
		body.SetConfig(*options.Config)
	}
	if options.ConfigFile != nil {
		body.SetConfigFile(*options.ConfigFile)
	}
	if options.Destination != nil {
		body.SetDestination(*options.Destination)
	}
	if options.DestinationName != nil {
		body.SetDestinationName(*options.DestinationName)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Source != nil {
		body.SetSource(*options.Source)
	}
	if options.SourceName != nil {
		body.SetSourceName(*options.SourceName)
	}
	return c.api().CreateOCIOColorSpaceTransform(ctx).CreateOCIOColorSpaceTransformRequest(*body).Execute()
}

// CreateOCIODisplayTransform: Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `OCIO Display Transform` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateOCIODisplayTransform(ctx context.Context, options osbClient.CreateOCIODisplayTransformOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateOCIODisplayTransformRequest()
	if options.Config != nil {
		body.SetConfig(*options.Config)
	}
	if options.ConfigFile != nil {
		body.SetConfigFile(*options.ConfigFile)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Display != nil {
		body.SetDisplay(*options.Display)
	}
	if options.DisplayName != nil {
		body.SetDisplayName(*options.DisplayName)
	}
	if options.Source != nil {
		body.SetSource(*options.Source)
	}
	if options.SourceName != nil {
		body.SetSourceName(*options.SourceName)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	if options.ViewName != nil {
		body.SetViewName(*options.ViewName)
	}
	return c.api().CreateOCIODisplayTransform(ctx).CreateOCIODisplayTransformRequest(*body).Execute()
}

// CreateOCIOFileTransform: Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `OCIO File Transform` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateOCIOFileTransform(ctx context.Context, options osbClient.CreateOCIOFileTransformOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateOCIOFileTransformRequest()
	if options.CccId != nil {
		body.SetCccId(*options.CccId)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.File != nil {
		body.SetFile(*options.File)
	}
	if options.Interpolation != nil {
		body.SetInterpolation(*options.Interpolation)
	}
	return c.api().CreateOCIOFileTransform(ctx).CreateOCIOFileTransformRequest(*body).Execute()
}

// CreateOCIOLookTransform: Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `OCIO Look Transform` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateOCIOLookTransform(ctx context.Context, options osbClient.CreateOCIOLookTransformOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateOCIOLookTransformRequest()
	if options.Config != nil {
		body.SetConfig(*options.Config)
	}
	if options.Destination != nil {
		body.SetDestination(*options.Destination)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Look != nil {
		body.SetLook(*options.Look)
	}
	if options.Looks != nil {
		body.SetLooks(*options.Looks)
	}
	if options.Source != nil {
		body.SetSource(*options.Source)
	}
	return c.api().CreateOCIOLookTransform(ctx).CreateOCIOLookTransformRequest(*body).Execute()
}

// CreatePSArbitraryMap: Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `PS Arbitrary Map` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreatePSArbitraryMap(ctx context.Context, options osbClient.CreatePSArbitraryMapOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePSArbitraryMapRequest()
	if options.ApplyPhaseMapToAlpha != nil {
		body.SetApplyPhaseMapToAlpha(*options.ApplyPhaseMapToAlpha)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	return c.api().CreatePSArbitraryMap(ctx).CreatePSArbitraryMapRequest(*body).Execute()
}

// CreatePhotoFilter: Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Photo Filter` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreatePhotoFilter(ctx context.Context, options osbClient.CreatePhotoFilterOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePhotoFilterRequest()
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Density != nil {
		body.SetDensity(*options.Density)
	}
	if options.Filter != nil {
		body.SetFilter(*options.Filter)
	}
	if options.PreserveLuminosity != nil {
		body.SetPreserveLuminosity(*options.PreserveLuminosity)
	}
	return c.api().CreatePhotoFilter(ctx).CreatePhotoFilterRequest(*body).Execute()
}

// CreateSelectiveColor: Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Selective Color` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateSelectiveColor(ctx context.Context, options osbClient.CreateSelectiveColorOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSelectiveColorRequest()
	if options.Colors != nil {
		body.SetColors(*options.Colors)
	}
	if options.DetailsBlacksBlacksBlack != nil {
		body.SetDetailsBlacksBlacksBlack(*options.DetailsBlacksBlacksBlack)
	}
	if options.DetailsBlacksBlacksCyan != nil {
		body.SetDetailsBlacksBlacksCyan(*options.DetailsBlacksBlacksCyan)
	}
	if options.DetailsBlacksBlacksMagenta != nil {
		body.SetDetailsBlacksBlacksMagenta(*options.DetailsBlacksBlacksMagenta)
	}
	if options.DetailsBlacksBlacksYellow != nil {
		body.SetDetailsBlacksBlacksYellow(*options.DetailsBlacksBlacksYellow)
	}
	if options.DetailsBluesBluesBlack != nil {
		body.SetDetailsBluesBluesBlack(*options.DetailsBluesBluesBlack)
	}
	if options.DetailsBluesBluesCyan != nil {
		body.SetDetailsBluesBluesCyan(*options.DetailsBluesBluesCyan)
	}
	if options.DetailsBluesBluesMagenta != nil {
		body.SetDetailsBluesBluesMagenta(*options.DetailsBluesBluesMagenta)
	}
	if options.DetailsBluesBluesYellow != nil {
		body.SetDetailsBluesBluesYellow(*options.DetailsBluesBluesYellow)
	}
	if options.DetailsCyansCyansBlack != nil {
		body.SetDetailsCyansCyansBlack(*options.DetailsCyansCyansBlack)
	}
	if options.DetailsCyansCyansCyan != nil {
		body.SetDetailsCyansCyansCyan(*options.DetailsCyansCyansCyan)
	}
	if options.DetailsCyansCyansMagenta != nil {
		body.SetDetailsCyansCyansMagenta(*options.DetailsCyansCyansMagenta)
	}
	if options.DetailsCyansCyansYellow != nil {
		body.SetDetailsCyansCyansYellow(*options.DetailsCyansCyansYellow)
	}
	if options.DetailsGreensGreensBlack != nil {
		body.SetDetailsGreensGreensBlack(*options.DetailsGreensGreensBlack)
	}
	if options.DetailsGreensGreensCyan != nil {
		body.SetDetailsGreensGreensCyan(*options.DetailsGreensGreensCyan)
	}
	if options.DetailsGreensGreensMagenta != nil {
		body.SetDetailsGreensGreensMagenta(*options.DetailsGreensGreensMagenta)
	}
	if options.DetailsGreensGreensYellow != nil {
		body.SetDetailsGreensGreensYellow(*options.DetailsGreensGreensYellow)
	}
	if options.DetailsMagentasMagentasBlack != nil {
		body.SetDetailsMagentasMagentasBlack(*options.DetailsMagentasMagentasBlack)
	}
	if options.DetailsMagentasMagentasCyan != nil {
		body.SetDetailsMagentasMagentasCyan(*options.DetailsMagentasMagentasCyan)
	}
	if options.DetailsMagentasMagentasMagenta != nil {
		body.SetDetailsMagentasMagentasMagenta(*options.DetailsMagentasMagentasMagenta)
	}
	if options.DetailsMagentasMagentasYellow != nil {
		body.SetDetailsMagentasMagentasYellow(*options.DetailsMagentasMagentasYellow)
	}
	if options.DetailsNeutralsNeutralsBlack != nil {
		body.SetDetailsNeutralsNeutralsBlack(*options.DetailsNeutralsNeutralsBlack)
	}
	if options.DetailsNeutralsNeutralsCyan != nil {
		body.SetDetailsNeutralsNeutralsCyan(*options.DetailsNeutralsNeutralsCyan)
	}
	if options.DetailsNeutralsNeutralsMagenta != nil {
		body.SetDetailsNeutralsNeutralsMagenta(*options.DetailsNeutralsNeutralsMagenta)
	}
	if options.DetailsNeutralsNeutralsYellow != nil {
		body.SetDetailsNeutralsNeutralsYellow(*options.DetailsNeutralsNeutralsYellow)
	}
	if options.DetailsRedsRedsBlack != nil {
		body.SetDetailsRedsRedsBlack(*options.DetailsRedsRedsBlack)
	}
	if options.DetailsRedsRedsCyan != nil {
		body.SetDetailsRedsRedsCyan(*options.DetailsRedsRedsCyan)
	}
	if options.DetailsRedsRedsMagenta != nil {
		body.SetDetailsRedsRedsMagenta(*options.DetailsRedsRedsMagenta)
	}
	if options.DetailsRedsRedsYellow != nil {
		body.SetDetailsRedsRedsYellow(*options.DetailsRedsRedsYellow)
	}
	if options.DetailsWhitesWhitesBlack != nil {
		body.SetDetailsWhitesWhitesBlack(*options.DetailsWhitesWhitesBlack)
	}
	if options.DetailsWhitesWhitesCyan != nil {
		body.SetDetailsWhitesWhitesCyan(*options.DetailsWhitesWhitesCyan)
	}
	if options.DetailsWhitesWhitesMagenta != nil {
		body.SetDetailsWhitesWhitesMagenta(*options.DetailsWhitesWhitesMagenta)
	}
	if options.DetailsWhitesWhitesYellow != nil {
		body.SetDetailsWhitesWhitesYellow(*options.DetailsWhitesWhitesYellow)
	}
	if options.DetailsYellowsYellowsBlack != nil {
		body.SetDetailsYellowsYellowsBlack(*options.DetailsYellowsYellowsBlack)
	}
	if options.DetailsYellowsYellowsCyan != nil {
		body.SetDetailsYellowsYellowsCyan(*options.DetailsYellowsYellowsCyan)
	}
	if options.DetailsYellowsYellowsMagenta != nil {
		body.SetDetailsYellowsYellowsMagenta(*options.DetailsYellowsYellowsMagenta)
	}
	if options.DetailsYellowsYellowsYellow != nil {
		body.SetDetailsYellowsYellowsYellow(*options.DetailsYellowsYellowsYellow)
	}
	if options.Method != nil {
		body.SetMethod(*options.Method)
	}
	return c.api().CreateSelectiveColor(ctx).CreateSelectiveColorRequest(*body).Execute()
}

// CreateShadowHighlight: Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Shadow/Highlight` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateShadowHighlight(ctx context.Context, options osbClient.CreateShadowHighlightOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateShadowHighlightRequest()
	if options.AutoAmounts != nil {
		body.SetAutoAmounts(*options.AutoAmounts)
	}
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.HighlightAmount != nil {
		body.SetHighlightAmount(*options.HighlightAmount)
	}
	if options.MoreOptionsBlackClip != nil {
		body.SetMoreOptionsBlackClip(*options.MoreOptionsBlackClip)
	}
	if options.MoreOptionsColorCorrection != nil {
		body.SetMoreOptionsColorCorrection(*options.MoreOptionsColorCorrection)
	}
	if options.MoreOptionsHighlightRadius != nil {
		body.SetMoreOptionsHighlightRadius(*options.MoreOptionsHighlightRadius)
	}
	if options.MoreOptionsHighlightTonalWidth != nil {
		body.SetMoreOptionsHighlightTonalWidth(*options.MoreOptionsHighlightTonalWidth)
	}
	if options.MoreOptionsMidtoneContrast != nil {
		body.SetMoreOptionsMidtoneContrast(*options.MoreOptionsMidtoneContrast)
	}
	if options.MoreOptionsShadowRadius != nil {
		body.SetMoreOptionsShadowRadius(*options.MoreOptionsShadowRadius)
	}
	if options.MoreOptionsShadowTonalWidth != nil {
		body.SetMoreOptionsShadowTonalWidth(*options.MoreOptionsShadowTonalWidth)
	}
	if options.MoreOptionsWhiteClip != nil {
		body.SetMoreOptionsWhiteClip(*options.MoreOptionsWhiteClip)
	}
	if options.SceneDetect != nil {
		body.SetSceneDetect(*options.SceneDetect)
	}
	if options.ShadowAmount != nil {
		body.SetShadowAmount(*options.ShadowAmount)
	}
	if options.TemporalSmoothing != nil {
		body.SetTemporalSmoothing(*options.TemporalSmoothing)
	}
	return c.api().CreateShadowHighlight(ctx).CreateShadowHighlightRequest(*body).Execute()
}

// CreateTint: Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Tint` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateTint(ctx context.Context, options osbClient.CreateTintOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTintRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Black != nil {
		body.SetBlack(*options.Black)
	}
	if options.White != nil {
		body.SetWhite(*options.White)
	}
	return c.api().CreateTint(ctx).CreateTintRequest(*body).Execute()
}

// CreateTritone: Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Tritone` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateTritone(ctx context.Context, options osbClient.CreateTritoneOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTritoneRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.Highlights != nil {
		body.SetHighlights(*options.Highlights)
	}
	if options.Midtones != nil {
		body.SetMidtones(*options.Midtones)
	}
	if options.Shadows != nil {
		body.SetShadows(*options.Shadows)
	}
	return c.api().CreateTritone(ctx).CreateTritoneRequest(*body).Execute()
}

// CreateVibrance: Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Vibrance` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateVibrance(ctx context.Context, options osbClient.CreateVibranceOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVibranceRequest()
	if options.Saturation != nil {
		body.SetSaturation(*options.Saturation)
	}
	if options.Vibrance != nil {
		body.SetVibrance(*options.Vibrance)
	}
	return c.api().CreateVibrance(ctx).CreateVibranceRequest(*body).Execute()
}

// CreateVideoLimiter: Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Video Limiter` Color Correction effect.
//
// returns: The configured effect model
func (c colorCorrectionEffectsBase) CreateVideoLimiter(ctx context.Context, options osbClient.CreateVideoLimiterOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVideoLimiterRequest()
	if options.ClipLevel != nil {
		body.SetClipLevel(*options.ClipLevel)
	}
	if options.ClipMethod != nil {
		body.SetClipMethod(*options.ClipMethod)
	}
	if options.CompressionBeforeClipping != nil {
		body.SetCompressionBeforeClipping(*options.CompressionBeforeClipping)
	}
	if options.GamutWarning != nil {
		body.SetGamutWarning(*options.GamutWarning)
	}
	if options.GamutWarningColor != nil {
		body.SetGamutWarningColor(*options.GamutWarningColor)
	}
	return c.api().CreateVideoLimiter(ctx).CreateVideoLimiterRequest(*body).Execute()
}
