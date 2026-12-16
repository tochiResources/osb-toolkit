from __future__ import annotations

from osbtk.api.media.media_api import MediaAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.media.media import Media as MediaBase


class Media(MediaBase, ABC):
    """The abstract stateless osb_client `Media` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> MediaAPI:
        """Returns the generated `Media` API client bound to the stateless bridge."""
        return MediaAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
