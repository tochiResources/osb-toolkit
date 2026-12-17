from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.animation3d_api import Animation3dAPI
from osbtk.client._base.runtime.storyboard.sprite3d import Sprite3d as Sprite3dBase
from osbtk.models.storyboard.animation3d_info import Animation3dInfo
from osbtk.models.storyboard.animation3d_state import Animation3dState
from osbtk.models.color.color4 import Color4
from osbtk.models.api.core.int_result import IntResult
from osbtk.models.keyframe.keyframe1 import Keyframe1
from osbtk.models.keyframe.keyframe3 import Keyframe3
from osbtk.models.storyboard.mesh_face import MeshFace
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.storyboard.object3d import Object3d
from osbtk.models.api.storyboard.object3d_configure_request import Object3dConfigureRequest
from osbtk.models.api.storyboard.object3d_request import Object3dRequest
from osbtk.models.api.storyboard.object3d_state_request import Object3dStateRequest
from osbtk.models.api.storyboard.object3d_time_request import Object3dTimeRequest
from osbtk.models.api.core.optional_string_result import OptionalStringResult
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.api_client import ApiClient
from osbtk.client.options import Object3dConfigureOptions, Object3dStateOptions, Object3dTimeOptions, to_kwargs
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

    def configure(self, options: Object3dConfigureOptions) -> Animation3dInfo:
        """Configure the 3d animation sprite's state and return its information.

        Returns:
            Configure the 3d animation sprite's state and return its information.
        """
        return Animation3dAPI(self._configuration).configure(Object3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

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
    def set_initial_state(self) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.
            thickness: The line thickness keyframes.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]], vertices: Optional[List[Vector3]]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.
            thickness: The line thickness keyframes.
            vertices: The mesh vertices.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]], vertices: Optional[List[Vector3]], zDepth: Optional[float]) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.
            thickness: The line thickness keyframes.
            vertices: The mesh vertices.
            zDepth: The painter's-algorithm depth.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, options: Object3dConfigureOptions) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Args:
            options: Update a 3D object's initial state and flags.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        ...

    def set_initial_state(self, *args: object, **kwargs: object) -> Animation3dInfo:
        """Update the 3d animation sprite's initial state and return its information.

        Returns:
            Update the 3d animation sprite's initial state and return its information.
        """
        options = args[0] if args and isinstance(args[0], Object3dConfigureOptions) else Object3dConfigureOptions(*args, **kwargs)
        return Animation3dAPI(self._configuration).set_initial_state(Object3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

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
