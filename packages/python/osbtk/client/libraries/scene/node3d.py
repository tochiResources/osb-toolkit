from __future__ import annotations

from osbtk.api.scene.node3d_api import Node3dAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.scene.node3d import Node3d as Node3dBase


class Node3d(Node3dBase, ABC):
    """The abstract stateless osb_client `Node3d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Node3dAPI:
        """Returns the generated `Node3d` API client bound to the stateless bridge."""
        return Node3dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
