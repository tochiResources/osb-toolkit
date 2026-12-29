from __future__ import annotations

from osbtk.api.effects.blur_sharpen_effects_api import BlurSharpenEffectsAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.effects.blur_sharpen_effects import BlurSharpenEffects as BlurSharpenEffectsBase


class BlurSharpenEffects(BlurSharpenEffectsBase, ABC):
    """The abstract stateless osb_client `BlurSharpenEffects` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> BlurSharpenEffectsAPI:
        """Returns the generated `BlurSharpenEffects` API client bound to the stateless bridge."""
        return BlurSharpenEffectsAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
