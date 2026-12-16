from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.camera2d_api import Camera2dAPI
from osbtk.models.scene.camera2d import Camera2d
from osbtk.models.scene.camera2d_state import Camera2dState
from osbtk.models.api.scene.camera2d_state_request import Camera2dStateRequest
from osbtk.client.options import Camera2dStateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Camera2d(ABC):
    """The stateless osb_client `Camera2d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Camera2d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Camera2dAPI:
        """Returns the generated `Camera2d` API bound to the stateless native bridge."""
        return Camera2dAPI(cls._configuration())

    @classmethod
    def create(cls) -> Camera2d:
        """Create an empty 2D camera value to add to a world.

        Returns:
            A new 2D camera value
        """
        return Camera2dAPI(cls._configuration()).create()

    @overload
    @classmethod
    def state_at(cls, camera: Camera2d, time: float) -> Camera2dState:
        """Sample a 2D camera's position, zoom and rotation at a time.

        Args:
            camera: The camera to sample.
            time: The sample time in milliseconds.

        Returns:
            The sampled 2D camera
        """
        ...

    @overload
    @classmethod
    def state_at(cls, options: Camera2dStateOptions) -> Camera2dState:
        """Sample a 2D camera's position, zoom and rotation at a time.

        Args:
            options: A request to sample a 2D camera.

        Returns:
            The sampled 2D camera
        """
        ...

    @classmethod
    def state_at(cls, *args: object, **kwargs: object) -> Camera2dState:
        """Sample a 2D camera's position, zoom and rotation at a time.

        Returns:
            The sampled 2D camera
        """
        options = args[0] if args and isinstance(args[0], Camera2dStateOptions) else Camera2dStateOptions(*args, **kwargs)
        return Camera2dAPI(cls._configuration()).state_at(Camera2dStateRequest(**to_kwargs(options)))
