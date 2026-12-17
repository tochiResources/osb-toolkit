from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboarding.origin_api import OriginAPI
from osbtk.models.api.core.helper_request import HelperRequest
from osbtk.models.api.storyboarding.origin_get_origin_vector_request import OriginGetOriginVectorRequest
from osbtk.models.api.storyboarding.origin_in_screen_bounds_request import OriginInScreenBoundsRequest
from osbtk.models.api.storyboarding.origin_resolve_anchor3d_request import OriginResolveAnchor3dRequest
from osbtk.models.api.storyboarding.origin_resolve_anchor_request import OriginResolveAnchorRequest
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.core.vector2 import Vector2
from osbtk.models.core.vector3 import Vector3
from osbtk.client.options import HelperOptions, OriginGetOriginVectorOptions, OriginInScreenBoundsOptions, OriginResolveAnchor3dOptions, OriginResolveAnchorOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Origin(ABC):
    """The stateless osb_client `Origin` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Origin` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> OriginAPI:
        """Returns the generated `Origin` API bound to the stateless native bridge."""
        return OriginAPI(cls._configuration())

    @overload
    @classmethod
    def call(cls, name: str) -> Any:
        """Dispatch a raw origin helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The vector or boolean returned by the invoked origin helper
        """
        ...

    @overload
    @classmethod
    def call(cls, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw origin helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The vector or boolean returned by the invoked origin helper
        """
        ...

    @overload
    @classmethod
    def call(cls, options: HelperOptions) -> Any:
        """Dispatch a raw origin helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The vector or boolean returned by the invoked origin helper
        """
        ...

    @classmethod
    def call(cls, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw origin helper by name.

        Returns:
            The vector or boolean returned by the invoked origin helper
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return OriginAPI(cls._configuration()).call(HelperRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def get_origin_vector(cls, height: float, origin: OsbOrigin, width: float) -> Vector2:
        """Return an anchor origin's offset vector for an image size.

        Args:
            height: The image height.
            origin: The anchor origin.
            width: The image width.

        Returns:
            The anchor offset vector for the origin
        """
        ...

    @overload
    @classmethod
    def get_origin_vector(cls, options: OriginGetOriginVectorOptions) -> Vector2:
        """Return an anchor origin's offset vector for an image size.

        Args:
            options: Return an anchor origin's offset vector for an image size.

        Returns:
            The anchor offset vector for the origin
        """
        ...

    @classmethod
    def get_origin_vector(cls, *args: object, **kwargs: object) -> Vector2:
        """Return an anchor origin's offset vector for an image size.

        Returns:
            The anchor offset vector for the origin
        """
        options = args[0] if args and isinstance(args[0], OriginGetOriginVectorOptions) else OriginGetOriginVectorOptions(*args, **kwargs)
        return OriginAPI(cls._configuration()).get_origin_vector(OriginGetOriginVectorRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def in_screen_bounds(cls, origin: Vector2, position: Vector2, rotation: float, size: Vector2) -> bool:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            origin: The resolved origin offset.
            position: The sprite centre.
            rotation: The rotation in radians.
            size: The sprite size.

        Returns:
            Whether the sampled sprite bounds intersect the screen
        """
        ...

    @overload
    @classmethod
    def in_screen_bounds(cls, options: OriginInScreenBoundsOptions) -> bool:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            options: Check whether a rotated sprite's bounds intersect the screen.

        Returns:
            Whether the sampled sprite bounds intersect the screen
        """
        ...

    @classmethod
    def in_screen_bounds(cls, *args: object, **kwargs: object) -> bool:
        """Check whether a rotated sprite's bounds intersect the screen.

        Returns:
            Whether the sampled sprite bounds intersect the screen
        """
        options = args[0] if args and isinstance(args[0], OriginInScreenBoundsOptions) else OriginInScreenBoundsOptions(*args, **kwargs)
        return OriginAPI(cls._configuration()).in_screen_bounds(OriginInScreenBoundsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def resolve_anchor(cls, anchor: Vector2, height: float, origin: OsbOrigin, width: float) -> Vector2:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            anchor: The anchor offset in texture pixels.
            height: The image height.
            origin: The anchor origin.
            width: The image width.

        Returns:
            The resolved 2D anchor point
        """
        ...

    @overload
    @classmethod
    def resolve_anchor(cls, options: OriginResolveAnchorOptions) -> Vector2:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            options: Resolve a 2D anchor point relative to an image size and origin.

        Returns:
            The resolved 2D anchor point
        """
        ...

    @classmethod
    def resolve_anchor(cls, *args: object, **kwargs: object) -> Vector2:
        """Resolve a 2D anchor point relative to an image size and origin.

        Returns:
            The resolved 2D anchor point
        """
        options = args[0] if args and isinstance(args[0], OriginResolveAnchorOptions) else OriginResolveAnchorOptions(*args, **kwargs)
        return OriginAPI(cls._configuration()).resolve_anchor(OriginResolveAnchorRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def resolve_anchor3d(cls, anchor: Vector3, height: float, origin: OsbOrigin, width: float) -> Vector3:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            anchor: The anchor offset in texture pixels.
            height: The image height.
            origin: The anchor origin.
            width: The image width.

        Returns:
            The resolved 3D anchor point
        """
        ...

    @overload
    @classmethod
    def resolve_anchor3d(cls, options: OriginResolveAnchor3dOptions) -> Vector3:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            options: Resolve a 3D anchor point relative to an image size and origin.

        Returns:
            The resolved 3D anchor point
        """
        ...

    @classmethod
    def resolve_anchor3d(cls, *args: object, **kwargs: object) -> Vector3:
        """Resolve a 3D anchor point relative to an image size and origin.

        Returns:
            The resolved 3D anchor point
        """
        options = args[0] if args and isinstance(args[0], OriginResolveAnchor3dOptions) else OriginResolveAnchor3dOptions(*args, **kwargs)
        return OriginAPI(cls._configuration()).resolve_anchor3d(OriginResolveAnchor3dRequest(**to_kwargs(options))).value
