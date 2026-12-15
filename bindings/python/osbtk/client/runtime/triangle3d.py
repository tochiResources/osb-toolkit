from __future__ import annotations

from ...api.triangle3d_api import Triangle3dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.triangle3d import Triangle3d as Triangle3dBase


class Triangle3d(Triangle3dBase):
    """The osb_client `Triangle3d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Triangle3d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Triangle3dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Triangle3d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Triangle3d` client."""
        return isinstance(value, Triangle3d)

