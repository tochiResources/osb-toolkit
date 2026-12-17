from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.scene.scene3d_api import Scene3dAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.scene.scene3d import Scene3d as Scene3dBase


class Scene3d(Scene3dBase):
    """The osb_client `Scene3d` runtime value client. Initialize it directly or obtain it from the Generator factories."""

    def __init__(self, value: Any = None, configuration: ApiClient | None = None) -> None:
        """Creates a new `Scene3d` client."""
        if configuration is None and isinstance(value, ApiClient):
            configuration = value
            value = None
        if configuration is None:
            lease = ClientSessions.runtime(None)
            configuration = lease.api_client
        else:
            lease = None
        resolved_value = {} if value is None else value
        super().__init__(configuration, resolved_value, Scene3dAPI(configuration))
        self._configuration = configuration
        self._value = resolved_value
        self._client_lease = lease

    @property
    def value(self) -> Any:
        """Returns the bound runtime value model."""
        return self._value

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Scene3d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Scene3d` client."""
        return isinstance(value, Scene3dBase)

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        if tag == "Animation3d":
            from osbtk.client.runtime.storyboard.animation3d import Animation3dImpl
            return Animation3dImpl(self._configuration, value)
        if tag == "Camera2d":
            from osbtk.client.runtime.scene.camera2d import Camera2dImpl
            return Camera2dImpl(self._configuration, value)
        if tag == "Camera3d":
            from osbtk.client.runtime.scene.camera3d import Camera3dImpl
            return Camera3dImpl(self._configuration, value)
        if tag == "Line3d":
            from osbtk.client.runtime.storyboard.line3d import Line3dImpl
            return Line3dImpl(self._configuration, value)
        if tag == "Mesh3d":
            from osbtk.client.runtime.storyboard.mesh3d import Mesh3dImpl
            return Mesh3dImpl(self._configuration, value)
        if tag == "Node3d":
            from osbtk.client.runtime.storyboard.node3d import Node3dImpl
            return Node3dImpl(self._configuration, value)
        if tag == "Object3d":
            from osbtk.client.runtime.storyboard.object3d import Object3dImpl
            return Object3dImpl(self._configuration, value)
        if tag == "Scene3d":
            return Scene3dImpl(configuration=self._configuration, value=value)
        if tag == "Sprite3d":
            from osbtk.client.runtime.storyboard.sprite3d import Sprite3dImpl
            return Sprite3dImpl(self._configuration, value)
        if tag == "Triangle3d":
            from osbtk.client.runtime.storyboard.triangle3d import Triangle3dImpl
            return Triangle3dImpl(self._configuration, value)
        raise RuntimeError(f"Unknown runtime value client: {tag}")


class Scene3dImpl(Scene3d):
    """Internal concrete `Scene3d` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, value: Any = None) -> None:
        """Creates a concrete `Scene3d` implementation sharing the runtime configuration."""
        super().__init__(value, configuration)
