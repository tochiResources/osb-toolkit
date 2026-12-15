from __future__ import annotations

from ...api.easing_api import EasingAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.core.easing import Easing as EasingBase


class Easing(EasingBase):
    """The osb_client `Easing` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Easing` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(EasingAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Easing"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Easing` client."""
        return isinstance(value, Easing)

