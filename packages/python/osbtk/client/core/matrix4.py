from __future__ import annotations

from osbtk.api.core.matrix4_api import Matrix4API
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.core.matrix4 import Matrix4 as Matrix4Base


class Matrix4(Matrix4Base, ABC):
    """The abstract stateless osb_client `Matrix4` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> Matrix4API:
        """Returns the generated `Matrix4` API client bound to the stateless bridge."""
        return Matrix4API(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
