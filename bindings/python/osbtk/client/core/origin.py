from __future__ import annotations

from ...api.origin_api import OriginAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.core.origin import Origin as OriginBase


class Origin(OriginBase):
    """The osb_client `Origin` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Origin` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(OriginAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Origin"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Origin` client."""
        return isinstance(value, Origin)

