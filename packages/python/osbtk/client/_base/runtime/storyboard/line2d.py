from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.line2d_api import Line2dAPI
from osbtk.client._base.runtime.storyboard.sprite2d import Sprite2d as Sprite2dBase
from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.keyframe.channel2d import Channel2d
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.effects.effect import Effect
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.api.storyboard.line2d_configure_request import Line2dConfigureRequest
from osbtk.models.storyboard.line2d_info import Line2dInfo
from osbtk.models.storyboard.line2d_state import Line2dState
from osbtk.models.storyboard.node2d import Node2d
from osbtk.models.storyboard.object2d import Object2d
from osbtk.models.api.storyboard.object2d_request import Object2dRequest
from osbtk.models.api.storyboard.object2d_state_request import Object2dStateRequest
from osbtk.models.api.storyboard.object2d_time_request import Object2dTimeRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.core.vector2 import Vector2
from osbtk.api_client import ApiClient
from osbtk.client.options import Line2dConfigureOptions, Object2dStateOptions, Object2dTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Line2d(Sprite2dBase, ABC):
    """The osb_client `Line2d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Line2dAPI) -> None:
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

    def __enter__(self) -> "Line2d":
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

    def configure(self, options: Line2dConfigureOptions) -> Line2dInfo:
        """Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

        Returns:
            Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
        """
        return Line2dAPI(self._configuration).configure(Line2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def end_at(self, time: float) -> Vector2:
        """Sample the 2d line's end point at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d line's end point at a time.
        """
        ...

    @overload
    def end_at(self, options: Object2dTimeOptions) -> Vector2:
        """Sample the 2d line's end point at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2d line's end point at a time.
        """
        ...

    def end_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2d line's end point at a time.

        Returns:
            Sample the 2d line's end point at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Line2dAPI(self._configuration).end_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    def info(self) -> Line2dInfo:
        """Return the 2d line's identity, sprite, endpoint and thickness information.

        Returns:
            Return the 2d line's identity, sprite, endpoint and thickness information.
        """
        return Line2dAPI(self._configuration).info(Object2dRequest(object=self._bind_value(Object2d, self._value)))

    @overload
    def start_at(self, time: float) -> Vector2:
        """Sample the 2d line's start point at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d line's start point at a time.
        """
        ...

    @overload
    def start_at(self, options: Object2dTimeOptions) -> Vector2:
        """Sample the 2d line's start point at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2d line's start point at a time.
        """
        ...

    def start_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2d line's start point at a time.

        Returns:
            Sample the 2d line's start point at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Line2dAPI(self._configuration).start_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def state_at(self, time: float) -> Line2dState:
        """Sample the 2d line's full sprite and line state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d line's full sprite and line state at a time.
        """
        ...

    @overload
    def state_at(self, options: Object2dStateOptions) -> Line2dState:
        """Sample the 2d line's full sprite and line state at a time.

        Args:
            options: A request to sample a 2D node.

        Returns:
            Sample the 2d line's full sprite and line state at a time.
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Line2dState:
        """Sample the 2d line's full sprite and line state at a time.

        Returns:
            Sample the 2d line's full sprite and line state at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dStateOptions) else Object2dStateOptions(*args, **kwargs)
        return Line2dAPI(self._configuration).state_at(Object2dStateRequest(**to_kwargs(options), node=self._bind_value(Node2d, self._value)))

    @overload
    def thickness_at(self, time: float) -> float:
        """Sample the 2d line's thickness at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d line's thickness at a time.
        """
        ...

    @overload
    def thickness_at(self, options: Object2dTimeOptions) -> float:
        """Sample the 2d line's thickness at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2d line's thickness at a time.
        """
        ...

    def thickness_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2d line's thickness at a time.

        Returns:
            Sample the 2d line's thickness at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Line2dAPI(self._configuration).thickness_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value
