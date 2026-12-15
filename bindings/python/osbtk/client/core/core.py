from __future__ import annotations

from ...api.core_api import CoreAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.core.core import Core as CoreBase


class Core(CoreBase):
    """The osb_client `Core` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Core` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(CoreAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Core"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Core` client."""
        return isinstance(value, Core)

