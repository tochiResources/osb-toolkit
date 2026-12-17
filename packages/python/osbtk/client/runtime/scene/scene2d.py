from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.scene.scene2d_api import Scene2dAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.scene.scene2d import Scene2d as Scene2dBase


class Scene2d(Scene2dBase):
    """The osb_client `Scene2d` runtime value client. Initialize it directly or obtain it from the Generator factories."""

    def __init__(self, value: Any = None, configuration: ApiClient | None = None) -> None:
        """Creates a new `Scene2d` client."""
        if configuration is None and isinstance(value, ApiClient):
            configuration = value
            value = None
        if configuration is None:
            lease = ClientSessions.runtime(None)
            configuration = lease.api_client
        else:
            lease = None
        resolved_value = {} if value is None else value
        super().__init__(configuration, resolved_value, Scene2dAPI(configuration))
        self._configuration = configuration
        self._value = resolved_value
        self._client_lease = lease

    @property
    def value(self) -> Any:
        """Returns the bound runtime value model."""
        return self._value

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Scene2d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Scene2d` client."""
        return isinstance(value, Scene2dBase)

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        if tag == "Animation2d":
            from osbtk.client.runtime.storyboard.animation2d import Animation2dImpl
            return Animation2dImpl(self._configuration, value)
        if tag == "Camera2d":
            from osbtk.client.runtime.scene.camera2d import Camera2dImpl
            return Camera2dImpl(self._configuration, value)
        if tag == "Camera3d":
            from osbtk.client.runtime.scene.camera3d import Camera3dImpl
            return Camera3dImpl(self._configuration, value)
        if tag == "Line2d":
            from osbtk.client.runtime.storyboard.line2d import Line2dImpl
            return Line2dImpl(self._configuration, value)
        if tag == "Mesh2d":
            from osbtk.client.runtime.storyboard.mesh2d import Mesh2dImpl
            return Mesh2dImpl(self._configuration, value)
        if tag == "Node2d":
            from osbtk.client.runtime.storyboard.node2d import Node2dImpl
            return Node2dImpl(self._configuration, value)
        if tag == "Object2d":
            from osbtk.client.runtime.storyboard.object2d import Object2dImpl
            return Object2dImpl(self._configuration, value)
        if tag == "Scene2d":
            return Scene2dImpl(configuration=self._configuration, value=value)
        if tag == "Sprite2d":
            from osbtk.client.runtime.storyboard.sprite2d import Sprite2dImpl
            return Sprite2dImpl(self._configuration, value)
        if tag == "Triangle2d":
            from osbtk.client.runtime.storyboard.triangle2d import Triangle2dImpl
            return Triangle2dImpl(self._configuration, value)
        raise RuntimeError(f"Unknown runtime value client: {tag}")


class Scene2dImpl(Scene2d):
    """Internal concrete `Scene2d` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, value: Any = None) -> None:
        """Creates a concrete `Scene2d` implementation sharing the runtime configuration."""
        super().__init__(value, configuration)
