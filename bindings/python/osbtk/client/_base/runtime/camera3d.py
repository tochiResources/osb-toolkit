from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.camera3d_api import Camera3dAPI
from ....models.camera3d_create_request import Camera3dCreateRequest
from ....models.camera3d_input import Camera3dInput
from ....models.camera3d_kind import Camera3dKind
from ....models.camera3d_linearize_z_request import Camera3dLinearizeZRequest
from ....models.camera3d_opacity_at_request import Camera3dOpacityAtRequest
from ....models.camera3d_state import Camera3dState
from ....models.camera3d_state_request import Camera3dStateRequest
from ....models.camera3d_to_screen_space_request import Camera3dToScreenSpaceRequest
from ....models.matrix4 import Matrix4
from ....models.vector3 import Vector3
from ....models.vector4 import Vector4
from ....client_support import Disposable
from ...options import Camera3dCreateOptions, Camera3dLinearizeZOptions, Camera3dOpacityAtOptions, Camera3dStateOptions, Camera3dToScreenSpaceOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Camera3d(Disposable, ABC):
    """The osb_client `Camera3d` abstract base client."""

    def __init__(self, api: Camera3dAPI) -> None:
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

    def __enter__(self) -> "Camera3d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def create(self) -> Camera3dInput:
        """Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create(self, kind: Optional[Camera3dKind]) -> Camera3dInput:
        """Create an empty 3D camera value of the requested kind.

        Args:
            kind: The camera projection (default perspective).

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create(self, options: Camera3dCreateOptions) -> Camera3dInput:
        """Create an empty 3D camera value of the requested kind.

        Args:
            options: Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Camera3dInput:
        """Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        options = args[0] if args and isinstance(args[0], Camera3dCreateOptions) else Camera3dCreateOptions(*args, **kwargs)
        return self._api.create(Camera3dCreateRequest(**to_kwargs(options)))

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
        return self._api.linearize_z(Camera3dLinearizeZRequest(**to_kwargs(options))).value

    @overload
    def opacity_at(self, camera: Camera3dState, distance: float) -> float:
        """Evaluate the camera's near/far distance fade opacity at a depth.

        Args:
            camera: The sampled camera state.
            distance: The projected `w` distance.

        Returns:
            The distance fade opacity
        """
        ...

    @overload
    def opacity_at(self, options: Camera3dOpacityAtOptions) -> float:
        """Evaluate the camera's near/far distance fade opacity at a depth.

        Args:
            options: Evaluate the camera's near/far distance fade opacity at a depth.

        Returns:
            The distance fade opacity
        """
        ...

    def opacity_at(self, *args: object, **kwargs: object) -> float:
        """Evaluate the camera's near/far distance fade opacity at a depth.

        Returns:
            The distance fade opacity
        """
        options = args[0] if args and isinstance(args[0], Camera3dOpacityAtOptions) else Camera3dOpacityAtOptions(*args, **kwargs)
        return self._api.opacity_at(Camera3dOpacityAtRequest(**to_kwargs(options))).value

    @overload
    def state_at(self, camera: Camera3dInput, time: float) -> Camera3dState:
        """Sample a 3D camera's projection and view state at a time.

        Args:
            camera: The camera to sample.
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
        return self._api.state_at(Camera3dStateRequest(**to_kwargs(options)))

    @overload
    def to_screen_space(self, camera: Camera3dState, point: Vector3, transform: Matrix4) -> Vector4:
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
        return self._api.to_screen_space(Camera3dToScreenSpaceRequest(**to_kwargs(options)))
