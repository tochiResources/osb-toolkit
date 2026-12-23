from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.blur_sharpen_effects_api import BlurSharpenEffectsAPI
from osbtk.models.api.effects.create_bilateral_blur_request import CreateBilateralBlurRequest
from osbtk.models.api.effects.create_camera_lens_blur_request import CreateCameraLensBlurRequest
from osbtk.models.api.effects.create_camera_shake_deblur_request import CreateCameraShakeDeblurRequest
from osbtk.models.api.effects.create_channel_blur_request import CreateChannelBlurRequest
from osbtk.models.api.effects.create_compound_blur_request import CreateCompoundBlurRequest
from osbtk.models.api.effects.create_cross_blur_request import CreateCrossBlurRequest
from osbtk.models.api.effects.create_directional_blur_request import CreateDirectionalBlurRequest
from osbtk.models.api.effects.create_fast_box_blur_request import CreateFastBoxBlurRequest
from osbtk.models.api.effects.create_fast_radial_blur_request import CreateFastRadialBlurRequest
from osbtk.models.api.effects.create_gaussian_blur_request import CreateGaussianBlurRequest
from osbtk.models.api.effects.create_radial_blur_request import CreateRadialBlurRequest
from osbtk.models.api.effects.create_sharpen_request import CreateSharpenRequest
from osbtk.models.api.effects.create_smart_blur_request import CreateSmartBlurRequest
from osbtk.models.api.effects.create_unsharp_mask_request import CreateUnsharpMaskRequest
from osbtk.models.api.effects.create_variable_radial_blur_request import CreateVariableRadialBlurRequest
from osbtk.models.api.effects.create_vector_blur_request import CreateVectorBlurRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateBilateralBlurOptions, CreateCameraLensBlurOptions, CreateCameraShakeDeblurOptions, CreateChannelBlurOptions, CreateCompoundBlurOptions, CreateCrossBlurOptions, CreateDirectionalBlurOptions, CreateFastBoxBlurOptions, CreateFastRadialBlurOptions, CreateGaussianBlurOptions, CreateRadialBlurOptions, CreateSharpenOptions, CreateSmartBlurOptions, CreateUnsharpMaskOptions, CreateVariableRadialBlurOptions, CreateVectorBlurOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class BlurSharpenEffects(ABC):
    """The stateless osb_client `BlurSharpenEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `BlurSharpenEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> BlurSharpenEffectsAPI:
        """Returns the generated `BlurSharpenEffects` API bound to the stateless native bridge."""
        return BlurSharpenEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_bilateral_blur(cls, radius: Optional[float], threshold: Optional[float], colorize: Optional[bool]) -> Effect:
        """Create a configured `Bilateral Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            radius: Radius [range 0..200].
            threshold: Threshold [range 0..100].
            colorize: Colorize.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_bilateral_blur(cls, options: CreateBilateralBlurOptions) -> Effect:
        """Create a configured `Bilateral Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Bilateral Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_bilateral_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Bilateral Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBilateralBlurOptions) else CreateBilateralBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_bilateral_blur(CreateBilateralBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_camera_lens_blur(cls, blurRadius: Optional[float], irisPropertiesIrisShape: Optional[int], irisPropertiesIrisRoundness: Optional[float], irisPropertiesIrisAspectRatio: Optional[float], irisPropertiesIrisRotation: Optional[float], irisPropertiesDiffractionFringe: Optional[float], blurMapBlurMapLayer: Optional[int], blurMapChannel: Optional[int], blurMapPlacement: Optional[int], blurMapBlurFocalDistance: Optional[float], blurMapInvertBlurMap: Optional[bool], highlightSpecularBrightness: Optional[float], highlightSpecularThreshold: Optional[float], highlightHighlightSaturation: Optional[float], repeatEdge: Optional[bool], useLinear: Optional[bool]) -> Effect:
        """Create a configured `Camera Lens Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            blurRadius: Blur Radius [range 0..500].
            irisPropertiesIrisShape: Shape (0: Triangle, 1: Square, 2: Pentagon, 3: Hexagon, 4: Heptagon, 5: Octagon, 6: Nonagon, 7: Decagon, 8: Circle).
            irisPropertiesIrisRoundness: Roundness [range 0..100].
            irisPropertiesIrisAspectRatio: Aspect Ratio [range 0.01..100].
            irisPropertiesIrisRotation: Rotation.
            irisPropertiesDiffractionFringe: Diffraction Fringe [range 0..500].
            blurMapBlurMapLayer: Layer.
            blurMapChannel: Channel (0: Luminance, 1: Alpha, 2: Color).
            blurMapPlacement: Placement (0: Center, 1: Stretch).
            blurMapBlurFocalDistance: Blur Focal Distance [range 0..255].
            blurMapInvertBlurMap: Invert Blur Map.
            highlightSpecularBrightness: Gain [range 0..100].
            highlightSpecularThreshold: Threshold [range 0..255].
            highlightHighlightSaturation: Saturation [range 0..100].
            repeatEdge: Repeat Edge Pixels.
            useLinear: Use Linear Working Space.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_camera_lens_blur(cls, options: CreateCameraLensBlurOptions) -> Effect:
        """Create a configured `Camera Lens Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Camera Lens Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_camera_lens_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Camera Lens Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCameraLensBlurOptions) else CreateCameraLensBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_camera_lens_blur(CreateCameraLensBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_camera_shake_deblur(cls, blurDuration: Optional[float], deblurMethod: Optional[int], strength: Optional[float], shakeSensitivity: Optional[float], searchRange: Optional[float], patchSize: Optional[float], threshold: Optional[float], showBlurryFrames: Optional[bool]) -> Effect:
        """Create a configured `Camera-Shake Deblur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            blurDuration: Blur Duration [range 1..10].
            deblurMethod: Deblur Method (0: High Quality (slower), 1: Standard).
            strength: Strength [range 100..200].
            shakeSensitivity: Shake Sensitivity [range 0..100].
            searchRange: Search Range [range 0..64].
            patchSize: Patch Size [range 8..256].
            threshold: Threshold [range 0..500].
            showBlurryFrames: Show Blurry Frames.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_camera_shake_deblur(cls, options: CreateCameraShakeDeblurOptions) -> Effect:
        """Create a configured `Camera-Shake Deblur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Camera-Shake Deblur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_camera_shake_deblur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Camera-Shake Deblur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCameraShakeDeblurOptions) else CreateCameraShakeDeblurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_camera_shake_deblur(CreateCameraShakeDeblurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_channel_blur(cls, redBlurriness: Optional[float], greenBlurriness: Optional[float], blueBlurriness: Optional[float], alphaBlurriness: Optional[float], repeatEdge: Optional[bool], dimensions: Optional[int]) -> Effect:
        """Create a configured `Channel Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            redBlurriness: Red Blurriness [range 0..3000].
            greenBlurriness: Green Blurriness [range 0..3000].
            blueBlurriness: Blue Blurriness [range 0..3000].
            alphaBlurriness: Alpha Blurriness [range 0..3000].
            repeatEdge: Repeat Edge Pixels.
            dimensions: Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_channel_blur(cls, options: CreateChannelBlurOptions) -> Effect:
        """Create a configured `Channel Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Channel Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_channel_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Channel Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateChannelBlurOptions) else CreateChannelBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_channel_blur(CreateChannelBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_compound_blur(cls, blurLayer: Optional[int], maximumBlur: Optional[float], stretchMapToFit: Optional[bool], invertBlur: Optional[bool]) -> Effect:
        """Create a configured `Compound Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            blurLayer: Blur Layer.
            maximumBlur: Maximum Blur [range 0..1000].
            stretchMapToFit: Stretch Map to Fit.
            invertBlur: Invert Blur.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_compound_blur(cls, options: CreateCompoundBlurOptions) -> Effect:
        """Create a configured `Compound Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Compound Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_compound_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Compound Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCompoundBlurOptions) else CreateCompoundBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_compound_blur(CreateCompoundBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_cross_blur(cls, radiusX: Optional[float], radiusY: Optional[float], transferMode: Optional[int], repeatEdge: Optional[bool]) -> Effect:
        """Create a configured `Cross Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            radiusX: Radius X [range 0..500].
            radiusY: Radius Y [range 0..500].
            transferMode: Transfer Mode (0: Blend, 1: Add, 2: Screen, 3: Lighten).
            repeatEdge: Repeat Edge Pixels.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_cross_blur(cls, options: CreateCrossBlurOptions) -> Effect:
        """Create a configured `Cross Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Cross Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_cross_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Cross Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCrossBlurOptions) else CreateCrossBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_cross_blur(CreateCrossBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_directional_blur(cls, direction: Optional[float], length: Optional[float]) -> Effect:
        """Create a configured `Directional Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            direction: Direction.
            length: Blur Length [range 0..1000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_directional_blur(cls, options: CreateDirectionalBlurOptions) -> Effect:
        """Create a configured `Directional Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Directional Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_directional_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Directional Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDirectionalBlurOptions) else CreateDirectionalBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_directional_blur(CreateDirectionalBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_fast_box_blur(cls, radius: Optional[float], iterations: Optional[float], dimensions: Optional[int], repeatEdge: Optional[bool]) -> Effect:
        """Create a configured `Fast Box Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            radius: Blur Radius [range 0..3000].
            iterations: Iterations [range 1..50].
            dimensions: Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
            repeatEdge: Repeat Edge Pixels.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_fast_box_blur(cls, options: CreateFastBoxBlurOptions) -> Effect:
        """Create a configured `Fast Box Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Fast Box Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_fast_box_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Fast Box Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFastBoxBlurOptions) else CreateFastBoxBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_fast_box_blur(CreateFastBoxBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_fast_radial_blur(cls, center: Optional[Vector2], amount: Optional[float], zoom: Optional[int]) -> Effect:
        """Create a configured `Fast Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            center: Center.
            amount: Amount [range 0..100].
            zoom: Zoom (0: Standard, 1: Brightest, 2: Darkest).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_fast_radial_blur(cls, options: CreateFastRadialBlurOptions) -> Effect:
        """Create a configured `Fast Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Fast Radial Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_fast_radial_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Fast Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFastRadialBlurOptions) else CreateFastRadialBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_fast_radial_blur(CreateFastRadialBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_gaussian_blur(cls, blurriness: Optional[float], dimensions: Optional[int], repeatEdge: Optional[bool]) -> Effect:
        """Create a configured `Gaussian Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            blurriness: Blurriness [range 0..30000].
            dimensions: Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
            repeatEdge: Repeat Edge Pixels.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_gaussian_blur(cls, options: CreateGaussianBlurOptions) -> Effect:
        """Create a configured `Gaussian Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Gaussian Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_gaussian_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Gaussian Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGaussianBlurOptions) else CreateGaussianBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_gaussian_blur(CreateGaussianBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_radial_blur(cls, amount: Optional[float], center: Optional[Vector2], type: Optional[int], antialiasing: Optional[int], randomSeed: Optional[float]) -> Effect:
        """Create a configured `Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            amount: Amount [range 0..1000].
            center: Center.
            type: Type (0: Spin, 1: Zoom).
            antialiasing: Antialiasing (Best Quality) (0: Low, 1: High).
            randomSeed: Random Seed [range 0..100000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_radial_blur(cls, options: CreateRadialBlurOptions) -> Effect:
        """Create a configured `Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Radial Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_radial_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRadialBlurOptions) else CreateRadialBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_radial_blur(CreateRadialBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_sharpen(cls, amount: Optional[float]) -> Effect:
        """Create a configured `Sharpen` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            amount: Sharpen Amount [range 0..4000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_sharpen(cls, options: CreateSharpenOptions) -> Effect:
        """Create a configured `Sharpen` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Sharpen` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_sharpen(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Sharpen` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSharpenOptions) else CreateSharpenOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_sharpen(CreateSharpenRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_smart_blur(cls, radius: Optional[float], threshold: Optional[float], mode: Optional[int]) -> Effect:
        """Create a configured `Smart Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            radius: Radius [range 0..100].
            threshold: Threshold [range 0..100].
            mode: Mode (0: Normal, 1: Edge Only, 2: Overlay Edge).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_smart_blur(cls, options: CreateSmartBlurOptions) -> Effect:
        """Create a configured `Smart Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Smart Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_smart_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Smart Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSmartBlurOptions) else CreateSmartBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_smart_blur(CreateSmartBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_unsharp_mask(cls, amount: Optional[float], radius: Optional[float], threshold: Optional[float]) -> Effect:
        """Create a configured `Unsharp Mask` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            amount: Amount [range 0..500].
            radius: Radius [range 0.1..500].
            threshold: Threshold [range 0..255].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_unsharp_mask(cls, options: CreateUnsharpMaskOptions) -> Effect:
        """Create a configured `Unsharp Mask` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Unsharp Mask` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_unsharp_mask(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Unsharp Mask` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateUnsharpMaskOptions) else CreateUnsharpMaskOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_unsharp_mask(CreateUnsharpMaskRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_variable_radial_blur(cls, type: Optional[int], amount: Optional[float], quality: Optional[float], center: Optional[Vector2]) -> Effect:
        """Create a configured `Variable Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            type: Type (0: Straight Zoom, 1: Fading Zoom, 2: Centered, 3: Rotate, 4: Rotate Fading).
            amount: Amount [range -100..100].
            quality: Quality [range 1..100].
            center: Center.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_variable_radial_blur(cls, options: CreateVariableRadialBlurOptions) -> Effect:
        """Create a configured `Variable Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Variable Radial Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_variable_radial_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Variable Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVariableRadialBlurOptions) else CreateVariableRadialBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_variable_radial_blur(CreateVariableRadialBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vector_blur(cls, type: Optional[int], amount: Optional[float], angleOffset: Optional[float], ridgeSmoothness: Optional[float], vectorMap: Optional[int], property: Optional[int], mapSoftness: Optional[float]) -> Effect:
        """Create a configured `Vector Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            type: Type (0: Natural, 1: Constant Length, 2: Perpendicular, 3: Direction Center, 4: Direction Fading).
            amount: Amount [range 0..500].
            angleOffset: Angle Offset.
            ridgeSmoothness: Ridge Smoothness [range 0..100].
            vectorMap: Vector Map.
            property: Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
            mapSoftness: Map Softness [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vector_blur(cls, options: CreateVectorBlurOptions) -> Effect:
        """Create a configured `Vector Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Vector Blur` Blur & Sharpen effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vector_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Vector Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVectorBlurOptions) else CreateVectorBlurOptions(*args, **kwargs)
        return BlurSharpenEffectsAPI(cls._configuration()).create_vector_blur(CreateVectorBlurRequest(**to_kwargs(options)))
