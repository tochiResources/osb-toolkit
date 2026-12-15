from __future__ import annotations

from ...api.diagnostics_api import DiagnosticsAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.libraries.diagnostics import Diagnostics as DiagnosticsBase


class Diagnostics(DiagnosticsBase):
    """The osb_client `Diagnostics` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Diagnostics` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(DiagnosticsAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Diagnostics"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Diagnostics` client."""
        return isinstance(value, Diagnostics)

