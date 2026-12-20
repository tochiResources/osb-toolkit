from __future__ import annotations

from osbtk.api.core.vector3_api import Vector3API
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.core.vector3 import Vector3 as Vector3Base


class Vector3(Vector3Base, ABC):
    """The abstract stateless osb_client `Vector3` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Vector3API:
        """Returns the generated `Vector3` API client bound to the stateless bridge."""
        return Vector3API(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
