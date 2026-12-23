from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.transition_effects_api import TransitionEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_block_dissolve_request import CreateBlockDissolveRequest
from osbtk.models.api.effects.create_card_wipe_request import CreateCardWipeRequest
from osbtk.models.api.effects.create_glass_wipe_request import CreateGlassWipeRequest
from osbtk.models.api.effects.create_gradient_wipe_request import CreateGradientWipeRequest
from osbtk.models.api.effects.create_grid_wipe_request import CreateGridWipeRequest
from osbtk.models.api.effects.create_iris_wipe_request import CreateIrisWipeRequest
from osbtk.models.api.effects.create_light_wipe_request import CreateLightWipeRequest
from osbtk.models.api.effects.create_line_sweep_request import CreateLineSweepRequest
from osbtk.models.api.effects.create_linear_wipe_request import CreateLinearWipeRequest
from osbtk.models.api.effects.create_luminance_image_wipe_request import CreateLuminanceImageWipeRequest
from osbtk.models.api.effects.create_radial_scale_wipe_request import CreateRadialScaleWipeRequest
from osbtk.models.api.effects.create_radial_wipe_request import CreateRadialWipeRequest
from osbtk.models.api.effects.create_scale_wipe_request import CreateScaleWipeRequest
from osbtk.models.api.effects.create_serrated_wipe_request import CreateSerratedWipeRequest
from osbtk.models.api.effects.create_twist_wipe_request import CreateTwistWipeRequest
from osbtk.models.api.effects.create_venetian_blinds_request import CreateVenetianBlindsRequest
from osbtk.models.api.effects.create_warp_dissolve_request import CreateWarpDissolveRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateBlockDissolveOptions, CreateCardWipeOptions, CreateGlassWipeOptions, CreateGradientWipeOptions, CreateGridWipeOptions, CreateIrisWipeOptions, CreateLightWipeOptions, CreateLineSweepOptions, CreateLinearWipeOptions, CreateLuminanceImageWipeOptions, CreateRadialScaleWipeOptions, CreateRadialWipeOptions, CreateScaleWipeOptions, CreateSerratedWipeOptions, CreateTwistWipeOptions, CreateVenetianBlindsOptions, CreateWarpDissolveOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class TransitionEffects(ABC):
    """The stateless osb_client `TransitionEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `TransitionEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> TransitionEffectsAPI:
        """Returns the generated `TransitionEffects` API bound to the stateless native bridge."""
        return TransitionEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_block_dissolve(cls, completion: Optional[float], blockWidth: Optional[float], blockHeight: Optional[float], feather: Optional[float], softEdges: Optional[bool]) -> Effect:
        """Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Transition Completion [range 0..100].
            blockWidth: Block Width [range 1..4000].
            blockHeight: Block Height [range 1..4000].
            feather: Feather [range 0..400].
            softEdges: Soft Edges (Best Quality).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_block_dissolve(cls, options: CreateBlockDissolveOptions) -> Effect:
        """Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Block Dissolve` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_block_dissolve(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBlockDissolveOptions) else CreateBlockDissolveOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_block_dissolve(CreateBlockDissolveRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_card_wipe(cls, completion: Optional[float], transitionWidth: Optional[float], backLayer: Optional[int], rowsAndColumns: Optional[int], rows: Optional[float], columns: Optional[float], cardScale: Optional[float], flipAxis: Optional[int], flipDirection: Optional[int], flipOrder: Optional[int], gradientLayer: Optional[int], timingRandomness: Optional[float], randomSeed: Optional[float], cameraSystem: Optional[int], cameraPositionXRotation: Optional[float], cameraPositionYRotation: Optional[float], cameraPositionZRotation: Optional[float], cameraPositionXyPosition: Optional[Vector2], cameraPositionCameraZ: Optional[float], cameraPositionFocalLength: Optional[float], cameraPositionTransformOrder: Optional[int], cornerPinsUpperLeftCorner: Optional[Vector2], cornerPinsUpperRightCorner: Optional[Vector2], cornerPinsLowerLeftCorner: Optional[Vector2], cornerPinsLowerRightCorner: Optional[Vector2], cornerPinsAutoFocalLength: Optional[bool], cornerPinsFocalLength: Optional[float], lightingLightType: Optional[int], lightingLightIntensity: Optional[float], lightingLightColor: Optional[Color4], lightingLightPosition: Optional[Vector2], lightingLightDepth: Optional[float], lightingAmbientLight: Optional[float], materialDiffuse: Optional[float], materialSpecular: Optional[float], materialHighlightSharpness: Optional[float], positionJitterXJitterAmount: Optional[float], positionJitterJitterSpeed: Optional[float], positionJitterYJitterAmount: Optional[float], positionJitterYJitterSpeed: Optional[float], positionJitterZJitterAmount: Optional[float], positionJitterZJitterSpeed: Optional[float], rotationJitterXRotJitterAmount: Optional[float], rotationJitterRotJitterSpeed: Optional[float], rotationJitterYRotJitterAmount: Optional[float], rotationJitterYRotJitterSpeed: Optional[float], rotationJitterZRotJitterAmount: Optional[float], rotationJitterZRotJitterSpeed: Optional[float]) -> Effect:
        """Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Transition Completion [range 0..100].
            transitionWidth: Transition Width [range 1..100].
            backLayer: Back Layer.
            rowsAndColumns: Rows & Columns (0: Independent, 1: Columns Follows Rows).
            rows: Rows [range 1..1000].
            columns: Columns [range 1..1000].
            cardScale: Card Scale [range 0.01..10].
            flipAxis: Flip Axis (0: X, 1: Y, 2: Random).
            flipDirection: Flip Direction (0: Positive, 1: Negative, 2: Random).
            flipOrder: Flip Order (0: Left to Right, 1: Right to Left, 2: Top to Bottom, 3: Bottom to Top, 4: Top Left to Bottom Right, 5: Top Right to Bottom Left, 6: Bottom Left to Top Right, 7: Bottom Right to Top Left, 8: Gradient).
            gradientLayer: Gradient Layer.
            timingRandomness: Timing Randomness [range 0..1].
            randomSeed: Random Seed [range 0..10000].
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
            positionJitterXJitterAmount: X Jitter Amount [range 0..100].
            positionJitterJitterSpeed: Jitter Speed [range 0..100].
            positionJitterYJitterAmount: Y Jitter Amount [range 0..100].
            positionJitterYJitterSpeed: Y Jitter Speed [range 0..100].
            positionJitterZJitterAmount: Z Jitter Amount [range 0..100].
            positionJitterZJitterSpeed: Z Jitter Speed [range 0..100].
            rotationJitterXRotJitterAmount: X Rot Jitter Amount [range 0..360].
            rotationJitterRotJitterSpeed: Rot Jitter Speed [range 0..100].
            rotationJitterYRotJitterAmount: Y Rot Jitter Amount [range 0..360].
            rotationJitterYRotJitterSpeed: Y Rot Jitter Speed [range 0..100].
            rotationJitterZRotJitterAmount: Z Rot Jitter Amount [range 0..360].
            rotationJitterZRotJitterSpeed: Z Rot Jitter Speed [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_card_wipe(cls, options: CreateCardWipeOptions) -> Effect:
        """Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Card Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_card_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCardWipeOptions) else CreateCardWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_card_wipe(CreateCardWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_glass_wipe(cls, completion: Optional[float], layerToReveal: Optional[int], gradientLayer: Optional[int], softness: Optional[float], displacementAmount: Optional[float]) -> Effect:
        """Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Completion [range 0..100].
            layerToReveal: Layer to Reveal.
            gradientLayer: Gradient Layer.
            softness: Softness [range 0..100].
            displacementAmount: Displacement Amount [range -100..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_glass_wipe(cls, options: CreateGlassWipeOptions) -> Effect:
        """Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Glass Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_glass_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGlassWipeOptions) else CreateGlassWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_glass_wipe(CreateGlassWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_gradient_wipe(cls, completion: Optional[float], softness: Optional[float], gradientLayer: Optional[int], gradientPlacement: Optional[int], invert: Optional[bool]) -> Effect:
        """Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Transition Completion [range 0..100].
            softness: Transition Softness [range 0..100].
            gradientLayer: Gradient Layer.
            gradientPlacement: Gradient Placement (0: Tile Gradient, 1: Center Gradient, 2: Stretch Gradient to Fit).
            invert: Invert Gradient.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_gradient_wipe(cls, options: CreateGradientWipeOptions) -> Effect:
        """Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Gradient Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_gradient_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGradientWipeOptions) else CreateGradientWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_gradient_wipe(CreateGradientWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_grid_wipe(cls, completion: Optional[float], center: Optional[Vector2], rotation: Optional[float], border: Optional[float], tiles: Optional[float], shape: Optional[int], reverse: Optional[bool]) -> Effect:
        """Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Completion [range 0..100].
            center: Center.
            rotation: Rotation.
            border: Border [range 0..100].
            tiles: Tiles [range 1..500].
            shape: Shape (0: Doors, 1: Radial, 2: Rectangular).
            reverse: Reverse Transition.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_grid_wipe(cls, options: CreateGridWipeOptions) -> Effect:
        """Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Grid Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_grid_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGridWipeOptions) else CreateGridWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_grid_wipe(CreateGridWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_iris_wipe(cls, center: Optional[Vector2], points: Optional[float], outerRadius: Optional[float], useInnerRadius: Optional[bool], innerRadius: Optional[float], rotation: Optional[float], feather: Optional[float]) -> Effect:
        """Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            center: Iris Center.
            points: Iris Points [range 6..32].
            outerRadius: Outer Radius [range 0..32000].
            useInnerRadius: Use Inner Radius.
            innerRadius: Inner Radius [range 0..32000].
            rotation: Rotation.
            feather: Feather [range 0..1000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_iris_wipe(cls, options: CreateIrisWipeOptions) -> Effect:
        """Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Iris Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_iris_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateIrisWipeOptions) else CreateIrisWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_iris_wipe(CreateIrisWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_light_wipe(cls, completion: Optional[float], center: Optional[Vector2], intensity: Optional[float], shape: Optional[int], direction: Optional[float], colorFromSource: Optional[bool], color: Optional[Color4], reverse: Optional[bool]) -> Effect:
        """Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Completion [range 0..100].
            center: Center.
            intensity: Intensity [range 0..1000].
            shape: Shape (0: Doors, 1: Round, 2: Square).
            direction: Direction.
            colorFromSource: Color from Source.
            color: Color.
            reverse: Reverse Transition.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_light_wipe(cls, options: CreateLightWipeOptions) -> Effect:
        """Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Light Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_light_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLightWipeOptions) else CreateLightWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_light_wipe(CreateLightWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_line_sweep(cls, completion: Optional[float], direction: Optional[float], thickness: Optional[float], slant: Optional[float], flipDirection: Optional[bool]) -> Effect:
        """Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Completion [range 0..100].
            direction: Direction.
            thickness: Thickness [range 1..500].
            slant: Slant [range -500..500].
            flipDirection: Flip Direction.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_line_sweep(cls, options: CreateLineSweepOptions) -> Effect:
        """Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Line Sweep` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_line_sweep(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLineSweepOptions) else CreateLineSweepOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_line_sweep(CreateLineSweepRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_linear_wipe(cls, completion: Optional[float], angle: Optional[float], feather: Optional[float]) -> Effect:
        """Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Transition Completion [range 0..100].
            angle: Wipe Angle.
            feather: Feather [range 0..32000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_linear_wipe(cls, options: CreateLinearWipeOptions) -> Effect:
        """Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Linear Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_linear_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLinearWipeOptions) else CreateLinearWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_linear_wipe(CreateLinearWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_luminance_image_wipe(cls, completion: Optional[float], borderSoftness: Optional[float], autoSoftness: Optional[bool], layer: Optional[int], property: Optional[int], blur: Optional[float], inverseGradient: Optional[bool]) -> Effect:
        """Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Completion [range 0..100].
            borderSoftness: Border Softness [range 0..100].
            autoSoftness: Auto Softness.
            layer: Layer.
            property: Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Saturation).
            blur: Blur [range 0..200].
            inverseGradient: Inverse Gradient.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_luminance_image_wipe(cls, options: CreateLuminanceImageWipeOptions) -> Effect:
        """Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Luminance Image Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_luminance_image_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLuminanceImageWipeOptions) else CreateLuminanceImageWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_luminance_image_wipe(CreateLuminanceImageWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_radial_scale_wipe(cls, completion: Optional[float], center: Optional[Vector2], reverse: Optional[bool]) -> Effect:
        """Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Completion [range 0..100].
            center: Center.
            reverse: Reverse Transition.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_radial_scale_wipe(cls, options: CreateRadialScaleWipeOptions) -> Effect:
        """Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Radial Scale Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_radial_scale_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRadialScaleWipeOptions) else CreateRadialScaleWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_radial_scale_wipe(CreateRadialScaleWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_radial_wipe(cls, completion: Optional[float], startAngle: Optional[float], center: Optional[Vector2], wipe: Optional[int], feather: Optional[float]) -> Effect:
        """Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Transition Completion [range 0..100].
            startAngle: Start Angle.
            center: Wipe Center.
            wipe: Wipe (0: Clockwise, 1: Counterclockwise, 2: Both).
            feather: Feather [range 0..32000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_radial_wipe(cls, options: CreateRadialWipeOptions) -> Effect:
        """Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Radial Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_radial_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRadialWipeOptions) else CreateRadialWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_radial_wipe(CreateRadialWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_scale_wipe(cls, stretch: Optional[float], center: Optional[Vector2], direction: Optional[float]) -> Effect:
        """Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            stretch: Stretch [range 0..1000].
            center: Center.
            direction: Direction.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_scale_wipe(cls, options: CreateScaleWipeOptions) -> Effect:
        """Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Scale Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_scale_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateScaleWipeOptions) else CreateScaleWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_scale_wipe(CreateScaleWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_serrated_wipe(cls, completion: Optional[float], center: Optional[Vector2], direction: Optional[float], height: Optional[float], width: Optional[float], shape: Optional[int]) -> Effect:
        """Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Completion [range 0..100].
            center: Center.
            direction: Direction.
            height: Height [range 0..100].
            width: Width [range 1..1000].
            shape: Shape (0: Spikes, 1: RoboJaw, 2: Block, 3: Waves).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_serrated_wipe(cls, options: CreateSerratedWipeOptions) -> Effect:
        """Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Serrated Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_serrated_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSerratedWipeOptions) else CreateSerratedWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_serrated_wipe(CreateSerratedWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_twist_wipe(cls, completion: Optional[float], backside: Optional[int], shading: Optional[bool], center: Optional[Vector2], axis: Optional[float]) -> Effect:
        """Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Completion [range 0..100].
            backside: Backside.
            shading: Shading.
            center: Center.
            axis: Axis.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_twist_wipe(cls, options: CreateTwistWipeOptions) -> Effect:
        """Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Twist Wipe` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_twist_wipe(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTwistWipeOptions) else CreateTwistWipeOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_twist_wipe(CreateTwistWipeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_venetian_blinds(cls, completion: Optional[float], direction: Optional[float], width: Optional[float], feather: Optional[float]) -> Effect:
        """Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Transition Completion [range 0..100].
            direction: Direction.
            width: Width [range 1..32000].
            feather: Feather [range 0..32000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_venetian_blinds(cls, options: CreateVenetianBlindsOptions) -> Effect:
        """Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Venetian Blinds` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_venetian_blinds(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVenetianBlindsOptions) else CreateVenetianBlindsOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_venetian_blinds(CreateVenetianBlindsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_warp_dissolve(cls, completion: Optional[float], layerToReveal: Optional[int], reactorLayer: Optional[int], reactor: Optional[int], smoothness: Optional[float], warpAmount: Optional[float], warpDirection: Optional[int], blendSpan: Optional[float]) -> Effect:
        """Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Completion [range 0..100].
            layerToReveal: Layer to Reveal.
            reactorLayer: Reactor Layer.
            reactor: Reactor (0: Brightness, 1: Contrast Differences, 2: Local Differences).
            smoothness: Smoothness [range 0..200].
            warpAmount: Warp Amount [range -1000..1000].
            warpDirection: Warp Direction (0: Joint, 1: Opposing, 2: Twisting).
            blendSpan: Blend Span [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_warp_dissolve(cls, options: CreateWarpDissolveOptions) -> Effect:
        """Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Warp Dissolve` Transition effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_warp_dissolve(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateWarpDissolveOptions) else CreateWarpDissolveOptions(*args, **kwargs)
        return TransitionEffectsAPI(cls._configuration()).create_warp_dissolve(CreateWarpDissolveRequest(**to_kwargs(options)))
