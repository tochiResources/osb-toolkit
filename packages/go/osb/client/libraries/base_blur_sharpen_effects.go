package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// blurSharpenEffectsBase is the stateless generated base client for BlurSharpenEffects.
type blurSharpenEffectsBase struct{}

// api returns the generated BlurSharpenEffects service bound to the shared stateless native bridge.
func (c blurSharpenEffectsBase) api() *osb.BlurSharpenEffectsService {
	return osb.StatelessAPI().BlurSharpenEffectsAPI
}

// CreateBilateralBlur: Create a configured `Bilateral Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Bilateral Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateBilateralBlur(ctx context.Context, options osbClient.CreateBilateralBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBilateralBlurRequest()
	if options.Colorize != nil {
		body.SetColorize(*options.Colorize)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	return c.api().CreateBilateralBlur(ctx).CreateBilateralBlurRequest(*body).Execute()
}

// CreateCameraLensBlur: Create a configured `Camera Lens Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Camera Lens Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateCameraLensBlur(ctx context.Context, options osbClient.CreateCameraLensBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCameraLensBlurRequest()
	if options.BlurMapBlurFocalDistance != nil {
		body.SetBlurMapBlurFocalDistance(*options.BlurMapBlurFocalDistance)
	}
	if options.BlurMapBlurMapLayer != nil {
		body.SetBlurMapBlurMapLayer(*options.BlurMapBlurMapLayer)
	}
	if options.BlurMapChannel != nil {
		body.SetBlurMapChannel(*options.BlurMapChannel)
	}
	if options.BlurMapInvertBlurMap != nil {
		body.SetBlurMapInvertBlurMap(*options.BlurMapInvertBlurMap)
	}
	if options.BlurMapPlacement != nil {
		body.SetBlurMapPlacement(*options.BlurMapPlacement)
	}
	if options.BlurRadius != nil {
		body.SetBlurRadius(*options.BlurRadius)
	}
	if options.HighlightHighlightSaturation != nil {
		body.SetHighlightHighlightSaturation(*options.HighlightHighlightSaturation)
	}
	if options.HighlightSpecularBrightness != nil {
		body.SetHighlightSpecularBrightness(*options.HighlightSpecularBrightness)
	}
	if options.HighlightSpecularThreshold != nil {
		body.SetHighlightSpecularThreshold(*options.HighlightSpecularThreshold)
	}
	if options.IrisPropertiesDiffractionFringe != nil {
		body.SetIrisPropertiesDiffractionFringe(*options.IrisPropertiesDiffractionFringe)
	}
	if options.IrisPropertiesIrisAspectRatio != nil {
		body.SetIrisPropertiesIrisAspectRatio(*options.IrisPropertiesIrisAspectRatio)
	}
	if options.IrisPropertiesIrisRotation != nil {
		body.SetIrisPropertiesIrisRotation(*options.IrisPropertiesIrisRotation)
	}
	if options.IrisPropertiesIrisRoundness != nil {
		body.SetIrisPropertiesIrisRoundness(*options.IrisPropertiesIrisRoundness)
	}
	if options.IrisPropertiesIrisShape != nil {
		body.SetIrisPropertiesIrisShape(*options.IrisPropertiesIrisShape)
	}
	if options.RepeatEdge != nil {
		body.SetRepeatEdge(*options.RepeatEdge)
	}
	if options.UseLinear != nil {
		body.SetUseLinear(*options.UseLinear)
	}
	return c.api().CreateCameraLensBlur(ctx).CreateCameraLensBlurRequest(*body).Execute()
}

// CreateCameraShakeDeblur: Create a configured `Camera-Shake Deblur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Camera-Shake Deblur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateCameraShakeDeblur(ctx context.Context, options osbClient.CreateCameraShakeDeblurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCameraShakeDeblurRequest()
	if options.BlurDuration != nil {
		body.SetBlurDuration(*options.BlurDuration)
	}
	if options.DeblurMethod != nil {
		body.SetDeblurMethod(*options.DeblurMethod)
	}
	if options.PatchSize != nil {
		body.SetPatchSize(*options.PatchSize)
	}
	if options.SearchRange != nil {
		body.SetSearchRange(*options.SearchRange)
	}
	if options.ShakeSensitivity != nil {
		body.SetShakeSensitivity(*options.ShakeSensitivity)
	}
	if options.ShowBlurryFrames != nil {
		body.SetShowBlurryFrames(*options.ShowBlurryFrames)
	}
	if options.Strength != nil {
		body.SetStrength(*options.Strength)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	return c.api().CreateCameraShakeDeblur(ctx).CreateCameraShakeDeblurRequest(*body).Execute()
}

// CreateChannelBlur: Create a configured `Channel Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Channel Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateChannelBlur(ctx context.Context, options osbClient.CreateChannelBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateChannelBlurRequest()
	if options.AlphaBlurriness != nil {
		body.SetAlphaBlurriness(*options.AlphaBlurriness)
	}
	if options.BlueBlurriness != nil {
		body.SetBlueBlurriness(*options.BlueBlurriness)
	}
	if options.Dimensions != nil {
		body.SetDimensions(*options.Dimensions)
	}
	if options.GreenBlurriness != nil {
		body.SetGreenBlurriness(*options.GreenBlurriness)
	}
	if options.RedBlurriness != nil {
		body.SetRedBlurriness(*options.RedBlurriness)
	}
	if options.RepeatEdge != nil {
		body.SetRepeatEdge(*options.RepeatEdge)
	}
	return c.api().CreateChannelBlur(ctx).CreateChannelBlurRequest(*body).Execute()
}

// CreateCompoundBlur: Create a configured `Compound Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Compound Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateCompoundBlur(ctx context.Context, options osbClient.CreateCompoundBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCompoundBlurRequest()
	if options.BlurLayer != nil {
		body.SetBlurLayer(*options.BlurLayer)
	}
	if options.InvertBlur != nil {
		body.SetInvertBlur(*options.InvertBlur)
	}
	if options.MaximumBlur != nil {
		body.SetMaximumBlur(*options.MaximumBlur)
	}
	if options.StretchMapToFit != nil {
		body.SetStretchMapToFit(*options.StretchMapToFit)
	}
	return c.api().CreateCompoundBlur(ctx).CreateCompoundBlurRequest(*body).Execute()
}

// CreateCrossBlur: Create a configured `Cross Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Cross Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateCrossBlur(ctx context.Context, options osbClient.CreateCrossBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCrossBlurRequest()
	if options.RadiusX != nil {
		body.SetRadiusX(*options.RadiusX)
	}
	if options.RadiusY != nil {
		body.SetRadiusY(*options.RadiusY)
	}
	if options.RepeatEdge != nil {
		body.SetRepeatEdge(*options.RepeatEdge)
	}
	if options.TransferMode != nil {
		body.SetTransferMode(*options.TransferMode)
	}
	return c.api().CreateCrossBlur(ctx).CreateCrossBlurRequest(*body).Execute()
}

// CreateDirectionalBlur: Create a configured `Directional Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Directional Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateDirectionalBlur(ctx context.Context, options osbClient.CreateDirectionalBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDirectionalBlurRequest()
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Length != nil {
		body.SetLength(*options.Length)
	}
	return c.api().CreateDirectionalBlur(ctx).CreateDirectionalBlurRequest(*body).Execute()
}

// CreateFastBoxBlur: Create a configured `Fast Box Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Fast Box Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateFastBoxBlur(ctx context.Context, options osbClient.CreateFastBoxBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFastBoxBlurRequest()
	if options.Dimensions != nil {
		body.SetDimensions(*options.Dimensions)
	}
	if options.Iterations != nil {
		body.SetIterations(*options.Iterations)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.RepeatEdge != nil {
		body.SetRepeatEdge(*options.RepeatEdge)
	}
	return c.api().CreateFastBoxBlur(ctx).CreateFastBoxBlurRequest(*body).Execute()
}

// CreateFastRadialBlur: Create a configured `Fast Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Fast Radial Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateFastRadialBlur(ctx context.Context, options osbClient.CreateFastRadialBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFastRadialBlurRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Zoom != nil {
		body.SetZoom(*options.Zoom)
	}
	return c.api().CreateFastRadialBlur(ctx).CreateFastRadialBlurRequest(*body).Execute()
}

// CreateGaussianBlur: Create a configured `Gaussian Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Gaussian Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateGaussianBlur(ctx context.Context, options osbClient.CreateGaussianBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGaussianBlurRequest()
	if options.Blurriness != nil {
		body.SetBlurriness(*options.Blurriness)
	}
	if options.Dimensions != nil {
		body.SetDimensions(*options.Dimensions)
	}
	if options.RepeatEdge != nil {
		body.SetRepeatEdge(*options.RepeatEdge)
	}
	return c.api().CreateGaussianBlur(ctx).CreateGaussianBlurRequest(*body).Execute()
}

// CreateRadialBlur: Create a configured `Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Radial Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateRadialBlur(ctx context.Context, options osbClient.CreateRadialBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRadialBlurRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Antialiasing != nil {
		body.SetAntialiasing(*options.Antialiasing)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.Type != nil {
		body.SetType(*options.Type)
	}
	return c.api().CreateRadialBlur(ctx).CreateRadialBlurRequest(*body).Execute()
}

// CreateSharpen: Create a configured `Sharpen` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Sharpen` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateSharpen(ctx context.Context, options osbClient.CreateSharpenOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSharpenRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	return c.api().CreateSharpen(ctx).CreateSharpenRequest(*body).Execute()
}

// CreateSmartBlur: Create a configured `Smart Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Smart Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateSmartBlur(ctx context.Context, options osbClient.CreateSmartBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSmartBlurRequest()
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	return c.api().CreateSmartBlur(ctx).CreateSmartBlurRequest(*body).Execute()
}

// CreateUnsharpMask: Create a configured `Unsharp Mask` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Unsharp Mask` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateUnsharpMask(ctx context.Context, options osbClient.CreateUnsharpMaskOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateUnsharpMaskRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	return c.api().CreateUnsharpMask(ctx).CreateUnsharpMaskRequest(*body).Execute()
}

// CreateVariableRadialBlur: Create a configured `Variable Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Variable Radial Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateVariableRadialBlur(ctx context.Context, options osbClient.CreateVariableRadialBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVariableRadialBlurRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Quality != nil {
		body.SetQuality(*options.Quality)
	}
	if options.Type != nil {
		body.SetType(*options.Type)
	}
	return c.api().CreateVariableRadialBlur(ctx).CreateVariableRadialBlurRequest(*body).Execute()
}

// CreateVectorBlur: Create a configured `Vector Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Vector Blur` Blur & Sharpen effect.
//
// returns: The configured effect model
func (c blurSharpenEffectsBase) CreateVectorBlur(ctx context.Context, options osbClient.CreateVectorBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVectorBlurRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.AngleOffset != nil {
		body.SetAngleOffset(*options.AngleOffset)
	}
	if options.MapSoftness != nil {
		body.SetMapSoftness(*options.MapSoftness)
	}
	if options.Property != nil {
		body.SetProperty(*options.Property)
	}
	if options.RidgeSmoothness != nil {
		body.SetRidgeSmoothness(*options.RidgeSmoothness)
	}
	if options.Type != nil {
		body.SetType(*options.Type)
	}
	if options.VectorMap != nil {
		body.SetVectorMap(*options.VectorMap)
	}
	return c.api().CreateVectorBlur(ctx).CreateVectorBlurRequest(*body).Execute()
}
