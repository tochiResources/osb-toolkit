from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.matte_effects_api import MatteEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_matte_choker_request import CreateMatteChokerRequest
from osbtk.models.api.effects.create_object_matte_request import CreateObjectMatteRequest
from osbtk.models.api.effects.create_refine_hard_matte_request import CreateRefineHardMatteRequest
from osbtk.models.api.effects.create_refine_soft_matte_request import CreateRefineSoftMatteRequest
from osbtk.models.api.effects.create_roto_brush_refine_edge_request import CreateRotoBrushRefineEdgeRequest
from osbtk.models.api.effects.create_simple_choker_request import CreateSimpleChokerRequest
from osbtk.models.api.effects.create_tracked_shape_matte_request import CreateTrackedShapeMatteRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateMatteChokerOptions, CreateObjectMatteOptions, CreateRefineHardMatteOptions, CreateRefineSoftMatteOptions, CreateRotoBrushRefineEdgeOptions, CreateSimpleChokerOptions, CreateTrackedShapeMatteOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class MatteEffects(ABC):
    """The stateless osb_client `MatteEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `MatteEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> MatteEffectsAPI:
        """Returns the generated `MatteEffects` API bound to the stateless native bridge."""
        return MatteEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_matte_choker(cls, geometricSoftness1: Optional[float], choke1: Optional[float], grayLevelSoftness1: Optional[float], geometricSoftness2: Optional[float], choke2: Optional[float], grayLevelSoftness2: Optional[float], iterations: Optional[float]) -> Effect:
        """Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            geometricSoftness1: Geometric Softness 1 [range 0..1000].
            choke1: Choke 1 [range -127..127].
            grayLevelSoftness1: Gray Level Softness 1 [range 0..100].
            geometricSoftness2: Geometric Softness 2 [range 0..1000].
            choke2: Choke 2 [range -127..127].
            grayLevelSoftness2: Gray Level Softness 2 [range 0..100].
            iterations: Iterations [range 1..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_matte_choker(cls, options: CreateMatteChokerOptions) -> Effect:
        """Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Matte Choker` Matte effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_matte_choker(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateMatteChokerOptions) else CreateMatteChokerOptions(*args, **kwargs)
        return MatteEffectsAPI(cls._configuration()).create_matte_choker(CreateMatteChokerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_object_matte(cls, objectPoint: Optional[Vector2], useBox: Optional[bool], boxTopLeft: Optional[Vector2], boxBottomRight: Optional[Vector2], objectTrackingTrackObject: Optional[bool], objectTrackingReferenceFrame: Optional[float], objectTrackingFramesBefore: Optional[float], objectTrackingFramesAfter: Optional[float], objectMatteFeather: Optional[float], objectMatteContrast: Optional[float], objectMatteShiftEdge: Optional[float], invert: Optional[bool], view: Optional[int]) -> Effect:
        """Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            objectPoint: Object Point.
            useBox: Use Box.
            boxTopLeft: Box Top Left.
            boxBottomRight: Box Bottom Right.
            objectTrackingTrackObject: Track Object.
            objectTrackingReferenceFrame: Reference Frame.
            objectTrackingFramesBefore: Frames Before [range 0..600].
            objectTrackingFramesAfter: Frames After [range 0..600].
            objectMatteFeather: Feather [range 0..100].
            objectMatteContrast: Contrast [range 0..100].
            objectMatteShiftEdge: Shift Edge [range -100..100].
            invert: Invert.
            view: View (0: Final Output, 1: Matte).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_object_matte(cls, options: CreateObjectMatteOptions) -> Effect:
        """Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Object Matte` Matte effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_object_matte(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateObjectMatteOptions) else CreateObjectMatteOptions(*args, **kwargs)
        return MatteEffectsAPI(cls._configuration()).create_object_matte(CreateObjectMatteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_refine_hard_matte(cls, smooth: Optional[float], feather: Optional[float], choke: Optional[float], reduceChatter: Optional[float], useMotionBlur: Optional[bool], motionBlurMotionBlurSamples: Optional[float], motionBlurShutterAngle: Optional[float], motionBlurHigherQuality: Optional[bool], decontaminate: Optional[bool], decontaminationAmount: Optional[float], extendWhereSmoothed: Optional[bool], increaseDecontaminationRadius: Optional[float], viewDecontaminationMap: Optional[bool], radius: Optional[float], alphaContrast: Optional[float], invert: Optional[bool]) -> Effect:
        """Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            smooth: Smooth [range 0..100].
            feather: Feather [range 0..100].
            choke: Choke [range -100..100].
            reduceChatter: Reduce Chatter [range 0..100].
            useMotionBlur: Use Motion Blur.
            motionBlurMotionBlurSamples: Motion Blur Samples [range 1..64].
            motionBlurShutterAngle: Shutter Angle [range 0..720].
            motionBlurHigherQuality: Higher Quality.
            decontaminate: Decontaminate Edge Colors.
            decontaminationAmount: Decontamination Amount [range 0..100].
            extendWhereSmoothed: Extend Where Smoothed.
            increaseDecontaminationRadius: Increase Decontamination Radius [range 0..100].
            viewDecontaminationMap: View Decontamination Map.
            radius: Additional Edge Radius [range 1..200].
            alphaContrast: Alpha Contrast [range 100..1000].
            invert: Invert.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_refine_hard_matte(cls, options: CreateRefineHardMatteOptions) -> Effect:
        """Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Refine Hard Matte` Matte effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_refine_hard_matte(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRefineHardMatteOptions) else CreateRefineHardMatteOptions(*args, **kwargs)
        return MatteEffectsAPI(cls._configuration()).create_refine_hard_matte(CreateRefineHardMatteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_refine_soft_matte(cls, calculateEdgeDetails: Optional[bool], radius: Optional[float], viewEdgeRegion: Optional[bool], smooth: Optional[float], feather: Optional[float], contrast: Optional[float], shiftEdge: Optional[float], chatterReduction: Optional[float], reduceChatter: Optional[float], useMotionBlur: Optional[bool], motionBlurMotionBlurSamples: Optional[float], motionBlurShutterAngle: Optional[float], motionBlurHigherQuality: Optional[bool], decontaminate: Optional[bool], decontaminationDecontaminationAmount: Optional[float], decontaminationExtendWhereSmoothed: Optional[bool], decontaminationIncreaseDecontaminationRadius: Optional[float], decontaminationViewDecontaminationMap: Optional[bool], invert: Optional[bool]) -> Effect:
        """Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            calculateEdgeDetails: Calculate Edge Details.
            radius: Additional Edge Radius [range 1..200].
            viewEdgeRegion: View Edge Region.
            smooth: Smooth [range 0..100].
            feather: Feather [range 0..100].
            contrast: Contrast [range 0..100].
            shiftEdge: Shift Edge [range -100..100].
            chatterReduction: Chatter Reduction [range 1..4].
            reduceChatter: Reduce Chatter [range 0..100].
            useMotionBlur: Use Motion Blur.
            motionBlurMotionBlurSamples: Motion Blur Samples [range 1..64].
            motionBlurShutterAngle: Shutter Angle [range 0..720].
            motionBlurHigherQuality: Higher Quality.
            decontaminate: Decontaminate Edge Colors.
            decontaminationDecontaminationAmount: Decontamination Amount [range 0..100].
            decontaminationExtendWhereSmoothed: Extend Where Smoothed.
            decontaminationIncreaseDecontaminationRadius: Increase Decontamination Radius [range 0..100].
            decontaminationViewDecontaminationMap: View Decontamination Map.
            invert: Invert.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_refine_soft_matte(cls, options: CreateRefineSoftMatteOptions) -> Effect:
        """Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Refine Soft Matte` Matte effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_refine_soft_matte(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRefineSoftMatteOptions) else CreateRefineSoftMatteOptions(*args, **kwargs)
        return MatteEffectsAPI(cls._configuration()).create_refine_soft_matte(CreateRefineSoftMatteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_roto_brush_refine_edge(cls, version: Optional[int], quality: Optional[int], rotoBrushPropagationSearchRadius: Optional[float], rotoBrushPropagationMotionThreshold: Optional[float], rotoBrushPropagationMotionDamping: Optional[float], rotoBrushPropagationViewSearchRegion: Optional[bool], rotoBrushMatteFeather: Optional[float], rotoBrushMatteContrast: Optional[float], rotoBrushMatteShiftEdge: Optional[float], rotoBrushMatteReduceChatter: Optional[float], rotoBrushMatteObject: Optional[float], refineEdgeMatteSmooth: Optional[float], refineEdgeMatteFeather: Optional[float], refineEdgeMatteContrast: Optional[float], refineEdgeMatteShiftEdge: Optional[float], refineEdgeMatteReduceChatter: Optional[float], refineEdgeMatteUseMotionBlur: Optional[bool], refineEdgeMatteMotionBlurMotionBlurSamples: Optional[float], refineEdgeMatteMotionBlurShutterAngle: Optional[float], refineEdgeMatteMotionBlurHigherQuality: Optional[bool], refineEdgeMatteDecontaminateEdgeColors: Optional[bool], refineEdgeMatteDecontaminationDecontaminationAmount: Optional[float], refineEdgeMatteDecontaminationExtendWhereSmoothed: Optional[bool], refineEdgeMatteDecontaminationIncreaseDecontaminationRadius: Optional[float], refineEdgeMatteDecontaminationViewDecontaminationMap: Optional[bool]) -> Effect:
        """Create a configured `Roto Brush & Refine Edge` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            version: Version (0: 1.0, 1: 2.0, 2: 3.0).
            quality: Quality (0: Standard, 1: Best).
            rotoBrushPropagationSearchRadius: Search Radius [range 0..100].
            rotoBrushPropagationMotionThreshold: Motion Threshold [range 0..100].
            rotoBrushPropagationMotionDamping: Motion Damping [range 0..100].
            rotoBrushPropagationViewSearchRegion: View Search Region.
            rotoBrushMatteFeather: Feather [range 0..100].
            rotoBrushMatteContrast: Contrast [range 0..100].
            rotoBrushMatteShiftEdge: Shift Edge [range -100..100].
            rotoBrushMatteReduceChatter: Reduce Chatter [range 0..100].
            rotoBrushMatteObject: Show Object [range 0..32].
            refineEdgeMatteSmooth: Smooth [range 0..100].
            refineEdgeMatteFeather: Feather [range 0..100].
            refineEdgeMatteContrast: Contrast [range 0..100].
            refineEdgeMatteShiftEdge: Shift Edge [range -100..100].
            refineEdgeMatteReduceChatter: Reduce Chatter [range 0..100].
            refineEdgeMatteUseMotionBlur: Use Motion Blur.
            refineEdgeMatteMotionBlurMotionBlurSamples: Samples [range 1..64].
            refineEdgeMatteMotionBlurShutterAngle: Shutter Angle [range 0..720].
            refineEdgeMatteMotionBlurHigherQuality: Higher Quality.
            refineEdgeMatteDecontaminateEdgeColors: Decontaminate Edge Colors.
            refineEdgeMatteDecontaminationDecontaminationAmount: Decontamination Amount [range 0..100].
            refineEdgeMatteDecontaminationExtendWhereSmoothed: Extend Where Smoothed.
            refineEdgeMatteDecontaminationIncreaseDecontaminationRadius: Increase Decontamination Radius [range 0..100].
            refineEdgeMatteDecontaminationViewDecontaminationMap: View Decontamination Map.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_roto_brush_refine_edge(cls, options: CreateRotoBrushRefineEdgeOptions) -> Effect:
        """Create a configured `Roto Brush & Refine Edge` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Roto Brush & Refine Edge` Matte effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_roto_brush_refine_edge(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Roto Brush & Refine Edge` Matte effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRotoBrushRefineEdgeOptions) else CreateRotoBrushRefineEdgeOptions(*args, **kwargs)
        return MatteEffectsAPI(cls._configuration()).create_roto_brush_refine_edge(CreateRotoBrushRefineEdgeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_simple_choker(cls, view: Optional[int], chokeMatte: Optional[float]) -> Effect:
        """Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            view: View (0: Final Output, 1: Matte).
            chokeMatte: Choke Matte [range -100..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_simple_choker(cls, options: CreateSimpleChokerOptions) -> Effect:
        """Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Simple Choker` Matte effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_simple_choker(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSimpleChokerOptions) else CreateSimpleChokerOptions(*args, **kwargs)
        return MatteEffectsAPI(cls._configuration()).create_simple_choker(CreateSimpleChokerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_tracked_shape_matte(cls, blendMode: Optional[int], invert: Optional[bool], renderEdgeWidth: Optional[bool], renderType: Optional[int], shapeColour: Optional[Color4], opacity: Optional[float]) -> Effect:
        """Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            blendMode: Blend mode (0: Add, 1: Subtract, 2: Intersect, 3: Difference).
            invert: Invert.
            renderEdgeWidth: Render edge width.
            renderType: Render type (0: Shape cutout, 1: Color composite, 2: Color shape cutout).
            shapeColour: Shape colour.
            opacity: Opacity [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_tracked_shape_matte(cls, options: CreateTrackedShapeMatteOptions) -> Effect:
        """Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Tracked Shape Matte` Matte effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_tracked_shape_matte(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTrackedShapeMatteOptions) else CreateTrackedShapeMatteOptions(*args, **kwargs)
        return MatteEffectsAPI(cls._configuration()).create_tracked_shape_matte(CreateTrackedShapeMatteRequest(**to_kwargs(options)))
