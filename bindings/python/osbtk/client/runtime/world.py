from __future__ import annotations

from ...api.world_api import WorldAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.world import World as WorldBase


class World(WorldBase):
    """The osb_client `World` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `World` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(WorldAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "World"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `World` client."""
        return isinstance(value, World)

