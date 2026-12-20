from __future__ import annotations

from osbtk.api.storyboarding.storyboard_field_api import StoryboardFieldAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.core.storyboarding.storyboard_field import StoryboardField as StoryboardFieldBase


class StoryboardField(StoryboardFieldBase, ABC):
    """The abstract stateless osb_client `StoryboardField` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> StoryboardFieldAPI:
        """Returns the generated `StoryboardField` API client bound to the stateless bridge."""
        return StoryboardFieldAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
