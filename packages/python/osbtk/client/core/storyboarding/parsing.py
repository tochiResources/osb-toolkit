from __future__ import annotations

from osbtk.api.storyboarding.parsing_api import ParsingAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.core.storyboarding.parsing import Parsing as ParsingBase


class Parsing(ParsingBase, ABC):
    """The abstract stateless osb_client `Parsing` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> ParsingAPI:
        """Returns the generated `Parsing` API client bound to the stateless bridge."""
        return ParsingAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
