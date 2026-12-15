from __future__ import annotations

from ...api.timeline_context_api import TimelineContextAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.timeline_context import TimelineContext as TimelineContextBase


class TimelineContext(TimelineContextBase):
    """The osb_client `TimelineContext` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `TimelineContext` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(TimelineContextAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "TimelineContext"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `TimelineContext` client."""
        return isinstance(value, TimelineContext)

