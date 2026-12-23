from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.scene.world_api import WorldAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.scene.world import World as WorldBase
from osbtk.client.runtime.storyboard.effect_layer import EffectLayer, EffectLayerImpl


class World(WorldBase):
    """The osb_client `World` runtime value client. Initialize it directly or obtain it from the Generator factories."""

    def __init__(self, value: Any = None, configuration: ApiClient | None = None) -> None:
        """Creates a new `World` client."""
        if configuration is None and isinstance(value, ApiClient):
            configuration = value
            value = None
        if configuration is None:
            lease = ClientSessions.runtime(None)
            configuration = lease.api_client
        else:
            lease = None
        resolved_value = {} if value is None else value
        super().__init__(configuration, resolved_value, WorldAPI(configuration))
        self._configuration = configuration
        self._value = resolved_value
        self._client_lease = lease

    @property
    def value(self) -> Any:
        """Returns the bound runtime value model."""
        return self._value

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "World"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `World` client."""
        return isinstance(value, WorldBase)

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        if tag == "EffectLayer2d":
            from osbtk.client.runtime.storyboard.effect_layer2d import EffectLayer2dImpl
            return EffectLayer2dImpl(self._configuration, value)
        if tag == "EffectLayer3d":
            from osbtk.client.runtime.storyboard.effect_layer3d import EffectLayer3dImpl
            return EffectLayer3dImpl(self._configuration, value)
        if tag == "Layer2d":
            from osbtk.client.runtime.storyboard.layer2d import Layer2dImpl
            return Layer2dImpl(self._configuration, value)
        if tag == "Layer3d":
            from osbtk.client.runtime.storyboard.layer3d import Layer3dImpl
            return Layer3dImpl(self._configuration, value)
        if tag == "World":
            return WorldImpl(configuration=self._configuration, value=value)
        raise RuntimeError(f"Unknown runtime value client: {tag}")

    def _create_effect_layer_client(self, handle: int) -> EffectLayer:
        """Creates the public effect-layer client for a layer handle."""
        return EffectLayerImpl(self._configuration, handle)


class WorldImpl(World):
    """Internal concrete `World` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, value: Any = None) -> None:
        """Creates a concrete `World` implementation sharing the runtime configuration."""
        super().__init__(value, configuration)
