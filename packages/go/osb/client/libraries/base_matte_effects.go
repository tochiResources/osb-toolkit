package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// matteEffectsBase is the stateless generated base client for MatteEffects.
type matteEffectsBase struct{}

// api returns the generated MatteEffects service bound to the shared stateless native bridge.
func (c matteEffectsBase) api() *osb.MatteEffectsService {
	return osb.StatelessAPI().MatteEffectsAPI
}

// CreateMatteChoker: Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Matte Choker` Matte effect.
//
// returns: The configured effect model
func (c matteEffectsBase) CreateMatteChoker(ctx context.Context, options osbClient.CreateMatteChokerOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateMatteChokerRequest()
	if options.Choke1 != nil {
		body.SetChoke1(*options.Choke1)
	}
	if options.Choke2 != nil {
		body.SetChoke2(*options.Choke2)
	}
	if options.GeometricSoftness1 != nil {
		body.SetGeometricSoftness1(*options.GeometricSoftness1)
	}
	if options.GeometricSoftness2 != nil {
		body.SetGeometricSoftness2(*options.GeometricSoftness2)
	}
	if options.GrayLevelSoftness1 != nil {
		body.SetGrayLevelSoftness1(*options.GrayLevelSoftness1)
	}
	if options.GrayLevelSoftness2 != nil {
		body.SetGrayLevelSoftness2(*options.GrayLevelSoftness2)
	}
	if options.Iterations != nil {
		body.SetIterations(*options.Iterations)
	}
	return c.api().CreateMatteChoker(ctx).CreateMatteChokerRequest(*body).Execute()
}

// CreateObjectMatte: Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Object Matte` Matte effect.
//
// returns: The configured effect model
func (c matteEffectsBase) CreateObjectMatte(ctx context.Context, options osbClient.CreateObjectMatteOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateObjectMatteRequest()
	if options.BoxBottomRight != nil {
		body.SetBoxBottomRight(*options.BoxBottomRight)
	}
	if options.BoxTopLeft != nil {
		body.SetBoxTopLeft(*options.BoxTopLeft)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.ObjectMatteContrast != nil {
		body.SetObjectMatteContrast(*options.ObjectMatteContrast)
	}
	if options.ObjectMatteFeather != nil {
		body.SetObjectMatteFeather(*options.ObjectMatteFeather)
	}
	if options.ObjectMatteShiftEdge != nil {
		body.SetObjectMatteShiftEdge(*options.ObjectMatteShiftEdge)
	}
	if options.ObjectPoint != nil {
		body.SetObjectPoint(*options.ObjectPoint)
	}
	if options.ObjectTrackingFramesAfter != nil {
		body.SetObjectTrackingFramesAfter(*options.ObjectTrackingFramesAfter)
	}
	if options.ObjectTrackingFramesBefore != nil {
		body.SetObjectTrackingFramesBefore(*options.ObjectTrackingFramesBefore)
	}
	if options.ObjectTrackingReferenceFrame != nil {
		body.SetObjectTrackingReferenceFrame(*options.ObjectTrackingReferenceFrame)
	}
	if options.ObjectTrackingTrackObject != nil {
		body.SetObjectTrackingTrackObject(*options.ObjectTrackingTrackObject)
	}
	if options.UseBox != nil {
		body.SetUseBox(*options.UseBox)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	return c.api().CreateObjectMatte(ctx).CreateObjectMatteRequest(*body).Execute()
}

// CreateRefineHardMatte: Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Refine Hard Matte` Matte effect.
//
// returns: The configured effect model
func (c matteEffectsBase) CreateRefineHardMatte(ctx context.Context, options osbClient.CreateRefineHardMatteOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRefineHardMatteRequest()
	if options.AlphaContrast != nil {
		body.SetAlphaContrast(*options.AlphaContrast)
	}
	if options.Choke != nil {
		body.SetChoke(*options.Choke)
	}
	if options.Decontaminate != nil {
		body.SetDecontaminate(*options.Decontaminate)
	}
	if options.DecontaminationAmount != nil {
		body.SetDecontaminationAmount(*options.DecontaminationAmount)
	}
	if options.ExtendWhereSmoothed != nil {
		body.SetExtendWhereSmoothed(*options.ExtendWhereSmoothed)
	}
	if options.Feather != nil {
		body.SetFeather(*options.Feather)
	}
	if options.IncreaseDecontaminationRadius != nil {
		body.SetIncreaseDecontaminationRadius(*options.IncreaseDecontaminationRadius)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.MotionBlurHigherQuality != nil {
		body.SetMotionBlurHigherQuality(*options.MotionBlurHigherQuality)
	}
	if options.MotionBlurMotionBlurSamples != nil {
		body.SetMotionBlurMotionBlurSamples(*options.MotionBlurMotionBlurSamples)
	}
	if options.MotionBlurShutterAngle != nil {
		body.SetMotionBlurShutterAngle(*options.MotionBlurShutterAngle)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.ReduceChatter != nil {
		body.SetReduceChatter(*options.ReduceChatter)
	}
	if options.Smooth != nil {
		body.SetSmooth(*options.Smooth)
	}
	if options.UseMotionBlur != nil {
		body.SetUseMotionBlur(*options.UseMotionBlur)
	}
	if options.ViewDecontaminationMap != nil {
		body.SetViewDecontaminationMap(*options.ViewDecontaminationMap)
	}
	return c.api().CreateRefineHardMatte(ctx).CreateRefineHardMatteRequest(*body).Execute()
}

// CreateRefineSoftMatte: Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Refine Soft Matte` Matte effect.
//
// returns: The configured effect model
func (c matteEffectsBase) CreateRefineSoftMatte(ctx context.Context, options osbClient.CreateRefineSoftMatteOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRefineSoftMatteRequest()
	if options.CalculateEdgeDetails != nil {
		body.SetCalculateEdgeDetails(*options.CalculateEdgeDetails)
	}
	if options.ChatterReduction != nil {
		body.SetChatterReduction(*options.ChatterReduction)
	}
	if options.Contrast != nil {
		body.SetContrast(*options.Contrast)
	}
	if options.Decontaminate != nil {
		body.SetDecontaminate(*options.Decontaminate)
	}
	if options.DecontaminationDecontaminationAmount != nil {
		body.SetDecontaminationDecontaminationAmount(*options.DecontaminationDecontaminationAmount)
	}
	if options.DecontaminationExtendWhereSmoothed != nil {
		body.SetDecontaminationExtendWhereSmoothed(*options.DecontaminationExtendWhereSmoothed)
	}
	if options.DecontaminationIncreaseDecontaminationRadius != nil {
		body.SetDecontaminationIncreaseDecontaminationRadius(*options.DecontaminationIncreaseDecontaminationRadius)
	}
	if options.DecontaminationViewDecontaminationMap != nil {
		body.SetDecontaminationViewDecontaminationMap(*options.DecontaminationViewDecontaminationMap)
	}
	if options.Feather != nil {
		body.SetFeather(*options.Feather)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.MotionBlurHigherQuality != nil {
		body.SetMotionBlurHigherQuality(*options.MotionBlurHigherQuality)
	}
	if options.MotionBlurMotionBlurSamples != nil {
		body.SetMotionBlurMotionBlurSamples(*options.MotionBlurMotionBlurSamples)
	}
	if options.MotionBlurShutterAngle != nil {
		body.SetMotionBlurShutterAngle(*options.MotionBlurShutterAngle)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.ReduceChatter != nil {
		body.SetReduceChatter(*options.ReduceChatter)
	}
	if options.ShiftEdge != nil {
		body.SetShiftEdge(*options.ShiftEdge)
	}
	if options.Smooth != nil {
		body.SetSmooth(*options.Smooth)
	}
	if options.UseMotionBlur != nil {
		body.SetUseMotionBlur(*options.UseMotionBlur)
	}
	if options.ViewEdgeRegion != nil {
		body.SetViewEdgeRegion(*options.ViewEdgeRegion)
	}
	return c.api().CreateRefineSoftMatte(ctx).CreateRefineSoftMatteRequest(*body).Execute()
}

// CreateRotoBrushRefineEdge: Create a configured `Roto Brush & Refine Edge` Matte effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Roto Brush & Refine Edge` Matte effect.
//
// returns: The configured effect model
func (c matteEffectsBase) CreateRotoBrushRefineEdge(ctx context.Context, options osbClient.CreateRotoBrushRefineEdgeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRotoBrushRefineEdgeRequest()
	if options.Quality != nil {
		body.SetQuality(*options.Quality)
	}
	if options.RefineEdgeMatteContrast != nil {
		body.SetRefineEdgeMatteContrast(*options.RefineEdgeMatteContrast)
	}
	if options.RefineEdgeMatteDecontaminateEdgeColors != nil {
		body.SetRefineEdgeMatteDecontaminateEdgeColors(*options.RefineEdgeMatteDecontaminateEdgeColors)
	}
	if options.RefineEdgeMatteDecontaminationDecontaminationAmount != nil {
		body.SetRefineEdgeMatteDecontaminationDecontaminationAmount(*options.RefineEdgeMatteDecontaminationDecontaminationAmount)
	}
	if options.RefineEdgeMatteDecontaminationExtendWhereSmoothed != nil {
		body.SetRefineEdgeMatteDecontaminationExtendWhereSmoothed(*options.RefineEdgeMatteDecontaminationExtendWhereSmoothed)
	}
	if options.RefineEdgeMatteDecontaminationIncreaseDecontaminationRadius != nil {
		body.SetRefineEdgeMatteDecontaminationIncreaseDecontaminationRadius(*options.RefineEdgeMatteDecontaminationIncreaseDecontaminationRadius)
	}
	if options.RefineEdgeMatteDecontaminationViewDecontaminationMap != nil {
		body.SetRefineEdgeMatteDecontaminationViewDecontaminationMap(*options.RefineEdgeMatteDecontaminationViewDecontaminationMap)
	}
	if options.RefineEdgeMatteFeather != nil {
		body.SetRefineEdgeMatteFeather(*options.RefineEdgeMatteFeather)
	}
	if options.RefineEdgeMatteMotionBlurHigherQuality != nil {
		body.SetRefineEdgeMatteMotionBlurHigherQuality(*options.RefineEdgeMatteMotionBlurHigherQuality)
	}
	if options.RefineEdgeMatteMotionBlurMotionBlurSamples != nil {
		body.SetRefineEdgeMatteMotionBlurMotionBlurSamples(*options.RefineEdgeMatteMotionBlurMotionBlurSamples)
	}
	if options.RefineEdgeMatteMotionBlurShutterAngle != nil {
		body.SetRefineEdgeMatteMotionBlurShutterAngle(*options.RefineEdgeMatteMotionBlurShutterAngle)
	}
	if options.RefineEdgeMatteReduceChatter != nil {
		body.SetRefineEdgeMatteReduceChatter(*options.RefineEdgeMatteReduceChatter)
	}
	if options.RefineEdgeMatteShiftEdge != nil {
		body.SetRefineEdgeMatteShiftEdge(*options.RefineEdgeMatteShiftEdge)
	}
	if options.RefineEdgeMatteSmooth != nil {
		body.SetRefineEdgeMatteSmooth(*options.RefineEdgeMatteSmooth)
	}
	if options.RefineEdgeMatteUseMotionBlur != nil {
		body.SetRefineEdgeMatteUseMotionBlur(*options.RefineEdgeMatteUseMotionBlur)
	}
	if options.RotoBrushMatteContrast != nil {
		body.SetRotoBrushMatteContrast(*options.RotoBrushMatteContrast)
	}
	if options.RotoBrushMatteFeather != nil {
		body.SetRotoBrushMatteFeather(*options.RotoBrushMatteFeather)
	}
	if options.RotoBrushMatteObject != nil {
		body.SetRotoBrushMatteObject(*options.RotoBrushMatteObject)
	}
	if options.RotoBrushMatteReduceChatter != nil {
		body.SetRotoBrushMatteReduceChatter(*options.RotoBrushMatteReduceChatter)
	}
	if options.RotoBrushMatteShiftEdge != nil {
		body.SetRotoBrushMatteShiftEdge(*options.RotoBrushMatteShiftEdge)
	}
	if options.RotoBrushPropagationMotionDamping != nil {
		body.SetRotoBrushPropagationMotionDamping(*options.RotoBrushPropagationMotionDamping)
	}
	if options.RotoBrushPropagationMotionThreshold != nil {
		body.SetRotoBrushPropagationMotionThreshold(*options.RotoBrushPropagationMotionThreshold)
	}
	if options.RotoBrushPropagationSearchRadius != nil {
		body.SetRotoBrushPropagationSearchRadius(*options.RotoBrushPropagationSearchRadius)
	}
	if options.RotoBrushPropagationViewSearchRegion != nil {
		body.SetRotoBrushPropagationViewSearchRegion(*options.RotoBrushPropagationViewSearchRegion)
	}
	if options.Version != nil {
		body.SetVersion(*options.Version)
	}
	return c.api().CreateRotoBrushRefineEdge(ctx).CreateRotoBrushRefineEdgeRequest(*body).Execute()
}

// CreateSimpleChoker: Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Simple Choker` Matte effect.
//
// returns: The configured effect model
func (c matteEffectsBase) CreateSimpleChoker(ctx context.Context, options osbClient.CreateSimpleChokerOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSimpleChokerRequest()
	if options.ChokeMatte != nil {
		body.SetChokeMatte(*options.ChokeMatte)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	return c.api().CreateSimpleChoker(ctx).CreateSimpleChokerRequest(*body).Execute()
}

// CreateTrackedShapeMatte: Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Tracked Shape Matte` Matte effect.
//
// returns: The configured effect model
func (c matteEffectsBase) CreateTrackedShapeMatte(ctx context.Context, options osbClient.CreateTrackedShapeMatteOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTrackedShapeMatteRequest()
	if options.BlendMode != nil {
		body.SetBlendMode(*options.BlendMode)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.RenderEdgeWidth != nil {
		body.SetRenderEdgeWidth(*options.RenderEdgeWidth)
	}
	if options.RenderType != nil {
		body.SetRenderType(*options.RenderType)
	}
	if options.ShapeColour != nil {
		body.SetShapeColour(*options.ShapeColour)
	}
	return c.api().CreateTrackedShapeMatte(ctx).CreateTrackedShapeMatteRequest(*body).Execute()
}
