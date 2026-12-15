from __future__ import annotations

from ...api.animation_api import AnimationAPI
from ...api.sprite_api import SpriteAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.animation import Animation as AnimationBase
from .sprite import Sprite


class Animation(Sprite, AnimationBase):
    """The osb_client `Animation` client."""

    def __init__(self, api_client: Optional[ApiClient] = None, layer: int = 0, sprite: int = 0) -> None:
        """Creates a new `Animation` client."""
        lease = ClientSessions.runtime(api_client)
        AnimationBase.__init__(self, AnimationAPI(lease.api_client), SpriteAPI(lease.api_client), layer, sprite)
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Animation"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Animation` client."""
        return isinstance(value, Animation)

