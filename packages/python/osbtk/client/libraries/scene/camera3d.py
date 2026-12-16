from __future__ import annotations

from osbtk.api.scene.camera3d_api import Camera3dAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.scene.camera3d import Camera3d as Camera3dBase


class Camera3d(Camera3dBase, ABC):
    """The abstract stateless osb_client `Camera3d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Camera3dAPI:
        """Returns the generated `Camera3d` API client bound to the stateless bridge."""
        return Camera3dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
