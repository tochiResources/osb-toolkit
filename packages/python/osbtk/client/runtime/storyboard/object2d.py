from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.storyboard.object2d_api import Object2dAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.storyboard.object2d import Object2d as Object2dBase


class Object2d(Object2dBase):
    """The osb_client `Object2d` runtime value client. Initialize it directly or obtain it from the Generator factories."""

    def __init__(self, value: Any = None, configuration: ApiClient | None = None) -> None:
        """Creates a new `Object2d` client."""
        if configuration is None and isinstance(value, ApiClient):
            configuration = value
            value = None
        if configuration is None:
            lease = ClientSessions.runtime(None)
            configuration = lease.api_client
        else:
            lease = None
        resolved_value = {} if value is None else value
        super().__init__(configuration, resolved_value, Object2dAPI(configuration))
        self._configuration = configuration
        self._value = resolved_value
        self._client_lease = lease

    @property
    def value(self) -> Any:
        """Returns the bound runtime value model."""
        return self._value

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Object2d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Object2d` client."""
        return isinstance(value, Object2dBase)

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        if tag == "Node2d":
            from osbtk.client.runtime.storyboard.node2d import Node2dImpl
            return Node2dImpl(self._configuration, value)
        if tag == "Object2d":
            return Object2dImpl(configuration=self._configuration, value=value)
        raise RuntimeError(f"Unknown runtime value client: {tag}")


class Object2dImpl(Object2d):
    """Internal concrete `Object2d` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, value: Any = None) -> None:
        """Creates a concrete `Object2d` implementation sharing the runtime configuration."""
        super().__init__(value, configuration)
