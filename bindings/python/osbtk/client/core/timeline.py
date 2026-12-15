from __future__ import annotations

from ...api.timeline_api import TimelineAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.core.timeline import Timeline as TimelineBase


class Timeline(TimelineBase):
    """The osb_client `Timeline` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Timeline` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(TimelineAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Timeline"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Timeline` client."""
        return isinstance(value, Timeline)

