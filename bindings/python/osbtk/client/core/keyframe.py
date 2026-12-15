from __future__ import annotations

from ...api.keyframe_api import KeyframeAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.core.keyframe import Keyframe as KeyframeBase


class Keyframe(KeyframeBase):
    """The osb_client `Keyframe` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Keyframe` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(KeyframeAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Keyframe"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Keyframe` client."""
        return isinstance(value, Keyframe)

