"""osb SDK: typed, OpenAPI-generated models and clients over the native engine.

Rust (``crates/osb-api``) is the source of truth. The generated osb_client clients in
``osbtk.client`` are the primary surface; ``osb`` composes them with the handful
of domain conveniences the contract cannot express - the effect runtime, the
parsers/command helpers, the 3D bake and the shared motion-graphics helpers.
"""

from __future__ import annotations

import inspect
import json
from abc import ABC, abstractmethod
from dataclasses import dataclass
from typing import Any, Callable

from osbtk import models  # noqa: F401  (re-export the generated models)
from osbtk._native import bake3d, exec, fft, parse_osb, parse_osu, version
from osbtk.api.audio_api import AudioAPI
from osbtk.api.core_api import CoreAPI
from osbtk.api.curve_api import CurveAPI
from osbtk.api.diagnostics_api import DiagnosticsAPI
from osbtk.api.generator_api import GeneratorAPI
from osbtk.api.image_api import ImageAPI
from osbtk.api.image_gen_api import ImageGenAPI
from osbtk.api.layer_api import LayerAPI
from osbtk.api.line2d_api import Line2dAPI
from osbtk.api.mesh2d_api import Mesh2dAPI
from osbtk.api.triangle2d_api import Triangle2dAPI
from osbtk.api.media_api import MediaAPI
from osbtk.api.optimize_api import OptimizeAPI
from osbtk.api.parsing_api import ParsingAPI
from osbtk.api.scene2d_api import Scene2dAPI
from osbtk.api.scene3d_api import Scene3dAPI
from osbtk.api.sprite_api import SpriteAPI
from osbtk.api_client import ApiClient
from osbtk.bridge import BridgeRestClient
from osbtk.client import (
    Audio as AudioClient,
    Core,
    Curve,
    Diagnostics,
    OsbGenerator as GeneratorClient,
    Image,
    ImageGen,
    Line2d,
    Media,
    Mesh2d,
    Triangle2d,
    Optimize,
    Parsing,
    Scene2d,
    Scene3d,
)
from osbtk.libraries import Helpers, Storyboarding, Storyboarding3d
from osbtk.libraries._client import STATELESS
from osbtk.models.create_sample_request import CreateSampleRequest
from osbtk.models.create_sprite_request import CreateSpriteRequest
from osbtk.facade import Group, Layer, Sprite

__all__ = [
    "osb",
    "OsbRuntime",
    "Disposable",
    "StoryboardOptions",
    "create_storyboard",
    "OsbGenerator",
    "Group",
    "Layer",
    "Sprite",
    "run",
    "version",
    "bake3d",
    "exec",
    "parse_osu",
    "parse_osb",
    "fft",
    "models",
]


class _Osb:
    """The SDK entry point: the generated osb_client clients plus the domain surfaces."""

    storyboarding = Storyboarding
    storyboarding3d = Storyboarding3d
    helpers = Helpers

    core = Core(CoreAPI(STATELESS))
    curve = Curve(CurveAPI(STATELESS))
    parsing = Parsing(ParsingAPI(STATELESS))
    audio = AudioClient(AudioAPI(STATELESS))
    diagnostics = Diagnostics(DiagnosticsAPI(STATELESS))
    optimize = Optimize(OptimizeAPI(STATELESS))
    image = Image(ImageAPI(STATELESS))
    image_gen = ImageGen(ImageGenAPI(STATELESS))
    media = Media(MediaAPI(STATELESS))
    scene2d = Scene2d(Scene2dAPI(STATELESS))
    generator = GeneratorClient(GeneratorAPI(STATELESS))
    line2d = Line2d(Line2dAPI(STATELESS))
    triangle2d = Triangle2d(Triangle2dAPI(STATELESS))
    mesh2d = Mesh2d(Mesh2dAPI(STATELESS))
    scene3d = Scene3d(Scene3dAPI(STATELESS))

    def version(self) -> str:
        return version()


osb = _Osb()


class Disposable(ABC):
    """An SDK object that owns native resources and releases them on close."""

    @abstractmethod
    def close(self) -> None:
        """Releases the object's native resources."""


class OsbRuntime(Disposable):
    """A live storyboard runtime bound to a native handle."""

    def __init__(self, width: float = 640, height: float = 480) -> None:
        from osbtk._native import OsbRuntime as _NativeOsbRuntime

        self._closed = False
        self._native = _NativeOsbRuntime(width, height)
        self.bridge = lambda request: self._native.exec(json.dumps(request))
        client = ApiClient()
        client.rest_client = BridgeRestClient(self._native.exec)
        self.generator = GeneratorClient(GeneratorAPI(client))
        self._layer = LayerAPI(client)
        self.sprite = SpriteAPI(client)
        self.audio = AudioClient(AudioAPI(client))

    @property
    def closed(self) -> bool:
        """Whether :meth:`close` has released this runtime."""
        return self._closed

    def close(self) -> None:
        """Releases the native runtime. Safe to call more than once."""
        if self._closed:
            return
        self._closed = True
        self._native.close()

    def get_layer(
        self,
        name_or_index: Any = None,
        osb_layer: Any = None,
        *,
        index: int | None = None,
    ) -> Layer:
        """Resolves (or creates) a layer by name or index and binds its handle."""
        from osbtk.client.options import LayerHandleOptions

        if isinstance(name_or_index, LayerHandleOptions):
            options = name_or_index
        elif index is not None:
            options = LayerHandleOptions(index=index, osbLayer=osb_layer)
        elif isinstance(name_or_index, int) and not isinstance(name_or_index, bool):
            options = LayerHandleOptions(index=name_or_index, osbLayer=osb_layer)
        else:
            options = LayerHandleOptions(name=name_or_index, osbLayer=osb_layer)
        handle = self.generator.get_layer(options)
        name = options.name or ""
        return Layer(self.bridge, name, handle)

    def begin_transaction(self) -> None:
        """Starts a transaction: changes can be rolled back or committed."""
        self._transaction_op("Generator.beginTransaction")

    def commit_transaction(self) -> bool:
        """Accepts the most recent transaction."""
        return bool(self._transaction_op("Generator.commitTransaction").get("value"))

    def rollback_transaction(self) -> bool:
        """Restores the storyboard to the most recent transaction's start."""
        return bool(self._transaction_op("Generator.rollbackTransaction").get("value"))

    def _transaction_op(self, op: str) -> Any:
        response = self._native.exec(json.dumps({"op": op}))
        if isinstance(response, str):
            response = json.loads(response)
        if "error" in response:
            raise RuntimeError(response["error"])
        return response

    def __enter__(self) -> "OsbRuntime":
        return self

    def __exit__(self, *_: object) -> None:
        self.close()

    def __del__(self) -> None:
        self.close()


@dataclass
class StoryboardOptions:
    """Global options for the runtime initialized by :func:`create_storyboard`."""

    width: float = 640.0
    height: float = 480.0
    dispose: bool = True


def create_storyboard(
    callback_or_options: Callable[[OsbRuntime], Any] | StoryboardOptions,
    callback: Callable[[OsbRuntime], Any] | None = None,
) -> Any:
    """Creates a runtime, runs a callback with it and closes it by default.

    Accepts ``create_storyboard(callback)`` or
    ``create_storyboard(options, callback)``. Unless ``options.dispose`` is
    false, the runtime is closed after normal completion and when the callback
    raises, and an awaitable callback result is awaited before closing. Returns
    the callback's result.
    """
    if callable(callback_or_options):
        options = StoryboardOptions()
        body = callback_or_options
    else:
        options = callback_or_options
        body = callback
    if not isinstance(options, StoryboardOptions):
        raise TypeError("create_storyboard options must be a StoryboardOptions instance")
    if not callable(body):
        raise TypeError("create_storyboard requires a callback function")

    sb = OsbRuntime(options.width, options.height)

    def close() -> None:
        if options.dispose:
            sb.close()

    try:
        result = body(sb)
    except BaseException:
        close()
        raise
    if inspect.isawaitable(result):

        async def await_result() -> Any:
            try:
                return await result
            finally:
                close()

        return await_result()
    close()
    return result


class OsbGenerator(Disposable):
    """A storyboard generator (the ``StoryboardObjectGenerator`` equivalent).
    Subclass it and override ``generate()``."""

    def __init__(self, width: float = 640.0, height: float = 480.0) -> None:
        self.sb = OsbRuntime(width, height)

    def create_sprite(self, layer: str, path: str, origin: str = "Centre") -> Any:
        return self.get_layer(layer).create_sprite(path, origin)

    def get_layer(
        self,
        name_or_index: Any = None,
        osb_layer: Any = None,
        *,
        index: int | None = None,
    ) -> Layer:
        """Resolves (or creates) a layer by name or index.

        When a named layer is created on first use, ``osb_layer`` assigns its
        osu! layer. Existing layers keep their current assignment.
        """
        return self.sb.get_layer(name_or_index, osb_layer, index=index)

    def _object_options(self, index_or_name: Any) -> Any:
        from osbtk.client.options import GeneratorObjectOptions

        if isinstance(index_or_name, GeneratorObjectOptions):
            return index_or_name
        if isinstance(index_or_name, int) and not isinstance(index_or_name, bool):
            return GeneratorObjectOptions(index=index_or_name)
        return GeneratorObjectOptions(name=index_or_name)

    def get_sprite(self, index_or_name: Any) -> Any:
        """Finds a storyboard sprite by global index or name."""
        handle = self.sb.generator.get_sprite(self._object_options(index_or_name))
        return Sprite(self.sb.bridge, handle.layer, handle.sprite)

    def get_line(self, index_or_name: Any) -> Any:
        """Finds a generated line node by index or name."""
        return self.sb.generator.get_line(self._object_options(index_or_name))

    def get_triangle(self, index_or_name: Any) -> Any:
        """Finds a generated triangle node by index or name."""
        return self.sb.generator.get_triangle(self._object_options(index_or_name))

    def get_mesh(self, index_or_name: Any) -> Any:
        """Finds a generated mesh node by index or name."""
        return self.sb.generator.get_mesh(self._object_options(index_or_name))

    def get_scene(self, index_or_name: Any) -> Any:
        """Finds a generator scene by index or name."""
        return self.sb.generator.get_scene(self._object_options(index_or_name))

    def get_camera(self, index_or_name: Any) -> Any:
        """Finds a generator or scene camera by index or name."""
        return self.sb.generator.get_camera(self._object_options(index_or_name))

    def create_group(self, parent: int) -> Group:
        """Creates an anonymous group nested in the given parent handle."""
        response = self.sb.bridge(
            {"op": "Generator.createGroup", "parent": {"layer": parent}}
        )
        return Group(self.sb.bridge, "", response["layer"])

    def create_animation(self, request: Any) -> Any:
        return self.sb._layer.create_animation(request)

    def create_sample(self, layer: str, path: str, time: float, volume: float) -> Any:
        return self.sb._layer.create_sample(
            CreateSampleRequest(layer=layer, path=path, time=time, volume=volume)
        )

    def audio_duration(self) -> float:
        """The loaded audio duration in milliseconds."""
        return self.sb.generator.audio_duration()

    def get_beatmap(self) -> Any:
        return self.sb.generator.beatmap()

    def get_fft(self, time: float, magnitudes: int) -> Any:
        return self.sb.audio.get_fft(time, magnitudes)

    def get_timing_point_at(self, time: float) -> Any:
        return self.sb.generator.timing_point_at(time)

    def sprite_count(self) -> int:
        return self.sb.generator.sprite_count()

    def storyboard(self) -> Any:
        """The built storyboard model, so ``generate()``'s result can be read back."""
        return self.sb.generator.storyboard()

    def close(self) -> None:
        self.sb.close()

    def __enter__(self) -> "OsbGenerator":
        return self

    def __exit__(self, *_: object) -> None:
        self.close()

    def generate(self) -> None:
        raise NotImplementedError


def run(effect: OsbGenerator) -> OsbGenerator:
    """Runs an effect's ``generate()`` against a fresh generator."""
    effect.generate()
    return effect
