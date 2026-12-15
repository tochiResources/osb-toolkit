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
from ...models.generator_group_request import GeneratorGroupRequest
from ...models.generator_node_create_request import GeneratorNodeCreateRequest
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
from ..options import BeatmapNameOptions, FftFrequencyOptions, GeneratorCameraCreateOptions, GeneratorContextOptions, GeneratorGroupOptions, GeneratorNodeCreateOptions, GeneratorSpriteCreateOptions, GetFftOptions, LayerHandleOptions, Line3dCreateOptions, Mesh3dCreateOptions, PathOptions, RandomIntOptions, RandomOptions, RandomSeedOptions, SceneCreateOptions, SceneGenerateOptions, TextOptions, TimeOptions, TimingTickSpanOptions, Triangle3dCreateOptions, to_kwargs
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
        """Register a project-relative path as a generator dependency for host watching.

        Args:
            path: The input file path.

        Returns:
            The dependency was registered for host watching
        """
        ...

    @overload
    def add_dependency(self, options: PathOptions) -> None:
        """Register a project-relative path as a generator dependency for host watching.

        Args:
            options: A request carrying a single file path.

        Returns:
            The dependency was registered for host watching
        """
        ...

    def add_dependency(self, *args: object, **kwargs: object) -> None:
        """Register a project-relative path as a generator dependency for host watching.

        Returns:
            The dependency was registered for host watching
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        self._api.add_dependency(PathRequest(**to_kwargs(options)))

    def audio_duration(self) -> float:
        """Return the duration of the runtime's loaded audio in milliseconds.

        Returns:
            The loaded audio duration in milliseconds
        """
        return self._api.audio_duration().audio_duration

    def beatmap(self) -> Beatmap:
        """Return the currently selected beatmap, or null when none is loaded.

        Returns:
            The loaded beatmap, or null
        """
        return self._api.beatmap()

    def beatmap_count(self) -> float:
        """Return the number of beatmaps loaded into the generator context.

        Returns:
            The number of loaded beatmaps
        """
        return self._api.beatmap_count().value

    def beatmaps(self) -> BeatmapsResult:
        """Return every beatmap loaded into the generator context.

        Returns:
            The loaded beatmaps
        """
        return self._api.beatmaps()

    def begin_transaction(self) -> None:
        """Snapshot the current storyboard so later changes can be rolled back.

        Returns:
            The storyboard snapshot was recorded for rollback
        """
        self._api.begin_transaction()

    def commit_transaction(self) -> bool:
        """Accept the most recent transaction snapshot and keep its changes.

        Returns:
            Whether a transaction was committed
        """
        return self._api.commit_transaction().value

    @overload
    def configure_context(self) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], mapsetPath: Optional[str]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.
            mapsetPath: The mapset root directory.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], mapsetPath: Optional[str], multithreaded: Optional[bool]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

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
        """Update the generator context paths, name, storyboard folder and RNG seed.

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
        """Update the generator context paths, name, storyboard folder and RNG seed.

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
        """Update the generator context paths, name, storyboard folder and RNG seed.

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
        """Update the generator context paths, name, storyboard folder and RNG seed.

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
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            options: Configure generator context paths and metadata.

        Returns:
            The updated generator context metadata
        """
        ...

    def configure_context(self, *args: object, **kwargs: object) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Returns:
            The updated generator context metadata
        """
        options = args[0] if args and isinstance(args[0], GeneratorContextOptions) else GeneratorContextOptions(*args, **kwargs)
        return self._api.configure_context(GeneratorContextRequest(**to_kwargs(options)))

    def context_info(self) -> GeneratorContextInfo:
        """Return the generator context metadata, log and tracked dependencies.

        Returns:
            The generator context metadata
        """
        return self._api.context_info()

    @overload
    def control_point_at(self, time: float) -> ControlPoint:
        """Return the control point active in the loaded beatmap at a time.

        Args:
            time: The time in milliseconds.

        Returns:
            The active control point, or null
        """
        ...

    @overload
    def control_point_at(self, options: TimeOptions) -> ControlPoint:
        """Return the control point active in the loaded beatmap at a time.

        Args:
            options: A time query.

        Returns:
            The active control point, or null
        """
        ...

    def control_point_at(self, *args: object, **kwargs: object) -> ControlPoint:
        """Return the control point active in the loaded beatmap at a time.

        Returns:
            The active control point, or null
        """
        options = args[0] if args and isinstance(args[0], TimeOptions) else TimeOptions(*args, **kwargs)
        return self._api.control_point_at(TimeRequest(**to_kwargs(options)))

    def control_points(self) -> ControlPointsResult:
        """Return all control points from the loaded beatmap.

        Returns:
            The active beatmap's control points
        """
        return self._api.control_points()

    @overload
    def create_camera(self, dimension: SceneKind) -> SceneCameraValue:
        """Create a 2D or 3D camera reference value for use in a scene.

        Args:
            dimension: The scene dimension.

        Returns:
            A new 2D or 3D camera value
        """
        ...

    @overload
    def create_camera(self, dimension: SceneKind, kind: Optional[Camera3dKind]) -> SceneCameraValue:
        """Create a 2D or 3D camera reference value for use in a scene.

        Args:
            dimension: The scene dimension.
            kind: The 3D projection kind (ignored for 2D cameras).

        Returns:
            A new 2D or 3D camera value
        """
        ...

    @overload
    def create_camera(self, options: GeneratorCameraCreateOptions) -> SceneCameraValue:
        """Create a 2D or 3D camera reference value for use in a scene.

        Args:
            options: Create a 2D or 3D camera reference value for use in a scene.

        Returns:
            A new 2D or 3D camera value
        """
        ...

    def create_camera(self, *args: object, **kwargs: object) -> SceneCameraValue:
        """Create a 2D or 3D camera reference value for use in a scene.

        Returns:
            A new 2D or 3D camera value
        """
        options = args[0] if args and isinstance(args[0], GeneratorCameraCreateOptions) else GeneratorCameraCreateOptions(*args, **kwargs)
        return self._api.create_camera(GeneratorCameraCreateRequest(**to_kwargs(options)))

    @overload
    def create_group(self, parent: LayerHandle) -> int:
        """Create an anonymous nested child group beneath the specified parent layer or group.

        Args:
            parent: The parent layer or group handle.

        Returns:
            The created group handle
        """
        ...

    @overload
    def create_group(self, options: GeneratorGroupOptions) -> int:
        """Create an anonymous nested child group beneath the specified parent layer or group.

        Args:
            options: Create an anonymous nested child group beneath the specified parent layer or group.

        Returns:
            The created group handle
        """
        ...

    def create_group(self, *args: object, **kwargs: object) -> int:
        """Create an anonymous nested child group beneath the specified parent layer or group.

        Returns:
            The created group handle
        """
        options = args[0] if args and isinstance(args[0], GeneratorGroupOptions) else GeneratorGroupOptions(*args, **kwargs)
        return self._api.create_group(GeneratorGroupRequest(**to_kwargs(options))).layer

    @overload
    def create_layer(self, name: str) -> int:
        """Create a named layer with an optional osu! layer assignment and reject duplicate names.

        Args:
            name: The layer name.

        Returns:
            The created layer handle
        """
        ...

    @overload
    def create_layer(self, name: str, osbLayer: Optional[OsbLayer]) -> int:
        """Create a named layer with an optional osu! layer assignment and reject duplicate names.

        Args:
            name: The layer name.
            osbLayer: The standard osu! layer to assign when creating a custom layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.

        Returns:
            The created layer handle
        """
        ...

    @overload
    def create_layer(self, options: LayerHandleOptions) -> int:
        """Create a named layer with an optional osu! layer assignment and reject duplicate names.

        Args:
            options: Create or resolve a layer by name.

        Returns:
            The created layer handle
        """
        ...

    def create_layer(self, *args: object, **kwargs: object) -> int:
        """Create a named layer with an optional osu! layer assignment and reject duplicate names.

        Returns:
            The created layer handle
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._api.create_layer(LayerHandleRequest(**to_kwargs(options))).layer

    @overload
    def create_line(self, texturePath: str) -> Node3dInput:
        """Create a 3D line node referencing a line texture and optional thickness metadata.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """Create a 3D line node referencing a line texture and optional thickness metadata.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int]) -> Node3dInput:
        """Create a 3D line node referencing a line texture and optional thickness metadata.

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
        """Create a 3D line node referencing a line texture and optional thickness metadata.

        Args:
            options: Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 3D line node
        """
        ...

    def create_line(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D line node referencing a line texture and optional thickness metadata.

        Returns:
            A new 3D line node
        """
        options = args[0] if args and isinstance(args[0], Line3dCreateOptions) else Line3dCreateOptions(*args, **kwargs)
        return self._api.create_line(Line3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_mesh(self) -> Node3dInput:
        """Create a 3D mesh node referencing a mesh texture and optional bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create_mesh(self, name: Optional[str]) -> Node3dInput:
        """Create a 3D mesh node referencing a mesh texture and optional bitmap size.

        Args:
            name: A label for debugging.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create_mesh(self, options: Mesh3dCreateOptions) -> Node3dInput:
        """Create a 3D mesh node referencing a mesh texture and optional bitmap size.

        Args:
            options: Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    def create_mesh(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D mesh node referencing a mesh texture and optional bitmap size.

        Returns:
            A new 3D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh3dCreateOptions) else Mesh3dCreateOptions(*args, **kwargs)
        return self._api.create_mesh(Mesh3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_node(self, dimension: SceneKind) -> SceneNodeValue:
        """Create a 2D or 3D scene node value of the requested dimension.

        Args:
            dimension: The scene dimension.

        Returns:
            A new 2D or 3D node value
        """
        ...

    @overload
    def create_node(self, dimension: SceneKind, layer: Optional[OsbLayer]) -> SceneNodeValue:
        """Create a 2D or 3D scene node value of the requested dimension.

        Args:
            dimension: The scene dimension.
            layer: The osu! layer.

        Returns:
            A new 2D or 3D node value
        """
        ...

    @overload
    def create_node(self, dimension: SceneKind, layer: Optional[OsbLayer], name: Optional[str]) -> SceneNodeValue:
        """Create a 2D or 3D scene node value of the requested dimension.

        Args:
            dimension: The scene dimension.
            layer: The osu! layer.
            name: A label for debugging.

        Returns:
            A new 2D or 3D node value
        """
        ...

    @overload
    def create_node(self, options: GeneratorNodeCreateOptions) -> SceneNodeValue:
        """Create a 2D or 3D scene node value of the requested dimension.

        Args:
            options: Create a 2D or 3D scene node value of the requested dimension.

        Returns:
            A new 2D or 3D node value
        """
        ...

    def create_node(self, *args: object, **kwargs: object) -> SceneNodeValue:
        """Create a 2D or 3D scene node value of the requested dimension.

        Returns:
            A new 2D or 3D node value
        """
        options = args[0] if args and isinstance(args[0], GeneratorNodeCreateOptions) else GeneratorNodeCreateOptions(*args, **kwargs)
        return self._api.create_node(GeneratorNodeCreateRequest(**to_kwargs(options)))

    @overload
    def create_scene(self, kind: SceneKind) -> SceneInput:
        """Create an empty 2D or 3D scene value for building a baked storyboard.

        Args:
            kind: The dimension of the empty scene.

        Returns:
            An empty scene value
        """
        ...

    @overload
    def create_scene(self, options: SceneCreateOptions) -> SceneInput:
        """Create an empty 2D or 3D scene value for building a baked storyboard.

        Args:
            options: A `Generator.createScene` request: the scene dimension.

        Returns:
            An empty scene value
        """
        ...

    def create_scene(self, *args: object, **kwargs: object) -> SceneInput:
        """Create an empty 2D or 3D scene value for building a baked storyboard.

        Returns:
            An empty scene value
        """
        options = args[0] if args and isinstance(args[0], SceneCreateOptions) else SceneCreateOptions(*args, **kwargs)
        return self._api.create_scene(SceneCreateRequest(**to_kwargs(options)))

    @overload
    def create_sprite(self, dimension: SceneKind, texturePath: str) -> SceneNodeValue:
        """Create a 2D or 3D sprite node value of the requested dimension.

        Args:
            dimension: The scene dimension.
            texturePath: The sprite texture path.

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    @overload
    def create_sprite(self, dimension: SceneKind, texturePath: str, additive: Optional[bool]) -> SceneNodeValue:
        """Create a 2D or 3D sprite node value of the requested dimension.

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
        """Create a 2D or 3D sprite node value of the requested dimension.

        Args:
            dimension: The scene dimension.
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            origin: The 2D anchor origin (used for `scene2d`).

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    @overload
    def create_sprite(self, dimension: SceneKind, texturePath: str, additive: Optional[bool], origin: Optional[OsbOrigin], origin3d: Optional[int]) -> SceneNodeValue:
        """Create a 2D or 3D sprite node value of the requested dimension.

        Args:
            dimension: The scene dimension.
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            origin: The 2D anchor origin (used for `scene2d`).
            origin3d: The 3D anchor origin id (used for `scene3d`).

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    @overload
    def create_sprite(self, options: GeneratorSpriteCreateOptions) -> SceneNodeValue:
        """Create a 2D or 3D sprite node value of the requested dimension.

        Args:
            options: Create a 2D or 3D sprite node value of the requested dimension.

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> SceneNodeValue:
        """Create a 2D or 3D sprite node value of the requested dimension.

        Returns:
            A new 2D or 3D sprite node value
        """
        options = args[0] if args and isinstance(args[0], GeneratorSpriteCreateOptions) else GeneratorSpriteCreateOptions(*args, **kwargs)
        return self._api.create_sprite(GeneratorSpriteCreateRequest(**to_kwargs(options)))

    @overload
    def create_triangle(self, texturePath: str) -> Node3dInput:
        """Create a 3D triangle node referencing a triangle texture.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """Create a 3D triangle node referencing a triangle texture.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int]) -> Node3dInput:
        """Create a 3D triangle node referencing a triangle texture.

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
        """Create a 3D triangle node referencing a triangle texture.

        Args:
            options: Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 3D triangle node
        """
        ...

    def create_triangle(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D triangle node referencing a triangle texture.

        Returns:
            A new 3D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle3dCreateOptions) else Triangle3dCreateOptions(*args, **kwargs)
        return self._api.create_triangle(Triangle3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_world(self, kind: SceneKind) -> SceneInput:
        """Create an empty world value for composing scene geometry.

        Args:
            kind: The dimension of the empty scene.

        Returns:
            An empty world value
        """
        ...

    @overload
    def create_world(self, options: SceneCreateOptions) -> SceneInput:
        """Create an empty world value for composing scene geometry.

        Args:
            options: A `Generator.createScene` request: the scene dimension.

        Returns:
            An empty world value
        """
        ...

    def create_world(self, *args: object, **kwargs: object) -> SceneInput:
        """Create an empty world value for composing scene geometry.

        Returns:
            An empty world value
        """
        options = args[0] if args and isinstance(args[0], SceneCreateOptions) else SceneCreateOptions(*args, **kwargs)
        return self._api.create_world(SceneCreateRequest(**to_kwargs(options)))

    def generate(self) -> Storyboard:
        """Build and return the storyboard model authored through the generator runtime.

        Returns:
            The built storyboard model
        """
        return self._api.generate()

    @overload
    def generate_scene(self, scene: SceneInput) -> Storyboard:
        """Bake a 2D or 3D scene into a storyboard model.

        Args:
            scene: The 2D or 3D scene.

        Returns:
            The baked storyboard model
        """
        ...

    @overload
    def generate_scene(self, options: SceneGenerateOptions) -> Storyboard:
        """Bake a 2D or 3D scene into a storyboard model.

        Args:
            options: A `Generator.generateScene` request: the scene to bake.

        Returns:
            The baked storyboard model
        """
        ...

    def generate_scene(self, *args: object, **kwargs: object) -> Storyboard:
        """Bake a 2D or 3D scene into a storyboard model.

        Returns:
            The baked storyboard model
        """
        options = args[0] if args and isinstance(args[0], SceneGenerateOptions) else SceneGenerateOptions(*args, **kwargs)
        return self._api.generate_scene(SceneGenerateRequest(**to_kwargs(options)))

    @overload
    def get_beatmap(self, name: str) -> Beatmap:
        """Return a loaded beatmap by difficulty name, or null when it is missing.

        Args:
            name: The beatmap difficulty name (`version`).

        Returns:
            The named beatmap, or null
        """
        ...

    @overload
    def get_beatmap(self, options: BeatmapNameOptions) -> Beatmap:
        """Return a loaded beatmap by difficulty name, or null when it is missing.

        Args:
            options: A request naming a beatmap difficulty.

        Returns:
            The named beatmap, or null
        """
        ...

    def get_beatmap(self, *args: object, **kwargs: object) -> Beatmap:
        """Return a loaded beatmap by difficulty name, or null when it is missing.

        Returns:
            The named beatmap, or null
        """
        options = args[0] if args and isinstance(args[0], BeatmapNameOptions) else BeatmapNameOptions(*args, **kwargs)
        return self._api.get_beatmap(BeatmapNameRequest(**to_kwargs(options)))

    @overload
    def get_bitmap(self, path: str) -> BitmapInfo:
        """Read image dimensions and metadata from an arbitrary file path.

        Args:
            path: The input file path.

        Returns:
            The image dimensions at an arbitrary path
        """
        ...

    @overload
    def get_bitmap(self, options: PathOptions) -> BitmapInfo:
        """Read image dimensions and metadata from an arbitrary file path.

        Args:
            options: A request carrying a single file path.

        Returns:
            The image dimensions at an arbitrary path
        """
        ...

    def get_bitmap(self, *args: object, **kwargs: object) -> BitmapInfo:
        """Read image dimensions and metadata from an arbitrary file path.

        Returns:
            The image dimensions at an arbitrary path
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.get_bitmap(PathRequest(**to_kwargs(options)))

    @overload
    def get_fft(self, time: float, magnitudes: int) -> FftResult:
        """Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float]) -> FftResult:
        """Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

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
        """Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int]) -> FftResult:
        """Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float]) -> FftResult:
        """Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int]) -> FftResult:
        """Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], path: Optional[str]) -> FftResult:
        """Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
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
        """Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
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
        """Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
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
        """Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

        Args:
            options: An FFT request against the runtime's loaded audio.

        Returns:
            The FFT magnitudes
        """
        ...

    def get_fft(self, *args: object, **kwargs: object) -> FftResult:
        """Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

        Returns:
            The FFT magnitudes
        """
        options = args[0] if args and isinstance(args[0], GetFftOptions) else GetFftOptions(*args, **kwargs)
        return self._api.get_fft(GetFftRequest(**to_kwargs(options)))

    @overload
    def get_fft_frequency(self) -> float:
        """Return the dominant or custom FFT frequency for the loaded audio.

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, customFrequency: Optional[float]) -> float:
        """Return the dominant or custom FFT frequency for the loaded audio.

        Args:
            customFrequency: A positive custom frequency override in hertz.

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, customFrequency: Optional[float], path: Optional[str]) -> float:
        """Return the dominant or custom FFT frequency for the loaded audio.

        Args:
            customFrequency: A positive custom frequency override in hertz.
            path: Optional audio path (relative to the mapset root) to inspect.

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, options: FftFrequencyOptions) -> float:
        """Return the dominant or custom FFT frequency for the loaded audio.

        Args:
            options: Query the FFT frequency for an audio path or custom override.

        Returns:
            The FFT frequency in hertz
        """
        ...

    def get_fft_frequency(self, *args: object, **kwargs: object) -> float:
        """Return the dominant or custom FFT frequency for the loaded audio.

        Returns:
            The FFT frequency in hertz
        """
        options = args[0] if args and isinstance(args[0], FftFrequencyOptions) else FftFrequencyOptions(*args, **kwargs)
        return self._api.get_fft_frequency(FftFrequencyRequest(**to_kwargs(options))).value

    @overload
    def get_layer(self, name: str) -> int:
        """Resolve a layer by name, creating a custom layer on first use with an optional osu! layer assignment.

        Args:
            name: The layer name.

        Returns:
            The resolved layer handle
        """
        ...

    @overload
    def get_layer(self, name: str, osbLayer: Optional[OsbLayer]) -> int:
        """Resolve a layer by name, creating a custom layer on first use with an optional osu! layer assignment.

        Args:
            name: The layer name.
            osbLayer: The standard osu! layer to assign when creating a custom layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.

        Returns:
            The resolved layer handle
        """
        ...

    @overload
    def get_layer(self, options: LayerHandleOptions) -> int:
        """Resolve a layer by name, creating a custom layer on first use with an optional osu! layer assignment.

        Args:
            options: Create or resolve a layer by name.

        Returns:
            The resolved layer handle
        """
        ...

    def get_layer(self, *args: object, **kwargs: object) -> int:
        """Resolve a layer by name, creating a custom layer on first use with an optional osu! layer assignment.

        Returns:
            The resolved layer handle
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._api.get_layer(LayerHandleRequest(**to_kwargs(options))).layer

    @overload
    def get_mapset_bitmap(self, path: str) -> BitmapInfo:
        """Read image dimensions from a path relative to the mapset root.

        Args:
            path: The input file path.

        Returns:
            The mapset image dimensions
        """
        ...

    @overload
    def get_mapset_bitmap(self, options: PathOptions) -> BitmapInfo:
        """Read image dimensions from a path relative to the mapset root.

        Args:
            options: A request carrying a single file path.

        Returns:
            The mapset image dimensions
        """
        ...

    def get_mapset_bitmap(self, *args: object, **kwargs: object) -> BitmapInfo:
        """Read image dimensions from a path relative to the mapset root.

        Returns:
            The mapset image dimensions
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.get_mapset_bitmap(PathRequest(**to_kwargs(options)))

    @overload
    def get_project_bitmap(self, path: str) -> BitmapInfo:
        """Read image dimensions from a path relative to the project root.

        Args:
            path: The input file path.

        Returns:
            The project image dimensions
        """
        ...

    @overload
    def get_project_bitmap(self, options: PathOptions) -> BitmapInfo:
        """Read image dimensions from a path relative to the project root.

        Args:
            options: A request carrying a single file path.

        Returns:
            The project image dimensions
        """
        ...

    def get_project_bitmap(self, *args: object, **kwargs: object) -> BitmapInfo:
        """Read image dimensions from a path relative to the project root.

        Returns:
            The project image dimensions
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.get_project_bitmap(PathRequest(**to_kwargs(options)))

    def hit_objects(self) -> HitObjectsResult:
        """Return the hit objects from the loaded beatmap.

        Returns:
            The active beatmap's hit objects
        """
        return self._api.hit_objects()

    @overload
    def import_osb(self, text: str) -> int:
        """Import .osb storyboard text into the active storyboard and return its sprite count.

        Args:
            text: The text payload.

        Returns:
            The sprite count after import
        """
        ...

    @overload
    def import_osb(self, options: TextOptions) -> int:
        """Import .osb storyboard text into the active storyboard and return its sprite count.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The sprite count after import
        """
        ...

    def import_osb(self, *args: object, **kwargs: object) -> int:
        """Import .osb storyboard text into the active storyboard and return its sprite count.

        Returns:
            The sprite count after import
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.import_osb(TextRequest(**to_kwargs(options))).sprite_count

    @overload
    def is_watched(self, path: str) -> bool:
        """Return whether a path is registered as a generator dependency.

        Args:
            path: The input file path.

        Returns:
            Whether the path is a registered dependency
        """
        ...

    @overload
    def is_watched(self, options: PathOptions) -> bool:
        """Return whether a path is registered as a generator dependency.

        Args:
            options: A request carrying a single file path.

        Returns:
            Whether the path is a registered dependency
        """
        ...

    def is_watched(self, *args: object, **kwargs: object) -> bool:
        """Return whether a path is registered as a generator dependency.

        Returns:
            Whether the path is a registered dependency
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.is_watched(PathRequest(**to_kwargs(options))).value

    @overload
    def layer_handle(self, name: str) -> int:
        """Resolve a layer handle by name, creating a custom layer on first use with an optional osu! layer assignment.

        Args:
            name: The layer name.

        Returns:
            The resolved layer handle
        """
        ...

    @overload
    def layer_handle(self, name: str, osbLayer: Optional[OsbLayer]) -> int:
        """Resolve a layer handle by name, creating a custom layer on first use with an optional osu! layer assignment.

        Args:
            name: The layer name.
            osbLayer: The standard osu! layer to assign when creating a custom layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.

        Returns:
            The resolved layer handle
        """
        ...

    @overload
    def layer_handle(self, options: LayerHandleOptions) -> int:
        """Resolve a layer handle by name, creating a custom layer on first use with an optional osu! layer assignment.

        Args:
            options: Create or resolve a layer by name.

        Returns:
            The resolved layer handle
        """
        ...

    def layer_handle(self, *args: object, **kwargs: object) -> int:
        """Resolve a layer handle by name, creating a custom layer on first use with an optional osu! layer assignment.

        Returns:
            The resolved layer handle
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._api.layer_handle(LayerHandleRequest(**to_kwargs(options))).layer

    @overload
    def load_audio(self, path: str) -> float:
        """Load a WAV audio file into the generator context and return its duration.

        Args:
            path: The input file path.

        Returns:
            The loaded audio duration in milliseconds
        """
        ...

    @overload
    def load_audio(self, options: PathOptions) -> float:
        """Load a WAV audio file into the generator context and return its duration.

        Args:
            options: A request carrying a single file path.

        Returns:
            The loaded audio duration in milliseconds
        """
        ...

    def load_audio(self, *args: object, **kwargs: object) -> float:
        """Load a WAV audio file into the generator context and return its duration.

        Returns:
            The loaded audio duration in milliseconds
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.load_audio(PathRequest(**to_kwargs(options))).audio_duration

    @overload
    def load_beatmap(self, text: str) -> LoadBeatmapResult:
        """Parse .osu text and make it the active beatmap.

        Args:
            text: The text payload.

        Returns:
            A summary of the loaded beatmap
        """
        ...

    @overload
    def load_beatmap(self, options: TextOptions) -> LoadBeatmapResult:
        """Parse .osu text and make it the active beatmap.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            A summary of the loaded beatmap
        """
        ...

    def load_beatmap(self, *args: object, **kwargs: object) -> LoadBeatmapResult:
        """Parse .osu text and make it the active beatmap.

        Returns:
            A summary of the loaded beatmap
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.load_beatmap(TextRequest(**to_kwargs(options)))

    @overload
    def load_beatmap_file(self, path: str) -> LoadBeatmapResult:
        """Parse a .osu file and make it the active beatmap.

        Args:
            path: The input file path.

        Returns:
            A summary of the loaded beatmap
        """
        ...

    @overload
    def load_beatmap_file(self, options: PathOptions) -> LoadBeatmapResult:
        """Parse a .osu file and make it the active beatmap.

        Args:
            options: A request carrying a single file path.

        Returns:
            A summary of the loaded beatmap
        """
        ...

    def load_beatmap_file(self, *args: object, **kwargs: object) -> LoadBeatmapResult:
        """Parse a .osu file and make it the active beatmap.

        Returns:
            A summary of the loaded beatmap
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.load_beatmap_file(PathRequest(**to_kwargs(options)))

    @overload
    def load_mapset(self, path: str) -> BeatmapsResult:
        """Load every .osu file from a mapset directory into the context.

        Args:
            path: The input file path.

        Returns:
            The beatmaps loaded from the mapset directory
        """
        ...

    @overload
    def load_mapset(self, options: PathOptions) -> BeatmapsResult:
        """Load every .osu file from a mapset directory into the context.

        Args:
            options: A request carrying a single file path.

        Returns:
            The beatmaps loaded from the mapset directory
        """
        ...

    def load_mapset(self, *args: object, **kwargs: object) -> BeatmapsResult:
        """Load every .osu file from a mapset directory into the context.

        Returns:
            The beatmaps loaded from the mapset directory
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.load_mapset(PathRequest(**to_kwargs(options)))

    @overload
    def log(self, text: str) -> None:
        """Append a line to the generator log.

        Args:
            text: The text payload.

        Returns:
            The line was appended to the generator log
        """
        ...

    @overload
    def log(self, options: TextOptions) -> None:
        """Append a line to the generator log.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The line was appended to the generator log
        """
        ...

    def log(self, *args: object, **kwargs: object) -> None:
        """Append a line to the generator log.

        Returns:
            The line was appended to the generator log
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        self._api.log(TextRequest(**to_kwargs(options)))

    def log_text(self) -> str:
        """Return the accumulated generator log text.

        Returns:
            The generator log text
        """
        return self._api.log_text().value

    @overload
    def random(self, max: float, min: float) -> float:
        """Return a deterministic random number in the requested range.

        Args:
            max: The exclusive upper bound.
            min: The inclusive lower bound.

        Returns:
            A deterministic random value
        """
        ...

    @overload
    def random(self, options: RandomOptions) -> float:
        """Return a deterministic random number in the requested range.

        Args:
            options: A deterministic random request.

        Returns:
            A deterministic random value
        """
        ...

    def random(self, *args: object, **kwargs: object) -> float:
        """Return a deterministic random number in the requested range.

        Returns:
            A deterministic random value
        """
        options = args[0] if args and isinstance(args[0], RandomOptions) else RandomOptions(*args, **kwargs)
        return self._api.random(RandomRequest(**to_kwargs(options))).value

    @overload
    def random_int(self, max: int, min: int) -> IntResult:
        """Return a deterministic random 64-bit integer in the requested range.

        Args:
            max: The exclusive upper bound.
            min: The inclusive lower bound.

        Returns:
            A deterministic random integer in min..max
        """
        ...

    @overload
    def random_int(self, options: RandomIntOptions) -> IntResult:
        """Return a deterministic random 64-bit integer in the requested range.

        Args:
            options: An integer random request (`min..max` with an exclusive upper bound).

        Returns:
            A deterministic random integer in min..max
        """
        ...

    def random_int(self, *args: object, **kwargs: object) -> IntResult:
        """Return a deterministic random 64-bit integer in the requested range.

        Returns:
            A deterministic random integer in min..max
        """
        options = args[0] if args and isinstance(args[0], RandomIntOptions) else RandomIntOptions(*args, **kwargs)
        return self._api.random_int(RandomIntRequest(**to_kwargs(options)))

    def random_seed(self) -> SeedResult:
        """Return the current deterministic RNG seed.

        Returns:
            The current RNG seed
        """
        return self._api.random_seed()

    @overload
    def read_mapset_file(self, path: str) -> str:
        """Read a text file relative to the mapset root.

        Args:
            path: The input file path.

        Returns:
            The mapset file's text contents
        """
        ...

    @overload
    def read_mapset_file(self, options: PathOptions) -> str:
        """Read a text file relative to the mapset root.

        Args:
            options: A request carrying a single file path.

        Returns:
            The mapset file's text contents
        """
        ...

    def read_mapset_file(self, *args: object, **kwargs: object) -> str:
        """Read a text file relative to the mapset root.

        Returns:
            The mapset file's text contents
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.read_mapset_file(PathRequest(**to_kwargs(options))).value

    @overload
    def read_project_file(self, path: str) -> str:
        """Read a text file relative to the project root.

        Args:
            path: The input file path.

        Returns:
            The project file's text contents
        """
        ...

    @overload
    def read_project_file(self, options: PathOptions) -> str:
        """Read a text file relative to the project root.

        Args:
            options: A request carrying a single file path.

        Returns:
            The project file's text contents
        """
        ...

    def read_project_file(self, *args: object, **kwargs: object) -> str:
        """Read a text file relative to the project root.

        Returns:
            The project file's text contents
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.read_project_file(PathRequest(**to_kwargs(options))).value

    def rollback_transaction(self) -> bool:
        """Restore the storyboard to the most recent transaction snapshot.

        Returns:
            Whether a transaction was rolled back
        """
        return self._api.rollback_transaction().value

    @overload
    def seed(self, seed: int) -> SeedResult:
        """Set the generator's deterministic RNG seed and return it.

        Args:
            seed: The new RNG seed.

        Returns:
            The applied RNG seed
        """
        ...

    @overload
    def seed(self, options: RandomSeedOptions) -> SeedResult:
        """Set the generator's deterministic RNG seed and return it.

        Args:
            options: Set the deterministic RNG seed.

        Returns:
            The applied RNG seed
        """
        ...

    def seed(self, *args: object, **kwargs: object) -> SeedResult:
        """Set the generator's deterministic RNG seed and return it.

        Returns:
            The applied RNG seed
        """
        options = args[0] if args and isinstance(args[0], RandomSeedOptions) else RandomSeedOptions(*args, **kwargs)
        return self._api.seed(RandomSeedRequest(**to_kwargs(options)))

    @overload
    def select_beatmap(self, name: str) -> bool:
        """Select a loaded beatmap by difficulty name and report whether it exists.

        Args:
            name: The beatmap difficulty name (`version`).

        Returns:
            Whether a beatmap with the name exists and is now active
        """
        ...

    @overload
    def select_beatmap(self, options: BeatmapNameOptions) -> bool:
        """Select a loaded beatmap by difficulty name and report whether it exists.

        Args:
            options: A request naming a beatmap difficulty.

        Returns:
            Whether a beatmap with the name exists and is now active
        """
        ...

    def select_beatmap(self, *args: object, **kwargs: object) -> bool:
        """Select a loaded beatmap by difficulty name and report whether it exists.

        Returns:
            Whether a beatmap with the name exists and is now active
        """
        options = args[0] if args and isinstance(args[0], BeatmapNameOptions) else BeatmapNameOptions(*args, **kwargs)
        return self._api.select_beatmap(BeatmapNameRequest(**to_kwargs(options))).value

    @overload
    def set_log(self, text: str) -> None:
        """Replace the generator log text.

        Args:
            text: The text payload.

        Returns:
            The generator log text was replaced
        """
        ...

    @overload
    def set_log(self, options: TextOptions) -> None:
        """Replace the generator log text.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The generator log text was replaced
        """
        ...

    def set_log(self, *args: object, **kwargs: object) -> None:
        """Replace the generator log text.

        Returns:
            The generator log text was replaced
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        self._api.set_log(TextRequest(**to_kwargs(options)))

    def sprite_count(self) -> int:
        """Return the number of sprites in the generated storyboard.

        Returns:
            The storyboard sprite count
        """
        return self._api.sprite_count().sprite_count

    def storyboard(self) -> Storyboard:
        """Return the current storyboard model built by the generator.

        Returns:
            The built storyboard model
        """
        return self._api.storyboard()

    @overload
    def timing_point_at(self, time: float) -> ControlPoint:
        """Return the red timing point active in the loaded beatmap at a time.

        Args:
            time: The time in milliseconds.

        Returns:
            The active red timing point
        """
        ...

    @overload
    def timing_point_at(self, options: TimeOptions) -> ControlPoint:
        """Return the red timing point active in the loaded beatmap at a time.

        Args:
            options: A time query.

        Returns:
            The active red timing point
        """
        ...

    def timing_point_at(self, *args: object, **kwargs: object) -> ControlPoint:
        """Return the red timing point active in the loaded beatmap at a time.

        Returns:
            The active red timing point
        """
        options = args[0] if args and isinstance(args[0], TimeOptions) else TimeOptions(*args, **kwargs)
        return self._api.timing_point_at(TimeRequest(**to_kwargs(options)))

    def timing_points(self) -> TimingPointsResult:
        """Return the red timing points from the loaded beatmap.

        Returns:
            The active beatmap's red timing points
        """
        return self._api.timing_points()

    @overload
    def timing_ticks(self, endTime: float, snapDivisor: int, startTime: float) -> TimingTicksResult:
        """Generate timing ticks over a span using the loaded beatmap.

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
        """Generate timing ticks over a span using the loaded beatmap.

        Args:
            options: A runtime `Generator.timingTicks` request against the active beatmap.

        Returns:
            The timing ticks in the requested range
        """
        ...

    def timing_ticks(self, *args: object, **kwargs: object) -> TimingTicksResult:
        """Generate timing ticks over a span using the loaded beatmap.

        Returns:
            The timing ticks in the requested range
        """
        options = args[0] if args and isinstance(args[0], TimingTickSpanOptions) else TimingTickSpanOptions(*args, **kwargs)
        return self._api.timing_ticks(TimingTickSpanRequest(**to_kwargs(options)))
