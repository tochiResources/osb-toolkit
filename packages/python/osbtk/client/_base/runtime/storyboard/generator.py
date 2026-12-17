from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.generator_api import GeneratorAPI
from osbtk.models.api.timeline.active_item_result import ActiveItemResult
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.api.beatmap.beatmap_name_request import BeatmapNameRequest
from osbtk.models.api.beatmap.beatmaps_result import BeatmapsResult
from osbtk.models.image.bitmap_info import BitmapInfo
from osbtk.models.scene.camera2d import Camera2d
from osbtk.models.scene.camera3d import Camera3d
from osbtk.models.scene.camera3d_kind import Camera3dKind
from osbtk.models.beatmap.control_point import ControlPoint
from osbtk.models.api.beatmap.control_points_result import ControlPointsResult
from osbtk.models.scene.dimension_kind import DimensionKind
from osbtk.models.easing.easing import Easing
from osbtk.models.api.audio.fft_frequency_request import FftFrequencyRequest
from osbtk.models.api.audio.fft_result import FftResult
from osbtk.models.core.filesystem_context import FilesystemContext
from osbtk.models.api.storyboard.generator_assign_difficulty_request import GeneratorAssignDifficultyRequest
from osbtk.models.api.storyboard.generator_assign_mapset_request import GeneratorAssignMapsetRequest
from osbtk.models.api.storyboard.generator_camera2d_create_request import GeneratorCamera2dCreateRequest
from osbtk.models.api.storyboard.generator_camera3d_create_request import GeneratorCamera3dCreateRequest
from osbtk.models.storyboard.generator_context_info import GeneratorContextInfo
from osbtk.models.api.storyboard.generator_context_request import GeneratorContextRequest
from osbtk.models.api.storyboard.generator_object_request import GeneratorObjectRequest
from osbtk.models.api.storyboard.generator_select_difficulty_request import GeneratorSelectDifficultyRequest
from osbtk.models.api.storyboard.generator_select_mapset_request import GeneratorSelectMapsetRequest
from osbtk.models.api.storyboard.generator_timeline_create_request import GeneratorTimelineCreateRequest
from osbtk.models.api.storyboard.generator_timeline_info_request import GeneratorTimelineInfoRequest
from osbtk.models.api.storyboard.generator_timeline_select_request import GeneratorTimelineSelectRequest
from osbtk.models.api.audio.get_fft_request import GetFftRequest
from osbtk.models.api.beatmap.hit_objects_result import HitObjectsResult
from osbtk.models.api.core.int_result import IntResult
from osbtk.models.keyframe.keyframe1 import Keyframe1
from osbtk.models.keyframe.keyframe3 import Keyframe3
from osbtk.models.keyframe.keyframe4 import Keyframe4
from osbtk.models.api.storyboard.layer_handle_request import LayerHandleRequest
from osbtk.models.api.beatmap.load_beatmap_result import LoadBeatmapResult
from osbtk.models.timeline.mapset import Mapset
from osbtk.models.scene.node2d import Node2d
from osbtk.models.api.scene.node2d_create_request import Node2dCreateRequest
from osbtk.models.scene.node3d import Node3d
from osbtk.models.api.scene.node3d_create_request import Node3dCreateRequest
from osbtk.models.api.scene.optional_world_result import OptionalWorldResult
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.api.curve.path_request import PathRequest
from osbtk.models.api.core.random_int_request import RandomIntRequest
from osbtk.models.api.core.random_request import RandomRequest
from osbtk.models.api.core.random_seed_request import RandomSeedRequest
from osbtk.models.scene.scene import Scene
from osbtk.models.scene.scene2d import Scene2d
from osbtk.models.scene.scene3d import Scene3d
from osbtk.models.scene.scene_camera_value import SceneCameraValue
from osbtk.models.api.scene.scene_create_request import SceneCreateRequest
from osbtk.models.api.scene.scene_generate_request import SceneGenerateRequest
from osbtk.models.api.scene.scene_list_result import SceneListResult
from osbtk.models.api.core.seed_result import SeedResult
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.models.api.text.text_request import TextRequest
from osbtk.models.api.timeline.time_request import TimeRequest
from osbtk.models.timeline.timeline_context import TimelineContext
from osbtk.models.timeline.timeline_context_info import TimelineContextInfo
from osbtk.models.api.beatmap.timing_points_result import TimingPointsResult
from osbtk.models.api.beatmap.timing_tick_span_request import TimingTickSpanRequest
from osbtk.models.api.beatmap.timing_ticks_result import TimingTicksResult
from osbtk.models.scene.transform_timeline3d import TransformTimeline3d
from osbtk.models.scene.world import World
from osbtk.models.api.scene.world_create_request import WorldCreateRequest
from osbtk.models.scene.world_space import WorldSpace
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import BeatmapNameOptions, FftFrequencyOptions, GeneratorAssignDifficultyOptions, GeneratorAssignMapsetOptions, GeneratorCamera2dCreateOptions, GeneratorCamera3dCreateOptions, GeneratorContextOptions, GeneratorSelectDifficultyOptions, GeneratorSelectMapsetOptions, GeneratorTimelineCreateOptions, GeneratorTimelineInfoOptions, GeneratorTimelineSelectOptions, GetFftOptions, LayerHandleOptions, Node2dCreateOptions, Node3dCreateOptions, PathOptions, RandomIntOptions, RandomOptions, RandomSeedOptions, SceneCreateOptions, SceneGenerateOptions, TextRequestOptions, TimeOptions, TimingTickSpanOptions, WorldCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from osbtk.client.runtime.audio.audio import Audio
    from osbtk.client.runtime.storyboard.group import Group
    from osbtk.client.runtime.storyboard.layer import Layer
    from osbtk.client.runtime.storyboard.sprite import Sprite


class Generator(Disposable, ABC):
    """The osb_client `Generator` abstract base client."""

    def __init__(self, configuration: ApiClient, api: GeneratorAPI) -> None:
        """Binds this client to its generated API client."""
        self._configuration = configuration
        self._api = api
        self._client_closed = False
        self._client_lease = None

    def close(self) -> None:
        """Releases this client's native bridge, if it owns one."""
        if self._client_closed:
            return
        self._client_closed = True
        lease = getattr(self, "_client_lease", None)
        if lease is not None:
            lease.close()

    def dispose(self) -> None:
        """Disposes this client. Alias for :meth:`close`."""
        self.close()

    @property
    def closed(self) -> bool:
        """Whether this client has been closed."""
        return self._client_closed

    def __enter__(self) -> "Generator":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @abstractmethod
    def _create_layer_client(self, handle: int) -> Layer:
        """Creates the public layer client for a layer handle."""

    @abstractmethod
    def _create_group_client(self, handle: int) -> Group:
        """Creates the public group client for a layer handle."""

    @abstractmethod
    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:
        """Creates the public sprite client for a layer/sprite handle pair."""

    @abstractmethod
    def _create_audio_client(self) -> Audio:
        """Creates the public audio client sharing this generator runtime."""

    @overload
    def active_context(self) -> TimelineContextInfo:
        """Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.

        Returns:
            The active timeline context information
        """
        ...

    @overload
    def active_context(self, time: Optional[float]) -> TimelineContextInfo:
        """Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.

        Args:
            time: The time in milliseconds used for the BPM sample (default `0`).

        Returns:
            The active timeline context information
        """
        ...

    @overload
    def active_context(self, time: Optional[float], timeline: Optional[int]) -> TimelineContextInfo:
        """Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.

        Args:
            time: The time in milliseconds used for the BPM sample (default `0`).
            timeline: The target timeline index (defaults to the active timeline).

        Returns:
            The active timeline context information
        """
        ...

    @overload
    def active_context(self, options: GeneratorTimelineInfoOptions) -> TimelineContextInfo:
        """Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.

        Args:
            options: A generator runtime timeline context info query.

        Returns:
            The active timeline context information
        """
        ...

    def active_context(self, *args: object, **kwargs: object) -> TimelineContextInfo:
        """Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.

        Returns:
            The active timeline context information
        """
        options = args[0] if args and isinstance(args[0], GeneratorTimelineInfoOptions) else GeneratorTimelineInfoOptions(*args, **kwargs)
        return self._api.active_context(GeneratorTimelineInfoRequest(**to_kwargs(options)))

    @overload
    def active_timeline(self) -> ActiveItemResult:
        """Select the active timeline at a time: the active-command timeline with the largest index.

        Returns:
            The active timeline selection
        """
        ...

    @overload
    def active_timeline(self, time: Optional[float]) -> ActiveItemResult:
        """Select the active timeline at a time: the active-command timeline with the largest index.

        Args:
            time: The time in milliseconds used for the BPM sample (default `0`).

        Returns:
            The active timeline selection
        """
        ...

    @overload
    def active_timeline(self, time: Optional[float], timeline: Optional[int]) -> ActiveItemResult:
        """Select the active timeline at a time: the active-command timeline with the largest index.

        Args:
            time: The time in milliseconds used for the BPM sample (default `0`).
            timeline: The target timeline index (defaults to the active timeline).

        Returns:
            The active timeline selection
        """
        ...

    @overload
    def active_timeline(self, options: GeneratorTimelineInfoOptions) -> ActiveItemResult:
        """Select the active timeline at a time: the active-command timeline with the largest index.

        Args:
            options: A generator runtime timeline context info query.

        Returns:
            The active timeline selection
        """
        ...

    def active_timeline(self, *args: object, **kwargs: object) -> ActiveItemResult:
        """Select the active timeline at a time: the active-command timeline with the largest index.

        Returns:
            The active timeline selection
        """
        options = args[0] if args and isinstance(args[0], GeneratorTimelineInfoOptions) else GeneratorTimelineInfoOptions(*args, **kwargs)
        return self._api.active_timeline(GeneratorTimelineInfoRequest(**to_kwargs(options)))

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

    @overload
    def assign_difficulty(self, beatmap: Beatmap) -> TimelineContextInfo:
        """Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.

        Args:
            beatmap: The `.osu` beatmap difficulty to assign.

        Returns:
            The updated timeline context information
        """
        ...

    @overload
    def assign_difficulty(self, beatmap: Beatmap, mapset: Optional[str]) -> TimelineContextInfo:
        """Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.

        Args:
            beatmap: The `.osu` beatmap difficulty to assign.
            mapset: The target mapset name (defaults to the active mapset).

        Returns:
            The updated timeline context information
        """
        ...

    @overload
    def assign_difficulty(self, beatmap: Beatmap, mapset: Optional[str], select: Optional[bool]) -> TimelineContextInfo:
        """Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.

        Args:
            beatmap: The `.osu` beatmap difficulty to assign.
            mapset: The target mapset name (defaults to the active mapset).
            select: Whether to activate the difficulty (default `true`).

        Returns:
            The updated timeline context information
        """
        ...

    @overload
    def assign_difficulty(self, beatmap: Beatmap, mapset: Optional[str], select: Optional[bool], timeline: Optional[int]) -> TimelineContextInfo:
        """Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.

        Args:
            beatmap: The `.osu` beatmap difficulty to assign.
            mapset: The target mapset name (defaults to the active mapset).
            select: Whether to activate the difficulty (default `true`).
            timeline: The target timeline index (defaults to the active timeline).

        Returns:
            The updated timeline context information
        """
        ...

    @overload
    def assign_difficulty(self, options: GeneratorAssignDifficultyOptions) -> TimelineContextInfo:
        """Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.

        Args:
            options: A generator runtime difficulty assignment request.

        Returns:
            The updated timeline context information
        """
        ...

    def assign_difficulty(self, *args: object, **kwargs: object) -> TimelineContextInfo:
        """Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.

        Returns:
            The updated timeline context information
        """
        options = args[0] if args and isinstance(args[0], GeneratorAssignDifficultyOptions) else GeneratorAssignDifficultyOptions(*args, **kwargs)
        return self._api.assign_difficulty(GeneratorAssignDifficultyRequest(**to_kwargs(options)))

    @overload
    def assign_mapset(self, mapset: Mapset) -> TimelineContextInfo:
        """Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.

        Args:
            mapset: The mapset to assign.

        Returns:
            The updated timeline context information
        """
        ...

    @overload
    def assign_mapset(self, mapset: Mapset, select: Optional[bool]) -> TimelineContextInfo:
        """Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.

        Args:
            mapset: The mapset to assign.
            select: Whether to activate the mapset (default `true`).

        Returns:
            The updated timeline context information
        """
        ...

    @overload
    def assign_mapset(self, mapset: Mapset, select: Optional[bool], timeline: Optional[int]) -> TimelineContextInfo:
        """Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.

        Args:
            mapset: The mapset to assign.
            select: Whether to activate the mapset (default `true`).
            timeline: The target timeline index (defaults to the active timeline).

        Returns:
            The updated timeline context information
        """
        ...

    @overload
    def assign_mapset(self, options: GeneratorAssignMapsetOptions) -> TimelineContextInfo:
        """Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.

        Args:
            options: A generator runtime mapset assignment request.

        Returns:
            The updated timeline context information
        """
        ...

    def assign_mapset(self, *args: object, **kwargs: object) -> TimelineContextInfo:
        """Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.

        Returns:
            The updated timeline context information
        """
        options = args[0] if args and isinstance(args[0], GeneratorAssignMapsetOptions) else GeneratorAssignMapsetOptions(*args, **kwargs)
        return self._api.assign_mapset(GeneratorAssignMapsetRequest(**to_kwargs(options)))

    def audio_duration(self) -> float:
        """Return the duration of the runtime's loaded audio in milliseconds.

        Returns:
            The loaded audio duration in milliseconds
        """
        return self._api.audio_duration().audio_duration

    @overload
    def beat_duration_at(self, time: float) -> float:
        """Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.

        Args:
            time: The time in milliseconds.

        Returns:
            The active beatmap beat duration at the queried time
        """
        ...

    @overload
    def beat_duration_at(self, options: TimeOptions) -> float:
        """Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.

        Args:
            options: A time query.

        Returns:
            The active beatmap beat duration at the queried time
        """
        ...

    def beat_duration_at(self, *args: object, **kwargs: object) -> float:
        """Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.

        Returns:
            The active beatmap beat duration at the queried time
        """
        options = args[0] if args and isinstance(args[0], TimeOptions) else TimeOptions(*args, **kwargs)
        return self._api.beat_duration_at(TimeRequest(**to_kwargs(options))).value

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

    @overload
    def bpm_at(self, time: float) -> float:
        """Return the active beatmap's BPM at a time, preferring the active timeline difficulty.

        Args:
            time: The time in milliseconds.

        Returns:
            The active beatmap BPM at the queried time
        """
        ...

    @overload
    def bpm_at(self, options: TimeOptions) -> float:
        """Return the active beatmap's BPM at a time, preferring the active timeline difficulty.

        Args:
            options: A time query.

        Returns:
            The active beatmap BPM at the queried time
        """
        ...

    def bpm_at(self, *args: object, **kwargs: object) -> float:
        """Return the active beatmap's BPM at a time, preferring the active timeline difficulty.

        Returns:
            The active beatmap BPM at the queried time
        """
        options = args[0] if args and isinstance(args[0], TimeOptions) else TimeOptions(*args, **kwargs)
        return self._api.bpm_at(TimeRequest(**to_kwargs(options))).value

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
    def configure_context(self, baseName: Optional[str], filesystem: Optional[FilesystemContext]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.
            filesystem: The filesystem context (`native` or `memory`; default `native`).

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], filesystem: Optional[FilesystemContext], height: Optional[float]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.
            filesystem: The filesystem context (`native` or `memory`; default `native`).
            height: The storyboard height in pixels (default `480`).

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], filesystem: Optional[FilesystemContext], height: Optional[float], mapsetPath: Optional[str]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.
            filesystem: The filesystem context (`native` or `memory`; default `native`).
            height: The storyboard height in pixels (default `480`).
            mapsetPath: The mapset root directory.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], filesystem: Optional[FilesystemContext], height: Optional[float], mapsetPath: Optional[str], multithreaded: Optional[bool]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.
            filesystem: The filesystem context (`native` or `memory`; default `native`).
            height: The storyboard height in pixels (default `480`).
            mapsetPath: The mapset root directory.
            multithreaded: Whether the effect is marked multithreaded.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], filesystem: Optional[FilesystemContext], height: Optional[float], mapsetPath: Optional[str], multithreaded: Optional[bool], name: Optional[str]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.
            filesystem: The filesystem context (`native` or `memory`; default `native`).
            height: The storyboard height in pixels (default `480`).
            mapsetPath: The mapset root directory.
            multithreaded: Whether the effect is marked multithreaded.
            name: The script name.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], filesystem: Optional[FilesystemContext], height: Optional[float], mapsetPath: Optional[str], multithreaded: Optional[bool], name: Optional[str], projectPath: Optional[str]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.
            filesystem: The filesystem context (`native` or `memory`; default `native`).
            height: The storyboard height in pixels (default `480`).
            mapsetPath: The mapset root directory.
            multithreaded: Whether the effect is marked multithreaded.
            name: The script name.
            projectPath: The project root directory.

        Returns:
            The updated generator context metadata
        """
        ...

    @overload
    def configure_context(self, baseName: Optional[str], filesystem: Optional[FilesystemContext], height: Optional[float], mapsetPath: Optional[str], multithreaded: Optional[bool], name: Optional[str], projectPath: Optional[str], randomSeed: Optional[int]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.
            filesystem: The filesystem context (`native` or `memory`; default `native`).
            height: The storyboard height in pixels (default `480`).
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
    def configure_context(self, baseName: Optional[str], filesystem: Optional[FilesystemContext], height: Optional[float], mapsetPath: Optional[str], multithreaded: Optional[bool], name: Optional[str], projectPath: Optional[str], randomSeed: Optional[int], storyboardFolder: Optional[str]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.
            filesystem: The filesystem context (`native` or `memory`; default `native`).
            height: The storyboard height in pixels (default `480`).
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
    def configure_context(self, baseName: Optional[str], filesystem: Optional[FilesystemContext], height: Optional[float], mapsetPath: Optional[str], multithreaded: Optional[bool], name: Optional[str], projectPath: Optional[str], randomSeed: Optional[int], storyboardFolder: Optional[str], width: Optional[float]) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.
            filesystem: The filesystem context (`native` or `memory`; default `native`).
            height: The storyboard height in pixels (default `480`).
            mapsetPath: The mapset root directory.
            multithreaded: Whether the effect is marked multithreaded.
            name: The script name.
            projectPath: The project root directory.
            randomSeed: Optionally reseed the deterministic RNG.
            storyboardFolder: The storyboard folder name.
            width: The storyboard width in pixels (default `640`).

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

    def create_audio(self) -> Audio:
        """Create an audio client bound to this generator's runtime.

        Returns:
            The audio client is ready
        """
        self._api.create_audio()
        return self._create_audio_client()

    @overload
    def create_camera2d(self) -> Camera2d:
        """Create an empty 2D camera value for use in a world.

        Returns:
            A new 2D camera value
        """
        ...

    @overload
    def create_camera2d(self, index: Optional[int]) -> Camera2d:
        """Create an empty 2D camera value for use in a world.

        Args:
            index: An optional camera selection index.

        Returns:
            A new 2D camera value
        """
        ...

    @overload
    def create_camera2d(self, index: Optional[int], name: Optional[str]) -> Camera2d:
        """Create an empty 2D camera value for use in a world.

        Args:
            index: An optional camera selection index.
            name: An optional camera name for generator lookups.

        Returns:
            A new 2D camera value
        """
        ...

    @overload
    def create_camera2d(self, options: GeneratorCamera2dCreateOptions) -> Camera2d:
        """Create an empty 2D camera value for use in a world.

        Args:
            options: Create a 2D camera value for a generator runtime.

        Returns:
            A new 2D camera value
        """
        ...

    def create_camera2d(self, *args: object, **kwargs: object) -> Camera2d:
        """Create an empty 2D camera value for use in a world.

        Returns:
            A new 2D camera value
        """
        options = args[0] if args and isinstance(args[0], GeneratorCamera2dCreateOptions) else GeneratorCamera2dCreateOptions(*args, **kwargs)
        return self._api.create_camera2d(GeneratorCamera2dCreateRequest(**to_kwargs(options)))

    @overload
    def create_camera3d(self) -> Camera3d:
        """Create an empty 3D camera value for use in a world.

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create_camera3d(self, index: Optional[int]) -> Camera3d:
        """Create an empty 3D camera value for use in a world.

        Args:
            index: An optional camera selection index.

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create_camera3d(self, index: Optional[int], kind: Optional[Camera3dKind]) -> Camera3d:
        """Create an empty 3D camera value for use in a world.

        Args:
            index: An optional camera selection index.
            kind: The 3D projection kind (default perspective).

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create_camera3d(self, index: Optional[int], kind: Optional[Camera3dKind], name: Optional[str]) -> Camera3d:
        """Create an empty 3D camera value for use in a world.

        Args:
            index: An optional camera selection index.
            kind: The 3D projection kind (default perspective).
            name: An optional camera name for generator lookups.

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create_camera3d(self, options: GeneratorCamera3dCreateOptions) -> Camera3d:
        """Create an empty 3D camera value for use in a world.

        Args:
            options: Create a 3D camera value for a generator runtime.

        Returns:
            A new 3D camera value
        """
        ...

    def create_camera3d(self, *args: object, **kwargs: object) -> Camera3d:
        """Create an empty 3D camera value for use in a world.

        Returns:
            A new 3D camera value
        """
        options = args[0] if args and isinstance(args[0], GeneratorCamera3dCreateOptions) else GeneratorCamera3dCreateOptions(*args, **kwargs)
        return self._api.create_camera3d(GeneratorCamera3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_group(self, name: str) -> Group:
        """Create an anonymous nested child group beneath a layer selected like getLayer.

        Args:
            name: The layer name.

        Returns:
            The created group handle
        """
        ...

    @overload
    def create_group(self, name: str, osbLayer: Optional[OsbLayer]) -> Group:
        """Create an anonymous nested child group beneath a layer selected like getLayer.

        Args:
            name: The layer name.
            osbLayer: The osu! layer assignment applied on first creation.

        Returns:
            The created group handle
        """
        ...

    @overload
    def create_group(self, index: int) -> Group:
        """Create an anonymous nested child group beneath a layer selected like getLayer.

        Args:
            index: The layer index to look up.

        Returns:
            The created group handle
        """
        ...

    @overload
    def create_group(self, index: int, osbLayer: Optional[OsbLayer]) -> Group:
        """Create an anonymous nested child group beneath a layer selected like getLayer.

        Args:
            index: The layer index to look up.
            osbLayer: Optional osu! layer filter that constrains the index search.

        Returns:
            The created group handle
        """
        ...

    @overload
    def create_group(self, options: LayerHandleOptions) -> Group:
        """Create an anonymous nested child group beneath a layer selected like getLayer.

        Args:
            options: Resolve or create a layer by name or index.

        Returns:
            The created group handle
        """
        ...

    def create_group(self, *args: object, **kwargs: object) -> Group:
        """Create an anonymous nested child group beneath a layer selected like getLayer.

        Args:
            options: Resolve or create a layer by name or index.

        Returns:
            The created group handle
        """
        if args and isinstance(args[0], LayerHandleOptions):
            options = args[0]
        else:
            values = dict(kwargs)
            if "osb_layer" in values and "osbLayer" not in values:
                values["osbLayer"] = values.pop("osb_layer")
            if args:
                first = args[0]
                if isinstance(first, bool):
                    raise TypeError("A layer name or index is required")
                if isinstance(first, int):
                    values.setdefault("index", first)
                elif first is not None:
                    values.setdefault("name", first)
                if len(args) > 1 and args[1] is not None:
                    values.setdefault("osbLayer", args[1])
            options = LayerHandleOptions(**values)
        resolved = self._api.get_layer(LayerHandleRequest(**to_kwargs(options)))
        handle = self._api.create_group(LayerHandleRequest(layer_handle=resolved.layer, **to_kwargs(options)))
        return self._create_group_client(handle.layer)

    @overload
    def create_node2d(self) -> Node2d:
        """Create an empty 2D group node with an optional layer and name.

        Returns:
            A new 2D group node value
        """
        ...

    @overload
    def create_node2d(self, layer: Optional[OsbLayer]) -> Node2d:
        """Create an empty 2D group node with an optional layer and name.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.

        Returns:
            A new 2D group node value
        """
        ...

    @overload
    def create_node2d(self, layer: Optional[OsbLayer], name: Optional[str]) -> Node2d:
        """Create an empty 2D group node with an optional layer and name.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.
            name: A label for debugging.

        Returns:
            A new 2D group node value
        """
        ...

    @overload
    def create_node2d(self, options: Node2dCreateOptions) -> Node2d:
        """Create an empty 2D group node with an optional layer and name.

        Args:
            options: Create an empty 2D group node with an optional name and layer.

        Returns:
            A new 2D group node value
        """
        ...

    def create_node2d(self, *args: object, **kwargs: object) -> Node2d:
        """Create an empty 2D group node with an optional layer and name.

        Returns:
            A new 2D group node value
        """
        options = args[0] if args and isinstance(args[0], Node2dCreateOptions) else Node2dCreateOptions(*args, **kwargs)
        return self._api.create_node2d(Node2dCreateRequest(**to_kwargs(options)))

    @overload
    def create_node3d(self) -> Node3d:
        """Create an empty 3D group node with an optional layer and name.

        Returns:
            A new 3D group node value
        """
        ...

    @overload
    def create_node3d(self, layer: Optional[OsbLayer]) -> Node3d:
        """Create an empty 3D group node with an optional layer and name.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.

        Returns:
            A new 3D group node value
        """
        ...

    @overload
    def create_node3d(self, layer: Optional[OsbLayer], name: Optional[str]) -> Node3d:
        """Create an empty 3D group node with an optional layer and name.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.
            name: A label for debugging.

        Returns:
            A new 3D group node value
        """
        ...

    @overload
    def create_node3d(self, options: Node3dCreateOptions) -> Node3d:
        """Create an empty 3D group node with an optional layer and name.

        Args:
            options: A `Node3d.create` request: an empty group node.

        Returns:
            A new 3D group node value
        """
        ...

    def create_node3d(self, *args: object, **kwargs: object) -> Node3d:
        """Create an empty 3D group node with an optional layer and name.

        Returns:
            A new 3D group node value
        """
        options = args[0] if args and isinstance(args[0], Node3dCreateOptions) else Node3dCreateOptions(*args, **kwargs)
        return self._api.create_node3d(Node3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_scene2d(self) -> Scene2d:
        """Create an empty 2D scene value for building a baked storyboard.

        Returns:
            A new empty 2D scene value
        """
        ...

    @overload
    def create_scene2d(self, index: Optional[int]) -> Scene2d:
        """Create an empty 2D scene value for building a baked storyboard.

        Args:
            index: An optional scene selection index.

        Returns:
            A new empty 2D scene value
        """
        ...

    @overload
    def create_scene2d(self, index: Optional[int], name: Optional[str]) -> Scene2d:
        """Create an empty 2D scene value for building a baked storyboard.

        Args:
            index: An optional scene selection index.
            name: An optional scene name for generator lookups.

        Returns:
            A new empty 2D scene value
        """
        ...

    @overload
    def create_scene2d(self, options: SceneCreateOptions) -> Scene2d:
        """Create an empty 2D scene value for building a baked storyboard.

        Args:
            options: A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.

        Returns:
            A new empty 2D scene value
        """
        ...

    def create_scene2d(self, *args: object, **kwargs: object) -> Scene2d:
        """Create an empty 2D scene value for building a baked storyboard.

        Returns:
            A new empty 2D scene value
        """
        options = args[0] if args and isinstance(args[0], SceneCreateOptions) else SceneCreateOptions(*args, **kwargs)
        return self._api.create_scene2d(SceneCreateRequest(**to_kwargs(options)))

    @overload
    def create_scene3d(self) -> Scene3d:
        """Create an empty 3D scene value for building a baked storyboard.

        Returns:
            A new empty 3D scene value
        """
        ...

    @overload
    def create_scene3d(self, index: Optional[int]) -> Scene3d:
        """Create an empty 3D scene value for building a baked storyboard.

        Args:
            index: An optional scene selection index.

        Returns:
            A new empty 3D scene value
        """
        ...

    @overload
    def create_scene3d(self, index: Optional[int], name: Optional[str]) -> Scene3d:
        """Create an empty 3D scene value for building a baked storyboard.

        Args:
            index: An optional scene selection index.
            name: An optional scene name for generator lookups.

        Returns:
            A new empty 3D scene value
        """
        ...

    @overload
    def create_scene3d(self, options: SceneCreateOptions) -> Scene3d:
        """Create an empty 3D scene value for building a baked storyboard.

        Args:
            options: A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.

        Returns:
            A new empty 3D scene value
        """
        ...

    def create_scene3d(self, *args: object, **kwargs: object) -> Scene3d:
        """Create an empty 3D scene value for building a baked storyboard.

        Returns:
            A new empty 3D scene value
        """
        options = args[0] if args and isinstance(args[0], SceneCreateOptions) else SceneCreateOptions(*args, **kwargs)
        return self._api.create_scene3d(SceneCreateRequest(**to_kwargs(options)))

    @overload
    def create_timeline(self) -> TimelineContext:
        """Create a timeline context and append it to the runtime's world when one exists.

        Returns:
            The new timeline context
        """
        ...

    @overload
    def create_timeline(self, index: Optional[int]) -> TimelineContext:
        """Create a timeline context and append it to the runtime's world when one exists.

        Args:
            index: The timeline's selection index.

        Returns:
            The new timeline context
        """
        ...

    @overload
    def create_timeline(self, index: Optional[int], name: Optional[str]) -> TimelineContext:
        """Create a timeline context and append it to the runtime's world when one exists.

        Args:
            index: The timeline's selection index.
            name: An optional label for the timeline.

        Returns:
            The new timeline context
        """
        ...

    @overload
    def create_timeline(self, options: GeneratorTimelineCreateOptions) -> TimelineContext:
        """Create a timeline context and append it to the runtime's world when one exists.

        Args:
            options: Wire request for `Generator.createTimeline` with its payload fields.

        Returns:
            The new timeline context
        """
        ...

    def create_timeline(self, *args: object, **kwargs: object) -> TimelineContext:
        """Create a timeline context and append it to the runtime's world when one exists.

        Returns:
            The new timeline context
        """
        options = args[0] if args and isinstance(args[0], GeneratorTimelineCreateOptions) else GeneratorTimelineCreateOptions(*args, **kwargs)
        return self._api.create_timeline(GeneratorTimelineCreateRequest(**to_kwargs(options)))

    @overload
    def create_world(self) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.
            scale: World-root scale keyframes applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]], space: Optional[WorldSpace]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.
            scale: World-root scale keyframes applied to elements in the world.
            space: The world space configuration.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]], space: Optional[WorldSpace], timeline: Optional[TransformTimeline3d]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.
            scale: World-root scale keyframes applied to elements in the world.
            space: The world space configuration.
            timeline: The world node's per-field transform timeline applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]], space: Optional[WorldSpace], timeline: Optional[TransformTimeline3d], zDepth: Optional[List[Keyframe1]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.
            scale: World-root scale keyframes applied to elements in the world.
            space: The world space configuration.
            timeline: The world node's per-field transform timeline applied to elements in the world.
            zDepth: World-root depth-offset keyframes applied to elements in the world.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, options: WorldCreateOptions) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Args:
            options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.

        Returns:
            The created world value
        """
        ...

    def create_world(self, *args: object, **kwargs: object) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

        Returns:
            The created world value
        """
        options = args[0] if args and isinstance(args[0], WorldCreateOptions) else WorldCreateOptions(*args, **kwargs)
        return self._api.create_world(WorldCreateRequest(**to_kwargs(options)))

    def generate(self) -> Storyboard:
        """Build and return the storyboard model authored through the generator runtime.

        Returns:
            The built storyboard model
        """
        return self._api.generate()

    @overload
    def generate_scene(self, scene: Scene) -> Storyboard:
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
    def get_camera(self, index: int) -> SceneCameraValue:
        """Find a generator or world camera by index or name.

        Args:
            index: The Camera index to look up.

        Returns:
            The matching camera value
        """
        ...

    @overload
    def get_camera(self, name: str) -> SceneCameraValue:
        """Find a generator or world camera by index or name.

        Args:
            name: The Camera name to look up.

        Returns:
            The matching camera value
        """
        ...

    def get_camera(self, *args: object, **kwargs: object) -> SceneCameraValue:
        """Find a generator or world camera by index or name.

        Args:
            indexOrName: The Camera index or name to look up.

        Returns:
            The matching camera value
        """
        values = dict(kwargs)
        if args:
            first = args[0]
            if isinstance(first, bool):
                raise TypeError("An index or name is required")
            if isinstance(first, int):
                values.setdefault("index", first)
            elif first is not None:
                values.setdefault("name", first)
        request = GeneratorObjectRequest(index=values.get("index"), name=values.get("name"))
        return self._api.get_camera(request)

    @overload
    def get_camera2d(self, index: int) -> Camera2d:
        """Find a 2D generator or world camera by index or name.

        Args:
            index: The Camera2d index to look up.

        Returns:
            The matching 2D camera value
        """
        ...

    @overload
    def get_camera2d(self, name: str) -> Camera2d:
        """Find a 2D generator or world camera by index or name.

        Args:
            name: The Camera2d name to look up.

        Returns:
            The matching 2D camera value
        """
        ...

    def get_camera2d(self, *args: object, **kwargs: object) -> Camera2d:
        """Find a 2D generator or world camera by index or name.

        Args:
            indexOrName: The Camera2d index or name to look up.

        Returns:
            The matching 2D camera value
        """
        values = dict(kwargs)
        if args:
            first = args[0]
            if isinstance(first, bool):
                raise TypeError("An index or name is required")
            if isinstance(first, int):
                values.setdefault("index", first)
            elif first is not None:
                values.setdefault("name", first)
        request = GeneratorObjectRequest(index=values.get("index"), name=values.get("name"))
        return self._api.get_camera2d(request)

    @overload
    def get_camera3d(self, index: int) -> Camera3d:
        """Find a 3D generator or world camera by index or name.

        Args:
            index: The Camera3d index to look up.

        Returns:
            The matching 3D camera value
        """
        ...

    @overload
    def get_camera3d(self, name: str) -> Camera3d:
        """Find a 3D generator or world camera by index or name.

        Args:
            name: The Camera3d name to look up.

        Returns:
            The matching 3D camera value
        """
        ...

    def get_camera3d(self, *args: object, **kwargs: object) -> Camera3d:
        """Find a 3D generator or world camera by index or name.

        Args:
            indexOrName: The Camera3d index or name to look up.

        Returns:
            The matching 3D camera value
        """
        values = dict(kwargs)
        if args:
            first = args[0]
            if isinstance(first, bool):
                raise TypeError("An index or name is required")
            if isinstance(first, int):
                values.setdefault("index", first)
            elif first is not None:
                values.setdefault("name", first)
        request = GeneratorObjectRequest(index=values.get("index"), name=values.get("name"))
        return self._api.get_camera3d(request)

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
    def get_group(self, index: int) -> Group:
        """Find a storyboard group by index or name.

        Args:
            index: The Group index to look up.

        Returns:
            The matching group handle
        """
        ...

    @overload
    def get_group(self, name: str) -> Group:
        """Find a storyboard group by index or name.

        Args:
            name: The Group name to look up.

        Returns:
            The matching group handle
        """
        ...

    def get_group(self, *args: object, **kwargs: object) -> Group:
        """Find a storyboard group by index or name.

        Args:
            indexOrName: The Group index or name to look up.

        Returns:
            The matching group handle
        """
        values = dict(kwargs)
        if args:
            first = args[0]
            if isinstance(first, bool):
                raise TypeError("An index or name is required")
            if isinstance(first, int):
                values.setdefault("index", first)
            elif first is not None:
                values.setdefault("name", first)
        request = GeneratorObjectRequest(index=values.get("index"), name=values.get("name"))
        handle = self._api.get_group(request)
        return self._create_group_client(handle.layer)

    @overload
    def get_layer(self, name: str) -> Layer:
        """Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.

        Args:
            name: The layer name.

        Returns:
            The resolved layer handle
        """
        ...

    @overload
    def get_layer(self, name: str, osbLayer: Optional[OsbLayer]) -> Layer:
        """Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.

        Args:
            name: The layer name.
            osbLayer: The osu! layer assignment applied on first creation.

        Returns:
            The resolved layer handle
        """
        ...

    @overload
    def get_layer(self, index: int) -> Layer:
        """Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.

        Args:
            index: The layer index to look up.

        Returns:
            The resolved layer handle
        """
        ...

    @overload
    def get_layer(self, index: int, osbLayer: Optional[OsbLayer]) -> Layer:
        """Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.

        Args:
            index: The layer index to look up.
            osbLayer: Optional osu! layer filter that constrains the index search.

        Returns:
            The resolved layer handle
        """
        ...

    @overload
    def get_layer(self, options: LayerHandleOptions) -> Layer:
        """Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.

        Args:
            options: Resolve or create a layer by name or index.

        Returns:
            The resolved layer handle
        """
        ...

    def get_layer(self, *args: object, **kwargs: object) -> Layer:
        """Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.

        Args:
            options: Resolve or create a layer by name or index.

        Returns:
            The resolved layer handle
        """
        if args and isinstance(args[0], LayerHandleOptions):
            options = args[0]
        else:
            values = dict(kwargs)
            if "osb_layer" in values and "osbLayer" not in values:
                values["osbLayer"] = values.pop("osb_layer")
            if args:
                first = args[0]
                if isinstance(first, bool):
                    raise TypeError("A layer name or index is required")
                if isinstance(first, int):
                    values.setdefault("index", first)
                elif first is not None:
                    values.setdefault("name", first)
                if len(args) > 1 and args[1] is not None:
                    values.setdefault("osbLayer", args[1])
            options = LayerHandleOptions(**values)
        return self._create_layer_client(self._api.get_layer(LayerHandleRequest(**to_kwargs(options))).layer)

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
    def get_node(self, index: int) -> Node3d:
        """Find a generator or scene node by index or name.

        Args:
            index: The Node index to look up.

        Returns:
            The matching node value
        """
        ...

    @overload
    def get_node(self, name: str) -> Node3d:
        """Find a generator or scene node by index or name.

        Args:
            name: The Node name to look up.

        Returns:
            The matching node value
        """
        ...

    def get_node(self, *args: object, **kwargs: object) -> Node3d:
        """Find a generator or scene node by index or name.

        Args:
            indexOrName: The Node index or name to look up.

        Returns:
            The matching node value
        """
        values = dict(kwargs)
        if args:
            first = args[0]
            if isinstance(first, bool):
                raise TypeError("An index or name is required")
            if isinstance(first, int):
                values.setdefault("index", first)
            elif first is not None:
                values.setdefault("name", first)
        request = GeneratorObjectRequest(index=values.get("index"), name=values.get("name"))
        return self._api.get_node(request)

    @overload
    def get_node2d(self, index: int) -> Node2d:
        """Find a generator or 2D scene node by index or name.

        Args:
            index: The Node2d index to look up.

        Returns:
            The matching 2D node value
        """
        ...

    @overload
    def get_node2d(self, name: str) -> Node2d:
        """Find a generator or 2D scene node by index or name.

        Args:
            name: The Node2d name to look up.

        Returns:
            The matching 2D node value
        """
        ...

    def get_node2d(self, *args: object, **kwargs: object) -> Node2d:
        """Find a generator or 2D scene node by index or name.

        Args:
            indexOrName: The Node2d index or name to look up.

        Returns:
            The matching 2D node value
        """
        values = dict(kwargs)
        if args:
            first = args[0]
            if isinstance(first, bool):
                raise TypeError("An index or name is required")
            if isinstance(first, int):
                values.setdefault("index", first)
            elif first is not None:
                values.setdefault("name", first)
        request = GeneratorObjectRequest(index=values.get("index"), name=values.get("name"))
        return self._api.get_node2d(request)

    @overload
    def get_node3d(self, index: int) -> Node3d:
        """Find a generator or 3D scene node by index or name.

        Args:
            index: The Node3d index to look up.

        Returns:
            The matching 3D node value
        """
        ...

    @overload
    def get_node3d(self, name: str) -> Node3d:
        """Find a generator or 3D scene node by index or name.

        Args:
            name: The Node3d name to look up.

        Returns:
            The matching 3D node value
        """
        ...

    def get_node3d(self, *args: object, **kwargs: object) -> Node3d:
        """Find a generator or 3D scene node by index or name.

        Args:
            indexOrName: The Node3d index or name to look up.

        Returns:
            The matching 3D node value
        """
        values = dict(kwargs)
        if args:
            first = args[0]
            if isinstance(first, bool):
                raise TypeError("An index or name is required")
            if isinstance(first, int):
                values.setdefault("index", first)
            elif first is not None:
                values.setdefault("name", first)
        request = GeneratorObjectRequest(index=values.get("index"), name=values.get("name"))
        return self._api.get_node3d(request)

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

    @overload
    def get_scene(self, index: int) -> Scene:
        """Find a generator scene by index or name.

        Args:
            index: The Scene index to look up.

        Returns:
            The matching scene value
        """
        ...

    @overload
    def get_scene(self, name: str) -> Scene:
        """Find a generator scene by index or name.

        Args:
            name: The Scene name to look up.

        Returns:
            The matching scene value
        """
        ...

    def get_scene(self, *args: object, **kwargs: object) -> Scene:
        """Find a generator scene by index or name.

        Args:
            indexOrName: The Scene index or name to look up.

        Returns:
            The matching scene value
        """
        values = dict(kwargs)
        if args:
            first = args[0]
            if isinstance(first, bool):
                raise TypeError("An index or name is required")
            if isinstance(first, int):
                values.setdefault("index", first)
            elif first is not None:
                values.setdefault("name", first)
        request = GeneratorObjectRequest(index=values.get("index"), name=values.get("name"))
        return self._api.get_scene(request)

    @overload
    def get_world(self) -> World:
        """Find the generator runtime's world by index or name.

        Returns:
            The matching world value
        """
        ...

    @overload
    def get_world(self, index: int) -> World:
        """Find the generator runtime's world by index or name.

        Args:
            index: The World index to look up.

        Returns:
            The matching world value
        """
        ...

    @overload
    def get_world(self, name: str) -> World:
        """Find the generator runtime's world by index or name.

        Args:
            name: The World name to look up.

        Returns:
            The matching world value
        """
        ...

    def get_world(self, *args: object, **kwargs: object) -> World:
        """Find the generator runtime's world by index or name.

        Args:
            indexOrName: The World index or name to look up.

        Returns:
            The matching world value
        """
        values = dict(kwargs)
        if args:
            first = args[0]
            if isinstance(first, bool):
                raise TypeError("An index or name is required")
            if isinstance(first, int):
                values.setdefault("index", first)
            elif first is not None:
                values.setdefault("name", first)
        request = GeneratorObjectRequest(index=values.get("index"), name=values.get("name"))
        return self._api.get_world(request)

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
    def import_osb(self, options: TextRequestOptions) -> int:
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
        options = args[0] if args and isinstance(args[0], TextRequestOptions) else TextRequestOptions(*args, **kwargs)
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
    def load_beatmap(self, options: TextRequestOptions) -> LoadBeatmapResult:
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
        options = args[0] if args and isinstance(args[0], TextRequestOptions) else TextRequestOptions(*args, **kwargs)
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
    def log(self, options: TextRequestOptions) -> None:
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
        options = args[0] if args and isinstance(args[0], TextRequestOptions) else TextRequestOptions(*args, **kwargs)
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

    def scenes(self) -> SceneListResult:
        """Return the scenes created in the runtime and their count.

        Returns:
            The runtime's scenes and count
        """
        return self._api.scenes()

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
    def select_difficulty(self, difficulty: str) -> bool:
        """Switch the active .osu difficulty of a runtime timeline context by name.

        Args:
            difficulty: The difficulty name (`.osu` `version`) to activate.

        Returns:
            Whether the difficulty was selected
        """
        ...

    @overload
    def select_difficulty(self, difficulty: str, mapset: Optional[str]) -> bool:
        """Switch the active .osu difficulty of a runtime timeline context by name.

        Args:
            difficulty: The difficulty name (`.osu` `version`) to activate.
            mapset: The mapset name (defaults to the active mapset).

        Returns:
            Whether the difficulty was selected
        """
        ...

    @overload
    def select_difficulty(self, difficulty: str, mapset: Optional[str], timeline: Optional[int]) -> bool:
        """Switch the active .osu difficulty of a runtime timeline context by name.

        Args:
            difficulty: The difficulty name (`.osu` `version`) to activate.
            mapset: The mapset name (defaults to the active mapset).
            timeline: The target timeline index (defaults to the active timeline).

        Returns:
            Whether the difficulty was selected
        """
        ...

    @overload
    def select_difficulty(self, options: GeneratorSelectDifficultyOptions) -> bool:
        """Switch the active .osu difficulty of a runtime timeline context by name.

        Args:
            options: A generator runtime difficulty selection request.

        Returns:
            Whether the difficulty was selected
        """
        ...

    def select_difficulty(self, *args: object, **kwargs: object) -> bool:
        """Switch the active .osu difficulty of a runtime timeline context by name.

        Returns:
            Whether the difficulty was selected
        """
        options = args[0] if args and isinstance(args[0], GeneratorSelectDifficultyOptions) else GeneratorSelectDifficultyOptions(*args, **kwargs)
        return self._api.select_difficulty(GeneratorSelectDifficultyRequest(**to_kwargs(options))).value

    @overload
    def select_mapset(self, name: str) -> bool:
        """Switch the active mapset of a runtime timeline context by name.

        Args:
            name: The mapset name to activate.

        Returns:
            Whether the mapset was selected
        """
        ...

    @overload
    def select_mapset(self, name: str, timeline: Optional[int]) -> bool:
        """Switch the active mapset of a runtime timeline context by name.

        Args:
            name: The mapset name to activate.
            timeline: The target timeline index (defaults to the active timeline).

        Returns:
            Whether the mapset was selected
        """
        ...

    @overload
    def select_mapset(self, options: GeneratorSelectMapsetOptions) -> bool:
        """Switch the active mapset of a runtime timeline context by name.

        Args:
            options: A generator runtime mapset selection request.

        Returns:
            Whether the mapset was selected
        """
        ...

    def select_mapset(self, *args: object, **kwargs: object) -> bool:
        """Switch the active mapset of a runtime timeline context by name.

        Returns:
            Whether the mapset was selected
        """
        options = args[0] if args and isinstance(args[0], GeneratorSelectMapsetOptions) else GeneratorSelectMapsetOptions(*args, **kwargs)
        return self._api.select_mapset(GeneratorSelectMapsetRequest(**to_kwargs(options))).value

    @overload
    def select_timeline(self) -> bool:
        """Select the active timeline context by index or name for generator context queries.

        Returns:
            Whether a matching timeline was selected
        """
        ...

    @overload
    def select_timeline(self, index: Optional[int]) -> bool:
        """Select the active timeline context by index or name for generator context queries.

        Args:
            index: The timeline index to select (by list position when `name` is absent).

        Returns:
            Whether a matching timeline was selected
        """
        ...

    @overload
    def select_timeline(self, index: Optional[int], name: Optional[str]) -> bool:
        """Select the active timeline context by index or name for generator context queries.

        Args:
            index: The timeline index to select (by list position when `name` is absent).
            name: The timeline name to select.

        Returns:
            Whether a matching timeline was selected
        """
        ...

    @overload
    def select_timeline(self, options: GeneratorTimelineSelectOptions) -> bool:
        """Select the active timeline context by index or name for generator context queries.

        Args:
            options: A generator runtime timeline reference/selection request.

        Returns:
            Whether a matching timeline was selected
        """
        ...

    def select_timeline(self, *args: object, **kwargs: object) -> bool:
        """Select the active timeline context by index or name for generator context queries.

        Returns:
            Whether a matching timeline was selected
        """
        options = args[0] if args and isinstance(args[0], GeneratorTimelineSelectOptions) else GeneratorTimelineSelectOptions(*args, **kwargs)
        return self._api.select_timeline(GeneratorTimelineSelectRequest(**to_kwargs(options))).value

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
    def set_log(self, options: TextRequestOptions) -> None:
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
        options = args[0] if args and isinstance(args[0], TextRequestOptions) else TextRequestOptions(*args, **kwargs)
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

    def world(self) -> OptionalWorldResult:
        """Return the runtime's single world, or null when no world has been created yet.

        Returns:
            The runtime's world, or null
        """
        return self._api.world()
