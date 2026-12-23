from __future__ import annotations

from osbtk.api.effects.paint_effects_api import PaintEffectsAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.effects.paint_effects import PaintEffects as PaintEffectsBase


class PaintEffects(PaintEffectsBase, ABC):
    """The abstract stateless osb_client `PaintEffects` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> PaintEffectsAPI:
        """Returns the generated `PaintEffects` API client bound to the stateless bridge."""
        return PaintEffectsAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
