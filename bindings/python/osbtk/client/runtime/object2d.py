from __future__ import annotations

from ...api.object2d_api import Object2dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.object2d import Object2d as Object2dBase


class Object2d(Object2dBase):
    """The osb_client `Object2d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Object2d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Object2dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Object2d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Object2d` client."""
        return isinstance(value, Object2d)

