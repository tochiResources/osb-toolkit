from __future__ import annotations

from osbtk.api.effects.three_d_channel_effects_api import ThreeDChannelEffectsAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.effects.three_d_channel_effects import ThreeDChannelEffects as ThreeDChannelEffectsBase


class ThreeDChannelEffects(ThreeDChannelEffectsBase, ABC):
    """The abstract stateless osb_client `ThreeDChannelEffects` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> ThreeDChannelEffectsAPI:
        """Returns the generated `ThreeDChannelEffects` API client bound to the stateless bridge."""
        return ThreeDChannelEffectsAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
