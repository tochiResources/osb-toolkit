from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.beatmap.control_point_api import ControlPointAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.beatmap.control_point import ControlPoint as ControlPointBase


class ControlPoint(ControlPointBase):
    """The osb_client `ControlPoint` runtime value client. Initialize it directly or obtain it from the Generator factories."""

    def __init__(self, value: Any = None, configuration: ApiClient | None = None) -> None:
        """Creates a new `ControlPoint` client."""
        if configuration is None and isinstance(value, ApiClient):
            configuration = value
            value = None
        if configuration is None:
            lease = ClientSessions.runtime(None)
            configuration = lease.api_client
        else:
            lease = None
        resolved_value = {} if value is None else value
        super().__init__(configuration, resolved_value, ControlPointAPI(configuration))
        self._configuration = configuration
        self._value = resolved_value
        self._client_lease = lease

    @property
    def value(self) -> Any:
        """Returns the bound runtime value model."""
        return self._value

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "ControlPoint"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `ControlPoint` client."""
        return isinstance(value, ControlPointBase)

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        if tag == "ControlPoint":
            return ControlPointImpl(configuration=self._configuration, value=value)
        raise RuntimeError(f"Unknown runtime value client: {tag}")


class ControlPointImpl(ControlPoint):
    """Internal concrete `ControlPoint` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, value: Any = None) -> None:
        """Creates a concrete `ControlPoint` implementation sharing the runtime configuration."""
        super().__init__(value, configuration)
