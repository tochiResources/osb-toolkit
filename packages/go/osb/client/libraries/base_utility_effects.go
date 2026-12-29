package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// utilityEffectsBase is the stateless generated base client for UtilityEffects.
type utilityEffectsBase struct{}

// api returns the generated UtilityEffects service bound to the shared stateless native bridge.
func (c utilityEffectsBase) api() *osb.UtilityEffectsService {
	return osb.StatelessAPI().UtilityEffectsAPI
}

// CreateApplyColorLUT: Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Apply Color LUT` Utility effect.
//
// returns: The configured effect model
func (c utilityEffectsBase) CreateApplyColorLUT(ctx context.Context, options osbClient.CreateApplyColorLUTOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateApplyColorLUTRequest()
	if options.Lut != nil {
		body.SetLut(*options.Lut)
	}
	return c.api().CreateApplyColorLUT(ctx).CreateApplyColorLUTRequest(*body).Execute()
}

// CreateCineonConverter: Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Cineon Converter` Utility effect.
//
// returns: The configured effect model
func (c utilityEffectsBase) CreateCineonConverter(ctx context.Context, options osbClient.CreateCineonConverterOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCineonConverterRequest()
	if options.ConversionType != nil {
		body.SetConversionType(*options.ConversionType)
	}
	if options.Gamma != nil {
		body.SetGamma(*options.Gamma)
	}
	if options.HighlightRolloff != nil {
		body.SetHighlightRolloff(*options.HighlightRolloff)
	}
	if options.InternalBlackPoint != nil {
		body.SetInternalBlackPoint(*options.InternalBlackPoint)
	}
	if options.InternalWhitePoint != nil {
		body.SetInternalWhitePoint(*options.InternalWhitePoint)
	}
	if options.TenBitBlackPoint != nil {
		body.SetTenBitBlackPoint(*options.TenBitBlackPoint)
	}
	if options.TenBitWhitePoint != nil {
		body.SetTenBitWhitePoint(*options.TenBitWhitePoint)
	}
	return c.api().CreateCineonConverter(ctx).CreateCineonConverterRequest(*body).Execute()
}

// CreateColorProfileConverter: Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Profile Converter` Utility effect.
//
// returns: The configured effect model
func (c utilityEffectsBase) CreateColorProfileConverter(ctx context.Context, options osbClient.CreateColorProfileConverterOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorProfileConverterRequest()
	if options.InputProfile != nil {
		body.SetInputProfile(*options.InputProfile)
	}
	if options.Intent != nil {
		body.SetIntent(*options.Intent)
	}
	if options.LinearizeInputProfile != nil {
		body.SetLinearizeInputProfile(*options.LinearizeInputProfile)
	}
	if options.LinearizeOutputProfile != nil {
		body.SetLinearizeOutputProfile(*options.LinearizeOutputProfile)
	}
	if options.OutputProfile != nil {
		body.SetOutputProfile(*options.OutputProfile)
	}
	if options.SceneRefCompensation != nil {
		body.SetSceneRefCompensation(*options.SceneRefCompensation)
	}
	if options.UseBlackPointCompensation != nil {
		body.SetUseBlackPointCompensation(*options.UseBlackPointCompensation)
	}
	return c.api().CreateColorProfileConverter(ctx).CreateColorProfileConverterRequest(*body).Execute()
}

// CreateFaceMeasurements: Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Face Measurements` Utility effect.
//
// returns: The configured effect model
func (c utilityEffectsBase) CreateFaceMeasurements(ctx context.Context, options osbClient.CreateFaceMeasurementsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFaceMeasurementsRequest()
	if options.HeadOrientationX != nil {
		body.SetHeadOrientationX(*options.HeadOrientationX)
	}
	if options.HeadOrientationY != nil {
		body.SetHeadOrientationY(*options.HeadOrientationY)
	}
	if options.HeadOrientationZ != nil {
		body.SetHeadOrientationZ(*options.HeadOrientationZ)
	}
	if options.HeadPositionX != nil {
		body.SetHeadPositionX(*options.HeadPositionX)
	}
	if options.HeadPositionY != nil {
		body.SetHeadPositionY(*options.HeadPositionY)
	}
	if options.HeadScale != nil {
		body.SetHeadScale(*options.HeadScale)
	}
	if options.LeftEyeOpenness != nil {
		body.SetLeftEyeOpenness(*options.LeftEyeOpenness)
	}
	if options.LeftEyebrowRaise != nil {
		body.SetLeftEyebrowRaise(*options.LeftEyebrowRaise)
	}
	if options.MouthOffsetX != nil {
		body.SetMouthOffsetX(*options.MouthOffsetX)
	}
	if options.MouthOffsetY != nil {
		body.SetMouthOffsetY(*options.MouthOffsetY)
	}
	if options.MouthOpenness != nil {
		body.SetMouthOpenness(*options.MouthOpenness)
	}
	if options.MouthWidth != nil {
		body.SetMouthWidth(*options.MouthWidth)
	}
	if options.RightEyeOpenness != nil {
		body.SetRightEyeOpenness(*options.RightEyeOpenness)
	}
	if options.RightEyebrowRaise != nil {
		body.SetRightEyebrowRaise(*options.RightEyebrowRaise)
	}
	return c.api().CreateFaceMeasurements(ctx).CreateFaceMeasurementsRequest(*body).Execute()
}

// CreateFaceTrackPoints: Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Face Track Points` Utility effect.
//
// returns: The configured effect model
func (c utilityEffectsBase) CreateFaceTrackPoints(ctx context.Context, options osbClient.CreateFaceTrackPointsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFaceTrackPointsRequest()
	if options.Chin != nil {
		body.SetChin(*options.Chin)
	}
	if options.LeftEyeBottom != nil {
		body.SetLeftEyeBottom(*options.LeftEyeBottom)
	}
	if options.LeftEyeInner != nil {
		body.SetLeftEyeInner(*options.LeftEyeInner)
	}
	if options.LeftEyeOuter != nil {
		body.SetLeftEyeOuter(*options.LeftEyeOuter)
	}
	if options.LeftEyeTop != nil {
		body.SetLeftEyeTop(*options.LeftEyeTop)
	}
	if options.LeftEyebrowInner != nil {
		body.SetLeftEyebrowInner(*options.LeftEyebrowInner)
	}
	if options.LeftEyebrowMiddle != nil {
		body.SetLeftEyebrowMiddle(*options.LeftEyebrowMiddle)
	}
	if options.LeftEyebrowOuter != nil {
		body.SetLeftEyebrowOuter(*options.LeftEyebrowOuter)
	}
	if options.LeftJaw != nil {
		body.SetLeftJaw(*options.LeftJaw)
	}
	if options.LeftNostril != nil {
		body.SetLeftNostril(*options.LeftNostril)
	}
	if options.LeftPupil != nil {
		body.SetLeftPupil(*options.LeftPupil)
	}
	if options.MouthBottom != nil {
		body.SetMouthBottom(*options.MouthBottom)
	}
	if options.MouthLeft != nil {
		body.SetMouthLeft(*options.MouthLeft)
	}
	if options.MouthRight != nil {
		body.SetMouthRight(*options.MouthRight)
	}
	if options.MouthTop != nil {
		body.SetMouthTop(*options.MouthTop)
	}
	if options.NoseTip != nil {
		body.SetNoseTip(*options.NoseTip)
	}
	if options.RightEyeBottom != nil {
		body.SetRightEyeBottom(*options.RightEyeBottom)
	}
	if options.RightEyeInner != nil {
		body.SetRightEyeInner(*options.RightEyeInner)
	}
	if options.RightEyeOuter != nil {
		body.SetRightEyeOuter(*options.RightEyeOuter)
	}
	if options.RightEyeTop != nil {
		body.SetRightEyeTop(*options.RightEyeTop)
	}
	if options.RightEyebrowInner != nil {
		body.SetRightEyebrowInner(*options.RightEyebrowInner)
	}
	if options.RightEyebrowMiddle != nil {
		body.SetRightEyebrowMiddle(*options.RightEyebrowMiddle)
	}
	if options.RightEyebrowOuter != nil {
		body.SetRightEyebrowOuter(*options.RightEyebrowOuter)
	}
	if options.RightJaw != nil {
		body.SetRightJaw(*options.RightJaw)
	}
	if options.RightNostril != nil {
		body.SetRightNostril(*options.RightNostril)
	}
	if options.RightPupil != nil {
		body.SetRightPupil(*options.RightPupil)
	}
	return c.api().CreateFaceTrackPoints(ctx).CreateFaceTrackPointsRequest(*body).Execute()
}

// CreateGrowBounds: Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Grow Bounds` Utility effect.
//
// returns: The configured effect model
func (c utilityEffectsBase) CreateGrowBounds(ctx context.Context, options osbClient.CreateGrowBoundsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGrowBoundsRequest()
	if options.Pixels != nil {
		body.SetPixels(*options.Pixels)
	}
	return c.api().CreateGrowBounds(ctx).CreateGrowBoundsRequest(*body).Execute()
}

// CreateHDRCompander: Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `HDR Compander` Utility effect.
//
// returns: The configured effect model
func (c utilityEffectsBase) CreateHDRCompander(ctx context.Context, options osbClient.CreateHDRCompanderOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateHDRCompanderRequest()
	if options.Gain != nil {
		body.SetGain(*options.Gain)
	}
	if options.Gamma != nil {
		body.SetGamma(*options.Gamma)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	return c.api().CreateHDRCompander(ctx).CreateHDRCompanderRequest(*body).Execute()
}

// CreateHDRHighlightCompression: Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `HDR Highlight Compression` Utility effect.
//
// returns: The configured effect model
func (c utilityEffectsBase) CreateHDRHighlightCompression(ctx context.Context, options osbClient.CreateHDRHighlightCompressionOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateHDRHighlightCompressionRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	return c.api().CreateHDRHighlightCompression(ctx).CreateHDRHighlightCompressionRequest(*body).Execute()
}

// CreateOutOfRangeDisplay: Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Out-of-Range Display` Utility effect.
//
// returns: The configured effect model
func (c utilityEffectsBase) CreateOutOfRangeDisplay(ctx context.Context, options osbClient.CreateOutOfRangeDisplayOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateOutOfRangeDisplayRequest()
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.HighlightColor != nil {
		body.SetHighlightColor(*options.HighlightColor)
	}
	return c.api().CreateOutOfRangeDisplay(ctx).CreateOutOfRangeDisplayRequest(*body).Execute()
}
