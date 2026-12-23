package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// timeEffectsBase is the stateless generated base client for TimeEffects.
type timeEffectsBase struct{}

// api returns the generated TimeEffects service bound to the shared stateless native bridge.
func (c timeEffectsBase) api() *osb.TimeEffectsService {
	return osb.StatelessAPI().TimeEffectsAPI
}

// CreateEcho: Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Echo` Time effect.
//
// returns: The configured effect model
func (c timeEffectsBase) CreateEcho(ctx context.Context, options osbClient.CreateEchoOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateEchoRequest()
	if options.Decay != nil {
		body.SetDecay(*options.Decay)
	}
	if options.EchoOperator != nil {
		body.SetEchoOperator(*options.EchoOperator)
	}
	if options.EchoTime != nil {
		body.SetEchoTime(*options.EchoTime)
	}
	if options.NumberOfEchoes != nil {
		body.SetNumberOfEchoes(*options.NumberOfEchoes)
	}
	if options.StartingIntensity != nil {
		body.SetStartingIntensity(*options.StartingIntensity)
	}
	return c.api().CreateEcho(ctx).CreateEchoRequest(*body).Execute()
}

// CreatePixelMotionBlur: Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Pixel Motion Blur` Time effect.
//
// returns: The configured effect model
func (c timeEffectsBase) CreatePixelMotionBlur(ctx context.Context, options osbClient.CreatePixelMotionBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePixelMotionBlurRequest()
	if options.ShutterAngle != nil {
		body.SetShutterAngle(*options.ShutterAngle)
	}
	if options.ShutterControl != nil {
		body.SetShutterControl(*options.ShutterControl)
	}
	if options.ShutterSamples != nil {
		body.SetShutterSamples(*options.ShutterSamples)
	}
	if options.VectorDetail != nil {
		body.SetVectorDetail(*options.VectorDetail)
	}
	return c.api().CreatePixelMotionBlur(ctx).CreatePixelMotionBlurRequest(*body).Execute()
}

// CreatePosterizeTime: Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Posterize Time` Time effect.
//
// returns: The configured effect model
func (c timeEffectsBase) CreatePosterizeTime(ctx context.Context, options osbClient.CreatePosterizeTimeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePosterizeTimeRequest()
	if options.FrameRate != nil {
		body.SetFrameRate(*options.FrameRate)
	}
	return c.api().CreatePosterizeTime(ctx).CreatePosterizeTimeRequest(*body).Execute()
}

// CreateTemporalBlend: Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Temporal Blend` Time effect.
//
// returns: The configured effect model
func (c timeEffectsBase) CreateTemporalBlend(ctx context.Context, options osbClient.CreateTemporalBlendOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTemporalBlendRequest()
	if options.BackwardSteps != nil {
		body.SetBackwardSteps(*options.BackwardSteps)
	}
	if options.ForwardSteps != nil {
		body.SetForwardSteps(*options.ForwardSteps)
	}
	if options.NativeMotionBlur != nil {
		body.SetNativeMotionBlur(*options.NativeMotionBlur)
	}
	return c.api().CreateTemporalBlend(ctx).CreateTemporalBlendRequest(*body).Execute()
}

// CreateTemporalMotionBlur: Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Temporal Motion Blur` Time effect.
//
// returns: The configured effect model
func (c timeEffectsBase) CreateTemporalMotionBlur(ctx context.Context, options osbClient.CreateTemporalMotionBlurOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTemporalMotionBlurRequest()
	if options.MotionBlurLevels != nil {
		body.SetMotionBlurLevels(*options.MotionBlurLevels)
	}
	if options.NativeMotionBlur != nil {
		body.SetNativeMotionBlur(*options.NativeMotionBlur)
	}
	if options.OverrideShutterAngle != nil {
		body.SetOverrideShutterAngle(*options.OverrideShutterAngle)
	}
	if options.ShutterAngle != nil {
		body.SetShutterAngle(*options.ShutterAngle)
	}
	if options.ShutterPhase != nil {
		body.SetShutterPhase(*options.ShutterPhase)
	}
	return c.api().CreateTemporalMotionBlur(ctx).CreateTemporalMotionBlurRequest(*body).Execute()
}

// CreateTimeDifference: Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Time Difference` Time effect.
//
// returns: The configured effect model
func (c timeEffectsBase) CreateTimeDifference(ctx context.Context, options osbClient.CreateTimeDifferenceOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTimeDifferenceRequest()
	if options.AbsoluteDifference != nil {
		body.SetAbsoluteDifference(*options.AbsoluteDifference)
	}
	if options.AlphaChannel != nil {
		body.SetAlphaChannel(*options.AlphaChannel)
	}
	if options.Contrast != nil {
		body.SetContrast(*options.Contrast)
	}
	if options.TargetLayer != nil {
		body.SetTargetLayer(*options.TargetLayer)
	}
	if options.TimeOffset != nil {
		body.SetTimeOffset(*options.TimeOffset)
	}
	return c.api().CreateTimeDifference(ctx).CreateTimeDifferenceRequest(*body).Execute()
}

// CreateTimeDisplacement: Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Time Displacement` Time effect.
//
// returns: The configured effect model
func (c timeEffectsBase) CreateTimeDisplacement(ctx context.Context, options osbClient.CreateTimeDisplacementOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTimeDisplacementRequest()
	if options.DisplacementMapLayer != nil {
		body.SetDisplacementMapLayer(*options.DisplacementMapLayer)
	}
	if options.MaxDisplacementTime != nil {
		body.SetMaxDisplacementTime(*options.MaxDisplacementTime)
	}
	if options.StretchMap != nil {
		body.SetStretchMap(*options.StretchMap)
	}
	if options.TimeResolution != nil {
		body.SetTimeResolution(*options.TimeResolution)
	}
	return c.api().CreateTimeDisplacement(ctx).CreateTimeDisplacementRequest(*body).Execute()
}

// CreateTimewarp: Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Timewarp` Time effect.
//
// returns: The configured effect model
func (c timeEffectsBase) CreateTimewarp(ctx context.Context, options osbClient.CreateTimewarpOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTimewarpRequest()
	if options.AdjustTimeBy != nil {
		body.SetAdjustTimeBy(*options.AdjustTimeBy)
	}
	if options.MatteChannel != nil {
		body.SetMatteChannel(*options.MatteChannel)
	}
	if options.MatteLayer != nil {
		body.SetMatteLayer(*options.MatteLayer)
	}
	if options.Method != nil {
		body.SetMethod(*options.Method)
	}
	if options.MotionBlurEnableMotionBlur != nil {
		body.SetMotionBlurEnableMotionBlur(*options.MotionBlurEnableMotionBlur)
	}
	if options.MotionBlurShutterAngle != nil {
		body.SetMotionBlurShutterAngle(*options.MotionBlurShutterAngle)
	}
	if options.MotionBlurShutterControl != nil {
		body.SetMotionBlurShutterControl(*options.MotionBlurShutterControl)
	}
	if options.MotionBlurShutterSamples != nil {
		body.SetMotionBlurShutterSamples(*options.MotionBlurShutterSamples)
	}
	if options.Show != nil {
		body.SetShow(*options.Show)
	}
	if options.SourceCropsBottomCrop != nil {
		body.SetSourceCropsBottomCrop(*options.SourceCropsBottomCrop)
	}
	if options.SourceCropsLeftCrop != nil {
		body.SetSourceCropsLeftCrop(*options.SourceCropsLeftCrop)
	}
	if options.SourceCropsRightCrop != nil {
		body.SetSourceCropsRightCrop(*options.SourceCropsRightCrop)
	}
	if options.SourceCropsTopCrop != nil {
		body.SetSourceCropsTopCrop(*options.SourceCropsTopCrop)
	}
	if options.SourceFrame != nil {
		body.SetSourceFrame(*options.SourceFrame)
	}
	if options.Speed != nil {
		body.SetSpeed(*options.Speed)
	}
	if options.TuningBlockSize != nil {
		body.SetTuningBlockSize(*options.TuningBlockSize)
	}
	if options.TuningBuildFromOneImage != nil {
		body.SetTuningBuildFromOneImage(*options.TuningBuildFromOneImage)
	}
	if options.TuningCorrectLuminanceChanges != nil {
		body.SetTuningCorrectLuminanceChanges(*options.TuningCorrectLuminanceChanges)
	}
	if options.TuningErrorThreshold != nil {
		body.SetTuningErrorThreshold(*options.TuningErrorThreshold)
	}
	if options.TuningFiltering != nil {
		body.SetTuningFiltering(*options.TuningFiltering)
	}
	if options.TuningSmoothingGlobalSmoothness != nil {
		body.SetTuningSmoothingGlobalSmoothness(*options.TuningSmoothingGlobalSmoothness)
	}
	if options.TuningSmoothingLocalSmoothness != nil {
		body.SetTuningSmoothingLocalSmoothness(*options.TuningSmoothingLocalSmoothness)
	}
	if options.TuningSmoothingSmoothingIterations != nil {
		body.SetTuningSmoothingSmoothingIterations(*options.TuningSmoothingSmoothingIterations)
	}
	if options.TuningVectorDetail != nil {
		body.SetTuningVectorDetail(*options.TuningVectorDetail)
	}
	if options.TuningWeightingBlueWeighting != nil {
		body.SetTuningWeightingBlueWeighting(*options.TuningWeightingBlueWeighting)
	}
	if options.TuningWeightingGreenWeighting != nil {
		body.SetTuningWeightingGreenWeighting(*options.TuningWeightingGreenWeighting)
	}
	if options.TuningWeightingRedWeighting != nil {
		body.SetTuningWeightingRedWeighting(*options.TuningWeightingRedWeighting)
	}
	if options.WarpLayer != nil {
		body.SetWarpLayer(*options.WarpLayer)
	}
	return c.api().CreateTimewarp(ctx).CreateTimewarpRequest(*body).Execute()
}
