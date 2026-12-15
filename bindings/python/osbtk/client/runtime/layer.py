from __future__ import annotations

from ...api.layer_api import LayerAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.layer import Layer as LayerBase
from .animation import Animation
from .group import Group
from .sample import Sample
from .sprite import Sprite


class Layer(LayerBase):
    """The osb_client `Layer` client."""

    def __init__(self, api_client: Optional[ApiClient] = None, handle: int = 0) -> None:
        """Creates a new `Layer` client."""
        lease = ClientSessions.runtime(api_client)
        super().__init__(LayerAPI(lease.api_client), handle)
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Layer"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Layer` client."""
        return isinstance(value, Layer)

    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:
        """Creates the public sprite client for a layer/sprite handle pair."""
        return Sprite(self._configuration, layer, sprite)

    def _create_animation_client(self, layer: int, sprite: int) -> Animation:
        """Creates the public animation client for a layer/sprite handle pair."""
        return Animation(self._configuration, layer, sprite)

    def _create_sample_client(self, layer: int, sample: int) -> Sample:
        """Creates the public sample client for a layer/sample handle pair."""
        return Sample(self._configuration, layer, sample)

    def _create_group_client(self, handle: int) -> Group:
        """Creates the public group client for a child group handle."""
        return Group(self._configuration, handle)

