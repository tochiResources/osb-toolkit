from __future__ import annotations

from ...api.parsing_api import ParsingAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.core.parsing import Parsing as ParsingBase


class Parsing(ParsingBase):
    """The osb_client `Parsing` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Parsing` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(ParsingAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Parsing"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Parsing` client."""
        return isinstance(value, Parsing)

