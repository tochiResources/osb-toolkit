"""osb SDK: typed, OpenAPI-generated models and clients over the native engine.

Rust (``crates/osb-api``) is the source of truth. The generated superset clients in
``osbtk.client`` are the primary surface; ``client`` composes them with the handful
of domain conveniences the contract cannot express - the effect generator, the
parsers/command helpers, the 3D bake and the shared motion-graphics helpers.
"""

from __future__ import annotations

import inspect
from abc import abstractmethod
from typing import Any, Callable, overload

from osbtk import models  # noqa: F401  (re-export the generated models)
from osbtk._native import bake3d, exec, fft, parse_osb, parse_osu, version
from osbtk.api import GeneratorAPI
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
    Math,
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
    OsuPlayfield,
    Parsing,
    Procedural,
    StoryboardField,
    Sample,
    Scene2d,
    Scene3d,
    Sprite,
    Sprite2d,
    Sprite3d,
    Subdivision,
    Text,
    Timeline,
    TimelineContext,
    Triangle2d,
    Triangle3d,
    World,
)
from osbtk.client._base.runtime.storyboard.generator import Generator as GeneratorBase
from osbtk.client.options import (
    GeneratorContextOptions,
    GeneratorOptions,
    StoryboardOptions,
)
from osbtk.client.runtime.audio.audio import AudioImpl
from osbtk.client.runtime.storyboard.group import GroupImpl
from osbtk.client.runtime.storyboard.layer import LayerImpl
from osbtk.client.runtime.storyboard.sprite import SpriteImpl
from osbtk.client_support import ClientSessions, Disposable
from osbtk.libraries import Helpers, Storyboarding, Storyboarding3d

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
    "StoryboardField",
    "OsuPlayfield",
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
    math = Math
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
    storyboard_field = StoryboardField
    osu_playfield = OsuPlayfield
    sprite2d = Sprite2d
    sprite3d = Sprite3d
    object2d = Object2d
    object3d = Object3d
    subdivision = Subdivision
    procedural = Procedural
    text = Text

    def version(self) -> str:
        return version()

    def create_storyboard(
        self,
        *args: Any,
        **kwargs: Any,
    ) -> Any:
        """Creates a scoped storyboard generator using the module factory."""
        return create_storyboard(*args, **kwargs)


client = _Client()


@overload
def create_storyboard(callback: Callable[[Generator], Any]) -> Any: ...


@overload
def create_storyboard(width: float, callback: Callable[[Generator], Any]) -> Any: ...


@overload
def create_storyboard(
    width: float, height: float, callback: Callable[[Generator], Any]
) -> Any: ...


@overload
def create_storyboard(
    options: StoryboardOptions, callback: Callable[[Generator], Any]
) -> Any: ...


def create_storyboard(
    callback_or_width_or_options: Callable[[Generator], Any] | StoryboardOptions | float,
    height_or_callback: Callable[[Generator], Any] | float | None = None,
    callback: Callable[[Generator], Any] | None = None,
) -> Any:
    """Creates a generator runtime, runs a callback with it and closes it by default.

    Accepts ``create_storyboard(callback)``, ``create_storyboard(width, callback)``,
    ``create_storyboard(width, height, callback)`` or
    ``create_storyboard(options, callback)``. Unless ``options.dispose`` is
    false, the generator is closed after normal completion and when the callback
    raises, and an awaitable callback result is awaited before closing. Returns
    the callback's result.
    """
    if callable(callback_or_width_or_options):
        options = StoryboardOptions()
        body = callback_or_width_or_options
    elif isinstance(callback_or_width_or_options, (int, float)) and not isinstance(
        callback_or_width_or_options, bool
    ):
        width = float(callback_or_width_or_options)
        if isinstance(height_or_callback, (int, float)) and not isinstance(
            height_or_callback, bool
        ):
            options = StoryboardOptions(width=width, height=float(height_or_callback))
            body = callback
        else:
            options = StoryboardOptions(width=width)
            body = height_or_callback
    else:
        options = callback_or_width_or_options
        body = height_or_callback
    if not isinstance(options, StoryboardOptions):
        raise TypeError("create_storyboard options must be a StoryboardOptions instance")
    if not callable(body):
        raise TypeError("create_storyboard requires a callback function")

    generator_options = GeneratorOptions(
        baseName=options.baseName,
        filesystem=options.filesystem,
        mapsetPath=options.mapsetPath,
        multithreaded=options.multithreaded,
        name=options.name,
        projectPath=options.projectPath,
        randomSeed=options.randomSeed,
        storyboardFolder=options.storyboardFolder,
        width=options.width,
        height=options.height,
    )
    generator = Generator(generator_options)

    def close() -> None:
        if options.dispose:
            generator.close()

    try:
        result = body(generator)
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


class EffectGenerator(GeneratorBase):
    """An abstract storyboard effect generator.

    Mirrors the superset ``Generator`` while inheriting the abstract generated
    base generator; subclass it and override :meth:`generate`.
    """

    def __init__(self, options_or_width: Any = None, height: float = 480.0) -> None:
        if isinstance(options_or_width, (int, float)) and not isinstance(options_or_width, bool):
            options = GeneratorOptions(width=float(options_or_width), height=float(height))
        elif options_or_width is None:
            options = GeneratorOptions()
        elif isinstance(options_or_width, GeneratorOptions):
            options = options_or_width
        else:
            raise TypeError(
                "EffectGenerator options must be a GeneratorOptions instance or a width number"
            )
        width = options.width if options.width is not None else 640.0
        height_value = options.height if options.height is not None else 480.0
        from .bridge import set_filesystem_context

        set_filesystem_context(options.filesystem)
        lease = ClientSessions.runtime(options.configuration, width, height_value)
        super().__init__(lease.api_client, GeneratorAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "EffectGenerator"

    def _create_layer_client(self, handle: int) -> Layer:
        """Creates the public layer client for a layer handle."""
        return LayerImpl(self._configuration, handle)

    def _create_group_client(self, handle: int) -> Group:
        """Creates the public group client for a layer handle."""
        return GroupImpl(self._configuration, handle)

    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:
        """Creates the public sprite client for a layer/sprite handle pair."""
        return SpriteImpl(self._configuration, layer, sprite)

    def _create_audio_client(self) -> Any:
        """Creates the public audio client sharing this generator runtime."""
        return AudioImpl(self._configuration)

    @abstractmethod
    def generate(self) -> Any:
        """Builds the storyboard model authored through this runtime."""
        return self._api.generate()


def run(effect: EffectGenerator) -> EffectGenerator:
    """Runs an effect's ``generate()`` against a fresh generator."""
    effect.generate()
    return effect
