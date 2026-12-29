from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.storyboard.animation2d_api import Animation2dAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.storyboard.animation2d import Animation2d as Animation2dBase


class Animation2d(Animation2dBase):
    """The osb_client `Animation2d` runtime value client. Initialize it directly or obtain it from the Generator factories."""

    def __init__(self, value: Any = None, configuration: ApiClient | None = None) -> None:
        """Creates a new `Animation2d` client."""
        if configuration is None and isinstance(value, ApiClient):
            configuration = value
            value = None
        if configuration is None:
            lease = ClientSessions.runtime(None)
            configuration = lease.api_client
        else:
            lease = None
        resolved_value = {} if value is None else value
        super().__init__(configuration, resolved_value, Animation2dAPI(configuration))
        self._configuration = configuration
        self._value = resolved_value
        self._client_lease = lease

    @property
    def value(self) -> Any:
        """Returns the bound runtime value model."""
        return self._value

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Animation2d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Animation2d` client."""
        return isinstance(value, Animation2dBase)

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        if tag == "Animation2d":
            return Animation2dImpl(configuration=self._configuration, value=value)
        if tag == "Node2d":
            from osbtk.client.runtime.storyboard.node2d import Node2dImpl
            return Node2dImpl(self._configuration, value)
        if tag == "Object2d":
            from osbtk.client.runtime.storyboard.object2d import Object2dImpl
            return Object2dImpl(self._configuration, value)
        raise RuntimeError(f"Unknown runtime value client: {tag}")


class Animation2dImpl(Animation2d):
    """Internal concrete `Animation2d` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, value: Any = None) -> None:
        """Creates a concrete `Animation2d` implementation sharing the runtime configuration."""
        super().__init__(value, configuration)
