from __future__ import annotations

from ...api.beatmap_api import BeatmapAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.beatmap import Beatmap as BeatmapBase


class Beatmap(BeatmapBase):
    """The osb_client `Beatmap` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Beatmap` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(BeatmapAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Beatmap"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Beatmap` client."""
        return isinstance(value, Beatmap)

