from __future__ import annotations

from osbtk.api.curve.curve_api import CurveAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.core.curve.curve import Curve as CurveBase


class Curve(CurveBase, ABC):
    """The abstract stateless osb_client `Curve` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> CurveAPI:
        """Returns the generated `Curve` API client bound to the stateless bridge."""
        return CurveAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
