from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.storyboard.effect_layer_api import EffectLayerAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.storyboard.effect_layer import EffectLayer as EffectLayerBase
from osbtk.client.runtime.storyboard.animation import Animation, AnimationImpl
from osbtk.client.runtime.storyboard.group import Group, GroupImpl
from osbtk.client.runtime.storyboard.sample import Sample, SampleImpl
from osbtk.client.runtime.storyboard.sprite import Sprite, SpriteImpl


class EffectLayer(EffectLayerBase):
    """The abstract osb_client `EffectLayer` client. Obtain an instance from the Generator or another runtime factory; it cannot be initialized explicitly."""

    def __init__(self, configuration: ApiClient, api: EffectLayerAPI, handle: int) -> None:
        """Creates a new `EffectLayer` client."""
        lease = ClientSessions.runtime(configuration)
        super().__init__(configuration, api, handle)
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "EffectLayer"

    @staticmethod
    @abstractmethod
    def _runtime_client_marker() -> None:
        """Marks this runtime client as abstract so it cannot be initialized explicitly."""

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `EffectLayer` client."""
        return isinstance(value, EffectLayerBase)

    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:
        """Creates the public sprite client for a layer/sprite handle pair."""
        return SpriteImpl(self._configuration, layer, sprite)

    def _create_animation_client(self, layer: int, sprite: int) -> Animation:
        """Creates the public animation client for a layer/sprite handle pair."""
        return AnimationImpl(self._configuration, layer, sprite)

    def _create_sample_client(self, layer: int, sample: int) -> Sample:
        """Creates the public sample client for a layer/sample handle pair."""
        return SampleImpl(self._configuration, layer, sample)

    def _create_group_client(self, handle: int) -> Group:
        """Creates the public group client for a child group handle."""
        return GroupImpl(self._configuration, handle)


class EffectLayerImpl(EffectLayer):
    """Internal concrete `EffectLayer` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, handle: int) -> None:
        """Creates a concrete `EffectLayer` implementation sharing the runtime configuration."""
        super().__init__(configuration, EffectLayerAPI(configuration), handle)

    @staticmethod
    def _runtime_client_marker() -> None:
        """Concrete implementation of the runtime client marker."""
        return None
