from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.storyboard.generator_api import GeneratorAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import overload
from typing import Any, Optional, Union
from osbtk.client._base.runtime.storyboard.generator import Generator as GeneratorBase
from osbtk.client.runtime.audio import Audio, AudioImpl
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

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        if tag == "Animation2d":
            from osbtk.client.runtime.storyboard.animation2d import Animation2dImpl
            return Animation2dImpl(self._configuration, value)
        if tag == "Animation3d":
            from osbtk.client.runtime.storyboard.animation3d import Animation3dImpl
            return Animation3dImpl(self._configuration, value)
        if tag == "Beatmap":
            from osbtk.client.runtime.beatmap.beatmap import BeatmapImpl
            return BeatmapImpl(self._configuration, value)
        if tag == "Camera2d":
            from osbtk.client.runtime.scene.camera2d import Camera2dImpl
            return Camera2dImpl(self._configuration, value)
        if tag == "Camera3d":
            from osbtk.client.runtime.scene.camera3d import Camera3dImpl
            return Camera3dImpl(self._configuration, value)
        if tag == "ControlPoint":
            from osbtk.client.runtime.beatmap.control_point import ControlPointImpl
            return ControlPointImpl(self._configuration, value)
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
        if tag == "Line2d":
            from osbtk.client.runtime.storyboard.line2d import Line2dImpl
            return Line2dImpl(self._configuration, value)
        if tag == "Line3d":
            from osbtk.client.runtime.storyboard.line3d import Line3dImpl
            return Line3dImpl(self._configuration, value)
        if tag == "Mesh2d":
            from osbtk.client.runtime.storyboard.mesh2d import Mesh2dImpl
            return Mesh2dImpl(self._configuration, value)
        if tag == "Mesh3d":
            from osbtk.client.runtime.storyboard.mesh3d import Mesh3dImpl
            return Mesh3dImpl(self._configuration, value)
        if tag == "Node2d":
            from osbtk.client.runtime.storyboard.node2d import Node2dImpl
            return Node2dImpl(self._configuration, value)
        if tag == "Node3d":
            from osbtk.client.runtime.storyboard.node3d import Node3dImpl
            return Node3dImpl(self._configuration, value)
        if tag == "Object2d":
            from osbtk.client.runtime.storyboard.object2d import Object2dImpl
            return Object2dImpl(self._configuration, value)
        if tag == "Object3d":
            from osbtk.client.runtime.storyboard.object3d import Object3dImpl
            return Object3dImpl(self._configuration, value)
        if tag == "Scene2d":
            from osbtk.client.runtime.scene.scene2d import Scene2dImpl
            return Scene2dImpl(self._configuration, value)
        if tag == "Scene3d":
            from osbtk.client.runtime.scene.scene3d import Scene3dImpl
            return Scene3dImpl(self._configuration, value)
        if tag == "Sprite2d":
            from osbtk.client.runtime.storyboard.sprite2d import Sprite2dImpl
            return Sprite2dImpl(self._configuration, value)
        if tag == "Sprite3d":
            from osbtk.client.runtime.storyboard.sprite3d import Sprite3dImpl
            return Sprite3dImpl(self._configuration, value)
        if tag == "StoryboardObjectGenerator":
            from osbtk.client.runtime.storyboard.storyboard_object_generator import StoryboardObjectGeneratorImpl
            return StoryboardObjectGeneratorImpl(self._configuration, value)
        if tag == "StoryboardObjectScene2d":
            from osbtk.client.runtime.scene.storyboard_object_scene2d import StoryboardObjectScene2dImpl
            return StoryboardObjectScene2dImpl(self._configuration, value)
        if tag == "StoryboardObjectScene3d":
            from osbtk.client.runtime.scene.storyboard_object_scene3d import StoryboardObjectScene3dImpl
            return StoryboardObjectScene3dImpl(self._configuration, value)
        if tag == "Triangle2d":
            from osbtk.client.runtime.storyboard.triangle2d import Triangle2dImpl
            return Triangle2dImpl(self._configuration, value)
        if tag == "Triangle3d":
            from osbtk.client.runtime.storyboard.triangle3d import Triangle3dImpl
            return Triangle3dImpl(self._configuration, value)
        if tag == "World":
            from osbtk.client.runtime.scene.world import WorldImpl
            return WorldImpl(self._configuration, value)
        if tag == "World2d":
            from osbtk.client.runtime.scene.world2d import World2dImpl
            return World2dImpl(self._configuration, value)
        if tag == "World3d":
            from osbtk.client.runtime.scene.world3d import World3dImpl
            return World3dImpl(self._configuration, value)
        raise RuntimeError(f"Unknown runtime value client: {tag}")
