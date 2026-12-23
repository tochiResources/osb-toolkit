package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// expressionControlsEffectsBase is the stateless generated base client for ExpressionControlsEffects.
type expressionControlsEffectsBase struct{}

// api returns the generated ExpressionControlsEffects service bound to the shared stateless native bridge.
func (c expressionControlsEffectsBase) api() *osb.ExpressionControlsEffectsService {
	return osb.StatelessAPI().ExpressionControlsEffectsAPI
}

// Create3DPointControl: Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `3D Point Control` Expression Controls effect.
//
// returns: The configured effect model
func (c expressionControlsEffectsBase) Create3DPointControl(ctx context.Context, options osbClient.Create3DPointControlOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreate3DPointControlRequest()
	if options.Point != nil {
		body.SetPoint(*options.Point)
	}
	return c.api().Create3DPointControl(ctx).Create3DPointControlRequest(*body).Execute()
}

// CreateAngleControl: Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Angle Control` Expression Controls effect.
//
// returns: The configured effect model
func (c expressionControlsEffectsBase) CreateAngleControl(ctx context.Context, options osbClient.CreateAngleControlOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateAngleControlRequest()
	if options.Angle != nil {
		body.SetAngle(*options.Angle)
	}
	return c.api().CreateAngleControl(ctx).CreateAngleControlRequest(*body).Execute()
}

// CreateCheckboxControl: Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Checkbox Control` Expression Controls effect.
//
// returns: The configured effect model
func (c expressionControlsEffectsBase) CreateCheckboxControl(ctx context.Context, options osbClient.CreateCheckboxControlOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCheckboxControlRequest()
	if options.Checkbox != nil {
		body.SetCheckbox(*options.Checkbox)
	}
	return c.api().CreateCheckboxControl(ctx).CreateCheckboxControlRequest(*body).Execute()
}

// CreateColorControl: Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Control` Expression Controls effect.
//
// returns: The configured effect model
func (c expressionControlsEffectsBase) CreateColorControl(ctx context.Context, options osbClient.CreateColorControlOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorControlRequest()
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	return c.api().CreateColorControl(ctx).CreateColorControlRequest(*body).Execute()
}

// CreateDropdownMenuControl: Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Dropdown Menu Control` Expression Controls effect.
//
// returns: The configured effect model
func (c expressionControlsEffectsBase) CreateDropdownMenuControl(ctx context.Context, options osbClient.CreateDropdownMenuControlOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDropdownMenuControlRequest()
	if options.Menu != nil {
		body.SetMenu(*options.Menu)
	}
	return c.api().CreateDropdownMenuControl(ctx).CreateDropdownMenuControlRequest(*body).Execute()
}

// CreateLayerControl: Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Layer Control` Expression Controls effect.
//
// returns: The configured effect model
func (c expressionControlsEffectsBase) CreateLayerControl(ctx context.Context, options osbClient.CreateLayerControlOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLayerControlRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	return c.api().CreateLayerControl(ctx).CreateLayerControlRequest(*body).Execute()
}

// CreatePointControl: Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Point Control` Expression Controls effect.
//
// returns: The configured effect model
func (c expressionControlsEffectsBase) CreatePointControl(ctx context.Context, options osbClient.CreatePointControlOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePointControlRequest()
	if options.Point != nil {
		body.SetPoint(*options.Point)
	}
	return c.api().CreatePointControl(ctx).CreatePointControlRequest(*body).Execute()
}

// CreateSliderControl: Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Slider Control` Expression Controls effect.
//
// returns: The configured effect model
func (c expressionControlsEffectsBase) CreateSliderControl(ctx context.Context, options osbClient.CreateSliderControlOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSliderControlRequest()
	if options.Slider != nil {
		body.SetSlider(*options.Slider)
	}
	return c.api().CreateSliderControl(ctx).CreateSliderControlRequest(*body).Execute()
}

// CreateStereo3DControls: Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Stereo 3D Controls` Expression Controls effect.
//
// returns: The configured effect model
func (c expressionControlsEffectsBase) CreateStereo3DControls(ctx context.Context, options osbClient.CreateStereo3DControlsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateStereo3DControlsRequest()
	if options.Configuration != nil {
		body.SetConfiguration(*options.Configuration)
	}
	if options.Convergence != nil {
		body.SetConvergence(*options.Convergence)
	}
	if options.ConvergenceOf != nil {
		body.SetConvergenceOf(*options.ConvergenceOf)
	}
	if options.SceneDepth != nil {
		body.SetSceneDepth(*options.SceneDepth)
	}
	if options.ZOffset != nil {
		body.SetZOffset(*options.ZOffset)
	}
	return c.api().CreateStereo3DControls(ctx).CreateStereo3DControlsRequest(*body).Execute()
}
