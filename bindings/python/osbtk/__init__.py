"""osb SDK: typed, OpenAPI-generated models and clients over the native engine.

Rust (``crates/osb-api``) is the source of truth. The generated superset clients in
``osbtk.client`` are the primary surface; ``client`` composes them with the handful
of domain conveniences the contract cannot express - the effect generator, the
parsers/command helpers, the 3D bake and the shared motion-graphics helpers.
"""

from __future__ import annotations

import inspect
from dataclasses import dataclass
from typing import Any, Callable, overload

from osbtk import models  # noqa: F401  (re-export the generated models)
from osbtk._native import bake3d, exec, fft, parse_osb, parse_osu, version
from osbtk.client import (
    Animation,
    Beatmap,
    Camera2d,
    Camera3d,
    Color,
    Command,
    ControlPoint,
    Core,
    Curve,
    Diagnostics,
    Easing,
    Generator,
    Group,
    IO,
    Image,
    ImageGen,
    Keyframe,
    Layer,
    Line2d,
    Line3d,
    Loop,
    Media,
    Mesh2d,
    Mesh3d,
    Node2d,
    Node3d,
    Object2d,
    Object3d,
    Optimize,
    Orientation,
    Origin,
    Parsing,
    Procedural,
    Sample,
    Scene2d,
    Scene3d,
    Sprite,
    Subdivision,
    Text,
    Timeline,
    TimelineContext,
    Triangle2d,
    Triangle3d,
    World,
)
from osbtk.client.options import GeneratorGroupOptions
from osbtk.client_support import Disposable
from osbtk.libraries import Helpers, Storyboarding, Storyboarding3d
from osbtk.libraries._client import STATELESS

__all__ = [
    "client",
    "Disposable",
    "StoryboardOptions",
    "create_storyboard",
    "Generator",
    "EffectGenerator",
    "Group",
    "Layer",
    "Sprite",
    "Animation",
    "Sample",
    "run",
    "version",
    "bake3d",
    "exec",
    "parse_osu",
    "parse_osb",
    "fft",
    "models",
]


class _Client:
    """The SDK entry point: the generated osb_client clients plus the domain surfaces."""

    storyboarding = Storyboarding
    storyboarding3d = Storyboarding3d
    helpers = Helpers

    beatmap = Beatmap
    camera2d = Camera2d
    camera3d = Camera3d
    color = Color
    command = Command
    control_point = ControlPoint
    core = Core
    curve = Curve
    diagnostics = Diagnostics
    easing = Easing
    io = IO
    keyframe = Keyframe
    optimize = Optimize
    orientation = Orientation
    loop = Loop
    image = Image
    image_gen = ImageGen
    media = Media
    scene2d = Scene2d
    line2d = Line2d
    line3d = Line3d
    triangle2d = Triangle2d
    triangle3d = Triangle3d
    mesh2d = Mesh2d
    mesh3d = Mesh3d
    node2d = Node2d
    node3d = Node3d
    scene3d = Scene3d
    world = World
    timeline_context = TimelineContext
    timeline = Timeline
    parsing = Parsing
    origin = Origin
    object2d = Object2d
    object3d = Object3d
    subdivision = Subdivision
    procedural = Procedural
    text = Text
    generator = Generator(api_client=STATELESS)

    def version(self) -> str:
        return version()


client = _Client()


@dataclass
class StoryboardOptions:
    """Global options for the runtime initialized by :func:`create_storyboard`."""

    width: float = 640.0
    height: float = 480.0
    dispose: bool = True


def create_storyboard(
    callback_or_options: Callable[[Generator], Any] | StoryboardOptions,
    callback: Callable[[Generator], Any] | None = None,
) -> Any:
    """Creates a generator runtime, runs a callback with it and closes it by default.

    Accepts ``create_storyboard(callback)`` or
    ``create_storyboard(options, callback)``. Unless ``options.dispose`` is
    false, the generator is closed after normal completion and when the callback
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

    sb = Generator(options.width, options.height)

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


class EffectGenerator(Disposable):
    """A storyboard generator (the ``StoryboardObjectGenerator`` equivalent).
    Subclass it and override ``generate()``."""

    def __init__(self, width: float = 640.0, height: float = 480.0) -> None:
        self._client = Generator(width, height)

    def create_sprite(self, layer_or_options: Any, path: str | None = None, origin: str = "Centre") -> Any:
        """Creates a sprite on a layer, or delegates a scene sprite request."""
        if isinstance(layer_or_options, str):
            return self.get_layer(layer_or_options).create_sprite(path or "", origin)
        return self._client.create_sprite(layer_or_options)

    def get_layer(self, name_or_index: Any = None, osb_layer: Any = None, *, index: int | None = None) -> Layer:
        """Resolves (or creates) a layer by name or index."""
        if index is not None and name_or_index is None:
            return self._client.get_layer(index=index, osb_layer=osb_layer)
        return self._client.get_layer(name_or_index, osb_layer)

    @overload
    def get_sprite(self, index: int) -> Any: ...
    @overload
    def get_sprite(self, name: str) -> Any: ...
    def get_sprite(self, index_or_name: Any) -> Any:
        """Finds a storyboard sprite by global index or name."""
        return self._client.get_sprite(index_or_name)

    @overload
    def get_line(self, index: int) -> Any: ...
    @overload
    def get_line(self, name: str) -> Any: ...
    def get_line(self, index_or_name: Any) -> Any:
        """Finds a generated line node by index or name."""
        return self._client.get_line(index_or_name)

    @overload
    def get_triangle(self, index: int) -> Any: ...
    @overload
    def get_triangle(self, name: str) -> Any: ...
    def get_triangle(self, index_or_name: Any) -> Any:
        """Finds a generated triangle node by index or name."""
        return self._client.get_triangle(index_or_name)

    @overload
    def get_mesh(self, index: int) -> Any: ...
    @overload
    def get_mesh(self, name: str) -> Any: ...
    def get_mesh(self, index_or_name: Any) -> Any:
        """Finds a generated mesh node by index or name."""
        return self._client.get_mesh(index_or_name)

    @overload
    def get_scene(self, index: int) -> Any: ...
    @overload
    def get_scene(self, name: str) -> Any: ...
    def get_scene(self, index_or_name: Any) -> Any:
        """Finds a generator scene by index or name."""
        return self._client.get_scene(index_or_name)

    @overload
    def get_camera(self, index: int) -> Any: ...
    @overload
    def get_camera(self, name: str) -> Any: ...
    def get_camera(self, index_or_name: Any) -> Any:
        """Finds a generator or scene camera by index or name."""
        return self._client.get_camera(index_or_name)

    def create_group(self, parent: int) -> Group:
        """Creates an anonymous group nested in the given parent handle."""
        from osbtk.models.layer_handle import LayerHandle

        return self._client.create_group(
            GeneratorGroupOptions(parent=LayerHandle(layer=parent))
        )

    def create_animation(self, layer: str, *args: Any, **kwargs: Any) -> Any:
        """Creates an animation sprite on a layer."""
        return self.get_layer(layer).create_animation(*args, **kwargs)

    def create_sample(self, layer: str, path: str, time: float, volume: float) -> Any:
        """Adds a sound sample to a layer."""
        return self.get_layer(layer).create_sample(path, time, volume)

    def audio_duration(self) -> float:
        """The loaded audio duration in milliseconds."""
        return self._client.audio_duration()

    def get_beatmap(self) -> Any:
        """The loaded beatmap."""
        return self._client.beatmap()

    def get_fft(self, time: float, magnitudes: int) -> Any:
        """The FFT magnitudes of the loaded audio."""
        return self._client.get_fft(time, magnitudes)

    def get_timing_point_at(self, time: float) -> Any:
        """The active timing point at a time."""
        return self._client.timing_point_at(time)

    def sprite_count(self) -> int:
        """The number of sprites on the storyboard."""
        return self._client.sprite_count()

    def storyboard(self) -> Any:
        """The built storyboard model, so ``generate()``'s result can be read back."""
        return self._client.storyboard()

    def begin_transaction(self) -> None:
        """Starts a transaction: changes can be rolled back or committed."""
        self._client.begin_transaction()

    def commit_transaction(self) -> bool:
        """Accepts the most recent transaction."""
        return self._client.commit_transaction()

    def rollback_transaction(self) -> bool:
        """Restores the storyboard to the most recent transaction's start."""
        return self._client.rollback_transaction()

    @property
    def closed(self) -> bool:
        """Whether :meth:`close` has released this generator."""
        return self._client.closed

    def close(self) -> None:
        """Releases the underlying runtime."""
        self._client.close()

    def dispose(self) -> None:
        """Disposes the underlying runtime."""
        self.close()

    def __enter__(self) -> "EffectGenerator":
        """Enters the effect generator context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the effect generator on context exit."""
        self.close()

    def generate(self) -> None:
        """Builds the storyboard (the effect entry point)."""
        raise NotImplementedError


def run(effect: EffectGenerator) -> EffectGenerator:
    """Runs an effect's ``generate()`` against a fresh generator."""
    effect.generate()
    return effect
