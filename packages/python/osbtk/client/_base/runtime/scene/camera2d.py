from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.camera2d_api import Camera2dAPI
from osbtk.client._base.runtime.storyboard.node2d import Node2d as Node2dBase
from osbtk.models.scene.camera2d import Camera2d as Camera2dModel
from osbtk.models.api.scene.camera2d_distance_request import Camera2dDistanceRequest
from osbtk.models.scene.camera2d_info import Camera2dInfo
from osbtk.models.api.scene.camera2d_request import Camera2dRequest
from osbtk.models.scene.camera2d_state import Camera2dState
from osbtk.models.api.scene.camera2d_state_request import Camera2dStateRequest
from osbtk.models.api.scene.camera2d_time_request import Camera2dTimeRequest
from osbtk.models.keyframe.channel2d import Channel2d
from osbtk.models.color.color4 import Color4
from osbtk.models.api.media.lod_sample_result import LodSampleResult
from osbtk.models.storyboard.mesh_face import MeshFace
from osbtk.models.storyboard.object2d import Object2d
from osbtk.models.api.storyboard.object2d_configure_request import Object2dConfigureRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.core.vector2 import Vector2
from osbtk.models.api.scene.world_dof_result import WorldDofResult
from osbtk.api_client import ApiClient
from osbtk.client.options import Camera2dDistanceOptions, Camera2dStateOptions, Camera2dTimeOptions, Object2dConfigureOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Camera2d(Node2dBase, ABC):
    """The osb_client `Camera2d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Camera2dAPI) -> None:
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

    def __enter__(self) -> "Camera2d":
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
    def state_at(self, time: float) -> Camera2dState:
        """Sample a 2D camera's position, zoom and rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            The sampled 2D camera
        """
        ...

    @overload
    def state_at(self, options: Camera2dStateOptions) -> Camera2dState:
        """Sample a 2D camera's position, zoom and rotation at a time.

        Args:
            options: A request to sample a 2D camera.

        Returns:
            The sampled 2D camera
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Camera2dState:
        """Sample a 2D camera's position, zoom and rotation at a time.

        Returns:
            The sampled 2D camera
        """
        options = args[0] if args and isinstance(args[0], Camera2dStateOptions) else Camera2dStateOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).state_at(Camera2dStateRequest(**to_kwargs(options), camera=self._bind_value(Camera2dModel, self._value)))

    @overload
    def anchor_at(self, time: float) -> Vector2:
        """Sample the 2d camera's anchor at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d camera's anchor at a time.
        """
        ...

    @overload
    def anchor_at(self, options: Camera2dTimeOptions) -> Vector2:
        """Sample the 2d camera's anchor at a time.

        Args:
            options: A 2D camera time request.

        Returns:
            Sample the 2d camera's anchor at a time.
        """
        ...

    def anchor_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2d camera's anchor at a time.

        Returns:
            Sample the 2d camera's anchor at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera2dTimeOptions) else Camera2dTimeOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).anchor_at(Camera2dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera2dModel, self._value))).value

    @overload
    def color_at(self, time: float) -> Color4:
        """Sample the 2d camera's color at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d camera's color at a time.
        """
        ...

    @overload
    def color_at(self, options: Camera2dTimeOptions) -> Color4:
        """Sample the 2d camera's color at a time.

        Args:
            options: A 2D camera time request.

        Returns:
            Sample the 2d camera's color at a time.
        """
        ...

    def color_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 2d camera's color at a time.

        Returns:
            Sample the 2d camera's color at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera2dTimeOptions) else Camera2dTimeOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).color_at(Camera2dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera2dModel, self._value))).value

    def configure(self, options: Object2dConfigureOptions) -> Camera2dInfo:
        """Configure the 2d camera's state and return its information.

        Returns:
            Configure the 2d camera's state and return its information.
        """
        return Camera2dAPI(self._configuration).configure(Object2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def dof_at(self, distance: float) -> WorldDofResult:
        """Sample depth-of-field opacity and blur for a 2d camera distance.

        Args:
            distance: The distance in world units.

        Returns:
            Sample depth-of-field opacity and blur for a 2d camera distance.
        """
        ...

    @overload
    def dof_at(self, options: Camera2dDistanceOptions) -> WorldDofResult:
        """Sample depth-of-field opacity and blur for a 2d camera distance.

        Args:
            options: A 2D camera distance query for DOF/LOD sampling.

        Returns:
            Sample depth-of-field opacity and blur for a 2d camera distance.
        """
        ...

    def dof_at(self, *args: object, **kwargs: object) -> WorldDofResult:
        """Sample depth-of-field opacity and blur for a 2d camera distance.

        Returns:
            Sample depth-of-field opacity and blur for a 2d camera distance.
        """
        options = args[0] if args and isinstance(args[0], Camera2dDistanceOptions) else Camera2dDistanceOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).dof_at(Camera2dDistanceRequest(**to_kwargs(options), camera=self._bind_value(Camera2dModel, self._value)))

    def info(self) -> Camera2dInfo:
        """Return the 2d camera's identity, transform and projection information.

        Returns:
            Return the 2d camera's identity, transform and projection information.
        """
        return Camera2dAPI(self._configuration).info(Camera2dRequest(camera=self._bind_value(Camera2dModel, self._value)))

    @overload
    def lod_at(self, distance: float) -> LodSampleResult:
        """Select the 2d camera LOD level for a distance.

        Args:
            distance: The distance in world units.

        Returns:
            Select the 2d camera LOD level for a distance.
        """
        ...

    @overload
    def lod_at(self, options: Camera2dDistanceOptions) -> LodSampleResult:
        """Select the 2d camera LOD level for a distance.

        Args:
            options: A 2D camera distance query for DOF/LOD sampling.

        Returns:
            Select the 2d camera LOD level for a distance.
        """
        ...

    def lod_at(self, *args: object, **kwargs: object) -> LodSampleResult:
        """Select the 2d camera LOD level for a distance.

        Returns:
            Select the 2d camera LOD level for a distance.
        """
        options = args[0] if args and isinstance(args[0], Camera2dDistanceOptions) else Camera2dDistanceOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).lod_at(Camera2dDistanceRequest(**to_kwargs(options), camera=self._bind_value(Camera2dModel, self._value)))

    @overload
    def opacity_at(self, time: float) -> float:
        """Sample the 2d camera's opacity at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d camera's opacity at a time.
        """
        ...

    @overload
    def opacity_at(self, options: Camera2dTimeOptions) -> float:
        """Sample the 2d camera's opacity at a time.

        Args:
            options: A 2D camera time request.

        Returns:
            Sample the 2d camera's opacity at a time.
        """
        ...

    def opacity_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2d camera's opacity at a time.

        Returns:
            Sample the 2d camera's opacity at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera2dTimeOptions) else Camera2dTimeOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).opacity_at(Camera2dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera2dModel, self._value))).value

    @overload
    def position_at(self, time: float) -> Vector2:
        """Sample the 2d camera's position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d camera's position at a time.
        """
        ...

    @overload
    def position_at(self, options: Camera2dTimeOptions) -> Vector2:
        """Sample the 2d camera's position at a time.

        Args:
            options: A 2D camera time request.

        Returns:
            Sample the 2d camera's position at a time.
        """
        ...

    def position_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2d camera's position at a time.

        Returns:
            Sample the 2d camera's position at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera2dTimeOptions) else Camera2dTimeOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).position_at(Camera2dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera2dModel, self._value))).value

    @overload
    def rotation_at(self, time: float) -> float:
        """Sample the 2d camera's rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d camera's rotation at a time.
        """
        ...

    @overload
    def rotation_at(self, options: Camera2dTimeOptions) -> float:
        """Sample the 2d camera's rotation at a time.

        Args:
            options: A 2D camera time request.

        Returns:
            Sample the 2d camera's rotation at a time.
        """
        ...

    def rotation_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2d camera's rotation at a time.

        Returns:
            Sample the 2d camera's rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera2dTimeOptions) else Camera2dTimeOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).rotation_at(Camera2dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera2dModel, self._value))).value

    @overload
    def set_initial_state(self) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.
            texturePath: The texture path.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str], thickness: Optional[Channel2d]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.
            texturePath: The texture path.
            thickness: The line thickness channel.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str], thickness: Optional[Channel2d], vertices: Optional[List[Vector2]]) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.
            texturePath: The texture path.
            thickness: The line thickness channel.
            vertices: The mesh vertices.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, options: Object2dConfigureOptions) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Args:
            options: Update a 2D object's initial state and flags.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        ...

    def set_initial_state(self, *args: object, **kwargs: object) -> Camera2dInfo:
        """Update the 2d camera's initial state and return its information.

        Returns:
            Update the 2d camera's initial state and return its information.
        """
        options = args[0] if args and isinstance(args[0], Object2dConfigureOptions) else Object2dConfigureOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).set_initial_state(Object2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def world_position_at(self, time: float) -> Vector2:
        """Sample the 2d camera's world position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d camera's world position at a time.
        """
        ...

    @overload
    def world_position_at(self, options: Camera2dTimeOptions) -> Vector2:
        """Sample the 2d camera's world position at a time.

        Args:
            options: A 2D camera time request.

        Returns:
            Sample the 2d camera's world position at a time.
        """
        ...

    def world_position_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2d camera's world position at a time.

        Returns:
            Sample the 2d camera's world position at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera2dTimeOptions) else Camera2dTimeOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).world_position_at(Camera2dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera2dModel, self._value))).value

    @overload
    def world_rotation_at(self, time: float) -> float:
        """Sample the 2d camera's world rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d camera's world rotation at a time.
        """
        ...

    @overload
    def world_rotation_at(self, options: Camera2dTimeOptions) -> float:
        """Sample the 2d camera's world rotation at a time.

        Args:
            options: A 2D camera time request.

        Returns:
            Sample the 2d camera's world rotation at a time.
        """
        ...

    def world_rotation_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2d camera's world rotation at a time.

        Returns:
            Sample the 2d camera's world rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera2dTimeOptions) else Camera2dTimeOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).world_rotation_at(Camera2dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera2dModel, self._value))).value

    @overload
    def zoom_at(self, time: float) -> Vector2:
        """Sample the 2d camera's zoom at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d camera's zoom at a time.
        """
        ...

    @overload
    def zoom_at(self, options: Camera2dTimeOptions) -> Vector2:
        """Sample the 2d camera's zoom at a time.

        Args:
            options: A 2D camera time request.

        Returns:
            Sample the 2d camera's zoom at a time.
        """
        ...

    def zoom_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2d camera's zoom at a time.

        Returns:
            Sample the 2d camera's zoom at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera2dTimeOptions) else Camera2dTimeOptions(*args, **kwargs)
        return Camera2dAPI(self._configuration).zoom_at(Camera2dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera2dModel, self._value))).value
