from __future__ import annotations

from ...api.scene2d_api import Scene2dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.scene2d import Scene2d as Scene2dBase


class Scene2d(Scene2dBase):
    """The osb_client `Scene2d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Scene2d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Scene2dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Scene2d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Scene2d` client."""
        return isinstance(value, Scene2d)

