from __future__ import annotations

from ...api.curve_api import CurveAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.core.curve import Curve as CurveBase


class Curve(CurveBase):
    """The osb_client `Curve` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Curve` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(CurveAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Curve"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Curve` client."""
        return isinstance(value, Curve)

