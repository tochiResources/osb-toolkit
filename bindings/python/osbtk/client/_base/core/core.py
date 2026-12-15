from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.core_api import CoreAPI
from ....models.apply_easing_request import ApplyEasingRequest
from ....models.cubic_bezier_easing import CubicBezierEasing
from ....models.easing import Easing
from ....models.easing_value_request import EasingValueRequest
from ....models.get_origin_vector_request import GetOriginVectorRequest
from ....models.in_screen_bounds_request import InScreenBoundsRequest
from ....models.math_request import MathRequest
from ....models.math_result import MathResult
from ....models.osb_origin import OsbOrigin
from ....models.vector2 import Vector2
from ....client_support import Disposable
from ...options import ApplyEasingOptions, EasingValueOptions, GetOriginVectorOptions, InScreenBoundsOptions, MathOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Core(Disposable, ABC):
    """The osb_client `Core` abstract base client."""

    def __init__(self, api: CoreAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api
        self._client_closed = False
        self._client_lease = None

    def close(self) -> None:
        """Releases this client's native bridge, if it owns one."""
        if self._client_closed:
            return
        self._client_closed = True
        lease = getattr(self, "_client_lease", None)
        if lease is not None:
            lease.close()

    def dispose(self) -> None:
        """Disposes this client. Alias for :meth:`close`."""
        self.close()

    @property
    def closed(self) -> bool:
        """Whether this client has been closed."""
        return self._client_closed

    def __enter__(self) -> "Core":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def apply_easing(self, easing: Easing, t: float) -> float:
        """Evaluate a named easing function at a normalized time in 0..1.

        Args:
            easing: The easing function.
            t: The normalized time in `0.0..=1.0`.

        Returns:
            The eased value at `t`
        """
        ...

    @overload
    def apply_easing(self, options: ApplyEasingOptions) -> float:
        """Evaluate a named easing function at a normalized time in 0..1.

        Args:
            options: An easing evaluation request.

        Returns:
            The eased value at `t`
        """
        ...

    def apply_easing(self, *args: object, **kwargs: object) -> float:
        """Evaluate a named easing function at a normalized time in 0..1.

        Returns:
            The eased value at `t`
        """
        options = args[0] if args and isinstance(args[0], ApplyEasingOptions) else ApplyEasingOptions(*args, **kwargs)
        return self._api.apply_easing(ApplyEasingRequest(**to_kwargs(options))).value

    @overload
    def easing_value(self, t: float) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Args:
            t: The normalized time in `0.0..=1.0`.

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        ...

    @overload
    def easing_value(self, t: float, easing: Optional[Easing]) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Args:
            t: The normalized time in `0.0..=1.0`.
            easing: A named easing (used when `cubicBezier` is absent).

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        ...

    @overload
    def easing_value(self, t: float, easing: Optional[Easing], cubicBezier: Optional[CubicBezierEasing]) -> float:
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
    def easing_value(self, options: EasingValueOptions) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Args:
            options: A named-or-custom easing evaluation request.

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        ...

    def easing_value(self, *args: object, **kwargs: object) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        options = args[0] if args and isinstance(args[0], EasingValueOptions) else EasingValueOptions(*args, **kwargs)
        return self._api.easing_value(EasingValueRequest(**to_kwargs(options))).value

    @overload
    def get_origin_vector(self, origin: OsbOrigin, width: float, height: float) -> Vector2:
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
    def get_origin_vector(self, options: GetOriginVectorOptions) -> Vector2:
        """Return the anchor offset vector for an osu! origin at the given image size.

        Args:
            options: The anchor offset for an origin.

        Returns:
            The anchor offset for the origin
        """
        ...

    def get_origin_vector(self, *args: object, **kwargs: object) -> Vector2:
        """Return the anchor offset vector for an osu! origin at the given image size.

        Returns:
            The anchor offset for the origin
        """
        options = args[0] if args and isinstance(args[0], GetOriginVectorOptions) else GetOriginVectorOptions(*args, **kwargs)
        return self._api.get_origin_vector(GetOriginVectorRequest(**to_kwargs(options)))

    @overload
    def in_screen_bounds(self, position: Vector2, size: Vector2, rotation: float, origin: Vector2) -> bool:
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
    def in_screen_bounds(self, options: InScreenBoundsOptions) -> bool:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            options: Whether a rotated sprite's bounding box intersects the widescreen storyboard area.

        Returns:
            Whether the sprite's bounds intersect the screen
        """
        ...

    def in_screen_bounds(self, *args: object, **kwargs: object) -> bool:
        """Check whether a rotated sprite's bounds intersect the screen.

        Returns:
            Whether the sprite's bounds intersect the screen
        """
        options = args[0] if args and isinstance(args[0], InScreenBoundsOptions) else InScreenBoundsOptions(*args, **kwargs)
        return self._api.in_screen_bounds(InScreenBoundsRequest(**to_kwargs(options))).value

    @overload
    def math(self, name: str) -> MathResult:
        """Evaluate a scalar or vector math operation through the stateless math surface.

        Args:
            name: The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.

        Returns:
            The stateless math result
        """
        ...

    @overload
    def math(self, name: str, args: Optional[List[Any]]) -> MathResult:
        """Evaluate a scalar or vector math operation through the stateless math surface.

        Args:
            name: The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
            args: The positional arguments (numbers, vectors, matrices, quaternions, ...).

        Returns:
            The stateless math result
        """
        ...

    @overload
    def math(self, options: MathOptions) -> MathResult:
        """Evaluate a scalar or vector math operation through the stateless math surface.

        Args:
            options: A stateless math operation: a function name plus its positional arguments.

        Returns:
            The stateless math result
        """
        ...

    def math(self, *args: object, **kwargs: object) -> MathResult:
        """Evaluate a scalar or vector math operation through the stateless math surface.

        Returns:
            The stateless math result
        """
        options = args[0] if args and isinstance(args[0], MathOptions) else MathOptions(*args, **kwargs)
        return self._api.math(MathRequest(**to_kwargs(options)))

    def version(self) -> str:
        """Return the native osbTK engine version string.

        Returns:
            The runtime version
        """
        return self._api.version().version
