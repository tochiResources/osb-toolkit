from __future__ import annotations

from ...api.procedural_api import ProceduralAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.libraries.procedural import Procedural as ProceduralBase


class Procedural(ProceduralBase):
    """The osb_client `Procedural` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Procedural` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(ProceduralAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Procedural"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Procedural` client."""
        return isinstance(value, Procedural)

