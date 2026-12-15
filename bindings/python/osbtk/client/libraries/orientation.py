from __future__ import annotations

from ...api.orientation_api import OrientationAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.libraries.orientation import Orientation as OrientationBase


class Orientation(OrientationBase):
    """The osb_client `Orientation` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Orientation` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(OrientationAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Orientation"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Orientation` client."""
        return isinstance(value, Orientation)

