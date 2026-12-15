from __future__ import annotations

from ...api.text_api import TextAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.libraries.text import Text as TextBase


class Text(TextBase):
    """The osb_client `Text` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Text` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(TextAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Text"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Text` client."""
        return isinstance(value, Text)

