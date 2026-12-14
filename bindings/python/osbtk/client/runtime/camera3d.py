from __future__ import annotations

from ...api.camera3d_api import Camera3dAPI
from ...models.camera3d_create_request import Camera3dCreateRequest
from ...models.camera3d_input import Camera3dInput
from ...models.camera3d_kind import Camera3dKind
from ...models.camera3d_state import Camera3dState
from ...models.camera3d_state_request import Camera3dStateRequest
from ..options import Camera3dCreateOptions, Camera3dStateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Camera3d:
    """The clean `Camera3d` client."""

    def __init__(self, api: Camera3dAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Camera3d)

    @overload
    def create(self) -> Camera3dInput:
        """A `Camera3d.create` request.

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create(self, kind: Optional[Camera3dKind]) -> Camera3dInput:
        """A `Camera3d.create` request.

        Args:
            kind: The camera projection (default perspective).

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create(self, options: Camera3dCreateOptions) -> Camera3dInput:
        """A `Camera3d.create` request.

        Args:
            options: A `Camera3d.create` request.

        Returns:
            A new 3D camera value
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Camera3dInput:
        """A `Camera3d.create` request.

        Returns:
            A new 3D camera value
        """
        options = args[0] if args and isinstance(args[0], Camera3dCreateOptions) else Camera3dCreateOptions(*args, **kwargs)
        return self._api.create(Camera3dCreateRequest(**to_kwargs(options)))

    @overload
    def state_at(self, camera: Camera3dInput, time: float) -> Camera3dState:
        """A request to sample a 3D camera.

        Args:
            camera: The camera to sample.
            time: The sample time in milliseconds.

        Returns:
            The sampled 3D camera
        """
        ...

    @overload
    def state_at(self, options: Camera3dStateOptions) -> Camera3dState:
        """A request to sample a 3D camera.

        Args:
            options: A request to sample a 3D camera.

        Returns:
            The sampled 3D camera
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Camera3dState:
        """A request to sample a 3D camera.

        Returns:
            The sampled 3D camera
        """
        options = args[0] if args and isinstance(args[0], Camera3dStateOptions) else Camera3dStateOptions(*args, **kwargs)
        return self._api.state_at(Camera3dStateRequest(**to_kwargs(options)))
