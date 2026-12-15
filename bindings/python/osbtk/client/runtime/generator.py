from __future__ import annotations

from ...api.generator_api import GeneratorAPI
from ...models.beatmap import Beatmap
from ...models.beatmap_name_request import BeatmapNameRequest
from ...models.beatmaps_result import BeatmapsResult
from ...models.bitmap_info import BitmapInfo
from ...models.camera3d_kind import Camera3dKind
from ...models.control_point import ControlPoint
from ...models.control_points_result import ControlPointsResult
from ...models.easing import Easing
from ...models.fft_frequency_request import FftFrequencyRequest
from ...models.fft_result import FftResult
from ...models.generator_camera_create_request import GeneratorCameraCreateRequest
from ...models.generator_context_info import GeneratorContextInfo
from ...models.generator_context_request import GeneratorContextRequest
from ...models.generator_node_create_request import GeneratorNodeCreateRequest
from ...models.generator_segment_request import GeneratorSegmentRequest
from ...models.generator_sprite_create_request import GeneratorSpriteCreateRequest
from ...models.get_fft_request import GetFftRequest
from ...models.hit_objects_result import HitObjectsResult
from ...models.int_result import IntResult
from ...models.layer_handle import LayerHandle
from ...models.layer_handle_request import LayerHandleRequest
from ...models.line3d_create_request import Line3dCreateRequest
from ...models.load_beatmap_result import LoadBeatmapResult
from ...models.mesh3d_create_request import Mesh3dCreateRequest
from ...models.node3d_input import Node3dInput
from ...models.osb_layer import OsbLayer
from ...models.osb_origin import OsbOrigin
from ...models.path_request import PathRequest
from ...models.random_int_request import RandomIntRequest
from ...models.random_request import RandomRequest
from ...models.random_seed_request import RandomSeedRequest
from ...models.scene_camera_value import SceneCameraValue
from ...models.scene_create_request import SceneCreateRequest
from ...models.scene_generate_request import SceneGenerateRequest
from ...models.scene_input import SceneInput
from ...models.scene_kind import SceneKind
from ...models.scene_node_value import SceneNodeValue
from ...models.seed_result import SeedResult
from ...models.storyboard import Storyboard
from ...models.text_request import TextRequest
from ...models.time_request import TimeRequest
from ...models.timing_points_result import TimingPointsResult
from ...models.timing_tick_span_request import TimingTickSpanRequest
from ...models.timing_ticks_result import TimingTicksResult
from ...models.triangle3d_create_request import Triangle3dCreateRequest
from ..options import BeatmapNameOptions, FftFrequencyOptions, GeneratorCameraCreateOptions, GeneratorContextOptions, GeneratorNodeCreateOptions, GeneratorSegmentOptions, GeneratorSpriteCreateOptions, GetFftOptions, LayerHandleOptions, Line3dCreateOptions, Mesh3dCreateOptions, PathOptions, RandomIntOptions, RandomOptions, RandomSeedOptions, SceneCreateOptions, SceneGenerateOptions, TextOptions, TimeOptions, TimingTickSpanOptions, Triangle3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Generator:
    """The osb_client `Generator` client."""

    def __init__(self, api: GeneratorAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Generator` client."""
        return isinstance(value, Generator)

    @overload
    def add_dependency(self, path: str) -> None:
        """Acknowledged

        Args:
            path: The input file path.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def add_dependency(self, options: PathOptions) -> None:
        """Acknowledged

        Args:
            options: A request carrying a single file path.

        Returns:
            Acknowledged
        """
        ...

    def add_dependency(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        self._api.add_dependency(PathRequest(**to_kwargs(options)))

    def audio_duration(self) -> float:
        """The loaded audio duration in milliseconds

        Returns:
            The loaded audio duration in milliseconds
        """
        return self._api.audio_duration().audio_duration

    def beatmap(self) -> Beatmap:
        """The loaded beatmap, or null

        Returns:
            The loaded beatmap, or null
        """
        return self._api.beatmap()

    def beatmap_count(self) -> float:
        """The number of loaded beatmaps

        Returns:
            The number of loaded beatmaps
        """
        return self._api.beatmap_count().value

    def beatmaps(self) -> BeatmapsResult:
        """The loaded beatmaps

        Returns:
            The loaded beatmaps
        """
        return self._api.beatmaps()

    def begin_transaction(self) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        self._api.begin_transaction()

    def commit_transaction(self) -> bool:
        """Whether a transaction was committed

        Returns:
            Whether a transaction was committed
        """
        return self._api.commit_transaction().value

    @overload
    def configure_context(self) -> GeneratorContextInfo:
        """The updated generator context metadata

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str]) -> GeneratorContextInfo:
        """The updated generator context metadata

        Args:
            baseName: The script base identifier.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], mapsetPath: Optional[str]) -> GeneratorContextInfo:
        """The updated generator context metadata

        Args:
            baseName: The script base identifier.
            mapsetPath: The mapset root directory.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], mapsetPath: Optional[str], multithreaded: Optional[bool]) -> GeneratorContextInfo:
        """The updated generator context metadata

        Args:
            baseName: The script base identifier.
            mapsetPath: The mapset root directory.
            multithreaded: Whether the effect is marked multithreaded.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], mapsetPath: Optional[str], multithreaded: Optional[bool], name: Optional[str]) -> GeneratorContextInfo:
        """The updated generator context metadata

        Args:
            baseName: The script base identifier.
            mapsetPath: The mapset root directory.
            multithreaded: Whether the effect is marked multithreaded.
            name: The script name.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], mapsetPath: Optional[str], multithreaded: Optional[bool], name: Optional[str], projectPath: Optional[str]) -> GeneratorContextInfo:
        """The updated generator context metadata

        Args:
            baseName: The script base identifier.
            mapsetPath: The mapset root directory.
            multithreaded: Whether the effect is marked multithreaded.
            name: The script name.
            projectPath: The project root directory.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], mapsetPath: Optional[str], multithreaded: Optional[bool], name: Optional[str], projectPath: Optional[str], randomSeed: Optional[int]) -> GeneratorContextInfo:
        """The updated generator context metadata

        Args:
            baseName: The script base identifier.
            mapsetPath: The mapset root directory.
            multithreaded: Whether the effect is marked multithreaded.
            name: The script name.
            projectPath: The project root directory.
            randomSeed: Optionally reseed the deterministic RNG.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], mapsetPath: Optional[str], multithreaded: Optional[bool], name: Optional[str], projectPath: Optional[str], randomSeed: Optional[int], storyboardFolder: Optional[str]) -> GeneratorContextInfo:
        """The updated generator context metadata

        Args:
            baseName: The script base identifier.
            mapsetPath: The mapset root directory.
            multithreaded: Whether the effect is marked multithreaded.
            name: The script name.
            projectPath: The project root directory.
            randomSeed: Optionally reseed the deterministic RNG.
            storyboardFolder: The storyboard folder name.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, options: GeneratorContextOptions) -> GeneratorContextInfo:
        """The updated generator context metadata

        Args:
            options: Configure generator context paths and metadata.

        Returns:
            The updated generator context metadata
        """
        ...

    def configure_context(self, *args: object, **kwargs: object) -> GeneratorContextInfo:
        """The updated generator context metadata

        Returns:
            The updated generator context metadata
        """
        options = args[0] if args and isinstance(args[0], GeneratorContextOptions) else GeneratorContextOptions(*args, **kwargs)
        return self._api.configure_context(GeneratorContextRequest(**to_kwargs(options)))

    def context_info(self) -> GeneratorContextInfo:
        """The generator context metadata

        Returns:
            The generator context metadata
        """
        return self._api.context_info()

    @overload
    def control_point_at(self, time: float) -> ControlPoint:
        """The active control point, or null

        Args:
            time: The time in milliseconds.

        Returns:
            The active control point, or null
        """
        ...

    @overload
    def control_point_at(self, options: TimeOptions) -> ControlPoint:
        """The active control point, or null

        Args:
            options: A time query.

        Returns:
            The active control point, or null
        """
        ...

    def control_point_at(self, *args: object, **kwargs: object) -> ControlPoint:
        """The active control point, or null

        Returns:
            The active control point, or null
        """
        options = args[0] if args and isinstance(args[0], TimeOptions) else TimeOptions(*args, **kwargs)
        return self._api.control_point_at(TimeRequest(**to_kwargs(options)))

    def control_points(self) -> ControlPointsResult:
        """The active beatmap's control points

        Returns:
            The active beatmap's control points
        """
        return self._api.control_points()

    @overload
    def create_camera(self, dimension: SceneKind) -> SceneCameraValue:
        """A new 2D or 3D camera value

        Args:
            dimension: The scene dimension.

        Returns:
            A new 2D or 3D camera value
        """
        ...

    @overload
    def create_camera(self, dimension: SceneKind, kind: Optional[Camera3dKind]) -> SceneCameraValue:
        """A new 2D or 3D camera value

        Args:
            dimension: The scene dimension.
            kind: The `kind` value.

        Returns:
            A new 2D or 3D camera value
        """
        ...

    @overload
    def create_camera(self, options: GeneratorCameraCreateOptions) -> SceneCameraValue:
        """A new 2D or 3D camera value

        Args:
            options: A `Generator.createCamera` request.

        Returns:
            A new 2D or 3D camera value
        """
        ...

    def create_camera(self, *args: object, **kwargs: object) -> SceneCameraValue:
        """A new 2D or 3D camera value

        Returns:
            A new 2D or 3D camera value
        """
        options = args[0] if args and isinstance(args[0], GeneratorCameraCreateOptions) else GeneratorCameraCreateOptions(*args, **kwargs)
        return self._api.create_camera(GeneratorCameraCreateRequest(**to_kwargs(options)))

    @overload
    def create_layer(self, name: str) -> int:
        """The layer handle

        Args:
            name: The layer name.

        Returns:
            The layer handle
        """
        ...

    @overload
    def create_layer(self, options: LayerHandleOptions) -> int:
        """The layer handle

        Args:
            options: Resolve (or create) a layer by name.

        Returns:
            The layer handle
        """
        ...

    def create_layer(self, *args: object, **kwargs: object) -> int:
        """The layer handle

        Returns:
            The layer handle
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._api.create_layer(LayerHandleRequest(**to_kwargs(options))).layer

    @overload
    def create_line(self, texturePath: str) -> Node3dInput:
        """A new 3D line node

        Args:
            texturePath: The line texture path.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """A new 3D line node

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int]) -> Node3dInput:
        """A new 3D line node

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin id (`0..8`).

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, options: Line3dCreateOptions) -> Node3dInput:
        """A new 3D line node

        Args:
            options: A `Line3d.create` request.

        Returns:
            A new 3D line node
        """
        ...

    def create_line(self, *args: object, **kwargs: object) -> Node3dInput:
        """A new 3D line node

        Returns:
            A new 3D line node
        """
        options = args[0] if args and isinstance(args[0], Line3dCreateOptions) else Line3dCreateOptions(*args, **kwargs)
        return self._api.create_line(Line3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_mesh(self) -> Node3dInput:
        """A new 3D mesh node

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create_mesh(self, name: Optional[str]) -> Node3dInput:
        """A new 3D mesh node

        Args:
            name: A label for debugging.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create_mesh(self, options: Mesh3dCreateOptions) -> Node3dInput:
        """A new 3D mesh node

        Args:
            options: A `Mesh3d.create` request.

        Returns:
            A new 3D mesh node
        """
        ...

    def create_mesh(self, *args: object, **kwargs: object) -> Node3dInput:
        """A new 3D mesh node

        Returns:
            A new 3D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh3dCreateOptions) else Mesh3dCreateOptions(*args, **kwargs)
        return self._api.create_mesh(Mesh3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_node(self, dimension: SceneKind) -> SceneNodeValue:
        """A new 2D or 3D node value

        Args:
            dimension: The scene dimension.

        Returns:
            A new 2D or 3D node value
        """
        ...

    @overload
    def create_node(self, dimension: SceneKind, layer: Optional[OsbLayer]) -> SceneNodeValue:
        """A new 2D or 3D node value

        Args:
            dimension: The scene dimension.
            layer: The `layer` value.

        Returns:
            A new 2D or 3D node value
        """
        ...

    @overload
    def create_node(self, dimension: SceneKind, layer: Optional[OsbLayer], name: Optional[str]) -> SceneNodeValue:
        """A new 2D or 3D node value

        Args:
            dimension: The scene dimension.
            layer: The `layer` value.
            name: A label for debugging.

        Returns:
            A new 2D or 3D node value
        """
        ...

    @overload
    def create_node(self, options: GeneratorNodeCreateOptions) -> SceneNodeValue:
        """A new 2D or 3D node value

        Args:
            options: A `Generator.createNode` request.

        Returns:
            A new 2D or 3D node value
        """
        ...

    def create_node(self, *args: object, **kwargs: object) -> SceneNodeValue:
        """A new 2D or 3D node value

        Returns:
            A new 2D or 3D node value
        """
        options = args[0] if args and isinstance(args[0], GeneratorNodeCreateOptions) else GeneratorNodeCreateOptions(*args, **kwargs)
        return self._api.create_node(GeneratorNodeCreateRequest(**to_kwargs(options)))

    @overload
    def create_scene(self, kind: SceneKind) -> SceneInput:
        """An empty scene value

        Args:
            kind: The dimension of the empty scene.

        Returns:
            An empty scene value
        """
        ...

    @overload
    def create_scene(self, options: SceneCreateOptions) -> SceneInput:
        """An empty scene value

        Args:
            options: A `Generator.createScene` request: the scene dimension.

        Returns:
            An empty scene value
        """
        ...

    def create_scene(self, *args: object, **kwargs: object) -> SceneInput:
        """An empty scene value

        Returns:
            An empty scene value
        """
        options = args[0] if args and isinstance(args[0], SceneCreateOptions) else SceneCreateOptions(*args, **kwargs)
        return self._api.create_scene(SceneCreateRequest(**to_kwargs(options)))

    @overload
    def create_segment(self, parent: LayerHandle) -> int:
        """The new segment handle

        Args:
            parent: The parent layer handle.

        Returns:
            The new segment handle
        """
        ...

    @overload
    def create_segment(self, options: GeneratorSegmentOptions) -> int:
        """The new segment handle

        Args:
            options: A `Generator.createSegment` request.

        Returns:
            The new segment handle
        """
        ...

    def create_segment(self, *args: object, **kwargs: object) -> int:
        """The new segment handle

        Returns:
            The new segment handle
        """
        options = args[0] if args and isinstance(args[0], GeneratorSegmentOptions) else GeneratorSegmentOptions(*args, **kwargs)
        return self._api.create_segment(GeneratorSegmentRequest(**to_kwargs(options))).layer

    @overload
    def create_sprite(self, dimension: SceneKind, texturePath: str) -> SceneNodeValue:
        """A new 2D or 3D sprite node value

        Args:
            dimension: The scene dimension.
            texturePath: The sprite texture path.

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    @overload
    def create_sprite(self, dimension: SceneKind, texturePath: str, additive: Optional[bool]) -> SceneNodeValue:
        """A new 2D or 3D sprite node value

        Args:
            dimension: The scene dimension.
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    @overload
    def create_sprite(self, dimension: SceneKind, texturePath: str, additive: Optional[bool], origin: Optional[OsbOrigin]) -> SceneNodeValue:
        """A new 2D or 3D sprite node value

        Args:
            dimension: The scene dimension.
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            origin: The `origin` value.

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    @overload
    def create_sprite(self, dimension: SceneKind, texturePath: str, additive: Optional[bool], origin: Optional[OsbOrigin], origin3d: Optional[int]) -> SceneNodeValue:
        """A new 2D or 3D sprite node value

        Args:
            dimension: The scene dimension.
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            origin: The `origin` value.
            origin3d: The 3D anchor origin id (used for `scene3d`).

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    @overload
    def create_sprite(self, options: GeneratorSpriteCreateOptions) -> SceneNodeValue:
        """A new 2D or 3D sprite node value

        Args:
            options: A `Generator.createSprite` request.

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> SceneNodeValue:
        """A new 2D or 3D sprite node value

        Returns:
            A new 2D or 3D sprite node value
        """
        options = args[0] if args and isinstance(args[0], GeneratorSpriteCreateOptions) else GeneratorSpriteCreateOptions(*args, **kwargs)
        return self._api.create_sprite(GeneratorSpriteCreateRequest(**to_kwargs(options)))

    @overload
    def create_triangle(self, texturePath: str) -> Node3dInput:
        """A new 3D triangle node

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """A new 3D triangle node

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int]) -> Node3dInput:
        """A new 3D triangle node

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin id (`0..8`).

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, options: Triangle3dCreateOptions) -> Node3dInput:
        """A new 3D triangle node

        Args:
            options: A `Triangle3d.create` request.

        Returns:
            A new 3D triangle node
        """
        ...

    def create_triangle(self, *args: object, **kwargs: object) -> Node3dInput:
        """A new 3D triangle node

        Returns:
            A new 3D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle3dCreateOptions) else Triangle3dCreateOptions(*args, **kwargs)
        return self._api.create_triangle(Triangle3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_world(self, kind: SceneKind) -> SceneInput:
        """An empty world value

        Args:
            kind: The dimension of the empty scene.

        Returns:
            An empty world value
        """
        ...

    @overload
    def create_world(self, options: SceneCreateOptions) -> SceneInput:
        """An empty world value

        Args:
            options: A `Generator.createScene` request: the scene dimension.

        Returns:
            An empty world value
        """
        ...

    def create_world(self, *args: object, **kwargs: object) -> SceneInput:
        """An empty world value

        Returns:
            An empty world value
        """
        options = args[0] if args and isinstance(args[0], SceneCreateOptions) else SceneCreateOptions(*args, **kwargs)
        return self._api.create_world(SceneCreateRequest(**to_kwargs(options)))

    def generate(self) -> Storyboard:
        """The built storyboard model

        Returns:
            The built storyboard model
        """
        return self._api.generate()

    @overload
    def generate_scene(self, scene: SceneInput) -> Storyboard:
        """The baked storyboard model

        Args:
            scene: The 2D or 3D scene.

        Returns:
            The baked storyboard model
        """
        ...

    @overload
    def generate_scene(self, options: SceneGenerateOptions) -> Storyboard:
        """The baked storyboard model

        Args:
            options: A `Generator.generateScene` request: the scene to bake.

        Returns:
            The baked storyboard model
        """
        ...

    def generate_scene(self, *args: object, **kwargs: object) -> Storyboard:
        """The baked storyboard model

        Returns:
            The baked storyboard model
        """
        options = args[0] if args and isinstance(args[0], SceneGenerateOptions) else SceneGenerateOptions(*args, **kwargs)
        return self._api.generate_scene(SceneGenerateRequest(**to_kwargs(options)))

    @overload
    def get_beatmap(self, name: str) -> Beatmap:
        """The named beatmap, or null

        Args:
            name: The beatmap difficulty name (`version`).

        Returns:
            The named beatmap, or null
        """
        ...

    @overload
    def get_beatmap(self, options: BeatmapNameOptions) -> Beatmap:
        """The named beatmap, or null

        Args:
            options: A request naming a beatmap difficulty.

        Returns:
            The named beatmap, or null
        """
        ...

    def get_beatmap(self, *args: object, **kwargs: object) -> Beatmap:
        """The named beatmap, or null

        Returns:
            The named beatmap, or null
        """
        options = args[0] if args and isinstance(args[0], BeatmapNameOptions) else BeatmapNameOptions(*args, **kwargs)
        return self._api.get_beatmap(BeatmapNameRequest(**to_kwargs(options)))

    @overload
    def get_bitmap(self, path: str) -> BitmapInfo:
        """The image dimensions at an arbitrary path

        Args:
            path: The input file path.

        Returns:
            The image dimensions at an arbitrary path
        """
        ...

    @overload
    def get_bitmap(self, options: PathOptions) -> BitmapInfo:
        """The image dimensions at an arbitrary path

        Args:
            options: A request carrying a single file path.

        Returns:
            The image dimensions at an arbitrary path
        """
        ...

    def get_bitmap(self, *args: object, **kwargs: object) -> BitmapInfo:
        """The image dimensions at an arbitrary path

        Returns:
            The image dimensions at an arbitrary path
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.get_bitmap(PathRequest(**to_kwargs(options)))

    @overload
    def get_fft(self, time: float, magnitudes: int) -> FftResult:
        """The FFT magnitudes

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float]) -> FftResult:
        """The FFT magnitudes

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing]) -> FftResult:
        """The FFT magnitudes

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The `easing` value.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int]) -> FftResult:
        """The FFT magnitudes

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The `easing` value.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float]) -> FftResult:
        """The FFT magnitudes

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The `easing` value.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int]) -> FftResult:
        """The FFT magnitudes

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The `easing` value.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], path: Optional[str]) -> FftResult:
        """The FFT magnitudes

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The `easing` value.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).
            path: Optional audio path (relative to the mapset root) to sample instead of the loaded audio.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], path: Optional[str], splitChannels: Optional[bool]) -> FftResult:
        """The FFT magnitudes

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The `easing` value.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).
            path: Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
            splitChannels: Whether to duplicate each bin into separate channel values.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], path: Optional[str], splitChannels: Optional[bool], stretch: Optional[float]) -> FftResult:
        """The FFT magnitudes

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The `easing` value.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).
            path: Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
            splitChannels: Whether to duplicate each bin into separate channel values.
            stretch: Spectrum stretch factor (1.0 by default).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, options: GetFftOptions) -> FftResult:
        """The FFT magnitudes

        Args:
            options: An FFT request against the runtime's loaded audio.

        Returns:
            The FFT magnitudes
        """
        ...

    def get_fft(self, *args: object, **kwargs: object) -> FftResult:
        """The FFT magnitudes

        Returns:
            The FFT magnitudes
        """
        options = args[0] if args and isinstance(args[0], GetFftOptions) else GetFftOptions(*args, **kwargs)
        return self._api.get_fft(GetFftRequest(**to_kwargs(options)))

    @overload
    def get_fft_frequency(self) -> float:
        """The FFT frequency in hertz

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, customFrequency: Optional[float]) -> float:
        """The FFT frequency in hertz

        Args:
            customFrequency: A positive custom frequency override in hertz.

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, customFrequency: Optional[float], path: Optional[str]) -> float:
        """The FFT frequency in hertz

        Args:
            customFrequency: A positive custom frequency override in hertz.
            path: Optional audio path (relative to the mapset root) to inspect.

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, options: FftFrequencyOptions) -> float:
        """The FFT frequency in hertz

        Args:
            options: Query the FFT frequency for an audio path or custom override.

        Returns:
            The FFT frequency in hertz
        """
        ...

    def get_fft_frequency(self, *args: object, **kwargs: object) -> float:
        """The FFT frequency in hertz

        Returns:
            The FFT frequency in hertz
        """
        options = args[0] if args and isinstance(args[0], FftFrequencyOptions) else FftFrequencyOptions(*args, **kwargs)
        return self._api.get_fft_frequency(FftFrequencyRequest(**to_kwargs(options))).value

    @overload
    def get_layer(self, name: str) -> int:
        """The layer handle

        Args:
            name: The layer name.

        Returns:
            The layer handle
        """
        ...

    @overload
    def get_layer(self, options: LayerHandleOptions) -> int:
        """The layer handle

        Args:
            options: Resolve (or create) a layer by name.

        Returns:
            The layer handle
        """
        ...

    def get_layer(self, *args: object, **kwargs: object) -> int:
        """The layer handle

        Returns:
            The layer handle
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._api.get_layer(LayerHandleRequest(**to_kwargs(options))).layer

    @overload
    def get_mapset_bitmap(self, path: str) -> BitmapInfo:
        """The mapset image dimensions

        Args:
            path: The input file path.

        Returns:
            The mapset image dimensions
        """
        ...

    @overload
    def get_mapset_bitmap(self, options: PathOptions) -> BitmapInfo:
        """The mapset image dimensions

        Args:
            options: A request carrying a single file path.

        Returns:
            The mapset image dimensions
        """
        ...

    def get_mapset_bitmap(self, *args: object, **kwargs: object) -> BitmapInfo:
        """The mapset image dimensions

        Returns:
            The mapset image dimensions
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.get_mapset_bitmap(PathRequest(**to_kwargs(options)))

    @overload
    def get_project_bitmap(self, path: str) -> BitmapInfo:
        """The project image dimensions

        Args:
            path: The input file path.

        Returns:
            The project image dimensions
        """
        ...

    @overload
    def get_project_bitmap(self, options: PathOptions) -> BitmapInfo:
        """The project image dimensions

        Args:
            options: A request carrying a single file path.

        Returns:
            The project image dimensions
        """
        ...

    def get_project_bitmap(self, *args: object, **kwargs: object) -> BitmapInfo:
        """The project image dimensions

        Returns:
            The project image dimensions
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.get_project_bitmap(PathRequest(**to_kwargs(options)))

    def hit_objects(self) -> HitObjectsResult:
        """The active beatmap's hit objects

        Returns:
            The active beatmap's hit objects
        """
        return self._api.hit_objects()

    @overload
    def import_osb(self, text: str) -> int:
        """The sprite count after import

        Args:
            text: The text payload.

        Returns:
            The sprite count after import
        """
        ...

    @overload
    def import_osb(self, options: TextOptions) -> int:
        """The sprite count after import

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The sprite count after import
        """
        ...

    def import_osb(self, *args: object, **kwargs: object) -> int:
        """The sprite count after import

        Returns:
            The sprite count after import
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.import_osb(TextRequest(**to_kwargs(options))).sprite_count

    @overload
    def is_watched(self, path: str) -> bool:
        """Whether the path is a registered dependency

        Args:
            path: The input file path.

        Returns:
            Whether the path is a registered dependency
        """
        ...

    @overload
    def is_watched(self, options: PathOptions) -> bool:
        """Whether the path is a registered dependency

        Args:
            options: A request carrying a single file path.

        Returns:
            Whether the path is a registered dependency
        """
        ...

    def is_watched(self, *args: object, **kwargs: object) -> bool:
        """Whether the path is a registered dependency

        Returns:
            Whether the path is a registered dependency
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.is_watched(PathRequest(**to_kwargs(options))).value

    @overload
    def layer_handle(self, name: str) -> int:
        """The layer handle

        Args:
            name: The layer name.

        Returns:
            The layer handle
        """
        ...

    @overload
    def layer_handle(self, options: LayerHandleOptions) -> int:
        """The layer handle

        Args:
            options: Resolve (or create) a layer by name.

        Returns:
            The layer handle
        """
        ...

    def layer_handle(self, *args: object, **kwargs: object) -> int:
        """The layer handle

        Returns:
            The layer handle
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._api.layer_handle(LayerHandleRequest(**to_kwargs(options))).layer

    @overload
    def load_audio(self, path: str) -> float:
        """The loaded audio duration in milliseconds

        Args:
            path: The input file path.

        Returns:
            The loaded audio duration in milliseconds
        """
        ...

    @overload
    def load_audio(self, options: PathOptions) -> float:
        """The loaded audio duration in milliseconds

        Args:
            options: A request carrying a single file path.

        Returns:
            The loaded audio duration in milliseconds
        """
        ...

    def load_audio(self, *args: object, **kwargs: object) -> float:
        """The loaded audio duration in milliseconds

        Returns:
            The loaded audio duration in milliseconds
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.load_audio(PathRequest(**to_kwargs(options))).audio_duration

    @overload
    def load_beatmap(self, text: str) -> LoadBeatmapResult:
        """A summary of the loaded beatmap

        Args:
            text: The text payload.

        Returns:
            A summary of the loaded beatmap
        """
        ...

    @overload
    def load_beatmap(self, options: TextOptions) -> LoadBeatmapResult:
        """A summary of the loaded beatmap

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            A summary of the loaded beatmap
        """
        ...

    def load_beatmap(self, *args: object, **kwargs: object) -> LoadBeatmapResult:
        """A summary of the loaded beatmap

        Returns:
            A summary of the loaded beatmap
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.load_beatmap(TextRequest(**to_kwargs(options)))

    @overload
    def load_beatmap_file(self, path: str) -> LoadBeatmapResult:
        """A summary of the loaded beatmap

        Args:
            path: The input file path.

        Returns:
            A summary of the loaded beatmap
        """
        ...

    @overload
    def load_beatmap_file(self, options: PathOptions) -> LoadBeatmapResult:
        """A summary of the loaded beatmap

        Args:
            options: A request carrying a single file path.

        Returns:
            A summary of the loaded beatmap
        """
        ...

    def load_beatmap_file(self, *args: object, **kwargs: object) -> LoadBeatmapResult:
        """A summary of the loaded beatmap

        Returns:
            A summary of the loaded beatmap
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.load_beatmap_file(PathRequest(**to_kwargs(options)))

    @overload
    def load_mapset(self, path: str) -> BeatmapsResult:
        """The beatmaps loaded from the mapset directory

        Args:
            path: The input file path.

        Returns:
            The beatmaps loaded from the mapset directory
        """
        ...

    @overload
    def load_mapset(self, options: PathOptions) -> BeatmapsResult:
        """The beatmaps loaded from the mapset directory

        Args:
            options: A request carrying a single file path.

        Returns:
            The beatmaps loaded from the mapset directory
        """
        ...

    def load_mapset(self, *args: object, **kwargs: object) -> BeatmapsResult:
        """The beatmaps loaded from the mapset directory

        Returns:
            The beatmaps loaded from the mapset directory
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.load_mapset(PathRequest(**to_kwargs(options)))

    @overload
    def log(self, text: str) -> None:
        """Acknowledged

        Args:
            text: The text payload.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def log(self, options: TextOptions) -> None:
        """Acknowledged

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            Acknowledged
        """
        ...

    def log(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        self._api.log(TextRequest(**to_kwargs(options)))

    def log_text(self) -> str:
        """The generator log text

        Returns:
            The generator log text
        """
        return self._api.log_text().value

    @overload
    def random(self, max: float, min: float) -> float:
        """A deterministic random value

        Args:
            max: The exclusive upper bound.
            min: The inclusive lower bound.

        Returns:
            A deterministic random value
        """
        ...

    @overload
    def random(self, options: RandomOptions) -> float:
        """A deterministic random value

        Args:
            options: A deterministic random request.

        Returns:
            A deterministic random value
        """
        ...

    def random(self, *args: object, **kwargs: object) -> float:
        """A deterministic random value

        Returns:
            A deterministic random value
        """
        options = args[0] if args and isinstance(args[0], RandomOptions) else RandomOptions(*args, **kwargs)
        return self._api.random(RandomRequest(**to_kwargs(options))).value

    @overload
    def random_int(self, max: int, min: int) -> IntResult:
        """A deterministic random integer in min..max

        Args:
            max: The exclusive upper bound.
            min: The inclusive lower bound.

        Returns:
            A deterministic random integer in min..max
        """
        ...

    @overload
    def random_int(self, options: RandomIntOptions) -> IntResult:
        """A deterministic random integer in min..max

        Args:
            options: An integer random request (`min..max` with an exclusive upper bound).

        Returns:
            A deterministic random integer in min..max
        """
        ...

    def random_int(self, *args: object, **kwargs: object) -> IntResult:
        """A deterministic random integer in min..max

        Returns:
            A deterministic random integer in min..max
        """
        options = args[0] if args and isinstance(args[0], RandomIntOptions) else RandomIntOptions(*args, **kwargs)
        return self._api.random_int(RandomIntRequest(**to_kwargs(options)))

    def random_seed(self) -> SeedResult:
        """The current RNG seed

        Returns:
            The current RNG seed
        """
        return self._api.random_seed()

    @overload
    def read_mapset_file(self, path: str) -> str:
        """The mapset file's text contents

        Args:
            path: The input file path.

        Returns:
            The mapset file's text contents
        """
        ...

    @overload
    def read_mapset_file(self, options: PathOptions) -> str:
        """The mapset file's text contents

        Args:
            options: A request carrying a single file path.

        Returns:
            The mapset file's text contents
        """
        ...

    def read_mapset_file(self, *args: object, **kwargs: object) -> str:
        """The mapset file's text contents

        Returns:
            The mapset file's text contents
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.read_mapset_file(PathRequest(**to_kwargs(options))).value

    @overload
    def read_project_file(self, path: str) -> str:
        """The project file's text contents

        Args:
            path: The input file path.

        Returns:
            The project file's text contents
        """
        ...

    @overload
    def read_project_file(self, options: PathOptions) -> str:
        """The project file's text contents

        Args:
            options: A request carrying a single file path.

        Returns:
            The project file's text contents
        """
        ...

    def read_project_file(self, *args: object, **kwargs: object) -> str:
        """The project file's text contents

        Returns:
            The project file's text contents
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.read_project_file(PathRequest(**to_kwargs(options))).value

    def rollback_transaction(self) -> bool:
        """Whether a transaction was rolled back

        Returns:
            Whether a transaction was rolled back
        """
        return self._api.rollback_transaction().value

    @overload
    def seed(self, seed: int) -> SeedResult:
        """The applied RNG seed

        Args:
            seed: The new RNG seed.

        Returns:
            The applied RNG seed
        """
        ...

    @overload
    def seed(self, options: RandomSeedOptions) -> SeedResult:
        """The applied RNG seed

        Args:
            options: Set the deterministic RNG seed.

        Returns:
            The applied RNG seed
        """
        ...

    def seed(self, *args: object, **kwargs: object) -> SeedResult:
        """The applied RNG seed

        Returns:
            The applied RNG seed
        """
        options = args[0] if args and isinstance(args[0], RandomSeedOptions) else RandomSeedOptions(*args, **kwargs)
        return self._api.seed(RandomSeedRequest(**to_kwargs(options)))

    @overload
    def select_beatmap(self, name: str) -> bool:
        """Whether a beatmap with the name exists and is now active

        Args:
            name: The beatmap difficulty name (`version`).

        Returns:
            Whether a beatmap with the name exists and is now active
        """
        ...

    @overload
    def select_beatmap(self, options: BeatmapNameOptions) -> bool:
        """Whether a beatmap with the name exists and is now active

        Args:
            options: A request naming a beatmap difficulty.

        Returns:
            Whether a beatmap with the name exists and is now active
        """
        ...

    def select_beatmap(self, *args: object, **kwargs: object) -> bool:
        """Whether a beatmap with the name exists and is now active

        Returns:
            Whether a beatmap with the name exists and is now active
        """
        options = args[0] if args and isinstance(args[0], BeatmapNameOptions) else BeatmapNameOptions(*args, **kwargs)
        return self._api.select_beatmap(BeatmapNameRequest(**to_kwargs(options))).value

    @overload
    def set_log(self, text: str) -> None:
        """Acknowledged

        Args:
            text: The text payload.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def set_log(self, options: TextOptions) -> None:
        """Acknowledged

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            Acknowledged
        """
        ...

    def set_log(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        self._api.set_log(TextRequest(**to_kwargs(options)))

    def sprite_count(self) -> int:
        """The storyboard sprite count

        Returns:
            The storyboard sprite count
        """
        return self._api.sprite_count().sprite_count

    def storyboard(self) -> Storyboard:
        """The built storyboard model

        Returns:
            The built storyboard model
        """
        return self._api.storyboard()

    @overload
    def timing_point_at(self, time: float) -> ControlPoint:
        """The active red timing point

        Args:
            time: The time in milliseconds.

        Returns:
            The active red timing point
        """
        ...

    @overload
    def timing_point_at(self, options: TimeOptions) -> ControlPoint:
        """The active red timing point

        Args:
            options: A time query.

        Returns:
            The active red timing point
        """
        ...

    def timing_point_at(self, *args: object, **kwargs: object) -> ControlPoint:
        """The active red timing point

        Returns:
            The active red timing point
        """
        options = args[0] if args and isinstance(args[0], TimeOptions) else TimeOptions(*args, **kwargs)
        return self._api.timing_point_at(TimeRequest(**to_kwargs(options)))

    def timing_points(self) -> TimingPointsResult:
        """The active beatmap's red timing points

        Returns:
            The active beatmap's red timing points
        """
        return self._api.timing_points()

    @overload
    def timing_ticks(self, endTime: float, snapDivisor: int, startTime: float) -> TimingTicksResult:
        """The timing ticks in the requested range

        Args:
            endTime: The range end time in milliseconds.
            snapDivisor: The subdivision count per beat (for example `4` for quarter beats).
            startTime: The range start time in milliseconds.

        Returns:
            The timing ticks in the requested range
        """
        ...

    @overload
    def timing_ticks(self, options: TimingTickSpanOptions) -> TimingTicksResult:
        """The timing ticks in the requested range

        Args:
            options: A runtime `Generator.timingTicks` request against the active beatmap.

        Returns:
            The timing ticks in the requested range
        """
        ...

    def timing_ticks(self, *args: object, **kwargs: object) -> TimingTicksResult:
        """The timing ticks in the requested range

        Returns:
            The timing ticks in the requested range
        """
        options = args[0] if args and isinstance(args[0], TimingTickSpanOptions) else TimingTickSpanOptions(*args, **kwargs)
        return self._api.timing_ticks(TimingTickSpanRequest(**to_kwargs(options)))
