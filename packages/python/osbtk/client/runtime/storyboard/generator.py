from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.storyboard.generator_api import GeneratorAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import overload
from typing import Any, Optional
from osbtk.client._base.runtime.storyboard.generator import Generator as GeneratorBase
from osbtk.client.runtime.audio.audio import Audio, AudioImpl
from osbtk.client.runtime.storyboard.group import Group, GroupImpl
from osbtk.client.runtime.storyboard.layer import Layer, LayerImpl
from osbtk.client.runtime.storyboard.sprite import Sprite, SpriteImpl
from osbtk.client.options import GeneratorOptions
from osbtk.bridge import set_filesystem_context


class Generator(GeneratorBase):
    """The osb_client `Generator` client. This is the only runtime client initialized explicitly. Remember to close or dispose it after use when you initialize it explicitly."""

    @overload
    def __init__(self) -> None:
        """Creates a new `Generator` client with the default 640x480 resolution. Remember to close or dispose it after use when initialized explicitly."""
        ...

    @overload
    def __init__(self, width: float, height: float = 480.0) -> None:
        """Creates a new `Generator` client with the given storyboard resolution. Remember to close or dispose it after use when initialized explicitly."""
        ...

    @overload
    def __init__(self, options: GeneratorOptions) -> None:
        """Creates a new `Generator` client using the given options. Remember to close or dispose it after use when initialized explicitly."""
        ...

    def __init__(self, options_or_width: Any = None, height: float = 480.0) -> None:
        """Creates a new `Generator` client. Remember to close or dispose it after use when initialized explicitly."""
        if isinstance(options_or_width, (int, float)) and not isinstance(options_or_width, bool):
            options = GeneratorOptions(width=float(options_or_width), height=float(height))
        elif options_or_width is None:
            options = GeneratorOptions()
        elif isinstance(options_or_width, GeneratorOptions):
            options = options_or_width
        else:
            raise TypeError("Generator options must be a GeneratorOptions instance or a width number")
        width = options.width if options.width is not None else 640.0
        height = options.height if options.height is not None else 480.0
        set_filesystem_context(options.filesystem)
        lease = ClientSessions.runtime(options.configuration, width, height)
        super().__init__(lease.api_client, GeneratorAPI(lease.api_client))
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
        return LayerImpl(self._configuration, handle)

    def _create_group_client(self, handle: int) -> Group:
        """Creates the public group client for a layer handle."""
        return GroupImpl(self._configuration, handle)

    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:
        """Creates the public sprite client for a layer/sprite handle pair."""
        return SpriteImpl(self._configuration, layer, sprite)

    def _create_audio_client(self) -> Audio:
        """Creates the public audio client sharing this generator runtime."""
        return AudioImpl(self._configuration)
