from __future__ import annotations

from osbtk.api.effects.noise_grain_effects_api import NoiseGrainEffectsAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.effects.noise_grain_effects import NoiseGrainEffects as NoiseGrainEffectsBase


class NoiseGrainEffects(NoiseGrainEffectsBase, ABC):
    """The abstract stateless osb_client `NoiseGrainEffects` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> NoiseGrainEffectsAPI:
        """Returns the generated `NoiseGrainEffects` API client bound to the stateless bridge."""
        return NoiseGrainEffectsAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
