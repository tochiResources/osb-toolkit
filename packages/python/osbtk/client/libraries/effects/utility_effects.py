from __future__ import annotations

from osbtk.api.effects.utility_effects_api import UtilityEffectsAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.effects.utility_effects import UtilityEffects as UtilityEffectsBase


class UtilityEffects(UtilityEffectsBase, ABC):
    """The abstract stateless osb_client `UtilityEffects` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> UtilityEffectsAPI:
        """Returns the generated `UtilityEffects` API client bound to the stateless bridge."""
        return UtilityEffectsAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
