from __future__ import annotations

from ...api.node2d_api import Node2dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.node2d import Node2d as Node2dBase


class Node2d(Node2dBase):
    """The osb_client `Node2d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Node2d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Node2dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Node2d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Node2d` client."""
        return isinstance(value, Node2d)

