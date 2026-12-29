from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.line3d_api import Line3dAPI
from osbtk.client._base.runtime.storyboard.sprite3d import Sprite3d as Sprite3dBase
from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.effects.effect import Effect
from osbtk.models.keyframe.keyframe1 import Keyframe1
from osbtk.models.keyframe.keyframe3 import Keyframe3
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.api.storyboard.line3d_configure_request import Line3dConfigureRequest
from osbtk.models.storyboard.line3d_info import Line3dInfo
from osbtk.models.storyboard.line3d_state import Line3dState
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.storyboard.object3d import Object3d
from osbtk.models.api.storyboard.object3d_request import Object3dRequest
from osbtk.models.api.storyboard.object3d_state_request import Object3dStateRequest
from osbtk.models.api.storyboard.object3d_time_request import Object3dTimeRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.storyboard.sorter_type import SorterType
from osbtk.models.core.vector3 import Vector3
from osbtk.api_client import ApiClient
from osbtk.client.options import Line3dConfigureOptions, Object3dStateOptions, Object3dTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Line3d(Sprite3dBase, ABC):
    """The osb_client `Line3d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Line3dAPI) -> None:
        """Binds this client to its generated API client and runtime value."""
        super().__init__(configuration, value, api)
        self._configuration = configuration
        self._value = value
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

    def __enter__(self) -> "Line3d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        raise RuntimeError(f"Unsupported runtime value client: {tag}")

    def configure(self, options: Line3dConfigureOptions) -> Line3dInfo:
        """Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

        Returns:
            Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
        """
        return Line3dAPI(self._configuration).configure(Line3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def end_at(self, time: float) -> Vector3:
        """Sample the 3d line's end point at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d line's end point at a time.
        """
        ...

    @overload
    def end_at(self, options: Object3dTimeOptions) -> Vector3:
        """Sample the 3d line's end point at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d line's end point at a time.
        """
        ...

    def end_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d line's end point at a time.

        Returns:
            Sample the 3d line's end point at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Line3dAPI(self._configuration).end_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    def info(self) -> Line3dInfo:
        """Return the 3d line's identity, sprite, endpoint and thickness information.

        Returns:
            Return the 3d line's identity, sprite, endpoint and thickness information.
        """
        return Line3dAPI(self._configuration).info(Object3dRequest(object=self._bind_value(Object3d, self._value)))

    @overload
    def start_at(self, time: float) -> Vector3:
        """Sample the 3d line's start point at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d line's start point at a time.
        """
        ...

    @overload
    def start_at(self, options: Object3dTimeOptions) -> Vector3:
        """Sample the 3d line's start point at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d line's start point at a time.
        """
        ...

    def start_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d line's start point at a time.

        Returns:
            Sample the 3d line's start point at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Line3dAPI(self._configuration).start_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def state_at(self, time: float) -> Line3dState:
        """Sample the 3d line's full sprite and line state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d line's full sprite and line state at a time.
        """
        ...

    @overload
    def state_at(self, options: Object3dStateOptions) -> Line3dState:
        """Sample the 3d line's full sprite and line state at a time.

        Args:
            options: A request to sample a 3D node.

        Returns:
            Sample the 3d line's full sprite and line state at a time.
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Line3dState:
        """Sample the 3d line's full sprite and line state at a time.

        Returns:
            Sample the 3d line's full sprite and line state at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dStateOptions) else Object3dStateOptions(*args, **kwargs)
        return Line3dAPI(self._configuration).state_at(Object3dStateRequest(**to_kwargs(options), node=self._bind_value(Node3d, self._value)))

    @overload
    def thickness_at(self, time: float) -> float:
        """Sample the 3d line's thickness at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d line's thickness at a time.
        """
        ...

    @overload
    def thickness_at(self, options: Object3dTimeOptions) -> float:
        """Sample the 3d line's thickness at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d line's thickness at a time.
        """
        ...

    def thickness_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d line's thickness at a time.

        Returns:
            Sample the 3d line's thickness at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Line3dAPI(self._configuration).thickness_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value
