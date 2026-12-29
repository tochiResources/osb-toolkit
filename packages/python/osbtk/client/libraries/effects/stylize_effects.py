from __future__ import annotations

from osbtk.api.effects.stylize_effects_api import StylizeEffectsAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.effects.stylize_effects import StylizeEffects as StylizeEffectsBase


class StylizeEffects(StylizeEffectsBase, ABC):
    """The abstract stateless osb_client `StylizeEffects` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> StylizeEffectsAPI:
        """Returns the generated `StylizeEffects` API client bound to the stateless bridge."""
        return StylizeEffectsAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
