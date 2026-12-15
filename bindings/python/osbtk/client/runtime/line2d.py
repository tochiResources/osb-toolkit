from __future__ import annotations

from ...api.line2d_api import Line2dAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.line2d import Line2d as Line2dBase


class Line2d(Line2dBase):
    """The osb_client `Line2d` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Line2d` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(Line2dAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Line2d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Line2d` client."""
        return isinstance(value, Line2d)

