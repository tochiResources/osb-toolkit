from __future__ import annotations

from osbtk.api.scene.triangle3d_api import Triangle3dAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.scene.triangle3d import Triangle3d as Triangle3dBase


class Triangle3d(Triangle3dBase, ABC):
    """The abstract stateless osb_client `Triangle3d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Triangle3dAPI:
        """Returns the generated `Triangle3d` API client bound to the stateless bridge."""
        return Triangle3dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
