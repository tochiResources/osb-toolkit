from __future__ import annotations

from ...api.helpers_api import HelpersAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.helpers import Helpers as HelpersBase


class Helpers(HelpersBase):
    """The osb_client `Helpers` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Helpers` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(HelpersAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Helpers"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Helpers` client."""
        return isinstance(value, Helpers)

