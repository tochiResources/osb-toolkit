from __future__ import annotations

from osbtk.api.core.vector2_api import Vector2API
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.core.vector2 import Vector2 as Vector2Base


class Vector2(Vector2Base, ABC):
    """The abstract stateless osb_client `Vector2` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Vector2API:
        """Returns the generated `Vector2` API client bound to the stateless bridge."""
        return Vector2API(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
