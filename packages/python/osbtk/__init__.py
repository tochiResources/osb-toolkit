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
from osbtk._native import exec, exec_binary, exec_value, fft, parse_osb, parse_osu, version
from osbtk.wire import (
    FRAME_END,
    FRAME_ERROR,
    FRAME_PROGRESS,
    FRAME_RESULT,
    RawClient,
    RawFrame,
    RawGenerator,
    RawSession,
    decode_wire_frames,
    decode_wire_value,
    encode_wire_frame,
    encode_wire_value,
    wire_op_id,
)
from osbtk.api import GeneratorAPI
from osbtk.client import (
    Adapter,
    AfterEffects,
    Animation,
    AudioEffects,
    BlurSharpenEffects,
    ChannelEffects,
    ColorCorrectionEffects,
    DistortEffects,
    ExpressionControlsEffects,
    GenerateEffects,
    ImmersiveVideoEffects,
    KeyingEffects,
    MatteEffects,
    NoiseGrainEffects,
    ObsoleteEffects,
    PaintEffects,
    PerspectiveEffects,
    SimulationEffects,
    StylizeEffects,
    TextEffects,
    ThreeDChannelEffects,
    TimeEffects,
    TransitionEffects,
    UtilityEffects,
    Assets,
    Color,
    Command,
    Engine,
    Curve,
    Diagnostics,
    Easing,
    Generator,
    Group,
    IO,
    Image,
    ImageGen,
    ImportPlan,
    Keyframe,
    Layer,
    Loop,
    Mask,
    Math,
    Vector2 as _Vector2Client,
    Vector3 as _Vector3Client,
    Vector4 as _Vector4Client,
    Matrix4 as _Matrix4Client,
    Quaternion as _QuaternionClient,
    Box2 as _Box2Client,
    Media,
    Optimize,
    Orientation,
    Origin,
    OsuPlayfield,
    Parsing,
    Procedural,
    Project,
    Render,
    Scriptgen,
    Sqlite,
    StoryboardField,
    Sample,
    Sprite,
    Subdivision,
    Text,
    Timeline,
    TimelineContext,
)
from osbtk.client._base.runtime.storyboard.generator import Generator as GeneratorBase
from osbtk.client.options import (
    GeneratorContextOptions,
    GeneratorOptions,
    StoryboardOptions,
)
from osbtk.client.runtime.audio import AudioImpl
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

    color = Color
    command = Command
    engine = Engine
    curve = Curve
    diagnostics = Diagnostics
    easing = Easing
    io = IO
    sqlite = Sqlite
    keyframe = Keyframe
    optimize = Optimize
    orientation = Orientation
    loop = Loop
    math = Math
    vector2 = _Vector2Client
    vector3 = _Vector3Client
    vector4 = _Vector4Client
    matrix4 = _Matrix4Client
    quaternion = _QuaternionClient
    box2 = _Box2Client
    image = Image
    image_gen = ImageGen
    media = Media
    timeline_context = TimelineContext
    timeline = Timeline
    parsing = Parsing
    origin = Origin
    storyboard_field = StoryboardField
    osu_playfield = OsuPlayfield
    subdivision = Subdivision
    procedural = Procedural
    text = Text
    after_effects = AfterEffects
    import_plan = ImportPlan
    assets = Assets
    project = Project
    scriptgen = Scriptgen
    mask = Mask
    render = Render
    adapter = Adapter
    audio_effects = AudioEffects
    blur_sharpen_effects = BlurSharpenEffects
    channel_effects = ChannelEffects
    color_correction_effects = ColorCorrectionEffects
    distort_effects = DistortEffects
    expression_controls_effects = ExpressionControlsEffects
    generate_effects = GenerateEffects
    immersive_video_effects = ImmersiveVideoEffects
    keying_effects = KeyingEffects
    matte_effects = MatteEffects
    noise_grain_effects = NoiseGrainEffects
    obsolete_effects = ObsoleteEffects
    paint_effects = PaintEffects
    perspective_effects = PerspectiveEffects
    simulation_effects = SimulationEffects
    stylize_effects = StylizeEffects
    text_effects = TextEffects
    three_d_channel_effects = ThreeDChannelEffects
    time_effects = TimeEffects
    transition_effects = TransitionEffects
    utility_effects = UtilityEffects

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
