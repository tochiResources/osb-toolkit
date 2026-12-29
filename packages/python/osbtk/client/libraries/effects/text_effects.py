from __future__ import annotations

from osbtk.api.effects.text_effects_api import TextEffectsAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.effects.text_effects import TextEffects as TextEffectsBase


class TextEffects(TextEffectsBase, ABC):
    """The abstract stateless osb_client `TextEffects` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> TextEffectsAPI:
        """Returns the generated `TextEffects` API client bound to the stateless bridge."""
        return TextEffectsAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
