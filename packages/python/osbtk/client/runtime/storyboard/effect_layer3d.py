from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.storyboard.effect_layer3d_api import EffectLayer3dAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.storyboard.effect_layer3d import EffectLayer3d as EffectLayer3dBase


class EffectLayer3d(EffectLayer3dBase):
    """The osb_client `EffectLayer3d` runtime value client. Initialize it directly or obtain it from the Generator factories."""

    def __init__(self, value: Any = None, configuration: ApiClient | None = None) -> None:
        """Creates a new `EffectLayer3d` client."""
        if configuration is None and isinstance(value, ApiClient):
            configuration = value
            value = None
        if configuration is None:
            lease = ClientSessions.runtime(None)
            configuration = lease.api_client
        else:
            lease = None
        resolved_value = {} if value is None else value
        super().__init__(configuration, resolved_value, EffectLayer3dAPI(configuration))
        self._configuration = configuration
        self._value = resolved_value
        self._client_lease = lease

    @property
    def value(self) -> Any:
        """Returns the bound runtime value model."""
        return self._value

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "EffectLayer3d"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `EffectLayer3d` client."""
        return isinstance(value, EffectLayer3dBase)

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        if tag == "Animation3d":
            from osbtk.client.runtime.storyboard.animation3d import Animation3dImpl
            return Animation3dImpl(self._configuration, value)
        if tag == "EffectLayer3d":
            return EffectLayer3dImpl(configuration=self._configuration, value=value)
        if tag == "Line3d":
            from osbtk.client.runtime.storyboard.line3d import Line3dImpl
            return Line3dImpl(self._configuration, value)
        if tag == "Mesh3d":
            from osbtk.client.runtime.storyboard.mesh3d import Mesh3dImpl
            return Mesh3dImpl(self._configuration, value)
        if tag == "Node3d":
            from osbtk.client.runtime.storyboard.node3d import Node3dImpl
            return Node3dImpl(self._configuration, value)
        if tag == "Sprite3d":
            from osbtk.client.runtime.storyboard.sprite3d import Sprite3dImpl
            return Sprite3dImpl(self._configuration, value)
        if tag == "Triangle3d":
            from osbtk.client.runtime.storyboard.triangle3d import Triangle3dImpl
            return Triangle3dImpl(self._configuration, value)
        raise RuntimeError(f"Unknown runtime value client: {tag}")


class EffectLayer3dImpl(EffectLayer3d):
    """Internal concrete `EffectLayer3d` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, value: Any = None) -> None:
        """Creates a concrete `EffectLayer3d` implementation sharing the runtime configuration."""
        super().__init__(value, configuration)
