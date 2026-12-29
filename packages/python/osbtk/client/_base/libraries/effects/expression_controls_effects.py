from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.expression_controls_effects_api import ExpressionControlsEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create3_d_point_control_request import Create3DPointControlRequest
from osbtk.models.api.effects.create_angle_control_request import CreateAngleControlRequest
from osbtk.models.api.effects.create_checkbox_control_request import CreateCheckboxControlRequest
from osbtk.models.api.effects.create_color_control_request import CreateColorControlRequest
from osbtk.models.api.effects.create_dropdown_menu_control_request import CreateDropdownMenuControlRequest
from osbtk.models.api.effects.create_layer_control_request import CreateLayerControlRequest
from osbtk.models.api.effects.create_point_control_request import CreatePointControlRequest
from osbtk.models.api.effects.create_slider_control_request import CreateSliderControlRequest
from osbtk.models.api.effects.create_stereo3_d_controls_request import CreateStereo3DControlsRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.models.core.vector3 import Vector3
from osbtk.client.options import Create3DPointControlOptions, CreateAngleControlOptions, CreateCheckboxControlOptions, CreateColorControlOptions, CreateDropdownMenuControlOptions, CreateLayerControlOptions, CreatePointControlOptions, CreateSliderControlOptions, CreateStereo3DControlsOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class ExpressionControlsEffects(ABC):
    """The stateless osb_client `ExpressionControlsEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `ExpressionControlsEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ExpressionControlsEffectsAPI:
        """Returns the generated `ExpressionControlsEffects` API bound to the stateless native bridge."""
        return ExpressionControlsEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create3_d_point_control(cls, point: Optional[Vector3]) -> Effect:
        """Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            point: 3D Point.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create3_d_point_control(cls, options: Create3DPointControlOptions) -> Effect:
        """Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `3D Point Control` Expression Controls effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create3_d_point_control(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], Create3DPointControlOptions) else Create3DPointControlOptions(*args, **kwargs)
        return ExpressionControlsEffectsAPI(cls._configuration()).create3_d_point_control(Create3DPointControlRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_angle_control(cls, angle: Optional[float]) -> Effect:
        """Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            angle: Angle.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_angle_control(cls, options: CreateAngleControlOptions) -> Effect:
        """Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Angle Control` Expression Controls effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_angle_control(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateAngleControlOptions) else CreateAngleControlOptions(*args, **kwargs)
        return ExpressionControlsEffectsAPI(cls._configuration()).create_angle_control(CreateAngleControlRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_checkbox_control(cls, checkbox: Optional[bool]) -> Effect:
        """Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            checkbox: Checkbox.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_checkbox_control(cls, options: CreateCheckboxControlOptions) -> Effect:
        """Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Checkbox Control` Expression Controls effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_checkbox_control(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCheckboxControlOptions) else CreateCheckboxControlOptions(*args, **kwargs)
        return ExpressionControlsEffectsAPI(cls._configuration()).create_checkbox_control(CreateCheckboxControlRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_control(cls, color: Optional[Color4]) -> Effect:
        """Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            color: Color.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_control(cls, options: CreateColorControlOptions) -> Effect:
        """Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Control` Expression Controls effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_control(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorControlOptions) else CreateColorControlOptions(*args, **kwargs)
        return ExpressionControlsEffectsAPI(cls._configuration()).create_color_control(CreateColorControlRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_dropdown_menu_control(cls, menu: Optional[int]) -> Effect:
        """Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            menu: Menu (0: Item 1, 1: Item 2, 2: Item 3).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_dropdown_menu_control(cls, options: CreateDropdownMenuControlOptions) -> Effect:
        """Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Dropdown Menu Control` Expression Controls effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_dropdown_menu_control(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDropdownMenuControlOptions) else CreateDropdownMenuControlOptions(*args, **kwargs)
        return ExpressionControlsEffectsAPI(cls._configuration()).create_dropdown_menu_control(CreateDropdownMenuControlRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_layer_control(cls, layer: Optional[int]) -> Effect:
        """Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            layer: Layer.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_layer_control(cls, options: CreateLayerControlOptions) -> Effect:
        """Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Layer Control` Expression Controls effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_layer_control(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLayerControlOptions) else CreateLayerControlOptions(*args, **kwargs)
        return ExpressionControlsEffectsAPI(cls._configuration()).create_layer_control(CreateLayerControlRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_point_control(cls, point: Optional[Vector2]) -> Effect:
        """Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            point: Point.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_point_control(cls, options: CreatePointControlOptions) -> Effect:
        """Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Point Control` Expression Controls effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_point_control(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePointControlOptions) else CreatePointControlOptions(*args, **kwargs)
        return ExpressionControlsEffectsAPI(cls._configuration()).create_point_control(CreatePointControlRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_slider_control(cls, slider: Optional[float]) -> Effect:
        """Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            slider: Slider [range -1000000..1000000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_slider_control(cls, options: CreateSliderControlOptions) -> Effect:
        """Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Slider Control` Expression Controls effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_slider_control(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSliderControlOptions) else CreateSliderControlOptions(*args, **kwargs)
        return ExpressionControlsEffectsAPI(cls._configuration()).create_slider_control(CreateSliderControlRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_stereo3_d_controls(cls, configuration: Optional[int], sceneDepth: Optional[float], convergence: Optional[bool], convergenceOf: Optional[int], zOffset: Optional[float]) -> Effect:
        """Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            configuration: Configuration (0: Stereo Pair (Left & Right), 1: Center & Right, 2: Center & Left).
            sceneDepth: Stereo Scene Depth [range 0..100].
            convergence: Enable Convergence.
            convergenceOf: Convergence Of (0: Camera Point of Interest, 1: Camera Zoom Plane).
            zOffset: Convergence Z Offset [range -100000..100000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_stereo3_d_controls(cls, options: CreateStereo3DControlsOptions) -> Effect:
        """Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Stereo 3D Controls` Expression Controls effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_stereo3_d_controls(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateStereo3DControlsOptions) else CreateStereo3DControlsOptions(*args, **kwargs)
        return ExpressionControlsEffectsAPI(cls._configuration()).create_stereo3_d_controls(CreateStereo3DControlsRequest(**to_kwargs(options)))
