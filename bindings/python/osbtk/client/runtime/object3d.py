from __future__ import annotations

from ...api.object3d_api import Object3dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.object3d import Object3d as Object3dBase


class Object3d(Object3dBase):
    """The osb_client `Object3d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Object3d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Object3dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Object3d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Object3d` client."""
        return isinstance(value, Object3d)

