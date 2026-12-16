from __future__ import annotations

from osbtk.api.scene.mesh3d_api import Mesh3dAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.scene.mesh3d import Mesh3d as Mesh3dBase


class Mesh3d(Mesh3dBase, ABC):
    """The abstract stateless osb_client `Mesh3d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Mesh3dAPI:
        """Returns the generated `Mesh3d` API client bound to the stateless bridge."""
        return Mesh3dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
