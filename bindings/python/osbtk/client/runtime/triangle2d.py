from __future__ import annotations

from ...api.triangle2d_api import Triangle2dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.triangle2d import Triangle2d as Triangle2dBase


class Triangle2d(Triangle2dBase):
    """The osb_client `Triangle2d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Triangle2d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Triangle2dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Triangle2d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Triangle2d` client."""
        return isinstance(value, Triangle2d)

