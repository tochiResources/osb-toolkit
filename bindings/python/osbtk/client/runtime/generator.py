from __future__ import annotations

from ...api.generator_api import GeneratorAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.generator import Generator as GeneratorBase
from .group import Group
from .layer import Layer
from .sprite import Sprite


class Generator(GeneratorBase):
    """The osb_client `Generator` client."""

    def __init__(self, client_or_width: Any = None, height: float = 480.0, *, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Generator` client."""
        if isinstance(client_or_width, (int, float)) and not isinstance(client_or_width, bool):
            width = float(client_or_width)
            height = float(height)
        elif client_or_width is not None:
            api_client = client_or_width
            width = 640.0
            height = 480.0
        else:
            width = 640.0
            height = float(height)
        lease = ClientSessions.runtime(api_client, width, height)
        super().__init__(GeneratorAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Generator"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Generator` client."""
        return isinstance(value, Generator)

    def _create_layer_client(self, handle: int) -> Layer:
        """Creates the public layer client for a layer handle."""
        return Layer(self._configuration, handle)

    def _create_group_client(self, handle: int) -> Group:
        """Creates the public group client for a layer handle."""
        return Group(self._configuration, handle)

    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:
        """Creates the public sprite client for a layer/sprite handle pair."""
        return Sprite(self._configuration, layer, sprite)

