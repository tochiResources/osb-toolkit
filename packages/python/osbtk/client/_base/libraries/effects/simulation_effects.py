from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.simulation_effects_api import SimulationEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_ball_grid_request import CreateBallGridRequest
from osbtk.models.api.effects.create_bubbles_request import CreateBubblesRequest
from osbtk.models.api.effects.create_card_dance_request import CreateCardDanceRequest
from osbtk.models.api.effects.create_caustics_request import CreateCausticsRequest
from osbtk.models.api.effects.create_foam_request import CreateFoamRequest
from osbtk.models.api.effects.create_liquid_particles_request import CreateLiquidParticlesRequest
from osbtk.models.api.effects.create_particle_emitter2_d_request import CreateParticleEmitter2DRequest
from osbtk.models.api.effects.create_particle_emitter3_d_request import CreateParticleEmitter3DRequest
from osbtk.models.api.effects.create_particle_playground_request import CreateParticlePlaygroundRequest
from osbtk.models.api.effects.create_pixel_scatter_request import CreatePixelScatterRequest
from osbtk.models.api.effects.create_pixel_shatter_request import CreatePixelShatterRequest
from osbtk.models.api.effects.create_rainfall_request import CreateRainfallRequest
from osbtk.models.api.effects.create_shatter_request import CreateShatterRequest
from osbtk.models.api.effects.create_snowfall_request import CreateSnowfallRequest
from osbtk.models.api.effects.create_starfield_request import CreateStarfieldRequest
from osbtk.models.api.effects.create_surface_fibers_request import CreateSurfaceFibersRequest
from osbtk.models.api.effects.create_water_ripples_request import CreateWaterRipplesRequest
from osbtk.models.api.effects.create_wave_world_request import CreateWaveWorldRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateBallGridOptions, CreateBubblesOptions, CreateCardDanceOptions, CreateCausticsOptions, CreateFoamOptions, CreateLiquidParticlesOptions, CreateParticleEmitter2DOptions, CreateParticleEmitter3DOptions, CreateParticlePlaygroundOptions, CreatePixelScatterOptions, CreatePixelShatterOptions, CreateRainfallOptions, CreateShatterOptions, CreateSnowfallOptions, CreateStarfieldOptions, CreateSurfaceFibersOptions, CreateWaterRipplesOptions, CreateWaveWorldOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class SimulationEffects(ABC):
    """The stateless osb_client `SimulationEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `SimulationEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> SimulationEffectsAPI:
        """Returns the generated `SimulationEffects` API bound to the stateless native bridge."""
        return SimulationEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_ball_grid(cls, gridSpacing: Optional[float], ballSize: Optional[float], coloring: Optional[int], shading: Optional[float], scatter: Optional[float], scatterMotion: Optional[float], displace: Optional[float], displaceProperty: Optional[int], twistAngle: Optional[float], twistProperty: Optional[int], rotationAxis: Optional[int], rotation: Optional[float]) -> Effect:
        """Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            gridSpacing: Grid Spacing [range 1..200].
            ballSize: Ball Size [range 0..400].
            coloring: Coloring (0: Crisp, 1: Medium, 2: Smooth).
            shading: Shading [range -100..100].
            scatter: Scatter [range 0..2000].
            scatterMotion: Scatter Motion.
            displace: Displace [range -1000..1000].
            displaceProperty: Displace Property (0: Red, 1: Green, 2: Blue, 3: Brightness, 4: Saturation, 5: RGB, 6: Radius, 7: Diamond, 8: Spherize).
            twistAngle: Twist Angle.
            twistProperty: Twist Property (0: X Axis, 1: Y Axis, 2: Radius, 3: Brightness).
            rotationAxis: Rotation Axis (0: X Axis, 1: Y Axis, 2: Z Axis, 3: XY Axis, 4: XZ Axis, 5: YZ Axis, 6: XYZ Axis).
            rotation: Rotation.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_ball_grid(cls, options: CreateBallGridOptions) -> Effect:
        """Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Ball Grid` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_ball_grid(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBallGridOptions) else CreateBallGridOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_ball_grid(CreateBallGridRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_bubbles(cls, bubbleAmount: Optional[float], bubbleSpeed: Optional[float], wobbleAmplitude: Optional[float], wobbleFrequency: Optional[float], bubbleSize: Optional[float], reflectionType: Optional[int], shadingType: Optional[int]) -> Effect:
        """Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            bubbleAmount: Bubble Amount [range 0..10000].
            bubbleSpeed: Bubble Speed [range -10..10].
            wobbleAmplitude: Wobble Amplitude [range 0..500].
            wobbleFrequency: Wobble Frequency [range 0..50].
            bubbleSize: Bubble Size [range 0..20].
            reflectionType: Reflection Type (0: Liquid, 1: Metal).
            shadingType: Shading Type (0: None, 1: Lighten, 2: Darken, 3: Fade Inwards, 4: Fade Outwards).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_bubbles(cls, options: CreateBubblesOptions) -> Effect:
        """Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Bubbles` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_bubbles(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBubblesOptions) else CreateBubblesOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_bubbles(CreateBubblesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_card_dance(cls, rowsColumns: Optional[int], rows: Optional[float], columns: Optional[float], backLayer: Optional[int], gradientLayer1: Optional[int], gradientLayer2: Optional[int], rotationOrder: Optional[int], transformationOrder: Optional[int], xPositionXPosSource: Optional[int], xPositionXPosMultiplier: Optional[float], xPositionXPosOffset: Optional[float], yPositionYPosSource: Optional[int], yPositionYPosMultiplier: Optional[float], yPositionYPosOffset: Optional[float], zPositionZPosSource: Optional[int], zPositionZPosMultiplier: Optional[float], zPositionZPosOffset: Optional[float], xRotationXRotSource: Optional[int], xRotationXRotMultiplier: Optional[float], xRotationXRotOffset: Optional[float], yRotationYRotSource: Optional[int], yRotationYRotMultiplier: Optional[float], yRotationYRotOffset: Optional[float], zRotationZRotSource: Optional[int], zRotationZRotMultiplier: Optional[float], zRotationZRotOffset: Optional[float], xScaleXScaleSource: Optional[int], xScaleXScaleMultiplier: Optional[float], xScaleXScaleOffset: Optional[float], yScaleYScaleSource: Optional[int], yScaleYScaleMultiplier: Optional[float], yScaleYScaleOffset: Optional[float], cameraSystem: Optional[int], cameraPositionXRotation: Optional[float], cameraPositionYRotation: Optional[float], cameraPositionZRotation: Optional[float], cameraPositionXyPosition: Optional[Vector2], cameraPositionCameraZ: Optional[float], cameraPositionFocalLength: Optional[float], cameraPositionTransformOrder: Optional[int], cornerPinsUpperLeftCorner: Optional[Vector2], cornerPinsUpperRightCorner: Optional[Vector2], cornerPinsLowerLeftCorner: Optional[Vector2], cornerPinsLowerRightCorner: Optional[Vector2], cornerPinsAutoFocalLength: Optional[bool], cornerPinsFocalLength: Optional[float], lightingLightType: Optional[int], lightingLightIntensity: Optional[float], lightingLightColor: Optional[Color4], lightingLightPosition: Optional[Vector2], lightingLightDepth: Optional[float], lightingAmbientLight: Optional[float], materialDiffuse: Optional[float], materialSpecular: Optional[float], materialHighlightSharpness: Optional[float]) -> Effect:
        """Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            rowsColumns: Rows & Columns (0: Independent, 1: Columns Follows Rows).
            rows: Rows [range 1..1000].
            columns: Columns [range 1..1000].
            backLayer: Back Layer.
            gradientLayer1: Gradient Layer 1.
            gradientLayer2: Gradient Layer 2.
            rotationOrder: Rotation Order (0: XYZ, 1: XZY, 2: YXZ, 3: YZX, 4: ZXY, 5: ZYX).
            transformationOrder: Transformation Order (0: Scale, Rotate, Position, 1: Scale, Position, Rotate, 2: Rotate, Position, Scale, 3: Rotate, Scale, Position, 4: Position, Scale, Rotate, 5: Position, Rotate, Scale).
            xPositionXPosSource: Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
            xPositionXPosMultiplier: Multiplier [range -100..100].
            xPositionXPosOffset: Offset [range -100..100].
            yPositionYPosSource: Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
            yPositionYPosMultiplier: Multiplier [range -100..100].
            yPositionYPosOffset: Offset [range -100..100].
            zPositionZPosSource: Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
            zPositionZPosMultiplier: Multiplier [range -100..100].
            zPositionZPosOffset: Offset [range -100..100].
            xRotationXRotSource: Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
            xRotationXRotMultiplier: Multiplier [range -3600..3600].
            xRotationXRotOffset: Offset [range -3600..3600].
            yRotationYRotSource: Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
            yRotationYRotMultiplier: Multiplier [range -3600..3600].
            yRotationYRotOffset: Offset [range -3600..3600].
            zRotationZRotSource: Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
            zRotationZRotMultiplier: Multiplier [range -3600..3600].
            zRotationZRotOffset: Offset [range -3600..3600].
            xScaleXScaleSource: Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
            xScaleXScaleMultiplier: Multiplier [range -100..100].
            xScaleXScaleOffset: Offset [range -100..100].
            yScaleYScaleSource: Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
            yScaleYScaleMultiplier: Multiplier [range -100..100].
            yScaleYScaleOffset: Offset [range -100..100].
            cameraSystem: Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
            cameraPositionXRotation: X Rotation.
            cameraPositionYRotation: Y Rotation.
            cameraPositionZRotation: Z Rotation.
            cameraPositionXyPosition: X, Y Position.
            cameraPositionCameraZ: Z Position [range 0.05..10].
            cameraPositionFocalLength: Focal Length [range 1..500].
            cameraPositionTransformOrder: Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
            cornerPinsUpperLeftCorner: Upper Left Corner.
            cornerPinsUpperRightCorner: Upper Right Corner.
            cornerPinsLowerLeftCorner: Lower Left Corner.
            cornerPinsLowerRightCorner: Lower Right Corner.
            cornerPinsAutoFocalLength: Auto Focal Length.
            cornerPinsFocalLength: Focal Length [range 1..500].
            lightingLightType: Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
            lightingLightIntensity: Light Intensity [range 0..4].
            lightingLightColor: Light Color.
            lightingLightPosition: Light Position.
            lightingLightDepth: Light Depth [range -10..10].
            lightingAmbientLight: Ambient Light [range 0..2].
            materialDiffuse: Diffuse Reflection [range 0..2].
            materialSpecular: Specular Reflection [range 0..2].
            materialHighlightSharpness: Highlight Sharpness [range 1..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_card_dance(cls, options: CreateCardDanceOptions) -> Effect:
        """Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Card Dance` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_card_dance(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCardDanceOptions) else CreateCardDanceOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_card_dance(CreateCardDanceRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_caustics(cls, bottomBottom: Optional[int], bottomScaling: Optional[float], bottomRepeatMode: Optional[int], bottomBottomSizeDiffers: Optional[int], bottomBlur: Optional[float], waterWaterSurface: Optional[int], waterWaveHeight: Optional[float], waterSmoothing: Optional[float], waterWaterDepth: Optional[float], waterRefractiveIndex: Optional[float], waterSurfaceColor: Optional[Color4], waterSurfaceOpacity: Optional[float], waterCausticsStrength: Optional[float], skySky: Optional[int], skyScaling: Optional[float], skyRepeatMode: Optional[int], skySkySizeDiffers: Optional[int], skyIntensity: Optional[float], skyConvergence: Optional[float], lightingLightType: Optional[int], lightingLightIntensity: Optional[float], lightingLightColor: Optional[Color4], lightingLightPosition: Optional[Vector2], lightingLightHeight: Optional[float], lightingAmbientLight: Optional[float], materialDiffuse: Optional[float], materialSpecular: Optional[float], materialHighlightSharpness: Optional[float]) -> Effect:
        """Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            bottomBottom: Bottom.
            bottomScaling: Scaling [range 0.01..10].
            bottomRepeatMode: Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
            bottomBottomSizeDiffers: If Layer Size Differs (0: Center, 1: Stretch to Fit).
            bottomBlur: Blur [range 0..100].
            waterWaterSurface: Water Surface.
            waterWaveHeight: Wave Height [range -1..1].
            waterSmoothing: Smoothing [range 0..100].
            waterWaterDepth: Water Depth [range 0..1].
            waterRefractiveIndex: Refractive Index [range 1..3].
            waterSurfaceColor: Surface Color.
            waterSurfaceOpacity: Surface Opacity [range 0..1].
            waterCausticsStrength: Caustics Strength [range 0..1].
            skySky: Sky.
            skyScaling: Scaling [range 0.01..10].
            skyRepeatMode: Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
            skySkySizeDiffers: If Layer Size Differs (0: Center, 1: Stretch to Fit).
            skyIntensity: Intensity [range 0..1].
            skyConvergence: Convergence [range 0..1].
            lightingLightType: Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
            lightingLightIntensity: Light Intensity [range 0..4].
            lightingLightColor: Light Color.
            lightingLightPosition: Light Position.
            lightingLightHeight: Light Height [range 0..10].
            lightingAmbientLight: Ambient Light [range 0..2].
            materialDiffuse: Diffuse Reflection [range 0..2].
            materialSpecular: Specular Reflection [range 0..2].
            materialHighlightSharpness: Highlight Sharpness [range 1..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_caustics(cls, options: CreateCausticsOptions) -> Effect:
        """Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Caustics` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_caustics(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCausticsOptions) else CreateCausticsOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_caustics(CreateCausticsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_foam(cls, view: Optional[int], producerProducerPoint: Optional[Vector2], producerProducerXSize: Optional[float], producerProducerYSize: Optional[float], producerProducerOrientation: Optional[float], producerZoomProducerPoint: Optional[bool], producerProductionRate: Optional[float], bubblesSize: Optional[float], bubblesSizeVariance: Optional[float], bubblesLifespan: Optional[float], bubblesGrowthSpeed: Optional[float], bubblesStrength: Optional[float], physicsInitialSpeed: Optional[float], physicsInitialDirection: Optional[float], physicsWindSpeed: Optional[float], physicsWindDirection: Optional[float], physicsTurbulence: Optional[float], physicsWobbleAmount: Optional[float], physicsRepulsion: Optional[float], physicsPopVelocity: Optional[float], physicsViscosity: Optional[float], physicsStickiness: Optional[float], zoom: Optional[float], universeSize: Optional[float], renderingBlendMode: Optional[int], renderingBubbleTexture: Optional[int], renderingBubbleTextureLayer: Optional[int], renderingBubbleOrientation: Optional[int], renderingEnvironmentMap: Optional[int], renderingReflectionStrength: Optional[float], renderingReflectionConvergence: Optional[float], flowMapFlowMap: Optional[int], flowMapFlowMapSteepness: Optional[float], flowMapFlowMapFits: Optional[int], flowMapSimulationQuality: Optional[int], randomSeed: Optional[float]) -> Effect:
        """Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            view: View (0: Draft, 1: Draft + Flow Map, 2: Rendered).
            producerProducerPoint: Producer Point.
            producerProducerXSize: Producer X Size [range 0..2].
            producerProducerYSize: Producer Y Size [range 0..2].
            producerProducerOrientation: Producer Orientation.
            producerZoomProducerPoint: Zoom Producer Point.
            producerProductionRate: Production Rate [range 0..50].
            bubblesSize: Size [range 0..10].
            bubblesSizeVariance: Size Variance [range 0..1].
            bubblesLifespan: Lifespan [range 1..30000].
            bubblesGrowthSpeed: Bubble Growth Speed [range 0.0001..10].
            bubblesStrength: Strength [range 0..100].
            physicsInitialSpeed: Initial Speed [range -100..100].
            physicsInitialDirection: Initial Direction.
            physicsWindSpeed: Wind Speed [range -100..100].
            physicsWindDirection: Wind Direction.
            physicsTurbulence: Turbulence [range 0..10].
            physicsWobbleAmount: Wobble Amount [range 0..10].
            physicsRepulsion: Repulsion [range 0..10].
            physicsPopVelocity: Pop Velocity [range -100..100].
            physicsViscosity: Viscosity [range 0..1].
            physicsStickiness: Stickiness [range 0..1].
            zoom: Zoom [range 0.01..50].
            universeSize: Universe Size [range 0.01..10].
            renderingBlendMode: Blend Mode (0: Transparent, 1: Solid Old on Top, 2: Solid New on Top).
            renderingBubbleTexture: Bubble Texture (0: Default Bubble, 1: Spit, 2: Bubblegum, 3: Dishwater, 4: Milky, 5: User Defined).
            renderingBubbleTextureLayer: Bubble Texture Layer.
            renderingBubbleOrientation: Bubble Orientation (0: Fixed, 1: Physical Orientation, 2: Bubble Velocity).
            renderingEnvironmentMap: Environment Map.
            renderingReflectionStrength: Reflection Strength [range 0..1].
            renderingReflectionConvergence: Reflection Convergence [range 0..1].
            flowMapFlowMap: Flow Map.
            flowMapFlowMapSteepness: Flow Map Steepness [range -100..100].
            flowMapFlowMapFits: Flow Map Fits (0: Background, 1: Universe).
            flowMapSimulationQuality: Simulation Quality (0: Normal, 1: High, 2: Intense).
            randomSeed: Random Seed [range 0..10000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_foam(cls, options: CreateFoamOptions) -> Effect:
        """Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Foam` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_foam(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFoamOptions) else CreateFoamOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_foam(CreateFoamRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_liquid_particles(cls, radiusX: Optional[float], radiusY: Optional[float], producer: Optional[Vector2], direction: Optional[float], velocity: Optional[float], birthRate: Optional[float], longevity: Optional[float], gravity: Optional[float], resistance: Optional[float], extra: Optional[float], animation: Optional[int], blobInfluence: Optional[float], influenceMap: Optional[int], blobBirthSize: Optional[float], blobDeathSize: Optional[float], lightUsing: Optional[int], lightLightIntensity: Optional[float], lightLightColor: Optional[Color4], lightLightType: Optional[int], lightLightHeight: Optional[float], lightLightPosition: Optional[Vector2], lightLightDirection: Optional[float], shadingAmbient: Optional[float], shadingDiffuse: Optional[float], shadingSpecular: Optional[float], shadingRoughness: Optional[float], shadingMetal: Optional[float], shadingMaterialOpacity: Optional[float]) -> Effect:
        """Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            radiusX: Radius X [range 0..2000].
            radiusY: Radius Y [range 0..2000].
            producer: Producer.
            direction: Direction.
            velocity: Velocity [range -20..20].
            birthRate: Birth Rate [range 0..20].
            longevity: Longevity (sec) [range 0..100].
            gravity: Gravity [range -20..20].
            resistance: Resistance [range 0..20].
            extra: Extra [range 0..10].
            animation: Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
            blobInfluence: Blob Influence [range 0..400].
            influenceMap: Influence Map (0: Constant Blobs, 1: Blob In, 2: Blob Out, 3: Blob In & Out).
            blobBirthSize: Blob Birth Size [range 0..10].
            blobDeathSize: Blob Death Size [range 0..10].
            lightUsing: Using (0: Effect Light, 1: Comp Lights).
            lightLightIntensity: Light Intensity [range 0..400].
            lightLightColor: Light Color.
            lightLightType: Light Type (0: Distant Light, 1: Point Light).
            lightLightHeight: Light Height [range -100..100].
            lightLightPosition: Light Position.
            lightLightDirection: Light Direction.
            shadingAmbient: Ambient [range -200..200].
            shadingDiffuse: Diffuse [range 0..200].
            shadingSpecular: Specular [range 0..200].
            shadingRoughness: Roughness [range 0.001..1].
            shadingMetal: Metal [range 0..100].
            shadingMaterialOpacity: Material Opacity [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_liquid_particles(cls, options: CreateLiquidParticlesOptions) -> Effect:
        """Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Liquid Particles` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_liquid_particles(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLiquidParticlesOptions) else CreateLiquidParticlesOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_liquid_particles(CreateLiquidParticlesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_particle_emitter2_d(cls, birthRate: Optional[float], longevity: Optional[float], producerPosition: Optional[Vector2], producerRadiusX: Optional[float], producerRadiusY: Optional[float], physicsAnimation: Optional[int], physicsVelocity: Optional[float], physicsInheritVelocity: Optional[float], physicsGravity: Optional[float], physicsResistance: Optional[float], physicsDirection: Optional[float], physicsExtra: Optional[float], particleParticleType: Optional[int], particleBirthSize: Optional[float], particleDeathSize: Optional[float], particleSizeVariation: Optional[float], particleOpacityMap: Optional[int], particleMaxOpacity: Optional[float], particleSourceAlphaInheritance: Optional[bool], particleColorMap: Optional[int], particleBirthColor: Optional[Color4], particleDeathColor: Optional[Color4], particleTransferMode: Optional[int], randomSeed: Optional[float]) -> Effect:
        """Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            birthRate: Birth Rate [range 0..100].
            longevity: Longevity (sec) [range 0..100].
            producerPosition: Position.
            producerRadiusX: Radius X [range 0..2000].
            producerRadiusY: Radius Y [range 0..2000].
            physicsAnimation: Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
            physicsVelocity: Velocity [range -20..20].
            physicsInheritVelocity: Inherit Velocity % [range -100..100].
            physicsGravity: Gravity [range -20..20].
            physicsResistance: Resistance [range 0..20].
            physicsDirection: Direction.
            physicsExtra: Extra [range 0..10].
            particleParticleType: Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).
            particleBirthSize: Birth Size [range 0..20].
            particleDeathSize: Death Size [range 0..20].
            particleSizeVariation: Size Variation [range 0..100].
            particleOpacityMap: Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).
            particleMaxOpacity: Max Opacity [range 0..100].
            particleSourceAlphaInheritance: Source Alpha Inheritance.
            particleColorMap: Color Map (0: Birth to Death, 1: Origin to Death, 2: Origin Constant).
            particleBirthColor: Birth Color.
            particleDeathColor: Death Color.
            particleTransferMode: Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).
            randomSeed: Random Seed [range 0..10000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_particle_emitter2_d(cls, options: CreateParticleEmitter2DOptions) -> Effect:
        """Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Particle Emitter 2D` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_particle_emitter2_d(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateParticleEmitter2DOptions) else CreateParticleEmitter2DOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_particle_emitter2_d(CreateParticleEmitter2DRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_particle_emitter3_d(cls, birthRate: Optional[float], longevity: Optional[float], producerProducerX: Optional[float], producerProducerY: Optional[float], producerProducerZ: Optional[float], producerRadiusX: Optional[float], producerRadiusY: Optional[float], producerRadiusZ: Optional[float], physicsAnimation: Optional[int], physicsVelocity: Optional[float], physicsInheritVelocity: Optional[float], physicsGravity: Optional[float], physicsResistance: Optional[float], physicsExtra: Optional[float], physicsExtraAngle: Optional[float], physicsFloorFloorPosition: Optional[float], physicsFloorParticleVisibility: Optional[int], physicsFloorRenderAnimation: Optional[bool], physicsFloorFloorAction: Optional[int], physicsFloorBounciness: Optional[float], physicsFloorRandomBounciness: Optional[float], physicsFloorBounceSpread: Optional[float], physicsDirectionAxisAxisX: Optional[float], physicsDirectionAxisAxisY: Optional[float], physicsDirectionAxisAxisZ: Optional[float], physicsGravityVectorGravityX: Optional[float], physicsGravityVectorGravityY: Optional[float], physicsGravityVectorGravityZ: Optional[float], particleParticleType: Optional[int], particleTextureTextureLayer: Optional[int], particleTextureScatter: Optional[float], particleTextureTextureTime: Optional[int], particleTextureAlignToDirection: Optional[bool], particleRotationSpeed: Optional[float], particleRotationInitial: Optional[float], particleRotationInitialVariation: Optional[float], particleRotationSpeedVariation: Optional[float], particleRotationAxis: Optional[int], particleBirthSize: Optional[float], particleDeathSize: Optional[float], particleSizeVariation: Optional[float], particleMaxOpacity: Optional[float], particleOpacityMap: Optional[int], particleColorMap: Optional[int], particleBirthColor: Optional[Color4], particleDeathColor: Optional[Color4], particleCustomColorMapColorAtBirth: Optional[Color4], particleCustomColorMapColorAt25: Optional[Color4], particleCustomColorMapColorAt50: Optional[Color4], particleCustomColorMapColorAt75: Optional[Color4], particleCustomColorMapColorAtDeath: Optional[Color4], particleVolumeShade: Optional[float], particleTransferMode: Optional[int], extrasEffectCameraDistance: Optional[float], extrasEffectCameraRotationX: Optional[float], extrasEffectCameraRotationY: Optional[float], extrasEffectCameraRotationZ: Optional[float], extrasEffectCameraFov: Optional[float], extrasDepthCueType: Optional[int], extrasDepthCueDistance: Optional[float], extrasDepthCueFogColor: Optional[Color4], extrasLightDirectionLightX: Optional[float], extrasLightDirectionLightY: Optional[float], extrasLightDirectionLightZ: Optional[float], extrasHoldParticleRelease: Optional[bool], extrasCompositeWithOriginal: Optional[bool], extrasRandomSeed: Optional[float]) -> Effect:
        """Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            birthRate: Birth Rate [range 0..100].
            longevity: Longevity (sec) [range 0..100].
            producerProducerX: Position X [range -10..10].
            producerProducerY: Position Y [range -10..10].
            producerProducerZ: Position Z [range -10..10].
            producerRadiusX: Radius X [range 0..10].
            producerRadiusY: Radius Y [range 0..10].
            producerRadiusZ: Radius Z [range 0..10].
            physicsAnimation: Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
            physicsVelocity: Velocity [range -10..10].
            physicsInheritVelocity: Inherit Velocity % [range -100..100].
            physicsGravity: Gravity [range -10..10].
            physicsResistance: Resistance [range 0..20].
            physicsExtra: Extra [range 0..10].
            physicsExtraAngle: Extra Angle.
            physicsFloorFloorPosition: Floor Position [range -10..10].
            physicsFloorParticleVisibility: Particle Visibility (0: All, 1: Above Floor, 2: Below Floor).
            physicsFloorRenderAnimation: Render Animation.
            physicsFloorFloorAction: Floor Action (0: None, 1: Bounce, 2: Stick).
            physicsFloorBounciness: Bounciness [range 0..200].
            physicsFloorRandomBounciness: Random Bounciness [range 0..100].
            physicsFloorBounceSpread: Bounce Spread [range 0..100].
            physicsDirectionAxisAxisX: Axis X [range -1..1].
            physicsDirectionAxisAxisY: Axis Y [range -1..1].
            physicsDirectionAxisAxisZ: Axis Z [range -1..1].
            physicsGravityVectorGravityX: Gravity X [range -1..1].
            physicsGravityVectorGravityY: Gravity Y [range -1..1].
            physicsGravityVectorGravityZ: Gravity Z [range -1..1].
            particleParticleType: Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).
            particleTextureTextureLayer: Texture Layer.
            particleTextureScatter: Scatter [range 0..100].
            particleTextureTextureTime: Texture Time (0: Current, 1: Birth).
            particleTextureAlignToDirection: Align To Direction.
            particleRotationSpeed: Rotation Speed (°/s) [range -3600..3600].
            particleRotationInitial: Initial Rotation.
            particleRotationInitialVariation: Random Initial Rotation [range 0..360].
            particleRotationSpeedVariation: Random Rotation Speed [range 0..100].
            particleRotationAxis: Rotation Axis (0: Z Axis, 1: X Axis, 2: Y Axis, 3: Random Axis).
            particleBirthSize: Birth Size [range 0..10].
            particleDeathSize: Death Size [range 0..10].
            particleSizeVariation: Size Variation [range 0..100].
            particleMaxOpacity: Max Opacity [range 0..100].
            particleOpacityMap: Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).
            particleColorMap: Color Map (0: Birth to Death, 1: Custom).
            particleBirthColor: Birth Color.
            particleDeathColor: Death Color.
            particleCustomColorMapColorAtBirth: Color At Birth.
            particleCustomColorMapColorAt25: Color At 25%.
            particleCustomColorMapColorAt50: Color At 50%.
            particleCustomColorMapColorAt75: Color At 75%.
            particleCustomColorMapColorAtDeath: Color At Death.
            particleVolumeShade: Volume Shade (approx.) [range 0..100].
            particleTransferMode: Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).
            extrasEffectCameraDistance: Distance [range 0..100].
            extrasEffectCameraRotationX: Rotation X.
            extrasEffectCameraRotationY: Rotation Y.
            extrasEffectCameraRotationZ: Rotation Z.
            extrasEffectCameraFov: FOV [range 1..179].
            extrasDepthCueType: Type (0: None, 1: Fade, 2: Fog).
            extrasDepthCueDistance: Distance [range 0.01..100].
            extrasDepthCueFogColor: Fog Color.
            extrasLightDirectionLightX: Light X [range -1..1].
            extrasLightDirectionLightY: Light Y [range -1..1].
            extrasLightDirectionLightZ: Light Z [range -1..1].
            extrasHoldParticleRelease: Hold Particle Release.
            extrasCompositeWithOriginal: Composite With Original.
            extrasRandomSeed: Random Seed [range 0..10000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_particle_emitter3_d(cls, options: CreateParticleEmitter3DOptions) -> Effect:
        """Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Particle Emitter 3D` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_particle_emitter3_d(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateParticleEmitter3DOptions) else CreateParticleEmitter3DOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_particle_emitter3_d(CreateParticleEmitter3DRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_particle_playground(cls, optionsCannonText: Optional[str], optionsGridText: Optional[str], optionsAutoOrientRotation: Optional[bool], cannonCannonPosition: Optional[Vector2], cannonBarrelRadius: Optional[float], cannonParticlesPerSecond: Optional[float], cannonBarrelAngle: Optional[float], cannonDirectionRandomSpread: Optional[float], cannonVelocity: Optional[float], cannonVelocityRandomSpread: Optional[float], cannonCannonColor: Optional[Color4], cannonCannonParticleRadius: Optional[float], gridGridPosition: Optional[Vector2], gridGridWidth: Optional[float], gridGridHeight: Optional[float], gridParticlesAcross: Optional[float], gridParticlesDown: Optional[float], gridGridColor: Optional[Color4], gridGridParticleRadius: Optional[float], layerExploderExplodeLayer: Optional[int], layerExploderRadiusOfNewParticles: Optional[float], layerExploderVelocityDispersion: Optional[float], particleExploderRadiusOfNewParticles: Optional[float], particleExploderVelocityDispersion: Optional[float], particleExploderAffectsParticlesFrom: Optional[int], particleExploderAffectsSelectionMap: Optional[int], particleExploderAffectsCharacters: Optional[str], particleExploderAffectsOlderYoungerThan: Optional[float], particleExploderAffectsAgeFeather: Optional[float], layerMapLayerMapLayer: Optional[int], layerMapTimeOffsetType: Optional[int], layerMapTimeOffset: Optional[float], layerMapAffectsParticlesFrom: Optional[int], layerMapAffectsSelectionMap: Optional[int], layerMapAffectsCharacters: Optional[str], layerMapAffectsOlderYoungerThan: Optional[float], layerMapAffectsAgeFeather: Optional[float], gravityGravityForce: Optional[float], gravityGravityForceRandomSpread: Optional[float], gravityGravityDirection: Optional[float], gravityAffectsParticlesFrom: Optional[int], gravityAffectsSelectionMap: Optional[int], gravityAffectsCharacters: Optional[str], gravityAffectsOlderYoungerThan: Optional[float], gravityAffectsAgeFeather: Optional[float], repelRepelForce: Optional[float], repelRepelForceRadius: Optional[float], repelRepellerParticlesFrom: Optional[int], repelRepellerSelectionMap: Optional[int], repelRepellerCharacters: Optional[str], repelRepellerOlderYoungerThan: Optional[float], repelRepellerAgeFeather: Optional[float], repelAffectsParticlesFrom: Optional[int], repelAffectsSelectionMap: Optional[int], repelAffectsCharacters: Optional[str], repelAffectsOlderYoungerThan: Optional[float], repelAffectsAgeFeather: Optional[float], wallWallBoundary: Optional[float], wallAffectsParticlesFrom: Optional[int], wallAffectsSelectionMap: Optional[int], wallAffectsCharacters: Optional[str], wallAffectsOlderYoungerThan: Optional[float], wallAffectsAgeFeather: Optional[float], persistentPropertyMapperUseLayerAsMap: Optional[int], persistentPropertyMapperMapRedTo: Optional[int], persistentPropertyMapperRedMin: Optional[float], persistentPropertyMapperRedMax: Optional[float], persistentPropertyMapperMapGreenTo: Optional[int], persistentPropertyMapperGreenMin: Optional[float], persistentPropertyMapperGreenMax: Optional[float], persistentPropertyMapperMapBlueTo: Optional[int], persistentPropertyMapperBlueMin: Optional[float], persistentPropertyMapperBlueMax: Optional[float], persistentPropertyMapperAffectsParticlesFrom: Optional[int], persistentPropertyMapperAffectsSelectionMap: Optional[int], persistentPropertyMapperAffectsCharacters: Optional[str], persistentPropertyMapperAffectsOlderYoungerThan: Optional[float], persistentPropertyMapperAffectsAgeFeather: Optional[float], ephemeralPropertyMapperUseLayerAsMap: Optional[int], ephemeralPropertyMapperMapRedTo: Optional[int], ephemeralPropertyMapperRedOperator: Optional[int], ephemeralPropertyMapperRedMin: Optional[float], ephemeralPropertyMapperRedMax: Optional[float], ephemeralPropertyMapperMapGreenTo: Optional[int], ephemeralPropertyMapperGreenOperator: Optional[int], ephemeralPropertyMapperGreenMin: Optional[float], ephemeralPropertyMapperGreenMax: Optional[float], ephemeralPropertyMapperMapBlueTo: Optional[int], ephemeralPropertyMapperBlueOperator: Optional[int], ephemeralPropertyMapperBlueMin: Optional[float], ephemeralPropertyMapperBlueMax: Optional[float], ephemeralPropertyMapperAffectsParticlesFrom: Optional[int], ephemeralPropertyMapperAffectsSelectionMap: Optional[int], ephemeralPropertyMapperAffectsCharacters: Optional[str], ephemeralPropertyMapperAffectsOlderYoungerThan: Optional[float], ephemeralPropertyMapperAffectsAgeFeather: Optional[float], randomSeed: Optional[float]) -> Effect:
        """Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            optionsCannonText: Cannon Text.
            optionsGridText: Grid Text.
            optionsAutoOrientRotation: Auto-Orient Rotation.
            cannonCannonPosition: Position.
            cannonBarrelRadius: Barrel Radius [range -1000..1000].
            cannonParticlesPerSecond: Particles Per Second [range 0..5000].
            cannonBarrelAngle: Direction.
            cannonDirectionRandomSpread: Direction Random Spread [range 0..3600].
            cannonVelocity: Velocity [range 0..10000].
            cannonVelocityRandomSpread: Velocity Random Spread [range 0..5000].
            cannonCannonColor: Color.
            cannonCannonParticleRadius: Particle Radius [range 0..500].
            gridGridPosition: Position.
            gridGridWidth: Width [range 0..20000].
            gridGridHeight: Height [range 0..20000].
            gridParticlesAcross: Particles Across [range 0..1000].
            gridParticlesDown: Particles Down [range 0..1000].
            gridGridColor: Color.
            gridGridParticleRadius: Particle Radius [range 0..500].
            layerExploderExplodeLayer: Explode Layer.
            layerExploderRadiusOfNewParticles: Radius of New Particles [range 0..500].
            layerExploderVelocityDispersion: Velocity Dispersion [range 0..5000].
            particleExploderRadiusOfNewParticles: Radius of New Particles [range 0..500].
            particleExploderVelocityDispersion: Velocity Dispersion [range 0..5000].
            particleExploderAffectsParticlesFrom: Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
            particleExploderAffectsSelectionMap: Selection Map.
            particleExploderAffectsCharacters: Characters.
            particleExploderAffectsOlderYoungerThan: Older/Younger than [range -1000..1000].
            particleExploderAffectsAgeFeather: Age Feather [range 0..1000].
            layerMapLayerMapLayer: Use Layer.
            layerMapTimeOffsetType: Time Offset Type (0: Relative, 1: Absolute, 2: Relative Random, 3: Absolute Random).
            layerMapTimeOffset: Time Offset [range -1000..1000].
            layerMapAffectsParticlesFrom: Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
            layerMapAffectsSelectionMap: Selection Map.
            layerMapAffectsCharacters: Characters.
            layerMapAffectsOlderYoungerThan: Older/Younger than [range -1000..1000].
            layerMapAffectsAgeFeather: Age Feather [range 0..1000].
            gravityGravityForce: Force [range 0..10000].
            gravityGravityForceRandomSpread: Force Random Spread [range 0..1000].
            gravityGravityDirection: Direction.
            gravityAffectsParticlesFrom: Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
            gravityAffectsSelectionMap: Selection Map.
            gravityAffectsCharacters: Characters.
            gravityAffectsOlderYoungerThan: Older/Younger than [range -1000..1000].
            gravityAffectsAgeFeather: Age Feather [range 0..1000].
            repelRepelForce: Force [range -100..100].
            repelRepelForceRadius: Force Radius [range 0..1000].
            repelRepellerParticlesFrom: Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
            repelRepellerSelectionMap: Selection Map.
            repelRepellerCharacters: Characters.
            repelRepellerOlderYoungerThan: Older/Younger than [range -1000..1000].
            repelRepellerAgeFeather: Age Feather [range 0..1000].
            repelAffectsParticlesFrom: Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
            repelAffectsSelectionMap: Selection Map.
            repelAffectsCharacters: Characters.
            repelAffectsOlderYoungerThan: Older/Younger than [range -1000..1000].
            repelAffectsAgeFeather: Age Feather [range 0..1000].
            wallWallBoundary: Boundary.
            wallAffectsParticlesFrom: Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
            wallAffectsSelectionMap: Selection Map.
            wallAffectsCharacters: Characters.
            wallAffectsOlderYoungerThan: Older/Younger than [range -1000..1000].
            wallAffectsAgeFeather: Age Feather [range 0..1000].
            persistentPropertyMapperUseLayerAsMap: Use Layer As Map.
            persistentPropertyMapperMapRedTo: Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
            persistentPropertyMapperRedMin: Min [range -10000..10000].
            persistentPropertyMapperRedMax: Max [range -10000..10000].
            persistentPropertyMapperMapGreenTo: Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
            persistentPropertyMapperGreenMin: Min [range -10000..10000].
            persistentPropertyMapperGreenMax: Max [range -10000..10000].
            persistentPropertyMapperMapBlueTo: Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
            persistentPropertyMapperBlueMin: Min [range -10000..10000].
            persistentPropertyMapperBlueMax: Max [range -10000..10000].
            persistentPropertyMapperAffectsParticlesFrom: Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
            persistentPropertyMapperAffectsSelectionMap: Selection Map.
            persistentPropertyMapperAffectsCharacters: Characters.
            persistentPropertyMapperAffectsOlderYoungerThan: Older/Younger than [range -1000..1000].
            persistentPropertyMapperAffectsAgeFeather: Age Feather [range 0..1000].
            ephemeralPropertyMapperUseLayerAsMap: Use Layer As Map.
            ephemeralPropertyMapperMapRedTo: Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
            ephemeralPropertyMapperRedOperator: Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
            ephemeralPropertyMapperRedMin: Min [range -10000..10000].
            ephemeralPropertyMapperRedMax: Max [range -10000..10000].
            ephemeralPropertyMapperMapGreenTo: Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
            ephemeralPropertyMapperGreenOperator: Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
            ephemeralPropertyMapperGreenMin: Min [range -10000..10000].
            ephemeralPropertyMapperGreenMax: Max [range -10000..10000].
            ephemeralPropertyMapperMapBlueTo: Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
            ephemeralPropertyMapperBlueOperator: Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
            ephemeralPropertyMapperBlueMin: Min [range -10000..10000].
            ephemeralPropertyMapperBlueMax: Max [range -10000..10000].
            ephemeralPropertyMapperAffectsParticlesFrom: Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
            ephemeralPropertyMapperAffectsSelectionMap: Selection Map.
            ephemeralPropertyMapperAffectsCharacters: Characters.
            ephemeralPropertyMapperAffectsOlderYoungerThan: Older/Younger than [range -1000..1000].
            ephemeralPropertyMapperAffectsAgeFeather: Age Feather [range 0..1000].
            randomSeed: Random Seed [range 0..10000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_particle_playground(cls, options: CreateParticlePlaygroundOptions) -> Effect:
        """Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Particle Playground` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_particle_playground(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateParticlePlaygroundOptions) else CreateParticlePlaygroundOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_particle_playground(CreateParticlePlaygroundRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_pixel_scatter(cls, scatter: Optional[float], rightTwist: Optional[float], leftTwist: Optional[float], transferMode: Optional[int]) -> Effect:
        """Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            scatter: Scatter [range 0..1000].
            rightTwist: Right Twist.
            leftTwist: Left Twist.
            transferMode: Transfer Mode (0: Composite, 1: Add).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_pixel_scatter(cls, options: CreatePixelScatterOptions) -> Effect:
        """Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Pixel Scatter` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_pixel_scatter(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePixelScatterOptions) else CreatePixelScatterOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_pixel_scatter(CreatePixelScatterRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_pixel_shatter(cls, force: Optional[float], gravity: Optional[float], spinning: Optional[float], forceCenter: Optional[Vector2], directionRandomness: Optional[float], speedRandomness: Optional[float], gridSpacing: Optional[float], object: Optional[int], enableDepthSort: Optional[bool], startTime: Optional[float]) -> Effect:
        """Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            force: Force [range -1000..1000].
            gravity: Gravity [range -20..20].
            spinning: Spinning.
            forceCenter: Force Center.
            directionRandomness: Direction Randomness [range 0..100].
            speedRandomness: Speed Randomness [range 0..100].
            gridSpacing: Grid Spacing [range 1..500].
            object: Object (0: Polygon, 1: Textured Polygon, 2: Square, 3: Textured Square).
            enableDepthSort: Enable Depth Sort.
            startTime: Start Time (sec) [range -1000..1000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_pixel_shatter(cls, options: CreatePixelShatterOptions) -> Effect:
        """Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Pixel Shatter` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_pixel_shatter(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePixelShatterOptions) else CreatePixelShatterOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_pixel_shatter(CreatePixelShatterRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_rainfall(cls, drops: Optional[float], size: Optional[float], sceneDepth: Optional[float], speed: Optional[float], wind: Optional[float], windVariation: Optional[float], spread: Optional[float], color: Optional[Color4], opacity: Optional[float], backgroundReflectionInfluence: Optional[float], backgroundReflectionSpreadWidth: Optional[float], backgroundReflectionSpreadHeight: Optional[float], transferMode: Optional[int], compositeWithOriginal: Optional[bool], extrasAppearance: Optional[int], extrasOffset: Optional[Vector2], extrasGroundLevel: Optional[float], extrasEmbedDepth: Optional[float], extrasRandomSeed: Optional[float]) -> Effect:
        """Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            drops: Drops [range 0..100000].
            size: Size [range 0..50].
            sceneDepth: Scene Depth [range 0..20000].
            speed: Speed [range 0..20000].
            wind: Wind [range -10000..10000].
            windVariation: Variation % (Wind) [range 0..100].
            spread: Spread [range 0..1000].
            color: Color.
            opacity: Opacity [range 0..100].
            backgroundReflectionInfluence: Influence % [range 0..100].
            backgroundReflectionSpreadWidth: Spread Width [range 0..1000].
            backgroundReflectionSpreadHeight: Spread Height [range 0..1000].
            transferMode: Transfer Mode (0: Composite, 1: Lighten).
            compositeWithOriginal: Composite With Original.
            extrasAppearance: Appearance (0: Refracting, 1: Soft Solid).
            extrasOffset: Offset.
            extrasGroundLevel: Ground Level % [range 0..100].
            extrasEmbedDepth: Embed Depth % [range 0..100].
            extrasRandomSeed: Random Seed [range 0..10000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_rainfall(cls, options: CreateRainfallOptions) -> Effect:
        """Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Rainfall` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_rainfall(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRainfallOptions) else CreateRainfallOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_rainfall(CreateRainfallRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_shatter(cls, view: Optional[int], render: Optional[int], shapePattern: Optional[int], shapeRepetitions: Optional[float], shapeDirection: Optional[float], shapeOrigin: Optional[Vector2], shapeCustomShatterMap: Optional[int], shapeWhiteTilesFixed: Optional[bool], shapeExtrusionDepth: Optional[float], force1Force1Position: Optional[Vector2], force1Force1Depth: Optional[float], force1Force1Radius: Optional[float], force1Force1Strength: Optional[float], force2Force2Position: Optional[Vector2], force2Force2Depth: Optional[float], force2Force2Radius: Optional[float], force2Force2Strength: Optional[float], physicsRotationSpeed: Optional[float], physicsTumbleAxis: Optional[int], physicsRandomness: Optional[float], physicsViscosity: Optional[float], physicsMassVariance: Optional[float], physicsGravity: Optional[float], physicsGravityDirection: Optional[float], physicsGravityInclination: Optional[float], gradientShatterThreshold: Optional[float], gradientGradientLayer: Optional[int], gradientInvertGradient: Optional[bool], texturesColor: Optional[Color4], texturesOpacity: Optional[float], texturesFrontMode: Optional[int], texturesSideMode: Optional[int], texturesBackMode: Optional[int], texturesFrontLayer: Optional[int], texturesSideLayer: Optional[int], texturesBackLayer: Optional[int], cameraSystem: Optional[int], cameraPositionXRotation: Optional[float], cameraPositionYRotation: Optional[float], cameraPositionZRotation: Optional[float], cameraPositionXyPosition: Optional[Vector2], cameraPositionCameraZ: Optional[float], cameraPositionFocalLength: Optional[float], cameraPositionTransformOrder: Optional[int], cornerPinsUpperLeftCorner: Optional[Vector2], cornerPinsUpperRightCorner: Optional[Vector2], cornerPinsLowerLeftCorner: Optional[Vector2], cornerPinsLowerRightCorner: Optional[Vector2], cornerPinsAutoFocalLength: Optional[bool], cornerPinsFocalLength: Optional[float], lightingLightType: Optional[int], lightingLightIntensity: Optional[float], lightingLightColor: Optional[Color4], lightingLightPosition: Optional[Vector2], lightingLightDepth: Optional[float], lightingAmbientLight: Optional[float], materialDiffuse: Optional[float], materialSpecular: Optional[float], materialHighlightSharpness: Optional[float], randomSeed: Optional[float]) -> Effect:
        """Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            view: View (0: Rendered, 1: Wireframe Front View, 2: Wireframe, 3: Wireframe Front View + Forces, 4: Wireframe + Forces).
            render: Render (0: All, 1: Layer, 2: Pieces).
            shapePattern: Pattern (0: Bricks, 1: Glass, 2: Hexagons, 3: Squares, 4: Triangles, 5: Custom).
            shapeRepetitions: Repetitions [range 1..500].
            shapeDirection: Direction.
            shapeOrigin: Origin.
            shapeCustomShatterMap: Custom Shatter Map.
            shapeWhiteTilesFixed: White Tiles Fixed.
            shapeExtrusionDepth: Extrusion Depth [range 0..1].
            force1Force1Position: Position.
            force1Force1Depth: Depth [range -1..1].
            force1Force1Radius: Radius [range 0..4].
            force1Force1Strength: Strength [range -20..20].
            force2Force2Position: Position.
            force2Force2Depth: Depth [range -1..1].
            force2Force2Radius: Radius [range 0..4].
            force2Force2Strength: Strength [range -20..20].
            physicsRotationSpeed: Rotation Speed [range 0..5].
            physicsTumbleAxis: Tumble Axis (0: Free, 1: None, 2: X, 3: Y, 4: Z, 5: XY, 6: XZ, 7: YZ).
            physicsRandomness: Randomness [range 0..1].
            physicsViscosity: Viscosity [range 0..1].
            physicsMassVariance: Mass Variance [range 0..100].
            physicsGravity: Gravity [range 0..100].
            physicsGravityDirection: Gravity Direction.
            physicsGravityInclination: Gravity Inclination [range -90..90].
            gradientShatterThreshold: Shatter Threshold [range 0..100].
            gradientGradientLayer: Gradient Layer.
            gradientInvertGradient: Invert Gradient.
            texturesColor: Color.
            texturesOpacity: Opacity [range 0..1].
            texturesFrontMode: Front Mode (0: Color, 1: Layer, 2: Tinted Layer).
            texturesSideMode: Side Mode (0: Color, 1: Layer, 2: Tinted Layer).
            texturesBackMode: Back Mode (0: Color, 1: Layer, 2: Tinted Layer).
            texturesFrontLayer: Front Layer.
            texturesSideLayer: Side Layer.
            texturesBackLayer: Back Layer.
            cameraSystem: Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
            cameraPositionXRotation: X Rotation.
            cameraPositionYRotation: Y Rotation.
            cameraPositionZRotation: Z Rotation.
            cameraPositionXyPosition: X, Y Position.
            cameraPositionCameraZ: Z Position [range 0.05..10].
            cameraPositionFocalLength: Focal Length [range 1..500].
            cameraPositionTransformOrder: Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
            cornerPinsUpperLeftCorner: Upper Left Corner.
            cornerPinsUpperRightCorner: Upper Right Corner.
            cornerPinsLowerLeftCorner: Lower Left Corner.
            cornerPinsLowerRightCorner: Lower Right Corner.
            cornerPinsAutoFocalLength: Auto Focal Length.
            cornerPinsFocalLength: Focal Length [range 1..500].
            lightingLightType: Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
            lightingLightIntensity: Light Intensity [range 0..4].
            lightingLightColor: Light Color.
            lightingLightPosition: Light Position.
            lightingLightDepth: Light Depth [range -10..10].
            lightingAmbientLight: Ambient Light [range 0..2].
            materialDiffuse: Diffuse Reflection [range 0..2].
            materialSpecular: Specular Reflection [range 0..2].
            materialHighlightSharpness: Highlight Sharpness [range 1..100].
            randomSeed: Random Seed [range 0..10000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_shatter(cls, options: CreateShatterOptions) -> Effect:
        """Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Shatter` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_shatter(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateShatterOptions) else CreateShatterOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_shatter(CreateShatterRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_snowfall(cls, flakes: Optional[float], size: Optional[float], sizeVariation: Optional[float], sceneDepth: Optional[float], speed: Optional[float], speedVariation: Optional[float], wind: Optional[float], windVariation: Optional[float], spread: Optional[float], wiggleWiggleAmount: Optional[float], wiggleWiggleAmountVariation: Optional[float], wiggleWiggleFrequency: Optional[float], wiggleWiggleFrequencyVariation: Optional[float], wiggleStochasticWiggle: Optional[bool], wiggleFlakeFlatness: Optional[float], color: Optional[Color4], opacity: Optional[float], backgroundIlluminationInfluence: Optional[float], backgroundIlluminationSpreadWidth: Optional[float], backgroundIlluminationSpreadHeight: Optional[float], transferMode: Optional[int], compositeWithOriginal: Optional[bool], extrasOffset: Optional[Vector2], extrasGroundLevel: Optional[float], extrasEmbedDepth: Optional[float], extrasRandomSeed: Optional[float]) -> Effect:
        """Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            flakes: Flakes [range 0..200000].
            size: Size [range 0..50].
            sizeVariation: Variation % (Size) [range 0..100].
            sceneDepth: Scene Depth [range 0..20000].
            speed: Speed [range 0..5000].
            speedVariation: Variation % (Speed) [range 0..100].
            wind: Wind [range -5000..5000].
            windVariation: Variation % (Wind) [range 0..100].
            spread: Spread [range 0..1000].
            wiggleWiggleAmount: Amount [range 0..100].
            wiggleWiggleAmountVariation: Variation % (Amount) [range 0..100].
            wiggleWiggleFrequency: Frequency [range 0..20].
            wiggleWiggleFrequencyVariation: Variation % (Frequency) [range 0..100].
            wiggleStochasticWiggle: Stochastic Wiggle.
            wiggleFlakeFlatness: Flake Flatness % [range 0..100].
            color: Color.
            opacity: Opacity [range 0..100].
            backgroundIlluminationInfluence: Influence % [range 0..100].
            backgroundIlluminationSpreadWidth: Spread Width [range 0..1000].
            backgroundIlluminationSpreadHeight: Spread Height [range 0..1000].
            transferMode: Transfer Mode (0: Composite, 1: Lighten).
            compositeWithOriginal: Composite With Original.
            extrasOffset: Offset.
            extrasGroundLevel: Ground Level % [range 0..100].
            extrasEmbedDepth: Embed Depth % [range 0..100].
            extrasRandomSeed: Random Seed [range 0..10000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_snowfall(cls, options: CreateSnowfallOptions) -> Effect:
        """Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Snowfall` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_snowfall(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSnowfallOptions) else CreateSnowfallOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_snowfall(CreateSnowfallRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_starfield(cls, gridSpacing: Optional[float], size: Optional[float], shading: Optional[float], scatter: Optional[float], speed: Optional[float], phase: Optional[float], blendWithOriginal: Optional[float]) -> Effect:
        """Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            gridSpacing: Grid Spacing [range 1..100].
            size: Size [range 0..1000].
            shading: Shading [range -100..100].
            scatter: Scatter [range 0..1000].
            speed: Speed [range -10..10].
            phase: Phase.
            blendWithOriginal: Blend w. Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_starfield(cls, options: CreateStarfieldOptions) -> Effect:
        """Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Starfield` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_starfield(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateStarfieldOptions) else CreateStarfieldOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_starfield(CreateStarfieldRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_surface_fibers(cls, length: Optional[float], thickness: Optional[float], weight: Optional[float], constantMass: Optional[bool], density: Optional[float], hairfallMapMapStrength: Optional[float], hairfallMapMapLayer: Optional[int], hairfallMapMapProperty: Optional[int], hairfallMapMapSoftness: Optional[float], hairfallMapAddNoise: Optional[float], hairColorHairColor: Optional[Color4], hairColorBrightness: Optional[float], hairColorOpacity: Optional[float], hairColorColorInheritance: Optional[float], lightLightIntensity: Optional[float], lightLightDirection: Optional[float], shadingAmbient: Optional[float], shadingDiffuse: Optional[float], shadingSpecular: Optional[float], shadingRoughness: Optional[float], randomSeed: Optional[float]) -> Effect:
        """Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            length: Length [range 0..2000].
            thickness: Thickness [range 0.05..20].
            weight: Weight [range -10..10].
            constantMass: Constant Mass.
            density: Density [range 0..10000].
            hairfallMapMapStrength: Map Strength [range 0..100].
            hairfallMapMapLayer: Map Layer.
            hairfallMapMapProperty: Map Property (0: Length, 1: Thickness, 2: Density).
            hairfallMapMapSoftness: Map Softness [range 0..1000].
            hairfallMapAddNoise: Add Noise [range 0..100].
            hairColorHairColor: Color.
            hairColorBrightness: Brightness [range 0..4000].
            hairColorOpacity: Opacity [range 0..100].
            hairColorColorInheritance: Color Inheritance [range 0..100].
            lightLightIntensity: Light Intensity [range 0..4000].
            lightLightDirection: Light Direction.
            shadingAmbient: Ambient [range 0..100].
            shadingDiffuse: Diffuse [range 0..100].
            shadingSpecular: Specular [range 0..100].
            shadingRoughness: Roughness [range 0..100].
            randomSeed: Random Seed [range 0..10000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_surface_fibers(cls, options: CreateSurfaceFibersOptions) -> Effect:
        """Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Surface Fibers` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_surface_fibers(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSurfaceFibersOptions) else CreateSurfaceFibersOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_surface_fibers(CreateSurfaceFibersRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_water_ripples(cls, dripRate: Optional[float], longevity: Optional[float], rippling: Optional[float], displacement: Optional[float], rippleHeight: Optional[float], spreading: Optional[float], lightUsing: Optional[int], lightLightIntensity: Optional[float], lightLightColor: Optional[Color4], lightLightType: Optional[int], lightLightHeight: Optional[float], lightLightPosition: Optional[Vector2], lightLightDirection: Optional[float], shadingAmbient: Optional[float], shadingDiffuse: Optional[float], shadingSpecular: Optional[float], shadingRoughness: Optional[float], shadingMetal: Optional[float]) -> Effect:
        """Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            dripRate: Drip Rate [range 0..200].
            longevity: Longevity (sec) [range 0..30].
            rippling: Rippling.
            displacement: Displacement [range 0..100].
            rippleHeight: Ripple Height [range 0..200].
            spreading: Spreading [range 0..1000].
            lightUsing: Using (0: Effect Light, 1: Comp Lights).
            lightLightIntensity: Light Intensity [range 0..400].
            lightLightColor: Light Color.
            lightLightType: Light Type (0: Distant Light, 1: Point Light).
            lightLightHeight: Light Height [range -100..100].
            lightLightPosition: Light Position.
            lightLightDirection: Light Direction.
            shadingAmbient: Ambient [range -200..200].
            shadingDiffuse: Diffuse [range 0..200].
            shadingSpecular: Specular [range 0..200].
            shadingRoughness: Roughness [range 0.001..1].
            shadingMetal: Metal [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_water_ripples(cls, options: CreateWaterRipplesOptions) -> Effect:
        """Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Water Ripples` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_water_ripples(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateWaterRipplesOptions) else CreateWaterRipplesOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_water_ripples(CreateWaterRipplesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_wave_world(cls, view: Optional[int], wireframeControlsHorizontalRotation: Optional[float], wireframeControlsVerticalRotation: Optional[float], wireframeControlsVerticalScale: Optional[float], heightMapControlsBrightness: Optional[float], heightMapControlsContrast: Optional[float], heightMapControlsGamma: Optional[float], heightMapControlsRenderDryAreasAs: Optional[int], heightMapControlsTransparency: Optional[float], simulationGridResolution: Optional[float], simulationGridResDownsamples: Optional[bool], simulationWaveSpeed: Optional[float], simulationDamping: Optional[float], simulationReflectEdges: Optional[int], simulationPreRoll: Optional[float], groundGround: Optional[int], groundSteepness: Optional[float], groundHeight: Optional[float], groundWaveStrength: Optional[float], producer1Producer1Type: Optional[int], producer1Producer1Position: Optional[Vector2], producer1Producer1Length: Optional[float], producer1Producer1Width: Optional[float], producer1Producer1Angle: Optional[float], producer1Producer1Amplitude: Optional[float], producer1Producer1Frequency: Optional[float], producer1Producer1Phase: Optional[float], producer2Producer2Type: Optional[int], producer2Producer2Position: Optional[Vector2], producer2Producer2Length: Optional[float], producer2Producer2Width: Optional[float], producer2Producer2Angle: Optional[float], producer2Producer2Amplitude: Optional[float], producer2Producer2Frequency: Optional[float], producer2Producer2Phase: Optional[float]) -> Effect:
        """Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            view: View (0: Wireframe Preview, 1: Height Map).
            wireframeControlsHorizontalRotation: Horizontal Rotation.
            wireframeControlsVerticalRotation: Vertical Rotation [range 0..90].
            wireframeControlsVerticalScale: Vertical Scale [range 0..10].
            heightMapControlsBrightness: Brightness [range -1..2].
            heightMapControlsContrast: Contrast [range 0..4].
            heightMapControlsGamma: Gamma Adjustment [range 0.01..10].
            heightMapControlsRenderDryAreasAs: Render Dry Areas As (0: Solid, 1: Transparent).
            heightMapControlsTransparency: Transparency [range 0..1].
            simulationGridResolution: Grid Resolution [range 1..400].
            simulationGridResDownsamples: Grid Res Downsamples.
            simulationWaveSpeed: Wave Speed [range 0..5].
            simulationDamping: Damping [range 0..5].
            simulationReflectEdges: Reflect Edges (0: None, 1: Left, 2: Top, 3: Right, 4: Bottom, 5: All).
            simulationPreRoll: Pre-roll (seconds) [range 0..30].
            groundGround: Ground.
            groundSteepness: Steepness [range 0..2].
            groundHeight: Height [range 0..2].
            groundWaveStrength: Wave Strength [range 0..1].
            producer1Producer1Type: Type (0: Ring, 1: Line).
            producer1Producer1Position: Position.
            producer1Producer1Length: Height/Length [range 0..2].
            producer1Producer1Width: Width [range 0..2].
            producer1Producer1Angle: Angle.
            producer1Producer1Amplitude: Amplitude [range -5..5].
            producer1Producer1Frequency: Frequency [range 0..30].
            producer1Producer1Phase: Phase.
            producer2Producer2Type: Type (0: Ring, 1: Line).
            producer2Producer2Position: Position.
            producer2Producer2Length: Height/Length [range 0..2].
            producer2Producer2Width: Width [range 0..2].
            producer2Producer2Angle: Angle.
            producer2Producer2Amplitude: Amplitude [range -5..5].
            producer2Producer2Frequency: Frequency [range 0..30].
            producer2Producer2Phase: Phase.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_wave_world(cls, options: CreateWaveWorldOptions) -> Effect:
        """Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Wave World` Simulation effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_wave_world(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateWaveWorldOptions) else CreateWaveWorldOptions(*args, **kwargs)
        return SimulationEffectsAPI(cls._configuration()).create_wave_world(CreateWaveWorldRequest(**to_kwargs(options)))
