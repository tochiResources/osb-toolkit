from __future__ import annotations

from osbtk.api.scene.line2d_api import Line2dAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.scene.line2d import Line2d as Line2dBase


class Line2d(Line2dBase, ABC):
    """The abstract stateless osb_client `Line2d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Line2dAPI:
        """Returns the generated `Line2d` API client bound to the stateless bridge."""
        return Line2dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
