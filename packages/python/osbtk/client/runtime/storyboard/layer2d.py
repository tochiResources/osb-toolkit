from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.storyboard.layer2d_api import Layer2dAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.storyboard.layer2d import Layer2d as Layer2dBase


class Layer2d(Layer2dBase):
    """The osb_client `Layer2d` runtime value client. Initialize it directly or obtain it from the Generator factories."""

    def __init__(self, value: Any = None, configuration: ApiClient | None = None) -> None:
        """Creates a new `Layer2d` client."""
        if configuration is None and isinstance(value, ApiClient):
            configuration = value
            value = None
        if configuration is None:
            lease = ClientSessions.runtime(None)
            configuration = lease.api_client
        else:
            lease = None
        resolved_value = {} if value is None else value
        super().__init__(configuration, resolved_value, Layer2dAPI(configuration))
        self._configuration = configuration
        self._value = resolved_value
        self._client_lease = lease

    @property
    def value(self) -> Any:
        """Returns the bound runtime value model."""
        return self._value

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Layer2d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Layer2d` client."""
        return isinstance(value, Layer2dBase)

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        if tag == "Animation2d":
            from osbtk.client.runtime.storyboard.animation2d import Animation2dImpl
            return Animation2dImpl(self._configuration, value)
        if tag == "Layer2d":
            return Layer2dImpl(configuration=self._configuration, value=value)
        if tag == "Line2d":
            from osbtk.client.runtime.storyboard.line2d import Line2dImpl
            return Line2dImpl(self._configuration, value)
        if tag == "Mesh2d":
            from osbtk.client.runtime.storyboard.mesh2d import Mesh2dImpl
            return Mesh2dImpl(self._configuration, value)
        if tag == "Node2d":
            from osbtk.client.runtime.storyboard.node2d import Node2dImpl
            return Node2dImpl(self._configuration, value)
        if tag == "Sprite2d":
            from osbtk.client.runtime.storyboard.sprite2d import Sprite2dImpl
            return Sprite2dImpl(self._configuration, value)
        if tag == "Triangle2d":
            from osbtk.client.runtime.storyboard.triangle2d import Triangle2dImpl
            return Triangle2dImpl(self._configuration, value)
        raise RuntimeError(f"Unknown runtime value client: {tag}")


class Layer2dImpl(Layer2d):
    """Internal concrete `Layer2d` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, value: Any = None) -> None:
        """Creates a concrete `Layer2d` implementation sharing the runtime configuration."""
        super().__init__(value, configuration)
