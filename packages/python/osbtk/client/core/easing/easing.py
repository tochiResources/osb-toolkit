from __future__ import annotations

from osbtk.api.easing.easing_api import EasingAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.core.easing.easing import Easing as EasingBase


class Easing(EasingBase, ABC):
    """The abstract stateless osb_client `Easing` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> EasingAPI:
        """Returns the generated `Easing` API client bound to the stateless bridge."""
        return EasingAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
