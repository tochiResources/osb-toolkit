from __future__ import annotations

from ...api.optimize_api import OptimizeAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.libraries.optimize import Optimize as OptimizeBase


class Optimize(OptimizeBase):
    """The osb_client `Optimize` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Optimize` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(OptimizeAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Optimize"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Optimize` client."""
        return isinstance(value, Optimize)

