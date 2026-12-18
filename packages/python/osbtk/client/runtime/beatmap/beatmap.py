from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.beatmap.beatmap_api import BeatmapAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.beatmap.beatmap import Beatmap as BeatmapBase


class Beatmap(BeatmapBase):
    """The osb_client `Beatmap` runtime value client. Initialize it directly or obtain it from the Generator factories."""

    def __init__(self, value: Any = None, configuration: ApiClient | None = None) -> None:
        """Creates a new `Beatmap` client."""
        if configuration is None and isinstance(value, ApiClient):
            configuration = value
            value = None
        if configuration is None:
            lease = ClientSessions.runtime(None)
            configuration = lease.api_client
        else:
            lease = None
        resolved_value = {} if value is None else value
        super().__init__(configuration, resolved_value, BeatmapAPI(configuration))
        self._configuration = configuration
        self._value = resolved_value
        self._client_lease = lease

    @property
    def value(self) -> Any:
        """Returns the bound runtime value model."""
        return self._value

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Beatmap"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Beatmap` client."""
        return isinstance(value, BeatmapBase)

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        if tag == "Beatmap":
            return BeatmapImpl(configuration=self._configuration, value=value)
        if tag == "ControlPoint":
            from osbtk.client.runtime.beatmap.control_point import ControlPointImpl
            return ControlPointImpl(self._configuration, value)
        raise RuntimeError(f"Unknown runtime value client: {tag}")


class BeatmapImpl(Beatmap):
    """Internal concrete `Beatmap` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, value: Any = None) -> None:
        """Creates a concrete `Beatmap` implementation sharing the runtime configuration."""
        super().__init__(value, configuration)
