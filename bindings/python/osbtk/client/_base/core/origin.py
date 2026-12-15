from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.origin_api import OriginAPI
from ....models.helper_request import HelperRequest
from ....models.origin_get_origin_vector_request import OriginGetOriginVectorRequest
from ....models.origin_in_screen_bounds_request import OriginInScreenBoundsRequest
from ....models.origin_resolve_anchor3d_request import OriginResolveAnchor3dRequest
from ....models.origin_resolve_anchor_request import OriginResolveAnchorRequest
from ....models.osb_origin import OsbOrigin
from ....models.vector2 import Vector2
from ....models.vector3 import Vector3
from ....client_support import Disposable
from ...options import HelperOptions, OriginGetOriginVectorOptions, OriginInScreenBoundsOptions, OriginResolveAnchor3dOptions, OriginResolveAnchorOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Origin(Disposable, ABC):
    """The osb_client `Origin` abstract base client."""

    def __init__(self, api: OriginAPI) -> None:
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

    def __enter__(self) -> "Origin":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def call(self, name: str) -> Any:
        """Dispatch a raw origin helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The vector or boolean returned by the invoked origin helper
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw origin helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The vector or boolean returned by the invoked origin helper
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """Dispatch a raw origin helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The vector or boolean returned by the invoked origin helper
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw origin helper by name.

        Returns:
            The vector or boolean returned by the invoked origin helper
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def get_origin_vector(self, height: float, origin: OsbOrigin, width: float) -> Vector2:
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
    def get_origin_vector(self, options: OriginGetOriginVectorOptions) -> Vector2:
        """Return an anchor origin's offset vector for an image size.

        Args:
            options: Return an anchor origin's offset vector for an image size.

        Returns:
            The anchor offset vector for the origin
        """
        ...

    def get_origin_vector(self, *args: object, **kwargs: object) -> Vector2:
        """Return an anchor origin's offset vector for an image size.

        Returns:
            The anchor offset vector for the origin
        """
        options = args[0] if args and isinstance(args[0], OriginGetOriginVectorOptions) else OriginGetOriginVectorOptions(*args, **kwargs)
        return self._api.get_origin_vector(OriginGetOriginVectorRequest(**to_kwargs(options))).value

    @overload
    def in_screen_bounds(self, origin: Vector2, position: Vector2, rotation: float, size: Vector2) -> bool:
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
    def in_screen_bounds(self, options: OriginInScreenBoundsOptions) -> bool:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            options: Check whether a rotated sprite's bounds intersect the screen.

        Returns:
            Whether the sampled sprite bounds intersect the screen
        """
        ...

    def in_screen_bounds(self, *args: object, **kwargs: object) -> bool:
        """Check whether a rotated sprite's bounds intersect the screen.

        Returns:
            Whether the sampled sprite bounds intersect the screen
        """
        options = args[0] if args and isinstance(args[0], OriginInScreenBoundsOptions) else OriginInScreenBoundsOptions(*args, **kwargs)
        return self._api.in_screen_bounds(OriginInScreenBoundsRequest(**to_kwargs(options))).value

    @overload
    def resolve_anchor(self, anchor: Vector2, height: float, origin: OsbOrigin, width: float) -> Vector2:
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
    def resolve_anchor(self, options: OriginResolveAnchorOptions) -> Vector2:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            options: Resolve a 2D anchor point relative to an image size and origin.

        Returns:
            The resolved 2D anchor point
        """
        ...

    def resolve_anchor(self, *args: object, **kwargs: object) -> Vector2:
        """Resolve a 2D anchor point relative to an image size and origin.

        Returns:
            The resolved 2D anchor point
        """
        options = args[0] if args and isinstance(args[0], OriginResolveAnchorOptions) else OriginResolveAnchorOptions(*args, **kwargs)
        return self._api.resolve_anchor(OriginResolveAnchorRequest(**to_kwargs(options))).value

    @overload
    def resolve_anchor3d(self, anchor: Vector3, height: float, origin: OsbOrigin, width: float) -> Vector3:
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
    def resolve_anchor3d(self, options: OriginResolveAnchor3dOptions) -> Vector3:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            options: Resolve a 3D anchor point relative to an image size and origin.

        Returns:
            The resolved 3D anchor point
        """
        ...

    def resolve_anchor3d(self, *args: object, **kwargs: object) -> Vector3:
        """Resolve a 3D anchor point relative to an image size and origin.

        Returns:
            The resolved 3D anchor point
        """
        options = args[0] if args and isinstance(args[0], OriginResolveAnchor3dOptions) else OriginResolveAnchor3dOptions(*args, **kwargs)
        return self._api.resolve_anchor3d(OriginResolveAnchor3dRequest(**to_kwargs(options))).value
