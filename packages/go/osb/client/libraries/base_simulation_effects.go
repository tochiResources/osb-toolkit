package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// simulationEffectsBase is the stateless generated base client for SimulationEffects.
type simulationEffectsBase struct{}

// api returns the generated SimulationEffects service bound to the shared stateless native bridge.
func (c simulationEffectsBase) api() *osb.SimulationEffectsService {
	return osb.StatelessAPI().SimulationEffectsAPI
}

// CreateBallGrid: Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Ball Grid` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateBallGrid(ctx context.Context, options osbClient.CreateBallGridOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBallGridRequest()
	if options.BallSize != nil {
		body.SetBallSize(*options.BallSize)
	}
	if options.Coloring != nil {
		body.SetColoring(*options.Coloring)
	}
	if options.Displace != nil {
		body.SetDisplace(*options.Displace)
	}
	if options.DisplaceProperty != nil {
		body.SetDisplaceProperty(*options.DisplaceProperty)
	}
	if options.GridSpacing != nil {
		body.SetGridSpacing(*options.GridSpacing)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.RotationAxis != nil {
		body.SetRotationAxis(*options.RotationAxis)
	}
	if options.Scatter != nil {
		body.SetScatter(*options.Scatter)
	}
	if options.ScatterMotion != nil {
		body.SetScatterMotion(*options.ScatterMotion)
	}
	if options.Shading != nil {
		body.SetShading(*options.Shading)
	}
	if options.TwistAngle != nil {
		body.SetTwistAngle(*options.TwistAngle)
	}
	if options.TwistProperty != nil {
		body.SetTwistProperty(*options.TwistProperty)
	}
	return c.api().CreateBallGrid(ctx).CreateBallGridRequest(*body).Execute()
}

// CreateBubbles: Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Bubbles` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateBubbles(ctx context.Context, options osbClient.CreateBubblesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBubblesRequest()
	if options.BubbleAmount != nil {
		body.SetBubbleAmount(*options.BubbleAmount)
	}
	if options.BubbleSize != nil {
		body.SetBubbleSize(*options.BubbleSize)
	}
	if options.BubbleSpeed != nil {
		body.SetBubbleSpeed(*options.BubbleSpeed)
	}
	if options.ReflectionType != nil {
		body.SetReflectionType(*options.ReflectionType)
	}
	if options.ShadingType != nil {
		body.SetShadingType(*options.ShadingType)
	}
	if options.WobbleAmplitude != nil {
		body.SetWobbleAmplitude(*options.WobbleAmplitude)
	}
	if options.WobbleFrequency != nil {
		body.SetWobbleFrequency(*options.WobbleFrequency)
	}
	return c.api().CreateBubbles(ctx).CreateBubblesRequest(*body).Execute()
}

// CreateCardDance: Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Card Dance` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateCardDance(ctx context.Context, options osbClient.CreateCardDanceOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCardDanceRequest()
	if options.BackLayer != nil {
		body.SetBackLayer(*options.BackLayer)
	}
	if options.CameraPositionCameraZ != nil {
		body.SetCameraPositionCameraZ(*options.CameraPositionCameraZ)
	}
	if options.CameraPositionFocalLength != nil {
		body.SetCameraPositionFocalLength(*options.CameraPositionFocalLength)
	}
	if options.CameraPositionTransformOrder != nil {
		body.SetCameraPositionTransformOrder(*options.CameraPositionTransformOrder)
	}
	if options.CameraPositionXRotation != nil {
		body.SetCameraPositionXRotation(*options.CameraPositionXRotation)
	}
	if options.CameraPositionXyPosition != nil {
		body.SetCameraPositionXyPosition(*options.CameraPositionXyPosition)
	}
	if options.CameraPositionYRotation != nil {
		body.SetCameraPositionYRotation(*options.CameraPositionYRotation)
	}
	if options.CameraPositionZRotation != nil {
		body.SetCameraPositionZRotation(*options.CameraPositionZRotation)
	}
	if options.CameraSystem != nil {
		body.SetCameraSystem(*options.CameraSystem)
	}
	if options.Columns != nil {
		body.SetColumns(*options.Columns)
	}
	if options.CornerPinsAutoFocalLength != nil {
		body.SetCornerPinsAutoFocalLength(*options.CornerPinsAutoFocalLength)
	}
	if options.CornerPinsFocalLength != nil {
		body.SetCornerPinsFocalLength(*options.CornerPinsFocalLength)
	}
	if options.CornerPinsLowerLeftCorner != nil {
		body.SetCornerPinsLowerLeftCorner(*options.CornerPinsLowerLeftCorner)
	}
	if options.CornerPinsLowerRightCorner != nil {
		body.SetCornerPinsLowerRightCorner(*options.CornerPinsLowerRightCorner)
	}
	if options.CornerPinsUpperLeftCorner != nil {
		body.SetCornerPinsUpperLeftCorner(*options.CornerPinsUpperLeftCorner)
	}
	if options.CornerPinsUpperRightCorner != nil {
		body.SetCornerPinsUpperRightCorner(*options.CornerPinsUpperRightCorner)
	}
	if options.GradientLayer1 != nil {
		body.SetGradientLayer1(*options.GradientLayer1)
	}
	if options.GradientLayer2 != nil {
		body.SetGradientLayer2(*options.GradientLayer2)
	}
	if options.LightingAmbientLight != nil {
		body.SetLightingAmbientLight(*options.LightingAmbientLight)
	}
	if options.LightingLightColor != nil {
		body.SetLightingLightColor(*options.LightingLightColor)
	}
	if options.LightingLightDepth != nil {
		body.SetLightingLightDepth(*options.LightingLightDepth)
	}
	if options.LightingLightIntensity != nil {
		body.SetLightingLightIntensity(*options.LightingLightIntensity)
	}
	if options.LightingLightPosition != nil {
		body.SetLightingLightPosition(*options.LightingLightPosition)
	}
	if options.LightingLightType != nil {
		body.SetLightingLightType(*options.LightingLightType)
	}
	if options.MaterialDiffuse != nil {
		body.SetMaterialDiffuse(*options.MaterialDiffuse)
	}
	if options.MaterialHighlightSharpness != nil {
		body.SetMaterialHighlightSharpness(*options.MaterialHighlightSharpness)
	}
	if options.MaterialSpecular != nil {
		body.SetMaterialSpecular(*options.MaterialSpecular)
	}
	if options.RotationOrder != nil {
		body.SetRotationOrder(*options.RotationOrder)
	}
	if options.Rows != nil {
		body.SetRows(*options.Rows)
	}
	if options.RowsColumns != nil {
		body.SetRowsColumns(*options.RowsColumns)
	}
	if options.TransformationOrder != nil {
		body.SetTransformationOrder(*options.TransformationOrder)
	}
	if options.XPositionXPosMultiplier != nil {
		body.SetXPositionXPosMultiplier(*options.XPositionXPosMultiplier)
	}
	if options.XPositionXPosOffset != nil {
		body.SetXPositionXPosOffset(*options.XPositionXPosOffset)
	}
	if options.XPositionXPosSource != nil {
		body.SetXPositionXPosSource(*options.XPositionXPosSource)
	}
	if options.XRotationXRotMultiplier != nil {
		body.SetXRotationXRotMultiplier(*options.XRotationXRotMultiplier)
	}
	if options.XRotationXRotOffset != nil {
		body.SetXRotationXRotOffset(*options.XRotationXRotOffset)
	}
	if options.XRotationXRotSource != nil {
		body.SetXRotationXRotSource(*options.XRotationXRotSource)
	}
	if options.XScaleXScaleMultiplier != nil {
		body.SetXScaleXScaleMultiplier(*options.XScaleXScaleMultiplier)
	}
	if options.XScaleXScaleOffset != nil {
		body.SetXScaleXScaleOffset(*options.XScaleXScaleOffset)
	}
	if options.XScaleXScaleSource != nil {
		body.SetXScaleXScaleSource(*options.XScaleXScaleSource)
	}
	if options.YPositionYPosMultiplier != nil {
		body.SetYPositionYPosMultiplier(*options.YPositionYPosMultiplier)
	}
	if options.YPositionYPosOffset != nil {
		body.SetYPositionYPosOffset(*options.YPositionYPosOffset)
	}
	if options.YPositionYPosSource != nil {
		body.SetYPositionYPosSource(*options.YPositionYPosSource)
	}
	if options.YRotationYRotMultiplier != nil {
		body.SetYRotationYRotMultiplier(*options.YRotationYRotMultiplier)
	}
	if options.YRotationYRotOffset != nil {
		body.SetYRotationYRotOffset(*options.YRotationYRotOffset)
	}
	if options.YRotationYRotSource != nil {
		body.SetYRotationYRotSource(*options.YRotationYRotSource)
	}
	if options.YScaleYScaleMultiplier != nil {
		body.SetYScaleYScaleMultiplier(*options.YScaleYScaleMultiplier)
	}
	if options.YScaleYScaleOffset != nil {
		body.SetYScaleYScaleOffset(*options.YScaleYScaleOffset)
	}
	if options.YScaleYScaleSource != nil {
		body.SetYScaleYScaleSource(*options.YScaleYScaleSource)
	}
	if options.ZPositionZPosMultiplier != nil {
		body.SetZPositionZPosMultiplier(*options.ZPositionZPosMultiplier)
	}
	if options.ZPositionZPosOffset != nil {
		body.SetZPositionZPosOffset(*options.ZPositionZPosOffset)
	}
	if options.ZPositionZPosSource != nil {
		body.SetZPositionZPosSource(*options.ZPositionZPosSource)
	}
	if options.ZRotationZRotMultiplier != nil {
		body.SetZRotationZRotMultiplier(*options.ZRotationZRotMultiplier)
	}
	if options.ZRotationZRotOffset != nil {
		body.SetZRotationZRotOffset(*options.ZRotationZRotOffset)
	}
	if options.ZRotationZRotSource != nil {
		body.SetZRotationZRotSource(*options.ZRotationZRotSource)
	}
	return c.api().CreateCardDance(ctx).CreateCardDanceRequest(*body).Execute()
}

// CreateCaustics: Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Caustics` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateCaustics(ctx context.Context, options osbClient.CreateCausticsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCausticsRequest()
	if options.BottomBlur != nil {
		body.SetBottomBlur(*options.BottomBlur)
	}
	if options.BottomBottom != nil {
		body.SetBottomBottom(*options.BottomBottom)
	}
	if options.BottomBottomSizeDiffers != nil {
		body.SetBottomBottomSizeDiffers(*options.BottomBottomSizeDiffers)
	}
	if options.BottomRepeatMode != nil {
		body.SetBottomRepeatMode(*options.BottomRepeatMode)
	}
	if options.BottomScaling != nil {
		body.SetBottomScaling(*options.BottomScaling)
	}
	if options.LightingAmbientLight != nil {
		body.SetLightingAmbientLight(*options.LightingAmbientLight)
	}
	if options.LightingLightColor != nil {
		body.SetLightingLightColor(*options.LightingLightColor)
	}
	if options.LightingLightHeight != nil {
		body.SetLightingLightHeight(*options.LightingLightHeight)
	}
	if options.LightingLightIntensity != nil {
		body.SetLightingLightIntensity(*options.LightingLightIntensity)
	}
	if options.LightingLightPosition != nil {
		body.SetLightingLightPosition(*options.LightingLightPosition)
	}
	if options.LightingLightType != nil {
		body.SetLightingLightType(*options.LightingLightType)
	}
	if options.MaterialDiffuse != nil {
		body.SetMaterialDiffuse(*options.MaterialDiffuse)
	}
	if options.MaterialHighlightSharpness != nil {
		body.SetMaterialHighlightSharpness(*options.MaterialHighlightSharpness)
	}
	if options.MaterialSpecular != nil {
		body.SetMaterialSpecular(*options.MaterialSpecular)
	}
	if options.SkyConvergence != nil {
		body.SetSkyConvergence(*options.SkyConvergence)
	}
	if options.SkyIntensity != nil {
		body.SetSkyIntensity(*options.SkyIntensity)
	}
	if options.SkyRepeatMode != nil {
		body.SetSkyRepeatMode(*options.SkyRepeatMode)
	}
	if options.SkyScaling != nil {
		body.SetSkyScaling(*options.SkyScaling)
	}
	if options.SkySky != nil {
		body.SetSkySky(*options.SkySky)
	}
	if options.SkySkySizeDiffers != nil {
		body.SetSkySkySizeDiffers(*options.SkySkySizeDiffers)
	}
	if options.WaterCausticsStrength != nil {
		body.SetWaterCausticsStrength(*options.WaterCausticsStrength)
	}
	if options.WaterRefractiveIndex != nil {
		body.SetWaterRefractiveIndex(*options.WaterRefractiveIndex)
	}
	if options.WaterSmoothing != nil {
		body.SetWaterSmoothing(*options.WaterSmoothing)
	}
	if options.WaterSurfaceColor != nil {
		body.SetWaterSurfaceColor(*options.WaterSurfaceColor)
	}
	if options.WaterSurfaceOpacity != nil {
		body.SetWaterSurfaceOpacity(*options.WaterSurfaceOpacity)
	}
	if options.WaterWaterDepth != nil {
		body.SetWaterWaterDepth(*options.WaterWaterDepth)
	}
	if options.WaterWaterSurface != nil {
		body.SetWaterWaterSurface(*options.WaterWaterSurface)
	}
	if options.WaterWaveHeight != nil {
		body.SetWaterWaveHeight(*options.WaterWaveHeight)
	}
	return c.api().CreateCaustics(ctx).CreateCausticsRequest(*body).Execute()
}

// CreateFoam: Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Foam` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateFoam(ctx context.Context, options osbClient.CreateFoamOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFoamRequest()
	if options.BubblesGrowthSpeed != nil {
		body.SetBubblesGrowthSpeed(*options.BubblesGrowthSpeed)
	}
	if options.BubblesLifespan != nil {
		body.SetBubblesLifespan(*options.BubblesLifespan)
	}
	if options.BubblesSize != nil {
		body.SetBubblesSize(*options.BubblesSize)
	}
	if options.BubblesSizeVariance != nil {
		body.SetBubblesSizeVariance(*options.BubblesSizeVariance)
	}
	if options.BubblesStrength != nil {
		body.SetBubblesStrength(*options.BubblesStrength)
	}
	if options.FlowMapFlowMap != nil {
		body.SetFlowMapFlowMap(*options.FlowMapFlowMap)
	}
	if options.FlowMapFlowMapFits != nil {
		body.SetFlowMapFlowMapFits(*options.FlowMapFlowMapFits)
	}
	if options.FlowMapFlowMapSteepness != nil {
		body.SetFlowMapFlowMapSteepness(*options.FlowMapFlowMapSteepness)
	}
	if options.FlowMapSimulationQuality != nil {
		body.SetFlowMapSimulationQuality(*options.FlowMapSimulationQuality)
	}
	if options.PhysicsInitialDirection != nil {
		body.SetPhysicsInitialDirection(*options.PhysicsInitialDirection)
	}
	if options.PhysicsInitialSpeed != nil {
		body.SetPhysicsInitialSpeed(*options.PhysicsInitialSpeed)
	}
	if options.PhysicsPopVelocity != nil {
		body.SetPhysicsPopVelocity(*options.PhysicsPopVelocity)
	}
	if options.PhysicsRepulsion != nil {
		body.SetPhysicsRepulsion(*options.PhysicsRepulsion)
	}
	if options.PhysicsStickiness != nil {
		body.SetPhysicsStickiness(*options.PhysicsStickiness)
	}
	if options.PhysicsTurbulence != nil {
		body.SetPhysicsTurbulence(*options.PhysicsTurbulence)
	}
	if options.PhysicsViscosity != nil {
		body.SetPhysicsViscosity(*options.PhysicsViscosity)
	}
	if options.PhysicsWindDirection != nil {
		body.SetPhysicsWindDirection(*options.PhysicsWindDirection)
	}
	if options.PhysicsWindSpeed != nil {
		body.SetPhysicsWindSpeed(*options.PhysicsWindSpeed)
	}
	if options.PhysicsWobbleAmount != nil {
		body.SetPhysicsWobbleAmount(*options.PhysicsWobbleAmount)
	}
	if options.ProducerProducerOrientation != nil {
		body.SetProducerProducerOrientation(*options.ProducerProducerOrientation)
	}
	if options.ProducerProducerPoint != nil {
		body.SetProducerProducerPoint(*options.ProducerProducerPoint)
	}
	if options.ProducerProducerXSize != nil {
		body.SetProducerProducerXSize(*options.ProducerProducerXSize)
	}
	if options.ProducerProducerYSize != nil {
		body.SetProducerProducerYSize(*options.ProducerProducerYSize)
	}
	if options.ProducerProductionRate != nil {
		body.SetProducerProductionRate(*options.ProducerProductionRate)
	}
	if options.ProducerZoomProducerPoint != nil {
		body.SetProducerZoomProducerPoint(*options.ProducerZoomProducerPoint)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.RenderingBlendMode != nil {
		body.SetRenderingBlendMode(*options.RenderingBlendMode)
	}
	if options.RenderingBubbleOrientation != nil {
		body.SetRenderingBubbleOrientation(*options.RenderingBubbleOrientation)
	}
	if options.RenderingBubbleTexture != nil {
		body.SetRenderingBubbleTexture(*options.RenderingBubbleTexture)
	}
	if options.RenderingBubbleTextureLayer != nil {
		body.SetRenderingBubbleTextureLayer(*options.RenderingBubbleTextureLayer)
	}
	if options.RenderingEnvironmentMap != nil {
		body.SetRenderingEnvironmentMap(*options.RenderingEnvironmentMap)
	}
	if options.RenderingReflectionConvergence != nil {
		body.SetRenderingReflectionConvergence(*options.RenderingReflectionConvergence)
	}
	if options.RenderingReflectionStrength != nil {
		body.SetRenderingReflectionStrength(*options.RenderingReflectionStrength)
	}
	if options.UniverseSize != nil {
		body.SetUniverseSize(*options.UniverseSize)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	if options.Zoom != nil {
		body.SetZoom(*options.Zoom)
	}
	return c.api().CreateFoam(ctx).CreateFoamRequest(*body).Execute()
}

// CreateLiquidParticles: Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Liquid Particles` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateLiquidParticles(ctx context.Context, options osbClient.CreateLiquidParticlesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLiquidParticlesRequest()
	if options.Animation != nil {
		body.SetAnimation(*options.Animation)
	}
	if options.BirthRate != nil {
		body.SetBirthRate(*options.BirthRate)
	}
	if options.BlobBirthSize != nil {
		body.SetBlobBirthSize(*options.BlobBirthSize)
	}
	if options.BlobDeathSize != nil {
		body.SetBlobDeathSize(*options.BlobDeathSize)
	}
	if options.BlobInfluence != nil {
		body.SetBlobInfluence(*options.BlobInfluence)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Extra != nil {
		body.SetExtra(*options.Extra)
	}
	if options.Gravity != nil {
		body.SetGravity(*options.Gravity)
	}
	if options.InfluenceMap != nil {
		body.SetInfluenceMap(*options.InfluenceMap)
	}
	if options.LightLightColor != nil {
		body.SetLightLightColor(*options.LightLightColor)
	}
	if options.LightLightDirection != nil {
		body.SetLightLightDirection(*options.LightLightDirection)
	}
	if options.LightLightHeight != nil {
		body.SetLightLightHeight(*options.LightLightHeight)
	}
	if options.LightLightIntensity != nil {
		body.SetLightLightIntensity(*options.LightLightIntensity)
	}
	if options.LightLightPosition != nil {
		body.SetLightLightPosition(*options.LightLightPosition)
	}
	if options.LightLightType != nil {
		body.SetLightLightType(*options.LightLightType)
	}
	if options.LightUsing != nil {
		body.SetLightUsing(*options.LightUsing)
	}
	if options.Longevity != nil {
		body.SetLongevity(*options.Longevity)
	}
	if options.Producer != nil {
		body.SetProducer(*options.Producer)
	}
	if options.RadiusX != nil {
		body.SetRadiusX(*options.RadiusX)
	}
	if options.RadiusY != nil {
		body.SetRadiusY(*options.RadiusY)
	}
	if options.Resistance != nil {
		body.SetResistance(*options.Resistance)
	}
	if options.ShadingAmbient != nil {
		body.SetShadingAmbient(*options.ShadingAmbient)
	}
	if options.ShadingDiffuse != nil {
		body.SetShadingDiffuse(*options.ShadingDiffuse)
	}
	if options.ShadingMaterialOpacity != nil {
		body.SetShadingMaterialOpacity(*options.ShadingMaterialOpacity)
	}
	if options.ShadingMetal != nil {
		body.SetShadingMetal(*options.ShadingMetal)
	}
	if options.ShadingRoughness != nil {
		body.SetShadingRoughness(*options.ShadingRoughness)
	}
	if options.ShadingSpecular != nil {
		body.SetShadingSpecular(*options.ShadingSpecular)
	}
	if options.Velocity != nil {
		body.SetVelocity(*options.Velocity)
	}
	return c.api().CreateLiquidParticles(ctx).CreateLiquidParticlesRequest(*body).Execute()
}

// CreateParticleEmitter2D: Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Particle Emitter 2D` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateParticleEmitter2D(ctx context.Context, options osbClient.CreateParticleEmitter2DOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateParticleEmitter2DRequest()
	if options.BirthRate != nil {
		body.SetBirthRate(*options.BirthRate)
	}
	if options.Longevity != nil {
		body.SetLongevity(*options.Longevity)
	}
	if options.ParticleBirthColor != nil {
		body.SetParticleBirthColor(*options.ParticleBirthColor)
	}
	if options.ParticleBirthSize != nil {
		body.SetParticleBirthSize(*options.ParticleBirthSize)
	}
	if options.ParticleColorMap != nil {
		body.SetParticleColorMap(*options.ParticleColorMap)
	}
	if options.ParticleDeathColor != nil {
		body.SetParticleDeathColor(*options.ParticleDeathColor)
	}
	if options.ParticleDeathSize != nil {
		body.SetParticleDeathSize(*options.ParticleDeathSize)
	}
	if options.ParticleMaxOpacity != nil {
		body.SetParticleMaxOpacity(*options.ParticleMaxOpacity)
	}
	if options.ParticleOpacityMap != nil {
		body.SetParticleOpacityMap(*options.ParticleOpacityMap)
	}
	if options.ParticleParticleType != nil {
		body.SetParticleParticleType(*options.ParticleParticleType)
	}
	if options.ParticleSizeVariation != nil {
		body.SetParticleSizeVariation(*options.ParticleSizeVariation)
	}
	if options.ParticleSourceAlphaInheritance != nil {
		body.SetParticleSourceAlphaInheritance(*options.ParticleSourceAlphaInheritance)
	}
	if options.ParticleTransferMode != nil {
		body.SetParticleTransferMode(*options.ParticleTransferMode)
	}
	if options.PhysicsAnimation != nil {
		body.SetPhysicsAnimation(*options.PhysicsAnimation)
	}
	if options.PhysicsDirection != nil {
		body.SetPhysicsDirection(*options.PhysicsDirection)
	}
	if options.PhysicsExtra != nil {
		body.SetPhysicsExtra(*options.PhysicsExtra)
	}
	if options.PhysicsGravity != nil {
		body.SetPhysicsGravity(*options.PhysicsGravity)
	}
	if options.PhysicsInheritVelocity != nil {
		body.SetPhysicsInheritVelocity(*options.PhysicsInheritVelocity)
	}
	if options.PhysicsResistance != nil {
		body.SetPhysicsResistance(*options.PhysicsResistance)
	}
	if options.PhysicsVelocity != nil {
		body.SetPhysicsVelocity(*options.PhysicsVelocity)
	}
	if options.ProducerPosition != nil {
		body.SetProducerPosition(*options.ProducerPosition)
	}
	if options.ProducerRadiusX != nil {
		body.SetProducerRadiusX(*options.ProducerRadiusX)
	}
	if options.ProducerRadiusY != nil {
		body.SetProducerRadiusY(*options.ProducerRadiusY)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	return c.api().CreateParticleEmitter2D(ctx).CreateParticleEmitter2DRequest(*body).Execute()
}

// CreateParticleEmitter3D: Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Particle Emitter 3D` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateParticleEmitter3D(ctx context.Context, options osbClient.CreateParticleEmitter3DOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateParticleEmitter3DRequest()
	if options.BirthRate != nil {
		body.SetBirthRate(*options.BirthRate)
	}
	if options.ExtrasCompositeWithOriginal != nil {
		body.SetExtrasCompositeWithOriginal(*options.ExtrasCompositeWithOriginal)
	}
	if options.ExtrasDepthCueDistance != nil {
		body.SetExtrasDepthCueDistance(*options.ExtrasDepthCueDistance)
	}
	if options.ExtrasDepthCueFogColor != nil {
		body.SetExtrasDepthCueFogColor(*options.ExtrasDepthCueFogColor)
	}
	if options.ExtrasDepthCueType != nil {
		body.SetExtrasDepthCueType(*options.ExtrasDepthCueType)
	}
	if options.ExtrasEffectCameraDistance != nil {
		body.SetExtrasEffectCameraDistance(*options.ExtrasEffectCameraDistance)
	}
	if options.ExtrasEffectCameraFov != nil {
		body.SetExtrasEffectCameraFov(*options.ExtrasEffectCameraFov)
	}
	if options.ExtrasEffectCameraRotationX != nil {
		body.SetExtrasEffectCameraRotationX(*options.ExtrasEffectCameraRotationX)
	}
	if options.ExtrasEffectCameraRotationY != nil {
		body.SetExtrasEffectCameraRotationY(*options.ExtrasEffectCameraRotationY)
	}
	if options.ExtrasEffectCameraRotationZ != nil {
		body.SetExtrasEffectCameraRotationZ(*options.ExtrasEffectCameraRotationZ)
	}
	if options.ExtrasHoldParticleRelease != nil {
		body.SetExtrasHoldParticleRelease(*options.ExtrasHoldParticleRelease)
	}
	if options.ExtrasLightDirectionLightX != nil {
		body.SetExtrasLightDirectionLightX(*options.ExtrasLightDirectionLightX)
	}
	if options.ExtrasLightDirectionLightY != nil {
		body.SetExtrasLightDirectionLightY(*options.ExtrasLightDirectionLightY)
	}
	if options.ExtrasLightDirectionLightZ != nil {
		body.SetExtrasLightDirectionLightZ(*options.ExtrasLightDirectionLightZ)
	}
	if options.ExtrasRandomSeed != nil {
		body.SetExtrasRandomSeed(*options.ExtrasRandomSeed)
	}
	if options.Longevity != nil {
		body.SetLongevity(*options.Longevity)
	}
	if options.ParticleBirthColor != nil {
		body.SetParticleBirthColor(*options.ParticleBirthColor)
	}
	if options.ParticleBirthSize != nil {
		body.SetParticleBirthSize(*options.ParticleBirthSize)
	}
	if options.ParticleColorMap != nil {
		body.SetParticleColorMap(*options.ParticleColorMap)
	}
	if options.ParticleCustomColorMapColorAt25 != nil {
		body.SetParticleCustomColorMapColorAt25(*options.ParticleCustomColorMapColorAt25)
	}
	if options.ParticleCustomColorMapColorAt50 != nil {
		body.SetParticleCustomColorMapColorAt50(*options.ParticleCustomColorMapColorAt50)
	}
	if options.ParticleCustomColorMapColorAt75 != nil {
		body.SetParticleCustomColorMapColorAt75(*options.ParticleCustomColorMapColorAt75)
	}
	if options.ParticleCustomColorMapColorAtBirth != nil {
		body.SetParticleCustomColorMapColorAtBirth(*options.ParticleCustomColorMapColorAtBirth)
	}
	if options.ParticleCustomColorMapColorAtDeath != nil {
		body.SetParticleCustomColorMapColorAtDeath(*options.ParticleCustomColorMapColorAtDeath)
	}
	if options.ParticleDeathColor != nil {
		body.SetParticleDeathColor(*options.ParticleDeathColor)
	}
	if options.ParticleDeathSize != nil {
		body.SetParticleDeathSize(*options.ParticleDeathSize)
	}
	if options.ParticleMaxOpacity != nil {
		body.SetParticleMaxOpacity(*options.ParticleMaxOpacity)
	}
	if options.ParticleOpacityMap != nil {
		body.SetParticleOpacityMap(*options.ParticleOpacityMap)
	}
	if options.ParticleParticleType != nil {
		body.SetParticleParticleType(*options.ParticleParticleType)
	}
	if options.ParticleRotationAxis != nil {
		body.SetParticleRotationAxis(*options.ParticleRotationAxis)
	}
	if options.ParticleRotationInitial != nil {
		body.SetParticleRotationInitial(*options.ParticleRotationInitial)
	}
	if options.ParticleRotationInitialVariation != nil {
		body.SetParticleRotationInitialVariation(*options.ParticleRotationInitialVariation)
	}
	if options.ParticleRotationSpeed != nil {
		body.SetParticleRotationSpeed(*options.ParticleRotationSpeed)
	}
	if options.ParticleRotationSpeedVariation != nil {
		body.SetParticleRotationSpeedVariation(*options.ParticleRotationSpeedVariation)
	}
	if options.ParticleSizeVariation != nil {
		body.SetParticleSizeVariation(*options.ParticleSizeVariation)
	}
	if options.ParticleTextureAlignToDirection != nil {
		body.SetParticleTextureAlignToDirection(*options.ParticleTextureAlignToDirection)
	}
	if options.ParticleTextureScatter != nil {
		body.SetParticleTextureScatter(*options.ParticleTextureScatter)
	}
	if options.ParticleTextureTextureLayer != nil {
		body.SetParticleTextureTextureLayer(*options.ParticleTextureTextureLayer)
	}
	if options.ParticleTextureTextureTime != nil {
		body.SetParticleTextureTextureTime(*options.ParticleTextureTextureTime)
	}
	if options.ParticleTransferMode != nil {
		body.SetParticleTransferMode(*options.ParticleTransferMode)
	}
	if options.ParticleVolumeShade != nil {
		body.SetParticleVolumeShade(*options.ParticleVolumeShade)
	}
	if options.PhysicsAnimation != nil {
		body.SetPhysicsAnimation(*options.PhysicsAnimation)
	}
	if options.PhysicsDirectionAxisAxisX != nil {
		body.SetPhysicsDirectionAxisAxisX(*options.PhysicsDirectionAxisAxisX)
	}
	if options.PhysicsDirectionAxisAxisY != nil {
		body.SetPhysicsDirectionAxisAxisY(*options.PhysicsDirectionAxisAxisY)
	}
	if options.PhysicsDirectionAxisAxisZ != nil {
		body.SetPhysicsDirectionAxisAxisZ(*options.PhysicsDirectionAxisAxisZ)
	}
	if options.PhysicsExtra != nil {
		body.SetPhysicsExtra(*options.PhysicsExtra)
	}
	if options.PhysicsExtraAngle != nil {
		body.SetPhysicsExtraAngle(*options.PhysicsExtraAngle)
	}
	if options.PhysicsFloorBounceSpread != nil {
		body.SetPhysicsFloorBounceSpread(*options.PhysicsFloorBounceSpread)
	}
	if options.PhysicsFloorBounciness != nil {
		body.SetPhysicsFloorBounciness(*options.PhysicsFloorBounciness)
	}
	if options.PhysicsFloorFloorAction != nil {
		body.SetPhysicsFloorFloorAction(*options.PhysicsFloorFloorAction)
	}
	if options.PhysicsFloorFloorPosition != nil {
		body.SetPhysicsFloorFloorPosition(*options.PhysicsFloorFloorPosition)
	}
	if options.PhysicsFloorParticleVisibility != nil {
		body.SetPhysicsFloorParticleVisibility(*options.PhysicsFloorParticleVisibility)
	}
	if options.PhysicsFloorRandomBounciness != nil {
		body.SetPhysicsFloorRandomBounciness(*options.PhysicsFloorRandomBounciness)
	}
	if options.PhysicsFloorRenderAnimation != nil {
		body.SetPhysicsFloorRenderAnimation(*options.PhysicsFloorRenderAnimation)
	}
	if options.PhysicsGravity != nil {
		body.SetPhysicsGravity(*options.PhysicsGravity)
	}
	if options.PhysicsGravityVectorGravityX != nil {
		body.SetPhysicsGravityVectorGravityX(*options.PhysicsGravityVectorGravityX)
	}
	if options.PhysicsGravityVectorGravityY != nil {
		body.SetPhysicsGravityVectorGravityY(*options.PhysicsGravityVectorGravityY)
	}
	if options.PhysicsGravityVectorGravityZ != nil {
		body.SetPhysicsGravityVectorGravityZ(*options.PhysicsGravityVectorGravityZ)
	}
	if options.PhysicsInheritVelocity != nil {
		body.SetPhysicsInheritVelocity(*options.PhysicsInheritVelocity)
	}
	if options.PhysicsResistance != nil {
		body.SetPhysicsResistance(*options.PhysicsResistance)
	}
	if options.PhysicsVelocity != nil {
		body.SetPhysicsVelocity(*options.PhysicsVelocity)
	}
	if options.ProducerProducerX != nil {
		body.SetProducerProducerX(*options.ProducerProducerX)
	}
	if options.ProducerProducerY != nil {
		body.SetProducerProducerY(*options.ProducerProducerY)
	}
	if options.ProducerProducerZ != nil {
		body.SetProducerProducerZ(*options.ProducerProducerZ)
	}
	if options.ProducerRadiusX != nil {
		body.SetProducerRadiusX(*options.ProducerRadiusX)
	}
	if options.ProducerRadiusY != nil {
		body.SetProducerRadiusY(*options.ProducerRadiusY)
	}
	if options.ProducerRadiusZ != nil {
		body.SetProducerRadiusZ(*options.ProducerRadiusZ)
	}
	return c.api().CreateParticleEmitter3D(ctx).CreateParticleEmitter3DRequest(*body).Execute()
}

// CreateParticlePlayground: Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Particle Playground` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateParticlePlayground(ctx context.Context, options osbClient.CreateParticlePlaygroundOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateParticlePlaygroundRequest()
	if options.CannonBarrelAngle != nil {
		body.SetCannonBarrelAngle(*options.CannonBarrelAngle)
	}
	if options.CannonBarrelRadius != nil {
		body.SetCannonBarrelRadius(*options.CannonBarrelRadius)
	}
	if options.CannonCannonColor != nil {
		body.SetCannonCannonColor(*options.CannonCannonColor)
	}
	if options.CannonCannonParticleRadius != nil {
		body.SetCannonCannonParticleRadius(*options.CannonCannonParticleRadius)
	}
	if options.CannonCannonPosition != nil {
		body.SetCannonCannonPosition(*options.CannonCannonPosition)
	}
	if options.CannonDirectionRandomSpread != nil {
		body.SetCannonDirectionRandomSpread(*options.CannonDirectionRandomSpread)
	}
	if options.CannonParticlesPerSecond != nil {
		body.SetCannonParticlesPerSecond(*options.CannonParticlesPerSecond)
	}
	if options.CannonVelocity != nil {
		body.SetCannonVelocity(*options.CannonVelocity)
	}
	if options.CannonVelocityRandomSpread != nil {
		body.SetCannonVelocityRandomSpread(*options.CannonVelocityRandomSpread)
	}
	if options.EphemeralPropertyMapperAffectsAgeFeather != nil {
		body.SetEphemeralPropertyMapperAffectsAgeFeather(*options.EphemeralPropertyMapperAffectsAgeFeather)
	}
	if options.EphemeralPropertyMapperAffectsCharacters != nil {
		body.SetEphemeralPropertyMapperAffectsCharacters(*options.EphemeralPropertyMapperAffectsCharacters)
	}
	if options.EphemeralPropertyMapperAffectsOlderYoungerThan != nil {
		body.SetEphemeralPropertyMapperAffectsOlderYoungerThan(*options.EphemeralPropertyMapperAffectsOlderYoungerThan)
	}
	if options.EphemeralPropertyMapperAffectsParticlesFrom != nil {
		body.SetEphemeralPropertyMapperAffectsParticlesFrom(*options.EphemeralPropertyMapperAffectsParticlesFrom)
	}
	if options.EphemeralPropertyMapperAffectsSelectionMap != nil {
		body.SetEphemeralPropertyMapperAffectsSelectionMap(*options.EphemeralPropertyMapperAffectsSelectionMap)
	}
	if options.EphemeralPropertyMapperBlueMax != nil {
		body.SetEphemeralPropertyMapperBlueMax(*options.EphemeralPropertyMapperBlueMax)
	}
	if options.EphemeralPropertyMapperBlueMin != nil {
		body.SetEphemeralPropertyMapperBlueMin(*options.EphemeralPropertyMapperBlueMin)
	}
	if options.EphemeralPropertyMapperBlueOperator != nil {
		body.SetEphemeralPropertyMapperBlueOperator(*options.EphemeralPropertyMapperBlueOperator)
	}
	if options.EphemeralPropertyMapperGreenMax != nil {
		body.SetEphemeralPropertyMapperGreenMax(*options.EphemeralPropertyMapperGreenMax)
	}
	if options.EphemeralPropertyMapperGreenMin != nil {
		body.SetEphemeralPropertyMapperGreenMin(*options.EphemeralPropertyMapperGreenMin)
	}
	if options.EphemeralPropertyMapperGreenOperator != nil {
		body.SetEphemeralPropertyMapperGreenOperator(*options.EphemeralPropertyMapperGreenOperator)
	}
	if options.EphemeralPropertyMapperMapBlueTo != nil {
		body.SetEphemeralPropertyMapperMapBlueTo(*options.EphemeralPropertyMapperMapBlueTo)
	}
	if options.EphemeralPropertyMapperMapGreenTo != nil {
		body.SetEphemeralPropertyMapperMapGreenTo(*options.EphemeralPropertyMapperMapGreenTo)
	}
	if options.EphemeralPropertyMapperMapRedTo != nil {
		body.SetEphemeralPropertyMapperMapRedTo(*options.EphemeralPropertyMapperMapRedTo)
	}
	if options.EphemeralPropertyMapperRedMax != nil {
		body.SetEphemeralPropertyMapperRedMax(*options.EphemeralPropertyMapperRedMax)
	}
	if options.EphemeralPropertyMapperRedMin != nil {
		body.SetEphemeralPropertyMapperRedMin(*options.EphemeralPropertyMapperRedMin)
	}
	if options.EphemeralPropertyMapperRedOperator != nil {
		body.SetEphemeralPropertyMapperRedOperator(*options.EphemeralPropertyMapperRedOperator)
	}
	if options.EphemeralPropertyMapperUseLayerAsMap != nil {
		body.SetEphemeralPropertyMapperUseLayerAsMap(*options.EphemeralPropertyMapperUseLayerAsMap)
	}
	if options.GravityAffectsAgeFeather != nil {
		body.SetGravityAffectsAgeFeather(*options.GravityAffectsAgeFeather)
	}
	if options.GravityAffectsCharacters != nil {
		body.SetGravityAffectsCharacters(*options.GravityAffectsCharacters)
	}
	if options.GravityAffectsOlderYoungerThan != nil {
		body.SetGravityAffectsOlderYoungerThan(*options.GravityAffectsOlderYoungerThan)
	}
	if options.GravityAffectsParticlesFrom != nil {
		body.SetGravityAffectsParticlesFrom(*options.GravityAffectsParticlesFrom)
	}
	if options.GravityAffectsSelectionMap != nil {
		body.SetGravityAffectsSelectionMap(*options.GravityAffectsSelectionMap)
	}
	if options.GravityGravityDirection != nil {
		body.SetGravityGravityDirection(*options.GravityGravityDirection)
	}
	if options.GravityGravityForce != nil {
		body.SetGravityGravityForce(*options.GravityGravityForce)
	}
	if options.GravityGravityForceRandomSpread != nil {
		body.SetGravityGravityForceRandomSpread(*options.GravityGravityForceRandomSpread)
	}
	if options.GridGridColor != nil {
		body.SetGridGridColor(*options.GridGridColor)
	}
	if options.GridGridHeight != nil {
		body.SetGridGridHeight(*options.GridGridHeight)
	}
	if options.GridGridParticleRadius != nil {
		body.SetGridGridParticleRadius(*options.GridGridParticleRadius)
	}
	if options.GridGridPosition != nil {
		body.SetGridGridPosition(*options.GridGridPosition)
	}
	if options.GridGridWidth != nil {
		body.SetGridGridWidth(*options.GridGridWidth)
	}
	if options.GridParticlesAcross != nil {
		body.SetGridParticlesAcross(*options.GridParticlesAcross)
	}
	if options.GridParticlesDown != nil {
		body.SetGridParticlesDown(*options.GridParticlesDown)
	}
	if options.LayerExploderExplodeLayer != nil {
		body.SetLayerExploderExplodeLayer(*options.LayerExploderExplodeLayer)
	}
	if options.LayerExploderRadiusOfNewParticles != nil {
		body.SetLayerExploderRadiusOfNewParticles(*options.LayerExploderRadiusOfNewParticles)
	}
	if options.LayerExploderVelocityDispersion != nil {
		body.SetLayerExploderVelocityDispersion(*options.LayerExploderVelocityDispersion)
	}
	if options.LayerMapAffectsAgeFeather != nil {
		body.SetLayerMapAffectsAgeFeather(*options.LayerMapAffectsAgeFeather)
	}
	if options.LayerMapAffectsCharacters != nil {
		body.SetLayerMapAffectsCharacters(*options.LayerMapAffectsCharacters)
	}
	if options.LayerMapAffectsOlderYoungerThan != nil {
		body.SetLayerMapAffectsOlderYoungerThan(*options.LayerMapAffectsOlderYoungerThan)
	}
	if options.LayerMapAffectsParticlesFrom != nil {
		body.SetLayerMapAffectsParticlesFrom(*options.LayerMapAffectsParticlesFrom)
	}
	if options.LayerMapAffectsSelectionMap != nil {
		body.SetLayerMapAffectsSelectionMap(*options.LayerMapAffectsSelectionMap)
	}
	if options.LayerMapLayerMapLayer != nil {
		body.SetLayerMapLayerMapLayer(*options.LayerMapLayerMapLayer)
	}
	if options.LayerMapTimeOffset != nil {
		body.SetLayerMapTimeOffset(*options.LayerMapTimeOffset)
	}
	if options.LayerMapTimeOffsetType != nil {
		body.SetLayerMapTimeOffsetType(*options.LayerMapTimeOffsetType)
	}
	if options.OptionsAutoOrientRotation != nil {
		body.SetOptionsAutoOrientRotation(*options.OptionsAutoOrientRotation)
	}
	if options.OptionsCannonText != nil {
		body.SetOptionsCannonText(*options.OptionsCannonText)
	}
	if options.OptionsGridText != nil {
		body.SetOptionsGridText(*options.OptionsGridText)
	}
	if options.ParticleExploderAffectsAgeFeather != nil {
		body.SetParticleExploderAffectsAgeFeather(*options.ParticleExploderAffectsAgeFeather)
	}
	if options.ParticleExploderAffectsCharacters != nil {
		body.SetParticleExploderAffectsCharacters(*options.ParticleExploderAffectsCharacters)
	}
	if options.ParticleExploderAffectsOlderYoungerThan != nil {
		body.SetParticleExploderAffectsOlderYoungerThan(*options.ParticleExploderAffectsOlderYoungerThan)
	}
	if options.ParticleExploderAffectsParticlesFrom != nil {
		body.SetParticleExploderAffectsParticlesFrom(*options.ParticleExploderAffectsParticlesFrom)
	}
	if options.ParticleExploderAffectsSelectionMap != nil {
		body.SetParticleExploderAffectsSelectionMap(*options.ParticleExploderAffectsSelectionMap)
	}
	if options.ParticleExploderRadiusOfNewParticles != nil {
		body.SetParticleExploderRadiusOfNewParticles(*options.ParticleExploderRadiusOfNewParticles)
	}
	if options.ParticleExploderVelocityDispersion != nil {
		body.SetParticleExploderVelocityDispersion(*options.ParticleExploderVelocityDispersion)
	}
	if options.PersistentPropertyMapperAffectsAgeFeather != nil {
		body.SetPersistentPropertyMapperAffectsAgeFeather(*options.PersistentPropertyMapperAffectsAgeFeather)
	}
	if options.PersistentPropertyMapperAffectsCharacters != nil {
		body.SetPersistentPropertyMapperAffectsCharacters(*options.PersistentPropertyMapperAffectsCharacters)
	}
	if options.PersistentPropertyMapperAffectsOlderYoungerThan != nil {
		body.SetPersistentPropertyMapperAffectsOlderYoungerThan(*options.PersistentPropertyMapperAffectsOlderYoungerThan)
	}
	if options.PersistentPropertyMapperAffectsParticlesFrom != nil {
		body.SetPersistentPropertyMapperAffectsParticlesFrom(*options.PersistentPropertyMapperAffectsParticlesFrom)
	}
	if options.PersistentPropertyMapperAffectsSelectionMap != nil {
		body.SetPersistentPropertyMapperAffectsSelectionMap(*options.PersistentPropertyMapperAffectsSelectionMap)
	}
	if options.PersistentPropertyMapperBlueMax != nil {
		body.SetPersistentPropertyMapperBlueMax(*options.PersistentPropertyMapperBlueMax)
	}
	if options.PersistentPropertyMapperBlueMin != nil {
		body.SetPersistentPropertyMapperBlueMin(*options.PersistentPropertyMapperBlueMin)
	}
	if options.PersistentPropertyMapperGreenMax != nil {
		body.SetPersistentPropertyMapperGreenMax(*options.PersistentPropertyMapperGreenMax)
	}
	if options.PersistentPropertyMapperGreenMin != nil {
		body.SetPersistentPropertyMapperGreenMin(*options.PersistentPropertyMapperGreenMin)
	}
	if options.PersistentPropertyMapperMapBlueTo != nil {
		body.SetPersistentPropertyMapperMapBlueTo(*options.PersistentPropertyMapperMapBlueTo)
	}
	if options.PersistentPropertyMapperMapGreenTo != nil {
		body.SetPersistentPropertyMapperMapGreenTo(*options.PersistentPropertyMapperMapGreenTo)
	}
	if options.PersistentPropertyMapperMapRedTo != nil {
		body.SetPersistentPropertyMapperMapRedTo(*options.PersistentPropertyMapperMapRedTo)
	}
	if options.PersistentPropertyMapperRedMax != nil {
		body.SetPersistentPropertyMapperRedMax(*options.PersistentPropertyMapperRedMax)
	}
	if options.PersistentPropertyMapperRedMin != nil {
		body.SetPersistentPropertyMapperRedMin(*options.PersistentPropertyMapperRedMin)
	}
	if options.PersistentPropertyMapperUseLayerAsMap != nil {
		body.SetPersistentPropertyMapperUseLayerAsMap(*options.PersistentPropertyMapperUseLayerAsMap)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.RepelAffectsAgeFeather != nil {
		body.SetRepelAffectsAgeFeather(*options.RepelAffectsAgeFeather)
	}
	if options.RepelAffectsCharacters != nil {
		body.SetRepelAffectsCharacters(*options.RepelAffectsCharacters)
	}
	if options.RepelAffectsOlderYoungerThan != nil {
		body.SetRepelAffectsOlderYoungerThan(*options.RepelAffectsOlderYoungerThan)
	}
	if options.RepelAffectsParticlesFrom != nil {
		body.SetRepelAffectsParticlesFrom(*options.RepelAffectsParticlesFrom)
	}
	if options.RepelAffectsSelectionMap != nil {
		body.SetRepelAffectsSelectionMap(*options.RepelAffectsSelectionMap)
	}
	if options.RepelRepelForce != nil {
		body.SetRepelRepelForce(*options.RepelRepelForce)
	}
	if options.RepelRepelForceRadius != nil {
		body.SetRepelRepelForceRadius(*options.RepelRepelForceRadius)
	}
	if options.RepelRepellerAgeFeather != nil {
		body.SetRepelRepellerAgeFeather(*options.RepelRepellerAgeFeather)
	}
	if options.RepelRepellerCharacters != nil {
		body.SetRepelRepellerCharacters(*options.RepelRepellerCharacters)
	}
	if options.RepelRepellerOlderYoungerThan != nil {
		body.SetRepelRepellerOlderYoungerThan(*options.RepelRepellerOlderYoungerThan)
	}
	if options.RepelRepellerParticlesFrom != nil {
		body.SetRepelRepellerParticlesFrom(*options.RepelRepellerParticlesFrom)
	}
	if options.RepelRepellerSelectionMap != nil {
		body.SetRepelRepellerSelectionMap(*options.RepelRepellerSelectionMap)
	}
	if options.WallAffectsAgeFeather != nil {
		body.SetWallAffectsAgeFeather(*options.WallAffectsAgeFeather)
	}
	if options.WallAffectsCharacters != nil {
		body.SetWallAffectsCharacters(*options.WallAffectsCharacters)
	}
	if options.WallAffectsOlderYoungerThan != nil {
		body.SetWallAffectsOlderYoungerThan(*options.WallAffectsOlderYoungerThan)
	}
	if options.WallAffectsParticlesFrom != nil {
		body.SetWallAffectsParticlesFrom(*options.WallAffectsParticlesFrom)
	}
	if options.WallAffectsSelectionMap != nil {
		body.SetWallAffectsSelectionMap(*options.WallAffectsSelectionMap)
	}
	if options.WallWallBoundary != nil {
		body.SetWallWallBoundary(*options.WallWallBoundary)
	}
	return c.api().CreateParticlePlayground(ctx).CreateParticlePlaygroundRequest(*body).Execute()
}

// CreatePixelScatter: Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Pixel Scatter` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreatePixelScatter(ctx context.Context, options osbClient.CreatePixelScatterOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePixelScatterRequest()
	if options.LeftTwist != nil {
		body.SetLeftTwist(*options.LeftTwist)
	}
	if options.RightTwist != nil {
		body.SetRightTwist(*options.RightTwist)
	}
	if options.Scatter != nil {
		body.SetScatter(*options.Scatter)
	}
	if options.TransferMode != nil {
		body.SetTransferMode(*options.TransferMode)
	}
	return c.api().CreatePixelScatter(ctx).CreatePixelScatterRequest(*body).Execute()
}

// CreatePixelShatter: Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Pixel Shatter` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreatePixelShatter(ctx context.Context, options osbClient.CreatePixelShatterOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePixelShatterRequest()
	if options.DirectionRandomness != nil {
		body.SetDirectionRandomness(*options.DirectionRandomness)
	}
	if options.EnableDepthSort != nil {
		body.SetEnableDepthSort(*options.EnableDepthSort)
	}
	if options.Force != nil {
		body.SetForce(*options.Force)
	}
	if options.ForceCenter != nil {
		body.SetForceCenter(*options.ForceCenter)
	}
	if options.Gravity != nil {
		body.SetGravity(*options.Gravity)
	}
	if options.GridSpacing != nil {
		body.SetGridSpacing(*options.GridSpacing)
	}
	if options.Object != nil {
		body.SetObject(*options.Object)
	}
	if options.SpeedRandomness != nil {
		body.SetSpeedRandomness(*options.SpeedRandomness)
	}
	if options.Spinning != nil {
		body.SetSpinning(*options.Spinning)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	return c.api().CreatePixelShatter(ctx).CreatePixelShatterRequest(*body).Execute()
}

// CreateRainfall: Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Rainfall` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateRainfall(ctx context.Context, options osbClient.CreateRainfallOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateRainfallRequest()
	if options.BackgroundReflectionInfluence != nil {
		body.SetBackgroundReflectionInfluence(*options.BackgroundReflectionInfluence)
	}
	if options.BackgroundReflectionSpreadHeight != nil {
		body.SetBackgroundReflectionSpreadHeight(*options.BackgroundReflectionSpreadHeight)
	}
	if options.BackgroundReflectionSpreadWidth != nil {
		body.SetBackgroundReflectionSpreadWidth(*options.BackgroundReflectionSpreadWidth)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.CompositeWithOriginal != nil {
		body.SetCompositeWithOriginal(*options.CompositeWithOriginal)
	}
	if options.Drops != nil {
		body.SetDrops(*options.Drops)
	}
	if options.ExtrasAppearance != nil {
		body.SetExtrasAppearance(*options.ExtrasAppearance)
	}
	if options.ExtrasEmbedDepth != nil {
		body.SetExtrasEmbedDepth(*options.ExtrasEmbedDepth)
	}
	if options.ExtrasGroundLevel != nil {
		body.SetExtrasGroundLevel(*options.ExtrasGroundLevel)
	}
	if options.ExtrasOffset != nil {
		body.SetExtrasOffset(*options.ExtrasOffset)
	}
	if options.ExtrasRandomSeed != nil {
		body.SetExtrasRandomSeed(*options.ExtrasRandomSeed)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.SceneDepth != nil {
		body.SetSceneDepth(*options.SceneDepth)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	if options.Speed != nil {
		body.SetSpeed(*options.Speed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.TransferMode != nil {
		body.SetTransferMode(*options.TransferMode)
	}
	if options.Wind != nil {
		body.SetWind(*options.Wind)
	}
	if options.WindVariation != nil {
		body.SetWindVariation(*options.WindVariation)
	}
	return c.api().CreateRainfall(ctx).CreateRainfallRequest(*body).Execute()
}

// CreateShatter: Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Shatter` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateShatter(ctx context.Context, options osbClient.CreateShatterOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateShatterRequest()
	if options.CameraPositionCameraZ != nil {
		body.SetCameraPositionCameraZ(*options.CameraPositionCameraZ)
	}
	if options.CameraPositionFocalLength != nil {
		body.SetCameraPositionFocalLength(*options.CameraPositionFocalLength)
	}
	if options.CameraPositionTransformOrder != nil {
		body.SetCameraPositionTransformOrder(*options.CameraPositionTransformOrder)
	}
	if options.CameraPositionXRotation != nil {
		body.SetCameraPositionXRotation(*options.CameraPositionXRotation)
	}
	if options.CameraPositionXyPosition != nil {
		body.SetCameraPositionXyPosition(*options.CameraPositionXyPosition)
	}
	if options.CameraPositionYRotation != nil {
		body.SetCameraPositionYRotation(*options.CameraPositionYRotation)
	}
	if options.CameraPositionZRotation != nil {
		body.SetCameraPositionZRotation(*options.CameraPositionZRotation)
	}
	if options.CameraSystem != nil {
		body.SetCameraSystem(*options.CameraSystem)
	}
	if options.CornerPinsAutoFocalLength != nil {
		body.SetCornerPinsAutoFocalLength(*options.CornerPinsAutoFocalLength)
	}
	if options.CornerPinsFocalLength != nil {
		body.SetCornerPinsFocalLength(*options.CornerPinsFocalLength)
	}
	if options.CornerPinsLowerLeftCorner != nil {
		body.SetCornerPinsLowerLeftCorner(*options.CornerPinsLowerLeftCorner)
	}
	if options.CornerPinsLowerRightCorner != nil {
		body.SetCornerPinsLowerRightCorner(*options.CornerPinsLowerRightCorner)
	}
	if options.CornerPinsUpperLeftCorner != nil {
		body.SetCornerPinsUpperLeftCorner(*options.CornerPinsUpperLeftCorner)
	}
	if options.CornerPinsUpperRightCorner != nil {
		body.SetCornerPinsUpperRightCorner(*options.CornerPinsUpperRightCorner)
	}
	if options.Force1Force1Depth != nil {
		body.SetForce1Force1Depth(*options.Force1Force1Depth)
	}
	if options.Force1Force1Position != nil {
		body.SetForce1Force1Position(*options.Force1Force1Position)
	}
	if options.Force1Force1Radius != nil {
		body.SetForce1Force1Radius(*options.Force1Force1Radius)
	}
	if options.Force1Force1Strength != nil {
		body.SetForce1Force1Strength(*options.Force1Force1Strength)
	}
	if options.Force2Force2Depth != nil {
		body.SetForce2Force2Depth(*options.Force2Force2Depth)
	}
	if options.Force2Force2Position != nil {
		body.SetForce2Force2Position(*options.Force2Force2Position)
	}
	if options.Force2Force2Radius != nil {
		body.SetForce2Force2Radius(*options.Force2Force2Radius)
	}
	if options.Force2Force2Strength != nil {
		body.SetForce2Force2Strength(*options.Force2Force2Strength)
	}
	if options.GradientGradientLayer != nil {
		body.SetGradientGradientLayer(*options.GradientGradientLayer)
	}
	if options.GradientInvertGradient != nil {
		body.SetGradientInvertGradient(*options.GradientInvertGradient)
	}
	if options.GradientShatterThreshold != nil {
		body.SetGradientShatterThreshold(*options.GradientShatterThreshold)
	}
	if options.LightingAmbientLight != nil {
		body.SetLightingAmbientLight(*options.LightingAmbientLight)
	}
	if options.LightingLightColor != nil {
		body.SetLightingLightColor(*options.LightingLightColor)
	}
	if options.LightingLightDepth != nil {
		body.SetLightingLightDepth(*options.LightingLightDepth)
	}
	if options.LightingLightIntensity != nil {
		body.SetLightingLightIntensity(*options.LightingLightIntensity)
	}
	if options.LightingLightPosition != nil {
		body.SetLightingLightPosition(*options.LightingLightPosition)
	}
	if options.LightingLightType != nil {
		body.SetLightingLightType(*options.LightingLightType)
	}
	if options.MaterialDiffuse != nil {
		body.SetMaterialDiffuse(*options.MaterialDiffuse)
	}
	if options.MaterialHighlightSharpness != nil {
		body.SetMaterialHighlightSharpness(*options.MaterialHighlightSharpness)
	}
	if options.MaterialSpecular != nil {
		body.SetMaterialSpecular(*options.MaterialSpecular)
	}
	if options.PhysicsGravity != nil {
		body.SetPhysicsGravity(*options.PhysicsGravity)
	}
	if options.PhysicsGravityDirection != nil {
		body.SetPhysicsGravityDirection(*options.PhysicsGravityDirection)
	}
	if options.PhysicsGravityInclination != nil {
		body.SetPhysicsGravityInclination(*options.PhysicsGravityInclination)
	}
	if options.PhysicsMassVariance != nil {
		body.SetPhysicsMassVariance(*options.PhysicsMassVariance)
	}
	if options.PhysicsRandomness != nil {
		body.SetPhysicsRandomness(*options.PhysicsRandomness)
	}
	if options.PhysicsRotationSpeed != nil {
		body.SetPhysicsRotationSpeed(*options.PhysicsRotationSpeed)
	}
	if options.PhysicsTumbleAxis != nil {
		body.SetPhysicsTumbleAxis(*options.PhysicsTumbleAxis)
	}
	if options.PhysicsViscosity != nil {
		body.SetPhysicsViscosity(*options.PhysicsViscosity)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.Render != nil {
		body.SetRender(*options.Render)
	}
	if options.ShapeCustomShatterMap != nil {
		body.SetShapeCustomShatterMap(*options.ShapeCustomShatterMap)
	}
	if options.ShapeDirection != nil {
		body.SetShapeDirection(*options.ShapeDirection)
	}
	if options.ShapeExtrusionDepth != nil {
		body.SetShapeExtrusionDepth(*options.ShapeExtrusionDepth)
	}
	if options.ShapeOrigin != nil {
		body.SetShapeOrigin(*options.ShapeOrigin)
	}
	if options.ShapePattern != nil {
		body.SetShapePattern(*options.ShapePattern)
	}
	if options.ShapeRepetitions != nil {
		body.SetShapeRepetitions(*options.ShapeRepetitions)
	}
	if options.ShapeWhiteTilesFixed != nil {
		body.SetShapeWhiteTilesFixed(*options.ShapeWhiteTilesFixed)
	}
	if options.TexturesBackLayer != nil {
		body.SetTexturesBackLayer(*options.TexturesBackLayer)
	}
	if options.TexturesBackMode != nil {
		body.SetTexturesBackMode(*options.TexturesBackMode)
	}
	if options.TexturesColor != nil {
		body.SetTexturesColor(*options.TexturesColor)
	}
	if options.TexturesFrontLayer != nil {
		body.SetTexturesFrontLayer(*options.TexturesFrontLayer)
	}
	if options.TexturesFrontMode != nil {
		body.SetTexturesFrontMode(*options.TexturesFrontMode)
	}
	if options.TexturesOpacity != nil {
		body.SetTexturesOpacity(*options.TexturesOpacity)
	}
	if options.TexturesSideLayer != nil {
		body.SetTexturesSideLayer(*options.TexturesSideLayer)
	}
	if options.TexturesSideMode != nil {
		body.SetTexturesSideMode(*options.TexturesSideMode)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	return c.api().CreateShatter(ctx).CreateShatterRequest(*body).Execute()
}

// CreateSnowfall: Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Snowfall` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateSnowfall(ctx context.Context, options osbClient.CreateSnowfallOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSnowfallRequest()
	if options.BackgroundIlluminationInfluence != nil {
		body.SetBackgroundIlluminationInfluence(*options.BackgroundIlluminationInfluence)
	}
	if options.BackgroundIlluminationSpreadHeight != nil {
		body.SetBackgroundIlluminationSpreadHeight(*options.BackgroundIlluminationSpreadHeight)
	}
	if options.BackgroundIlluminationSpreadWidth != nil {
		body.SetBackgroundIlluminationSpreadWidth(*options.BackgroundIlluminationSpreadWidth)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.CompositeWithOriginal != nil {
		body.SetCompositeWithOriginal(*options.CompositeWithOriginal)
	}
	if options.ExtrasEmbedDepth != nil {
		body.SetExtrasEmbedDepth(*options.ExtrasEmbedDepth)
	}
	if options.ExtrasGroundLevel != nil {
		body.SetExtrasGroundLevel(*options.ExtrasGroundLevel)
	}
	if options.ExtrasOffset != nil {
		body.SetExtrasOffset(*options.ExtrasOffset)
	}
	if options.ExtrasRandomSeed != nil {
		body.SetExtrasRandomSeed(*options.ExtrasRandomSeed)
	}
	if options.Flakes != nil {
		body.SetFlakes(*options.Flakes)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.SceneDepth != nil {
		body.SetSceneDepth(*options.SceneDepth)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	if options.SizeVariation != nil {
		body.SetSizeVariation(*options.SizeVariation)
	}
	if options.Speed != nil {
		body.SetSpeed(*options.Speed)
	}
	if options.SpeedVariation != nil {
		body.SetSpeedVariation(*options.SpeedVariation)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.TransferMode != nil {
		body.SetTransferMode(*options.TransferMode)
	}
	if options.WiggleFlakeFlatness != nil {
		body.SetWiggleFlakeFlatness(*options.WiggleFlakeFlatness)
	}
	if options.WiggleStochasticWiggle != nil {
		body.SetWiggleStochasticWiggle(*options.WiggleStochasticWiggle)
	}
	if options.WiggleWiggleAmount != nil {
		body.SetWiggleWiggleAmount(*options.WiggleWiggleAmount)
	}
	if options.WiggleWiggleAmountVariation != nil {
		body.SetWiggleWiggleAmountVariation(*options.WiggleWiggleAmountVariation)
	}
	if options.WiggleWiggleFrequency != nil {
		body.SetWiggleWiggleFrequency(*options.WiggleWiggleFrequency)
	}
	if options.WiggleWiggleFrequencyVariation != nil {
		body.SetWiggleWiggleFrequencyVariation(*options.WiggleWiggleFrequencyVariation)
	}
	if options.Wind != nil {
		body.SetWind(*options.Wind)
	}
	if options.WindVariation != nil {
		body.SetWindVariation(*options.WindVariation)
	}
	return c.api().CreateSnowfall(ctx).CreateSnowfallRequest(*body).Execute()
}

// CreateStarfield: Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Starfield` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateStarfield(ctx context.Context, options osbClient.CreateStarfieldOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateStarfieldRequest()
	if options.BlendWithOriginal != nil {
		body.SetBlendWithOriginal(*options.BlendWithOriginal)
	}
	if options.GridSpacing != nil {
		body.SetGridSpacing(*options.GridSpacing)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.Scatter != nil {
		body.SetScatter(*options.Scatter)
	}
	if options.Shading != nil {
		body.SetShading(*options.Shading)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	if options.Speed != nil {
		body.SetSpeed(*options.Speed)
	}
	return c.api().CreateStarfield(ctx).CreateStarfieldRequest(*body).Execute()
}

// CreateSurfaceFibers: Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Surface Fibers` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateSurfaceFibers(ctx context.Context, options osbClient.CreateSurfaceFibersOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateSurfaceFibersRequest()
	if options.ConstantMass != nil {
		body.SetConstantMass(*options.ConstantMass)
	}
	if options.Density != nil {
		body.SetDensity(*options.Density)
	}
	if options.HairColorBrightness != nil {
		body.SetHairColorBrightness(*options.HairColorBrightness)
	}
	if options.HairColorColorInheritance != nil {
		body.SetHairColorColorInheritance(*options.HairColorColorInheritance)
	}
	if options.HairColorHairColor != nil {
		body.SetHairColorHairColor(*options.HairColorHairColor)
	}
	if options.HairColorOpacity != nil {
		body.SetHairColorOpacity(*options.HairColorOpacity)
	}
	if options.HairfallMapAddNoise != nil {
		body.SetHairfallMapAddNoise(*options.HairfallMapAddNoise)
	}
	if options.HairfallMapMapLayer != nil {
		body.SetHairfallMapMapLayer(*options.HairfallMapMapLayer)
	}
	if options.HairfallMapMapProperty != nil {
		body.SetHairfallMapMapProperty(*options.HairfallMapMapProperty)
	}
	if options.HairfallMapMapSoftness != nil {
		body.SetHairfallMapMapSoftness(*options.HairfallMapMapSoftness)
	}
	if options.HairfallMapMapStrength != nil {
		body.SetHairfallMapMapStrength(*options.HairfallMapMapStrength)
	}
	if options.Length != nil {
		body.SetLength(*options.Length)
	}
	if options.LightLightDirection != nil {
		body.SetLightLightDirection(*options.LightLightDirection)
	}
	if options.LightLightIntensity != nil {
		body.SetLightLightIntensity(*options.LightLightIntensity)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.ShadingAmbient != nil {
		body.SetShadingAmbient(*options.ShadingAmbient)
	}
	if options.ShadingDiffuse != nil {
		body.SetShadingDiffuse(*options.ShadingDiffuse)
	}
	if options.ShadingRoughness != nil {
		body.SetShadingRoughness(*options.ShadingRoughness)
	}
	if options.ShadingSpecular != nil {
		body.SetShadingSpecular(*options.ShadingSpecular)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	return c.api().CreateSurfaceFibers(ctx).CreateSurfaceFibersRequest(*body).Execute()
}

// CreateWaterRipples: Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Water Ripples` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateWaterRipples(ctx context.Context, options osbClient.CreateWaterRipplesOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateWaterRipplesRequest()
	if options.Displacement != nil {
		body.SetDisplacement(*options.Displacement)
	}
	if options.DripRate != nil {
		body.SetDripRate(*options.DripRate)
	}
	if options.LightLightColor != nil {
		body.SetLightLightColor(*options.LightLightColor)
	}
	if options.LightLightDirection != nil {
		body.SetLightLightDirection(*options.LightLightDirection)
	}
	if options.LightLightHeight != nil {
		body.SetLightLightHeight(*options.LightLightHeight)
	}
	if options.LightLightIntensity != nil {
		body.SetLightLightIntensity(*options.LightLightIntensity)
	}
	if options.LightLightPosition != nil {
		body.SetLightLightPosition(*options.LightLightPosition)
	}
	if options.LightLightType != nil {
		body.SetLightLightType(*options.LightLightType)
	}
	if options.LightUsing != nil {
		body.SetLightUsing(*options.LightUsing)
	}
	if options.Longevity != nil {
		body.SetLongevity(*options.Longevity)
	}
	if options.RippleHeight != nil {
		body.SetRippleHeight(*options.RippleHeight)
	}
	if options.Rippling != nil {
		body.SetRippling(*options.Rippling)
	}
	if options.ShadingAmbient != nil {
		body.SetShadingAmbient(*options.ShadingAmbient)
	}
	if options.ShadingDiffuse != nil {
		body.SetShadingDiffuse(*options.ShadingDiffuse)
	}
	if options.ShadingMetal != nil {
		body.SetShadingMetal(*options.ShadingMetal)
	}
	if options.ShadingRoughness != nil {
		body.SetShadingRoughness(*options.ShadingRoughness)
	}
	if options.ShadingSpecular != nil {
		body.SetShadingSpecular(*options.ShadingSpecular)
	}
	if options.Spreading != nil {
		body.SetSpreading(*options.Spreading)
	}
	return c.api().CreateWaterRipples(ctx).CreateWaterRipplesRequest(*body).Execute()
}

// CreateWaveWorld: Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Wave World` Simulation effect.
//
// returns: The configured effect model
func (c simulationEffectsBase) CreateWaveWorld(ctx context.Context, options osbClient.CreateWaveWorldOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateWaveWorldRequest()
	if options.GroundGround != nil {
		body.SetGroundGround(*options.GroundGround)
	}
	if options.GroundHeight != nil {
		body.SetGroundHeight(*options.GroundHeight)
	}
	if options.GroundSteepness != nil {
		body.SetGroundSteepness(*options.GroundSteepness)
	}
	if options.GroundWaveStrength != nil {
		body.SetGroundWaveStrength(*options.GroundWaveStrength)
	}
	if options.HeightMapControlsBrightness != nil {
		body.SetHeightMapControlsBrightness(*options.HeightMapControlsBrightness)
	}
	if options.HeightMapControlsContrast != nil {
		body.SetHeightMapControlsContrast(*options.HeightMapControlsContrast)
	}
	if options.HeightMapControlsGamma != nil {
		body.SetHeightMapControlsGamma(*options.HeightMapControlsGamma)
	}
	if options.HeightMapControlsRenderDryAreasAs != nil {
		body.SetHeightMapControlsRenderDryAreasAs(*options.HeightMapControlsRenderDryAreasAs)
	}
	if options.HeightMapControlsTransparency != nil {
		body.SetHeightMapControlsTransparency(*options.HeightMapControlsTransparency)
	}
	if options.Producer1Producer1Amplitude != nil {
		body.SetProducer1Producer1Amplitude(*options.Producer1Producer1Amplitude)
	}
	if options.Producer1Producer1Angle != nil {
		body.SetProducer1Producer1Angle(*options.Producer1Producer1Angle)
	}
	if options.Producer1Producer1Frequency != nil {
		body.SetProducer1Producer1Frequency(*options.Producer1Producer1Frequency)
	}
	if options.Producer1Producer1Length != nil {
		body.SetProducer1Producer1Length(*options.Producer1Producer1Length)
	}
	if options.Producer1Producer1Phase != nil {
		body.SetProducer1Producer1Phase(*options.Producer1Producer1Phase)
	}
	if options.Producer1Producer1Position != nil {
		body.SetProducer1Producer1Position(*options.Producer1Producer1Position)
	}
	if options.Producer1Producer1Type != nil {
		body.SetProducer1Producer1Type(*options.Producer1Producer1Type)
	}
	if options.Producer1Producer1Width != nil {
		body.SetProducer1Producer1Width(*options.Producer1Producer1Width)
	}
	if options.Producer2Producer2Amplitude != nil {
		body.SetProducer2Producer2Amplitude(*options.Producer2Producer2Amplitude)
	}
	if options.Producer2Producer2Angle != nil {
		body.SetProducer2Producer2Angle(*options.Producer2Producer2Angle)
	}
	if options.Producer2Producer2Frequency != nil {
		body.SetProducer2Producer2Frequency(*options.Producer2Producer2Frequency)
	}
	if options.Producer2Producer2Length != nil {
		body.SetProducer2Producer2Length(*options.Producer2Producer2Length)
	}
	if options.Producer2Producer2Phase != nil {
		body.SetProducer2Producer2Phase(*options.Producer2Producer2Phase)
	}
	if options.Producer2Producer2Position != nil {
		body.SetProducer2Producer2Position(*options.Producer2Producer2Position)
	}
	if options.Producer2Producer2Type != nil {
		body.SetProducer2Producer2Type(*options.Producer2Producer2Type)
	}
	if options.Producer2Producer2Width != nil {
		body.SetProducer2Producer2Width(*options.Producer2Producer2Width)
	}
	if options.SimulationDamping != nil {
		body.SetSimulationDamping(*options.SimulationDamping)
	}
	if options.SimulationGridResDownsamples != nil {
		body.SetSimulationGridResDownsamples(*options.SimulationGridResDownsamples)
	}
	if options.SimulationGridResolution != nil {
		body.SetSimulationGridResolution(*options.SimulationGridResolution)
	}
	if options.SimulationPreRoll != nil {
		body.SetSimulationPreRoll(*options.SimulationPreRoll)
	}
	if options.SimulationReflectEdges != nil {
		body.SetSimulationReflectEdges(*options.SimulationReflectEdges)
	}
	if options.SimulationWaveSpeed != nil {
		body.SetSimulationWaveSpeed(*options.SimulationWaveSpeed)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	if options.WireframeControlsHorizontalRotation != nil {
		body.SetWireframeControlsHorizontalRotation(*options.WireframeControlsHorizontalRotation)
	}
	if options.WireframeControlsVerticalRotation != nil {
		body.SetWireframeControlsVerticalRotation(*options.WireframeControlsVerticalRotation)
	}
	if options.WireframeControlsVerticalScale != nil {
		body.SetWireframeControlsVerticalScale(*options.WireframeControlsVerticalScale)
	}
	return c.api().CreateWaveWorld(ctx).CreateWaveWorldRequest(*body).Execute()
}
