from __future__ import annotations

from abc import ABC, abstractmethod
from ...api.sprite_api import SpriteAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.sprite import Sprite as SpriteBase


class Sprite(SpriteBase):
    """The abstract osb_client `Sprite` client. Obtain an instance from the Generator or another runtime factory; it cannot be initialized explicitly."""

    def __init__(self, api_client: Optional[ApiClient] = None, layer: int = 0, sprite: int = 0) -> None:
        """Creates a new `Sprite` client."""
        lease = ClientSessions.runtime(api_client)
        super().__init__(SpriteAPI(lease.api_client), layer, sprite)
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Sprite"

    @staticmethod
    @abstractmethod
    def _runtime_client_marker() -> None:
        """Marks this runtime client as abstract so it cannot be initialized explicitly."""

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Sprite` client."""
        return isinstance(value, SpriteBase)


class SpriteImpl(Sprite):
    """Internal concrete `Sprite` implementation returned by the runtime factories."""

    @staticmethod
    def _runtime_client_marker() -> None:
        """Concrete implementation of the runtime client marker."""
        return None
