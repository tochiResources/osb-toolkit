from __future__ import annotations

from ...api.node3d_api import Node3dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.node3d import Node3d as Node3dBase


class Node3d(Node3dBase):
    """The osb_client `Node3d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Node3d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Node3dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Node3d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Node3d` client."""
        return isinstance(value, Node3d)

