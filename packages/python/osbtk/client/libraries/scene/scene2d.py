from __future__ import annotations

from osbtk.api.scene.scene2d_api import Scene2dAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.scene.scene2d import Scene2d as Scene2dBase


class Scene2d(Scene2dBase, ABC):
    """The abstract stateless osb_client `Scene2d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Scene2dAPI:
        """Returns the generated `Scene2d` API client bound to the stateless bridge."""
        return Scene2dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
