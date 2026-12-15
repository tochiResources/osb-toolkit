from __future__ import annotations

from ...api.loop_api import LoopAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.libraries.loop import Loop as LoopBase


class Loop(LoopBase):
    """The osb_client `Loop` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Loop` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(LoopAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Loop"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Loop` client."""
        return isinstance(value, Loop)

