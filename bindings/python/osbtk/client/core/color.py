from __future__ import annotations

from ...api.color_api import ColorAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.core.color import Color as ColorBase


class Color(ColorBase):
    """The osb_client `Color` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Color` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(ColorAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Color"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Color` client."""
        return isinstance(value, Color)

