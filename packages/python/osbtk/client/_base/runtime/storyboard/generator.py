from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.generator_api import GeneratorAPI
from osbtk.models.api.timeline.active_item_result import ActiveItemResult
from osbtk.models.interop.ae_projection_mode import AeProjectionMode
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.beatmap.beatmap_break import BeatmapBreak
from osbtk.models.api.beatmap.beatmap_create_request import BeatmapCreateRequest
from osbtk.models.api.beatmap.beatmap_name_request import BeatmapNameRequest
from osbtk.models.api.beatmap.beatmaps_result import BeatmapsResult
from osbtk.models.image.bitmap_info import BitmapInfo
from osbtk.models.scene.camera3d_kind import Camera3dKind
from osbtk.models.color.color4 import Color4
from osbtk.models.storyboard.color_sampling import ColorSampling
from osbtk.models.storyboard.command_loop import CommandLoop
from osbtk.models.api.storyboard.command_loop_create_request import CommandLoopCreateRequest
from osbtk.models.storyboard.command_offset import CommandOffset
from osbtk.models.api.storyboard.command_offset_create_request import CommandOffsetCreateRequest
from osbtk.models.storyboard.command_sampling import CommandSampling
from osbtk.models.beatmap.control_point import ControlPoint
from osbtk.models.api.beatmap.control_point_create_request import ControlPointCreateRequest
from osbtk.models.api.beatmap.control_points_result import ControlPointsResult
from osbtk.models.easing.easing_bake import EasingBake
from osbtk.models.storyboard.easing_intensity import EasingIntensity
from osbtk.models.api.storyboard.easing_intensity_create_request import EasingIntensityCreateRequest
from osbtk.models.storyboard.fade_sampling import FadeSampling
from osbtk.models.api.audio.fft_frequency_request import FftFrequencyRequest
from osbtk.models.api.audio.fft_result import FftResult
from osbtk.models.core.filesystem_context import FilesystemContext
from osbtk.models.storyboard.generate_filter import GenerateFilter
from osbtk.models.api.storyboard.generate_filter_create_request import GenerateFilterCreateRequest
from osbtk.models.storyboard.generate_options import GenerateOptions
from osbtk.models.api.storyboard.generate_options_create_request import GenerateOptionsCreateRequest
from osbtk.models.api.storyboard.generator_assign_difficulty_request import GeneratorAssignDifficultyRequest
from osbtk.models.api.storyboard.generator_assign_mapset_request import GeneratorAssignMapsetRequest
from osbtk.models.api.storyboard.generator_camera2d_create_request import GeneratorCamera2dCreateRequest
from osbtk.models.api.storyboard.generator_camera3d_create_request import GeneratorCamera3dCreateRequest
from osbtk.models.storyboard.generator_context_info import GeneratorContextInfo
from osbtk.models.api.storyboard.generator_context_request import GeneratorContextRequest
from osbtk.models.api.storyboard.generator_generate_request import GeneratorGenerateRequest
from osbtk.models.api.storyboard.generator_object_request import GeneratorObjectRequest
from osbtk.models.api.storyboard.generator_select_difficulty_request import GeneratorSelectDifficultyRequest
from osbtk.models.api.storyboard.generator_select_mapset_request import GeneratorSelectMapsetRequest
from osbtk.models.api.storyboard.generator_timeline_create_request import GeneratorTimelineCreateRequest
from osbtk.models.api.storyboard.generator_timeline_info_request import GeneratorTimelineInfoRequest
from osbtk.models.api.storyboard.generator_timeline_select_request import GeneratorTimelineSelectRequest
from osbtk.models.api.audio.get_fft_request import GetFftRequest
from osbtk.models.beatmap.hit_object import HitObject
from osbtk.models.api.beatmap.hit_objects_result import HitObjectsResult
from osbtk.models.api.parsing.import_osb_request import ImportOsbRequest
from osbtk.models.api.core.int_result import IntResult
from osbtk.models.keyframe.keyframe1 import Keyframe1
from osbtk.models.keyframe.keyframe3 import Keyframe3
from osbtk.models.keyframe.keyframe4 import Keyframe4
from osbtk.models.api.storyboard.layer_handle_request import LayerHandleRequest
from osbtk.models.api.beatmap.load_beatmap_result import LoadBeatmapResult
from osbtk.models.timeline.mapset import Mapset
from osbtk.models.storyboard.motion_smoothing import MotionSmoothing
from osbtk.models.storyboard.move_sampling import MoveSampling
from osbtk.models.storyboard.move_x_sampling import MoveXSampling
from osbtk.models.storyboard.move_y_sampling import MoveYSampling
from osbtk.models.api.storyboard.node2d_create_request import Node2dCreateRequest
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.api.storyboard.node3d_create_request import Node3dCreateRequest
from osbtk.models.scene.occlusion_options import OcclusionOptions
from osbtk.models.api.scene.optional_world_result import OptionalWorldResult
from osbtk.models.easing.osb_easing import OsbEasing
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.api.curve.path_request import PathRequest
from osbtk.models.interop.processing_backend import ProcessingBackend
from osbtk.models.api.core.random_int_request import RandomIntRequest
from osbtk.models.api.core.random_request import RandomRequest
from osbtk.models.api.core.random_seed_request import RandomSeedRequest
from osbtk.models.storyboard.rotate_sampling import RotateSampling
from osbtk.models.beatmap.sample_set import SampleSet
from osbtk.models.storyboard.sampling_algorithm import SamplingAlgorithm
from osbtk.models.api.storyboard.sampling_color_request import SamplingColorRequest
from osbtk.models.api.storyboard.sampling_fade_request import SamplingFadeRequest
from osbtk.models.api.storyboard.sampling_move_request import SamplingMoveRequest
from osbtk.models.api.storyboard.sampling_move_x_request import SamplingMoveXRequest
from osbtk.models.api.storyboard.sampling_move_y_request import SamplingMoveYRequest
from osbtk.models.api.storyboard.sampling_request import SamplingRequest
from osbtk.models.api.storyboard.sampling_rotate_request import SamplingRotateRequest
from osbtk.models.api.storyboard.sampling_scale_request import SamplingScaleRequest
from osbtk.models.api.storyboard.sampling_scale_vec_request import SamplingScaleVecRequest
from osbtk.models.storyboard.scale_sampling import ScaleSampling
from osbtk.models.storyboard.scale_vec_sampling import ScaleVecSampling
from osbtk.models.scene.scene import Scene
from osbtk.models.api.scene.scene_create_request import SceneCreateRequest
from osbtk.models.api.scene.scene_generate_request import SceneGenerateRequest
from osbtk.models.api.scene.scene_list_result import SceneListResult
from osbtk.models.api.core.seed_result import SeedResult
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.models.command.storyboard_command_kind import StoryboardCommandKind
from osbtk.models.api.text.text_request import TextRequest
from osbtk.models.api.timeline.time_request import TimeRequest
from osbtk.models.timeline.timeline_context import TimelineContext
from osbtk.models.timeline.timeline_context_info import TimelineContextInfo
from osbtk.models.api.beatmap.timing_points_result import TimingPointsResult
from osbtk.models.api.beatmap.timing_tick_span_request import TimingTickSpanRequest
from osbtk.models.api.beatmap.timing_ticks_result import TimingTicksResult
from osbtk.models.storyboard.transform_timeline3d import TransformTimeline3d
from osbtk.models.api.scene.world_create_request import WorldCreateRequest
from osbtk.models.scene.world_space import WorldSpace
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import BeatmapCreateOptions, BeatmapNameOptions, CommandLoopCreateOptions, CommandOffsetCreateOptions, ControlPointCreateOptions, EasingIntensityCreateOptions, FftFrequencyOptions, GenerateFilterCreateOptions, GenerateOptionsCreateOptions, GeneratorAssignDifficultyOptions, GeneratorAssignMapsetOptions, GeneratorCamera2dCreateOptions, GeneratorCamera3dCreateOptions, GeneratorContextOptions, GeneratorGenerateOptions, GeneratorSelectDifficultyOptions, GeneratorSelectMapsetOptions, GeneratorTimelineCreateOptions, GeneratorTimelineInfoOptions, GeneratorTimelineSelectOptions, GetFftOptions, ImportOsbOptions, LayerHandleOptions, Node2dCreateOptions, Node3dCreateOptions, PathOptions, RandomIntOptions, RandomOptions, RandomSeedOptions, SamplingColorOptions, SamplingFadeOptions, SamplingMoveOptions, SamplingMoveXOptions, SamplingMoveYOptions, SamplingOptions, SamplingRotateOptions, SamplingScaleOptions, SamplingScaleVecOptions, SceneCreateOptions, SceneGenerateOptions, TextRequestOptions, TimeOptions, TimingTickSpanOptions, WorldCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from osbtk.client.runtime.audio import Audio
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
    def active_context(self, time: Optional[float], *, timeline: Optional[int] = None) -> TimelineContextInfo:
        """Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.

        Args:
            time: The time in milliseconds used for the BPM sample (default `0`).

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
    def active_timeline(self, time: Optional[float], *, timeline: Optional[int] = None) -> ActiveItemResult:
        """Select the active timeline at a time: the active-command timeline with the largest index.

        Args:
            time: The time in milliseconds used for the BPM sample (default `0`).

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
    def apply_generate(self) -> None:
        """Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.

        Returns:
            The post-process was applied
        """
        ...

    @overload
    def apply_generate(self, options: Optional[GenerateOptions]) -> None:
        """Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.

        Args:
            options: The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.

        Returns:
            The post-process was applied
        """
        ...

    @overload
    def apply_generate(self, options: GeneratorGenerateOptions) -> None:
        """Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.

        Args:
            options: `Generator.generate`: options for the built storyboard.

        Returns:
            The post-process was applied
        """
        ...

    def apply_generate(self, *args: object, **kwargs: object) -> None:
        """Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.

        Returns:
            The post-process was applied
        """
        options = args[0] if args and isinstance(args[0], GeneratorGenerateOptions) else GeneratorGenerateOptions(*args, **kwargs)
        self._api.apply_generate(GeneratorGenerateRequest(**to_kwargs(options)))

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
    def assign_difficulty(self, beatmap: Beatmap, *, mapset: Optional[str] = None, select: Optional[bool] = None, timeline: Optional[int] = None) -> TimelineContextInfo:
        """Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.

        Args:
            beatmap: The `.osu` beatmap difficulty to assign.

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
    def assign_mapset(self, mapset: Mapset, *, select: Optional[bool] = None, timeline: Optional[int] = None) -> TimelineContextInfo:
        """Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.

        Args:
            mapset: The mapset to assign.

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

    def clear_cache(self) -> None:
        """Clear the shared generator memory and disk cache, including cached `Generator.applyGenerate` results and cached textures.

        Returns:
            The cache was cleared
        """
        self._api.clear_cache()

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
    def configure_context(self, baseName: Optional[str], *, filesystem: Optional[FilesystemContext] = None, height: Optional[float] = None, mapsetPath: Optional[str] = None, multithreaded: Optional[bool] = None, name: Optional[str] = None, projectPath: Optional[str] = None, randomSeed: Optional[int] = None, storyboardFolder: Optional[str] = None, width: Optional[float] = None) -> GeneratorContextInfo:
        """Update the generator context paths, name, storyboard folder and RNG seed.

        Args:
            baseName: The script base identifier.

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

    @overload
    def configure_sampling(self) -> CommandSampling:
        """Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling(self, algorithm: Optional[SamplingAlgorithm]) -> CommandSampling:
        """Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.

        Args:
            algorithm: The default reduction algorithm for every kind.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling(self, algorithm: Optional[SamplingAlgorithm], timeStep: Optional[float]) -> CommandSampling:
        """Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.

        Args:
            algorithm: The default reduction algorithm for every kind.
            timeStep: The default sample step in milliseconds for every kind.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling(self, algorithm: Optional[SamplingAlgorithm], timeStep: Optional[float], *, color: Optional[ColorSampling] = None, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, fade: Optional[FadeSampling] = None, move: Optional[MoveSampling] = None, moveX: Optional[MoveXSampling] = None, moveY: Optional[MoveYSampling] = None, rotate: Optional[RotateSampling] = None, sampling: Optional[CommandSampling] = None, scale: Optional[ScaleSampling] = None, scaleVec: Optional[ScaleVecSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> CommandSampling:
        """Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.

        Args:
            algorithm: The default reduction algorithm for every kind.
            timeStep: The default sample step in milliseconds for every kind.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling(self, options: SamplingOptions) -> CommandSampling:
        """Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.

        Args:
            options: Create or configure the sampling of every generated command kind.

        Returns:
            The configured command sampling
        """
        ...

    def configure_sampling(self, *args: object, **kwargs: object) -> CommandSampling:
        """Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.

        Returns:
            The configured command sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingOptions) else SamplingOptions(*args, **kwargs)
        return self._api.configure_sampling(SamplingRequest(**to_kwargs(options)))

    @overload
    def configure_sampling_color(self) -> CommandSampling:
        """Set the generator's sampling of generated `color` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_color(self, algorithm: Optional[SamplingAlgorithm]) -> CommandSampling:
        """Set the generator's sampling of generated `color` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_color(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `color` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_color(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `color` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_color(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[ColorSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> CommandSampling:
        """Set the generator's sampling of generated `color` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_color(self, options: SamplingColorOptions) -> CommandSampling:
        """Set the generator's sampling of generated `color` commands. Returns the configured command sampling.

        Args:
            options: Create or configure the sampling of generated `color` commands.

        Returns:
            The configured command sampling
        """
        ...

    def configure_sampling_color(self, *args: object, **kwargs: object) -> CommandSampling:
        """Set the generator's sampling of generated `color` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingColorOptions) else SamplingColorOptions(*args, **kwargs)
        return self._api.configure_sampling_color(SamplingColorRequest(**to_kwargs(options)))

    @overload
    def configure_sampling_fade(self) -> CommandSampling:
        """Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_fade(self, algorithm: Optional[SamplingAlgorithm]) -> CommandSampling:
        """Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_fade(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_fade(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_fade(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[FadeSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> CommandSampling:
        """Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_fade(self, options: SamplingFadeOptions) -> CommandSampling:
        """Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.

        Args:
            options: Create or configure the sampling of generated `fade` commands.

        Returns:
            The configured command sampling
        """
        ...

    def configure_sampling_fade(self, *args: object, **kwargs: object) -> CommandSampling:
        """Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingFadeOptions) else SamplingFadeOptions(*args, **kwargs)
        return self._api.configure_sampling_fade(SamplingFadeRequest(**to_kwargs(options)))

    @overload
    def configure_sampling_move(self) -> CommandSampling:
        """Set the generator's sampling of generated `move` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move(self, algorithm: Optional[SamplingAlgorithm]) -> CommandSampling:
        """Set the generator's sampling of generated `move` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `move` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `move` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[MoveSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> CommandSampling:
        """Set the generator's sampling of generated `move` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move(self, options: SamplingMoveOptions) -> CommandSampling:
        """Set the generator's sampling of generated `move` commands. Returns the configured command sampling.

        Args:
            options: Create or configure the sampling of generated `move` commands.

        Returns:
            The configured command sampling
        """
        ...

    def configure_sampling_move(self, *args: object, **kwargs: object) -> CommandSampling:
        """Set the generator's sampling of generated `move` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingMoveOptions) else SamplingMoveOptions(*args, **kwargs)
        return self._api.configure_sampling_move(SamplingMoveRequest(**to_kwargs(options)))

    @overload
    def configure_sampling_move_x(self) -> CommandSampling:
        """Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move_x(self, algorithm: Optional[SamplingAlgorithm]) -> CommandSampling:
        """Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move_x(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move_x(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move_x(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[MoveXSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> CommandSampling:
        """Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move_x(self, options: SamplingMoveXOptions) -> CommandSampling:
        """Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.

        Args:
            options: Create or configure the sampling of generated `moveX` commands.

        Returns:
            The configured command sampling
        """
        ...

    def configure_sampling_move_x(self, *args: object, **kwargs: object) -> CommandSampling:
        """Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingMoveXOptions) else SamplingMoveXOptions(*args, **kwargs)
        return self._api.configure_sampling_move_x(SamplingMoveXRequest(**to_kwargs(options)))

    @overload
    def configure_sampling_move_y(self) -> CommandSampling:
        """Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move_y(self, algorithm: Optional[SamplingAlgorithm]) -> CommandSampling:
        """Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move_y(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move_y(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move_y(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[MoveYSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> CommandSampling:
        """Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_move_y(self, options: SamplingMoveYOptions) -> CommandSampling:
        """Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.

        Args:
            options: Create or configure the sampling of generated `moveY` commands.

        Returns:
            The configured command sampling
        """
        ...

    def configure_sampling_move_y(self, *args: object, **kwargs: object) -> CommandSampling:
        """Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingMoveYOptions) else SamplingMoveYOptions(*args, **kwargs)
        return self._api.configure_sampling_move_y(SamplingMoveYRequest(**to_kwargs(options)))

    @overload
    def configure_sampling_rotate(self) -> CommandSampling:
        """Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_rotate(self, algorithm: Optional[SamplingAlgorithm]) -> CommandSampling:
        """Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_rotate(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_rotate(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_rotate(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[RotateSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> CommandSampling:
        """Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_rotate(self, options: SamplingRotateOptions) -> CommandSampling:
        """Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.

        Args:
            options: Create or configure the sampling of generated `rotate` commands.

        Returns:
            The configured command sampling
        """
        ...

    def configure_sampling_rotate(self, *args: object, **kwargs: object) -> CommandSampling:
        """Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingRotateOptions) else SamplingRotateOptions(*args, **kwargs)
        return self._api.configure_sampling_rotate(SamplingRotateRequest(**to_kwargs(options)))

    @overload
    def configure_sampling_scale(self) -> CommandSampling:
        """Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_scale(self, algorithm: Optional[SamplingAlgorithm]) -> CommandSampling:
        """Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_scale(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_scale(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_scale(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[ScaleSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> CommandSampling:
        """Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_scale(self, options: SamplingScaleOptions) -> CommandSampling:
        """Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.

        Args:
            options: Create or configure the sampling of generated `scale` commands.

        Returns:
            The configured command sampling
        """
        ...

    def configure_sampling_scale(self, *args: object, **kwargs: object) -> CommandSampling:
        """Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingScaleOptions) else SamplingScaleOptions(*args, **kwargs)
        return self._api.configure_sampling_scale(SamplingScaleRequest(**to_kwargs(options)))

    @overload
    def configure_sampling_scale_vec(self) -> CommandSampling:
        """Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_scale_vec(self, algorithm: Optional[SamplingAlgorithm]) -> CommandSampling:
        """Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_scale_vec(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_scale_vec(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> CommandSampling:
        """Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_scale_vec(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[ScaleVecSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> CommandSampling:
        """Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The configured command sampling
        """
        ...

    @overload
    def configure_sampling_scale_vec(self, options: SamplingScaleVecOptions) -> CommandSampling:
        """Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.

        Args:
            options: Create or configure the sampling of generated `scaleVec` commands.

        Returns:
            The configured command sampling
        """
        ...

    def configure_sampling_scale_vec(self, *args: object, **kwargs: object) -> CommandSampling:
        """Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.

        Returns:
            The configured command sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingScaleVecOptions) else SamplingScaleVecOptions(*args, **kwargs)
        return self._api.configure_sampling_scale_vec(SamplingScaleVecRequest(**to_kwargs(options)))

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
    def create_beatmap(self) -> Beatmap:
        """Create a beatmap value from typed fields and return the runtime Beatmap client.

        Returns:
            Create a beatmap value from typed fields and return the runtime Beatmap client.
        """
        ...

    @overload
    def create_beatmap(self, approachRate: Optional[float]) -> Beatmap:
        """Create a beatmap value from typed fields and return the runtime Beatmap client.

        Args:
            approachRate: Approach rate.

        Returns:
            Create a beatmap value from typed fields and return the runtime Beatmap client.
        """
        ...

    @overload
    def create_beatmap(self, approachRate: Optional[float], *, artist: Optional[str] = None, artistUnicode: Optional[str] = None, audioFilename: Optional[str] = None, audioLeadIn: Optional[float] = None, backgroundPath: Optional[str] = None, beatmapSetId: Optional[int] = None, bookmarks: Optional[List[float]] = None, breaks: Optional[List[BeatmapBreak]] = None, circleSize: Optional[float] = None, comboColors: Optional[List[Color4]] = None, creator: Optional[str] = None, formatVersion: Optional[int] = None, hitObjects: Optional[List[HitObject]] = None, hpDrainRate: Optional[float] = None, id: Optional[int] = None, mode: Optional[int] = None, overallDifficulty: Optional[float] = None, previewTime: Optional[float] = None, sliderMultiplier: Optional[float] = None, sliderTickRate: Optional[float] = None, source: Optional[str] = None, stackLeniency: Optional[float] = None, tags: Optional[str] = None, timingPoints: Optional[List[ControlPoint]] = None, title: Optional[str] = None, titleUnicode: Optional[str] = None, version: Optional[str] = None) -> Beatmap:
        """Create a beatmap value from typed fields and return the runtime Beatmap client.

        Args:
            approachRate: Approach rate.

        Returns:
            Create a beatmap value from typed fields and return the runtime Beatmap client.
        """
        ...

    @overload
    def create_beatmap(self, options: BeatmapCreateOptions) -> Beatmap:
        """Create a beatmap value from typed fields and return the runtime Beatmap client.

        Args:
            options: A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).

        Returns:
            Create a beatmap value from typed fields and return the runtime Beatmap client.
        """
        ...

    def create_beatmap(self, *args: object, **kwargs: object) -> Beatmap:
        """Create a beatmap value from typed fields and return the runtime Beatmap client.

        Returns:
            Create a beatmap value from typed fields and return the runtime Beatmap client.
        """
        options = args[0] if args and isinstance(args[0], BeatmapCreateOptions) else BeatmapCreateOptions(*args, **kwargs)
        return self._create_value_client("Beatmap", self._api.create_beatmap(BeatmapCreateRequest(**to_kwargs(options))))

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
    def create_camera2d(self, index: Optional[int], *, name: Optional[str] = None) -> Camera2d:
        """Create an empty 2D camera value for use in a world.

        Args:
            index: An optional camera selection index.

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
        return self._create_value_client("Camera2d", self._api.create_camera2d(GeneratorCamera2dCreateRequest(**to_kwargs(options))))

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
    def create_camera3d(self, index: Optional[int], *, kind: Optional[Camera3dKind] = None, name: Optional[str] = None, occlusion: Optional[OcclusionOptions] = None) -> Camera3d:
        """Create an empty 3D camera value for use in a world.

        Args:
            index: An optional camera selection index.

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
        return self._create_value_client("Camera3d", self._api.create_camera3d(GeneratorCamera3dCreateRequest(**to_kwargs(options))))

    @overload
    def create_command_loop(self, count: int) -> CommandLoop:
        """Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.

        Args:
            count: How many times the loop repeats.

        Returns:
            The command loop
        """
        ...

    @overload
    def create_command_loop(self, count: int, startTime: Optional[float]) -> CommandLoop:
        """Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.

        Args:
            count: How many times the loop repeats.
            startTime: The loop start time in milliseconds (default: the first wrapped command).

        Returns:
            The command loop
        """
        ...

    @overload
    def create_command_loop(self, count: int, startTime: Optional[float], kinds: Optional[List[StoryboardCommandKind]]) -> CommandLoop:
        """Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.

        Args:
            count: How many times the loop repeats.
            startTime: The loop start time in milliseconds (default: the first wrapped command).
            kinds: The command kinds to wrap (default: every top-level command).

        Returns:
            The command loop
        """
        ...

    @overload
    def create_command_loop(self, options: CommandLoopCreateOptions) -> CommandLoop:
        """Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.

        Args:
            options: `Generator.createCommandLoop`: build a command loop.

        Returns:
            The command loop
        """
        ...

    def create_command_loop(self, *args: object, **kwargs: object) -> CommandLoop:
        """Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.

        Returns:
            The command loop
        """
        options = args[0] if args and isinstance(args[0], CommandLoopCreateOptions) else CommandLoopCreateOptions(*args, **kwargs)
        return self._api.create_command_loop(CommandLoopCreateRequest(**to_kwargs(options)))

    @overload
    def create_command_offset(self, offset: float) -> CommandOffset:
        """Create a time offset for generated commands (every command, or the listed kinds).

        Args:
            offset: The offset in milliseconds.

        Returns:
            The command offset
        """
        ...

    @overload
    def create_command_offset(self, offset: float, kinds: Optional[List[StoryboardCommandKind]]) -> CommandOffset:
        """Create a time offset for generated commands (every command, or the listed kinds).

        Args:
            offset: The offset in milliseconds.
            kinds: The command kinds to shift (default: every command).

        Returns:
            The command offset
        """
        ...

    @overload
    def create_command_offset(self, options: CommandOffsetCreateOptions) -> CommandOffset:
        """Create a time offset for generated commands (every command, or the listed kinds).

        Args:
            options: `Generator.createCommandOffset`: build a command time offset.

        Returns:
            The command offset
        """
        ...

    def create_command_offset(self, *args: object, **kwargs: object) -> CommandOffset:
        """Create a time offset for generated commands (every command, or the listed kinds).

        Returns:
            The command offset
        """
        options = args[0] if args and isinstance(args[0], CommandOffsetCreateOptions) else CommandOffsetCreateOptions(*args, **kwargs)
        return self._api.create_command_offset(CommandOffsetCreateRequest(**to_kwargs(options)))

    @overload
    def create_control_point(self) -> ControlPoint:
        """Create a control-point value from typed fields and return the runtime ControlPoint client.

        Returns:
            Create a control-point value from typed fields and return the runtime ControlPoint client.
        """
        ...

    @overload
    def create_control_point(self, beatDuration: Optional[float]) -> ControlPoint:
        """Create a control-point value from typed fields and return the runtime ControlPoint client.

        Args:
            beatDuration: Beat duration in milliseconds.

        Returns:
            Create a control-point value from typed fields and return the runtime ControlPoint client.
        """
        ...

    @overload
    def create_control_point(self, beatDuration: Optional[float], *, beatPerMeasure: Optional[int] = None, customSampleSet: Optional[int] = None, effectFlags: Optional[int] = None, isKiai: Optional[bool] = None, omitFirstBarLine: Optional[bool] = None, sampleSet: Optional[SampleSet] = None, speedMultiplier: Optional[float] = None, time: Optional[float] = None, timingChange: Optional[bool] = None, volume: Optional[float] = None) -> ControlPoint:
        """Create a control-point value from typed fields and return the runtime ControlPoint client.

        Args:
            beatDuration: Beat duration in milliseconds.

        Returns:
            Create a control-point value from typed fields and return the runtime ControlPoint client.
        """
        ...

    @overload
    def create_control_point(self, options: ControlPointCreateOptions) -> ControlPoint:
        """Create a control-point value from typed fields and return the runtime ControlPoint client.

        Args:
            options: A `ControlPoint` create request.

        Returns:
            Create a control-point value from typed fields and return the runtime ControlPoint client.
        """
        ...

    def create_control_point(self, *args: object, **kwargs: object) -> ControlPoint:
        """Create a control-point value from typed fields and return the runtime ControlPoint client.

        Returns:
            Create a control-point value from typed fields and return the runtime ControlPoint client.
        """
        options = args[0] if args and isinstance(args[0], ControlPointCreateOptions) else ControlPointCreateOptions(*args, **kwargs)
        return self._create_value_client("ControlPoint", self._api.create_control_point(ControlPointCreateRequest(**to_kwargs(options))))

    @overload
    def create_easing_intensity(self, intensity: float) -> EasingIntensity:
        """Create an easing intensity for generated commands (every command, or the listed kinds).

        Args:
            intensity: The easing intensity.

        Returns:
            The easing intensity
        """
        ...

    @overload
    def create_easing_intensity(self, intensity: float, kinds: Optional[List[StoryboardCommandKind]]) -> EasingIntensity:
        """Create an easing intensity for generated commands (every command, or the listed kinds).

        Args:
            intensity: The easing intensity.
            kinds: The command kinds to re-ease (default: every command).

        Returns:
            The easing intensity
        """
        ...

    @overload
    def create_easing_intensity(self, options: EasingIntensityCreateOptions) -> EasingIntensity:
        """Create an easing intensity for generated commands (every command, or the listed kinds).

        Args:
            options: `Generator.createEasingIntensity`: build an easing intensity.

        Returns:
            The easing intensity
        """
        ...

    def create_easing_intensity(self, *args: object, **kwargs: object) -> EasingIntensity:
        """Create an easing intensity for generated commands (every command, or the listed kinds).

        Returns:
            The easing intensity
        """
        options = args[0] if args and isinstance(args[0], EasingIntensityCreateOptions) else EasingIntensityCreateOptions(*args, **kwargs)
        return self._api.create_easing_intensity(EasingIntensityCreateRequest(**to_kwargs(options)))

    @overload
    def create_generate_filter(self) -> GenerateFilter:
        """Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.

        Returns:
            The generate filter
        """
        ...

    @overload
    def create_generate_filter(self, names: Optional[List[str]]) -> GenerateFilter:
        """Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.

        Args:
            names: Sprite or object names.

        Returns:
            The generate filter
        """
        ...

    @overload
    def create_generate_filter(self, names: Optional[List[str]], *, ids: Optional[List[int]] = None, kinds: Optional[List[StoryboardCommandKind]] = None, layers: Optional[List[str]] = None, texturePaths: Optional[List[str]] = None) -> GenerateFilter:
        """Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.

        Args:
            names: Sprite or object names.

        Returns:
            The generate filter
        """
        ...

    @overload
    def create_generate_filter(self, options: GenerateFilterCreateOptions) -> GenerateFilter:
        """Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.

        Args:
            options: `Generator.createGenerateFilter`: build an include or exclude filter.

        Returns:
            The generate filter
        """
        ...

    def create_generate_filter(self, *args: object, **kwargs: object) -> GenerateFilter:
        """Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.

        Returns:
            The generate filter
        """
        options = args[0] if args and isinstance(args[0], GenerateFilterCreateOptions) else GenerateFilterCreateOptions(*args, **kwargs)
        return self._api.create_generate_filter(GenerateFilterCreateRequest(**to_kwargs(options)))

    @overload
    def create_generate_options(self) -> GenerateOptions:
        """Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.

        Returns:
            The generate options
        """
        ...

    @overload
    def create_generate_options(self, sampling: Optional[CommandSampling]) -> GenerateOptions:
        """Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.

        Args:
            sampling: The command sampling, from `Generator.createSampling`.

        Returns:
            The generate options
        """
        ...

    @overload
    def create_generate_options(self, sampling: Optional[CommandSampling], timeStep: Optional[float]) -> GenerateOptions:
        """Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.

        Args:
            sampling: The command sampling, from `Generator.createSampling`.
            timeStep: The sample step in milliseconds for baked objects.

        Returns:
            The generate options
        """
        ...

    @overload
    def create_generate_options(self, sampling: Optional[CommandSampling], timeStep: Optional[float], *, adobeDiskCache: Optional[bool] = None, adobeDiskCacheDirectories: Optional[List[str]] = None, adobeDiskCacheDirectory: Optional[str] = None, animationScale: Optional[float] = None, backend: Optional[ProcessingBackend] = None, cache: Optional[bool] = None, cacheDirectories: Optional[List[str]] = None, cpuCores: Optional[List[int]] = None, diskCache: Optional[bool] = None, easingBake: Optional[EasingBake] = None, easingIntensities: Optional[List[EasingIntensity]] = None, exclude: Optional[GenerateFilter] = None, gpuAdapter: Optional[str] = None, gpuIndex: Optional[int] = None, hardwareAcceleration: Optional[bool] = None, include: Optional[GenerateFilter] = None, loops: Optional[List[CommandLoop]] = None, maxCpuCores: Optional[int] = None, maxGpuFrames: Optional[int] = None, maxGpuVramMb: Optional[int] = None, maxMemoryMb: Optional[int] = None, multithreaded: Optional[bool] = None, occlusion: Optional[OcclusionOptions] = None, offsets: Optional[List[CommandOffset]] = None, projection: Optional[AeProjectionMode] = None, projectionDepthFade: Optional[bool] = None, projectionWarp: Optional[bool] = None, spriteScale: Optional[float] = None) -> GenerateOptions:
        """Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.

        Args:
            sampling: The command sampling, from `Generator.createSampling`.
            timeStep: The sample step in milliseconds for baked objects.

        Returns:
            The generate options
        """
        ...

    @overload
    def create_generate_options(self, options: GenerateOptionsCreateOptions) -> GenerateOptions:
        """Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.

        Args:
            options: `Generator.createGenerateOptions`: build generate options.

        Returns:
            The generate options
        """
        ...

    def create_generate_options(self, *args: object, **kwargs: object) -> GenerateOptions:
        """Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.

        Returns:
            The generate options
        """
        options = args[0] if args and isinstance(args[0], GenerateOptionsCreateOptions) else GenerateOptionsCreateOptions(*args, **kwargs)
        return self._api.create_generate_options(GenerateOptionsCreateRequest(**to_kwargs(options)))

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
        return self._create_value_client("Node2d", self._api.create_node2d(Node2dCreateRequest(**to_kwargs(options))))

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
        return self._create_value_client("Node3d", self._api.create_node3d(Node3dCreateRequest(**to_kwargs(options))))

    @overload
    def create_object2d(self) -> Object2d:
        """Create an empty 2D object value.

        Returns:
            Create an empty 2D object value.
        """
        ...

    @overload
    def create_object2d(self, layer: Optional[OsbLayer]) -> Object2d:
        """Create an empty 2D object value.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.

        Returns:
            Create an empty 2D object value.
        """
        ...

    @overload
    def create_object2d(self, layer: Optional[OsbLayer], name: Optional[str]) -> Object2d:
        """Create an empty 2D object value.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.
            name: A label for debugging.

        Returns:
            Create an empty 2D object value.
        """
        ...

    @overload
    def create_object2d(self, options: Node2dCreateOptions) -> Object2d:
        """Create an empty 2D object value.

        Args:
            options: Create an empty 2D group node with an optional name and layer.

        Returns:
            Create an empty 2D object value.
        """
        ...

    def create_object2d(self, *args: object, **kwargs: object) -> Object2d:
        """Create an empty 2D object value.

        Returns:
            Create an empty 2D object value.
        """
        options = args[0] if args and isinstance(args[0], Node2dCreateOptions) else Node2dCreateOptions(*args, **kwargs)
        return self._create_value_client("Object2d", self._api.create_object2d(Node2dCreateRequest(**to_kwargs(options))))

    @overload
    def create_object3d(self) -> Object3d:
        """Create an empty 3D object value.

        Returns:
            Create an empty 3D object value.
        """
        ...

    @overload
    def create_object3d(self, layer: Optional[OsbLayer]) -> Object3d:
        """Create an empty 3D object value.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.

        Returns:
            Create an empty 3D object value.
        """
        ...

    @overload
    def create_object3d(self, layer: Optional[OsbLayer], name: Optional[str]) -> Object3d:
        """Create an empty 3D object value.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.
            name: A label for debugging.

        Returns:
            Create an empty 3D object value.
        """
        ...

    @overload
    def create_object3d(self, options: Node3dCreateOptions) -> Object3d:
        """Create an empty 3D object value.

        Args:
            options: A `Node3d.create` request: an empty group node.

        Returns:
            Create an empty 3D object value.
        """
        ...

    def create_object3d(self, *args: object, **kwargs: object) -> Object3d:
        """Create an empty 3D object value.

        Returns:
            Create an empty 3D object value.
        """
        options = args[0] if args and isinstance(args[0], Node3dCreateOptions) else Node3dCreateOptions(*args, **kwargs)
        return self._create_value_client("Object3d", self._api.create_object3d(Node3dCreateRequest(**to_kwargs(options))))

    @overload
    def create_sampling(self) -> CommandSampling:
        """Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.

        Returns:
            The command sampling
        """
        ...

    @overload
    def create_sampling(self, algorithm: Optional[SamplingAlgorithm]) -> CommandSampling:
        """Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.

        Args:
            algorithm: The default reduction algorithm for every kind.

        Returns:
            The command sampling
        """
        ...

    @overload
    def create_sampling(self, algorithm: Optional[SamplingAlgorithm], timeStep: Optional[float]) -> CommandSampling:
        """Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.

        Args:
            algorithm: The default reduction algorithm for every kind.
            timeStep: The default sample step in milliseconds for every kind.

        Returns:
            The command sampling
        """
        ...

    @overload
    def create_sampling(self, algorithm: Optional[SamplingAlgorithm], timeStep: Optional[float], *, color: Optional[ColorSampling] = None, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, fade: Optional[FadeSampling] = None, move: Optional[MoveSampling] = None, moveX: Optional[MoveXSampling] = None, moveY: Optional[MoveYSampling] = None, rotate: Optional[RotateSampling] = None, sampling: Optional[CommandSampling] = None, scale: Optional[ScaleSampling] = None, scaleVec: Optional[ScaleVecSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> CommandSampling:
        """Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.

        Args:
            algorithm: The default reduction algorithm for every kind.
            timeStep: The default sample step in milliseconds for every kind.

        Returns:
            The command sampling
        """
        ...

    @overload
    def create_sampling(self, options: SamplingOptions) -> CommandSampling:
        """Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.

        Args:
            options: Create or configure the sampling of every generated command kind.

        Returns:
            The command sampling
        """
        ...

    def create_sampling(self, *args: object, **kwargs: object) -> CommandSampling:
        """Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.

        Returns:
            The command sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingOptions) else SamplingOptions(*args, **kwargs)
        return self._api.create_sampling(SamplingRequest(**to_kwargs(options)))

    @overload
    def create_sampling_color(self) -> ColorSampling:
        """Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `color` sampling
        """
        ...

    @overload
    def create_sampling_color(self, algorithm: Optional[SamplingAlgorithm]) -> ColorSampling:
        """Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The `color` sampling
        """
        ...

    @overload
    def create_sampling_color(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> ColorSampling:
        """Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The `color` sampling
        """
        ...

    @overload
    def create_sampling_color(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> ColorSampling:
        """Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `color` sampling
        """
        ...

    @overload
    def create_sampling_color(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[ColorSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> ColorSampling:
        """Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `color` sampling
        """
        ...

    @overload
    def create_sampling_color(self, options: SamplingColorOptions) -> ColorSampling:
        """Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            options: Create or configure the sampling of generated `color` commands.

        Returns:
            The `color` sampling
        """
        ...

    def create_sampling_color(self, *args: object, **kwargs: object) -> ColorSampling:
        """Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `color` sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingColorOptions) else SamplingColorOptions(*args, **kwargs)
        return self._api.create_sampling_color(SamplingColorRequest(**to_kwargs(options)))

    @overload
    def create_sampling_fade(self) -> FadeSampling:
        """Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `fade` sampling
        """
        ...

    @overload
    def create_sampling_fade(self, algorithm: Optional[SamplingAlgorithm]) -> FadeSampling:
        """Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The `fade` sampling
        """
        ...

    @overload
    def create_sampling_fade(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> FadeSampling:
        """Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The `fade` sampling
        """
        ...

    @overload
    def create_sampling_fade(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> FadeSampling:
        """Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `fade` sampling
        """
        ...

    @overload
    def create_sampling_fade(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[FadeSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> FadeSampling:
        """Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `fade` sampling
        """
        ...

    @overload
    def create_sampling_fade(self, options: SamplingFadeOptions) -> FadeSampling:
        """Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            options: Create or configure the sampling of generated `fade` commands.

        Returns:
            The `fade` sampling
        """
        ...

    def create_sampling_fade(self, *args: object, **kwargs: object) -> FadeSampling:
        """Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `fade` sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingFadeOptions) else SamplingFadeOptions(*args, **kwargs)
        return self._api.create_sampling_fade(SamplingFadeRequest(**to_kwargs(options)))

    @overload
    def create_sampling_move(self) -> MoveSampling:
        """Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `move` sampling
        """
        ...

    @overload
    def create_sampling_move(self, algorithm: Optional[SamplingAlgorithm]) -> MoveSampling:
        """Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The `move` sampling
        """
        ...

    @overload
    def create_sampling_move(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> MoveSampling:
        """Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The `move` sampling
        """
        ...

    @overload
    def create_sampling_move(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> MoveSampling:
        """Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `move` sampling
        """
        ...

    @overload
    def create_sampling_move(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[MoveSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> MoveSampling:
        """Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `move` sampling
        """
        ...

    @overload
    def create_sampling_move(self, options: SamplingMoveOptions) -> MoveSampling:
        """Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            options: Create or configure the sampling of generated `move` commands.

        Returns:
            The `move` sampling
        """
        ...

    def create_sampling_move(self, *args: object, **kwargs: object) -> MoveSampling:
        """Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `move` sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingMoveOptions) else SamplingMoveOptions(*args, **kwargs)
        return self._api.create_sampling_move(SamplingMoveRequest(**to_kwargs(options)))

    @overload
    def create_sampling_move_x(self) -> MoveXSampling:
        """Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `moveX` sampling
        """
        ...

    @overload
    def create_sampling_move_x(self, algorithm: Optional[SamplingAlgorithm]) -> MoveXSampling:
        """Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The `moveX` sampling
        """
        ...

    @overload
    def create_sampling_move_x(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> MoveXSampling:
        """Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The `moveX` sampling
        """
        ...

    @overload
    def create_sampling_move_x(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> MoveXSampling:
        """Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `moveX` sampling
        """
        ...

    @overload
    def create_sampling_move_x(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[MoveXSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> MoveXSampling:
        """Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `moveX` sampling
        """
        ...

    @overload
    def create_sampling_move_x(self, options: SamplingMoveXOptions) -> MoveXSampling:
        """Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            options: Create or configure the sampling of generated `moveX` commands.

        Returns:
            The `moveX` sampling
        """
        ...

    def create_sampling_move_x(self, *args: object, **kwargs: object) -> MoveXSampling:
        """Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `moveX` sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingMoveXOptions) else SamplingMoveXOptions(*args, **kwargs)
        return self._api.create_sampling_move_x(SamplingMoveXRequest(**to_kwargs(options)))

    @overload
    def create_sampling_move_y(self) -> MoveYSampling:
        """Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `moveY` sampling
        """
        ...

    @overload
    def create_sampling_move_y(self, algorithm: Optional[SamplingAlgorithm]) -> MoveYSampling:
        """Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The `moveY` sampling
        """
        ...

    @overload
    def create_sampling_move_y(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> MoveYSampling:
        """Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The `moveY` sampling
        """
        ...

    @overload
    def create_sampling_move_y(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> MoveYSampling:
        """Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `moveY` sampling
        """
        ...

    @overload
    def create_sampling_move_y(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[MoveYSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> MoveYSampling:
        """Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `moveY` sampling
        """
        ...

    @overload
    def create_sampling_move_y(self, options: SamplingMoveYOptions) -> MoveYSampling:
        """Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            options: Create or configure the sampling of generated `moveY` commands.

        Returns:
            The `moveY` sampling
        """
        ...

    def create_sampling_move_y(self, *args: object, **kwargs: object) -> MoveYSampling:
        """Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `moveY` sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingMoveYOptions) else SamplingMoveYOptions(*args, **kwargs)
        return self._api.create_sampling_move_y(SamplingMoveYRequest(**to_kwargs(options)))

    @overload
    def create_sampling_rotate(self) -> RotateSampling:
        """Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `rotate` sampling
        """
        ...

    @overload
    def create_sampling_rotate(self, algorithm: Optional[SamplingAlgorithm]) -> RotateSampling:
        """Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The `rotate` sampling
        """
        ...

    @overload
    def create_sampling_rotate(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> RotateSampling:
        """Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The `rotate` sampling
        """
        ...

    @overload
    def create_sampling_rotate(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> RotateSampling:
        """Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `rotate` sampling
        """
        ...

    @overload
    def create_sampling_rotate(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[RotateSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> RotateSampling:
        """Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `rotate` sampling
        """
        ...

    @overload
    def create_sampling_rotate(self, options: SamplingRotateOptions) -> RotateSampling:
        """Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            options: Create or configure the sampling of generated `rotate` commands.

        Returns:
            The `rotate` sampling
        """
        ...

    def create_sampling_rotate(self, *args: object, **kwargs: object) -> RotateSampling:
        """Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `rotate` sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingRotateOptions) else SamplingRotateOptions(*args, **kwargs)
        return self._api.create_sampling_rotate(SamplingRotateRequest(**to_kwargs(options)))

    @overload
    def create_sampling_scale(self) -> ScaleSampling:
        """Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `scale` sampling
        """
        ...

    @overload
    def create_sampling_scale(self, algorithm: Optional[SamplingAlgorithm]) -> ScaleSampling:
        """Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The `scale` sampling
        """
        ...

    @overload
    def create_sampling_scale(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> ScaleSampling:
        """Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The `scale` sampling
        """
        ...

    @overload
    def create_sampling_scale(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> ScaleSampling:
        """Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `scale` sampling
        """
        ...

    @overload
    def create_sampling_scale(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[ScaleSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> ScaleSampling:
        """Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `scale` sampling
        """
        ...

    @overload
    def create_sampling_scale(self, options: SamplingScaleOptions) -> ScaleSampling:
        """Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            options: Create or configure the sampling of generated `scale` commands.

        Returns:
            The `scale` sampling
        """
        ...

    def create_sampling_scale(self, *args: object, **kwargs: object) -> ScaleSampling:
        """Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `scale` sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingScaleOptions) else SamplingScaleOptions(*args, **kwargs)
        return self._api.create_sampling_scale(SamplingScaleRequest(**to_kwargs(options)))

    @overload
    def create_sampling_scale_vec(self) -> ScaleVecSampling:
        """Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `scaleVec` sampling
        """
        ...

    @overload
    def create_sampling_scale_vec(self, algorithm: Optional[SamplingAlgorithm]) -> ScaleVecSampling:
        """Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.

        Returns:
            The `scaleVec` sampling
        """
        ...

    @overload
    def create_sampling_scale_vec(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float]) -> ScaleVecSampling:
        """Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.

        Returns:
            The `scaleVec` sampling
        """
        ...

    @overload
    def create_sampling_scale_vec(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float]) -> ScaleVecSampling:
        """Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `scaleVec` sampling
        """
        ...

    @overload
    def create_sampling_scale_vec(self, algorithm: Optional[SamplingAlgorithm], tolerance: Optional[float], timeStep: Optional[float], *, decimals: Optional[int] = None, easingBake: Optional[EasingBake] = None, endThreshold: Optional[float] = None, sampling: Optional[ScaleVecSampling] = None, smoothing: Optional[MotionSmoothing] = None, startThreshold: Optional[float] = None, threshold: Optional[float] = None) -> ScaleVecSampling:
        """Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            algorithm: The reduction algorithm.
            tolerance: The largest error a reduced command may have, in this kind's units.
            timeStep: The sample step in milliseconds.

        Returns:
            The `scaleVec` sampling
        """
        ...

    @overload
    def create_sampling_scale_vec(self, options: SamplingScaleVecOptions) -> ScaleVecSampling:
        """Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Args:
            options: Create or configure the sampling of generated `scaleVec` commands.

        Returns:
            The `scaleVec` sampling
        """
        ...

    def create_sampling_scale_vec(self, *args: object, **kwargs: object) -> ScaleVecSampling:
        """Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

        Returns:
            The `scaleVec` sampling
        """
        options = args[0] if args and isinstance(args[0], SamplingScaleVecOptions) else SamplingScaleVecOptions(*args, **kwargs)
        return self._api.create_sampling_scale_vec(SamplingScaleVecRequest(**to_kwargs(options)))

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
    def create_scene2d(self, index: Optional[int], *, name: Optional[str] = None) -> Scene2d:
        """Create an empty 2D scene value for building a baked storyboard.

        Args:
            index: An optional scene selection index.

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
        return self._create_value_client("Scene2d", self._api.create_scene2d(SceneCreateRequest(**to_kwargs(options))))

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
    def create_scene3d(self, index: Optional[int], *, name: Optional[str] = None) -> Scene3d:
        """Create an empty 3D scene value for building a baked storyboard.

        Args:
            index: An optional scene selection index.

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
        return self._create_value_client("Scene3d", self._api.create_scene3d(SceneCreateRequest(**to_kwargs(options))))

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
    def create_timeline(self, index: Optional[int], *, name: Optional[str] = None) -> TimelineContext:
        """Create a timeline context and append it to the runtime's world when one exists.

        Args:
            index: The timeline's selection index.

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
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]]) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, children: Optional[List[Node3d]], *, color: Optional[List[Keyframe4]] = None, name: Optional[str] = None, opacity: Optional[List[Keyframe1]] = None, orientation: Optional[List[Keyframe4]] = None, pivot: Optional[List[Keyframe3]] = None, position: Optional[List[Keyframe3]] = None, rotation: Optional[List[Keyframe3]] = None, rotationX: Optional[List[Keyframe1]] = None, rotationY: Optional[List[Keyframe1]] = None, rotationZ: Optional[List[Keyframe1]] = None, scale: Optional[List[Keyframe3]] = None, space: Optional[WorldSpace] = None, timeline: Optional[TransformTimeline3d] = None, zDepth: Optional[List[Keyframe1]] = None) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.

        Returns:
            The created world value
        """
        ...

    @overload
    def create_world(self, options: WorldCreateOptions) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.

        Args:
            options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.

        Returns:
            The created world value
        """
        ...

    def create_world(self, *args: object, **kwargs: object) -> World:
        """Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.

        Returns:
            The created world value
        """
        options = args[0] if args and isinstance(args[0], WorldCreateOptions) else WorldCreateOptions(*args, **kwargs)
        return self._create_value_client("World", self._api.create_world(WorldCreateRequest(**to_kwargs(options))))

    @overload
    def create_world2d(self) -> World2d:
        """Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.

        Returns:
            Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
        """
        ...

    @overload
    def create_world2d(self, children: Optional[List[Node3d]]) -> World2d:
        """Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.

        Returns:
            Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
        """
        ...

    @overload
    def create_world2d(self, children: Optional[List[Node3d]], *, color: Optional[List[Keyframe4]] = None, name: Optional[str] = None, opacity: Optional[List[Keyframe1]] = None, orientation: Optional[List[Keyframe4]] = None, pivot: Optional[List[Keyframe3]] = None, position: Optional[List[Keyframe3]] = None, rotation: Optional[List[Keyframe3]] = None, rotationX: Optional[List[Keyframe1]] = None, rotationY: Optional[List[Keyframe1]] = None, rotationZ: Optional[List[Keyframe1]] = None, scale: Optional[List[Keyframe3]] = None, space: Optional[WorldSpace] = None, timeline: Optional[TransformTimeline3d] = None, zDepth: Optional[List[Keyframe1]] = None) -> World2d:
        """Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.

        Returns:
            Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
        """
        ...

    @overload
    def create_world2d(self, options: WorldCreateOptions) -> World2d:
        """Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.

        Args:
            options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.

        Returns:
            Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
        """
        ...

    def create_world2d(self, *args: object, **kwargs: object) -> World2d:
        """Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.

        Returns:
            Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
        """
        options = args[0] if args and isinstance(args[0], WorldCreateOptions) else WorldCreateOptions(*args, **kwargs)
        return self._create_value_client("World2d", self._api.create_world2d(WorldCreateRequest(**to_kwargs(options))))

    @overload
    def create_world3d(self) -> World3d:
        """Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.

        Returns:
            Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
        """
        ...

    @overload
    def create_world3d(self, children: Optional[List[Node3d]]) -> World3d:
        """Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.

        Returns:
            Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
        """
        ...

    @overload
    def create_world3d(self, children: Optional[List[Node3d]], *, color: Optional[List[Keyframe4]] = None, name: Optional[str] = None, opacity: Optional[List[Keyframe1]] = None, orientation: Optional[List[Keyframe4]] = None, pivot: Optional[List[Keyframe3]] = None, position: Optional[List[Keyframe3]] = None, rotation: Optional[List[Keyframe3]] = None, rotationX: Optional[List[Keyframe1]] = None, rotationY: Optional[List[Keyframe1]] = None, rotationZ: Optional[List[Keyframe1]] = None, scale: Optional[List[Keyframe3]] = None, space: Optional[WorldSpace] = None, timeline: Optional[TransformTimeline3d] = None, zDepth: Optional[List[Keyframe1]] = None) -> World3d:
        """Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.

        Returns:
            Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
        """
        ...

    @overload
    def create_world3d(self, options: WorldCreateOptions) -> World3d:
        """Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.

        Args:
            options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.

        Returns:
            Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
        """
        ...

    def create_world3d(self, *args: object, **kwargs: object) -> World3d:
        """Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.

        Returns:
            Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
        """
        options = args[0] if args and isinstance(args[0], WorldCreateOptions) else WorldCreateOptions(*args, **kwargs)
        return self._create_value_client("World3d", self._api.create_world3d(WorldCreateRequest(**to_kwargs(options))))

    @overload
    def generate(self) -> Storyboard:
        """Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.

        Returns:
            The built storyboard model
        """
        ...

    @overload
    def generate(self, options: Optional[GenerateOptions]) -> Storyboard:
        """Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.

        Args:
            options: The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.

        Returns:
            The built storyboard model
        """
        ...

    @overload
    def generate(self, options: GeneratorGenerateOptions) -> Storyboard:
        """Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.

        Args:
            options: `Generator.generate`: options for the built storyboard.

        Returns:
            The built storyboard model
        """
        ...

    def generate(self, *args: object, **kwargs: object) -> Storyboard:
        """Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.

        Returns:
            The built storyboard model
        """
        options = args[0] if args and isinstance(args[0], GeneratorGenerateOptions) else GeneratorGenerateOptions(*args, **kwargs)
        return self._api.generate(GeneratorGenerateRequest(**to_kwargs(options)))

    @overload
    def generate_scene(self, scene: Scene) -> Storyboard:
        """Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.

        Args:
            scene: The 2D or 3D scene.

        Returns:
            The baked storyboard model
        """
        ...

    @overload
    def generate_scene(self, scene: Scene, options: Optional[GenerateOptions]) -> Storyboard:
        """Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.

        Args:
            scene: The 2D or 3D scene.
            options: The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.

        Returns:
            The baked storyboard model
        """
        ...

    @overload
    def generate_scene(self, options: SceneGenerateOptions) -> Storyboard:
        """Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.

        Args:
            options: A `Generator.generateScene` request: the scene to bake.

        Returns:
            The baked storyboard model
        """
        ...

    def generate_scene(self, *args: object, **kwargs: object) -> Storyboard:
        """Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.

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
        return self._create_value_client("Beatmap", self._api.get_beatmap(BeatmapNameRequest(**to_kwargs(options))))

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
    def get_camera(self, index: int) -> Union[Camera2d, Camera3d]:
        """Find a generator or world camera by index or name.

        Args:
            index: The Camera index to look up.

        Returns:
            The matching camera value
        """
        ...

    @overload
    def get_camera(self, name: str) -> Union[Camera2d, Camera3d]:
        """Find a generator or world camera by index or name.

        Args:
            name: The Camera name to look up.

        Returns:
            The matching camera value
        """
        ...

    def get_camera(self, *args: object, **kwargs: object) -> Union[Camera2d, Camera3d]:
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
        value = self._api.get_camera(request)
        if getattr(value, "camera2d", None) is not None:
            return self._create_value_client("Camera2d", value.camera2d)
        return self._create_value_client("Camera3d", getattr(value, "camera3d", None))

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
        return self._create_value_client("Camera2d", self._api.get_camera2d(request))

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
        return self._create_value_client("Camera3d", self._api.get_camera3d(request))

    def get_control_point(self) -> ControlPoint:
        """Find a control point in the generator's active beatmap by index or name.

        Returns:
            Find a control point in the generator's active beatmap by index or name.
        """
        return self._create_value_client("ControlPoint", self._api.get_control_point())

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
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[OsbEasing]) -> FftResult:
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
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[OsbEasing], *, floatingPointValues: Optional[int] = None, frequencyCutoff: Optional[float] = None, lengthMultiplier: Optional[int] = None, path: Optional[str] = None, splitChannels: Optional[bool] = None, stretch: Optional[float] = None) -> FftResult:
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
    def get_fft_frequency(self, customFrequency: Optional[float], *, path: Optional[str] = None) -> float:
        """Return the dominant or custom FFT frequency for the loaded audio.

        Args:
            customFrequency: A positive custom frequency override in hertz.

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
    def get_layer2d(self) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        ...

    @overload
    def get_layer2d(self, name: Optional[str]) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        ...

    @overload
    def get_layer2d(self, name: Optional[str], osbLayer: Optional[OsbLayer]) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.
            osbLayer: The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        ...

    @overload
    def get_layer2d(self, name: Optional[str], osbLayer: Optional[OsbLayer], *, index: Optional[int] = None) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.
            osbLayer: The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        ...

    @overload
    def get_layer2d(self, options: LayerHandleOptions) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Args:
            options: Resolve or create a layer by name or index.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        ...

    def get_layer2d(self, *args: object, **kwargs: object) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._create_value_client("Layer2d", self._api.get_layer2d(LayerHandleRequest(**to_kwargs(options))))

    @overload
    def get_layer3d(self) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        ...

    @overload
    def get_layer3d(self, name: Optional[str]) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        ...

    @overload
    def get_layer3d(self, name: Optional[str], osbLayer: Optional[OsbLayer]) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.
            osbLayer: The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        ...

    @overload
    def get_layer3d(self, name: Optional[str], osbLayer: Optional[OsbLayer], *, index: Optional[int] = None) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.
            osbLayer: The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        ...

    @overload
    def get_layer3d(self, options: LayerHandleOptions) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Args:
            options: Resolve or create a layer by name or index.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        ...

    def get_layer3d(self, *args: object, **kwargs: object) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._create_value_client("Layer3d", self._api.get_layer3d(LayerHandleRequest(**to_kwargs(options))))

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
        return self._create_value_client("Node3d", self._api.get_node(request))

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
        return self._create_value_client("Node2d", self._api.get_node2d(request))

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
        return self._create_value_client("Node3d", self._api.get_node3d(request))

    def get_object2d(self) -> Object2d:
        """Find a object object in the generator's 2d scene by index or name.

        Returns:
            Find a object object in the generator's 2d scene by index or name.
        """
        return self._create_value_client("Object2d", self._api.get_object2d())

    def get_object3d(self) -> Object3d:
        """Find a object object in the generator's 3d scene by index or name.

        Returns:
            Find a object object in the generator's 3d scene by index or name.
        """
        return self._create_value_client("Object3d", self._api.get_object3d())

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
    def get_scene(self, index: int) -> Scene2d:
        """Find a generator scene by index or name.

        Args:
            index: The Scene index to look up.

        Returns:
            The matching scene value
        """
        ...

    @overload
    def get_scene(self, name: str) -> Scene2d:
        """Find a generator scene by index or name.

        Args:
            name: The Scene name to look up.

        Returns:
            The matching scene value
        """
        ...

    def get_scene(self, *args: object, **kwargs: object) -> Scene2d:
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
        return self._create_value_client("Scene2d", self._api.get_scene(request))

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
        return self._create_value_client("World", self._api.get_world(request))

    def hit_objects(self) -> HitObjectsResult:
        """Return the hit objects from the loaded beatmap.

        Returns:
            The active beatmap's hit objects
        """
        return self._api.hit_objects()

    @overload
    def import_osb(self, path: str) -> int:
        """Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.

        Args:
            path: The `.osb` file path.

        Returns:
            The sprite count after import
        """
        ...

    @overload
    def import_osb(self, path: str, *, detectLoops: Optional[bool] = None) -> int:
        """Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.

        Args:
            path: The `.osb` file path.

        Returns:
            The sprite count after import
        """
        ...

    @overload
    def import_osb(self, options: ImportOsbOptions) -> int:
        """Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.

        Args:
            options: A request importing an `.osb` file from disk.

        Returns:
            The sprite count after import
        """
        ...

    def import_osb(self, *args: object, **kwargs: object) -> int:
        """Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.

        Returns:
            The sprite count after import
        """
        options = args[0] if args and isinstance(args[0], ImportOsbOptions) else ImportOsbOptions(*args, **kwargs)
        return self._api.import_osb(ImportOsbRequest(**to_kwargs(options))).sprite_count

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
    def random(self, min: float, max: float) -> float:
        """Return a deterministic random number in the requested range.

        Args:
            min: The inclusive lower bound.
            max: The exclusive upper bound.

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
    def random_int(self, min: int, max: int) -> IntResult:
        """Return a deterministic random 64-bit integer in the requested range.

        Args:
            min: The inclusive lower bound.
            max: The exclusive upper bound.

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

    def sampling(self) -> CommandSampling:
        """Return the generator's configured command sampling.

        Returns:
            The configured command sampling
        """
        return self._api.sampling()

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
    def select_difficulty(self, difficulty: str, *, mapset: Optional[str] = None, timeline: Optional[int] = None) -> bool:
        """Switch the active .osu difficulty of a runtime timeline context by name.

        Args:
            difficulty: The difficulty name (`.osu` `version`) to activate.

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
    def select_mapset(self, name: str, *, timeline: Optional[int] = None) -> bool:
        """Switch the active mapset of a runtime timeline context by name.

        Args:
            name: The mapset name to activate.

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
    def select_timeline(self, index: Optional[int], *, name: Optional[str] = None) -> bool:
        """Select the active timeline context by index or name for generator context queries.

        Args:
            index: The timeline index to select (by list position when `name` is absent).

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
    def timing_ticks(self, startTime: float, endTime: float, snapDivisor: int) -> TimingTicksResult:
        """Generate timing ticks over a span using the loaded beatmap.

        Args:
            startTime: The range start time in milliseconds.
            endTime: The range end time in milliseconds.
            snapDivisor: The subdivision count per beat (for example `4` for quarter beats).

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
