from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.scene.camera3d_api import Camera3dAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.scene.camera3d import Camera3d as Camera3dBase


class Camera3d(Camera3dBase):
    """The osb_client `Camera3d` runtime value client. Initialize it directly or obtain it from the Generator factories."""

    def __init__(self, value: Any = None, configuration: ApiClient | None = None) -> None:
        """Creates a new `Camera3d` client."""
        if configuration is None and isinstance(value, ApiClient):
            configuration = value
            value = None
        if configuration is None:
            lease = ClientSessions.runtime(None)
            configuration = lease.api_client
        else:
            lease = None
        resolved_value = {} if value is None else value
        super().__init__(configuration, resolved_value, Camera3dAPI(configuration))
        self._configuration = configuration
        self._value = resolved_value
        self._client_lease = lease

    @property
    def value(self) -> Any:
        """Returns the bound runtime value model."""
        return self._value

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Camera3d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Camera3d` client."""
        return isinstance(value, Camera3dBase)

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        if tag == "Camera3d":
            return Camera3dImpl(configuration=self._configuration, value=value)
        if tag == "Node3d":
            from osbtk.client.runtime.storyboard.node3d import Node3dImpl
            return Node3dImpl(self._configuration, value)
        if tag == "Object3d":
            from osbtk.client.runtime.storyboard.object3d import Object3dImpl
            return Object3dImpl(self._configuration, value)
        raise RuntimeError(f"Unknown runtime value client: {tag}")


class Camera3dImpl(Camera3d):
    """Internal concrete `Camera3d` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, value: Any = None) -> None:
        """Creates a concrete `Camera3d` implementation sharing the runtime configuration."""
        super().__init__(value, configuration)
