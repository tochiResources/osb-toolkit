package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// generateEffectsBase is the stateless generated base client for GenerateEffects.
type generateEffectsBase struct{}

// api returns the generated GenerateEffects service bound to the shared stateless native bridge.
func (c generateEffectsBase) api() *osb.GenerateEffectsService {
	return osb.StatelessAPI().GenerateEffectsAPI
}

// Create4ColorGradient: Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `4-Color Gradient` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) Create4ColorGradient(ctx context.Context, options osbClient.Create4ColorGradientOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreate4ColorGradientRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.Jitter != nil {
		body.SetJitter(*options.Jitter)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.PositionsColorsColor1 != nil {
		body.SetPositionsColorsColor1(*options.PositionsColorsColor1)
	}
	if options.PositionsColorsColor2 != nil {
		body.SetPositionsColorsColor2(*options.PositionsColorsColor2)
	}
	if options.PositionsColorsColor3 != nil {
		body.SetPositionsColorsColor3(*options.PositionsColorsColor3)
	}
	if options.PositionsColorsColor4 != nil {
		body.SetPositionsColorsColor4(*options.PositionsColorsColor4)
	}
	if options.PositionsColorsPoint1 != nil {
		body.SetPositionsColorsPoint1(*options.PositionsColorsPoint1)
	}
	if options.PositionsColorsPoint2 != nil {
		body.SetPositionsColorsPoint2(*options.PositionsColorsPoint2)
	}
	if options.PositionsColorsPoint3 != nil {
		body.SetPositionsColorsPoint3(*options.PositionsColorsPoint3)
	}
	if options.PositionsColorsPoint4 != nil {
		body.SetPositionsColorsPoint4(*options.PositionsColorsPoint4)
	}
	return c.api().Create4ColorGradient(ctx).Create4ColorGradientRequest(*body).Execute()
}

// CreateAdvancedLightning: Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Advanced Lightning` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateAdvancedLightning(ctx context.Context, options osbClient.CreateAdvancedLightningOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateAdvancedLightningRequest()
	if options.AlphaObstacle != nil {
		body.SetAlphaObstacle(*options.AlphaObstacle)
	}
	if options.CompositeOnOriginal != nil {
		body.SetCompositeOnOriginal(*options.CompositeOnOriginal)
	}
	if options.ConductivityState != nil {
		body.SetConductivityState(*options.ConductivityState)
	}
	if options.CoreSettingsCoreColor != nil {
		body.SetCoreSettingsCoreColor(*options.CoreSettingsCoreColor)
	}
	if options.CoreSettingsCoreOpacity != nil {
		body.SetCoreSettingsCoreOpacity(*options.CoreSettingsCoreOpacity)
	}
	if options.CoreSettingsCoreRadius != nil {
		body.SetCoreSettingsCoreRadius(*options.CoreSettingsCoreRadius)
	}
	if options.Decay != nil {
		body.SetDecay(*options.Decay)
	}
	if options.DecayMainCore != nil {
		body.SetDecayMainCore(*options.DecayMainCore)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.ExpertSettingsComplexity != nil {
		body.SetExpertSettingsComplexity(*options.ExpertSettingsComplexity)
	}
	if options.ExpertSettingsCoreDrain != nil {
		body.SetExpertSettingsCoreDrain(*options.ExpertSettingsCoreDrain)
	}
	if options.ExpertSettingsForkStrength != nil {
		body.SetExpertSettingsForkStrength(*options.ExpertSettingsForkStrength)
	}
	if options.ExpertSettingsForkVariation != nil {
		body.SetExpertSettingsForkVariation(*options.ExpertSettingsForkVariation)
	}
	if options.ExpertSettingsFractalType != nil {
		body.SetExpertSettingsFractalType(*options.ExpertSettingsFractalType)
	}
	if options.ExpertSettingsMainCoreCollisionOnly != nil {
		body.SetExpertSettingsMainCoreCollisionOnly(*options.ExpertSettingsMainCoreCollisionOnly)
	}
	if options.ExpertSettingsMinForkDistance != nil {
		body.SetExpertSettingsMinForkDistance(*options.ExpertSettingsMinForkDistance)
	}
	if options.ExpertSettingsTerminationThreshold != nil {
		body.SetExpertSettingsTerminationThreshold(*options.ExpertSettingsTerminationThreshold)
	}
	if options.Forking != nil {
		body.SetForking(*options.Forking)
	}
	if options.GlowSettingsGlowColor != nil {
		body.SetGlowSettingsGlowColor(*options.GlowSettingsGlowColor)
	}
	if options.GlowSettingsGlowOpacity != nil {
		body.SetGlowSettingsGlowOpacity(*options.GlowSettingsGlowOpacity)
	}
	if options.GlowSettingsGlowRadius != nil {
		body.SetGlowSettingsGlowRadius(*options.GlowSettingsGlowRadius)
	}
	if options.LightningType != nil {
		body.SetLightningType(*options.LightningType)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Turbulence != nil {
		body.SetTurbulence(*options.Turbulence)
	}
	return c.api().CreateAdvancedLightning(ctx).CreateAdvancedLightningRequest(*body).Execute()
}

// CreateAudioSpectrum: Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Audio Spectrum` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateAudioSpectrum(ctx context.Context, options osbClient.CreateAudioSpectrumOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateAudioSpectrumRequest()
	if options.AudioDuration != nil {
		body.SetAudioDuration(*options.AudioDuration)
	}
	if options.AudioLayer != nil {
		body.SetAudioLayer(*options.AudioLayer)
	}
	if options.AudioOffset != nil {
		body.SetAudioOffset(*options.AudioOffset)
	}
	if options.BlendOverlappingColors != nil {
		body.SetBlendOverlappingColors(*options.BlendOverlappingColors)
	}
	if options.ColorSymmetry != nil {
		body.SetColorSymmetry(*options.ColorSymmetry)
	}
	if options.CompositeOnOriginal != nil {
		body.SetCompositeOnOriginal(*options.CompositeOnOriginal)
	}
	if options.DisplayOptions != nil {
		body.SetDisplayOptions(*options.DisplayOptions)
	}
	if options.DurationAveraging != nil {
		body.SetDurationAveraging(*options.DurationAveraging)
	}
	if options.DynamicHuePhase != nil {
		body.SetDynamicHuePhase(*options.DynamicHuePhase)
	}
	if options.EndFrequency != nil {
		body.SetEndFrequency(*options.EndFrequency)
	}
	if options.EndPoint != nil {
		body.SetEndPoint(*options.EndPoint)
	}
	if options.FrequencyBands != nil {
		body.SetFrequencyBands(*options.FrequencyBands)
	}
	if options.HueInterpolation != nil {
		body.SetHueInterpolation(*options.HueInterpolation)
	}
	if options.InsideColor != nil {
		body.SetInsideColor(*options.InsideColor)
	}
	if options.MaximumHeight != nil {
		body.SetMaximumHeight(*options.MaximumHeight)
	}
	if options.OutsideColor != nil {
		body.SetOutsideColor(*options.OutsideColor)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	if options.SideOptions != nil {
		body.SetSideOptions(*options.SideOptions)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	if options.StartFrequency != nil {
		body.SetStartFrequency(*options.StartFrequency)
	}
	if options.StartPoint != nil {
		body.SetStartPoint(*options.StartPoint)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	if options.UsePolarPath != nil {
		body.SetUsePolarPath(*options.UsePolarPath)
	}
	return c.api().CreateAudioSpectrum(ctx).CreateAudioSpectrumRequest(*body).Execute()
}

// CreateAudioWaveform: Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Audio Waveform` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateAudioWaveform(ctx context.Context, options osbClient.CreateAudioWaveformOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateAudioWaveformRequest()
	if options.AudioDuration != nil {
		body.SetAudioDuration(*options.AudioDuration)
	}
	if options.AudioLayer != nil {
		body.SetAudioLayer(*options.AudioLayer)
	}
	if options.AudioOffset != nil {
		body.SetAudioOffset(*options.AudioOffset)
	}
	if options.CompositeOnOriginal != nil {
		body.SetCompositeOnOriginal(*options.CompositeOnOriginal)
	}
	if options.DisplayOptions != nil {
		body.SetDisplayOptions(*options.DisplayOptions)
	}
	if options.DisplayedSamples != nil {
		body.SetDisplayedSamples(*options.DisplayedSamples)
	}
	if options.EndPoint != nil {
		body.SetEndPoint(*options.EndPoint)
	}
	if options.InsideColor != nil {
		body.SetInsideColor(*options.InsideColor)
	}
	if options.MaximumHeight != nil {
		body.SetMaximumHeight(*options.MaximumHeight)
	}
	if options.OutsideColor != nil {
		body.SetOutsideColor(*options.OutsideColor)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	if options.StartPoint != nil {
		body.SetStartPoint(*options.StartPoint)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	if options.UsePolarPath != nil {
		body.SetUsePolarPath(*options.UsePolarPath)
	}
	if options.WaveformOptions != nil {
		body.SetWaveformOptions(*options.WaveformOptions)
	}
	return c.api().CreateAudioWaveform(ctx).CreateAudioWaveformRequest(*body).Execute()
}

// CreateBeam: Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Beam` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateBeam(ctx context.Context, options osbClient.CreateBeamOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBeamRequest()
	if options.CompositeOnOriginal != nil {
		body.SetCompositeOnOriginal(*options.CompositeOnOriginal)
	}
	if options.EndPoint != nil {
		body.SetEndPoint(*options.EndPoint)
	}
	if options.EndThickness != nil {
		body.SetEndThickness(*options.EndThickness)
	}
	if options.InsideColor != nil {
		body.SetInsideColor(*options.InsideColor)
	}
	if options.Length != nil {
		body.SetLength(*options.Length)
	}
	if options.OutsideColor != nil {
		body.SetOutsideColor(*options.OutsideColor)
	}
	if options.Perspective3d != nil {
		body.SetPerspective3d(*options.Perspective3d)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	if options.StartPoint != nil {
		body.SetStartPoint(*options.StartPoint)
	}
	if options.StartThickness != nil {
		body.SetStartThickness(*options.StartThickness)
	}
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api().CreateBeam(ctx).CreateBeamRequest(*body).Execute()
}

// CreateCellPattern: Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Cell Pattern` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateCellPattern(ctx context.Context, options osbClient.CreateCellPatternOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCellPatternRequest()
	if options.CellPattern != nil {
		body.SetCellPattern(*options.CellPattern)
	}
	if options.Contrast != nil {
		body.SetContrast(*options.Contrast)
	}
	if options.Disperse != nil {
		body.SetDisperse(*options.Disperse)
	}
	if options.Evolution != nil {
		body.SetEvolution(*options.Evolution)
	}
	if options.EvolutionOptionsCycle != nil {
		body.SetEvolutionOptionsCycle(*options.EvolutionOptionsCycle)
	}
	if options.EvolutionOptionsCycleEvolution != nil {
		body.SetEvolutionOptionsCycleEvolution(*options.EvolutionOptionsCycleEvolution)
	}
	if options.EvolutionOptionsRandomSeed != nil {
		body.SetEvolutionOptionsRandomSeed(*options.EvolutionOptionsRandomSeed)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Overflow != nil {
		body.SetOverflow(*options.Overflow)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	if options.TilingOptionsCellsHorizontal != nil {
		body.SetTilingOptionsCellsHorizontal(*options.TilingOptionsCellsHorizontal)
	}
	if options.TilingOptionsCellsVertical != nil {
		body.SetTilingOptionsCellsVertical(*options.TilingOptionsCellsVertical)
	}
	if options.TilingOptionsEnableTiling != nil {
		body.SetTilingOptionsEnableTiling(*options.TilingOptionsEnableTiling)
	}
	return c.api().CreateCellPattern(ctx).CreateCellPatternRequest(*body).Execute()
}

// CreateCheckerboard: Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Checkerboard` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateCheckerboard(ctx context.Context, options osbClient.CreateCheckerboardOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCheckerboardRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Corner != nil {
		body.SetCorner(*options.Corner)
	}
	if options.FeatherFeatherHeight != nil {
		body.SetFeatherFeatherHeight(*options.FeatherFeatherHeight)
	}
	if options.FeatherFeatherWidth != nil {
		body.SetFeatherFeatherWidth(*options.FeatherFeatherWidth)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.SizeFrom != nil {
		body.SetSizeFrom(*options.SizeFrom)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api().CreateCheckerboard(ctx).CreateCheckerboardRequest(*body).Execute()
}

// CreateCircle: Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Circle` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateCircle(ctx context.Context, options osbClient.CreateCircleOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCircleRequest()
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Edge != nil {
		body.SetEdge(*options.Edge)
	}
	if options.EdgeRadius != nil {
		body.SetEdgeRadius(*options.EdgeRadius)
	}
	if options.FeatherFeather != nil {
		body.SetFeatherFeather(*options.FeatherFeather)
	}
	if options.FeatherFeatherInner != nil {
		body.SetFeatherFeatherInner(*options.FeatherFeatherInner)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	return c.api().CreateCircle(ctx).CreateCircleRequest(*body).Execute()
}

// CreateEllipse: Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Ellipse` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateEllipse(ctx context.Context, options osbClient.CreateEllipseOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateEllipseRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.CompositeOnOriginal != nil {
		body.SetCompositeOnOriginal(*options.CompositeOnOriginal)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.InsideColor != nil {
		body.SetInsideColor(*options.InsideColor)
	}
	if options.OutsideColor != nil {
		body.SetOutsideColor(*options.OutsideColor)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api().CreateEllipse(ctx).CreateEllipseRequest(*body).Execute()
}

// CreateEyedropperFill: Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Eyedropper Fill` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateEyedropperFill(ctx context.Context, options osbClient.CreateEyedropperFillOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateEyedropperFillRequest()
	if options.AveragePixelColors != nil {
		body.SetAveragePixelColors(*options.AveragePixelColors)
	}
	if options.BlendWithOriginal != nil {
		body.SetBlendWithOriginal(*options.BlendWithOriginal)
	}
	if options.MaintainOriginalAlpha != nil {
		body.SetMaintainOriginalAlpha(*options.MaintainOriginalAlpha)
	}
	if options.SamplePoint != nil {
		body.SetSamplePoint(*options.SamplePoint)
	}
	if options.SampleRadius != nil {
		body.SetSampleRadius(*options.SampleRadius)
	}
	return c.api().CreateEyedropperFill(ctx).CreateEyedropperFillRequest(*body).Execute()
}

// CreateFill: Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Fill` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateFill(ctx context.Context, options osbClient.CreateFillOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFillRequest()
	if options.AllMasks != nil {
		body.SetAllMasks(*options.AllMasks)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.FillMask != nil {
		body.SetFillMask(*options.FillMask)
	}
	if options.HorizontalFeather != nil {
		body.SetHorizontalFeather(*options.HorizontalFeather)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.VerticalFeather != nil {
		body.SetVerticalFeather(*options.VerticalFeather)
	}
	return c.api().CreateFill(ctx).CreateFillRequest(*body).Execute()
}

// CreateFractal: Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Fractal` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateFractal(ctx context.Context, options osbClient.CreateFractalOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFractalRequest()
	if options.Equation != nil {
		body.SetEquation(*options.Equation)
	}
	if options.FractalColorCycleOffset != nil {
		body.SetFractalColorCycleOffset(*options.FractalColorCycleOffset)
	}
	if options.FractalColorCycleSteps != nil {
		body.SetFractalColorCycleSteps(*options.FractalColorCycleSteps)
	}
	if options.FractalColorEdgeHighlight != nil {
		body.SetFractalColorEdgeHighlight(*options.FractalColorEdgeHighlight)
	}
	if options.FractalColorHue != nil {
		body.SetFractalColorHue(*options.FractalColorHue)
	}
	if options.FractalColorOverlay != nil {
		body.SetFractalColorOverlay(*options.FractalColorOverlay)
	}
	if options.FractalColorPalette != nil {
		body.SetFractalColorPalette(*options.FractalColorPalette)
	}
	if options.FractalColorTransparency != nil {
		body.SetFractalColorTransparency(*options.FractalColorTransparency)
	}
	if options.HighQualitySettingsSamplingFactor != nil {
		body.SetHighQualitySettingsSamplingFactor(*options.HighQualitySettingsSamplingFactor)
	}
	if options.HighQualitySettingsSamplingMethod != nil {
		body.SetHighQualitySettingsSamplingMethod(*options.HighQualitySettingsSamplingMethod)
	}
	if options.JuliaJuliaEscapeLimit != nil {
		body.SetJuliaJuliaEscapeLimit(*options.JuliaJuliaEscapeLimit)
	}
	if options.JuliaJuliaMagnification != nil {
		body.SetJuliaJuliaMagnification(*options.JuliaJuliaMagnification)
	}
	if options.JuliaJuliaX != nil {
		body.SetJuliaJuliaX(*options.JuliaJuliaX)
	}
	if options.JuliaJuliaY != nil {
		body.SetJuliaJuliaY(*options.JuliaJuliaY)
	}
	if options.MandelbrotMandelbrotEscapeLimit != nil {
		body.SetMandelbrotMandelbrotEscapeLimit(*options.MandelbrotMandelbrotEscapeLimit)
	}
	if options.MandelbrotMandelbrotMagnification != nil {
		body.SetMandelbrotMandelbrotMagnification(*options.MandelbrotMandelbrotMagnification)
	}
	if options.MandelbrotMandelbrotX != nil {
		body.SetMandelbrotMandelbrotX(*options.MandelbrotMandelbrotX)
	}
	if options.MandelbrotMandelbrotY != nil {
		body.SetMandelbrotMandelbrotY(*options.MandelbrotMandelbrotY)
	}
	if options.PostInversionOffsetPostInversionX != nil {
		body.SetPostInversionOffsetPostInversionX(*options.PostInversionOffsetPostInversionX)
	}
	if options.PostInversionOffsetPostInversionY != nil {
		body.SetPostInversionOffsetPostInversionY(*options.PostInversionOffsetPostInversionY)
	}
	if options.SetChoice != nil {
		body.SetSetChoice(*options.SetChoice)
	}
	return c.api().CreateFractal(ctx).CreateFractalRequest(*body).Execute()
}

// CreateGradientRamp: Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Gradient Ramp` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateGradientRamp(ctx context.Context, options osbClient.CreateGradientRampOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGradientRampRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndColor != nil {
		body.SetEndColor(*options.EndColor)
	}
	if options.Scatter != nil {
		body.SetScatter(*options.Scatter)
	}
	if options.Shape != nil {
		body.SetShape(*options.Shape)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartColor != nil {
		body.SetStartColor(*options.StartColor)
	}
	return c.api().CreateGradientRamp(ctx).CreateGradientRampRequest(*body).Execute()
}

// CreateGrid: Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Grid` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateGrid(ctx context.Context, options osbClient.CreateGridOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGridRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.Border != nil {
		body.SetBorder(*options.Border)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Corner != nil {
		body.SetCorner(*options.Corner)
	}
	if options.FeatherFeatherHeight != nil {
		body.SetFeatherFeatherHeight(*options.FeatherFeatherHeight)
	}
	if options.FeatherFeatherWidth != nil {
		body.SetFeatherFeatherWidth(*options.FeatherFeatherWidth)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.InvertGrid != nil {
		body.SetInvertGrid(*options.InvertGrid)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.SizeFrom != nil {
		body.SetSizeFrom(*options.SizeFrom)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api().CreateGrid(ctx).CreateGridRequest(*body).Execute()
}

// CreateLensFlare: Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Lens Flare` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateLensFlare(ctx context.Context, options osbClient.CreateLensFlareOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLensFlareRequest()
	if options.BlendWithOriginal != nil {
		body.SetBlendWithOriginal(*options.BlendWithOriginal)
	}
	if options.FlareBrightness != nil {
		body.SetFlareBrightness(*options.FlareBrightness)
	}
	if options.FlareCenter != nil {
		body.SetFlareCenter(*options.FlareCenter)
	}
	if options.FlareColor != nil {
		body.SetFlareColor(*options.FlareColor)
	}
	if options.LensType != nil {
		body.SetLensType(*options.LensType)
	}
	if options.SpikeColor != nil {
		body.SetSpikeColor(*options.SpikeColor)
	}
	if options.SpikeLength != nil {
		body.SetSpikeLength(*options.SpikeLength)
	}
	if options.SpikeRotation != nil {
		body.SetSpikeRotation(*options.SpikeRotation)
	}
	return c.api().CreateLensFlare(ctx).CreateLensFlareRequest(*body).Execute()
}

// CreateLightRays: Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Light Rays` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateLightRays(ctx context.Context, options osbClient.CreateLightRaysOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLightRaysRequest()
	if options.AllowBrightening != nil {
		body.SetAllowBrightening(*options.AllowBrightening)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.ColorFromSource != nil {
		body.SetColorFromSource(*options.ColorFromSource)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Intensity != nil {
		body.SetIntensity(*options.Intensity)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.Shape != nil {
		body.SetShape(*options.Shape)
	}
	if options.TransferMode != nil {
		body.SetTransferMode(*options.TransferMode)
	}
	if options.WarpSoftness != nil {
		body.SetWarpSoftness(*options.WarpSoftness)
	}
	return c.api().CreateLightRays(ctx).CreateLightRaysRequest(*body).Execute()
}

// CreateLightSweep: Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Light Sweep` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateLightSweep(ctx context.Context, options osbClient.CreateLightSweepOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLightSweepRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.EdgeIntensity != nil {
		body.SetEdgeIntensity(*options.EdgeIntensity)
	}
	if options.EdgeThickness != nil {
		body.SetEdgeThickness(*options.EdgeThickness)
	}
	if options.LightColor != nil {
		body.SetLightColor(*options.LightColor)
	}
	if options.LightReceptionMode != nil {
		body.SetLightReceptionMode(*options.LightReceptionMode)
	}
	if options.Shape != nil {
		body.SetShape(*options.Shape)
	}
	if options.SweepIntensity != nil {
		body.SetSweepIntensity(*options.SweepIntensity)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api().CreateLightSweep(ctx).CreateLightSweepRequest(*body).Execute()
}

// CreatePaintBeads: Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Paint Beads` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreatePaintBeads(ctx context.Context, options osbClient.CreatePaintBeadsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePaintBeadsRequest()
	if options.BrushPosition != nil {
		body.SetBrushPosition(*options.BrushPosition)
	}
	if options.Density != nil {
		body.SetDensity(*options.Density)
	}
	if options.LightLightColor != nil {
		body.SetLightLightColor(*options.LightLightColor)
	}
	if options.LightLightDirection != nil {
		body.SetLightLightDirection(*options.LightLightDirection)
	}
	if options.LightLightHeight != nil {
		body.SetLightLightHeight(*options.LightLightHeight)
	}
	if options.LightLightIntensity != nil {
		body.SetLightLightIntensity(*options.LightLightIntensity)
	}
	if options.LightLightPosition != nil {
		body.SetLightLightPosition(*options.LightLightPosition)
	}
	if options.LightLightType != nil {
		body.SetLightLightType(*options.LightLightType)
	}
	if options.LightUsing != nil {
		body.SetLightUsing(*options.LightUsing)
	}
	if options.Reflection != nil {
		body.SetReflection(*options.Reflection)
	}
	if options.ShadingAmbient != nil {
		body.SetShadingAmbient(*options.ShadingAmbient)
	}
	if options.ShadingDiffuse != nil {
		body.SetShadingDiffuse(*options.ShadingDiffuse)
	}
	if options.ShadingMetal != nil {
		body.SetShadingMetal(*options.ShadingMetal)
	}
	if options.ShadingRoughness != nil {
		body.SetShadingRoughness(*options.ShadingRoughness)
	}
	if options.ShadingSpecular != nil {
		body.SetShadingSpecular(*options.ShadingSpecular)
	}
	if options.Strength != nil {
		body.SetStrength(*options.Strength)
	}
	if options.StrokeWidth != nil {
		body.SetStrokeWidth(*options.StrokeWidth)
	}
	if options.Style != nil {
		body.SetStyle(*options.Style)
	}
	if options.TimeSpan != nil {
		body.SetTimeSpan(*options.TimeSpan)
	}
	if options.WobbleHeight != nil {
		body.SetWobbleHeight(*options.WobbleHeight)
	}
	if options.WobbleSpeed != nil {
		body.SetWobbleSpeed(*options.WobbleSpeed)
	}
	if options.WobbleWidth != nil {
		body.SetWobbleWidth(*options.WobbleWidth)
	}
	return c.api().CreatePaintBeads(ctx).CreatePaintBeadsRequest(*body).Execute()
}

// CreatePaintBucket: Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Paint Bucket` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreatePaintBucket(ctx context.Context, options osbClient.CreatePaintBucketOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePaintBucketRequest()
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.FeatherSoftness != nil {
		body.SetFeatherSoftness(*options.FeatherSoftness)
	}
	if options.FillPoint != nil {
		body.SetFillPoint(*options.FillPoint)
	}
	if options.FillSelector != nil {
		body.SetFillSelector(*options.FillSelector)
	}
	if options.InvertFill != nil {
		body.SetInvertFill(*options.InvertFill)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.SpreadRadius != nil {
		body.SetSpreadRadius(*options.SpreadRadius)
	}
	if options.Stroke != nil {
		body.SetStroke(*options.Stroke)
	}
	if options.StrokeWidth != nil {
		body.SetStrokeWidth(*options.StrokeWidth)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ViewThreshold != nil {
		body.SetViewThreshold(*options.ViewThreshold)
	}
	return c.api().CreatePaintBucket(ctx).CreatePaintBucketRequest(*body).Execute()
}

// CreateRadialLightBurst: Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Radial Light Burst` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateRadialLightBurst(ctx context.Context, options osbClient.CreateRadialLightBurstOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRadialLightBurstRequest()
	if options.Burst != nil {
		body.SetBurst(*options.Burst)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.HaloAlpha != nil {
		body.SetHaloAlpha(*options.HaloAlpha)
	}
	if options.Intensity != nil {
		body.SetIntensity(*options.Intensity)
	}
	if options.RayLength != nil {
		body.SetRayLength(*options.RayLength)
	}
	if options.SetColor != nil {
		body.SetSetColorValue(*options.SetColor)
	}
	return c.api().CreateRadialLightBurst(ctx).CreateRadialLightBurstRequest(*body).Execute()
}

// CreateRadioWaves: Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Radio Waves` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateRadioWaves(ctx context.Context, options osbClient.CreateRadioWavesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRadioWavesRequest()
	if options.ImageContourContour != nil {
		body.SetImageContourContour(*options.ImageContourContour)
	}
	if options.ImageContourInvertInput != nil {
		body.SetImageContourInvertInput(*options.ImageContourInvertInput)
	}
	if options.ImageContourPreBlur != nil {
		body.SetImageContourPreBlur(*options.ImageContourPreBlur)
	}
	if options.ImageContourSourceCenter != nil {
		body.SetImageContourSourceCenter(*options.ImageContourSourceCenter)
	}
	if options.ImageContourSourceLayer != nil {
		body.SetImageContourSourceLayer(*options.ImageContourSourceLayer)
	}
	if options.ImageContourTolerance != nil {
		body.SetImageContourTolerance(*options.ImageContourTolerance)
	}
	if options.ImageContourValueChannel != nil {
		body.SetImageContourValueChannel(*options.ImageContourValueChannel)
	}
	if options.ImageContourValueThreshold != nil {
		body.SetImageContourValueThreshold(*options.ImageContourValueThreshold)
	}
	if options.ParametersAreSetAt != nil {
		body.SetParametersAreSetAt(*options.ParametersAreSetAt)
	}
	if options.PolygonCurveSize != nil {
		body.SetPolygonCurveSize(*options.PolygonCurveSize)
	}
	if options.PolygonCurvyness != nil {
		body.SetPolygonCurvyness(*options.PolygonCurvyness)
	}
	if options.PolygonSides != nil {
		body.SetPolygonSides(*options.PolygonSides)
	}
	if options.PolygonStar != nil {
		body.SetPolygonStar(*options.PolygonStar)
	}
	if options.PolygonStarDepth != nil {
		body.SetPolygonStarDepth(*options.PolygonStarDepth)
	}
	if options.ProducerPoint != nil {
		body.SetProducerPoint(*options.ProducerPoint)
	}
	if options.RenderQuality != nil {
		body.SetRenderQuality(*options.RenderQuality)
	}
	if options.WaveMaskMask != nil {
		body.SetWaveMaskMask(*options.WaveMaskMask)
	}
	if options.WaveMotionDirection != nil {
		body.SetWaveMotionDirection(*options.WaveMotionDirection)
	}
	if options.WaveMotionExpansion != nil {
		body.SetWaveMotionExpansion(*options.WaveMotionExpansion)
	}
	if options.WaveMotionFrequency != nil {
		body.SetWaveMotionFrequency(*options.WaveMotionFrequency)
	}
	if options.WaveMotionLifespan != nil {
		body.SetWaveMotionLifespan(*options.WaveMotionLifespan)
	}
	if options.WaveMotionOrientation != nil {
		body.SetWaveMotionOrientation(*options.WaveMotionOrientation)
	}
	if options.WaveMotionReflection != nil {
		body.SetWaveMotionReflection(*options.WaveMotionReflection)
	}
	if options.WaveMotionSpin != nil {
		body.SetWaveMotionSpin(*options.WaveMotionSpin)
	}
	if options.WaveMotionVelocity != nil {
		body.SetWaveMotionVelocity(*options.WaveMotionVelocity)
	}
	if options.WaveStrokeColor != nil {
		body.SetWaveStrokeColor(*options.WaveStrokeColor)
	}
	if options.WaveStrokeEndWidth != nil {
		body.SetWaveStrokeEndWidth(*options.WaveStrokeEndWidth)
	}
	if options.WaveStrokeFadeInTime != nil {
		body.SetWaveStrokeFadeInTime(*options.WaveStrokeFadeInTime)
	}
	if options.WaveStrokeFadeOutTime != nil {
		body.SetWaveStrokeFadeOutTime(*options.WaveStrokeFadeOutTime)
	}
	if options.WaveStrokeOpacity != nil {
		body.SetWaveStrokeOpacity(*options.WaveStrokeOpacity)
	}
	if options.WaveStrokeProfile != nil {
		body.SetWaveStrokeProfile(*options.WaveStrokeProfile)
	}
	if options.WaveStrokeStartWidth != nil {
		body.SetWaveStrokeStartWidth(*options.WaveStrokeStartWidth)
	}
	if options.WaveType != nil {
		body.SetWaveType(*options.WaveType)
	}
	return c.api().CreateRadioWaves(ctx).CreateRadioWavesRequest(*body).Execute()
}

// CreateScribble: Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Scribble` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateScribble(ctx context.Context, options osbClient.CreateScribbleOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateScribbleRequest()
	if options.Angle != nil {
		body.SetAngle(*options.Angle)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Composite != nil {
		body.SetComposite(*options.Composite)
	}
	if options.EdgeOptionsEdgeWidth != nil {
		body.SetEdgeOptionsEdgeWidth(*options.EdgeOptionsEdgeWidth)
	}
	if options.EdgeOptionsEndCap != nil {
		body.SetEdgeOptionsEndCap(*options.EdgeOptionsEndCap)
	}
	if options.EdgeOptionsJoin != nil {
		body.SetEdgeOptionsJoin(*options.EdgeOptionsJoin)
	}
	if options.EdgeOptionsMiterLimit != nil {
		body.SetEdgeOptionsMiterLimit(*options.EdgeOptionsMiterLimit)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.FillPathsSequentially != nil {
		body.SetFillPathsSequentially(*options.FillPathsSequentially)
	}
	if options.FillType != nil {
		body.SetFillType(*options.FillType)
	}
	if options.Mask != nil {
		body.SetMask(*options.Mask)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.Scribble != nil {
		body.SetScribble(*options.Scribble)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartEndApplyTo != nil {
		body.SetStartEndApplyTo(*options.StartEndApplyTo)
	}
	if options.StrokeOptionsCurviness != nil {
		body.SetStrokeOptionsCurviness(*options.StrokeOptionsCurviness)
	}
	if options.StrokeOptionsCurvinessVariation != nil {
		body.SetStrokeOptionsCurvinessVariation(*options.StrokeOptionsCurvinessVariation)
	}
	if options.StrokeOptionsPathOverlap != nil {
		body.SetStrokeOptionsPathOverlap(*options.StrokeOptionsPathOverlap)
	}
	if options.StrokeOptionsPathOverlapVariation != nil {
		body.SetStrokeOptionsPathOverlapVariation(*options.StrokeOptionsPathOverlapVariation)
	}
	if options.StrokeOptionsSpacing != nil {
		body.SetStrokeOptionsSpacing(*options.StrokeOptionsSpacing)
	}
	if options.StrokeOptionsSpacingVariation != nil {
		body.SetStrokeOptionsSpacingVariation(*options.StrokeOptionsSpacingVariation)
	}
	if options.StrokeWidth != nil {
		body.SetStrokeWidth(*options.StrokeWidth)
	}
	if options.WiggleType != nil {
		body.SetWiggleType(*options.WiggleType)
	}
	if options.WigglesPerSecond != nil {
		body.SetWigglesPerSecond(*options.WigglesPerSecond)
	}
	return c.api().CreateScribble(ctx).CreateScribbleRequest(*body).Execute()
}

// CreateStroke: Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Stroke` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateStroke(ctx context.Context, options osbClient.CreateStrokeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateStrokeRequest()
	if options.AllMasks != nil {
		body.SetAllMasks(*options.AllMasks)
	}
	if options.BrushHardness != nil {
		body.SetBrushHardness(*options.BrushHardness)
	}
	if options.BrushSize != nil {
		body.SetBrushSize(*options.BrushSize)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.PaintStyle != nil {
		body.SetPaintStyle(*options.PaintStyle)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	if options.Spacing != nil {
		body.SetSpacing(*options.Spacing)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StrokeSequentially != nil {
		body.SetStrokeSequentially(*options.StrokeSequentially)
	}
	return c.api().CreateStroke(ctx).CreateStrokeRequest(*body).Execute()
}

// CreateVegas: Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Vegas` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateVegas(ctx context.Context, options osbClient.CreateVegasOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVegasRequest()
	if options.BlendMode != nil {
		body.SetBlendMode(*options.BlendMode)
	}
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.EndOpacity != nil {
		body.SetEndOpacity(*options.EndOpacity)
	}
	if options.Hardness != nil {
		body.SetHardness(*options.Hardness)
	}
	if options.IfLayerSizesDiffer != nil {
		body.SetIfLayerSizesDiffer(*options.IfLayerSizesDiffer)
	}
	if options.InputLayer != nil {
		body.SetInputLayer(*options.InputLayer)
	}
	if options.InvertInput != nil {
		body.SetInvertInput(*options.InvertInput)
	}
	if options.Length != nil {
		body.SetLength(*options.Length)
	}
	if options.MidpointOpacity != nil {
		body.SetMidpointOpacity(*options.MidpointOpacity)
	}
	if options.MidpointPosition != nil {
		body.SetMidpointPosition(*options.MidpointPosition)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	if options.PreBlur != nil {
		body.SetPreBlur(*options.PreBlur)
	}
	if options.RandomPhase != nil {
		body.SetRandomPhase(*options.RandomPhase)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.RenderMode != nil {
		body.SetRenderMode(*options.RenderMode)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.SegmentDistribution != nil {
		body.SetSegmentDistribution(*options.SegmentDistribution)
	}
	if options.Segments != nil {
		body.SetSegments(*options.Segments)
	}
	if options.SelectedContour != nil {
		body.SetSelectedContour(*options.SelectedContour)
	}
	if options.ShorterContoursHave != nil {
		body.SetShorterContoursHave(*options.ShorterContoursHave)
	}
	if options.StartOpacity != nil {
		body.SetStartOpacity(*options.StartOpacity)
	}
	if options.Stroke != nil {
		body.SetStroke(*options.Stroke)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api().CreateVegas(ctx).CreateVegasRequest(*body).Execute()
}

// CreateWovenThreads: Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Woven Threads` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateWovenThreads(ctx context.Context, options osbClient.CreateWovenThreadsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateWovenThreadsRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Coverage != nil {
		body.SetCoverage(*options.Coverage)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.Overlaps != nil {
		body.SetOverlaps(*options.Overlaps)
	}
	if options.Shadowing != nil {
		body.SetShadowing(*options.Shadowing)
	}
	if options.Texture != nil {
		body.SetTexture(*options.Texture)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api().CreateWovenThreads(ctx).CreateWovenThreadsRequest(*body).Execute()
}

// CreateWriteOn: Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Write-on` Generate effect.
//
// returns: The configured effect model
func (c generateEffectsBase) CreateWriteOn(ctx context.Context, options osbClient.CreateWriteOnOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateWriteOnRequest()
	if options.BrushHardness != nil {
		body.SetBrushHardness(*options.BrushHardness)
	}
	if options.BrushOpacity != nil {
		body.SetBrushOpacity(*options.BrushOpacity)
	}
	if options.BrushPosition != nil {
		body.SetBrushPosition(*options.BrushPosition)
	}
	if options.BrushSize != nil {
		body.SetBrushSize(*options.BrushSize)
	}
	if options.BrushSpacing != nil {
		body.SetBrushSpacing(*options.BrushSpacing)
	}
	if options.BrushTimeProperties != nil {
		body.SetBrushTimeProperties(*options.BrushTimeProperties)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.PaintStyle != nil {
		body.SetPaintStyle(*options.PaintStyle)
	}
	if options.PaintTimeProperties != nil {
		body.SetPaintTimeProperties(*options.PaintTimeProperties)
	}
	if options.StrokeLength != nil {
		body.SetStrokeLength(*options.StrokeLength)
	}
	return c.api().CreateWriteOn(ctx).CreateWriteOnRequest(*body).Execute()
}
