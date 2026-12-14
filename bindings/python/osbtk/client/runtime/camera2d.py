from __future__ import annotations

from ...api.camera2d_api import Camera2dAPI
from ...models.camera2d_input import Camera2dInput
from ...models.camera2d_state import Camera2dState
from ...models.camera2d_state_request import Camera2dStateRequest
from ..options import Camera2dStateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Camera2d:
    """The clean `Camera2d` client."""

    def __init__(self, api: Camera2dAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Camera2d)

    def create(self) -> Camera2dInput:
        """Calls the Camera2d.create bridge operation.

        Returns:
            A new 2D camera value
        """
        return self._api.create()

    @overload
    def state_at(self, camera: Camera2dInput, time: float) -> Camera2dState:
        """A request to sample a 2D camera.

        Args:
            camera: The camera to sample.
            time: The sample time in milliseconds.

        Returns:
            The sampled 2D camera
        """
        ...

    @overload
    def state_at(self, options: Camera2dStateOptions) -> Camera2dState:
        """A request to sample a 2D camera.

        Args:
            options: A request to sample a 2D camera.

        Returns:
            The sampled 2D camera
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Camera2dState:
        """A request to sample a 2D camera.

        Returns:
            The sampled 2D camera
        """
        options = args[0] if args and isinstance(args[0], Camera2dStateOptions) else Camera2dStateOptions(*args, **kwargs)
        return self._api.state_at(Camera2dStateRequest(**to_kwargs(options)))
