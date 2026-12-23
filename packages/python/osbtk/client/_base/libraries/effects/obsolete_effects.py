from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.obsolete_effects_api import ObsoleteEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_basic3_d_request import CreateBasic3DRequest
from osbtk.models.api.effects.create_basic_text_request import CreateBasicTextRequest
from osbtk.models.api.effects.create_color_key_request import CreateColorKeyRequest
from osbtk.models.api.effects.create_gaussian_blur_legacy_request import CreateGaussianBlurLegacyRequest
from osbtk.models.api.effects.create_lightning_request import CreateLightningRequest
from osbtk.models.api.effects.create_luma_key_request import CreateLumaKeyRequest
from osbtk.models.api.effects.create_path_text_request import CreatePathTextRequest
from osbtk.models.api.effects.create_reduce_interlace_flicker_request import CreateReduceInterlaceFlickerRequest
from osbtk.models.api.effects.create_spill_suppressor_request import CreateSpillSuppressorRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateBasic3DOptions, CreateBasicTextOptions, CreateColorKeyOptions, CreateGaussianBlurLegacyOptions, CreateLightningOptions, CreateLumaKeyOptions, CreatePathTextOptions, CreateReduceInterlaceFlickerOptions, CreateSpillSuppressorOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class ObsoleteEffects(ABC):
    """The stateless osb_client `ObsoleteEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `ObsoleteEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ObsoleteEffectsAPI:
        """Returns the generated `ObsoleteEffects` API bound to the stateless native bridge."""
        return ObsoleteEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_basic3_d(cls, swivel: Optional[float], tilt: Optional[float], distanceToImage: Optional[float], specularHighlight: Optional[bool], previewDrawPreviewWireframe: Optional[bool]) -> Effect:
        """Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            swivel: Swivel.
            tilt: Tilt.
            distanceToImage: Distance to Image [range -1000..30000].
            specularHighlight: Specular Highlight.
            previewDrawPreviewWireframe: Draw Preview Wireframe.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_basic3_d(cls, options: CreateBasic3DOptions) -> Effect:
        """Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Basic 3D` Obsolete effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_basic3_d(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBasic3DOptions) else CreateBasic3DOptions(*args, **kwargs)
        return ObsoleteEffectsAPI(cls._configuration()).create_basic3_d(CreateBasic3DRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_basic_text(cls, text: Optional[str], alignment: Optional[int], position: Optional[Vector2], fillAndStrokeDisplayOptions: Optional[int], fillAndStrokeFillColor: Optional[Color4], fillAndStrokeStrokeColor: Optional[Color4], fillAndStrokeStrokeWidth: Optional[float], size: Optional[float], tracking: Optional[float], lineSpacing: Optional[float], compositeOnOriginal: Optional[bool]) -> Effect:
        """Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            text: Text.
            alignment: Alignment (0: Left, 1: Center, 2: Right).
            position: Position.
            fillAndStrokeDisplayOptions: Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
            fillAndStrokeFillColor: Fill Color.
            fillAndStrokeStrokeColor: Stroke Color.
            fillAndStrokeStrokeWidth: Stroke Width [range 0..50].
            size: Size [range 0..512].
            tracking: Tracking [range -100..100].
            lineSpacing: Line Spacing [range 0..1000].
            compositeOnOriginal: Composite On Original.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_basic_text(cls, options: CreateBasicTextOptions) -> Effect:
        """Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Basic Text` Obsolete effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_basic_text(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBasicTextOptions) else CreateBasicTextOptions(*args, **kwargs)
        return ObsoleteEffectsAPI(cls._configuration()).create_basic_text(CreateBasicTextRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_key(cls, keyColor: Optional[Color4], colorTolerance: Optional[float], edgeThin: Optional[float], edgeFeather: Optional[float]) -> Effect:
        """Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            keyColor: Key Color.
            colorTolerance: Color Tolerance [range 0..255].
            edgeThin: Edge Thin [range -5..5].
            edgeFeather: Edge Feather [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_key(cls, options: CreateColorKeyOptions) -> Effect:
        """Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Key` Obsolete effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_key(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorKeyOptions) else CreateColorKeyOptions(*args, **kwargs)
        return ObsoleteEffectsAPI(cls._configuration()).create_color_key(CreateColorKeyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_gaussian_blur_legacy(cls, blurriness: Optional[float], blurDimensions: Optional[int]) -> Effect:
        """Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            blurriness: Blurriness [range 0..1000].
            blurDimensions: Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_gaussian_blur_legacy(cls, options: CreateGaussianBlurLegacyOptions) -> Effect:
        """Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Gaussian Blur (Legacy)` Obsolete effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_gaussian_blur_legacy(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGaussianBlurLegacyOptions) else CreateGaussianBlurLegacyOptions(*args, **kwargs)
        return ObsoleteEffectsAPI(cls._configuration()).create_gaussian_blur_legacy(CreateGaussianBlurLegacyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_lightning(cls, startPoint: Optional[Vector2], endPoint: Optional[Vector2], segments: Optional[float], amplitude: Optional[float], detailLevel: Optional[float], detailAmplitude: Optional[float], branching: Optional[float], rebranching: Optional[float], branchAngle: Optional[float], branchSegLength: Optional[float], branchSegments: Optional[float], branchWidth: Optional[float], speed: Optional[float], stability: Optional[float], fixedEndpoint: Optional[bool], width: Optional[float], widthVariation: Optional[float], coreWidth: Optional[float], outsideColor: Optional[Color4], insideColor: Optional[Color4], pullForce: Optional[float], pullDirection: Optional[float], randomSeed: Optional[float], blendingMode: Optional[int], rerunAtEachFrame: Optional[bool]) -> Effect:
        """Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            startPoint: Start Point.
            endPoint: End Point.
            segments: Segments [range 1..64].
            amplitude: Amplitude [range 0..1000].
            detailLevel: Detail Level [range 0..6].
            detailAmplitude: Detail Amplitude [range 0..1].
            branching: Branching [range 0..1].
            rebranching: Rebranching [range 0..1].
            branchAngle: Branch Angle.
            branchSegLength: Branch Seg. Length [range 0..2].
            branchSegments: Branch Segments [range 1..32].
            branchWidth: Branch Width [range 0..1].
            speed: Speed [range -100..100].
            stability: Stability [range 0..1].
            fixedEndpoint: Fixed Endpoint.
            width: Width [range 0..100].
            widthVariation: Width Variation [range 0..1].
            coreWidth: Core Width [range 0..1].
            outsideColor: Outside Color.
            insideColor: Inside Color.
            pullForce: Pull Force [range -100..100].
            pullDirection: Pull Direction.
            randomSeed: Random Seed [range 0..10000].
            blendingMode: Blending Mode (0: Normal, 1: Add, 2: Screen).
            rerunAtEachFrame: Rerun At Each Frame.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_lightning(cls, options: CreateLightningOptions) -> Effect:
        """Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Lightning` Obsolete effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_lightning(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLightningOptions) else CreateLightningOptions(*args, **kwargs)
        return ObsoleteEffectsAPI(cls._configuration()).create_lightning(CreateLightningRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_luma_key(cls, keyType: Optional[int], threshold: Optional[float], tolerance: Optional[float], edgeThin: Optional[float], edgeFeather: Optional[float]) -> Effect:
        """Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            keyType: Key Type (0: Key Out Brighter, 1: Key Out Darker, 2: Key Out Similar, 3: Key Out Dissimilar).
            threshold: Threshold [range 0..255].
            tolerance: Tolerance [range 0..255].
            edgeThin: Edge Thin [range -5..5].
            edgeFeather: Edge Feather [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_luma_key(cls, options: CreateLumaKeyOptions) -> Effect:
        """Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Luma Key` Obsolete effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_luma_key(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLumaKeyOptions) else CreateLumaKeyOptions(*args, **kwargs)
        return ObsoleteEffectsAPI(cls._configuration()).create_luma_key(CreateLumaKeyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_path_text(cls, text: Optional[str], pathOptionsShapeType: Optional[int], pathOptionsControlPointsTangent1: Optional[Vector2], pathOptionsControlPointsVertex1: Optional[Vector2], pathOptionsControlPointsTangent2: Optional[Vector2], pathOptionsControlPointsVertex2: Optional[Vector2], pathOptionsCustomPath: Optional[float], pathOptionsReversePath: Optional[bool], fillAndStrokeDisplayOptions: Optional[int], fillAndStrokeFillColor: Optional[Color4], fillAndStrokeStrokeColor: Optional[Color4], fillAndStrokeStrokeWidth: Optional[float], characterSize: Optional[float], characterTracking: Optional[float], characterKerning: Optional[str], characterOrientationCharacterRotation: Optional[float], characterOrientationCharacterShear: Optional[float], characterHorizontalShear: Optional[float], characterHorizontalScale: Optional[float], characterVerticalScale: Optional[float], paragraphAlignment: Optional[int], paragraphLeftMargin: Optional[float], paragraphRightMargin: Optional[float], paragraphLineSpacing: Optional[float], paragraphBaselineShift: Optional[float], advancedVisibleCharacters: Optional[float], advancedFadeTime: Optional[float], advancedJitterSettingsBaselineJitterMax: Optional[float], advancedJitterSettingsKerningJitterMax: Optional[float], advancedJitterSettingsRotationJitterMax: Optional[float], advancedJitterSettingsScaleJitterMax: Optional[float], compositeOnOriginal: Optional[bool]) -> Effect:
        """Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            text: Text.
            pathOptionsShapeType: Shape Type (0: Bezier, 1: Circle, 2: Loop, 3: Line).
            pathOptionsControlPointsTangent1: Tangent 1/Circle Point.
            pathOptionsControlPointsVertex1: Vertex 1/Circle Center.
            pathOptionsControlPointsTangent2: Tangent 2.
            pathOptionsControlPointsVertex2: Vertex 2/Line Right.
            pathOptionsCustomPath: Custom Path [range 0..32].
            pathOptionsReversePath: Reverse Path.
            fillAndStrokeDisplayOptions: Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
            fillAndStrokeFillColor: Fill Color.
            fillAndStrokeStrokeColor: Stroke Color.
            fillAndStrokeStrokeWidth: Stroke Width [range 0..50].
            characterSize: Size [range 0..512].
            characterTracking: Tracking [range -100..100].
            characterKerning: Kerning.
            characterOrientationCharacterRotation: Character Rotation.
            characterOrientationCharacterShear: Character Shear [range -70..70].
            characterHorizontalShear: Horizontal Shear [range -70..70].
            characterHorizontalScale: Horizontal Scale [range 1..1000].
            characterVerticalScale: Vertical Scale [range 1..1000].
            paragraphAlignment: Alignment (0: Left, 1: Right, 2: Center, 3: Force).
            paragraphLeftMargin: Left Margin [range -10000..10000].
            paragraphRightMargin: Right Margin [range -10000..10000].
            paragraphLineSpacing: Line Spacing [range -1000..1000].
            paragraphBaselineShift: Baseline Shift [range -1000..1000].
            advancedVisibleCharacters: Visible Characters [range 0..1024].
            advancedFadeTime: Fade Time [range 0..100].
            advancedJitterSettingsBaselineJitterMax: Baseline Jitter Max [range 0..1000].
            advancedJitterSettingsKerningJitterMax: Kerning Jitter Max [range 0..1000].
            advancedJitterSettingsRotationJitterMax: Rotation Jitter Max [range 0..360].
            advancedJitterSettingsScaleJitterMax: Scale Jitter Max [range 0..1000].
            compositeOnOriginal: Composite On Original.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_path_text(cls, options: CreatePathTextOptions) -> Effect:
        """Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Path Text` Obsolete effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_path_text(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePathTextOptions) else CreatePathTextOptions(*args, **kwargs)
        return ObsoleteEffectsAPI(cls._configuration()).create_path_text(CreatePathTextRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_reduce_interlace_flicker(cls, softness: Optional[float]) -> Effect:
        """Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            softness: Softness [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_reduce_interlace_flicker(cls, options: CreateReduceInterlaceFlickerOptions) -> Effect:
        """Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Reduce Interlace Flicker` Obsolete effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_reduce_interlace_flicker(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateReduceInterlaceFlickerOptions) else CreateReduceInterlaceFlickerOptions(*args, **kwargs)
        return ObsoleteEffectsAPI(cls._configuration()).create_reduce_interlace_flicker(CreateReduceInterlaceFlickerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_spill_suppressor(cls, colorToSuppress: Optional[Color4], colorAccuracy: Optional[int], suppression: Optional[float]) -> Effect:
        """Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            colorToSuppress: Color To Suppress.
            colorAccuracy: Color Accuracy (0: Faster, 1: Better).
            suppression: Suppression [range 0..200].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_spill_suppressor(cls, options: CreateSpillSuppressorOptions) -> Effect:
        """Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Spill Suppressor` Obsolete effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_spill_suppressor(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSpillSuppressorOptions) else CreateSpillSuppressorOptions(*args, **kwargs)
        return ObsoleteEffectsAPI(cls._configuration()).create_spill_suppressor(CreateSpillSuppressorRequest(**to_kwargs(options)))
