package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// noiseGrainEffectsBase is the stateless generated base client for NoiseGrainEffects.
type noiseGrainEffectsBase struct{}

// api returns the generated NoiseGrainEffects service bound to the shared stateless native bridge.
func (c noiseGrainEffectsBase) api() *osb.NoiseGrainEffectsService {
	return osb.StatelessAPI().NoiseGrainEffectsAPI
}

// CreateAddGrain: Create a configured `Add Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Add Grain` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateAddGrain(ctx context.Context, options osbClient.CreateAddGrainOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateAddGrainRequest()
	if options.AnimationAnimateSmoothly != nil {
		body.SetAnimationAnimateSmoothly(*options.AnimationAnimateSmoothly)
	}
	if options.AnimationAnimationSpeed != nil {
		body.SetAnimationAnimationSpeed(*options.AnimationAnimationSpeed)
	}
	if options.AnimationRandomSeed != nil {
		body.SetAnimationRandomSeed(*options.AnimationRandomSeed)
	}
	if options.ApplicationBlendingMode != nil {
		body.SetApplicationBlendingMode(*options.ApplicationBlendingMode)
	}
	if options.ApplicationChannelBalanceBlueHighlights != nil {
		body.SetApplicationChannelBalanceBlueHighlights(*options.ApplicationChannelBalanceBlueHighlights)
	}
	if options.ApplicationChannelBalanceBlueMidtones != nil {
		body.SetApplicationChannelBalanceBlueMidtones(*options.ApplicationChannelBalanceBlueMidtones)
	}
	if options.ApplicationChannelBalanceBlueShadows != nil {
		body.SetApplicationChannelBalanceBlueShadows(*options.ApplicationChannelBalanceBlueShadows)
	}
	if options.ApplicationChannelBalanceGreenHighlights != nil {
		body.SetApplicationChannelBalanceGreenHighlights(*options.ApplicationChannelBalanceGreenHighlights)
	}
	if options.ApplicationChannelBalanceGreenMidtones != nil {
		body.SetApplicationChannelBalanceGreenMidtones(*options.ApplicationChannelBalanceGreenMidtones)
	}
	if options.ApplicationChannelBalanceGreenShadows != nil {
		body.SetApplicationChannelBalanceGreenShadows(*options.ApplicationChannelBalanceGreenShadows)
	}
	if options.ApplicationChannelBalanceRedHighlights != nil {
		body.SetApplicationChannelBalanceRedHighlights(*options.ApplicationChannelBalanceRedHighlights)
	}
	if options.ApplicationChannelBalanceRedMidtones != nil {
		body.SetApplicationChannelBalanceRedMidtones(*options.ApplicationChannelBalanceRedMidtones)
	}
	if options.ApplicationChannelBalanceRedShadows != nil {
		body.SetApplicationChannelBalanceRedShadows(*options.ApplicationChannelBalanceRedShadows)
	}
	if options.ApplicationHighlights != nil {
		body.SetApplicationHighlights(*options.ApplicationHighlights)
	}
	if options.ApplicationMidpoint != nil {
		body.SetApplicationMidpoint(*options.ApplicationMidpoint)
	}
	if options.ApplicationMidtones != nil {
		body.SetApplicationMidtones(*options.ApplicationMidtones)
	}
	if options.ApplicationShadows != nil {
		body.SetApplicationShadows(*options.ApplicationShadows)
	}
	if options.BlendWithOriginalAmount != nil {
		body.SetBlendWithOriginalAmount(*options.BlendWithOriginalAmount)
	}
	if options.BlendWithOriginalBlurMatte != nil {
		body.SetBlendWithOriginalBlurMatte(*options.BlendWithOriginalBlurMatte)
	}
	if options.BlendWithOriginalColorMatchingInvertMatch != nil {
		body.SetBlendWithOriginalColorMatchingInvertMatch(*options.BlendWithOriginalColorMatchingInvertMatch)
	}
	if options.BlendWithOriginalColorMatchingMatchColorUsing != nil {
		body.SetBlendWithOriginalColorMatchingMatchColorUsing(*options.BlendWithOriginalColorMatchingMatchColorUsing)
	}
	if options.BlendWithOriginalColorMatchingMatchingColor != nil {
		body.SetBlendWithOriginalColorMatchingMatchingColor(*options.BlendWithOriginalColorMatchingMatchingColor)
	}
	if options.BlendWithOriginalColorMatchingMatchingSoftness != nil {
		body.SetBlendWithOriginalColorMatchingMatchingSoftness(*options.BlendWithOriginalColorMatchingMatchingSoftness)
	}
	if options.BlendWithOriginalColorMatchingMatchingTolerance != nil {
		body.SetBlendWithOriginalColorMatchingMatchingTolerance(*options.BlendWithOriginalColorMatchingMatchingTolerance)
	}
	if options.BlendWithOriginalCombineMatchAndMaskUsing != nil {
		body.SetBlendWithOriginalCombineMatchAndMaskUsing(*options.BlendWithOriginalCombineMatchAndMaskUsing)
	}
	if options.BlendWithOriginalMaskingLayerIfMaskSizeDiffers != nil {
		body.SetBlendWithOriginalMaskingLayerIfMaskSizeDiffers(*options.BlendWithOriginalMaskingLayerIfMaskSizeDiffers)
	}
	if options.BlendWithOriginalMaskingLayerMaskLayer != nil {
		body.SetBlendWithOriginalMaskingLayerMaskLayer(*options.BlendWithOriginalMaskingLayerMaskLayer)
	}
	if options.BlendWithOriginalMaskingLayerMaskingMode != nil {
		body.SetBlendWithOriginalMaskingLayerMaskingMode(*options.BlendWithOriginalMaskingLayerMaskingMode)
	}
	if options.ColorBlueBalance != nil {
		body.SetColorBlueBalance(*options.ColorBlueBalance)
	}
	if options.ColorGreenBalance != nil {
		body.SetColorGreenBalance(*options.ColorGreenBalance)
	}
	if options.ColorMonochromatic != nil {
		body.SetColorMonochromatic(*options.ColorMonochromatic)
	}
	if options.ColorRedBalance != nil {
		body.SetColorRedBalance(*options.ColorRedBalance)
	}
	if options.ColorSaturation != nil {
		body.SetColorSaturation(*options.ColorSaturation)
	}
	if options.ColorTintAmount != nil {
		body.SetColorTintAmount(*options.ColorTintAmount)
	}
	if options.ColorTintColor != nil {
		body.SetColorTintColor(*options.ColorTintColor)
	}
	if options.Preset != nil {
		body.SetPreset(*options.Preset)
	}
	if options.PreviewRegionBoxColor != nil {
		body.SetPreviewRegionBoxColor(*options.PreviewRegionBoxColor)
	}
	if options.PreviewRegionCenter != nil {
		body.SetPreviewRegionCenter(*options.PreviewRegionCenter)
	}
	if options.PreviewRegionHeight != nil {
		body.SetPreviewRegionHeight(*options.PreviewRegionHeight)
	}
	if options.PreviewRegionShowBox != nil {
		body.SetPreviewRegionShowBox(*options.PreviewRegionShowBox)
	}
	if options.PreviewRegionWidth != nil {
		body.SetPreviewRegionWidth(*options.PreviewRegionWidth)
	}
	if options.TweakingAspectRatio != nil {
		body.SetTweakingAspectRatio(*options.TweakingAspectRatio)
	}
	if options.TweakingChannelIntensitiesBlueIntensity != nil {
		body.SetTweakingChannelIntensitiesBlueIntensity(*options.TweakingChannelIntensitiesBlueIntensity)
	}
	if options.TweakingChannelIntensitiesGreenIntensity != nil {
		body.SetTweakingChannelIntensitiesGreenIntensity(*options.TweakingChannelIntensitiesGreenIntensity)
	}
	if options.TweakingChannelIntensitiesRedIntensity != nil {
		body.SetTweakingChannelIntensitiesRedIntensity(*options.TweakingChannelIntensitiesRedIntensity)
	}
	if options.TweakingChannelSizeBlueSize != nil {
		body.SetTweakingChannelSizeBlueSize(*options.TweakingChannelSizeBlueSize)
	}
	if options.TweakingChannelSizeGreenSize != nil {
		body.SetTweakingChannelSizeGreenSize(*options.TweakingChannelSizeGreenSize)
	}
	if options.TweakingChannelSizeRedSize != nil {
		body.SetTweakingChannelSizeRedSize(*options.TweakingChannelSizeRedSize)
	}
	if options.TweakingIntensity != nil {
		body.SetTweakingIntensity(*options.TweakingIntensity)
	}
	if options.TweakingSize != nil {
		body.SetTweakingSize(*options.TweakingSize)
	}
	if options.TweakingSoftness != nil {
		body.SetTweakingSoftness(*options.TweakingSoftness)
	}
	if options.ViewingMode != nil {
		body.SetViewingMode(*options.ViewingMode)
	}
	return c.api().CreateAddGrain(ctx).CreateAddGrainRequest(*body).Execute()
}

// CreateCurlNoise: Create a configured `Curl Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Curl Noise` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateCurlNoise(ctx context.Context, options osbClient.CreateCurlNoiseOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCurlNoiseRequest()
	if options.Complexity != nil {
		body.SetComplexity(*options.Complexity)
	}
	if options.DisplacementAmount != nil {
		body.SetDisplacementAmount(*options.DisplacementAmount)
	}
	if options.EdgeBehavior != nil {
		body.SetEdgeBehavior(*options.EdgeBehavior)
	}
	if options.Evolution != nil {
		body.SetEvolution(*options.Evolution)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Steps != nil {
		body.SetSteps(*options.Steps)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	return c.api().CreateCurlNoise(ctx).CreateCurlNoiseRequest(*body).Execute()
}

// CreateDustScratches: Create a configured `Dust & Scratches` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Dust & Scratches` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateDustScratches(ctx context.Context, options osbClient.CreateDustScratchesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDustScratchesRequest()
	if options.OperateOnAlpha != nil {
		body.SetOperateOnAlpha(*options.OperateOnAlpha)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	return c.api().CreateDustScratches(ctx).CreateDustScratchesRequest(*body).Execute()
}

// CreateFractalNoise: Create a configured `Fractal Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Fractal Noise` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateFractalNoise(ctx context.Context, options osbClient.CreateFractalNoiseOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFractalNoiseRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.Brightness != nil {
		body.SetBrightness(*options.Brightness)
	}
	if options.Complexity != nil {
		body.SetComplexity(*options.Complexity)
	}
	if options.Contrast != nil {
		body.SetContrast(*options.Contrast)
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
	if options.EvolutionOptionsSeed != nil {
		body.SetEvolutionOptionsSeed(*options.EvolutionOptionsSeed)
	}
	if options.FractalType != nil {
		body.SetFractalType(*options.FractalType)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.NoiseType != nil {
		body.SetNoiseType(*options.NoiseType)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Overflow != nil {
		body.SetOverflow(*options.Overflow)
	}
	if options.SubSettingsCenterSubscale != nil {
		body.SetSubSettingsCenterSubscale(*options.SubSettingsCenterSubscale)
	}
	if options.SubSettingsSubInfluence != nil {
		body.SetSubSettingsSubInfluence(*options.SubSettingsSubInfluence)
	}
	if options.SubSettingsSubOffset != nil {
		body.SetSubSettingsSubOffset(*options.SubSettingsSubOffset)
	}
	if options.SubSettingsSubRotation != nil {
		body.SetSubSettingsSubRotation(*options.SubSettingsSubRotation)
	}
	if options.SubSettingsSubScaling != nil {
		body.SetSubSettingsSubScaling(*options.SubSettingsSubScaling)
	}
	if options.TransformOffset != nil {
		body.SetTransformOffset(*options.TransformOffset)
	}
	if options.TransformPerspectiveOffset != nil {
		body.SetTransformPerspectiveOffset(*options.TransformPerspectiveOffset)
	}
	if options.TransformRotation != nil {
		body.SetTransformRotation(*options.TransformRotation)
	}
	if options.TransformScale != nil {
		body.SetTransformScale(*options.TransformScale)
	}
	if options.TransformScaleHeight != nil {
		body.SetTransformScaleHeight(*options.TransformScaleHeight)
	}
	if options.TransformScaleWidth != nil {
		body.SetTransformScaleWidth(*options.TransformScaleWidth)
	}
	if options.TransformUniformScaling != nil {
		body.SetTransformUniformScaling(*options.TransformUniformScaling)
	}
	return c.api().CreateFractalNoise(ctx).CreateFractalNoiseRequest(*body).Execute()
}

// CreateMatchGrain: Create a configured `Match Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Match Grain` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateMatchGrain(ctx context.Context, options osbClient.CreateMatchGrainOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateMatchGrainRequest()
	if options.AnimationAnimateSmoothly != nil {
		body.SetAnimationAnimateSmoothly(*options.AnimationAnimateSmoothly)
	}
	if options.AnimationAnimationSpeed != nil {
		body.SetAnimationAnimationSpeed(*options.AnimationAnimationSpeed)
	}
	if options.AnimationRandomSeed != nil {
		body.SetAnimationRandomSeed(*options.AnimationRandomSeed)
	}
	if options.ApplicationBlendingMode != nil {
		body.SetApplicationBlendingMode(*options.ApplicationBlendingMode)
	}
	if options.ApplicationChannelBalanceBlueHighlights != nil {
		body.SetApplicationChannelBalanceBlueHighlights(*options.ApplicationChannelBalanceBlueHighlights)
	}
	if options.ApplicationChannelBalanceBlueMidtones != nil {
		body.SetApplicationChannelBalanceBlueMidtones(*options.ApplicationChannelBalanceBlueMidtones)
	}
	if options.ApplicationChannelBalanceBlueShadows != nil {
		body.SetApplicationChannelBalanceBlueShadows(*options.ApplicationChannelBalanceBlueShadows)
	}
	if options.ApplicationChannelBalanceGreenHighlights != nil {
		body.SetApplicationChannelBalanceGreenHighlights(*options.ApplicationChannelBalanceGreenHighlights)
	}
	if options.ApplicationChannelBalanceGreenMidtones != nil {
		body.SetApplicationChannelBalanceGreenMidtones(*options.ApplicationChannelBalanceGreenMidtones)
	}
	if options.ApplicationChannelBalanceGreenShadows != nil {
		body.SetApplicationChannelBalanceGreenShadows(*options.ApplicationChannelBalanceGreenShadows)
	}
	if options.ApplicationChannelBalanceRedHighlights != nil {
		body.SetApplicationChannelBalanceRedHighlights(*options.ApplicationChannelBalanceRedHighlights)
	}
	if options.ApplicationChannelBalanceRedMidtones != nil {
		body.SetApplicationChannelBalanceRedMidtones(*options.ApplicationChannelBalanceRedMidtones)
	}
	if options.ApplicationChannelBalanceRedShadows != nil {
		body.SetApplicationChannelBalanceRedShadows(*options.ApplicationChannelBalanceRedShadows)
	}
	if options.ApplicationHighlights != nil {
		body.SetApplicationHighlights(*options.ApplicationHighlights)
	}
	if options.ApplicationMidpoint != nil {
		body.SetApplicationMidpoint(*options.ApplicationMidpoint)
	}
	if options.ApplicationMidtones != nil {
		body.SetApplicationMidtones(*options.ApplicationMidtones)
	}
	if options.ApplicationShadows != nil {
		body.SetApplicationShadows(*options.ApplicationShadows)
	}
	if options.BlendWithOriginalAmount != nil {
		body.SetBlendWithOriginalAmount(*options.BlendWithOriginalAmount)
	}
	if options.BlendWithOriginalBlurMatte != nil {
		body.SetBlendWithOriginalBlurMatte(*options.BlendWithOriginalBlurMatte)
	}
	if options.BlendWithOriginalColorMatchingInvertMatch != nil {
		body.SetBlendWithOriginalColorMatchingInvertMatch(*options.BlendWithOriginalColorMatchingInvertMatch)
	}
	if options.BlendWithOriginalColorMatchingMatchColorUsing != nil {
		body.SetBlendWithOriginalColorMatchingMatchColorUsing(*options.BlendWithOriginalColorMatchingMatchColorUsing)
	}
	if options.BlendWithOriginalColorMatchingMatchingColor != nil {
		body.SetBlendWithOriginalColorMatchingMatchingColor(*options.BlendWithOriginalColorMatchingMatchingColor)
	}
	if options.BlendWithOriginalColorMatchingMatchingSoftness != nil {
		body.SetBlendWithOriginalColorMatchingMatchingSoftness(*options.BlendWithOriginalColorMatchingMatchingSoftness)
	}
	if options.BlendWithOriginalColorMatchingMatchingTolerance != nil {
		body.SetBlendWithOriginalColorMatchingMatchingTolerance(*options.BlendWithOriginalColorMatchingMatchingTolerance)
	}
	if options.BlendWithOriginalCombineMatchAndMaskUsing != nil {
		body.SetBlendWithOriginalCombineMatchAndMaskUsing(*options.BlendWithOriginalCombineMatchAndMaskUsing)
	}
	if options.BlendWithOriginalMaskingLayerIfMaskSizeDiffers != nil {
		body.SetBlendWithOriginalMaskingLayerIfMaskSizeDiffers(*options.BlendWithOriginalMaskingLayerIfMaskSizeDiffers)
	}
	if options.BlendWithOriginalMaskingLayerMaskLayer != nil {
		body.SetBlendWithOriginalMaskingLayerMaskLayer(*options.BlendWithOriginalMaskingLayerMaskLayer)
	}
	if options.BlendWithOriginalMaskingLayerMaskingMode != nil {
		body.SetBlendWithOriginalMaskingLayerMaskingMode(*options.BlendWithOriginalMaskingLayerMaskingMode)
	}
	if options.ColorBlueBalance != nil {
		body.SetColorBlueBalance(*options.ColorBlueBalance)
	}
	if options.ColorGreenBalance != nil {
		body.SetColorGreenBalance(*options.ColorGreenBalance)
	}
	if options.ColorMonochromatic != nil {
		body.SetColorMonochromatic(*options.ColorMonochromatic)
	}
	if options.ColorRedBalance != nil {
		body.SetColorRedBalance(*options.ColorRedBalance)
	}
	if options.ColorSaturation != nil {
		body.SetColorSaturation(*options.ColorSaturation)
	}
	if options.ColorTintAmount != nil {
		body.SetColorTintAmount(*options.ColorTintAmount)
	}
	if options.ColorTintColor != nil {
		body.SetColorTintColor(*options.ColorTintColor)
	}
	if options.CompensateForExistingNoise != nil {
		body.SetCompensateForExistingNoise(*options.CompensateForExistingNoise)
	}
	if options.NoiseSourceLayer != nil {
		body.SetNoiseSourceLayer(*options.NoiseSourceLayer)
	}
	if options.PreviewRegionBoxColor != nil {
		body.SetPreviewRegionBoxColor(*options.PreviewRegionBoxColor)
	}
	if options.PreviewRegionCenter != nil {
		body.SetPreviewRegionCenter(*options.PreviewRegionCenter)
	}
	if options.PreviewRegionHeight != nil {
		body.SetPreviewRegionHeight(*options.PreviewRegionHeight)
	}
	if options.PreviewRegionShowBox != nil {
		body.SetPreviewRegionShowBox(*options.PreviewRegionShowBox)
	}
	if options.PreviewRegionWidth != nil {
		body.SetPreviewRegionWidth(*options.PreviewRegionWidth)
	}
	if options.SamplingIntensityIntensity1 != nil {
		body.SetSamplingIntensityIntensity1(*options.SamplingIntensityIntensity1)
	}
	if options.SamplingIntensityIntensity10 != nil {
		body.SetSamplingIntensityIntensity10(*options.SamplingIntensityIntensity10)
	}
	if options.SamplingIntensityIntensity2 != nil {
		body.SetSamplingIntensityIntensity2(*options.SamplingIntensityIntensity2)
	}
	if options.SamplingIntensityIntensity3 != nil {
		body.SetSamplingIntensityIntensity3(*options.SamplingIntensityIntensity3)
	}
	if options.SamplingIntensityIntensity4 != nil {
		body.SetSamplingIntensityIntensity4(*options.SamplingIntensityIntensity4)
	}
	if options.SamplingIntensityIntensity5 != nil {
		body.SetSamplingIntensityIntensity5(*options.SamplingIntensityIntensity5)
	}
	if options.SamplingIntensityIntensity6 != nil {
		body.SetSamplingIntensityIntensity6(*options.SamplingIntensityIntensity6)
	}
	if options.SamplingIntensityIntensity7 != nil {
		body.SetSamplingIntensityIntensity7(*options.SamplingIntensityIntensity7)
	}
	if options.SamplingIntensityIntensity8 != nil {
		body.SetSamplingIntensityIntensity8(*options.SamplingIntensityIntensity8)
	}
	if options.SamplingIntensityIntensity9 != nil {
		body.SetSamplingIntensityIntensity9(*options.SamplingIntensityIntensity9)
	}
	if options.SamplingNoiseSamplePointsPoint1 != nil {
		body.SetSamplingNoiseSamplePointsPoint1(*options.SamplingNoiseSamplePointsPoint1)
	}
	if options.SamplingNoiseSamplePointsPoint10 != nil {
		body.SetSamplingNoiseSamplePointsPoint10(*options.SamplingNoiseSamplePointsPoint10)
	}
	if options.SamplingNoiseSamplePointsPoint2 != nil {
		body.SetSamplingNoiseSamplePointsPoint2(*options.SamplingNoiseSamplePointsPoint2)
	}
	if options.SamplingNoiseSamplePointsPoint3 != nil {
		body.SetSamplingNoiseSamplePointsPoint3(*options.SamplingNoiseSamplePointsPoint3)
	}
	if options.SamplingNoiseSamplePointsPoint4 != nil {
		body.SetSamplingNoiseSamplePointsPoint4(*options.SamplingNoiseSamplePointsPoint4)
	}
	if options.SamplingNoiseSamplePointsPoint5 != nil {
		body.SetSamplingNoiseSamplePointsPoint5(*options.SamplingNoiseSamplePointsPoint5)
	}
	if options.SamplingNoiseSamplePointsPoint6 != nil {
		body.SetSamplingNoiseSamplePointsPoint6(*options.SamplingNoiseSamplePointsPoint6)
	}
	if options.SamplingNoiseSamplePointsPoint7 != nil {
		body.SetSamplingNoiseSamplePointsPoint7(*options.SamplingNoiseSamplePointsPoint7)
	}
	if options.SamplingNoiseSamplePointsPoint8 != nil {
		body.SetSamplingNoiseSamplePointsPoint8(*options.SamplingNoiseSamplePointsPoint8)
	}
	if options.SamplingNoiseSamplePointsPoint9 != nil {
		body.SetSamplingNoiseSamplePointsPoint9(*options.SamplingNoiseSamplePointsPoint9)
	}
	if options.SamplingNumberOfSamples != nil {
		body.SetSamplingNumberOfSamples(*options.SamplingNumberOfSamples)
	}
	if options.SamplingSampleBoxColor != nil {
		body.SetSamplingSampleBoxColor(*options.SamplingSampleBoxColor)
	}
	if options.SamplingSampleSize != nil {
		body.SetSamplingSampleSize(*options.SamplingSampleSize)
	}
	if options.SamplingSamplingProcess != nil {
		body.SetSamplingSamplingProcess(*options.SamplingSamplingProcess)
	}
	if options.SamplingSourceFrame != nil {
		body.SetSamplingSourceFrame(*options.SamplingSourceFrame)
	}
	if options.TweakingAspectRatio != nil {
		body.SetTweakingAspectRatio(*options.TweakingAspectRatio)
	}
	if options.TweakingChannelIntensitiesBlueIntensity != nil {
		body.SetTweakingChannelIntensitiesBlueIntensity(*options.TweakingChannelIntensitiesBlueIntensity)
	}
	if options.TweakingChannelIntensitiesGreenIntensity != nil {
		body.SetTweakingChannelIntensitiesGreenIntensity(*options.TweakingChannelIntensitiesGreenIntensity)
	}
	if options.TweakingChannelIntensitiesRedIntensity != nil {
		body.SetTweakingChannelIntensitiesRedIntensity(*options.TweakingChannelIntensitiesRedIntensity)
	}
	if options.TweakingChannelSizeBlueSize != nil {
		body.SetTweakingChannelSizeBlueSize(*options.TweakingChannelSizeBlueSize)
	}
	if options.TweakingChannelSizeGreenSize != nil {
		body.SetTweakingChannelSizeGreenSize(*options.TweakingChannelSizeGreenSize)
	}
	if options.TweakingChannelSizeRedSize != nil {
		body.SetTweakingChannelSizeRedSize(*options.TweakingChannelSizeRedSize)
	}
	if options.TweakingIntensity != nil {
		body.SetTweakingIntensity(*options.TweakingIntensity)
	}
	if options.TweakingSize != nil {
		body.SetTweakingSize(*options.TweakingSize)
	}
	if options.TweakingSoftness != nil {
		body.SetTweakingSoftness(*options.TweakingSoftness)
	}
	if options.ViewingMode != nil {
		body.SetViewingMode(*options.ViewingMode)
	}
	return c.api().CreateMatchGrain(ctx).CreateMatchGrainRequest(*body).Execute()
}

// CreateMedian: Create a configured `Median` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Median` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateMedian(ctx context.Context, options osbClient.CreateMedianOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateMedianRequest()
	if options.OperateOnAlpha != nil {
		body.SetOperateOnAlpha(*options.OperateOnAlpha)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	return c.api().CreateMedian(ctx).CreateMedianRequest(*body).Execute()
}

// CreateMedianLegacy: Create a configured `Median (Legacy)` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Median (Legacy)` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateMedianLegacy(ctx context.Context, options osbClient.CreateMedianLegacyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateMedianLegacyRequest()
	if options.OperateOnAlphaChannel != nil {
		body.SetOperateOnAlphaChannel(*options.OperateOnAlphaChannel)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	return c.api().CreateMedianLegacy(ctx).CreateMedianLegacyRequest(*body).Execute()
}

// CreateNoise: Create a configured `Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Noise` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateNoise(ctx context.Context, options osbClient.CreateNoiseOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateNoiseRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Clip != nil {
		body.SetClip(*options.Clip)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	return c.api().CreateNoise(ctx).CreateNoiseRequest(*body).Execute()
}

// CreateNoiseAlpha: Create a configured `Noise Alpha` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Noise Alpha` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateNoiseAlpha(ctx context.Context, options osbClient.CreateNoiseAlphaOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateNoiseAlphaRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Noise != nil {
		body.SetNoise(*options.Noise)
	}
	if options.NoiseOptionsCycle != nil {
		body.SetNoiseOptionsCycle(*options.NoiseOptionsCycle)
	}
	if options.NoiseOptionsCycleNoise != nil {
		body.SetNoiseOptionsCycleNoise(*options.NoiseOptionsCycleNoise)
	}
	if options.NoisePhase != nil {
		body.SetNoisePhase(*options.NoisePhase)
	}
	if options.OriginalAlpha != nil {
		body.SetOriginalAlpha(*options.OriginalAlpha)
	}
	if options.Overflow != nil {
		body.SetOverflow(*options.Overflow)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	return c.api().CreateNoiseAlpha(ctx).CreateNoiseAlphaRequest(*body).Execute()
}

// CreateNoiseHLS: Create a configured `Noise HLS` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Noise HLS` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateNoiseHLS(ctx context.Context, options osbClient.CreateNoiseHLSOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateNoiseHLSRequest()
	if options.GrainSize != nil {
		body.SetGrainSize(*options.GrainSize)
	}
	if options.Hue != nil {
		body.SetHue(*options.Hue)
	}
	if options.Lightness != nil {
		body.SetLightness(*options.Lightness)
	}
	if options.Noise != nil {
		body.SetNoise(*options.Noise)
	}
	if options.NoisePhase != nil {
		body.SetNoisePhase(*options.NoisePhase)
	}
	if options.Saturation != nil {
		body.SetSaturation(*options.Saturation)
	}
	return c.api().CreateNoiseHLS(ctx).CreateNoiseHLSRequest(*body).Execute()
}

// CreateNoiseHLSAuto: Create a configured `Noise HLS Auto` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Noise HLS Auto` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateNoiseHLSAuto(ctx context.Context, options osbClient.CreateNoiseHLSAutoOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateNoiseHLSAutoRequest()
	if options.GrainSize != nil {
		body.SetGrainSize(*options.GrainSize)
	}
	if options.Hue != nil {
		body.SetHue(*options.Hue)
	}
	if options.Lightness != nil {
		body.SetLightness(*options.Lightness)
	}
	if options.Noise != nil {
		body.SetNoise(*options.Noise)
	}
	if options.NoiseAnimationSpeed != nil {
		body.SetNoiseAnimationSpeed(*options.NoiseAnimationSpeed)
	}
	if options.Saturation != nil {
		body.SetSaturation(*options.Saturation)
	}
	return c.api().CreateNoiseHLSAuto(ctx).CreateNoiseHLSAutoRequest(*body).Execute()
}

// CreateRemoveGrain: Create a configured `Remove Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Remove Grain` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateRemoveGrain(ctx context.Context, options osbClient.CreateRemoveGrainOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRemoveGrainRequest()
	if options.BlendWithOriginalAmount != nil {
		body.SetBlendWithOriginalAmount(*options.BlendWithOriginalAmount)
	}
	if options.BlendWithOriginalBlurMatte != nil {
		body.SetBlendWithOriginalBlurMatte(*options.BlendWithOriginalBlurMatte)
	}
	if options.BlendWithOriginalColorMatchingInvertMatch != nil {
		body.SetBlendWithOriginalColorMatchingInvertMatch(*options.BlendWithOriginalColorMatchingInvertMatch)
	}
	if options.BlendWithOriginalColorMatchingMatchColorUsing != nil {
		body.SetBlendWithOriginalColorMatchingMatchColorUsing(*options.BlendWithOriginalColorMatchingMatchColorUsing)
	}
	if options.BlendWithOriginalColorMatchingMatchingColor != nil {
		body.SetBlendWithOriginalColorMatchingMatchingColor(*options.BlendWithOriginalColorMatchingMatchingColor)
	}
	if options.BlendWithOriginalColorMatchingMatchingSoftness != nil {
		body.SetBlendWithOriginalColorMatchingMatchingSoftness(*options.BlendWithOriginalColorMatchingMatchingSoftness)
	}
	if options.BlendWithOriginalColorMatchingMatchingTolerance != nil {
		body.SetBlendWithOriginalColorMatchingMatchingTolerance(*options.BlendWithOriginalColorMatchingMatchingTolerance)
	}
	if options.BlendWithOriginalCombineMatchAndMaskUsing != nil {
		body.SetBlendWithOriginalCombineMatchAndMaskUsing(*options.BlendWithOriginalCombineMatchAndMaskUsing)
	}
	if options.BlendWithOriginalMaskingLayerIfMaskSizeDiffers != nil {
		body.SetBlendWithOriginalMaskingLayerIfMaskSizeDiffers(*options.BlendWithOriginalMaskingLayerIfMaskSizeDiffers)
	}
	if options.BlendWithOriginalMaskingLayerMaskLayer != nil {
		body.SetBlendWithOriginalMaskingLayerMaskLayer(*options.BlendWithOriginalMaskingLayerMaskLayer)
	}
	if options.BlendWithOriginalMaskingLayerMaskingMode != nil {
		body.SetBlendWithOriginalMaskingLayerMaskingMode(*options.BlendWithOriginalMaskingLayerMaskingMode)
	}
	if options.FineTuningChromaSuppression != nil {
		body.SetFineTuningChromaSuppression(*options.FineTuningChromaSuppression)
	}
	if options.FineTuningCleanSolidAreas != nil {
		body.SetFineTuningCleanSolidAreas(*options.FineTuningCleanSolidAreas)
	}
	if options.FineTuningNoiseSizeBias != nil {
		body.SetFineTuningNoiseSizeBias(*options.FineTuningNoiseSizeBias)
	}
	if options.FineTuningTexture != nil {
		body.SetFineTuningTexture(*options.FineTuningTexture)
	}
	if options.NoiseReductionSettingsChannelNoiseReductionBlueNoiseReduction != nil {
		body.SetNoiseReductionSettingsChannelNoiseReductionBlueNoiseReduction(*options.NoiseReductionSettingsChannelNoiseReductionBlueNoiseReduction)
	}
	if options.NoiseReductionSettingsChannelNoiseReductionGreenNoiseReduction != nil {
		body.SetNoiseReductionSettingsChannelNoiseReductionGreenNoiseReduction(*options.NoiseReductionSettingsChannelNoiseReductionGreenNoiseReduction)
	}
	if options.NoiseReductionSettingsChannelNoiseReductionRedNoiseReduction != nil {
		body.SetNoiseReductionSettingsChannelNoiseReductionRedNoiseReduction(*options.NoiseReductionSettingsChannelNoiseReductionRedNoiseReduction)
	}
	if options.NoiseReductionSettingsMode != nil {
		body.SetNoiseReductionSettingsMode(*options.NoiseReductionSettingsMode)
	}
	if options.NoiseReductionSettingsNoiseReduction != nil {
		body.SetNoiseReductionSettingsNoiseReduction(*options.NoiseReductionSettingsNoiseReduction)
	}
	if options.NoiseReductionSettingsPasses != nil {
		body.SetNoiseReductionSettingsPasses(*options.NoiseReductionSettingsPasses)
	}
	if options.PreviewRegionBoxColor != nil {
		body.SetPreviewRegionBoxColor(*options.PreviewRegionBoxColor)
	}
	if options.PreviewRegionCenter != nil {
		body.SetPreviewRegionCenter(*options.PreviewRegionCenter)
	}
	if options.PreviewRegionHeight != nil {
		body.SetPreviewRegionHeight(*options.PreviewRegionHeight)
	}
	if options.PreviewRegionShowBox != nil {
		body.SetPreviewRegionShowBox(*options.PreviewRegionShowBox)
	}
	if options.PreviewRegionWidth != nil {
		body.SetPreviewRegionWidth(*options.PreviewRegionWidth)
	}
	if options.SamplingNoiseSamplePointsPoint1 != nil {
		body.SetSamplingNoiseSamplePointsPoint1(*options.SamplingNoiseSamplePointsPoint1)
	}
	if options.SamplingNoiseSamplePointsPoint10 != nil {
		body.SetSamplingNoiseSamplePointsPoint10(*options.SamplingNoiseSamplePointsPoint10)
	}
	if options.SamplingNoiseSamplePointsPoint2 != nil {
		body.SetSamplingNoiseSamplePointsPoint2(*options.SamplingNoiseSamplePointsPoint2)
	}
	if options.SamplingNoiseSamplePointsPoint3 != nil {
		body.SetSamplingNoiseSamplePointsPoint3(*options.SamplingNoiseSamplePointsPoint3)
	}
	if options.SamplingNoiseSamplePointsPoint4 != nil {
		body.SetSamplingNoiseSamplePointsPoint4(*options.SamplingNoiseSamplePointsPoint4)
	}
	if options.SamplingNoiseSamplePointsPoint5 != nil {
		body.SetSamplingNoiseSamplePointsPoint5(*options.SamplingNoiseSamplePointsPoint5)
	}
	if options.SamplingNoiseSamplePointsPoint6 != nil {
		body.SetSamplingNoiseSamplePointsPoint6(*options.SamplingNoiseSamplePointsPoint6)
	}
	if options.SamplingNoiseSamplePointsPoint7 != nil {
		body.SetSamplingNoiseSamplePointsPoint7(*options.SamplingNoiseSamplePointsPoint7)
	}
	if options.SamplingNoiseSamplePointsPoint8 != nil {
		body.SetSamplingNoiseSamplePointsPoint8(*options.SamplingNoiseSamplePointsPoint8)
	}
	if options.SamplingNoiseSamplePointsPoint9 != nil {
		body.SetSamplingNoiseSamplePointsPoint9(*options.SamplingNoiseSamplePointsPoint9)
	}
	if options.SamplingNumberOfSamples != nil {
		body.SetSamplingNumberOfSamples(*options.SamplingNumberOfSamples)
	}
	if options.SamplingSampleBoxColor != nil {
		body.SetSamplingSampleBoxColor(*options.SamplingSampleBoxColor)
	}
	if options.SamplingSampleSize != nil {
		body.SetSamplingSampleSize(*options.SamplingSampleSize)
	}
	if options.SamplingSamplingProcess != nil {
		body.SetSamplingSamplingProcess(*options.SamplingSamplingProcess)
	}
	if options.SamplingSourceFrame != nil {
		body.SetSamplingSourceFrame(*options.SamplingSourceFrame)
	}
	if options.TemporalFilteringAmount != nil {
		body.SetTemporalFilteringAmount(*options.TemporalFilteringAmount)
	}
	if options.TemporalFilteringEnabled != nil {
		body.SetTemporalFilteringEnabled(*options.TemporalFilteringEnabled)
	}
	if options.TemporalFilteringMotionSensitivity != nil {
		body.SetTemporalFilteringMotionSensitivity(*options.TemporalFilteringMotionSensitivity)
	}
	if options.UnsharpMaskAmount != nil {
		body.SetUnsharpMaskAmount(*options.UnsharpMaskAmount)
	}
	if options.UnsharpMaskRadius != nil {
		body.SetUnsharpMaskRadius(*options.UnsharpMaskRadius)
	}
	if options.UnsharpMaskThreshold != nil {
		body.SetUnsharpMaskThreshold(*options.UnsharpMaskThreshold)
	}
	if options.ViewingMode != nil {
		body.SetViewingMode(*options.ViewingMode)
	}
	return c.api().CreateRemoveGrain(ctx).CreateRemoveGrainRequest(*body).Execute()
}

// CreateTurbulentNoise: Create a configured `Turbulent Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Turbulent Noise` Noise & Grain effect.
//
// returns: The configured effect model
func (c noiseGrainEffectsBase) CreateTurbulentNoise(ctx context.Context, options osbClient.CreateTurbulentNoiseOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTurbulentNoiseRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.Brightness != nil {
		body.SetBrightness(*options.Brightness)
	}
	if options.Complexity != nil {
		body.SetComplexity(*options.Complexity)
	}
	if options.Contrast != nil {
		body.SetContrast(*options.Contrast)
	}
	if options.Evolution != nil {
		body.SetEvolution(*options.Evolution)
	}
	if options.EvolutionOptionsRandomSeed != nil {
		body.SetEvolutionOptionsRandomSeed(*options.EvolutionOptionsRandomSeed)
	}
	if options.EvolutionOptionsTurbulenceFactor != nil {
		body.SetEvolutionOptionsTurbulenceFactor(*options.EvolutionOptionsTurbulenceFactor)
	}
	if options.FractalType != nil {
		body.SetFractalType(*options.FractalType)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.NoiseType != nil {
		body.SetNoiseType(*options.NoiseType)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Overflow != nil {
		body.SetOverflow(*options.Overflow)
	}
	if options.SubSettingsSubInfluence != nil {
		body.SetSubSettingsSubInfluence(*options.SubSettingsSubInfluence)
	}
	if options.SubSettingsSubScaling != nil {
		body.SetSubSettingsSubScaling(*options.SubSettingsSubScaling)
	}
	if options.TransformOffset != nil {
		body.SetTransformOffset(*options.TransformOffset)
	}
	if options.TransformPerspectiveOffset != nil {
		body.SetTransformPerspectiveOffset(*options.TransformPerspectiveOffset)
	}
	if options.TransformRotation != nil {
		body.SetTransformRotation(*options.TransformRotation)
	}
	if options.TransformScale != nil {
		body.SetTransformScale(*options.TransformScale)
	}
	if options.TransformScaleHeight != nil {
		body.SetTransformScaleHeight(*options.TransformScaleHeight)
	}
	if options.TransformScaleWidth != nil {
		body.SetTransformScaleWidth(*options.TransformScaleWidth)
	}
	if options.TransformUniformScaling != nil {
		body.SetTransformUniformScaling(*options.TransformUniformScaling)
	}
	return c.api().CreateTurbulentNoise(ctx).CreateTurbulentNoiseRequest(*body).Execute()
}
