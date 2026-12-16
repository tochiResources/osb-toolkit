from __future__ import annotations

from osbtk.api.scene.camera2d_api import Camera2dAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.scene.camera2d import Camera2d as Camera2dBase


class Camera2d(Camera2dBase, ABC):
    """The abstract stateless osb_client `Camera2d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Camera2dAPI:
        """Returns the generated `Camera2d` API client bound to the stateless bridge."""
        return Camera2dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
