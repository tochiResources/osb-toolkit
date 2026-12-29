from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.camera3d_api import Camera3dAPI
from osbtk.client._base.runtime.storyboard.node3d import Node3d as Node3dBase
from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.scene.camera3d import Camera3d as Camera3dModel
from osbtk.models.api.scene.camera3d_configure_request import Camera3dConfigureRequest
from osbtk.models.api.scene.camera3d_distance_request import Camera3dDistanceRequest
from osbtk.models.scene.camera3d_info import Camera3dInfo
from osbtk.models.api.scene.camera3d_linearize_z_request import Camera3dLinearizeZRequest
from osbtk.models.api.scene.camera3d_request import Camera3dRequest
from osbtk.models.scene.camera3d_state import Camera3dState
from osbtk.models.api.scene.camera3d_state_request import Camera3dStateRequest
from osbtk.models.api.scene.camera3d_time_request import Camera3dTimeRequest
from osbtk.models.api.scene.camera3d_to_screen_space_request import Camera3dToScreenSpaceRequest
from osbtk.models.color.color4 import Color4
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.effects.effect import Effect
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.api.media.lod_sample_result import LodSampleResult
from osbtk.models.core.matrix4 import Matrix4
from osbtk.models.storyboard.object3d import Object3d
from osbtk.models.scene.occlusion_options import OcclusionOptions
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.storyboard.sorter_type import SorterType
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.models.api.scene.world_dof_result import WorldDofResult
from osbtk.api_client import ApiClient
from osbtk.client.options import Camera3dConfigureOptions, Camera3dDistanceOptions, Camera3dLinearizeZOptions, Camera3dStateOptions, Camera3dTimeOptions, Camera3dToScreenSpaceOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Camera3d(Node3dBase, ABC):
    """The osb_client `Camera3d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Camera3dAPI) -> None:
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

    def __enter__(self) -> "Camera3d":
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
    def linearize_z(self, camera: Camera3dState, z: float) -> float:
        """Linearize a normalized device depth value through the camera's clip planes.

        Args:
            camera: The sampled camera state.
            z: The normalized device depth.

        Returns:
            The linearized depth
        """
        ...

    @overload
    def linearize_z(self, options: Camera3dLinearizeZOptions) -> float:
        """Linearize a normalized device depth value through the camera's clip planes.

        Args:
            options: Linearize a normalized device depth value through the camera's clip planes.

        Returns:
            The linearized depth
        """
        ...

    def linearize_z(self, *args: object, **kwargs: object) -> float:
        """Linearize a normalized device depth value through the camera's clip planes.

        Returns:
            The linearized depth
        """
        options = args[0] if args and isinstance(args[0], Camera3dLinearizeZOptions) else Camera3dLinearizeZOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).linearize_z(Camera3dLinearizeZRequest(**to_kwargs(options))).value

    @overload
    def state_at(self, time: float) -> Camera3dState:
        """Sample a 3D camera's projection and view state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            The sampled 3D camera
        """
        ...

    @overload
    def state_at(self, options: Camera3dStateOptions) -> Camera3dState:
        """Sample a 3D camera's projection and view state at a time.

        Args:
            options: A request to sample a 3D camera.

        Returns:
            The sampled 3D camera
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Camera3dState:
        """Sample a 3D camera's projection and view state at a time.

        Returns:
            The sampled 3D camera
        """
        options = args[0] if args and isinstance(args[0], Camera3dStateOptions) else Camera3dStateOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).state_at(Camera3dStateRequest(**to_kwargs(options), camera=self._bind_value(Camera3dModel, self._value)))

    @overload
    def to_screen_space(self, camera: Camera3dState, transform: Matrix4, point: Vector3) -> Vector4:
        """Project a 3D point through the camera into screen-space x, y, depth and w.

        Args:
            camera: The sampled camera state.
            transform: The world-view-projection transform.
            point: The world-space point to project.

        Returns:
            The projected screen-space point `(x, y, depth, w)`
        """
        ...

    @overload
    def to_screen_space(self, options: Camera3dToScreenSpaceOptions) -> Vector4:
        """Project a 3D point through the camera into screen-space x, y, depth and w.

        Args:
            options: Project a 3D point through the camera into screen-space x, y, depth and w.

        Returns:
            The projected screen-space point `(x, y, depth, w)`
        """
        ...

    def to_screen_space(self, *args: object, **kwargs: object) -> Vector4:
        """Project a 3D point through the camera into screen-space x, y, depth and w.

        Returns:
            The projected screen-space point `(x, y, depth, w)`
        """
        options = args[0] if args and isinstance(args[0], Camera3dToScreenSpaceOptions) else Camera3dToScreenSpaceOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).to_screen_space(Camera3dToScreenSpaceRequest(**to_kwargs(options)))

    @overload
    def anchor_at(self, time: float) -> Vector3:
        """Sample the 3d camera's anchor at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d camera's anchor at a time.
        """
        ...

    @overload
    def anchor_at(self, options: Camera3dTimeOptions) -> Vector3:
        """Sample the 3d camera's anchor at a time.

        Args:
            options: A 3D camera time request.

        Returns:
            Sample the 3d camera's anchor at a time.
        """
        ...

    def anchor_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d camera's anchor at a time.

        Returns:
            Sample the 3d camera's anchor at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera3dTimeOptions) else Camera3dTimeOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).anchor_at(Camera3dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera3dModel, self._value))).value

    @overload
    def color_at(self, time: float) -> Color4:
        """Sample the 3d camera's color at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d camera's color at a time.
        """
        ...

    @overload
    def color_at(self, options: Camera3dTimeOptions) -> Color4:
        """Sample the 3d camera's color at a time.

        Args:
            options: A 3D camera time request.

        Returns:
            Sample the 3d camera's color at a time.
        """
        ...

    def color_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 3d camera's color at a time.

        Returns:
            Sample the 3d camera's color at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera3dTimeOptions) else Camera3dTimeOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).color_at(Camera3dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera3dModel, self._value))).value

    def configure(self, options: Camera3dConfigureOptions) -> Camera3dInfo:
        """Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

        Returns:
            Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
        """
        return Camera3dAPI(self._configuration).configure(Camera3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def dof_at(self, distance: float) -> WorldDofResult:
        """Sample depth-of-field opacity and blur for a 3d camera distance.

        Args:
            distance: The distance in world units.

        Returns:
            Sample depth-of-field opacity and blur for a 3d camera distance.
        """
        ...

    @overload
    def dof_at(self, options: Camera3dDistanceOptions) -> WorldDofResult:
        """Sample depth-of-field opacity and blur for a 3d camera distance.

        Args:
            options: A 3D camera distance query for DOF/LOD sampling.

        Returns:
            Sample depth-of-field opacity and blur for a 3d camera distance.
        """
        ...

    def dof_at(self, *args: object, **kwargs: object) -> WorldDofResult:
        """Sample depth-of-field opacity and blur for a 3d camera distance.

        Returns:
            Sample depth-of-field opacity and blur for a 3d camera distance.
        """
        options = args[0] if args and isinstance(args[0], Camera3dDistanceOptions) else Camera3dDistanceOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).dof_at(Camera3dDistanceRequest(**to_kwargs(options), camera=self._bind_value(Camera3dModel, self._value)))

    def info(self) -> Camera3dInfo:
        """Return the 3d camera's identity, transform and projection information.

        Returns:
            Return the 3d camera's identity, transform and projection information.
        """
        return Camera3dAPI(self._configuration).info(Camera3dRequest(camera=self._bind_value(Camera3dModel, self._value)))

    @overload
    def lod_at(self, distance: float) -> LodSampleResult:
        """Select the 3d camera LOD level for a distance.

        Args:
            distance: The distance in world units.

        Returns:
            Select the 3d camera LOD level for a distance.
        """
        ...

    @overload
    def lod_at(self, options: Camera3dDistanceOptions) -> LodSampleResult:
        """Select the 3d camera LOD level for a distance.

        Args:
            options: A 3D camera distance query for DOF/LOD sampling.

        Returns:
            Select the 3d camera LOD level for a distance.
        """
        ...

    def lod_at(self, *args: object, **kwargs: object) -> LodSampleResult:
        """Select the 3d camera LOD level for a distance.

        Returns:
            Select the 3d camera LOD level for a distance.
        """
        options = args[0] if args and isinstance(args[0], Camera3dDistanceOptions) else Camera3dDistanceOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).lod_at(Camera3dDistanceRequest(**to_kwargs(options), camera=self._bind_value(Camera3dModel, self._value)))

    @overload
    def opacity_at(self, time: float) -> float:
        """Sample the 3d camera's opacity at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d camera's opacity at a time.
        """
        ...

    @overload
    def opacity_at(self, options: Camera3dTimeOptions) -> float:
        """Sample the 3d camera's opacity at a time.

        Args:
            options: A 3D camera time request.

        Returns:
            Sample the 3d camera's opacity at a time.
        """
        ...

    def opacity_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d camera's opacity at a time.

        Returns:
            Sample the 3d camera's opacity at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera3dTimeOptions) else Camera3dTimeOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).opacity_at(Camera3dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera3dModel, self._value))).value

    @overload
    def position_at(self, time: float) -> Vector3:
        """Sample the 3d camera's position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d camera's position at a time.
        """
        ...

    @overload
    def position_at(self, options: Camera3dTimeOptions) -> Vector3:
        """Sample the 3d camera's position at a time.

        Args:
            options: A 3D camera time request.

        Returns:
            Sample the 3d camera's position at a time.
        """
        ...

    def position_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d camera's position at a time.

        Returns:
            Sample the 3d camera's position at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera3dTimeOptions) else Camera3dTimeOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).position_at(Camera3dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera3dModel, self._value))).value

    @overload
    def rotation_at(self, time: float) -> Vector3:
        """Sample the 3d camera's rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d camera's rotation at a time.
        """
        ...

    @overload
    def rotation_at(self, options: Camera3dTimeOptions) -> Vector3:
        """Sample the 3d camera's rotation at a time.

        Args:
            options: A 3D camera time request.

        Returns:
            Sample the 3d camera's rotation at a time.
        """
        ...

    def rotation_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d camera's rotation at a time.

        Returns:
            Sample the 3d camera's rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera3dTimeOptions) else Camera3dTimeOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).rotation_at(Camera3dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera3dModel, self._value))).value

    @overload
    def world_position_at(self, time: float) -> Vector3:
        """Sample the 3d camera's world position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d camera's world position at a time.
        """
        ...

    @overload
    def world_position_at(self, options: Camera3dTimeOptions) -> Vector3:
        """Sample the 3d camera's world position at a time.

        Args:
            options: A 3D camera time request.

        Returns:
            Sample the 3d camera's world position at a time.
        """
        ...

    def world_position_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d camera's world position at a time.

        Returns:
            Sample the 3d camera's world position at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera3dTimeOptions) else Camera3dTimeOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).world_position_at(Camera3dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera3dModel, self._value))).value

    @overload
    def world_rotation_at(self, time: float) -> Vector3:
        """Sample the 3d camera's world rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d camera's world rotation at a time.
        """
        ...

    @overload
    def world_rotation_at(self, options: Camera3dTimeOptions) -> Vector3:
        """Sample the 3d camera's world rotation at a time.

        Args:
            options: A 3D camera time request.

        Returns:
            Sample the 3d camera's world rotation at a time.
        """
        ...

    def world_rotation_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d camera's world rotation at a time.

        Returns:
            Sample the 3d camera's world rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera3dTimeOptions) else Camera3dTimeOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).world_rotation_at(Camera3dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera3dModel, self._value))).value

    @overload
    def z_depth_at(self, time: float) -> float:
        """Sample the 3d camera's depth at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d camera's depth at a time.
        """
        ...

    @overload
    def z_depth_at(self, options: Camera3dTimeOptions) -> float:
        """Sample the 3d camera's depth at a time.

        Args:
            options: A 3D camera time request.

        Returns:
            Sample the 3d camera's depth at a time.
        """
        ...

    def z_depth_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d camera's depth at a time.

        Returns:
            Sample the 3d camera's depth at a time.
        """
        options = args[0] if args and isinstance(args[0], Camera3dTimeOptions) else Camera3dTimeOptions(*args, **kwargs)
        return Camera3dAPI(self._configuration).z_depth_at(Camera3dTimeRequest(**to_kwargs(options), camera=self._bind_value(Camera3dModel, self._value))).value
