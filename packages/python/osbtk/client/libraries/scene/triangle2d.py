from __future__ import annotations

from osbtk.api.scene.triangle2d_api import Triangle2dAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.scene.triangle2d import Triangle2d as Triangle2dBase


class Triangle2d(Triangle2dBase, ABC):
    """The abstract stateless osb_client `Triangle2d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Triangle2dAPI:
        """Returns the generated `Triangle2d` API client bound to the stateless bridge."""
        return Triangle2dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
