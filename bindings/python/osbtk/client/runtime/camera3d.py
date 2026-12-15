from __future__ import annotations

from ...api.camera3d_api import Camera3dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.camera3d import Camera3d as Camera3dBase


class Camera3d(Camera3dBase):
    """The osb_client `Camera3d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Camera3d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Camera3dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Camera3d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Camera3d` client."""
        return isinstance(value, Camera3d)

