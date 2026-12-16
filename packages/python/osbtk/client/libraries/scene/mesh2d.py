from __future__ import annotations

from osbtk.api.scene.mesh2d_api import Mesh2dAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.scene.mesh2d import Mesh2d as Mesh2dBase


class Mesh2d(Mesh2dBase, ABC):
    """The abstract stateless osb_client `Mesh2d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Mesh2dAPI:
        """Returns the generated `Mesh2d` API client bound to the stateless bridge."""
        return Mesh2dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
