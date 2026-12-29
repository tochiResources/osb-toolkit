package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// obsoleteEffectsBase is the stateless generated base client for ObsoleteEffects.
type obsoleteEffectsBase struct{}

// api returns the generated ObsoleteEffects service bound to the shared stateless native bridge.
func (c obsoleteEffectsBase) api() *osb.ObsoleteEffectsService {
	return osb.StatelessAPI().ObsoleteEffectsAPI
}

// CreateBasic3D: Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Basic 3D` Obsolete effect.
//
// returns: The configured effect model
func (c obsoleteEffectsBase) CreateBasic3D(ctx context.Context, options osbClient.CreateBasic3DOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBasic3DRequest()
	if options.DistanceToImage != nil {
		body.SetDistanceToImage(*options.DistanceToImage)
	}
	if options.PreviewDrawPreviewWireframe != nil {
		body.SetPreviewDrawPreviewWireframe(*options.PreviewDrawPreviewWireframe)
	}
	if options.SpecularHighlight != nil {
		body.SetSpecularHighlight(*options.SpecularHighlight)
	}
	if options.Swivel != nil {
		body.SetSwivel(*options.Swivel)
	}
	if options.Tilt != nil {
		body.SetTilt(*options.Tilt)
	}
	return c.api().CreateBasic3D(ctx).CreateBasic3DRequest(*body).Execute()
}

// CreateBasicText: Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Basic Text` Obsolete effect.
//
// returns: The configured effect model
func (c obsoleteEffectsBase) CreateBasicText(ctx context.Context, options osbClient.CreateBasicTextOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBasicTextRequest()
	if options.Alignment != nil {
		body.SetAlignment(*options.Alignment)
	}
	if options.CompositeOnOriginal != nil {
		body.SetCompositeOnOriginal(*options.CompositeOnOriginal)
	}
	if options.FillAndStrokeDisplayOptions != nil {
		body.SetFillAndStrokeDisplayOptions(*options.FillAndStrokeDisplayOptions)
	}
	if options.FillAndStrokeFillColor != nil {
		body.SetFillAndStrokeFillColor(*options.FillAndStrokeFillColor)
	}
	if options.FillAndStrokeStrokeColor != nil {
		body.SetFillAndStrokeStrokeColor(*options.FillAndStrokeStrokeColor)
	}
	if options.FillAndStrokeStrokeWidth != nil {
		body.SetFillAndStrokeStrokeWidth(*options.FillAndStrokeStrokeWidth)
	}
	if options.LineSpacing != nil {
		body.SetLineSpacing(*options.LineSpacing)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	if options.Text != nil {
		body.SetText(*options.Text)
	}
	if options.Tracking != nil {
		body.SetTracking(*options.Tracking)
	}
	return c.api().CreateBasicText(ctx).CreateBasicTextRequest(*body).Execute()
}

// CreateColorKey: Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Key` Obsolete effect.
//
// returns: The configured effect model
func (c obsoleteEffectsBase) CreateColorKey(ctx context.Context, options osbClient.CreateColorKeyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorKeyRequest()
	if options.ColorTolerance != nil {
		body.SetColorTolerance(*options.ColorTolerance)
	}
	if options.EdgeFeather != nil {
		body.SetEdgeFeather(*options.EdgeFeather)
	}
	if options.EdgeThin != nil {
		body.SetEdgeThin(*options.EdgeThin)
	}
	if options.KeyColor != nil {
		body.SetKeyColor(*options.KeyColor)
	}
	return c.api().CreateColorKey(ctx).CreateColorKeyRequest(*body).Execute()
}

// CreateGaussianBlurLegacy: Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Gaussian Blur (Legacy)` Obsolete effect.
//
// returns: The configured effect model
func (c obsoleteEffectsBase) CreateGaussianBlurLegacy(ctx context.Context, options osbClient.CreateGaussianBlurLegacyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGaussianBlurLegacyRequest()
	if options.BlurDimensions != nil {
		body.SetBlurDimensions(*options.BlurDimensions)
	}
	if options.Blurriness != nil {
		body.SetBlurriness(*options.Blurriness)
	}
	return c.api().CreateGaussianBlurLegacy(ctx).CreateGaussianBlurLegacyRequest(*body).Execute()
}

// CreateLightning: Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Lightning` Obsolete effect.
//
// returns: The configured effect model
func (c obsoleteEffectsBase) CreateLightning(ctx context.Context, options osbClient.CreateLightningOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLightningRequest()
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.BranchAngle != nil {
		body.SetBranchAngle(*options.BranchAngle)
	}
	if options.BranchSegLength != nil {
		body.SetBranchSegLength(*options.BranchSegLength)
	}
	if options.BranchSegments != nil {
		body.SetBranchSegments(*options.BranchSegments)
	}
	if options.BranchWidth != nil {
		body.SetBranchWidth(*options.BranchWidth)
	}
	if options.Branching != nil {
		body.SetBranching(*options.Branching)
	}
	if options.CoreWidth != nil {
		body.SetCoreWidth(*options.CoreWidth)
	}
	if options.DetailAmplitude != nil {
		body.SetDetailAmplitude(*options.DetailAmplitude)
	}
	if options.DetailLevel != nil {
		body.SetDetailLevel(*options.DetailLevel)
	}
	if options.EndPoint != nil {
		body.SetEndPoint(*options.EndPoint)
	}
	if options.FixedEndpoint != nil {
		body.SetFixedEndpoint(*options.FixedEndpoint)
	}
	if options.InsideColor != nil {
		body.SetInsideColor(*options.InsideColor)
	}
	if options.OutsideColor != nil {
		body.SetOutsideColor(*options.OutsideColor)
	}
	if options.PullDirection != nil {
		body.SetPullDirection(*options.PullDirection)
	}
	if options.PullForce != nil {
		body.SetPullForce(*options.PullForce)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.Rebranching != nil {
		body.SetRebranching(*options.Rebranching)
	}
	if options.RerunAtEachFrame != nil {
		body.SetRerunAtEachFrame(*options.RerunAtEachFrame)
	}
	if options.Segments != nil {
		body.SetSegments(*options.Segments)
	}
	if options.Speed != nil {
		body.SetSpeed(*options.Speed)
	}
	if options.Stability != nil {
		body.SetStability(*options.Stability)
	}
	if options.StartPoint != nil {
		body.SetStartPoint(*options.StartPoint)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	if options.WidthVariation != nil {
		body.SetWidthVariation(*options.WidthVariation)
	}
	return c.api().CreateLightning(ctx).CreateLightningRequest(*body).Execute()
}

// CreateLumaKey: Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Luma Key` Obsolete effect.
//
// returns: The configured effect model
func (c obsoleteEffectsBase) CreateLumaKey(ctx context.Context, options osbClient.CreateLumaKeyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLumaKeyRequest()
	if options.EdgeFeather != nil {
		body.SetEdgeFeather(*options.EdgeFeather)
	}
	if options.EdgeThin != nil {
		body.SetEdgeThin(*options.EdgeThin)
	}
	if options.KeyType != nil {
		body.SetKeyType(*options.KeyType)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api().CreateLumaKey(ctx).CreateLumaKeyRequest(*body).Execute()
}

// CreatePathText: Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Path Text` Obsolete effect.
//
// returns: The configured effect model
func (c obsoleteEffectsBase) CreatePathText(ctx context.Context, options osbClient.CreatePathTextOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePathTextRequest()
	if options.AdvancedFadeTime != nil {
		body.SetAdvancedFadeTime(*options.AdvancedFadeTime)
	}
	if options.AdvancedJitterSettingsBaselineJitterMax != nil {
		body.SetAdvancedJitterSettingsBaselineJitterMax(*options.AdvancedJitterSettingsBaselineJitterMax)
	}
	if options.AdvancedJitterSettingsKerningJitterMax != nil {
		body.SetAdvancedJitterSettingsKerningJitterMax(*options.AdvancedJitterSettingsKerningJitterMax)
	}
	if options.AdvancedJitterSettingsRotationJitterMax != nil {
		body.SetAdvancedJitterSettingsRotationJitterMax(*options.AdvancedJitterSettingsRotationJitterMax)
	}
	if options.AdvancedJitterSettingsScaleJitterMax != nil {
		body.SetAdvancedJitterSettingsScaleJitterMax(*options.AdvancedJitterSettingsScaleJitterMax)
	}
	if options.AdvancedVisibleCharacters != nil {
		body.SetAdvancedVisibleCharacters(*options.AdvancedVisibleCharacters)
	}
	if options.CharacterHorizontalScale != nil {
		body.SetCharacterHorizontalScale(*options.CharacterHorizontalScale)
	}
	if options.CharacterHorizontalShear != nil {
		body.SetCharacterHorizontalShear(*options.CharacterHorizontalShear)
	}
	if options.CharacterKerning != nil {
		body.SetCharacterKerning(*options.CharacterKerning)
	}
	if options.CharacterOrientationCharacterRotation != nil {
		body.SetCharacterOrientationCharacterRotation(*options.CharacterOrientationCharacterRotation)
	}
	if options.CharacterOrientationCharacterShear != nil {
		body.SetCharacterOrientationCharacterShear(*options.CharacterOrientationCharacterShear)
	}
	if options.CharacterSize != nil {
		body.SetCharacterSize(*options.CharacterSize)
	}
	if options.CharacterTracking != nil {
		body.SetCharacterTracking(*options.CharacterTracking)
	}
	if options.CharacterVerticalScale != nil {
		body.SetCharacterVerticalScale(*options.CharacterVerticalScale)
	}
	if options.CompositeOnOriginal != nil {
		body.SetCompositeOnOriginal(*options.CompositeOnOriginal)
	}
	if options.FillAndStrokeDisplayOptions != nil {
		body.SetFillAndStrokeDisplayOptions(*options.FillAndStrokeDisplayOptions)
	}
	if options.FillAndStrokeFillColor != nil {
		body.SetFillAndStrokeFillColor(*options.FillAndStrokeFillColor)
	}
	if options.FillAndStrokeStrokeColor != nil {
		body.SetFillAndStrokeStrokeColor(*options.FillAndStrokeStrokeColor)
	}
	if options.FillAndStrokeStrokeWidth != nil {
		body.SetFillAndStrokeStrokeWidth(*options.FillAndStrokeStrokeWidth)
	}
	if options.ParagraphAlignment != nil {
		body.SetParagraphAlignment(*options.ParagraphAlignment)
	}
	if options.ParagraphBaselineShift != nil {
		body.SetParagraphBaselineShift(*options.ParagraphBaselineShift)
	}
	if options.ParagraphLeftMargin != nil {
		body.SetParagraphLeftMargin(*options.ParagraphLeftMargin)
	}
	if options.ParagraphLineSpacing != nil {
		body.SetParagraphLineSpacing(*options.ParagraphLineSpacing)
	}
	if options.ParagraphRightMargin != nil {
		body.SetParagraphRightMargin(*options.ParagraphRightMargin)
	}
	if options.PathOptionsControlPointsTangent1 != nil {
		body.SetPathOptionsControlPointsTangent1(*options.PathOptionsControlPointsTangent1)
	}
	if options.PathOptionsControlPointsTangent2 != nil {
		body.SetPathOptionsControlPointsTangent2(*options.PathOptionsControlPointsTangent2)
	}
	if options.PathOptionsControlPointsVertex1 != nil {
		body.SetPathOptionsControlPointsVertex1(*options.PathOptionsControlPointsVertex1)
	}
	if options.PathOptionsControlPointsVertex2 != nil {
		body.SetPathOptionsControlPointsVertex2(*options.PathOptionsControlPointsVertex2)
	}
	if options.PathOptionsCustomPath != nil {
		body.SetPathOptionsCustomPath(*options.PathOptionsCustomPath)
	}
	if options.PathOptionsReversePath != nil {
		body.SetPathOptionsReversePath(*options.PathOptionsReversePath)
	}
	if options.PathOptionsShapeType != nil {
		body.SetPathOptionsShapeType(*options.PathOptionsShapeType)
	}
	if options.Text != nil {
		body.SetText(*options.Text)
	}
	return c.api().CreatePathText(ctx).CreatePathTextRequest(*body).Execute()
}

// CreateReduceInterlaceFlicker: Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Reduce Interlace Flicker` Obsolete effect.
//
// returns: The configured effect model
func (c obsoleteEffectsBase) CreateReduceInterlaceFlicker(ctx context.Context, options osbClient.CreateReduceInterlaceFlickerOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateReduceInterlaceFlickerRequest()
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	return c.api().CreateReduceInterlaceFlicker(ctx).CreateReduceInterlaceFlickerRequest(*body).Execute()
}

// CreateSpillSuppressor: Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Spill Suppressor` Obsolete effect.
//
// returns: The configured effect model
func (c obsoleteEffectsBase) CreateSpillSuppressor(ctx context.Context, options osbClient.CreateSpillSuppressorOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSpillSuppressorRequest()
	if options.ColorAccuracy != nil {
		body.SetColorAccuracy(*options.ColorAccuracy)
	}
	if options.ColorToSuppress != nil {
		body.SetColorToSuppress(*options.ColorToSuppress)
	}
	if options.Suppression != nil {
		body.SetSuppression(*options.Suppression)
	}
	return c.api().CreateSpillSuppressor(ctx).CreateSpillSuppressorRequest(*body).Execute()
}
