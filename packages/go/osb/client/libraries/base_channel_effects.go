package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// channelEffectsBase is the stateless generated base client for ChannelEffects.
type channelEffectsBase struct{}

// api returns the generated ChannelEffects service bound to the shared stateless native bridge.
func (c channelEffectsBase) api() *osb.ChannelEffectsService {
	return osb.StatelessAPI().ChannelEffectsAPI
}

// CreateArithmetic: Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Arithmetic` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateArithmetic(ctx context.Context, options osbClient.CreateArithmeticOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateArithmeticRequest()
	if options.BlueValue != nil {
		body.SetBlueValue(*options.BlueValue)
	}
	if options.Clip != nil {
		body.SetClip(*options.Clip)
	}
	if options.GreenValue != nil {
		body.SetGreenValue(*options.GreenValue)
	}
	if options.Operator != nil {
		body.SetOperator(*options.Operator)
	}
	if options.RedValue != nil {
		body.SetRedValue(*options.RedValue)
	}
	return c.api().CreateArithmetic(ctx).CreateArithmeticRequest(*body).Execute()
}

// CreateBlend: Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Blend` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateBlend(ctx context.Context, options osbClient.CreateBlendOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBlendRequest()
	if options.BlendWithLayer != nil {
		body.SetBlendWithLayer(*options.BlendWithLayer)
	}
	if options.BlendWithOriginal != nil {
		body.SetBlendWithOriginal(*options.BlendWithOriginal)
	}
	if options.IfLayerSizesDiffer != nil {
		body.SetIfLayerSizesDiffer(*options.IfLayerSizesDiffer)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	return c.api().CreateBlend(ctx).CreateBlendRequest(*body).Execute()
}

// CreateCalculations: Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Calculations` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateCalculations(ctx context.Context, options osbClient.CreateCalculationsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCalculationsRequest()
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.InputChannel != nil {
		body.SetInputChannel(*options.InputChannel)
	}
	if options.InvertInput != nil {
		body.SetInvertInput(*options.InvertInput)
	}
	if options.InvertSecondLayer != nil {
		body.SetInvertSecondLayer(*options.InvertSecondLayer)
	}
	if options.PreserveTransparency != nil {
		body.SetPreserveTransparency(*options.PreserveTransparency)
	}
	if options.SecondLayer != nil {
		body.SetSecondLayer(*options.SecondLayer)
	}
	if options.SecondLayerChannel != nil {
		body.SetSecondLayerChannel(*options.SecondLayerChannel)
	}
	if options.SecondLayerOpacity != nil {
		body.SetSecondLayerOpacity(*options.SecondLayerOpacity)
	}
	if options.StretchSecondLayerToFit != nil {
		body.SetStretchSecondLayerToFit(*options.StretchSecondLayerToFit)
	}
	return c.api().CreateCalculations(ctx).CreateCalculationsRequest(*body).Execute()
}

// CreateChannelCombiner: Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Channel Combiner` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateChannelCombiner(ctx context.Context, options osbClient.CreateChannelCombinerOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateChannelCombinerRequest()
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.SolidAlpha != nil {
		body.SetSolidAlpha(*options.SolidAlpha)
	}
	if options.SourceLayer != nil {
		body.SetSourceLayer(*options.SourceLayer)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.UseSecondLayer != nil {
		body.SetUseSecondLayer(*options.UseSecondLayer)
	}
	return c.api().CreateChannelCombiner(ctx).CreateChannelCombinerRequest(*body).Execute()
}

// CreateCompoundArithmetic: Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Compound Arithmetic` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateCompoundArithmetic(ctx context.Context, options osbClient.CreateCompoundArithmeticOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCompoundArithmeticRequest()
	if options.BlendWithOriginal != nil {
		body.SetBlendWithOriginal(*options.BlendWithOriginal)
	}
	if options.OperateOnChannels != nil {
		body.SetOperateOnChannels(*options.OperateOnChannels)
	}
	if options.Operator != nil {
		body.SetOperator(*options.Operator)
	}
	if options.OverflowBehavior != nil {
		body.SetOverflowBehavior(*options.OverflowBehavior)
	}
	if options.SecondSource != nil {
		body.SetSecondSource(*options.SecondSource)
	}
	if options.StretchSecondSourceToFit != nil {
		body.SetStretchSecondSourceToFit(*options.StretchSecondSourceToFit)
	}
	return c.api().CreateCompoundArithmetic(ctx).CreateCompoundArithmeticRequest(*body).Execute()
}

// CreateInvert: Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Invert` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateInvert(ctx context.Context, options osbClient.CreateInvertOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateInvertRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	return c.api().CreateInvert(ctx).CreateInvertRequest(*body).Execute()
}

// CreateMinimax: Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Minimax` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateMinimax(ctx context.Context, options osbClient.CreateMinimaxOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateMinimaxRequest()
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.DontShrinkEdges != nil {
		body.SetDontShrinkEdges(*options.DontShrinkEdges)
	}
	if options.Operation != nil {
		body.SetOperation(*options.Operation)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	return c.api().CreateMinimax(ctx).CreateMinimaxRequest(*body).Execute()
}

// CreateRemoveColorMatting: Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Remove Color Matting` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateRemoveColorMatting(ctx context.Context, options osbClient.CreateRemoveColorMattingOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRemoveColorMattingRequest()
	if options.BackgroundColor != nil {
		body.SetBackgroundColor(*options.BackgroundColor)
	}
	if options.ClipHdr != nil {
		body.SetClipHdr(*options.ClipHdr)
	}
	return c.api().CreateRemoveColorMatting(ctx).CreateRemoveColorMattingRequest(*body).Execute()
}

// CreateSetChannels: Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Set Channels` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateSetChannels(ctx context.Context, options osbClient.CreateSetChannelsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSetChannelsRequest()
	if options.SetAlphaTo != nil {
		body.SetSetAlphaTo(*options.SetAlphaTo)
	}
	if options.SetBlueTo != nil {
		body.SetSetBlueTo(*options.SetBlueTo)
	}
	if options.SetGreenTo != nil {
		body.SetSetGreenTo(*options.SetGreenTo)
	}
	if options.SetRedTo != nil {
		body.SetSetRedTo(*options.SetRedTo)
	}
	if options.SourceLayer1 != nil {
		body.SetSourceLayer1(*options.SourceLayer1)
	}
	if options.SourceLayer2 != nil {
		body.SetSourceLayer2(*options.SourceLayer2)
	}
	if options.SourceLayer3 != nil {
		body.SetSourceLayer3(*options.SourceLayer3)
	}
	if options.SourceLayer4 != nil {
		body.SetSourceLayer4(*options.SourceLayer4)
	}
	if options.StretchLayersToFit != nil {
		body.SetStretchLayersToFit(*options.StretchLayersToFit)
	}
	return c.api().CreateSetChannels(ctx).CreateSetChannelsRequest(*body).Execute()
}

// CreateSetMatte: Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Set Matte` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateSetMatte(ctx context.Context, options osbClient.CreateSetMatteOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSetMatteRequest()
	if options.CompositeMatteWithOriginal != nil {
		body.SetCompositeMatteWithOriginal(*options.CompositeMatteWithOriginal)
	}
	if options.InvertMatte != nil {
		body.SetInvertMatte(*options.InvertMatte)
	}
	if options.PremultiplyMatteLayer != nil {
		body.SetPremultiplyMatteLayer(*options.PremultiplyMatteLayer)
	}
	if options.StretchMatteToFit != nil {
		body.SetStretchMatteToFit(*options.StretchMatteToFit)
	}
	if options.TakeMatteFrom != nil {
		body.SetTakeMatteFrom(*options.TakeMatteFrom)
	}
	if options.TakeMatteFromLayer != nil {
		body.SetTakeMatteFromLayer(*options.TakeMatteFromLayer)
	}
	return c.api().CreateSetMatte(ctx).CreateSetMatteRequest(*body).Execute()
}

// CreateShiftChannels: Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Shift Channels` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateShiftChannels(ctx context.Context, options osbClient.CreateShiftChannelsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateShiftChannelsRequest()
	if options.TakeAlphaFrom != nil {
		body.SetTakeAlphaFrom(*options.TakeAlphaFrom)
	}
	if options.TakeBlueFrom != nil {
		body.SetTakeBlueFrom(*options.TakeBlueFrom)
	}
	if options.TakeGreenFrom != nil {
		body.SetTakeGreenFrom(*options.TakeGreenFrom)
	}
	if options.TakeRedFrom != nil {
		body.SetTakeRedFrom(*options.TakeRedFrom)
	}
	return c.api().CreateShiftChannels(ctx).CreateShiftChannelsRequest(*body).Execute()
}

// CreateSolidComposite: Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Solid Composite` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateSolidComposite(ctx context.Context, options osbClient.CreateSolidCompositeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSolidCompositeRequest()
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.SourceOpacity != nil {
		body.SetSourceOpacity(*options.SourceOpacity)
	}
	return c.api().CreateSolidComposite(ctx).CreateSolidCompositeRequest(*body).Execute()
}

// CreateSourceComposite: Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Source Composite` Channel effect.
//
// returns: The configured effect model
func (c channelEffectsBase) CreateSourceComposite(ctx context.Context, options osbClient.CreateSourceCompositeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSourceCompositeRequest()
	if options.CompositeOriginal != nil {
		body.SetCompositeOriginal(*options.CompositeOriginal)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.RgbOnly != nil {
		body.SetRgbOnly(*options.RgbOnly)
	}
	if options.TopLayer != nil {
		body.SetTopLayer(*options.TopLayer)
	}
	return c.api().CreateSourceComposite(ctx).CreateSourceCompositeRequest(*body).Execute()
}
