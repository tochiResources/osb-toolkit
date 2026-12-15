from __future__ import annotations

from ...api.scene3d_api import Scene3dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.scene3d import Scene3d as Scene3dBase


class Scene3d(Scene3dBase):
    """The osb_client `Scene3d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Scene3d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Scene3dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Scene3d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Scene3d` client."""
        return isinstance(value, Scene3d)

