from __future__ import annotations

from ...api.camera2d_api import Camera2dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.camera2d import Camera2d as Camera2dBase


class Camera2d(Camera2dBase):
    """The osb_client `Camera2d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Camera2d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Camera2dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Camera2d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Camera2d` client."""
        return isinstance(value, Camera2d)

