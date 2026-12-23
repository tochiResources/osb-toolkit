from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.animation3d_api import Animation3dAPI
from osbtk.client._base.runtime.storyboard.sprite3d import Sprite3d as Sprite3dBase
from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.api.storyboard.animation3d_configure_request import Animation3dConfigureRequest
from osbtk.models.storyboard.animation3d_info import Animation3dInfo
from osbtk.models.storyboard.animation3d_state import Animation3dState
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.effects.effect import Effect
from osbtk.models.api.core.int_result import IntResult
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.storyboard.object3d import Object3d
from osbtk.models.api.storyboard.object3d_request import Object3dRequest
from osbtk.models.api.storyboard.object3d_state_request import Object3dStateRequest
from osbtk.models.api.storyboard.object3d_time_request import Object3dTimeRequest
from osbtk.models.api.core.optional_string_result import OptionalStringResult
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.storyboard.sorter_type import SorterType
from osbtk.models.core.vector3 import Vector3
from osbtk.api_client import ApiClient
from osbtk.client.options import Animation3dConfigureOptions, Object3dStateOptions, Object3dTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Animation3d(Sprite3dBase, ABC):
    """The osb_client `Animation3d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Animation3dAPI) -> None:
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

    def __enter__(self) -> "Animation3d":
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

    @overload
    def animation_frame_at(self, time: float) -> IntResult:
        """Return the 3d animation's active frame index at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return the 3d animation's active frame index at a time.
        """
        ...

    @overload
    def animation_frame_at(self, options: Object3dTimeOptions) -> IntResult:
        """Return the 3d animation's active frame index at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Return the 3d animation's active frame index at a time.
        """
        ...

    def animation_frame_at(self, *args: object, **kwargs: object) -> IntResult:
        """Return the 3d animation's active frame index at a time.

        Returns:
            Return the 3d animation's active frame index at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Animation3dAPI(self._configuration).animation_frame_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def animation_frame_texture_path_at(self, time: float) -> OptionalStringResult:
        """Return the 3d animation's active frame texture path at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return the 3d animation's active frame texture path at a time.
        """
        ...

    @overload
    def animation_frame_texture_path_at(self, options: Object3dTimeOptions) -> OptionalStringResult:
        """Return the 3d animation's active frame texture path at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Return the 3d animation's active frame texture path at a time.
        """
        ...

    def animation_frame_texture_path_at(self, *args: object, **kwargs: object) -> OptionalStringResult:
        """Return the 3d animation's active frame texture path at a time.

        Returns:
            Return the 3d animation's active frame texture path at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Animation3dAPI(self._configuration).animation_frame_texture_path_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    def configure(self, options: Animation3dConfigureOptions) -> Animation3dInfo:
        """Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

        Returns:
            Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
        """
        return Animation3dAPI(self._configuration).configure(Animation3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    def end_time(self) -> float:
        """Return the effective end time of the 3d animation sprite.

        Returns:
            Return the effective end time of the 3d animation sprite.
        """
        return Animation3dAPI(self._configuration).end_time(Object3dRequest(object=self._bind_value(Object3d, self._value))).value

    @overload
    def frame_at(self, time: float) -> IntResult:
        """Return the 3d animation frame active at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return the 3d animation frame active at a time.
        """
        ...

    @overload
    def frame_at(self, options: Object3dTimeOptions) -> IntResult:
        """Return the 3d animation frame active at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Return the 3d animation frame active at a time.
        """
        ...

    def frame_at(self, *args: object, **kwargs: object) -> IntResult:
        """Return the 3d animation frame active at a time.

        Returns:
            Return the 3d animation frame active at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Animation3dAPI(self._configuration).frame_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    def info(self) -> Animation3dInfo:
        """Return the 3d animation sprite's identity, animation and frame information.

        Returns:
            Return the 3d animation sprite's identity, animation and frame information.
        """
        return Animation3dAPI(self._configuration).info(Object3dRequest(object=self._bind_value(Object3d, self._value)))

    def loop_duration(self) -> float:
        """Return one 3d animation loop duration in milliseconds.

        Returns:
            Return one 3d animation loop duration in milliseconds.
        """
        return Animation3dAPI(self._configuration).loop_duration(Object3dRequest(object=self._bind_value(Object3d, self._value))).value

    @overload
    def state_at(self, time: float) -> Animation3dState:
        """Sample the 3d animation sprite's state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d animation sprite's state at a time.
        """
        ...

    @overload
    def state_at(self, options: Object3dStateOptions) -> Animation3dState:
        """Sample the 3d animation sprite's state at a time.

        Args:
            options: A request to sample a 3D node.

        Returns:
            Sample the 3d animation sprite's state at a time.
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Animation3dState:
        """Sample the 3d animation sprite's state at a time.

        Returns:
            Sample the 3d animation sprite's state at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dStateOptions) else Object3dStateOptions(*args, **kwargs)
        return Animation3dAPI(self._configuration).state_at(Object3dStateRequest(**to_kwargs(options), node=self._bind_value(Node3d, self._value)))
