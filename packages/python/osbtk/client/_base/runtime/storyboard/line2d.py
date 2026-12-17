from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.line2d_api import Line2dAPI
from osbtk.client._base.runtime.storyboard.sprite2d import Sprite2d as Sprite2dBase
from osbtk.models.keyframe.channel2d import Channel2d
from osbtk.models.color.color4 import Color4
from osbtk.models.storyboard.line2d_info import Line2dInfo
from osbtk.models.storyboard.line2d_state import Line2dState
from osbtk.models.storyboard.mesh_face import MeshFace
from osbtk.models.storyboard.node2d import Node2d
from osbtk.models.storyboard.object2d import Object2d
from osbtk.models.api.storyboard.object2d_configure_request import Object2dConfigureRequest
from osbtk.models.api.storyboard.object2d_request import Object2dRequest
from osbtk.models.api.storyboard.object2d_state_request import Object2dStateRequest
from osbtk.models.api.storyboard.object2d_time_request import Object2dTimeRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.core.vector2 import Vector2
from osbtk.api_client import ApiClient
from osbtk.client.options import Object2dConfigureOptions, Object2dStateOptions, Object2dTimeOptions, to_kwargs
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

    def configure(self, options: Object2dConfigureOptions) -> Line2dInfo:
        """Configure the 2d line's state and geometry and return its information.

        Returns:
            Configure the 2d line's state and geometry and return its information.
        """
        return Line2dAPI(self._configuration).configure(Object2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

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
    def set_initial_state(self) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

        Returns:
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.

        Returns:
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.

        Returns:
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.

        Returns:
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.

        Returns:
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.

        Returns:
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.

        Returns:
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str], thickness: Optional[Channel2d]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str], thickness: Optional[Channel2d], vertices: Optional[List[Vector2]]) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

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
            Update the 2d line's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, options: Object2dConfigureOptions) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

        Args:
            options: Update a 2D object's initial state and flags.

        Returns:
            Update the 2d line's initial state and return its information.
        """
        ...

    def set_initial_state(self, *args: object, **kwargs: object) -> Line2dInfo:
        """Update the 2d line's initial state and return its information.

        Returns:
            Update the 2d line's initial state and return its information.
        """
        options = args[0] if args and isinstance(args[0], Object2dConfigureOptions) else Object2dConfigureOptions(*args, **kwargs)
        return Line2dAPI(self._configuration).set_initial_state(Object2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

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
