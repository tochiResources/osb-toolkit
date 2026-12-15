from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.camera2d_api import Camera2dAPI
from ....models.camera2d_input import Camera2dInput
from ....models.camera2d_state import Camera2dState
from ....models.camera2d_state_request import Camera2dStateRequest
from ....client_support import Disposable
from ...options import Camera2dStateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Camera2d(Disposable, ABC):
    """The osb_client `Camera2d` abstract base client."""

    def __init__(self, api: Camera2dAPI) -> None:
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

    def __enter__(self) -> "Camera2d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    def create(self) -> Camera2dInput:
        """Create an empty 2D camera value to keyframe in a scene.

        Returns:
            A new 2D camera value
        """
        return self._api.create()

    @overload
    def state_at(self, camera: Camera2dInput, time: float) -> Camera2dState:
        """Sample a 2D camera's position, zoom and rotation at a time.

        Args:
            camera: The camera to sample.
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
        return self._api.state_at(Camera2dStateRequest(**to_kwargs(options)))
