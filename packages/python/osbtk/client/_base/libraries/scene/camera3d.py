from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.camera3d_api import Camera3dAPI
from osbtk.models.scene.camera3d import Camera3d
from osbtk.models.api.scene.camera3d_create_request import Camera3dCreateRequest
from osbtk.models.scene.camera3d_kind import Camera3dKind
from osbtk.models.api.scene.camera3d_linearize_z_request import Camera3dLinearizeZRequest
from osbtk.models.api.scene.camera3d_opacity_at_request import Camera3dOpacityAtRequest
from osbtk.models.scene.camera3d_state import Camera3dState
from osbtk.models.api.scene.camera3d_state_request import Camera3dStateRequest
from osbtk.models.api.scene.camera3d_to_screen_space_request import Camera3dToScreenSpaceRequest
from osbtk.models.core.matrix4 import Matrix4
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.client.options import Camera3dCreateOptions, Camera3dLinearizeZOptions, Camera3dOpacityAtOptions, Camera3dStateOptions, Camera3dToScreenSpaceOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Camera3d(ABC):
    """The stateless osb_client `Camera3d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Camera3d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Camera3dAPI:
        """Returns the generated `Camera3d` API bound to the stateless native bridge."""
        return Camera3dAPI(cls._configuration())

    @overload
    @classmethod
    def create(cls) -> Camera3d:
        """Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    @classmethod
    def create(cls, kind: Optional[Camera3dKind]) -> Camera3d:
        """Create an empty 3D camera value of the requested kind.

        Args:
            kind: The camera projection (default perspective).

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    @classmethod
    def create(cls, options: Camera3dCreateOptions) -> Camera3d:
        """Create an empty 3D camera value of the requested kind.

        Args:
            options: Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> Camera3d:
        """Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        options = args[0] if args and isinstance(args[0], Camera3dCreateOptions) else Camera3dCreateOptions(*args, **kwargs)
        return Camera3dAPI(cls._configuration()).create(Camera3dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def linearize_z(cls, camera: Camera3dState, z: float) -> float:
        """Linearize a normalized device depth value through the camera's clip planes.

        Args:
            camera: The sampled camera state.
            z: The normalized device depth.

        Returns:
            The linearized depth
        """
        ...

    @overload
    @classmethod
    def linearize_z(cls, options: Camera3dLinearizeZOptions) -> float:
        """Linearize a normalized device depth value through the camera's clip planes.

        Args:
            options: Linearize a normalized device depth value through the camera's clip planes.

        Returns:
            The linearized depth
        """
        ...

    @classmethod
    def linearize_z(cls, *args: object, **kwargs: object) -> float:
        """Linearize a normalized device depth value through the camera's clip planes.

        Returns:
            The linearized depth
        """
        options = args[0] if args and isinstance(args[0], Camera3dLinearizeZOptions) else Camera3dLinearizeZOptions(*args, **kwargs)
        return Camera3dAPI(cls._configuration()).linearize_z(Camera3dLinearizeZRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def opacity_at(cls, camera: Camera3dState, distance: float) -> float:
        """Evaluate the camera's near/far distance fade opacity at a depth.

        Args:
            camera: The sampled camera state.
            distance: The projected `w` distance.

        Returns:
            The distance fade opacity
        """
        ...

    @overload
    @classmethod
    def opacity_at(cls, options: Camera3dOpacityAtOptions) -> float:
        """Evaluate the camera's near/far distance fade opacity at a depth.

        Args:
            options: Evaluate the camera's near/far distance fade opacity at a depth.

        Returns:
            The distance fade opacity
        """
        ...

    @classmethod
    def opacity_at(cls, *args: object, **kwargs: object) -> float:
        """Evaluate the camera's near/far distance fade opacity at a depth.

        Returns:
            The distance fade opacity
        """
        options = args[0] if args and isinstance(args[0], Camera3dOpacityAtOptions) else Camera3dOpacityAtOptions(*args, **kwargs)
        return Camera3dAPI(cls._configuration()).opacity_at(Camera3dOpacityAtRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def state_at(cls, camera: Camera3d, time: float) -> Camera3dState:
        """Sample a 3D camera's projection and view state at a time.

        Args:
            camera: The camera to sample.
            time: The sample time in milliseconds.

        Returns:
            The sampled 3D camera
        """
        ...

    @overload
    @classmethod
    def state_at(cls, options: Camera3dStateOptions) -> Camera3dState:
        """Sample a 3D camera's projection and view state at a time.

        Args:
            options: A request to sample a 3D camera.

        Returns:
            The sampled 3D camera
        """
        ...

    @classmethod
    def state_at(cls, *args: object, **kwargs: object) -> Camera3dState:
        """Sample a 3D camera's projection and view state at a time.

        Returns:
            The sampled 3D camera
        """
        options = args[0] if args and isinstance(args[0], Camera3dStateOptions) else Camera3dStateOptions(*args, **kwargs)
        return Camera3dAPI(cls._configuration()).state_at(Camera3dStateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def to_screen_space(cls, camera: Camera3dState, point: Vector3, transform: Matrix4) -> Vector4:
        """Project a 3D point through the camera into screen-space x, y, depth and w.

        Args:
            camera: The sampled camera state.
            point: The world-space point to project.
            transform: The world-view-projection transform.

        Returns:
            The projected screen-space point `(x, y, depth, w)`
        """
        ...

    @overload
    @classmethod
    def to_screen_space(cls, options: Camera3dToScreenSpaceOptions) -> Vector4:
        """Project a 3D point through the camera into screen-space x, y, depth and w.

        Args:
            options: Project a 3D point through the camera into screen-space x, y, depth and w.

        Returns:
            The projected screen-space point `(x, y, depth, w)`
        """
        ...

    @classmethod
    def to_screen_space(cls, *args: object, **kwargs: object) -> Vector4:
        """Project a 3D point through the camera into screen-space x, y, depth and w.

        Returns:
            The projected screen-space point `(x, y, depth, w)`
        """
        options = args[0] if args and isinstance(args[0], Camera3dToScreenSpaceOptions) else Camera3dToScreenSpaceOptions(*args, **kwargs)
        return Camera3dAPI(cls._configuration()).to_screen_space(Camera3dToScreenSpaceRequest(**to_kwargs(options)))
