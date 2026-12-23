package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// threeDChannelEffectsBase is the stateless generated base client for ThreeDChannelEffects.
type threeDChannelEffectsBase struct{}

// api returns the generated ThreeDChannelEffects service bound to the shared stateless native bridge.
func (c threeDChannelEffectsBase) api() *osb.ThreeDChannelEffectsService {
	return osb.StatelessAPI().ThreeDChannelEffectsAPI
}

// Create3DChannelExtract: Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `3D Channel Extract` 3D Channel effect.
//
// returns: The configured effect model
func (c threeDChannelEffectsBase) Create3DChannelExtract(ctx context.Context, options osbClient.Create3DChannelExtractOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreate3DChannelExtractRequest()
	if options.Antialias != nil {
		body.SetAntialias(*options.Antialias)
	}
	if options.BlackPoint != nil {
		body.SetBlackPoint(*options.BlackPoint)
	}
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.ClampOutput != nil {
		body.SetClampOutput(*options.ClampOutput)
	}
	if options.InvertDepthMap != nil {
		body.SetInvertDepthMap(*options.InvertDepthMap)
	}
	if options.WhitePoint != nil {
		body.SetWhitePoint(*options.WhitePoint)
	}
	return c.api().Create3DChannelExtract(ctx).Create3DChannelExtractRequest(*body).Execute()
}

// Create3DLayerInstance: Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `3D Layer Instance` 3D Channel effect.
//
// returns: The configured effect model
func (c threeDChannelEffectsBase) Create3DLayerInstance(ctx context.Context, options osbClient.Create3DLayerInstanceOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreate3DLayerInstanceRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	return c.api().Create3DLayerInstance(ctx).Create3DLayerInstanceRequest(*body).Execute()
}

// CreateCryptomatte: Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Cryptomatte` 3D Channel effect.
//
// returns: The configured effect model
func (c threeDChannelEffectsBase) CreateCryptomatte(ctx context.Context, options osbClient.CreateCryptomatteOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCryptomatteRequest()
	if options.Display != nil {
		body.SetDisplay(*options.Display)
	}
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.LayerName != nil {
		body.SetLayerName(*options.LayerName)
	}
	if options.MatteOnly != nil {
		body.SetMatteOnly(*options.MatteOnly)
	}
	if options.Selection != nil {
		body.SetSelection(*options.Selection)
	}
	return c.api().CreateCryptomatte(ctx).CreateCryptomatteRequest(*body).Execute()
}

// CreateDepthMatte: Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Depth Matte` 3D Channel effect.
//
// returns: The configured effect model
func (c threeDChannelEffectsBase) CreateDepthMatte(ctx context.Context, options osbClient.CreateDepthMatteOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDepthMatteRequest()
	if options.Depth != nil {
		body.SetDepth(*options.Depth)
	}
	if options.Feather != nil {
		body.SetFeather(*options.Feather)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	return c.api().CreateDepthMatte(ctx).CreateDepthMatteRequest(*body).Execute()
}

// CreateDepthOfField: Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Depth of Field` 3D Channel effect.
//
// returns: The configured effect model
func (c threeDChannelEffectsBase) CreateDepthOfField(ctx context.Context, options osbClient.CreateDepthOfFieldOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDepthOfFieldRequest()
	if options.FocalBias != nil {
		body.SetFocalBias(*options.FocalBias)
	}
	if options.FocalPlane != nil {
		body.SetFocalPlane(*options.FocalPlane)
	}
	if options.FocalPlaneThickness != nil {
		body.SetFocalPlaneThickness(*options.FocalPlaneThickness)
	}
	if options.MaximumRadius != nil {
		body.SetMaximumRadius(*options.MaximumRadius)
	}
	return c.api().CreateDepthOfField(ctx).CreateDepthOfFieldRequest(*body).Execute()
}

// CreateEXtractoR: Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `EXtractoR` 3D Channel effect.
//
// returns: The configured effect model
func (c threeDChannelEffectsBase) CreateEXtractoR(ctx context.Context, options osbClient.CreateEXtractoROptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateEXtractoRRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.BlackPoint != nil {
		body.SetBlackPoint(*options.BlackPoint)
	}
	if options.Blue != nil {
		body.SetBlue(*options.Blue)
	}
	if options.Clip != nil {
		body.SetClip(*options.Clip)
	}
	if options.Green != nil {
		body.SetGreen(*options.Green)
	}
	if options.Red != nil {
		body.SetRed(*options.Red)
	}
	if options.UnMult != nil {
		body.SetUnMult(*options.UnMult)
	}
	if options.WhitePoint != nil {
		body.SetWhitePoint(*options.WhitePoint)
	}
	return c.api().CreateEXtractoR(ctx).CreateEXtractoRRequest(*body).Execute()
}

// CreateFog3D: Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Fog 3D` 3D Channel effect.
//
// returns: The configured effect model
func (c threeDChannelEffectsBase) CreateFog3D(ctx context.Context, options osbClient.CreateFog3DOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFog3DRequest()
	if options.FogColor != nil {
		body.SetFogColor(*options.FogColor)
	}
	if options.FogEndDepth != nil {
		body.SetFogEndDepth(*options.FogEndDepth)
	}
	if options.FogOpacity != nil {
		body.SetFogOpacity(*options.FogOpacity)
	}
	if options.FogStartDepth != nil {
		body.SetFogStartDepth(*options.FogStartDepth)
	}
	if options.FoggyBackground != nil {
		body.SetFoggyBackground(*options.FoggyBackground)
	}
	if options.GradientLayer != nil {
		body.SetGradientLayer(*options.GradientLayer)
	}
	if options.LayerContribution != nil {
		body.SetLayerContribution(*options.LayerContribution)
	}
	if options.ScatteringDensity != nil {
		body.SetScatteringDensity(*options.ScatteringDensity)
	}
	return c.api().CreateFog3D(ctx).CreateFog3DRequest(*body).Execute()
}

// CreateIDMatte: Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `ID Matte` 3D Channel effect.
//
// returns: The configured effect model
func (c threeDChannelEffectsBase) CreateIDMatte(ctx context.Context, options osbClient.CreateIDMatteOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateIDMatteRequest()
	if options.AuxChannel != nil {
		body.SetAuxChannel(*options.AuxChannel)
	}
	if options.Feather != nil {
		body.SetFeather(*options.Feather)
	}
	if options.IdSelection != nil {
		body.SetIdSelection(*options.IdSelection)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.UseCoverage != nil {
		body.SetUseCoverage(*options.UseCoverage)
	}
	return c.api().CreateIDMatte(ctx).CreateIDMatteRequest(*body).Execute()
}

// CreateIDentifier: Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `IDentifier` 3D Channel effect.
//
// returns: The configured effect model
func (c threeDChannelEffectsBase) CreateIDentifier(ctx context.Context, options osbClient.CreateIDentifierOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateIDentifierRequest()
	if options.ChannelType != nil {
		body.SetChannelType(*options.ChannelType)
	}
	if options.Display != nil {
		body.SetDisplay(*options.Display)
	}
	if options.Id != nil {
		body.SetId(*options.Id)
	}
	return c.api().CreateIDentifier(ctx).CreateIDentifierRequest(*body).Execute()
}
