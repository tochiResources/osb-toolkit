from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.storyboard.animation_api import AnimationAPI
from osbtk.api.storyboard.sprite_api import SpriteAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.storyboard.animation import Animation as AnimationBase
from osbtk.client.runtime.storyboard.sprite import Sprite


class Animation(Sprite, AnimationBase):
    """The abstract osb_client `Animation` client. Obtain an instance from the Generator or another runtime factory; it cannot be initialized explicitly."""

    def __init__(self, configuration: ApiClient, api: AnimationAPI, sprites: SpriteAPI, layer: int, sprite: int) -> None:
        """Creates a new `Animation` client."""
        lease = ClientSessions.runtime(configuration)
        AnimationBase.__init__(self, configuration, api, sprites, layer, sprite)
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Animation"

    @staticmethod
    @abstractmethod
    def _runtime_client_marker() -> None:
        """Marks this runtime client as abstract so it cannot be initialized explicitly."""

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Animation` client."""
        return isinstance(value, AnimationBase)


class AnimationImpl(Animation):
    """Internal concrete `Animation` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, layer: int, sprite: int) -> None:
        """Creates a concrete `Animation` implementation sharing the runtime configuration."""
        super().__init__(configuration, AnimationAPI(configuration), SpriteAPI(configuration), layer, sprite)

    @staticmethod
    def _runtime_client_marker() -> None:
        """Concrete implementation of the runtime client marker."""
        return None
