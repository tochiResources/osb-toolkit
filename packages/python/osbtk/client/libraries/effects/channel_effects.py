from __future__ import annotations

from osbtk.api.effects.channel_effects_api import ChannelEffectsAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.effects.channel_effects import ChannelEffects as ChannelEffectsBase


class ChannelEffects(ChannelEffectsBase, ABC):
    """The abstract stateless osb_client `ChannelEffects` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> ChannelEffectsAPI:
        """Returns the generated `ChannelEffects` API client bound to the stateless bridge."""
        return ChannelEffectsAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
