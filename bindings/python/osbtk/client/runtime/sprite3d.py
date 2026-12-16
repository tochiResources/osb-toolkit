from __future__ import annotations

from ...api.object3d_api import Object3dAPI
from ...client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from .._base.runtime.sprite3d import Sprite3d as Sprite3dBase


class Sprite3d(Sprite3dBase, ABC):
    """The abstract stateless osb_client `Sprite3d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Object3dAPI:
        """Returns the generated `Object3d` API client bound to the stateless bridge."""
        return Object3dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
