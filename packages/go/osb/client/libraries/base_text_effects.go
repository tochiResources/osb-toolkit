package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// textEffectsBase is the stateless generated base client for TextEffects.
type textEffectsBase struct{}

// api returns the generated TextEffects service bound to the shared stateless native bridge.
func (c textEffectsBase) api() *osb.TextEffectsService {
	return osb.StatelessAPI().TextEffectsAPI
}

// CreateNumbers: Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Numbers` Text effect.
//
// returns: The configured effect model
func (c textEffectsBase) CreateNumbers(ctx context.Context, options osbClient.CreateNumbersOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateNumbersRequest()
	if options.CompositeOnOriginal != nil {
		body.SetCompositeOnOriginal(*options.CompositeOnOriginal)
	}
	if options.FillAndStrokeDisplayOptions != nil {
		body.SetFillAndStrokeDisplayOptions(*options.FillAndStrokeDisplayOptions)
	}
	if options.FillAndStrokeFillColor != nil {
		body.SetFillAndStrokeFillColor(*options.FillAndStrokeFillColor)
	}
	if options.FillAndStrokePosition != nil {
		body.SetFillAndStrokePosition(*options.FillAndStrokePosition)
	}
	if options.FillAndStrokeStrokeColor != nil {
		body.SetFillAndStrokeStrokeColor(*options.FillAndStrokeStrokeColor)
	}
	if options.FillAndStrokeStrokeWidth != nil {
		body.SetFillAndStrokeStrokeWidth(*options.FillAndStrokeStrokeWidth)
	}
	if options.FormatCurrentTimeDate != nil {
		body.SetFormatCurrentTimeDate(*options.FormatCurrentTimeDate)
	}
	if options.FormatDecimalPlaces != nil {
		body.SetFormatDecimalPlaces(*options.FormatDecimalPlaces)
	}
	if options.FormatRandomValues != nil {
		body.SetFormatRandomValues(*options.FormatRandomValues)
	}
	if options.FormatType != nil {
		body.SetFormatType(*options.FormatType)
	}
	if options.FormatValue != nil {
		body.SetFormatValue(*options.FormatValue)
	}
	if options.ProportionalSpacing != nil {
		body.SetProportionalSpacing(*options.ProportionalSpacing)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	if options.Tracking != nil {
		body.SetTracking(*options.Tracking)
	}
	return c.api().CreateNumbers(ctx).CreateNumbersRequest(*body).Execute()
}

// CreateTimecode: Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Timecode` Text effect.
//
// returns: The configured effect model
func (c textEffectsBase) CreateTimecode(ctx context.Context, options osbClient.CreateTimecodeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTimecodeRequest()
	if options.BoxColor != nil {
		body.SetBoxColor(*options.BoxColor)
	}
	if options.DisplayFormat != nil {
		body.SetDisplayFormat(*options.DisplayFormat)
	}
	if options.DropFrame != nil {
		body.SetDropFrame(*options.DropFrame)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.RenderOnOriginal != nil {
		body.SetRenderOnOriginal(*options.RenderOnOriginal)
	}
	if options.ShowBox != nil {
		body.SetShowBox(*options.ShowBox)
	}
	if options.StartingFrame != nil {
		body.SetStartingFrame(*options.StartingFrame)
	}
	if options.TextColor != nil {
		body.SetTextColor(*options.TextColor)
	}
	if options.TextPosition != nil {
		body.SetTextPosition(*options.TextPosition)
	}
	if options.TextSize != nil {
		body.SetTextSize(*options.TextSize)
	}
	if options.TimeSource != nil {
		body.SetTimeSource(*options.TimeSource)
	}
	if options.TimeUnits != nil {
		body.SetTimeUnits(*options.TimeUnits)
	}
	return c.api().CreateTimecode(ctx).CreateTimecodeRequest(*body).Execute()
}
