from __future__ import annotations

from osbtk.api.core.vector4_api import Vector4API
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.core.vector4 import Vector4 as Vector4Base


class Vector4(Vector4Base, ABC):
    """The abstract stateless osb_client `Vector4` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Vector4API:
        """Returns the generated `Vector4` API client bound to the stateless bridge."""
        return Vector4API(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
