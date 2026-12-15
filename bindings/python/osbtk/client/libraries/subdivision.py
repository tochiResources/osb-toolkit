from __future__ import annotations

from ...api.subdivision_api import SubdivisionAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.libraries.subdivision import Subdivision as SubdivisionBase


class Subdivision(SubdivisionBase):
    """The osb_client `Subdivision` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Subdivision` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(SubdivisionAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Subdivision"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Subdivision` client."""
        return isinstance(value, Subdivision)

