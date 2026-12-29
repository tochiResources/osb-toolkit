package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// transitionEffectsBase is the stateless generated base client for TransitionEffects.
type transitionEffectsBase struct{}

// api returns the generated TransitionEffects service bound to the shared stateless native bridge.
func (c transitionEffectsBase) api() *osb.TransitionEffectsService {
	return osb.StatelessAPI().TransitionEffectsAPI
}

// CreateBlockDissolve: Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Block Dissolve` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateBlockDissolve(ctx context.Context, options osbClient.CreateBlockDissolveOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBlockDissolveRequest()
	if options.BlockHeight != nil {
		body.SetBlockHeight(*options.BlockHeight)
	}
	if options.BlockWidth != nil {
		body.SetBlockWidth(*options.BlockWidth)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.Feather != nil {
		body.SetFeather(*options.Feather)
	}
	if options.SoftEdges != nil {
		body.SetSoftEdges(*options.SoftEdges)
	}
	return c.api().CreateBlockDissolve(ctx).CreateBlockDissolveRequest(*body).Execute()
}

// CreateCardWipe: Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Card Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateCardWipe(ctx context.Context, options osbClient.CreateCardWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCardWipeRequest()
	if options.BackLayer != nil {
		body.SetBackLayer(*options.BackLayer)
	}
	if options.CameraPositionCameraZ != nil {
		body.SetCameraPositionCameraZ(*options.CameraPositionCameraZ)
	}
	if options.CameraPositionFocalLength != nil {
		body.SetCameraPositionFocalLength(*options.CameraPositionFocalLength)
	}
	if options.CameraPositionTransformOrder != nil {
		body.SetCameraPositionTransformOrder(*options.CameraPositionTransformOrder)
	}
	if options.CameraPositionXRotation != nil {
		body.SetCameraPositionXRotation(*options.CameraPositionXRotation)
	}
	if options.CameraPositionXyPosition != nil {
		body.SetCameraPositionXyPosition(*options.CameraPositionXyPosition)
	}
	if options.CameraPositionYRotation != nil {
		body.SetCameraPositionYRotation(*options.CameraPositionYRotation)
	}
	if options.CameraPositionZRotation != nil {
		body.SetCameraPositionZRotation(*options.CameraPositionZRotation)
	}
	if options.CameraSystem != nil {
		body.SetCameraSystem(*options.CameraSystem)
	}
	if options.CardScale != nil {
		body.SetCardScale(*options.CardScale)
	}
	if options.Columns != nil {
		body.SetColumns(*options.Columns)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.CornerPinsAutoFocalLength != nil {
		body.SetCornerPinsAutoFocalLength(*options.CornerPinsAutoFocalLength)
	}
	if options.CornerPinsFocalLength != nil {
		body.SetCornerPinsFocalLength(*options.CornerPinsFocalLength)
	}
	if options.CornerPinsLowerLeftCorner != nil {
		body.SetCornerPinsLowerLeftCorner(*options.CornerPinsLowerLeftCorner)
	}
	if options.CornerPinsLowerRightCorner != nil {
		body.SetCornerPinsLowerRightCorner(*options.CornerPinsLowerRightCorner)
	}
	if options.CornerPinsUpperLeftCorner != nil {
		body.SetCornerPinsUpperLeftCorner(*options.CornerPinsUpperLeftCorner)
	}
	if options.CornerPinsUpperRightCorner != nil {
		body.SetCornerPinsUpperRightCorner(*options.CornerPinsUpperRightCorner)
	}
	if options.FlipAxis != nil {
		body.SetFlipAxis(*options.FlipAxis)
	}
	if options.FlipDirection != nil {
		body.SetFlipDirection(*options.FlipDirection)
	}
	if options.FlipOrder != nil {
		body.SetFlipOrder(*options.FlipOrder)
	}
	if options.GradientLayer != nil {
		body.SetGradientLayer(*options.GradientLayer)
	}
	if options.LightingAmbientLight != nil {
		body.SetLightingAmbientLight(*options.LightingAmbientLight)
	}
	if options.LightingLightColor != nil {
		body.SetLightingLightColor(*options.LightingLightColor)
	}
	if options.LightingLightDepth != nil {
		body.SetLightingLightDepth(*options.LightingLightDepth)
	}
	if options.LightingLightIntensity != nil {
		body.SetLightingLightIntensity(*options.LightingLightIntensity)
	}
	if options.LightingLightPosition != nil {
		body.SetLightingLightPosition(*options.LightingLightPosition)
	}
	if options.LightingLightType != nil {
		body.SetLightingLightType(*options.LightingLightType)
	}
	if options.MaterialDiffuse != nil {
		body.SetMaterialDiffuse(*options.MaterialDiffuse)
	}
	if options.MaterialHighlightSharpness != nil {
		body.SetMaterialHighlightSharpness(*options.MaterialHighlightSharpness)
	}
	if options.MaterialSpecular != nil {
		body.SetMaterialSpecular(*options.MaterialSpecular)
	}
	if options.PositionJitterJitterSpeed != nil {
		body.SetPositionJitterJitterSpeed(*options.PositionJitterJitterSpeed)
	}
	if options.PositionJitterXJitterAmount != nil {
		body.SetPositionJitterXJitterAmount(*options.PositionJitterXJitterAmount)
	}
	if options.PositionJitterYJitterAmount != nil {
		body.SetPositionJitterYJitterAmount(*options.PositionJitterYJitterAmount)
	}
	if options.PositionJitterYJitterSpeed != nil {
		body.SetPositionJitterYJitterSpeed(*options.PositionJitterYJitterSpeed)
	}
	if options.PositionJitterZJitterAmount != nil {
		body.SetPositionJitterZJitterAmount(*options.PositionJitterZJitterAmount)
	}
	if options.PositionJitterZJitterSpeed != nil {
		body.SetPositionJitterZJitterSpeed(*options.PositionJitterZJitterSpeed)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.RotationJitterRotJitterSpeed != nil {
		body.SetRotationJitterRotJitterSpeed(*options.RotationJitterRotJitterSpeed)
	}
	if options.RotationJitterXRotJitterAmount != nil {
		body.SetRotationJitterXRotJitterAmount(*options.RotationJitterXRotJitterAmount)
	}
	if options.RotationJitterYRotJitterAmount != nil {
		body.SetRotationJitterYRotJitterAmount(*options.RotationJitterYRotJitterAmount)
	}
	if options.RotationJitterYRotJitterSpeed != nil {
		body.SetRotationJitterYRotJitterSpeed(*options.RotationJitterYRotJitterSpeed)
	}
	if options.RotationJitterZRotJitterAmount != nil {
		body.SetRotationJitterZRotJitterAmount(*options.RotationJitterZRotJitterAmount)
	}
	if options.RotationJitterZRotJitterSpeed != nil {
		body.SetRotationJitterZRotJitterSpeed(*options.RotationJitterZRotJitterSpeed)
	}
	if options.Rows != nil {
		body.SetRows(*options.Rows)
	}
	if options.RowsAndColumns != nil {
		body.SetRowsAndColumns(*options.RowsAndColumns)
	}
	if options.TimingRandomness != nil {
		body.SetTimingRandomness(*options.TimingRandomness)
	}
	if options.TransitionWidth != nil {
		body.SetTransitionWidth(*options.TransitionWidth)
	}
	return c.api().CreateCardWipe(ctx).CreateCardWipeRequest(*body).Execute()
}

// CreateGlassWipe: Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Glass Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateGlassWipe(ctx context.Context, options osbClient.CreateGlassWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGlassWipeRequest()
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.DisplacementAmount != nil {
		body.SetDisplacementAmount(*options.DisplacementAmount)
	}
	if options.GradientLayer != nil {
		body.SetGradientLayer(*options.GradientLayer)
	}
	if options.LayerToReveal != nil {
		body.SetLayerToReveal(*options.LayerToReveal)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	return c.api().CreateGlassWipe(ctx).CreateGlassWipeRequest(*body).Execute()
}

// CreateGradientWipe: Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Gradient Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateGradientWipe(ctx context.Context, options osbClient.CreateGradientWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGradientWipeRequest()
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.GradientLayer != nil {
		body.SetGradientLayer(*options.GradientLayer)
	}
	if options.GradientPlacement != nil {
		body.SetGradientPlacement(*options.GradientPlacement)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	return c.api().CreateGradientWipe(ctx).CreateGradientWipeRequest(*body).Execute()
}

// CreateGridWipe: Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Grid Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateGridWipe(ctx context.Context, options osbClient.CreateGridWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGridWipeRequest()
	if options.Border != nil {
		body.SetBorder(*options.Border)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.Reverse != nil {
		body.SetReverse(*options.Reverse)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Shape != nil {
		body.SetShape(*options.Shape)
	}
	if options.Tiles != nil {
		body.SetTiles(*options.Tiles)
	}
	return c.api().CreateGridWipe(ctx).CreateGridWipeRequest(*body).Execute()
}

// CreateIrisWipe: Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Iris Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateIrisWipe(ctx context.Context, options osbClient.CreateIrisWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateIrisWipeRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Feather != nil {
		body.SetFeather(*options.Feather)
	}
	if options.InnerRadius != nil {
		body.SetInnerRadius(*options.InnerRadius)
	}
	if options.OuterRadius != nil {
		body.SetOuterRadius(*options.OuterRadius)
	}
	if options.Points != nil {
		body.SetPoints(*options.Points)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.UseInnerRadius != nil {
		body.SetUseInnerRadius(*options.UseInnerRadius)
	}
	return c.api().CreateIrisWipe(ctx).CreateIrisWipeRequest(*body).Execute()
}

// CreateLightWipe: Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Light Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateLightWipe(ctx context.Context, options osbClient.CreateLightWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLightWipeRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.ColorFromSource != nil {
		body.SetColorFromSource(*options.ColorFromSource)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Intensity != nil {
		body.SetIntensity(*options.Intensity)
	}
	if options.Reverse != nil {
		body.SetReverse(*options.Reverse)
	}
	if options.Shape != nil {
		body.SetShape(*options.Shape)
	}
	return c.api().CreateLightWipe(ctx).CreateLightWipeRequest(*body).Execute()
}

// CreateLineSweep: Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Line Sweep` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateLineSweep(ctx context.Context, options osbClient.CreateLineSweepOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLineSweepRequest()
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.FlipDirection != nil {
		body.SetFlipDirection(*options.FlipDirection)
	}
	if options.Slant != nil {
		body.SetSlant(*options.Slant)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	return c.api().CreateLineSweep(ctx).CreateLineSweepRequest(*body).Execute()
}

// CreateLinearWipe: Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Linear Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateLinearWipe(ctx context.Context, options osbClient.CreateLinearWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLinearWipeRequest()
	if options.Angle != nil {
		body.SetAngle(*options.Angle)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.Feather != nil {
		body.SetFeather(*options.Feather)
	}
	return c.api().CreateLinearWipe(ctx).CreateLinearWipeRequest(*body).Execute()
}

// CreateLuminanceImageWipe: Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Luminance Image Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateLuminanceImageWipe(ctx context.Context, options osbClient.CreateLuminanceImageWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLuminanceImageWipeRequest()
	if options.AutoSoftness != nil {
		body.SetAutoSoftness(*options.AutoSoftness)
	}
	if options.Blur != nil {
		body.SetBlur(*options.Blur)
	}
	if options.BorderSoftness != nil {
		body.SetBorderSoftness(*options.BorderSoftness)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.InverseGradient != nil {
		body.SetInverseGradient(*options.InverseGradient)
	}
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Property != nil {
		body.SetProperty(*options.Property)
	}
	return c.api().CreateLuminanceImageWipe(ctx).CreateLuminanceImageWipeRequest(*body).Execute()
}

// CreateRadialScaleWipe: Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Radial Scale Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateRadialScaleWipe(ctx context.Context, options osbClient.CreateRadialScaleWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRadialScaleWipeRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.Reverse != nil {
		body.SetReverse(*options.Reverse)
	}
	return c.api().CreateRadialScaleWipe(ctx).CreateRadialScaleWipeRequest(*body).Execute()
}

// CreateRadialWipe: Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Radial Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateRadialWipe(ctx context.Context, options osbClient.CreateRadialWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRadialWipeRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.Feather != nil {
		body.SetFeather(*options.Feather)
	}
	if options.StartAngle != nil {
		body.SetStartAngle(*options.StartAngle)
	}
	if options.Wipe != nil {
		body.SetWipe(*options.Wipe)
	}
	return c.api().CreateRadialWipe(ctx).CreateRadialWipeRequest(*body).Execute()
}

// CreateScaleWipe: Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Scale Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateScaleWipe(ctx context.Context, options osbClient.CreateScaleWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateScaleWipeRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Stretch != nil {
		body.SetStretch(*options.Stretch)
	}
	return c.api().CreateScaleWipe(ctx).CreateScaleWipeRequest(*body).Execute()
}

// CreateSerratedWipe: Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Serrated Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateSerratedWipe(ctx context.Context, options osbClient.CreateSerratedWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSerratedWipeRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.Shape != nil {
		body.SetShape(*options.Shape)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api().CreateSerratedWipe(ctx).CreateSerratedWipeRequest(*body).Execute()
}

// CreateTwistWipe: Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Twist Wipe` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateTwistWipe(ctx context.Context, options osbClient.CreateTwistWipeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTwistWipeRequest()
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Backside != nil {
		body.SetBackside(*options.Backside)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.Shading != nil {
		body.SetShading(*options.Shading)
	}
	return c.api().CreateTwistWipe(ctx).CreateTwistWipeRequest(*body).Execute()
}

// CreateVenetianBlinds: Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Venetian Blinds` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateVenetianBlinds(ctx context.Context, options osbClient.CreateVenetianBlindsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVenetianBlindsRequest()
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Feather != nil {
		body.SetFeather(*options.Feather)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api().CreateVenetianBlinds(ctx).CreateVenetianBlindsRequest(*body).Execute()
}

// CreateWarpDissolve: Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Warp Dissolve` Transition effect.
//
// returns: The configured effect model
func (c transitionEffectsBase) CreateWarpDissolve(ctx context.Context, options osbClient.CreateWarpDissolveOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateWarpDissolveRequest()
	if options.BlendSpan != nil {
		body.SetBlendSpan(*options.BlendSpan)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.LayerToReveal != nil {
		body.SetLayerToReveal(*options.LayerToReveal)
	}
	if options.Reactor != nil {
		body.SetReactor(*options.Reactor)
	}
	if options.ReactorLayer != nil {
		body.SetReactorLayer(*options.ReactorLayer)
	}
	if options.Smoothness != nil {
		body.SetSmoothness(*options.Smoothness)
	}
	if options.WarpAmount != nil {
		body.SetWarpAmount(*options.WarpAmount)
	}
	if options.WarpDirection != nil {
		body.SetWarpDirection(*options.WarpDirection)
	}
	return c.api().CreateWarpDissolve(ctx).CreateWarpDissolveRequest(*body).Execute()
}
