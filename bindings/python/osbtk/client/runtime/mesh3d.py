from __future__ import annotations

from ...api.mesh3d_api import Mesh3dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.mesh3d import Mesh3d as Mesh3dBase


class Mesh3d(Mesh3dBase):
    """The osb_client `Mesh3d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Mesh3d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Mesh3dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Mesh3d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Mesh3d` client."""
        return isinstance(value, Mesh3d)

