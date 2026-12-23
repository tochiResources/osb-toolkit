package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// stylizeEffectsBase is the stateless generated base client for StylizeEffects.
type stylizeEffectsBase struct{}

// api returns the generated StylizeEffects service bound to the shared stateless native bridge.
func (c stylizeEffectsBase) api() *osb.StylizeEffectsService {
	return osb.StatelessAPI().StylizeEffectsAPI
}

// CreateBlockReveal: Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Block Reveal` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateBlockReveal(ctx context.Context, options osbClient.CreateBlockRevealOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBlockRevealRequest()
	if options.Bilinear != nil {
		body.SetBilinear(*options.Bilinear)
	}
	if options.Completion != nil {
		body.SetCompletion(*options.Completion)
	}
	if options.Scanlines != nil {
		body.SetScanlines(*options.Scanlines)
	}
	if options.Scans != nil {
		body.SetScans(*options.Scans)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartCleared != nil {
		body.SetStartCleared(*options.StartCleared)
	}
	return c.api().CreateBlockReveal(ctx).CreateBlockRevealRequest(*body).Execute()
}

// CreateBrushStrokes: Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Brush Strokes` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateBrushStrokes(ctx context.Context, options osbClient.CreateBrushStrokesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBrushStrokesRequest()
	if options.BlendWithOriginal != nil {
		body.SetBlendWithOriginal(*options.BlendWithOriginal)
	}
	if options.BrushSize != nil {
		body.SetBrushSize(*options.BrushSize)
	}
	if options.PaintSurface != nil {
		body.SetPaintSurface(*options.PaintSurface)
	}
	if options.StrokeAngle != nil {
		body.SetStrokeAngle(*options.StrokeAngle)
	}
	if options.StrokeDensity != nil {
		body.SetStrokeDensity(*options.StrokeDensity)
	}
	if options.StrokeLength != nil {
		body.SetStrokeLength(*options.StrokeLength)
	}
	if options.StrokeRandomness != nil {
		body.SetStrokeRandomness(*options.StrokeRandomness)
	}
	return c.api().CreateBrushStrokes(ctx).CreateBrushStrokesRequest(*body).Execute()
}

// CreateCartoon: Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Cartoon` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateCartoon(ctx context.Context, options osbClient.CreateCartoonOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCartoonRequest()
	if options.AdvancedEdgeBlackLevel != nil {
		body.SetAdvancedEdgeBlackLevel(*options.AdvancedEdgeBlackLevel)
	}
	if options.AdvancedEdgeContrast != nil {
		body.SetAdvancedEdgeContrast(*options.AdvancedEdgeContrast)
	}
	if options.AdvancedEdgeEnhancement != nil {
		body.SetAdvancedEdgeEnhancement(*options.AdvancedEdgeEnhancement)
	}
	if options.DetailRadius != nil {
		body.SetDetailRadius(*options.DetailRadius)
	}
	if options.DetailThreshold != nil {
		body.SetDetailThreshold(*options.DetailThreshold)
	}
	if options.EdgeEdgeOpacity != nil {
		body.SetEdgeEdgeOpacity(*options.EdgeEdgeOpacity)
	}
	if options.EdgeEdgeSoftness != nil {
		body.SetEdgeEdgeSoftness(*options.EdgeEdgeSoftness)
	}
	if options.EdgeEdgeThreshold != nil {
		body.SetEdgeEdgeThreshold(*options.EdgeEdgeThreshold)
	}
	if options.EdgeEdgeWidth != nil {
		body.SetEdgeEdgeWidth(*options.EdgeEdgeWidth)
	}
	if options.FillShadingSmoothness != nil {
		body.SetFillShadingSmoothness(*options.FillShadingSmoothness)
	}
	if options.FillShadingSteps != nil {
		body.SetFillShadingSteps(*options.FillShadingSteps)
	}
	if options.Render != nil {
		body.SetRender(*options.Render)
	}
	return c.api().CreateCartoon(ctx).CreateCartoonRequest(*body).Execute()
}

// CreateChannelThreshold: Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Channel Threshold` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateChannelThreshold(ctx context.Context, options osbClient.CreateChannelThresholdOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateChannelThresholdRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	return c.api().CreateChannelThreshold(ctx).CreateChannelThresholdRequest(*body).Execute()
}

// CreateColorEmboss: Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Emboss` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateColorEmboss(ctx context.Context, options osbClient.CreateColorEmbossOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorEmbossRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.Contrast != nil {
		body.SetContrast(*options.Contrast)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Relief != nil {
		body.SetRelief(*options.Relief)
	}
	return c.api().CreateColorEmboss(ctx).CreateColorEmbossRequest(*body).Execute()
}

// CreateEdgeTileRepeat: Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Edge Tile Repeat` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateEdgeTileRepeat(ctx context.Context, options osbClient.CreateEdgeTileRepeatOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateEdgeTileRepeatRequest()
	if options.BlendBorders != nil {
		body.SetBlendBorders(*options.BlendBorders)
	}
	if options.ExpandDown != nil {
		body.SetExpandDown(*options.ExpandDown)
	}
	if options.ExpandLeft != nil {
		body.SetExpandLeft(*options.ExpandLeft)
	}
	if options.ExpandRight != nil {
		body.SetExpandRight(*options.ExpandRight)
	}
	if options.ExpandUp != nil {
		body.SetExpandUp(*options.ExpandUp)
	}
	if options.Tiling != nil {
		body.SetTiling(*options.Tiling)
	}
	return c.api().CreateEdgeTileRepeat(ctx).CreateEdgeTileRepeatRequest(*body).Execute()
}

// CreateEmboss: Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Emboss` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateEmboss(ctx context.Context, options osbClient.CreateEmbossOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateEmbossRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.Contrast != nil {
		body.SetContrast(*options.Contrast)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Relief != nil {
		body.SetRelief(*options.Relief)
	}
	return c.api().CreateEmboss(ctx).CreateEmbossRequest(*body).Execute()
}

// CreateFilmBurn: Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Film Burn` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateFilmBurn(ctx context.Context, options osbClient.CreateFilmBurnOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFilmBurnRequest()
	if options.Burn != nil {
		body.SetBurn(*options.Burn)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	return c.api().CreateFilmBurn(ctx).CreateFilmBurnRequest(*body).Execute()
}

// CreateFindEdges: Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Find Edges` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateFindEdges(ctx context.Context, options osbClient.CreateFindEdgesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFindEdgesRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	return c.api().CreateFindEdges(ctx).CreateFindEdgesRequest(*body).Execute()
}

// CreateGlassRelief: Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Glass Relief` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateGlassRelief(ctx context.Context, options osbClient.CreateGlassReliefOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGlassReliefRequest()
	if options.Ambient != nil {
		body.SetAmbient(*options.Ambient)
	}
	if options.BumpMap != nil {
		body.SetBumpMap(*options.BumpMap)
	}
	if options.Diffuse != nil {
		body.SetDiffuse(*options.Diffuse)
	}
	if options.Displacement != nil {
		body.SetDisplacement(*options.Displacement)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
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
	return c.api().CreateGlassRelief(ctx).CreateGlassReliefRequest(*body).Execute()
}

// CreateGlow: Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Glow` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateGlow(ctx context.Context, options osbClient.CreateGlowOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGlowRequest()
	if options.AbMidpoint != nil {
		body.SetAbMidpoint(*options.AbMidpoint)
	}
	if options.Based != nil {
		body.SetBased(*options.Based)
	}
	if options.ColorA != nil {
		body.SetColorA(*options.ColorA)
	}
	if options.ColorB != nil {
		body.SetColorB(*options.ColorB)
	}
	if options.ColorLooping != nil {
		body.SetColorLooping(*options.ColorLooping)
	}
	if options.ColorLoops != nil {
		body.SetColorLoops(*options.ColorLoops)
	}
	if options.ColorPhase != nil {
		body.SetColorPhase(*options.ColorPhase)
	}
	if options.Colors != nil {
		body.SetColors(*options.Colors)
	}
	if options.GlowDimensions != nil {
		body.SetGlowDimensions(*options.GlowDimensions)
	}
	if options.GlowOperation != nil {
		body.SetGlowOperation(*options.GlowOperation)
	}
	if options.Intensity != nil {
		body.SetIntensity(*options.Intensity)
	}
	if options.Operation != nil {
		body.SetOperation(*options.Operation)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	return c.api().CreateGlow(ctx).CreateGlowRequest(*body).Execute()
}

// CreateHexagonalTiles: Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Hexagonal Tiles` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateHexagonalTiles(ctx context.Context, options osbClient.CreateHexagonalTilesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateHexagonalTilesRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.LockCenterTile != nil {
		body.SetLockCenterTile(*options.LockCenterTile)
	}
	if options.Radius != nil {
		body.SetRadius(*options.Radius)
	}
	if options.Render != nil {
		body.SetRender(*options.Render)
	}
	if options.Rotate != nil {
		body.SetRotate(*options.Rotate)
	}
	if options.Smearing != nil {
		body.SetSmearing(*options.Smearing)
	}
	return c.api().CreateHexagonalTiles(ctx).CreateHexagonalTilesRequest(*body).Execute()
}

// CreateKaleidoscope: Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Kaleidoscope` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateKaleidoscope(ctx context.Context, options osbClient.CreateKaleidoscopeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateKaleidoscopeRequest()
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.FloatingCenter != nil {
		body.SetFloatingCenter(*options.FloatingCenter)
	}
	if options.Mirroring != nil {
		body.SetMirroring(*options.Mirroring)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	return c.api().CreateKaleidoscope(ctx).CreateKaleidoscopeRequest(*body).Execute()
}

// CreateMosaic: Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Mosaic` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateMosaic(ctx context.Context, options osbClient.CreateMosaicOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateMosaicRequest()
	if options.Horizontal != nil {
		body.SetHorizontal(*options.Horizontal)
	}
	if options.SharpColors != nil {
		body.SetSharpColors(*options.SharpColors)
	}
	if options.Vertical != nil {
		body.SetVertical(*options.Vertical)
	}
	return c.api().CreateMosaic(ctx).CreateMosaicRequest(*body).Execute()
}

// CreateMotionTile: Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Motion Tile` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateMotionTile(ctx context.Context, options osbClient.CreateMotionTileOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateMotionTileRequest()
	if options.HorizontalPhaseShift != nil {
		body.SetHorizontalPhaseShift(*options.HorizontalPhaseShift)
	}
	if options.MirrorEdges != nil {
		body.SetMirrorEdges(*options.MirrorEdges)
	}
	if options.OutputHeight != nil {
		body.SetOutputHeight(*options.OutputHeight)
	}
	if options.OutputWidth != nil {
		body.SetOutputWidth(*options.OutputWidth)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.TileCenter != nil {
		body.SetTileCenter(*options.TileCenter)
	}
	if options.TileHeight != nil {
		body.SetTileHeight(*options.TileHeight)
	}
	if options.TileWidth != nil {
		body.SetTileWidth(*options.TileWidth)
	}
	return c.api().CreateMotionTile(ctx).CreateMotionTileRequest(*body).Execute()
}

// CreatePaletteMap: Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Palette Map` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreatePaletteMap(ctx context.Context, options osbClient.CreatePaletteMapOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePaletteMapRequest()
	if options.ColorLoop != nil {
		body.SetColorLoop(*options.ColorLoop)
	}
	if options.FlowLayer != nil {
		body.SetFlowLayer(*options.FlowLayer)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.Property != nil {
		body.SetProperty(*options.Property)
	}
	if options.SampleA != nil {
		body.SetSampleA(*options.SampleA)
	}
	if options.SampleB != nil {
		body.SetSampleB(*options.SampleB)
	}
	if options.Smoothness != nil {
		body.SetSmoothness(*options.Smoothness)
	}
	return c.api().CreatePaletteMap(ctx).CreatePaletteMapRequest(*body).Execute()
}

// CreatePlasticShading: Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Plastic Shading` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreatePlasticShading(ctx context.Context, options osbClient.CreatePlasticShadingOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePlasticShadingRequest()
	if options.Ambient != nil {
		body.SetAmbient(*options.Ambient)
	}
	if options.AmbientLightColor != nil {
		body.SetAmbientLightColor(*options.AmbientLightColor)
	}
	if options.BumpLayer != nil {
		body.SetBumpLayer(*options.BumpLayer)
	}
	if options.CutMax != nil {
		body.SetCutMax(*options.CutMax)
	}
	if options.CutMin != nil {
		body.SetCutMin(*options.CutMin)
	}
	if options.Diffuse != nil {
		body.SetDiffuse(*options.Diffuse)
	}
	if options.Dust != nil {
		body.SetDust(*options.Dust)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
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
	return c.api().CreatePlasticShading(ctx).CreatePlasticShadingRequest(*body).Execute()
}

// CreatePosterize: Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Posterize` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreatePosterize(ctx context.Context, options osbClient.CreatePosterizeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePosterizeRequest()
	if options.Level != nil {
		body.SetLevel(*options.Level)
	}
	return c.api().CreatePosterize(ctx).CreatePosterizeRequest(*body).Execute()
}

// CreateRGBThreshold: Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `RGB Threshold` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateRGBThreshold(ctx context.Context, options osbClient.CreateRGBThresholdOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRGBThresholdRequest()
	if options.Blend != nil {
		body.SetBlend(*options.Blend)
	}
	if options.BlueThreshold != nil {
		body.SetBlueThreshold(*options.BlueThreshold)
	}
	if options.GreenThreshold != nil {
		body.SetGreenThreshold(*options.GreenThreshold)
	}
	if options.InvertBlue != nil {
		body.SetInvertBlue(*options.InvertBlue)
	}
	if options.InvertGreen != nil {
		body.SetInvertGreen(*options.InvertGreen)
	}
	if options.InvertRed != nil {
		body.SetInvertRed(*options.InvertRed)
	}
	if options.RedThreshold != nil {
		body.SetRedThreshold(*options.RedThreshold)
	}
	return c.api().CreateRGBThreshold(ctx).CreateRGBThresholdRequest(*body).Execute()
}

// CreateRoughenEdges: Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Roughen Edges` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateRoughenEdges(ctx context.Context, options osbClient.CreateRoughenEdgesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRoughenEdgesRequest()
	if options.Border != nil {
		body.SetBorder(*options.Border)
	}
	if options.Complexity != nil {
		body.SetComplexity(*options.Complexity)
	}
	if options.EdgeColor != nil {
		body.SetEdgeColor(*options.EdgeColor)
	}
	if options.EdgeSharpness != nil {
		body.SetEdgeSharpness(*options.EdgeSharpness)
	}
	if options.EdgeType != nil {
		body.SetEdgeType(*options.EdgeType)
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
	if options.FractalInfluence != nil {
		body.SetFractalInfluence(*options.FractalInfluence)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Stretch != nil {
		body.SetStretch(*options.Stretch)
	}
	return c.api().CreateRoughenEdges(ctx).CreateRoughenEdgesRequest(*body).Execute()
}

// CreateScatter: Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Scatter` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateScatter(ctx context.Context, options osbClient.CreateScatterOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateScatterRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Grain != nil {
		body.SetGrain(*options.Grain)
	}
	if options.RandomizeEveryFrame != nil {
		body.SetRandomizeEveryFrame(*options.RandomizeEveryFrame)
	}
	return c.api().CreateScatter(ctx).CreateScatterRequest(*body).Execute()
}

// CreateStrobeLight: Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Strobe Light` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateStrobeLight(ctx context.Context, options osbClient.CreateStrobeLightOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateStrobeLightRequest()
	if options.BlendWithOriginal != nil {
		body.SetBlendWithOriginal(*options.BlendWithOriginal)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.RandomStrobeProbability != nil {
		body.SetRandomStrobeProbability(*options.RandomStrobeProbability)
	}
	if options.Strobe != nil {
		body.SetStrobe(*options.Strobe)
	}
	if options.StrobeColor != nil {
		body.SetStrobeColor(*options.StrobeColor)
	}
	if options.StrobeDuration != nil {
		body.SetStrobeDuration(*options.StrobeDuration)
	}
	if options.StrobeOperator != nil {
		body.SetStrobeOperator(*options.StrobeOperator)
	}
	if options.StrobePeriod != nil {
		body.SetStrobePeriod(*options.StrobePeriod)
	}
	return c.api().CreateStrobeLight(ctx).CreateStrobeLightRequest(*body).Execute()
}

// CreateTexturize: Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Texturize` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateTexturize(ctx context.Context, options osbClient.CreateTexturizeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateTexturizeRequest()
	if options.LightDirection != nil {
		body.SetLightDirection(*options.LightDirection)
	}
	if options.TextureContrast != nil {
		body.SetTextureContrast(*options.TextureContrast)
	}
	if options.TextureLayer != nil {
		body.SetTextureLayer(*options.TextureLayer)
	}
	if options.TexturePlacement != nil {
		body.SetTexturePlacement(*options.TexturePlacement)
	}
	return c.api().CreateTexturize(ctx).CreateTexturizeRequest(*body).Execute()
}

// CreateThreshold: Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Threshold` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateThreshold(ctx context.Context, options osbClient.CreateThresholdOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateThresholdRequest()
	if options.Level != nil {
		body.SetLevel(*options.Level)
	}
	return c.api().CreateThreshold(ctx).CreateThresholdRequest(*body).Execute()
}

// CreateVignette: Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Vignette` Stylize effect.
//
// returns: The configured effect model
func (c stylizeEffectsBase) CreateVignette(ctx context.Context, options osbClient.CreateVignetteOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateVignetteRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.AngleOfView != nil {
		body.SetAngleOfView(*options.AngleOfView)
	}
	if options.Center != nil {
		body.SetCenter(*options.Center)
	}
	if options.PinHighlights != nil {
		body.SetPinHighlights(*options.PinHighlights)
	}
	return c.api().CreateVignette(ctx).CreateVignetteRequest(*body).Execute()
}
