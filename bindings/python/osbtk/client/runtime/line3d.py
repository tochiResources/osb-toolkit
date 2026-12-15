from __future__ import annotations

from ...api.line3d_api import Line3dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.line3d import Line3d as Line3dBase


class Line3d(Line3dBase):
    """The osb_client `Line3d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Line3d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Line3dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Line3d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Line3d` client."""
        return isinstance(value, Line3d)

