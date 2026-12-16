from __future__ import annotations

from osbtk.api.scene.line3d_api import Line3dAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.scene.line3d import Line3d as Line3dBase


class Line3d(Line3dBase, ABC):
    """The abstract stateless osb_client `Line3d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Line3dAPI:
        """Returns the generated `Line3d` API client bound to the stateless bridge."""
        return Line3dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
