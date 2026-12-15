from __future__ import annotations

from ...api.mesh2d_api import Mesh2dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.mesh2d import Mesh2d as Mesh2dBase


class Mesh2d(Mesh2dBase):
    """The osb_client `Mesh2d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Mesh2d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Mesh2dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Mesh2d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Mesh2d` client."""
        return isinstance(value, Mesh2d)

