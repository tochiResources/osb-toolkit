from __future__ import annotations

from ...api.control_point_api import ControlPointAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.control_point import ControlPoint as ControlPointBase


class ControlPoint(ControlPointBase):
    """The osb_client `ControlPoint` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `ControlPoint` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(ControlPointAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "ControlPoint"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `ControlPoint` client."""
        return isinstance(value, ControlPoint)

