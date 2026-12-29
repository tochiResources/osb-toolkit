from __future__ import annotations

from osbtk.api.effects.simulation_effects_api import SimulationEffectsAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.effects.simulation_effects import SimulationEffects as SimulationEffectsBase


class SimulationEffects(SimulationEffectsBase, ABC):
    """The abstract stateless osb_client `SimulationEffects` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> SimulationEffectsAPI:
        """Returns the generated `SimulationEffects` API client bound to the stateless bridge."""
        return SimulationEffectsAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
