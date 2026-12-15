from __future__ import annotations

from ...api.color_api import ColorAPI
from ...client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from .._base.core.color import Color as ColorBase


class Color(ColorBase, ABC):
    """The abstract stateless osb_client `Color` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> ColorAPI:
        """Returns the generated `Color` API client bound to the stateless bridge."""
        return ColorAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
