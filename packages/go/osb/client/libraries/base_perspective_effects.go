package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// perspectiveEffectsBase is the stateless generated base client for PerspectiveEffects.
type perspectiveEffectsBase struct{}

// api returns the generated PerspectiveEffects service bound to the shared stateless native bridge.
func (c perspectiveEffectsBase) api() *osb.PerspectiveEffectsService {
	return osb.StatelessAPI().PerspectiveEffectsAPI
}

// Create3DCameraTracker: Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `3D Camera Tracker` Perspective effect.
//
// returns: The configured effect model
func (c perspectiveEffectsBase) Create3DCameraTracker(ctx context.Context, options osbClient.Create3DCameraTrackerOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreate3DCameraTrackerRequest()
	if options.AdvancedAutoDeletePoints != nil {
		body.SetAdvancedAutoDeletePoints(*options.AdvancedAutoDeletePoints)
	}
	if options.AdvancedDetailedAnalysis != nil {
		body.SetAdvancedDetailedAnalysis(*options.AdvancedDetailedAnalysis)
	}
	if options.AdvancedHideWarningBanner != nil {
		body.SetAdvancedHideWarningBanner(*options.AdvancedHideWarningBanner)
	}
	if options.AdvancedLensDistortion != nil {
		body.SetAdvancedLensDistortion(*options.AdvancedLensDistortion)
	}
	if options.AdvancedSolveMethod != nil {
		body.SetAdvancedSolveMethod(*options.AdvancedSolveMethod)
	}
	if options.AdvancedUndistort != nil {
		body.SetAdvancedUndistort(*options.AdvancedUndistort)
	}
	if options.HorizontalAngleOfView != nil {
		body.SetHorizontalAngleOfView(*options.HorizontalAngleOfView)
	}
	if options.RenderTrackPoints != nil {
		body.SetRenderTrackPoints(*options.RenderTrackPoints)
	}
	if options.ShotType != nil {
		body.SetShotType(*options.ShotType)
	}
	if options.ShowTrackPoints != nil {
		body.SetShowTrackPoints(*options.ShowTrackPoints)
	}
	if options.TargetSize != nil {
		body.SetTargetSize(*options.TargetSize)
	}
	if options.TrackPointSize != nil {
		body.SetTrackPointSize(*options.TrackPointSize)
	}
	return c.api().Create3DCameraTracker(ctx).Create3DCameraTrackerRequest(*body).Execute()
}

// Create3DGlasses: Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `3D Glasses` Perspective effect.
//
// returns: The configured effect model
func (c perspectiveEffectsBase) Create3DGlasses(ctx context.Context, options osbClient.Create3DGlassesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreate3DGlassesRequest()
	if options.Balance != nil {
		body.SetBalance(*options.Balance)
	}
	if options.LeftRightSwap != nil {
		body.SetLeftRightSwap(*options.LeftRightSwap)
	}
	if options.LeftView != nil {
		body.SetLeftView(*options.LeftView)
	}
	if options.RightView != nil {
		body.SetRightView(*options.RightView)
	}
	if options.SceneConvergence != nil {
		body.SetSceneConvergence(*options.SceneConvergence)
	}
	if options.Units != nil {
		body.SetUnits(*options.Units)
	}
	if options.VerticalAlignment != nil {
		body.SetVerticalAlignment(*options.VerticalAlignment)
	}
	if options.View3d != nil {
		body.SetView3d(*options.View3d)
	}
	return c.api().Create3DGlasses(ctx).Create3DGlassesRequest(*body).Execute()
}

// CreateBevelAlpha: Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Bevel Alpha` Perspective effect.
//
// returns: The configured effect model
func (c perspectiveEffectsBase) CreateBevelAlpha(ctx context.Context, options osbClient.CreateBevelAlphaOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBevelAlphaRequest()
	if options.EdgeThickness != nil {
		body.SetEdgeThickness(*options.EdgeThickness)
	}
	if options.LightAngle != nil {
		body.SetLightAngle(*options.LightAngle)
	}
	if options.LightColor != nil {
		body.SetLightColor(*options.LightColor)
	}
	if options.LightIntensity != nil {
		body.SetLightIntensity(*options.LightIntensity)
	}
	return c.api().CreateBevelAlpha(ctx).CreateBevelAlphaRequest(*body).Execute()
}

// CreateBevelEdges: Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Bevel Edges` Perspective effect.
//
// returns: The configured effect model
func (c perspectiveEffectsBase) CreateBevelEdges(ctx context.Context, options osbClient.CreateBevelEdgesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBevelEdgesRequest()
	if options.EdgeThickness != nil {
		body.SetEdgeThickness(*options.EdgeThickness)
	}
	if options.LightAngle != nil {
		body.SetLightAngle(*options.LightAngle)
	}
	if options.LightColor != nil {
		body.SetLightColor(*options.LightColor)
	}
	if options.LightIntensity != nil {
		body.SetLightIntensity(*options.LightIntensity)
	}
	return c.api().CreateBevelEdges(ctx).CreateBevelEdgesRequest(*body).Execute()
}

// CreateCylinderWrap: Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Cylinder Wrap` Perspective effect.
//
// returns: The configured effect model
func (c perspectiveEffectsBase) CreateCylinderWrap(ctx context.Context, options osbClient.CreateCylinderWrapOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCylinderWrapRequest()
	if options.Ambient != nil {
		body.SetAmbient(*options.Ambient)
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
	if options.Metal != nil {
		body.SetMetal(*options.Metal)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.PositionZ != nil {
		body.SetPositionZ(*options.PositionZ)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.Render != nil {
		body.SetRender(*options.Render)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.RotationOrder != nil {
		body.SetRotationOrder(*options.RotationOrder)
	}
	if options.RotationX != nil {
		body.SetRotationX(*options.RotationX)
	}
	if options.RotationY != nil {
		body.SetRotationY(*options.RotationY)
	}
	if options.RotationZ != nil {
		body.SetRotationZ(*options.RotationZ)
	}
	if options.Roughness != nil {
		body.SetRoughness(*options.Roughness)
	}
	if options.Specular != nil {
		body.SetSpecular(*options.Specular)
	}
	return c.api().CreateCylinderWrap(ctx).CreateCylinderWrapRequest(*body).Execute()
}

// CreateDropShadow: Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Drop Shadow` Perspective effect.
//
// returns: The configured effect model
func (c perspectiveEffectsBase) CreateDropShadow(ctx context.Context, options osbClient.CreateDropShadowOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDropShadowRequest()
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Distance != nil {
		body.SetDistance(*options.Distance)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.ShadowOnly != nil {
		body.SetShadowOnly(*options.ShadowOnly)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	return c.api().CreateDropShadow(ctx).CreateDropShadowRequest(*body).Execute()
}

// CreateEnvironmentMap: Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Environment Map` Perspective effect.
//
// returns: The configured effect model
func (c perspectiveEffectsBase) CreateEnvironmentMap(ctx context.Context, options osbClient.CreateEnvironmentMapOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateEnvironmentMapRequest()
	if options.Environment != nil {
		body.SetEnvironment(*options.Environment)
	}
	if options.FilterEnvironment != nil {
		body.SetFilterEnvironment(*options.FilterEnvironment)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.HorizontalPan != nil {
		body.SetHorizontalPan(*options.HorizontalPan)
	}
	if options.Mapping != nil {
		body.SetMapping(*options.Mapping)
	}
	return c.api().CreateEnvironmentMap(ctx).CreateEnvironmentMapRequest(*body).Execute()
}

// CreateRadialShadow: Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Radial Shadow` Perspective effect.
//
// returns: The configured effect model
func (c perspectiveEffectsBase) CreateRadialShadow(ctx context.Context, options osbClient.CreateRadialShadowOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRadialShadowRequest()
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.ColorInfluence != nil {
		body.SetColorInfluence(*options.ColorInfluence)
	}
	if options.LightSource != nil {
		body.SetLightSource(*options.LightSource)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.ProjectionDistance != nil {
		body.SetProjectionDistance(*options.ProjectionDistance)
	}
	if options.Render != nil {
		body.SetRender(*options.Render)
	}
	if options.ResizeLayer != nil {
		body.SetResizeLayer(*options.ResizeLayer)
	}
	if options.ShadowOnly != nil {
		body.SetShadowOnly(*options.ShadowOnly)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	return c.api().CreateRadialShadow(ctx).CreateRadialShadowRequest(*body).Execute()
}

// CreateSphereWrap: Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Sphere Wrap` Perspective effect.
//
// returns: The configured effect model
func (c perspectiveEffectsBase) CreateSphereWrap(ctx context.Context, options osbClient.CreateSphereWrapOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSphereWrapRequest()
	if options.Ambient != nil {
		body.SetAmbient(*options.Ambient)
	}
	if options.Diffuse != nil {
		body.SetDiffuse(*options.Diffuse)
	}
	if options.InternalShadows != nil {
		body.SetInternalShadows(*options.InternalShadows)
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
	if options.Metal != nil {
		body.SetMetal(*options.Metal)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.ReflectionMap != nil {
		body.SetReflectionMap(*options.ReflectionMap)
	}
	if options.Reflective != nil {
		body.SetReflective(*options.Reflective)
	}
	if options.Render != nil {
		body.SetRender(*options.Render)
	}
	if options.RotationOrder != nil {
		body.SetRotationOrder(*options.RotationOrder)
	}
	if options.RotationX != nil {
		body.SetRotationX(*options.RotationX)
	}
	if options.RotationY != nil {
		body.SetRotationY(*options.RotationY)
	}
	if options.RotationZ != nil {
		body.SetRotationZ(*options.RotationZ)
	}
	if options.Roughness != nil {
		body.SetRoughness(*options.Roughness)
	}
	if options.Specular != nil {
		body.SetSpecular(*options.Specular)
	}
	if options.TransparencyFalloff != nil {
		body.SetTransparencyFalloff(*options.TransparencyFalloff)
	}
	return c.api().CreateSphereWrap(ctx).CreateSphereWrapRequest(*body).Execute()
}

// CreateSurfaceSpotlight: Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Surface Spotlight` Perspective effect.
//
// returns: The configured effect model
func (c perspectiveEffectsBase) CreateSurfaceSpotlight(ctx context.Context, options osbClient.CreateSurfaceSpotlightOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSurfaceSpotlightRequest()
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.ConeAngle != nil {
		body.SetConeAngle(*options.ConeAngle)
	}
	if options.EdgeSoftness != nil {
		body.SetEdgeSoftness(*options.EdgeSoftness)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.GelLayer != nil {
		body.SetGelLayer(*options.GelLayer)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.Intensity != nil {
		body.SetIntensity(*options.Intensity)
	}
	if options.Render != nil {
		body.SetRender(*options.Render)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	return c.api().CreateSurfaceSpotlight(ctx).CreateSurfaceSpotlightRequest(*body).Execute()
}
