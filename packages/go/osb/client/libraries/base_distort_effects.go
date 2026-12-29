package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// distortEffectsBase is the stateless generated base client for DistortEffects.
type distortEffectsBase struct{}

// api returns the generated DistortEffects service bound to the shared stateless native bridge.
func (c distortEffectsBase) api() *osb.DistortEffectsService {
	return osb.StatelessAPI().DistortEffectsAPI
}

// CreateBezierWarp: Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Bezier Warp` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateBezierWarp(ctx context.Context, options osbClient.CreateBezierWarpOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBezierWarpRequest()
	if options.BottomLeftTangent != nil {
		body.SetBottomLeftTangent(*options.BottomLeftTangent)
	}
	if options.BottomRightTangent != nil {
		body.SetBottomRightTangent(*options.BottomRightTangent)
	}
	if options.BottomRightVertex != nil {
		body.SetBottomRightVertex(*options.BottomRightVertex)
	}
	if options.LeftBottomTangent != nil {
		body.SetLeftBottomTangent(*options.LeftBottomTangent)
	}
	if options.LeftBottomVertex != nil {
		body.SetLeftBottomVertex(*options.LeftBottomVertex)
	}
	if options.LeftTopTangent != nil {
		body.SetLeftTopTangent(*options.LeftTopTangent)
	}
	if options.Quality != nil {
		body.SetQuality(*options.Quality)
	}
	if options.RightBottomTangent != nil {
		body.SetRightBottomTangent(*options.RightBottomTangent)
	}
	if options.RightTopTangent != nil {
		body.SetRightTopTangent(*options.RightTopTangent)
	}
	if options.RightTopVertex != nil {
		body.SetRightTopVertex(*options.RightTopVertex)
	}
	if options.TopLeftTangent != nil {
		body.SetTopLeftTangent(*options.TopLeftTangent)
	}
	if options.TopLeftVertex != nil {
		body.SetTopLeftVertex(*options.TopLeftVertex)
	}
	if options.TopRightTangent != nil {
		body.SetTopRightTangent(*options.TopRightTangent)
	}
	return c.api().CreateBezierWarp(ctx).CreateBezierWarpRequest(*body).Execute()
}

// CreateBulge: Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Bulge` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateBulge(ctx context.Context, options osbClient.CreateBulgeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBulgeRequest()
	if options.Antialiasing != nil {
		body.SetAntialiasing(*options.Antialiasing)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.Hradius != nil {
		body.SetHradius(*options.Hradius)
	}
	if options.PinAllEdges != nil {
		body.SetPinAllEdges(*options.PinAllEdges)
	}
	if options.TaperRadius != nil {
		body.SetTaperRadius(*options.TaperRadius)
	}
	if options.Vradius != nil {
		body.SetVradius(*options.Vradius)
	}
	return c.api().CreateBulge(ctx).CreateBulgeRequest(*body).Execute()
}

// CreateCornerPin: Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Corner Pin` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateCornerPin(ctx context.Context, options osbClient.CreateCornerPinOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCornerPinRequest()
	if options.Ll != nil {
		body.SetLl(*options.Ll)
	}
	if options.Lr != nil {
		body.SetLr(*options.Lr)
	}
	if options.Ul != nil {
		body.SetUl(*options.Ul)
	}
	if options.Ur != nil {
		body.SetUr(*options.Ur)
	}
	return c.api().CreateCornerPin(ctx).CreateCornerPinRequest(*body).Execute()
}

// CreateDetailPreservingUpscale: Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Detail-preserving Upscale` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateDetailPreservingUpscale(ctx context.Context, options osbClient.CreateDetailPreservingUpscaleOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDetailPreservingUpscaleRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Detail != nil {
		body.SetDetail(*options.Detail)
	}
	if options.ReduceNoise != nil {
		body.SetReduceNoise(*options.ReduceNoise)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	return c.api().CreateDetailPreservingUpscale(ctx).CreateDetailPreservingUpscaleRequest(*body).Execute()
}

// CreateDirectionalSmear: Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Directional Smear` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateDirectionalSmear(ctx context.Context, options osbClient.CreateDirectionalSmearOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDirectionalSmearRequest()
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.Reach != nil {
		body.SetReach(*options.Reach)
	}
	if options.TipType != nil {
		body.SetTipType(*options.TipType)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	return c.api().CreateDirectionalSmear(ctx).CreateDirectionalSmearRequest(*body).Execute()
}

// CreateDisplacementMap: Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Displacement Map` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateDisplacementMap(ctx context.Context, options osbClient.CreateDisplacementMapOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDisplacementMapRequest()
	if options.DisplacementMapBehavior != nil {
		body.SetDisplacementMapBehavior(*options.DisplacementMapBehavior)
	}
	if options.DisplacementMapLayer != nil {
		body.SetDisplacementMapLayer(*options.DisplacementMapLayer)
	}
	if options.ExpandOutput != nil {
		body.SetExpandOutput(*options.ExpandOutput)
	}
	if options.MaxHorizontal != nil {
		body.SetMaxHorizontal(*options.MaxHorizontal)
	}
	if options.MaxVertical != nil {
		body.SetMaxVertical(*options.MaxVertical)
	}
	if options.UseForHorizontal != nil {
		body.SetUseForHorizontal(*options.UseForHorizontal)
	}
	if options.UseForVertical != nil {
		body.SetUseForVertical(*options.UseForVertical)
	}
	if options.WrapPixelsAround != nil {
		body.SetWrapPixelsAround(*options.WrapPixelsAround)
	}
	return c.api().CreateDisplacementMap(ctx).CreateDisplacementMapRequest(*body).Execute()
}

// CreateDualLensWarp: Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Dual Lens Warp` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateDualLensWarp(ctx context.Context, options osbClient.CreateDualLensWarpOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDualLensWarpRequest()
	if options.Amount1 != nil {
		body.SetAmount1(*options.Amount1)
	}
	if options.Amount2 != nil {
		body.SetAmount2(*options.Amount2)
	}
	if options.Antialiasing != nil {
		body.SetAntialiasing(*options.Antialiasing)
	}
	if options.Falloff != nil {
		body.SetFalloff(*options.Falloff)
	}
	if options.FinerControls != nil {
		body.SetFinerControls(*options.FinerControls)
	}
	if options.Knot1 != nil {
		body.SetKnot1(*options.Knot1)
	}
	if options.Knot2 != nil {
		body.SetKnot2(*options.Knot2)
	}
	if options.TileEdges != nil {
		body.SetTileEdges(*options.TileEdges)
	}
	return c.api().CreateDualLensWarp(ctx).CreateDualLensWarpRequest(*body).Execute()
}

// CreateDualSplitWarp: Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Dual Split Warp` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateDualSplitWarp(ctx context.Context, options osbClient.CreateDualSplitWarpOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDualSplitWarpRequest()
	if options.PointA != nil {
		body.SetPointA(*options.PointA)
	}
	if options.PointB != nil {
		body.SetPointB(*options.PointB)
	}
	if options.Split1 != nil {
		body.SetSplit1(*options.Split1)
	}
	if options.Split2 != nil {
		body.SetSplit2(*options.Split2)
	}
	return c.api().CreateDualSplitWarp(ctx).CreateDualSplitWarpRequest(*body).Execute()
}

// CreateFlexibleBend: Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Flexible Bend` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateFlexibleBend(ctx context.Context, options osbClient.CreateFlexibleBendOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFlexibleBendRequest()
	if options.AdjustToDistance != nil {
		body.SetAdjustToDistance(*options.AdjustToDistance)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Style != nil {
		body.SetStyle(*options.Style)
	}
	if options.Top != nil {
		body.SetTop(*options.Top)
	}
	return c.api().CreateFlexibleBend(ctx).CreateFlexibleBendRequest(*body).Execute()
}

// CreateLensDistortion: Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Lens Distortion` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateLensDistortion(ctx context.Context, options osbClient.CreateLensDistortionOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLensDistortionRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Convergence != nil {
		body.SetConvergence(*options.Convergence)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	return c.api().CreateLensDistortion(ctx).CreateLensDistortionRequest(*body).Execute()
}

// CreateLiquify: Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Liquify` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateLiquify(ctx context.Context, options osbClient.CreateLiquifyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLiquifyRequest()
	if options.BrushPressure != nil {
		body.SetBrushPressure(*options.BrushPressure)
	}
	if options.BrushSize != nil {
		body.SetBrushSize(*options.BrushSize)
	}
	if options.DistortionDisplayQuality != nil {
		body.SetDistortionDisplayQuality(*options.DistortionDisplayQuality)
	}
	if options.DistortionMeshOffset != nil {
		body.SetDistortionMeshOffset(*options.DistortionMeshOffset)
	}
	if options.DistortionPercentage != nil {
		body.SetDistortionPercentage(*options.DistortionPercentage)
	}
	if options.FreezeAreaMask != nil {
		body.SetFreezeAreaMask(*options.FreezeAreaMask)
	}
	if options.MeshColor != nil {
		body.SetMeshColor(*options.MeshColor)
	}
	if options.MeshSize != nil {
		body.SetMeshSize(*options.MeshSize)
	}
	if options.ReconstructionMode != nil {
		body.SetReconstructionMode(*options.ReconstructionMode)
	}
	if options.Tool != nil {
		body.SetTool(*options.Tool)
	}
	if options.TurbulentJitter != nil {
		body.SetTurbulentJitter(*options.TurbulentJitter)
	}
	if options.ViewFreezeAreaMask != nil {
		body.SetViewFreezeAreaMask(*options.ViewFreezeAreaMask)
	}
	if options.ViewMesh != nil {
		body.SetViewMesh(*options.ViewMesh)
	}
	return c.api().CreateLiquify(ctx).CreateLiquifyRequest(*body).Execute()
}

// CreateMagnify: Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Magnify` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateMagnify(ctx context.Context, options osbClient.CreateMagnifyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateMagnifyRequest()
	if options.BlendingMode != nil {
		body.SetBlendingMode(*options.BlendingMode)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Feather != nil {
		body.SetFeather(*options.Feather)
	}
	if options.Link != nil {
		body.SetLink(*options.Link)
	}
	if options.Magnification != nil {
		body.SetMagnification(*options.Magnification)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.ResizeLayer != nil {
		body.SetResizeLayer(*options.ResizeLayer)
	}
	if options.Scaling != nil {
		body.SetScaling(*options.Scaling)
	}
	if options.Shape != nil {
		body.SetShape(*options.Shape)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	return c.api().CreateMagnify(ctx).CreateMagnifyRequest(*body).Execute()
}

// CreateMeshWarp: Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Mesh Warp` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateMeshWarp(ctx context.Context, options osbClient.CreateMeshWarpOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateMeshWarpRequest()
	if options.Columns != nil {
		body.SetColumns(*options.Columns)
	}
	if options.Quality != nil {
		body.SetQuality(*options.Quality)
	}
	if options.Rows != nil {
		body.SetRows(*options.Rows)
	}
	return c.api().CreateMeshWarp(ctx).CreateMeshWarpRequest(*body).Execute()
}

// CreateMirror: Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Mirror` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateMirror(ctx context.Context, options osbClient.CreateMirrorOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateMirrorRequest()
	if options.Angle != nil {
		body.SetAngle(*options.Angle)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	return c.api().CreateMirror(ctx).CreateMirrorRequest(*body).Execute()
}

// CreateOffset: Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Offset` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateOffset(ctx context.Context, options osbClient.CreateOffsetOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateOffsetRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.Shift != nil {
		body.SetShift(*options.Shift)
	}
	return c.api().CreateOffset(ctx).CreateOffsetRequest(*body).Execute()
}

// CreateOpticsCompensation: Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Optics Compensation` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateOpticsCompensation(ctx context.Context, options osbClient.CreateOpticsCompensationOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateOpticsCompensationRequest()
	if options.FieldOfView != nil {
		body.SetFieldOfView(*options.FieldOfView)
	}
	if options.FovOrientation != nil {
		body.SetFovOrientation(*options.FovOrientation)
	}
	if options.OptimalPixels != nil {
		body.SetOptimalPixels(*options.OptimalPixels)
	}
	if options.Resize != nil {
		body.SetResize(*options.Resize)
	}
	if options.ReverseLensDistortion != nil {
		body.SetReverseLensDistortion(*options.ReverseLensDistortion)
	}
	if options.ViewCenter != nil {
		body.SetViewCenter(*options.ViewCenter)
	}
	return c.api().CreateOpticsCompensation(ctx).CreateOpticsCompensationRequest(*body).Execute()
}

// CreateOrganicDisplacement: Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Organic Displacement` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateOrganicDisplacement(ctx context.Context, options osbClient.CreateOrganicDisplacementOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateOrganicDisplacementRequest()
	if options.Ambient != nil {
		body.SetAmbient(*options.Ambient)
	}
	if options.BlobLayer != nil {
		body.SetBlobLayer(*options.BlobLayer)
	}
	if options.CutAway != nil {
		body.SetCutAway(*options.CutAway)
	}
	if options.Diffuse != nil {
		body.SetDiffuse(*options.Diffuse)
	}
	if options.LightColor != nil {
		body.SetLightColor(*options.LightColor)
	}
	if options.LightDirection != nil {
		body.SetLightDirection(*options.LightDirection)
	}
	if options.LightHeight != nil {
		body.SetLightHeight(*options.LightHeight)
	}
	if options.LightIntensity != nil {
		body.SetLightIntensity(*options.LightIntensity)
	}
	if options.LightPosition != nil {
		body.SetLightPosition(*options.LightPosition)
	}
	if options.LightType != nil {
		body.SetLightType(*options.LightType)
	}
	if options.Metal != nil {
		body.SetMetal(*options.Metal)
	}
	if options.Property != nil {
		body.SetProperty(*options.Property)
	}
	if options.Roughness != nil {
		body.SetRoughness(*options.Roughness)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	if options.Specular != nil {
		body.SetSpecular(*options.Specular)
	}
	if options.Using != nil {
		body.SetUsing(*options.Using)
	}
	return c.api().CreateOrganicDisplacement(ctx).CreateOrganicDisplacementRequest(*body).Execute()
}

// CreatePageCurl: Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Page Curl` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreatePageCurl(ctx context.Context, options osbClient.CreatePageCurlOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePageCurlRequest()
	if options.BackPage != nil {
		body.SetBackPage(*options.BackPage)
	}
	if options.BackPageOpacity != nil {
		body.SetBackPageOpacity(*options.BackPageOpacity)
	}
	if options.Controls != nil {
		body.SetControls(*options.Controls)
	}
	if options.FoldDirection != nil {
		body.SetFoldDirection(*options.FoldDirection)
	}
	if options.FoldPosition != nil {
		body.SetFoldPosition(*options.FoldPosition)
	}
	if options.FoldRadius != nil {
		body.SetFoldRadius(*options.FoldRadius)
	}
	if options.LightDirection != nil {
		body.SetLightDirection(*options.LightDirection)
	}
	if options.PaperColor != nil {
		body.SetPaperColor(*options.PaperColor)
	}
	if options.Render != nil {
		body.SetRender(*options.Render)
	}
	return c.api().CreatePageCurl(ctx).CreatePageCurlRequest(*body).Execute()
}

// CreatePerspectivePin: Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Perspective Pin` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreatePerspectivePin(ctx context.Context, options osbClient.CreatePerspectivePinOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePerspectivePinRequest()
	if options.BottomLeft != nil {
		body.SetBottomLeft(*options.BottomLeft)
	}
	if options.BottomRight != nil {
		body.SetBottomRight(*options.BottomRight)
	}
	if options.ExpandBottom != nil {
		body.SetExpandBottom(*options.ExpandBottom)
	}
	if options.ExpandLeft != nil {
		body.SetExpandLeft(*options.ExpandLeft)
	}
	if options.ExpandRight != nil {
		body.SetExpandRight(*options.ExpandRight)
	}
	if options.ExpandTop != nil {
		body.SetExpandTop(*options.ExpandTop)
	}
	if options.Perspective != nil {
		body.SetPerspective(*options.Perspective)
	}
	if options.TopLeft != nil {
		body.SetTopLeft(*options.TopLeft)
	}
	if options.TopRight != nil {
		body.SetTopRight(*options.TopRight)
	}
	if options.Unstretch != nil {
		body.SetUnstretch(*options.Unstretch)
	}
	return c.api().CreatePerspectivePin(ctx).CreatePerspectivePinRequest(*body).Execute()
}

// CreatePolarCoordinates: Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Polar Coordinates` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreatePolarCoordinates(ctx context.Context, options osbClient.CreatePolarCoordinatesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePolarCoordinatesRequest()
	if options.Conversion != nil {
		body.SetConversion(*options.Conversion)
	}
	if options.Interpolation != nil {
		body.SetInterpolation(*options.Interpolation)
	}
	return c.api().CreatePolarCoordinates(ctx).CreatePolarCoordinatesRequest(*body).Execute()
}

// CreatePulsedRipple: Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Pulsed Ripple` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreatePulsedRipple(ctx context.Context, options osbClient.CreatePulsedRippleOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePulsedRippleRequest()
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.PulseLevel != nil {
		body.SetPulseLevel(*options.PulseLevel)
	}
	if options.RenderBump != nil {
		body.SetRenderBump(*options.RenderBump)
	}
	if options.TimeSpan != nil {
		body.SetTimeSpan(*options.TimeSpan)
	}
	return c.api().CreatePulsedRipple(ctx).CreatePulsedRippleRequest(*body).Execute()
}

// CreatePuppet: Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Puppet` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreatePuppet(ctx context.Context, options osbClient.CreatePuppetOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePuppetRequest()
	if options.Refinement != nil {
		body.SetRefinement(*options.Refinement)
	}
	return c.api().CreatePuppet(ctx).CreatePuppetRequest(*body).Execute()
}

// CreateReshape: Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Reshape` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateReshape(ctx context.Context, options osbClient.CreateReshapeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateReshapeRequest()
	if options.BoundaryMask != nil {
		body.SetBoundaryMask(*options.BoundaryMask)
	}
	if options.DestinationMask != nil {
		body.SetDestinationMask(*options.DestinationMask)
	}
	if options.Elasticity != nil {
		body.SetElasticity(*options.Elasticity)
	}
	if options.Interpolation != nil {
		body.SetInterpolation(*options.Interpolation)
	}
	if options.Percent != nil {
		body.SetPercent(*options.Percent)
	}
	if options.SourceMask != nil {
		body.SetSourceMask(*options.SourceMask)
	}
	return c.api().CreateReshape(ctx).CreateReshapeRequest(*body).Execute()
}

// CreateRipple: Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Ripple` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateRipple(ctx context.Context, options osbClient.CreateRippleOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRippleRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Conversion != nil {
		body.SetConversion(*options.Conversion)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.Speed != nil {
		body.SetSpeed(*options.Speed)
	}
	if options.WaveHeight != nil {
		body.SetWaveHeight(*options.WaveHeight)
	}
	if options.WaveWidth != nil {
		body.SetWaveWidth(*options.WaveWidth)
	}
	return c.api().CreateRipple(ctx).CreateRippleRequest(*body).Execute()
}

// CreateRollingShutterRepair: Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Rolling Shutter Repair` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateRollingShutterRepair(ctx context.Context, options osbClient.CreateRollingShutterRepairOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRollingShutterRepairRequest()
	if options.AdvancedDetailedAnalysis != nil {
		body.SetAdvancedDetailedAnalysis(*options.AdvancedDetailedAnalysis)
	}
	if options.AdvancedMethod != nil {
		body.SetAdvancedMethod(*options.AdvancedMethod)
	}
	if options.AdvancedPixelMotionDetail != nil {
		body.SetAdvancedPixelMotionDetail(*options.AdvancedPixelMotionDetail)
	}
	if options.RollingShutterRate != nil {
		body.SetRollingShutterRate(*options.RollingShutterRate)
	}
	if options.ScanDirection != nil {
		body.SetScanDirection(*options.ScanDirection)
	}
	return c.api().CreateRollingShutterRepair(ctx).CreateRollingShutterRepairRequest(*body).Execute()
}

// CreateScaledTiles: Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Scaled Tiles` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateScaledTiles(ctx context.Context, options osbClient.CreateScaledTilesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateScaledTilesRequest()
	if options.BlendWithOriginal != nil {
		body.SetBlendWithOriginal(*options.BlendWithOriginal)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	return c.api().CreateScaledTiles(ctx).CreateScaledTilesRequest(*body).Execute()
}

// CreateSlant: Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Slant` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateSlant(ctx context.Context, options osbClient.CreateSlantOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSlantRequest()
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Floor != nil {
		body.SetFloor(*options.Floor)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.SetColor != nil {
		body.SetSetColorValue(*options.SetColor)
	}
	if options.Slant != nil {
		body.SetSlant(*options.Slant)
	}
	if options.Stretching != nil {
		body.SetStretching(*options.Stretching)
	}
	return c.api().CreateSlant(ctx).CreateSlantRequest(*body).Execute()
}

// CreateSmear: Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Smear` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateSmear(ctx context.Context, options osbClient.CreateSmearOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSmearRequest()
	if options.BoundaryMask != nil {
		body.SetBoundaryMask(*options.BoundaryMask)
	}
	if options.Elasticity != nil {
		body.SetElasticity(*options.Elasticity)
	}
	if options.Interpolation != nil {
		body.SetInterpolation(*options.Interpolation)
	}
	if options.MaskOffset != nil {
		body.SetMaskOffset(*options.MaskOffset)
	}
	if options.MaskRotation != nil {
		body.SetMaskRotation(*options.MaskRotation)
	}
	if options.MaskScale != nil {
		body.SetMaskScale(*options.MaskScale)
	}
	if options.Percent != nil {
		body.SetPercent(*options.Percent)
	}
	if options.SourceMask != nil {
		body.SetSourceMask(*options.SourceMask)
	}
	return c.api().CreateSmear(ctx).CreateSmearRequest(*body).Execute()
}

// CreateSpherize: Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Spherize` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateSpherize(ctx context.Context, options osbClient.CreateSpherizeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSpherizeRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	return c.api().CreateSpherize(ctx).CreateSpherizeRequest(*body).Execute()
}

// CreateSplitWarp: Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Split Warp` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateSplitWarp(ctx context.Context, options osbClient.CreateSplitWarpOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSplitWarpRequest()
	if options.PointA != nil {
		body.SetPointA(*options.PointA)
	}
	if options.PointB != nil {
		body.SetPointB(*options.PointB)
	}
	if options.Split != nil {
		body.SetSplit(*options.Split)
	}
	return c.api().CreateSplitWarp(ctx).CreateSplitWarpRequest(*body).Execute()
}

// CreateTileGrid: Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Tile Grid` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateTileGrid(ctx context.Context, options osbClient.CreateTileGridOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTileGridRequest()
	if options.CutTiles != nil {
		body.SetCutTiles(*options.CutTiles)
	}
	if options.HorizontalScale != nil {
		body.SetHorizontalScale(*options.HorizontalScale)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.TileSize != nil {
		body.SetTileSize(*options.TileSize)
	}
	if options.VerticalScale != nil {
		body.SetVerticalScale(*options.VerticalScale)
	}
	return c.api().CreateTileGrid(ctx).CreateTileGridRequest(*body).Execute()
}

// CreateTransform: Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Transform` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateTransform(ctx context.Context, options osbClient.CreateTransformOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTransformRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.ScaleHeight != nil {
		body.SetScaleHeight(*options.ScaleHeight)
	}
	if options.ScaleWidth != nil {
		body.SetScaleWidth(*options.ScaleWidth)
	}
	if options.ShutterAngle != nil {
		body.SetShutterAngle(*options.ShutterAngle)
	}
	if options.Skew != nil {
		body.SetSkew(*options.Skew)
	}
	if options.SkewAxis != nil {
		body.SetSkewAxis(*options.SkewAxis)
	}
	if options.Uniform != nil {
		body.SetUniform(*options.Uniform)
	}
	if options.UseCompositionShutterAngle != nil {
		body.SetUseCompositionShutterAngle(*options.UseCompositionShutterAngle)
	}
	return c.api().CreateTransform(ctx).CreateTransformRequest(*body).Execute()
}

// CreateTurbulentDisplace: Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Turbulent Displace` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateTurbulentDisplace(ctx context.Context, options osbClient.CreateTurbulentDisplaceOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTurbulentDisplaceRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Antialiasing != nil {
		body.SetAntialiasing(*options.Antialiasing)
	}
	if options.Complexity != nil {
		body.SetComplexity(*options.Complexity)
	}
	if options.Displacement != nil {
		body.SetDisplacement(*options.Displacement)
	}
	if options.Evolution != nil {
		body.SetEvolution(*options.Evolution)
	}
	if options.EvolutionOptionsCycle != nil {
		body.SetEvolutionOptionsCycle(*options.EvolutionOptionsCycle)
	}
	if options.EvolutionOptionsCycleEvolution != nil {
		body.SetEvolutionOptionsCycleEvolution(*options.EvolutionOptionsCycleEvolution)
	}
	if options.EvolutionOptionsRandomSeed != nil {
		body.SetEvolutionOptionsRandomSeed(*options.EvolutionOptionsRandomSeed)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Pinning != nil {
		body.SetPinning(*options.Pinning)
	}
	if options.ResizeLayer != nil {
		body.SetResizeLayer(*options.ResizeLayer)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	return c.api().CreateTurbulentDisplace(ctx).CreateTurbulentDisplaceRequest(*body).Execute()
}

// CreateTwirl: Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Twirl` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateTwirl(ctx context.Context, options osbClient.CreateTwirlOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTwirlRequest()
	if options.Angle != nil {
		body.SetAngle(*options.Angle)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	return c.api().CreateTwirl(ctx).CreateTwirlRequest(*body).Execute()
}

// CreateTwirlLegacy: Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Twirl (Legacy)` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateTwirlLegacy(ctx context.Context, options osbClient.CreateTwirlLegacyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTwirlLegacyRequest()
	if options.Angle != nil {
		body.SetAngle(*options.Angle)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	return c.api().CreateTwirlLegacy(ctx).CreateTwirlLegacyRequest(*body).Execute()
}

// CreateTwoPointBend: Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Two-Point Bend` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateTwoPointBend(ctx context.Context, options osbClient.CreateTwoPointBendOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTwoPointBendRequest()
	if options.Bend != nil {
		body.SetBend(*options.Bend)
	}
	if options.Distort != nil {
		body.SetDistort(*options.Distort)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.RenderPrestart != nil {
		body.SetRenderPrestart(*options.RenderPrestart)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	return c.api().CreateTwoPointBend(ctx).CreateTwoPointBendRequest(*body).Execute()
}

// CreateWarp: Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Warp` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateWarp(ctx context.Context, options osbClient.CreateWarpOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateWarpRequest()
	if options.Bend != nil {
		body.SetBend(*options.Bend)
	}
	if options.HorizontalDistortion != nil {
		body.SetHorizontalDistortion(*options.HorizontalDistortion)
	}
	if options.VerticalDistortion != nil {
		body.SetVerticalDistortion(*options.VerticalDistortion)
	}
	if options.WarpAxis != nil {
		body.SetWarpAxis(*options.WarpAxis)
	}
	if options.WarpStyle != nil {
		body.SetWarpStyle(*options.WarpStyle)
	}
	return c.api().CreateWarp(ctx).CreateWarpRequest(*body).Execute()
}

// CreateWarpStabilizer: Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Warp Stabilizer` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateWarpStabilizer(ctx context.Context, options osbClient.CreateWarpStabilizerOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateWarpStabilizerRequest()
	if options.AdvancedAutoDeletePoints != nil {
		body.SetAdvancedAutoDeletePoints(*options.AdvancedAutoDeletePoints)
	}
	if options.AdvancedCropLessSmoothMore != nil {
		body.SetAdvancedCropLessSmoothMore(*options.AdvancedCropLessSmoothMore)
	}
	if options.AdvancedDetailedAnalysis != nil {
		body.SetAdvancedDetailedAnalysis(*options.AdvancedDetailedAnalysis)
	}
	if options.AdvancedEdgeCroppingBottom != nil {
		body.SetAdvancedEdgeCroppingBottom(*options.AdvancedEdgeCroppingBottom)
	}
	if options.AdvancedEdgeCroppingLeft != nil {
		body.SetAdvancedEdgeCroppingLeft(*options.AdvancedEdgeCroppingLeft)
	}
	if options.AdvancedEdgeCroppingRight != nil {
		body.SetAdvancedEdgeCroppingRight(*options.AdvancedEdgeCroppingRight)
	}
	if options.AdvancedEdgeCroppingTop != nil {
		body.SetAdvancedEdgeCroppingTop(*options.AdvancedEdgeCroppingTop)
	}
	if options.AdvancedFastAnalysis != nil {
		body.SetAdvancedFastAnalysis(*options.AdvancedFastAnalysis)
	}
	if options.AdvancedHideWarningBanner != nil {
		body.SetAdvancedHideWarningBanner(*options.AdvancedHideWarningBanner)
	}
	if options.AdvancedObjective != nil {
		body.SetAdvancedObjective(*options.AdvancedObjective)
	}
	if options.AdvancedRollingShutterRipple != nil {
		body.SetAdvancedRollingShutterRipple(*options.AdvancedRollingShutterRipple)
	}
	if options.AdvancedShowTrackPoints != nil {
		body.SetAdvancedShowTrackPoints(*options.AdvancedShowTrackPoints)
	}
	if options.AdvancedSynthesizeEdgeFeather != nil {
		body.SetAdvancedSynthesizeEdgeFeather(*options.AdvancedSynthesizeEdgeFeather)
	}
	if options.AdvancedSynthesizeInputRange != nil {
		body.SetAdvancedSynthesizeInputRange(*options.AdvancedSynthesizeInputRange)
	}
	if options.AdvancedTargetLayer != nil {
		body.SetAdvancedTargetLayer(*options.AdvancedTargetLayer)
	}
	if options.AdvancedTrackPointSize != nil {
		body.SetAdvancedTrackPointSize(*options.AdvancedTrackPointSize)
	}
	if options.BordersAdditionalScale != nil {
		body.SetBordersAdditionalScale(*options.BordersAdditionalScale)
	}
	if options.BordersAutoScaleActionSafeMargin != nil {
		body.SetBordersAutoScaleActionSafeMargin(*options.BordersAutoScaleActionSafeMargin)
	}
	if options.BordersAutoScaleMaximumScale != nil {
		body.SetBordersAutoScaleMaximumScale(*options.BordersAutoScaleMaximumScale)
	}
	if options.BordersFraming != nil {
		body.SetBordersFraming(*options.BordersFraming)
	}
	if options.StabilizationMethod != nil {
		body.SetStabilizationMethod(*options.StabilizationMethod)
	}
	if options.StabilizationPreserveScale != nil {
		body.SetStabilizationPreserveScale(*options.StabilizationPreserveScale)
	}
	if options.StabilizationResult != nil {
		body.SetStabilizationResult(*options.StabilizationResult)
	}
	if options.StabilizationSmoothness != nil {
		body.SetStabilizationSmoothness(*options.StabilizationSmoothness)
	}
	return c.api().CreateWarpStabilizer(ctx).CreateWarpStabilizerRequest(*body).Execute()
}

// CreateWaveWarp: Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Wave Warp` Distort effect.
//
// returns: The configured effect model
func (c distortEffectsBase) CreateWaveWarp(ctx context.Context, options osbClient.CreateWaveWarpOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateWaveWarpRequest()
	if options.Antialiasing != nil {
		body.SetAntialiasing(*options.Antialiasing)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.Pinning != nil {
		body.SetPinning(*options.Pinning)
	}
	if options.Speed != nil {
		body.SetSpeed(*options.Speed)
	}
	if options.WaveType != nil {
		body.SetWaveType(*options.WaveType)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api().CreateWaveWarp(ctx).CreateWaveWarpRequest(*body).Execute()
}
