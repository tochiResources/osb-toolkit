from __future__ import annotations

from osbtk.api.effects.expression_controls_effects_api import ExpressionControlsEffectsAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.effects.expression_controls_effects import ExpressionControlsEffects as ExpressionControlsEffectsBase


class ExpressionControlsEffects(ExpressionControlsEffectsBase, ABC):
    """The abstract stateless osb_client `ExpressionControlsEffects` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> ExpressionControlsEffectsAPI:
        """Returns the generated `ExpressionControlsEffects` API client bound to the stateless bridge."""
        return ExpressionControlsEffectsAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
