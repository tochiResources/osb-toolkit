from __future__ import annotations

from osbtk.api.scene.node2d_api import Node2dAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.scene.node2d import Node2d as Node2dBase


class Node2d(Node2dBase, ABC):
    """The abstract stateless osb_client `Node2d` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Node2dAPI:
        """Returns the generated `Node2d` API client bound to the stateless bridge."""
        return Node2dAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
