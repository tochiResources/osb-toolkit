package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// immersiveVideoEffectsBase is the stateless generated base client for ImmersiveVideoEffects.
type immersiveVideoEffectsBase struct{}

// api returns the generated ImmersiveVideoEffects service bound to the shared stateless native bridge.
func (c immersiveVideoEffectsBase) api() *osb.ImmersiveVideoEffectsService {
	return osb.StatelessAPI().ImmersiveVideoEffectsAPI
}

// CreateVRBlur: Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR Blur` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRBlur(ctx context.Context, options osbClient.CreateVRBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRBlurRequest()
	if options.Blurriness != nil {
		body.SetBlurriness(*options.Blurriness)
	}
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.HorizontalFieldOfView != nil {
		body.SetHorizontalFieldOfView(*options.HorizontalFieldOfView)
	}
	if options.VerticalFieldOfView != nil {
		body.SetVerticalFieldOfView(*options.VerticalFieldOfView)
	}
	return c.api().CreateVRBlur(ctx).CreateVRBlurRequest(*body).Execute()
}

// CreateVRChromaticAberrations: Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR Chromatic Aberrations` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRChromaticAberrations(ctx context.Context, options osbClient.CreateVRChromaticAberrationsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRChromaticAberrationsRequest()
	if options.AberrationBlue != nil {
		body.SetAberrationBlue(*options.AberrationBlue)
	}
	if options.AberrationGreen != nil {
		body.SetAberrationGreen(*options.AberrationGreen)
	}
	if options.AberrationRed != nil {
		body.SetAberrationRed(*options.AberrationRed)
	}
	if options.CenterPan != nil {
		body.SetCenterPan(*options.CenterPan)
	}
	if options.CenterTilt != nil {
		body.SetCenterTilt(*options.CenterTilt)
	}
	if options.Falloff != nil {
		body.SetFalloff(*options.Falloff)
	}
	if options.FalloffInvert != nil {
		body.SetFalloffInvert(*options.FalloffInvert)
	}
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.HorizontalFieldOfView != nil {
		body.SetHorizontalFieldOfView(*options.HorizontalFieldOfView)
	}
	if options.VerticalFieldOfView != nil {
		body.SetVerticalFieldOfView(*options.VerticalFieldOfView)
	}
	return c.api().CreateVRChromaticAberrations(ctx).CreateVRChromaticAberrationsRequest(*body).Execute()
}

// CreateVRColorGradients: Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR Color Gradients` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRColorGradients(ctx context.Context, options osbClient.CreateVRColorGradientsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRColorGradientsRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.Color1 != nil {
		body.SetColor1(*options.Color1)
	}
	if options.Color2 != nil {
		body.SetColor2(*options.Color2)
	}
	if options.Color3 != nil {
		body.SetColor3(*options.Color3)
	}
	if options.Color4 != nil {
		body.SetColor4(*options.Color4)
	}
	if options.Color5 != nil {
		body.SetColor5(*options.Color5)
	}
	if options.Color6 != nil {
		body.SetColor6(*options.Color6)
	}
	if options.Color7 != nil {
		body.SetColor7(*options.Color7)
	}
	if options.Color8 != nil {
		body.SetColor8(*options.Color8)
	}
	if options.EnablePoint1 != nil {
		body.SetEnablePoint1(*options.EnablePoint1)
	}
	if options.EnablePoint2 != nil {
		body.SetEnablePoint2(*options.EnablePoint2)
	}
	if options.EnablePoint3 != nil {
		body.SetEnablePoint3(*options.EnablePoint3)
	}
	if options.EnablePoint4 != nil {
		body.SetEnablePoint4(*options.EnablePoint4)
	}
	if options.EnablePoint5 != nil {
		body.SetEnablePoint5(*options.EnablePoint5)
	}
	if options.EnablePoint6 != nil {
		body.SetEnablePoint6(*options.EnablePoint6)
	}
	if options.EnablePoint7 != nil {
		body.SetEnablePoint7(*options.EnablePoint7)
	}
	if options.EnablePoint8 != nil {
		body.SetEnablePoint8(*options.EnablePoint8)
	}
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.GradientBlend != nil {
		body.SetGradientBlend(*options.GradientBlend)
	}
	if options.HorizontalFieldOfView != nil {
		body.SetHorizontalFieldOfView(*options.HorizontalFieldOfView)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Point1 != nil {
		body.SetPoint1(*options.Point1)
	}
	if options.Point2 != nil {
		body.SetPoint2(*options.Point2)
	}
	if options.Point3 != nil {
		body.SetPoint3(*options.Point3)
	}
	if options.Point4 != nil {
		body.SetPoint4(*options.Point4)
	}
	if options.Point5 != nil {
		body.SetPoint5(*options.Point5)
	}
	if options.Point6 != nil {
		body.SetPoint6(*options.Point6)
	}
	if options.Point7 != nil {
		body.SetPoint7(*options.Point7)
	}
	if options.Point8 != nil {
		body.SetPoint8(*options.Point8)
	}
	if options.VerticalFieldOfView != nil {
		body.SetVerticalFieldOfView(*options.VerticalFieldOfView)
	}
	return c.api().CreateVRColorGradients(ctx).CreateVRColorGradientsRequest(*body).Execute()
}

// CreateVRConverter: Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR Converter` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRConverter(ctx context.Context, options osbClient.CreateVRConverterOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRConverterRequest()
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.InvertRotation != nil {
		body.SetInvertRotation(*options.InvertRotation)
	}
	if options.OutputFrameWidth != nil {
		body.SetOutputFrameWidth(*options.OutputFrameWidth)
	}
	if options.Pan != nil {
		body.SetPan(*options.Pan)
	}
	if options.Roll != nil {
		body.SetRoll(*options.Roll)
	}
	if options.SourceFullDomeFov != nil {
		body.SetSourceFullDomeFov(*options.SourceFullDomeFov)
	}
	if options.SourceHorizontalFov != nil {
		body.SetSourceHorizontalFov(*options.SourceHorizontalFov)
	}
	if options.SourceProjection != nil {
		body.SetSourceProjection(*options.SourceProjection)
	}
	if options.TargetFullDomeFov != nil {
		body.SetTargetFullDomeFov(*options.TargetFullDomeFov)
	}
	if options.TargetHorizontalFov != nil {
		body.SetTargetHorizontalFov(*options.TargetHorizontalFov)
	}
	if options.TargetProjection != nil {
		body.SetTargetProjection(*options.TargetProjection)
	}
	if options.Tilt != nil {
		body.SetTilt(*options.Tilt)
	}
	return c.api().CreateVRConverter(ctx).CreateVRConverterRequest(*body).Execute()
}

// CreateVRDeNoise: Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR De-Noise` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRDeNoise(ctx context.Context, options osbClient.CreateVRDeNoiseOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRDeNoiseRequest()
	if options.Detail != nil {
		body.SetDetail(*options.Detail)
	}
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.HorizontalFieldOfView != nil {
		body.SetHorizontalFieldOfView(*options.HorizontalFieldOfView)
	}
	if options.NoiseLevel != nil {
		body.SetNoiseLevel(*options.NoiseLevel)
	}
	if options.NoiseType != nil {
		body.SetNoiseType(*options.NoiseType)
	}
	if options.VerticalFieldOfView != nil {
		body.SetVerticalFieldOfView(*options.VerticalFieldOfView)
	}
	return c.api().CreateVRDeNoise(ctx).CreateVRDeNoiseRequest(*body).Execute()
}

// CreateVRDigitalGlitch: Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR Digital Glitch` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRDigitalGlitch(ctx context.Context, options osbClient.CreateVRDigitalGlitchOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRDigitalGlitchRequest()
	if options.ColorBlueOffset != nil {
		body.SetColorBlueOffset(*options.ColorBlueOffset)
	}
	if options.ColorDistortion != nil {
		body.SetColorDistortion(*options.ColorDistortion)
	}
	if options.ColorEvolution != nil {
		body.SetColorEvolution(*options.ColorEvolution)
	}
	if options.ColorGreenOffset != nil {
		body.SetColorGreenOffset(*options.ColorGreenOffset)
	}
	if options.ColorRedOffset != nil {
		body.SetColorRedOffset(*options.ColorRedOffset)
	}
	if options.DistortionComplexity != nil {
		body.SetDistortionComplexity(*options.DistortionComplexity)
	}
	if options.DistortionEvolution != nil {
		body.SetDistortionEvolution(*options.DistortionEvolution)
	}
	if options.DistortionRate != nil {
		body.SetDistortionRate(*options.DistortionRate)
	}
	if options.EvolutionOptionsCycle != nil {
		body.SetEvolutionOptionsCycle(*options.EvolutionOptionsCycle)
	}
	if options.EvolutionOptionsCycleEvolution != nil {
		body.SetEvolutionOptionsCycleEvolution(*options.EvolutionOptionsCycleEvolution)
	}
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.GeometricDistortion != nil {
		body.SetGeometricDistortion(*options.GeometricDistortion)
	}
	if options.GeometricHorizontalDisplacement != nil {
		body.SetGeometricHorizontalDisplacement(*options.GeometricHorizontalDisplacement)
	}
	if options.GeometricVerticalDisplacement != nil {
		body.SetGeometricVerticalDisplacement(*options.GeometricVerticalDisplacement)
	}
	if options.GeometryDistortionX != nil {
		body.SetGeometryDistortionX(*options.GeometryDistortionX)
	}
	if options.GeometryDistortionY != nil {
		body.SetGeometryDistortionY(*options.GeometryDistortionY)
	}
	if options.GeometryDistortionZ != nil {
		body.SetGeometryDistortionZ(*options.GeometryDistortionZ)
	}
	if options.HorizontalFieldOfView != nil {
		body.SetHorizontalFieldOfView(*options.HorizontalFieldOfView)
	}
	if options.MasterAmplitude != nil {
		body.SetMasterAmplitude(*options.MasterAmplitude)
	}
	if options.NoiseColorNoise != nil {
		body.SetNoiseColorNoise(*options.NoiseColorNoise)
	}
	if options.NoiseEvolution != nil {
		body.SetNoiseEvolution(*options.NoiseEvolution)
	}
	if options.NoiseQuantity != nil {
		body.SetNoiseQuantity(*options.NoiseQuantity)
	}
	if options.NoiseScale != nil {
		body.SetNoiseScale(*options.NoiseScale)
	}
	if options.NoiseStrength != nil {
		body.SetNoiseStrength(*options.NoiseStrength)
	}
	if options.PoiAspect != nil {
		body.SetPoiAspect(*options.PoiAspect)
	}
	if options.PoiScale != nil {
		body.SetPoiScale(*options.PoiScale)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.ScanlineSpacing != nil {
		body.SetScanlineSpacing(*options.ScanlineSpacing)
	}
	if options.Scanlines != nil {
		body.SetScanlines(*options.Scanlines)
	}
	if options.SubSettingsSubInfluence != nil {
		body.SetSubSettingsSubInfluence(*options.SubSettingsSubInfluence)
	}
	if options.SubSettingsSubScaling != nil {
		body.SetSubSettingsSubScaling(*options.SubSettingsSubScaling)
	}
	if options.TargetFeather != nil {
		body.SetTargetFeather(*options.TargetFeather)
	}
	if options.TargetPan != nil {
		body.SetTargetPan(*options.TargetPan)
	}
	if options.TargetRadius != nil {
		body.SetTargetRadius(*options.TargetRadius)
	}
	if options.TargetTilt != nil {
		body.SetTargetTilt(*options.TargetTilt)
	}
	if options.TransformScaleX != nil {
		body.SetTransformScaleX(*options.TransformScaleX)
	}
	if options.TransformScaleY != nil {
		body.SetTransformScaleY(*options.TransformScaleY)
	}
	if options.TransformScaleZ != nil {
		body.SetTransformScaleZ(*options.TransformScaleZ)
	}
	if options.TransformTranslateX != nil {
		body.SetTransformTranslateX(*options.TransformTranslateX)
	}
	if options.TransformTranslateY != nil {
		body.SetTransformTranslateY(*options.TransformTranslateY)
	}
	if options.TransformTranslateZ != nil {
		body.SetTransformTranslateZ(*options.TransformTranslateZ)
	}
	if options.VerticalFieldOfView != nil {
		body.SetVerticalFieldOfView(*options.VerticalFieldOfView)
	}
	return c.api().CreateVRDigitalGlitch(ctx).CreateVRDigitalGlitchRequest(*body).Execute()
}

// CreateVRFractalNoise: Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR Fractal Noise` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRFractalNoise(ctx context.Context, options osbClient.CreateVRFractalNoiseOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRFractalNoiseRequest()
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
	if options.FractalType != nil {
		body.SetFractalType(*options.FractalType)
	}
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.HorizontalFieldOfView != nil {
		body.SetHorizontalFieldOfView(*options.HorizontalFieldOfView)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.SubSettingsSubInfluence != nil {
		body.SetSubSettingsSubInfluence(*options.SubSettingsSubInfluence)
	}
	if options.SubSettingsSubPan != nil {
		body.SetSubSettingsSubPan(*options.SubSettingsSubPan)
	}
	if options.SubSettingsSubRoll != nil {
		body.SetSubSettingsSubRoll(*options.SubSettingsSubRoll)
	}
	if options.SubSettingsSubScaling != nil {
		body.SetSubSettingsSubScaling(*options.SubSettingsSubScaling)
	}
	if options.SubSettingsSubTilt != nil {
		body.SetSubSettingsSubTilt(*options.SubSettingsSubTilt)
	}
	if options.TransformPan != nil {
		body.SetTransformPan(*options.TransformPan)
	}
	if options.TransformRoll != nil {
		body.SetTransformRoll(*options.TransformRoll)
	}
	if options.TransformScale != nil {
		body.SetTransformScale(*options.TransformScale)
	}
	if options.TransformTilt != nil {
		body.SetTransformTilt(*options.TransformTilt)
	}
	if options.VerticalFieldOfView != nil {
		body.SetVerticalFieldOfView(*options.VerticalFieldOfView)
	}
	return c.api().CreateVRFractalNoise(ctx).CreateVRFractalNoiseRequest(*body).Execute()
}

// CreateVRGlow: Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR Glow` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRGlow(ctx context.Context, options osbClient.CreateVRGlowOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRGlowRequest()
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.GlowBrightness != nil {
		body.SetGlowBrightness(*options.GlowBrightness)
	}
	if options.GlowRadius != nil {
		body.SetGlowRadius(*options.GlowRadius)
	}
	if options.GlowSaturation != nil {
		body.SetGlowSaturation(*options.GlowSaturation)
	}
	if options.HorizontalFieldOfView != nil {
		body.SetHorizontalFieldOfView(*options.HorizontalFieldOfView)
	}
	if options.LuminanceThreshold != nil {
		body.SetLuminanceThreshold(*options.LuminanceThreshold)
	}
	if options.TintColor != nil {
		body.SetTintColor(*options.TintColor)
	}
	if options.UseTintColor != nil {
		body.SetUseTintColor(*options.UseTintColor)
	}
	if options.VerticalFieldOfView != nil {
		body.SetVerticalFieldOfView(*options.VerticalFieldOfView)
	}
	return c.api().CreateVRGlow(ctx).CreateVRGlowRequest(*body).Execute()
}

// CreateVRPlaneToSphere: Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR Plane to Sphere` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRPlaneToSphere(ctx context.Context, options osbClient.CreateVRPlaneToSphereOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRPlaneToSphereRequest()
	if options.Feather != nil {
		body.SetFeather(*options.Feather)
	}
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.HorizontalFieldOfView != nil {
		body.SetHorizontalFieldOfView(*options.HorizontalFieldOfView)
	}
	if options.Pan != nil {
		body.SetPan(*options.Pan)
	}
	if options.Roll != nil {
		body.SetRoll(*options.Roll)
	}
	if options.RotateProjectionPan != nil {
		body.SetRotateProjectionPan(*options.RotateProjectionPan)
	}
	if options.RotateProjectionRoll != nil {
		body.SetRotateProjectionRoll(*options.RotateProjectionRoll)
	}
	if options.RotateProjectionTilt != nil {
		body.SetRotateProjectionTilt(*options.RotateProjectionTilt)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.StereoDisparity != nil {
		body.SetStereoDisparity(*options.StereoDisparity)
	}
	if options.Tilt != nil {
		body.SetTilt(*options.Tilt)
	}
	if options.VerticalFieldOfView != nil {
		body.SetVerticalFieldOfView(*options.VerticalFieldOfView)
	}
	return c.api().CreateVRPlaneToSphere(ctx).CreateVRPlaneToSphereRequest(*body).Execute()
}

// CreateVRRotateSphere: Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR Rotate Sphere` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRRotateSphere(ctx context.Context, options osbClient.CreateVRRotateSphereOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRRotateSphereRequest()
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.HorizontalFieldOfView != nil {
		body.SetHorizontalFieldOfView(*options.HorizontalFieldOfView)
	}
	if options.InvertRotation != nil {
		body.SetInvertRotation(*options.InvertRotation)
	}
	if options.Pan != nil {
		body.SetPan(*options.Pan)
	}
	if options.Roll != nil {
		body.SetRoll(*options.Roll)
	}
	if options.Tilt != nil {
		body.SetTilt(*options.Tilt)
	}
	if options.VerticalFieldOfView != nil {
		body.SetVerticalFieldOfView(*options.VerticalFieldOfView)
	}
	return c.api().CreateVRRotateSphere(ctx).CreateVRRotateSphereRequest(*body).Execute()
}

// CreateVRSharpen: Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR Sharpen` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRSharpen(ctx context.Context, options osbClient.CreateVRSharpenOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRSharpenRequest()
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.HorizontalFieldOfView != nil {
		body.SetHorizontalFieldOfView(*options.HorizontalFieldOfView)
	}
	if options.SharpenAmount != nil {
		body.SetSharpenAmount(*options.SharpenAmount)
	}
	if options.VerticalFieldOfView != nil {
		body.SetVerticalFieldOfView(*options.VerticalFieldOfView)
	}
	return c.api().CreateVRSharpen(ctx).CreateVRSharpenRequest(*body).Execute()
}

// CreateVRSphereToPlane: Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `VR Sphere to Plane` Immersive Video effect.
//
// returns: The configured effect model
func (c immersiveVideoEffectsBase) CreateVRSphereToPlane(ctx context.Context, options osbClient.CreateVRSphereToPlaneOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVRSphereToPlaneRequest()
	if options.FrameLayout != nil {
		body.SetFrameLayout(*options.FrameLayout)
	}
	if options.HorizontalFov != nil {
		body.SetHorizontalFov(*options.HorizontalFov)
	}
	if options.InputFormat != nil {
		body.SetInputFormat(*options.InputFormat)
	}
	if options.InvertRotation != nil {
		body.SetInvertRotation(*options.InvertRotation)
	}
	if options.OutputFrameRatio != nil {
		body.SetOutputFrameRatio(*options.OutputFrameRatio)
	}
	if options.OutputFrameWidth != nil {
		body.SetOutputFrameWidth(*options.OutputFrameWidth)
	}
	if options.Pan != nil {
		body.SetPan(*options.Pan)
	}
	if options.Roll != nil {
		body.SetRoll(*options.Roll)
	}
	if options.Tilt != nil {
		body.SetTilt(*options.Tilt)
	}
	return c.api().CreateVRSphereToPlane(ctx).CreateVRSphereToPlaneRequest(*body).Execute()
}
