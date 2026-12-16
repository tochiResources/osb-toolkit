from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.core_api import CoreAPI
from osbtk.models.api.easing.apply_easing_request import ApplyEasingRequest
from osbtk.models.easing.cubic_bezier_easing import CubicBezierEasing
from osbtk.models.easing.easing import Easing
from osbtk.models.api.easing.easing_value_request import EasingValueRequest
from osbtk.models.api.core.get_origin_vector_request import GetOriginVectorRequest
from osbtk.models.api.core.in_screen_bounds_request import InScreenBoundsRequest
from osbtk.models.api.core.math_request import MathRequest
from osbtk.models.api.core.math_result import MathResult
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import ApplyEasingOptions, EasingValueOptions, GetOriginVectorOptions, InScreenBoundsOptions, MathOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Core(ABC):
    """The stateless osb_client `Core` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Core` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> CoreAPI:
        """Returns the generated `Core` API bound to the stateless native bridge."""
        return CoreAPI(cls._configuration())

    @overload
    @classmethod
    def apply_easing(cls, easing: Easing, t: float) -> float:
        """Evaluate a named easing function at a normalized time in 0..1.

        Args:
            easing: The easing function.
            t: The normalized time in `0.0..=1.0`.

        Returns:
            The eased value at `t`
        """
        ...

    @overload
    @classmethod
    def apply_easing(cls, options: ApplyEasingOptions) -> float:
        """Evaluate a named easing function at a normalized time in 0..1.

        Args:
            options: An easing evaluation request.

        Returns:
            The eased value at `t`
        """
        ...

    @classmethod
    def apply_easing(cls, *args: object, **kwargs: object) -> float:
        """Evaluate a named easing function at a normalized time in 0..1.

        Returns:
            The eased value at `t`
        """
        options = args[0] if args and isinstance(args[0], ApplyEasingOptions) else ApplyEasingOptions(*args, **kwargs)
        return CoreAPI(cls._configuration()).apply_easing(ApplyEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def easing_value(cls, t: float) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Args:
            t: The normalized time in `0.0..=1.0`.

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        ...

    @overload
    @classmethod
    def easing_value(cls, t: float, easing: Optional[Easing]) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Args:
            t: The normalized time in `0.0..=1.0`.
            easing: A named easing (used when `cubicBezier` is absent).

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        ...

    @overload
    @classmethod
    def easing_value(cls, t: float, easing: Optional[Easing], cubicBezier: Optional[CubicBezierEasing]) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Args:
            t: The normalized time in `0.0..=1.0`.
            easing: A named easing (used when `cubicBezier` is absent).
            cubicBezier: A CSS-style cubic-bezier easing.

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        ...

    @overload
    @classmethod
    def easing_value(cls, options: EasingValueOptions) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Args:
            options: A named-or-custom easing evaluation request.

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        ...

    @classmethod
    def easing_value(cls, *args: object, **kwargs: object) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        options = args[0] if args and isinstance(args[0], EasingValueOptions) else EasingValueOptions(*args, **kwargs)
        return CoreAPI(cls._configuration()).easing_value(EasingValueRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def get_origin_vector(cls, origin: OsbOrigin, width: float, height: float) -> Vector2:
        """Return the anchor offset vector for an osu! origin at the given image size.

        Args:
            origin: The sprite anchor origin.
            width: The sprite width.
            height: The sprite height.

        Returns:
            The anchor offset for the origin
        """
        ...

    @overload
    @classmethod
    def get_origin_vector(cls, options: GetOriginVectorOptions) -> Vector2:
        """Return the anchor offset vector for an osu! origin at the given image size.

        Args:
            options: The anchor offset for an origin.

        Returns:
            The anchor offset for the origin
        """
        ...

    @classmethod
    def get_origin_vector(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the anchor offset vector for an osu! origin at the given image size.

        Returns:
            The anchor offset for the origin
        """
        options = args[0] if args and isinstance(args[0], GetOriginVectorOptions) else GetOriginVectorOptions(*args, **kwargs)
        return CoreAPI(cls._configuration()).get_origin_vector(GetOriginVectorRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def in_screen_bounds(cls, position: Vector2, size: Vector2, rotation: float, origin: Vector2) -> bool:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            position: The sprite centre position.
            size: The sprite size.
            rotation: The rotation in radians.
            origin: The anchor offset (from `GetOriginVector`).

        Returns:
            Whether the sprite's bounds intersect the screen
        """
        ...

    @overload
    @classmethod
    def in_screen_bounds(cls, options: InScreenBoundsOptions) -> bool:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            options: Whether a rotated sprite's bounding box intersects the widescreen storyboard area.

        Returns:
            Whether the sprite's bounds intersect the screen
        """
        ...

    @classmethod
    def in_screen_bounds(cls, *args: object, **kwargs: object) -> bool:
        """Check whether a rotated sprite's bounds intersect the screen.

        Returns:
            Whether the sprite's bounds intersect the screen
        """
        options = args[0] if args and isinstance(args[0], InScreenBoundsOptions) else InScreenBoundsOptions(*args, **kwargs)
        return CoreAPI(cls._configuration()).in_screen_bounds(InScreenBoundsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def math(cls, name: str) -> MathResult:
        """Evaluate a scalar or vector math operation through the stateless math surface.

        Args:
            name: The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.

        Returns:
            The stateless math result
        """
        ...

    @overload
    @classmethod
    def math(cls, name: str, args: Optional[List[Any]]) -> MathResult:
        """Evaluate a scalar or vector math operation through the stateless math surface.

        Args:
            name: The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
            args: The positional arguments (numbers, vectors, matrices, quaternions, ...).

        Returns:
            The stateless math result
        """
        ...

    @overload
    @classmethod
    def math(cls, options: MathOptions) -> MathResult:
        """Evaluate a scalar or vector math operation through the stateless math surface.

        Args:
            options: A stateless math operation: a function name plus its positional arguments.

        Returns:
            The stateless math result
        """
        ...

    @classmethod
    def math(cls, *args: object, **kwargs: object) -> MathResult:
        """Evaluate a scalar or vector math operation through the stateless math surface.

        Returns:
            The stateless math result
        """
        options = args[0] if args and isinstance(args[0], MathOptions) else MathOptions(*args, **kwargs)
        return CoreAPI(cls._configuration()).math(MathRequest(**to_kwargs(options)))

    @classmethod
    def version(cls) -> str:
        """Return the native osbTK engine version string.

        Returns:
            The runtime version
        """
        return CoreAPI(cls._configuration()).version().version
