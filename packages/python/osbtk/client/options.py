from __future__ import annotations

from dataclasses import dataclass, fields, is_dataclass
from typing import Any, Dict, List, Optional, Union
from osbtk.api_client import ApiClient

from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.interop.adapter_descriptor import AdapterDescriptor
from osbtk.models.interop.ae_brew_script_options import AeBrewScriptOptions
from osbtk.models.interop.ae_build_options import AeBuildOptions
from osbtk.models.interop.ae_document import AeDocument
from osbtk.models.interop.ae_document_format import AeDocumentFormat
from osbtk.models.interop.ae_live_enrichment import AeLiveEnrichment
from osbtk.models.interop.ae_live_snapshot import AeLiveSnapshot
from osbtk.models.interop.ae_live_snapshot_options import AeLiveSnapshotOptions
from osbtk.models.interop.ae_parse_options import AeParseOptions
from osbtk.models.interop.ae_project import AeProject
from osbtk.models.interop.ae_projection_mode import AeProjectionMode
from osbtk.models.interop.ae_storyboard_options import AeStoryboardOptions
from osbtk.models.project.archive_entry import ArchiveEntry
from osbtk.models.project.archive_file import ArchiveFile
from osbtk.models.project.asset_copy_entry import AssetCopyEntry
from osbtk.models.project.asset_manifest_entry import AssetManifestEntry
from osbtk.models.project.asset_source import AssetSource
from osbtk.models.media.audio_codec import AudioCodec
from osbtk.models.scene.bake_options import BakeOptions
from osbtk.models.interop.bake_plan_options import BakePlanOptions
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.beatmap.beatmap_break import BeatmapBreak
from osbtk.models.curve.boolean_operation import BooleanOperation
from osbtk.models.core.box2 import Box2
from osbtk.models.scene.camera3d_kind import Camera3dKind
from osbtk.models.scene.camera3d_state import Camera3dState
from osbtk.models.keyframe.channel2d import Channel2d
from osbtk.models.keyframe.channel_axis import ChannelAxis
from osbtk.models.keyframe.channel_keyframe import ChannelKeyframe
from osbtk.models.color.color4 import Color4
from osbtk.models.color.color_apply_op import ColorApplyOp
from osbtk.models.color.color_name import ColorName
from osbtk.models.storyboard.color_sampling import ColorSampling
from osbtk.models.color.color_space import ColorSpace
from osbtk.models.color.color_stop import ColorStop
from osbtk.models.storyboard.command_loop import CommandLoop
from osbtk.models.storyboard.command_offset import CommandOffset
from osbtk.models.command.command_request_kind import CommandRequestKind
from osbtk.models.storyboard.command_sampling import CommandSampling
from osbtk.models.command.command_value import CommandValue
from osbtk.models.command.command_value_color import CommandValueColor
from osbtk.models.command.command_value_none import CommandValueNone
from osbtk.models.command.command_value_parameter import CommandValueParameter
from osbtk.models.command.command_value_scalar import CommandValueScalar
from osbtk.models.command.command_value_vector2 import CommandValueVector2
from osbtk.models.beatmap.control_point import ControlPoint
from osbtk.models.easing.cubic_bezier_easing import CubicBezierEasing
from osbtk.models.curve.curve_spec import CurveSpec
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.easing.easing import Easing
from osbtk.models.easing.easing_bake import EasingBake
from osbtk.models.storyboard.easing_intensity import EasingIntensity
from osbtk.models.easing.easing_segment import EasingSegment
from osbtk.models.easing.easing_value import EasingValue
from osbtk.models.effects.effect import Effect
from osbtk.models.media.export_segment import ExportSegment
from osbtk.models.io.export_settings import ExportSettings
from osbtk.models.storyboard.fade_sampling import FadeSampling
from osbtk.models.core.filesystem_context import FilesystemContext
from osbtk.models.keyframe.flatten_mode import FlattenMode
from osbtk.models.media.frame_image_format import FrameImageFormat
from osbtk.models.diagnostics.frame_stats_options import FrameStatsOptions
from osbtk.models.media.gameplay_options import GameplayOptions
from osbtk.models.storyboard.generate_filter import GenerateFilter
from osbtk.models.storyboard.generate_options import GenerateOptions
from osbtk.models.text.glyph_atlas import GlyphAtlas
from osbtk.models.beatmap.hit_object import HitObject
from osbtk.models.image.image_color import ImageColor
from osbtk.models.image.image_options import ImageOptions
from osbtk.models.image.image_pattern_kind import ImagePatternKind
from osbtk.models.interop.import_plan import ImportPlan
from osbtk.models.interop.import_plan_options import ImportPlanOptions
from osbtk.models.io.io_blob import IoBlob
from osbtk.models.io.io_buffer import IoBuffer
from osbtk.models.io.io_picker_filter import IoPickerFilter
from osbtk.models.keyframe.keyframe1 import Keyframe1
from osbtk.models.keyframe.keyframe3 import Keyframe3
from osbtk.models.keyframe.keyframe4 import Keyframe4
from osbtk.models.optimize.keyframe_sampling import KeyframeSampling
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.loops.loop_sample import LoopSample
from osbtk.models.timeline.mapset import Mapset
from osbtk.models.storyboard.mask import Mask
from osbtk.models.storyboard.mask_options import MaskOptions
from osbtk.models.core.matrix4 import Matrix4
from osbtk.models.storyboard.mesh_face import MeshFace
from osbtk.models.storyboard.motion_smoothing import MotionSmoothing
from osbtk.models.storyboard.move_sampling import MoveSampling
from osbtk.models.storyboard.move_x_sampling import MoveXSampling
from osbtk.models.storyboard.move_y_sampling import MoveYSampling
from osbtk.models.storyboard.node2d import Node2d
from osbtk.models.storyboard.node2d_child import Node2dChild
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.storyboard.node3d_child import Node3dChild
from osbtk.models.parsing.obj_parse_options import ObjParseOptions
from osbtk.models.storyboard.object2d_state import Object2dState
from osbtk.models.storyboard.object3d_state import Object3dState
from osbtk.models.scene.occlusion_options import OcclusionOptions
from osbtk.models.optimize.optimize_options import OptimizeOptions
from osbtk.models.easing.osb_easing import OsbEasing
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.osb_loop_type import OsbLoopType
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.command.parameter_type import ParameterType
from osbtk.models.command.parameter_value import ParameterValue
from osbtk.models.media.pixel_format import PixelFormat
from osbtk.models.interop.processing_backend import ProcessingBackend
from osbtk.models.project.project_manifest import ProjectManifest
from osbtk.models.orientation.projection_context import ProjectionContext
from osbtk.models.core.quaternion import Quaternion
from osbtk.models.media.replay_mode import ReplayMode
from osbtk.models.color.rgba_color import RgbaColor
from osbtk.models.storyboard.rotate_sampling import RotateSampling
from osbtk.models.beatmap.sample_set import SampleSet
from osbtk.models.storyboard.sampling_algorithm import SamplingAlgorithm
from osbtk.models.storyboard.scale_sampling import ScaleSampling
from osbtk.models.storyboard.scale_vec_sampling import ScaleVecSampling
from osbtk.models.scene.scene import Scene
from osbtk.models.scene.scene2d import Scene2d
from osbtk.models.scene.scene3d import Scene3d
from osbtk.models.scene.scene_camera_value import SceneCameraValue
from osbtk.models.interop.sdk_language import SdkLanguage
from osbtk.models.image.shape import Shape
from osbtk.models.storyboard.sorter_type import SorterType
from osbtk.models.orientation.sprite_orientation import SpriteOrientation
from osbtk.models.orientation.sprite_projection import SpriteProjection
from osbtk.models.io.sqlite_file_columns import SqliteFileColumns
from osbtk.models.io.sqlite_migration import SqliteMigration
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.models.command.storyboard_command import StoryboardCommand
from osbtk.models.command.storyboard_command_kind import StoryboardCommandKind
from osbtk.models.storyboard.storyboard_layer import StoryboardLayer
from osbtk.models.storyboard.storyboard_sprite import StoryboardSprite
from osbtk.models.interop.storybrew_script_options import StorybrewScriptOptions
from osbtk.models.text.text_align import TextAlign
from osbtk.models.text.text_direction import TextDirection
from osbtk.models.text.text_font import TextFont
from osbtk.models.text.text_justify import TextJustify
from osbtk.models.text.text_kern_run import TextKernRun
from osbtk.models.text.text_options import TextOptions
from osbtk.models.text.text_style import TextStyle
from osbtk.models.text.text_style_run import TextStyleRun
from osbtk.models.text.text_unit import TextUnit
from osbtk.models.timeline.timeline_context import TimelineContext
from osbtk.models.timeline.timeline_tree import TimelineTree
from osbtk.models.storyboard.transform_timeline3d import TransformTimeline3d
from osbtk.models.core.vector2 import Vector2
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.models.media.video_codec import VideoCodec
from osbtk.models.media.video_preset import VideoPreset
from osbtk.models.scene.world_space import WorldSpace

@dataclass
class AdapterIdOptions:
    """`Adapter.get` / `Adapter.unregister`."""
    # The adapter id.
    id: str

@dataclass
class AdapterRegisterOptions:
    """`Adapter.register`."""
    # The adapter to register.
    adapter: AdapterDescriptor

@dataclass
class AeBuildAepFileOptions:
    """`AfterEffects.buildAepFile`: build an `.aep` from a storyboard or an import
plan and write it to `path` in one call, without returning the document."""
    # The `.aep` file to write. Missing parent folders are created.
    path: str
    # Build options.
    options: Optional[AeBuildOptions] = None
    # An already planned import (alternative to `storyboard`).
    plan: Optional[ImportPlan] = None
    # The storyboard model to plan and convert (alternative to `plan`).
    storyboard: Optional[Storyboard] = None

@dataclass
class AeBuildAepOptions:
    """`AfterEffects.buildAep`: build an executable `.aep` document from a
storyboard or an import plan."""
    # Build options.
    options: Optional[AeBuildOptions] = None
    # An already planned import (alternative to `storyboard`).
    plan: Optional[ImportPlan] = None
    # The storyboard model to plan and convert (alternative to `plan`).
    storyboard: Optional[Storyboard] = None

@dataclass
class AeDocumentParseOptions:
    """`AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree."""
    # The file bytes.
    bytes: Optional[List[int]] = None
    # The format; inferred from the path extension or content when absent.
    format: Optional[AeDocumentFormat] = None
    # The file path (used when `bytes` is empty).
    path: Optional[str] = None

@dataclass
class AeParseAepOptions:
    """`AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes."""
    # The `.aep` file bytes.
    bytes: Optional[List[int]] = None
    # How keyframes are parsed (custom easing intensity, ...).
    options: Optional[AeParseOptions] = None
    # The `.aep` file path (used when `bytes` is empty).
    path: Optional[str] = None

@dataclass
class AeParseAepxOptions:
    """`AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text."""
    # How keyframes are parsed (custom easing intensity, ...).
    options: Optional[AeParseOptions] = None
    # The `.aepx` file path (used when `text` is absent).
    path: Optional[str] = None
    # The `.aepx` document text.
    text: Optional[str] = None

@dataclass
class AeParseLiveOptions:
    """`AfterEffects.parseLive`: the live-extraction rows of a project database."""
    # The rows (from `Project.snapshotAe` or a live extraction).
    snapshot: AeLiveSnapshot
    # An optional static `.aep`/`.aepx` project used to fill missing structural
    # metadata and act as a differential oracle; live values and timing win.
    enrichment: Optional[AeLiveEnrichment] = None
    # How keyframes are parsed (custom easing intensity, ...).
    options: Optional[AeParseOptions] = None

@dataclass
class AeToLiveSnapshotOptions:
    """`AfterEffects.toLiveSnapshot`: a project as live-extraction database rows."""
    # The `.aep` file bytes (used when `project` is absent).
    bytes: Optional[List[int]] = None
    # How the `.aep` is parsed (custom easing intensity, project root, ...).
    options: Optional[AeParseOptions] = None
    # The `.aep` file path (used when `project` is absent and `bytes` is empty).
    path: Optional[str] = None
    # A parsed project (from `parseAep`, `parseAepx` or `parseLive`). Give `path` or `bytes`
    # instead to parse a `.aep` and convert it in one call, without the project leaving the
    # toolkit.
    project: Optional[AeProject] = None
    # Which compositions and layers are written.
    snapshot: Optional[AeLiveSnapshotOptions] = None

@dataclass
class AeWriteDocumentOptions:
    """`AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document."""
    # The document to serialise.
    document: AeDocument
    # Write even when the target format reports losses (default false).
    allowLosses: Optional[bool] = None
    # Optional file path to write the bytes to as well.
    path: Optional[str] = None

@dataclass
class Animation2dConfigureOptions:
    """Set a 2D animation's static configuration."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin.
    origin: Optional[OsbOrigin] = None
    # The sprite texture path.
    texturePath: Optional[str] = None

@dataclass
class Animation3dConfigureOptions:
    """Set a 3D animation's static configuration."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin id (`0..8`).
    origin: Optional[int] = None
    # The local pivot.
    pivot: Optional[Vector3] = None
    # The child ordering strategy.
    sorter: Optional[SorterType] = None
    # The sort key used by index sorters.
    sortIndex: Optional[float] = None
    # The texture path.
    texturePath: Optional[str] = None
    # The painter's-algorithm depth.
    zDepth: Optional[float] = None

@dataclass
class ApplyEasingOptions:
    """An easing evaluation request."""
    # The easing function.
    easing: OsbEasing
    # The normalized time in `0.0..=1.0`.
    t: float

@dataclass
class ArcOptions:
    """A circular-arc sampling request."""
    # The arc centre.
    center: Vector2
    # The radius.
    radius: float
    # The start angle in degrees.
    startAngle: float
    # The sweep angle in degrees.
    sweepAngle: float
    # The number of points (default `64`).
    count: Optional[int] = None

@dataclass
class AssetCopyPlanOptions:
    """`Assets.copyPlan`."""
    # The manifest entries.
    entries: List[AssetManifestEntry]
    # The absolute project root.
    projectRoot: str
    # The absolute mapset root.
    mapsetRoot: str

@dataclass
class AssetCopyOptions:
    """`Assets.copy`."""
    # The copies to run (from `Assets.copyPlan`).
    entries: List[AssetCopyEntry]

@dataclass
class AssetManifestOptions:
    """`Assets.manifest`."""
    # The project assets.
    assets: List[AssetSource]
    # The storyboard folder inside the mapset (`sb/` by default).
    sbPrefix: Optional[str] = None

@dataclass
class AtlasOptions:
    """A sprite-atlas packing request."""
    # The frame image paths.
    paths: List[str]
    # The atlas output path.
    output: str
    # The maximum atlas width in pixels.
    maxWidth: int
    # The padding between frames in pixels (default `0`).
    padding: Optional[int] = None

@dataclass
class BeatmapConfigureOptions:
    """A beatmap update request."""
    # The map artist.
    artist: Optional[str] = None
    # The audio filename.
    audioFilename: Optional[str] = None
    # The map creator.
    creator: Optional[str] = None
    # The map title.
    title: Optional[str] = None
    # The difficulty name.
    version: Optional[str] = None

@dataclass
class BeatmapCreateOptions:
    """A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories)."""
    # Approach rate.
    approachRate: Optional[float] = None
    # The map artist.
    artist: Optional[str] = None
    # The map artist in its original script.
    artistUnicode: Optional[str] = None
    # The audio filename.
    audioFilename: Optional[str] = None
    # `[General]` `AudioLeadIn` in milliseconds.
    audioLeadIn: Optional[float] = None
    # The mapset background filename.
    backgroundPath: Optional[str] = None
    # The beatmap set id.
    beatmapSetId: Optional[int] = None
    # Editor bookmark timestamps.
    bookmarks: Optional[List[float]] = None
    # Break intervals.
    breaks: Optional[List[BeatmapBreak]] = None
    # Circle size.
    circleSize: Optional[float] = None
    # Combo colors.
    comboColors: Optional[List[Color4]] = None
    # The map creator.
    creator: Optional[str] = None
    # The `.osu` format version.
    formatVersion: Optional[int] = None
    # Hit objects.
    hitObjects: Optional[List[HitObject]] = None
    # HP drain rate.
    hpDrainRate: Optional[float] = None
    # The beatmap id.
    id: Optional[int] = None
    # The ruleset mode.
    mode: Optional[int] = None
    # Overall difficulty.
    overallDifficulty: Optional[float] = None
    # `[General]` `PreviewTime` in milliseconds (`-1` when unset).
    previewTime: Optional[float] = None
    # Slider velocity multiplier.
    sliderMultiplier: Optional[float] = None
    # Slider tick rate.
    sliderTickRate: Optional[float] = None
    # The map's source.
    source: Optional[str] = None
    # Stack leniency.
    stackLeniency: Optional[float] = None
    # The map's tags.
    tags: Optional[str] = None
    # Timing points.
    timingPoints: Optional[List[ControlPoint]] = None
    # The map title.
    title: Optional[str] = None
    # The map title in its original script.
    titleUnicode: Optional[str] = None
    # The difficulty name.
    version: Optional[str] = None

@dataclass
class BeatmapHitsoundOptions:
    """A request to resolve a beatmap's hitsound timeline."""
    # osu!'s audio offset in milliseconds: a positive value moves every
    # event that much earlier relative to the music.
    audioOffset: Optional[float] = None
    # The mapset folder (or `.osz` archive / `.osu` file) used for beatmap
    # hitsound samples that select a custom sample bank.
    mapsetPath: Optional[str] = None
    # Prefer the skin's samples over the mapset's samples.
    skinHitsounds: Optional[bool] = None
    # A skin folder path or `.osk` archive (default: the bundled skin).
    skinPath: Optional[str] = None

@dataclass
class BeatmapNameOptions:
    """A request naming a beatmap difficulty."""
    # The beatmap difficulty name (`version`).
    name: str

@dataclass
class BeatmapTimeOptions:
    """A timing query against a beatmap model."""
    # The query time in milliseconds.
    time: float

@dataclass
class BooleanOptions:
    """A polygon boolean request."""
    # The subject polygon.
    subject: List[Vector2]
    # The clip polygon.
    clip: List[Vector2]
    # The operation to apply.
    operation: BooleanOperation

@dataclass
class Box2CenterOptions:
    """Return the center point of a 2D bounding box."""
    # The input box.
    value: Box2

@dataclass
class Box2ContainsOptions:
    """Return whether a point lies inside or on a 2D bounding box."""
    # The point to test.
    point: Vector2
    # The input box.
    value: Box2

@dataclass
class Box2FromCenterSizeOptions:
    """Build a 2D bounding box from its center and size."""
    # The box center.
    center: Vector2
    # The box width and height.
    size: Vector2

@dataclass
class Box2SizeOptions:
    """Return the width and height of a 2D bounding box as a vector."""
    # The input box.
    value: Box2

@dataclass
class Camera2dConfigureOptions:
    """Set a 2D camera's static configuration."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin.
    origin: Optional[OsbOrigin] = None

@dataclass
class Camera2dDistanceOptions:
    """A 2D camera distance query for DOF/LOD sampling."""
    # The distance in world units.
    distance: float

@dataclass
class Camera2dStateOptions:
    """A request to sample a 2D camera."""
    # The sample time in milliseconds.
    time: float

@dataclass
class Camera2dTimeOptions:
    """A 2D camera time request."""
    # The sample time in milliseconds.
    time: float

@dataclass
class Camera3dConfigureOptions:
    """Set a 3D camera's static configuration."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # Occlusion culling / hidden-surface removal options.
    occlusion: Optional[OcclusionOptions] = None
    # The sprite anchor origin id (`0..8`).
    origin: Optional[int] = None
    # The local pivot.
    pivot: Optional[Vector3] = None
    # The child ordering strategy.
    sorter: Optional[SorterType] = None
    # The sort key used by index sorters.
    sortIndex: Optional[float] = None
    # The painter's-algorithm depth.
    zDepth: Optional[float] = None

@dataclass
class Camera3dCreateOptions:
    """Create an empty 3D camera value of the requested kind."""
    # The camera projection (default perspective).
    kind: Optional[Camera3dKind] = None

@dataclass
class Camera3dDistanceOptions:
    """A 3D camera distance query for DOF/LOD sampling."""
    # The distance in world units.
    distance: float

@dataclass
class Camera3dLinearizeZOptions:
    """Linearize a normalized device depth value through the camera's clip planes."""
    # The sampled camera state.
    camera: Camera3dState
    # The normalized device depth.
    z: float

@dataclass
class Camera3dOpacityAtOptions:
    """Evaluate the camera's near/far distance fade opacity at a depth."""
    # The sampled camera state.
    camera: Camera3dState
    # The projected `w` distance.
    distance: float

@dataclass
class Camera3dStateOptions:
    """A request to sample a 3D camera."""
    # The sample time in milliseconds.
    time: float

@dataclass
class Camera3dTimeOptions:
    """A 3D camera time request."""
    # The sample time in milliseconds.
    time: float

@dataclass
class Camera3dToScreenSpaceOptions:
    """Project a 3D point through the camera into screen-space x, y, depth and w."""
    # The sampled camera state.
    camera: Camera3dState
    # The world-view-projection transform.
    transform: Matrix4
    # The world-space point to project.
    point: Vector3

@dataclass
class ColorAdjustHueOptions:
    """Rotate a color's HSL hue by the given angle in degrees."""
    # The input color.
    color: Color4
    # The hue rotation in degrees.
    degrees: float

@dataclass
class ColorApplyChannelOptions:
    """Apply a named color operation to every keyframe in a color channel."""
    # The color keyframe channel.
    channel: Channel2d
    # The named color operation.
    op: ColorApplyOp
    # The target alpha.
    alpha: Optional[float] = None
    # The operation amount.
    amount: Optional[float] = None
    # The component index.
    component: Optional[int] = None
    # The hue rotation in degrees.
    degrees: Optional[float] = None
    # The second color for `mix`.
    other: Optional[Color4] = None
    # The color space.
    space: Optional[ColorSpace] = None
    # The numeric component operand applied to each channel keyframe.
    value: Optional[float] = None
    # The mixing weight.
    weight: Optional[float] = None

@dataclass
class ColorApplyOptions:
    """Apply a named color operation to a single color."""
    # The input color.
    color: Color4
    # The named color operation.
    op: ColorApplyOp
    # The target alpha.
    alpha: Optional[float] = None
    # The operation amount.
    amount: Optional[float] = None
    # The component index.
    component: Optional[int] = None
    # The hue rotation in degrees.
    degrees: Optional[float] = None
    # The second color for `mix`.
    other: Optional[Color4] = None
    # The color space.
    space: Optional[ColorSpace] = None
    # The numeric component operand for the color operation.
    value: Optional[float] = None
    # The mixing weight.
    weight: Optional[float] = None

@dataclass
class ColorComplementOptions:
    """Return the color with its HSL hue rotated by 180 degrees."""
    # The input color.
    color: Color4

@dataclass
class ColorDarkenOptions:
    """Reduce a color's HSL lightness by the given amount."""
    # The input color.
    color: Color4
    # The operation amount.
    amount: float

@dataclass
class ColorDesaturateOptions:
    """Reduce a color's HSL saturation by the given amount."""
    # The input color.
    color: Color4
    # The operation amount.
    amount: float

@dataclass
class ColorFadeInOptions:
    """Raise a color's alpha channel by the given amount."""
    # The input color.
    color: Color4
    # The operation amount.
    amount: float

@dataclass
class ColorFadeOutOptions:
    """Lower a color's alpha channel by the given amount."""
    # The input color.
    color: Color4
    # The operation amount.
    amount: float

@dataclass
class ColorFadeOptions:
    """Set a color's alpha channel to the given alpha value."""
    # The input color.
    color: Color4
    # The target alpha.
    alpha: float

@dataclass
class ColorFromHsbOptions:
    """Build a color from hue/saturation/brightness/alpha components."""
    # The hue in turns.
    hue: float
    # The saturation.
    saturation: float
    # The brightness.
    brightness: float
    # The alpha.
    alpha: float

@dataclass
class ColorFromHslOptions:
    """Build a color from an HSL vector `[h, s, l, a]`."""
    # The hue/saturation/lightness/alpha vector.
    hsl: Vector4

@dataclass
class ColorFromSpaceOptions:
    """Convert an (x, y, z, w) tuple from the chosen color space back to a color."""
    # The color components in the source space.
    value: Vector4
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None

@dataclass
class ColorGradientChannelOptions:
    """Build a color keyframe channel by sampling a gradient across a time range."""
    # The gradient stops.
    stops: List[ColorStop]
    # The sample count (default `16`).
    count: Optional[int] = None
    # The range end.
    end: Optional[float] = None
    # Whether the gradient repeats.
    repeat: Optional[bool] = None
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None
    # The range start.
    start: Optional[float] = None

@dataclass
class ColorGradientOptions:
    """Sample a multi-stop gradient at a normalized time in the chosen color space."""
    # The gradient stops.
    stops: List[ColorStop]
    # The sample time.
    t: float
    # Whether the gradient repeats.
    repeat: Optional[bool] = None
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None

@dataclass
class ColorGrayscaleOptions:
    """Drop HSL saturation to zero while preserving lightness and alpha."""
    # The input color.
    color: Color4

@dataclass
class ColorInvertOptions:
    """Invert RGB channels while keeping alpha unchanged."""
    # The input color.
    color: Color4

@dataclass
class ColorLerpOptions:
    """Linearly interpolate between two colors."""
    # The color at `t = 0`.
    a: Color4
    # The color at `t = 1`.
    b: Color4
    # The interpolation factor.
    t: float

@dataclass
class ColorLightenOptions:
    """Raise a color's HSL lightness by the given amount."""
    # The input color.
    color: Color4
    # The operation amount.
    amount: float

@dataclass
class ColorMixOptions:
    """Blend two colors using a weighted mix that accounts for alpha."""
    # The input color.
    color: Color4
    # The second color.
    other: Color4
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None
    # The mixing weight (default `0.5`).
    weight: Optional[float] = None

@dataclass
class ColorMultiplyRgbOptions:
    """Multiply a color RGB channels by a factor, preserving alpha."""
    # The input color.
    color: Color4
    # The RGB multiplier.
    factor: float

@dataclass
class ColorNamedOptions:
    """Return a named color from the OpenTK palette."""
    # The palette color name.
    name: ColorName

@dataclass
class ColorOffsetChannelOptions:
    """Offset every keyframe in a color channel by a per-component delta."""
    # The color keyframe channel.
    channel: Channel2d
    # The per-component delta.
    delta: Vector4
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None

@dataclass
class ColorOffsetOptions:
    """Add a per-component (x, y, z, w) delta to a color in the chosen color space."""
    # The input color.
    color: Color4
    # The per-component delta.
    delta: Vector4
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None

@dataclass
class ColorOpacifyOptions:
    """Increase a color's alpha channel by the given amount."""
    # The input color.
    color: Color4
    # The operation amount.
    amount: float

@dataclass
class ColorRandomizeChannelOptions:
    """Jitter every keyframe of a color channel within seeded per-component ranges."""
    # The color keyframe channel.
    channel: Channel2d
    # The maximum component offset.
    max: Optional[Vector4] = None
    # The minimum component offset.
    min: Optional[Vector4] = None
    # The deterministic randomization seed.
    seed: Optional[int] = None
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None

@dataclass
class ColorRandomizeOptions:
    """Jitter a color's components within seeded per-component ranges in the chosen space."""
    # The input color.
    color: Color4
    # The maximum component offset.
    max: Optional[Vector4] = None
    # The minimum component offset.
    min: Optional[Vector4] = None
    # The deterministic randomization seed.
    seed: Optional[int] = None
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None

@dataclass
class ColorRotateHueOptions:
    """Rotate a color's HSL hue by the given angle in degrees."""
    # The input color.
    color: Color4
    # The hue rotation in degrees.
    degrees: float

@dataclass
class ColorSaturateOptions:
    """Raise a color's HSL saturation by the given amount."""
    # The input color.
    color: Color4
    # The operation amount.
    amount: float

@dataclass
class ColorScaleChannelOptions:
    """Multiply every keyframe of a color channel by a per-component factor."""
    # The color keyframe channel.
    channel: Channel2d
    # The per-component factor.
    factor: Vector4
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None

@dataclass
class ColorScaleOptions:
    """Multiply a color's components by a per-component factor in the chosen color space."""
    # The input color.
    color: Color4
    # The per-component factor.
    factor: Vector4
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None

@dataclass
class ColorSetComponentOptions:
    """Replace one component of a color in the chosen color space."""
    # The input color.
    color: Color4
    # The component index.
    component: int
    # The new component value.
    value: float
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None

@dataclass
class ColorShadeOptions:
    """Mix a color toward black by the given weight."""
    # The input color.
    color: Color4
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None
    # The shade weight (default `0.5`).
    weight: Optional[float] = None

@dataclass
class ColorTintOptions:
    """Mix a color toward white by the given weight."""
    # The input color.
    color: Color4
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None
    # The tint weight (default `0.5`).
    weight: Optional[float] = None

@dataclass
class ColorToHslOptions:
    """Convert a color to its HSL vector `[h, s, l, a]`."""
    # The input color.
    color: Color4

@dataclass
class ColorToRgba8Options:
    """Convert a color to 8-bit RGBA channels."""
    # The input color.
    color: Color4

@dataclass
class ColorToSpaceOptions:
    """Convert a color to an (x, y, z, w) tuple in the chosen color space."""
    # The input color.
    color: Color4
    # The color space (default `rgb`).
    space: Optional[ColorSpace] = None

@dataclass
class ColorTransparentizeOptions:
    """Decrease a color's alpha channel by the given amount."""
    # The input color.
    color: Color4
    # The operation amount.
    amount: float

@dataclass
class ColorWithAlphaOptions:
    """Return a color with its alpha channel set to the given value."""
    # The input color.
    color: Color4
    # The target alpha.
    alpha: float

@dataclass
class CommandAlignCommandsOptions:
    """Snap command times to a beat grid and quantize scalar values to a step."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The beat duration.
    beat: Optional[float] = None
    # The alignment offset.
    offset: Optional[float] = None
    # The alignment subdivision.
    subdivision: Optional[int] = None
    # The value quantization step.
    valueStep: Optional[float] = None

@dataclass
class CommandApplyBezierOptions:
    """Re-ease command spans using a cubic-bezier control curve."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The command kind.
    kind: StoryboardCommandKind
    # The cubic-bezier x1 control point.
    x1: float
    # The cubic-bezier y1 control point.
    y1: float
    # The cubic-bezier x2 control point.
    x2: float
    # The cubic-bezier y2 control point.
    y2: float
    # The sample count.
    samples: Optional[int] = None

@dataclass
class CommandApplyEasingOptions:
    """Re-ease command spans using the requested easing function."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The command kind.
    kind: StoryboardCommandKind
    # The easing function.
    easing: Union[OsbEasing, CubicBezierEasing, Easing]
    # The sample count.
    samples: Optional[int] = None

@dataclass
class CommandColorCreateOptions:
    """A request to build a color command (color, colorHsb)."""
    # The command start time in milliseconds.
    startTime: float
    # The start field of CommandColorCreateRequest.
    start: Color4
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The end field of CommandColorCreateRequest.
    end: Optional[Color4] = None
    # The command end time in milliseconds; defaults to `startTime`.
    endTime: Optional[float] = None

@dataclass
class CommandCreateOptions:
    """A request to build a command of any kind from typed endpoint values."""
    # The command kind.
    kind: StoryboardCommandKind
    # The command start time in milliseconds.
    startTime: float
    # The value at the start time.
    start: CommandValue
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The value at the end time; defaults to `start`.
    end: Optional[CommandValue] = None
    # The command end time in milliseconds; defaults to `startTime`.
    endTime: Optional[float] = None

@dataclass
class CommandDuplicateCommandsOptions:
    """Clone a command set several times, shifting each copy by an offset in milliseconds."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The duplication count.
    count: Optional[int] = None
    # The duplication time offset.
    offset: Optional[float] = None

@dataclass
class CommandFilterCommandsOptions:
    """Keep only commands matching the kind or time range."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The range end.
    end: Optional[float] = None
    # A command kind filter.
    kind: Optional[StoryboardCommandKind] = None
    # The range start.
    start: Optional[float] = None

@dataclass
class CommandFlattenCommandsOptions:
    """Collapse commands to a single constant span using the chosen flatten mode."""
    # The input commands.
    commands: List[StoryboardCommand]
    # A command kind filter.
    kind: Optional[StoryboardCommandKind] = None
    # The flatten mode.
    mode: Optional[FlattenMode] = None
    # The constant value when `mode` is `value`.
    value: Optional[float] = None

@dataclass
class CommandLoopCreateOptions:
    """`Generator.createCommandLoop`: build a command loop."""
    # How many times the loop repeats.
    count: int
    # The loop start time in milliseconds (default: the first wrapped command).
    startTime: Optional[float] = None
    # The command kinds to wrap (default: every top-level command).
    kinds: Optional[List[StoryboardCommandKind]] = None

@dataclass
class CommandMapCommandsOptions:
    """Map scalar command values through a scale and offset transform."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The value offset.
    valueOffset: Optional[float] = None
    # The value scale.
    valueScale: Optional[float] = None

@dataclass
class CommandMergeCommandsOptions:
    """Merge adjacent continuous commands of the same kind within a tolerance."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The merge tolerance.
    tolerance: Optional[float] = None

@dataclass
class CommandOffsetCreateOptions:
    """`Generator.createCommandOffset`: build a command time offset."""
    # The offset in milliseconds.
    offset: float
    # The command kinds to shift (default: every command).
    kinds: Optional[List[StoryboardCommandKind]] = None

@dataclass
class CommandParameterCreateOptions:
    """A request to build a parameter command (additive, flipH, flipV)."""
    # The command start time in milliseconds.
    startTime: float
    # The parameter to apply.
    parameter: ParameterType
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command end time in milliseconds; defaults to `startTime`.
    endTime: Optional[float] = None

@dataclass
class CommandQuantizeCommandsOptions:
    """Round command times and scalar values to the requested steps."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The time quantization step.
    timeStep: Optional[float] = None
    # The value quantization step.
    valueStep: Optional[float] = None

@dataclass
class CommandRandomizeCommandsOptions:
    """Add seeded jitter to command endpoint values within a range."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The randomization maximum.
    max: Optional[float] = None
    # The randomization minimum.
    min: Optional[float] = None
    # The deterministic randomization seed.
    seed: Optional[int] = None

@dataclass
class CommandRemoveCommandsOptions:
    """Remove commands matching the kind or time range."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The range end.
    end: Optional[float] = None
    # A command kind filter.
    kind: Optional[StoryboardCommandKind] = None
    # The range start.
    start: Optional[float] = None

@dataclass
class CommandOptions:
    """A sprite command with typed endpoint values."""
    # The command kind.
    kind: CommandRequestKind
    # The command start time in milliseconds.
    startTime: float
    # The command end time in milliseconds.
    endTime: float
    # The easing function or custom cubic-bezier curve.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The typed start value (scalar, point, color or parameter).
    start: Optional[CommandValue] = None
    # The typed end value (scalar, point, color or parameter).
    end: Optional[CommandValue] = None
    # The parameter kind for a `parameter` command.
    parameter: Optional[ParameterType] = None

@dataclass
class CommandReverseCommandsOptions:
    """Reverse command order and values in time about a span."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The range start.
    start: float
    # The range end.
    end: float

@dataclass
class CommandScalarCreateOptions:
    """A request to build a scalar command (moveX, moveY, scale, rotate, fade)."""
    # The command start time in milliseconds.
    startTime: float
    # The start field of CommandScalarCreateRequest.
    start: float
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The end field of CommandScalarCreateRequest.
    end: Optional[float] = None
    # The command end time in milliseconds; defaults to `startTime`.
    endTime: Optional[float] = None

@dataclass
class CommandScaleCommandsOptions:
    """Scale command times about an anchor by a factor."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The scaling factor.
    factor: float
    # The scaling anchor time.
    anchor: Optional[float] = None

@dataclass
class CommandSelectCommandsOptions:
    """Select commands matching a kind and/or time range without mutating the input."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The range end.
    end: Optional[float] = None
    # A command kind filter.
    kind: Optional[StoryboardCommandKind] = None
    # The range start.
    start: Optional[float] = None

@dataclass
class CommandSetEasingOptions:
    """Set the easing function on every command in the set."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The easing function.
    easing: Union[OsbEasing, CubicBezierEasing, Easing]

@dataclass
class CommandShiftCommandsOptions:
    """Shift every command's start and end time by a delta in milliseconds."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The shift delta.
    delta: float

@dataclass
class CommandSplitCommandsOptions:
    """Split commands spanning a time into two linear pieces."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The split time.
    at: float

@dataclass
class CommandVectorCreateOptions:
    """A request to build a vector command (move, scaleVec, anchor)."""
    # The command start time in milliseconds.
    startTime: float
    # The start field of CommandVectorCreateRequest.
    start: Vector2
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The end field of CommandVectorCreateRequest.
    end: Optional[Vector2] = None
    # The command end time in milliseconds; defaults to `startTime`.
    endTime: Optional[float] = None

@dataclass
class ControlPointConfigureOptions:
    """A control-point update request."""
    # Whether kiai time is active.
    isKiai: Optional[bool] = None
    # The point's start time in milliseconds.
    time: Optional[float] = None
    # The default sample volume.
    volume: Optional[float] = None

@dataclass
class ControlPointCreateOptions:
    """A `ControlPoint` create request."""
    # Beat duration in milliseconds.
    beatDuration: Optional[float] = None
    # Beats per measure.
    beatPerMeasure: Optional[int] = None
    # The custom sample-set index.
    customSampleSet: Optional[int] = None
    # The osu! effect flags bitfield.
    effectFlags: Optional[int] = None
    # Whether kiai time is active.
    isKiai: Optional[bool] = None
    # Whether the first bar line is omitted.
    omitFirstBarLine: Optional[bool] = None
    # The sample set.
    sampleSet: Optional[SampleSet] = None
    # Slider velocity multiplier.
    speedMultiplier: Optional[float] = None
    # The point's start time in milliseconds.
    time: Optional[float] = None
    # Whether this is a red line.
    timingChange: Optional[bool] = None
    # The default sample volume.
    volume: Optional[float] = None

@dataclass
class Create3DCameraTrackerOptions:
    """Request to create the `3D Camera Tracker` Perspective effect."""
    # Shot Type (0: Fixed Angle of View, 1: Variable Zoom, 2: Specify Angle of View).
    shotType: Optional[int] = None
    # Horizontal Angle of View [range 1..170].
    horizontalAngleOfView: Optional[float] = None
    # Show Track Points (0: 2D Source, 1: 3D Solved).
    showTrackPoints: Optional[int] = None
    # Render Track Points.
    renderTrackPoints: Optional[bool] = None
    # Track Point Size [range 0..1000].
    trackPointSize: Optional[float] = None
    # Target Size [range 1..1000].
    targetSize: Optional[float] = None
    # Solve Method (0: Auto Detect, 1: Typical, 2: Mostly Flat Scene, 3: Tripod Pan).
    advancedSolveMethod: Optional[int] = None
    # Detailed Analysis.
    advancedDetailedAnalysis: Optional[bool] = None
    # Solve Lens Distortion.
    advancedLensDistortion: Optional[bool] = None
    # Undistort Footage.
    advancedUndistort: Optional[bool] = None
    # Auto-delete Points Across Time.
    advancedAutoDeletePoints: Optional[bool] = None
    # Hide Warning Banner.
    advancedHideWarningBanner: Optional[bool] = None

@dataclass
class Create3DChannelExtractOptions:
    """Request to create the `3D Channel Extract` 3D Channel effect."""
    # 3D Channel (0: Z-Depth, 1: Object ID, 2: Texture UV, 3: Surface Normals, 4: Coverage, 5: Background RGB, 6: Unclamped RGB, 7: Material ID).
    channel: Optional[int] = None
    # Black Point [range -1000000..1000000].
    blackPoint: Optional[float] = None
    # White Point [range -1000000..1000000].
    whitePoint: Optional[float] = None
    # Clamp Output.
    clampOutput: Optional[bool] = None
    # Invert Depth Map.
    invertDepthMap: Optional[bool] = None
    # Anti-alias.
    antialias: Optional[bool] = None

@dataclass
class Create3DGlassesOptions:
    """Request to create the `3D Glasses` Perspective effect."""
    # Left View.
    leftView: Optional[int] = None
    # Right View.
    rightView: Optional[int] = None
    # Scene Convergence [range -1000..1000].
    sceneConvergence: Optional[float] = None
    # Vertical Alignment [range -1000..1000].
    verticalAlignment: Optional[float] = None
    # Units (0: Pixels, 1: % of Source).
    units: Optional[int] = None
    # Swap Left-Right.
    leftRightSwap: Optional[bool] = None
    # 3D View (0: Stereo Pair (Side by Side), 1: Over Under, 2: Interlace Upper L Lower R, 3: Red Green LR, 4: Red Blue LR, 5: Balanced Colored Red Blue, 6: Balanced Red Green LR, 7: Balanced Red Blue LR, 8: Difference).
    view3d: Optional[int] = None
    # Balance [range 0..20].
    balance: Optional[float] = None

@dataclass
class Create3DLayerInstanceOptions:
    """Request to create the `3D Layer Instance` 3D Channel effect."""
    # Layer.
    layer: Optional[int] = None

@dataclass
class Create3DPointControlOptions:
    """Request to create the `3D Point Control` Expression Controls effect."""
    # 3D Point.
    point: Optional[Vector3] = None

@dataclass
class Create4ColorGradientOptions:
    """Request to create the `4-Color Gradient` Generate effect."""
    # Point 1.
    positionsColorsPoint1: Optional[Vector2] = None
    # Color 1.
    positionsColorsColor1: Optional[Color4] = None
    # Point 2.
    positionsColorsPoint2: Optional[Vector2] = None
    # Color 2.
    positionsColorsColor2: Optional[Color4] = None
    # Point 3.
    positionsColorsPoint3: Optional[Vector2] = None
    # Color 3.
    positionsColorsColor3: Optional[Color4] = None
    # Point 4.
    positionsColorsPoint4: Optional[Vector2] = None
    # Color 4.
    positionsColorsColor4: Optional[Color4] = None
    # Blend [range 1..10000].
    blend: Optional[float] = None
    # Jitter [range 0..500].
    jitter: Optional[float] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
    blendingMode: Optional[int] = None

@dataclass
class CreateAddGrainOptions:
    """Request to create the `Add Grain` Noise & Grain effect."""
    # Viewing Mode (0: Preview, 1: Blending Matte, 2: Final Output).
    viewingMode: Optional[int] = None
    # Preset (0: None, 1: Fine 35mm, 2: Coarse 16mm, 3: Vintage 8mm, 4: Video Noise, 5: Monochrome High Speed).
    preset: Optional[int] = None
    # Center.
    previewRegionCenter: Optional[Vector2] = None
    # Width [range 1..10000].
    previewRegionWidth: Optional[float] = None
    # Height [range 1..10000].
    previewRegionHeight: Optional[float] = None
    # Show Box.
    previewRegionShowBox: Optional[bool] = None
    # Box Color.
    previewRegionBoxColor: Optional[Color4] = None
    # Intensity [range 0..100].
    tweakingIntensity: Optional[float] = None
    # Size [range 0.05..100].
    tweakingSize: Optional[float] = None
    # Softness [range 0..100].
    tweakingSoftness: Optional[float] = None
    # Aspect Ratio [range 0.05..20].
    tweakingAspectRatio: Optional[float] = None
    # Red Intensity [range 0..10].
    tweakingChannelIntensitiesRedIntensity: Optional[float] = None
    # Green Intensity [range 0..10].
    tweakingChannelIntensitiesGreenIntensity: Optional[float] = None
    # Blue Intensity [range 0..10].
    tweakingChannelIntensitiesBlueIntensity: Optional[float] = None
    # Red Size [range 0..10].
    tweakingChannelSizeRedSize: Optional[float] = None
    # Green Size [range 0..10].
    tweakingChannelSizeGreenSize: Optional[float] = None
    # Blue Size [range 0..10].
    tweakingChannelSizeBlueSize: Optional[float] = None
    # Monochromatic.
    colorMonochromatic: Optional[bool] = None
    # Saturation [range 0..10].
    colorSaturation: Optional[float] = None
    # Tint Amount [range 0..1].
    colorTintAmount: Optional[float] = None
    # Tint Color.
    colorTintColor: Optional[Color4] = None
    # Red Balance [range 0..10].
    colorRedBalance: Optional[float] = None
    # Green Balance [range 0..10].
    colorGreenBalance: Optional[float] = None
    # Blue Balance [range 0..10].
    colorBlueBalance: Optional[float] = None
    # Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).
    applicationBlendingMode: Optional[int] = None
    # Shadows [range 0..10].
    applicationShadows: Optional[float] = None
    # Midtones [range 0..10].
    applicationMidtones: Optional[float] = None
    # Highlights [range 0..10].
    applicationHighlights: Optional[float] = None
    # Midpoint [range 0..1].
    applicationMidpoint: Optional[float] = None
    # Red Shadows [range 0..10].
    applicationChannelBalanceRedShadows: Optional[float] = None
    # Red Midtones [range 0..10].
    applicationChannelBalanceRedMidtones: Optional[float] = None
    # Red Highlights [range 0..10].
    applicationChannelBalanceRedHighlights: Optional[float] = None
    # Green Shadows [range 0..10].
    applicationChannelBalanceGreenShadows: Optional[float] = None
    # Green Midtones [range 0..10].
    applicationChannelBalanceGreenMidtones: Optional[float] = None
    # Green Highlights [range 0..10].
    applicationChannelBalanceGreenHighlights: Optional[float] = None
    # Blue Shadows [range 0..10].
    applicationChannelBalanceBlueShadows: Optional[float] = None
    # Blue Midtones [range 0..10].
    applicationChannelBalanceBlueMidtones: Optional[float] = None
    # Blue Highlights [range 0..10].
    applicationChannelBalanceBlueHighlights: Optional[float] = None
    # Animation Speed [range 0..100].
    animationAnimationSpeed: Optional[float] = None
    # Animate Smoothly.
    animationAnimateSmoothly: Optional[bool] = None
    # Random Seed [range 0..100000].
    animationRandomSeed: Optional[float] = None
    # Amount [range 0..100].
    blendWithOriginalAmount: Optional[float] = None
    # Combine Match and Mask Using (0: Add, 1: Multiply).
    blendWithOriginalCombineMatchAndMaskUsing: Optional[int] = None
    # Blur Matte [range 0..1000].
    blendWithOriginalBlurMatte: Optional[float] = None
    # Match Color Using (0: RGB, 1: Hue, 2: Chroma).
    blendWithOriginalColorMatchingMatchColorUsing: Optional[int] = None
    # Matching Color.
    blendWithOriginalColorMatchingMatchingColor: Optional[Color4] = None
    # Matching Tolerance [range 0..100].
    blendWithOriginalColorMatchingMatchingTolerance: Optional[float] = None
    # Matching Softness [range 0..100].
    blendWithOriginalColorMatchingMatchingSoftness: Optional[float] = None
    # Invert Match.
    blendWithOriginalColorMatchingInvertMatch: Optional[bool] = None
    # Mask Layer.
    blendWithOriginalMaskingLayerMaskLayer: Optional[int] = None
    # Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
    blendWithOriginalMaskingLayerMaskingMode: Optional[int] = None
    # If Mask Size Differs (0: Center, 1: Stretch to Fit).
    blendWithOriginalMaskingLayerIfMaskSizeDiffers: Optional[int] = None

@dataclass
class CreateAdvancedLightningOptions:
    """Request to create the `Advanced Lightning` Generate effect."""
    # Lightning Type (0: Direction, 1: Strike, 2: Breaking, 3: Bouncy, 4: Omni, 5: Anywhere, 6: Vertical, 7: Two-Way Strike).
    lightningType: Optional[int] = None
    # Origin.
    origin: Optional[Vector2] = None
    # Direction.
    direction: Optional[Vector2] = None
    # Conductivity State [range 0..100000].
    conductivityState: Optional[float] = None
    # Core Radius [range 0..100].
    coreSettingsCoreRadius: Optional[float] = None
    # Core Opacity [range 0..100].
    coreSettingsCoreOpacity: Optional[float] = None
    # Core Color.
    coreSettingsCoreColor: Optional[Color4] = None
    # Glow Radius [range 0..1000].
    glowSettingsGlowRadius: Optional[float] = None
    # Glow Opacity [range 0..100].
    glowSettingsGlowOpacity: Optional[float] = None
    # Glow Color.
    glowSettingsGlowColor: Optional[Color4] = None
    # Turbulence [range 0..10].
    turbulence: Optional[float] = None
    # Forking [range 0..100].
    forking: Optional[float] = None
    # Decay [range 0..1].
    decay: Optional[float] = None
    # Decay Main Core.
    decayMainCore: Optional[bool] = None
    # Alpha Obstacle [range -10..10].
    alphaObstacle: Optional[float] = None
    # Composite On Original.
    compositeOnOriginal: Optional[bool] = None
    # Complexity [range 1..12].
    expertSettingsComplexity: Optional[float] = None
    # Min Fork Distance [range 0..1000].
    expertSettingsMinForkDistance: Optional[float] = None
    # Termination Threshold [range 0..100].
    expertSettingsTerminationThreshold: Optional[float] = None
    # Main Core Collision Only.
    expertSettingsMainCoreCollisionOnly: Optional[bool] = None
    # Fractal Type (0: Linear, 1: Semi-Linear, 2: Spline).
    expertSettingsFractalType: Optional[int] = None
    # Core Drain [range 0..100].
    expertSettingsCoreDrain: Optional[float] = None
    # Fork Strength [range 0..100].
    expertSettingsForkStrength: Optional[float] = None
    # Fork Variation [range 0..100].
    expertSettingsForkVariation: Optional[float] = None

@dataclass
class CreateAdvancedSpillSuppressorOptions:
    """Request to create the `Advanced Spill Suppressor` Keying effect."""
    # Method (0: Standard, 1: Ultra).
    method: Optional[int] = None
    # Suppression [range 0..200].
    suppression: Optional[float] = None
    # Key Color.
    ultraSettingsKeyColor: Optional[Color4] = None
    # Tolerance [range 0..100].
    ultraSettingsTolerance: Optional[float] = None
    # Desaturate [range 0..100].
    ultraSettingsDesaturate: Optional[float] = None
    # Spill Range [range 0..100].
    ultraSettingsSpillRange: Optional[float] = None
    # Spill Color Correction [range 0..100].
    ultraSettingsSpillColorCorrection: Optional[float] = None
    # Luma Correction [range 0..100].
    ultraSettingsLumaCorrection: Optional[float] = None

@dataclass
class CreateAngleControlOptions:
    """Request to create the `Angle Control` Expression Controls effect."""
    # Angle.
    angle: Optional[float] = None

@dataclass
class CreateAnimationOptions:
    """Create an animation sprite."""
    # The texture path (relative to the mapset).
    path: str
    # The number of frames.
    frames: int
    # Delay between frames, in milliseconds.
    frameDelay: float
    # How the animation loops.
    loopType: OsbLoopType
    # The sprite anchor origin.
    origin: OsbOrigin
    # The initial position.
    position: Vector2
    # The target layer name.
    layer: Optional[str] = None

@dataclass
class CreateApplyColorLUTOptions:
    """Request to create the `Apply Color LUT` Utility effect."""
    # LUT.
    lut: Optional[str] = None

@dataclass
class CreateArithmeticOptions:
    """Request to create the `Arithmetic` Channel effect."""
    # Operator (0: And, 1: Or, 2: Xor, 3: Add, 4: Subtract, 5: Difference, 6: Min, 7: Max, 8: Block Above, 9: Block Below, 10: Slice, 11: Multiply, 12: Screen).
    operator: Optional[int] = None
    # Red Value [range 0..255].
    redValue: Optional[float] = None
    # Green Value [range 0..255].
    greenValue: Optional[float] = None
    # Blue Value [range 0..255].
    blueValue: Optional[float] = None
    # Clip Result Values.
    clip: Optional[bool] = None

@dataclass
class CreateAudioSpectrumOptions:
    """Request to create the `Audio Spectrum` Generate effect."""
    # Audio Layer.
    audioLayer: Optional[int] = None
    # Start Point.
    startPoint: Optional[Vector2] = None
    # End Point.
    endPoint: Optional[Vector2] = None
    # Path.
    path: Optional[float] = None
    # Use Polar Path.
    usePolarPath: Optional[bool] = None
    # Start Frequency [range 1..20000].
    startFrequency: Optional[float] = None
    # End Frequency [range 1..20000].
    endFrequency: Optional[float] = None
    # Frequency bands [range 1..4096].
    frequencyBands: Optional[float] = None
    # Maximum Height [range 0..10000].
    maximumHeight: Optional[float] = None
    # Audio Duration (milliseconds) [range 1..30000].
    audioDuration: Optional[float] = None
    # Audio Offset (milliseconds) [range -30000..30000].
    audioOffset: Optional[float] = None
    # Thickness [range 0..1000].
    thickness: Optional[float] = None
    # Softness [range 0..100].
    softness: Optional[float] = None
    # Inside Color.
    insideColor: Optional[Color4] = None
    # Outside Color.
    outsideColor: Optional[Color4] = None
    # Blend Overlapping Colors.
    blendOverlappingColors: Optional[bool] = None
    # Hue Interpolation.
    hueInterpolation: Optional[float] = None
    # Dynamic Hue Phase.
    dynamicHuePhase: Optional[bool] = None
    # Color Symmetry.
    colorSymmetry: Optional[bool] = None
    # Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
    displayOptions: Optional[int] = None
    # Side Options (0: Side A, 1: Side B, 2: Side A & B).
    sideOptions: Optional[int] = None
    # Duration Averaging.
    durationAveraging: Optional[bool] = None
    # Composite On Original.
    compositeOnOriginal: Optional[bool] = None

@dataclass
class CreateAudioWaveformOptions:
    """Request to create the `Audio Waveform` Generate effect."""
    # Audio Layer.
    audioLayer: Optional[int] = None
    # Start Point.
    startPoint: Optional[Vector2] = None
    # End Point.
    endPoint: Optional[Vector2] = None
    # Path.
    path: Optional[float] = None
    # Use Polar Path.
    usePolarPath: Optional[bool] = None
    # Displayed Samples [range 2..4096].
    displayedSamples: Optional[float] = None
    # Maximum Height [range 0..10000].
    maximumHeight: Optional[float] = None
    # Audio Duration (milliseconds) [range 1..30000].
    audioDuration: Optional[float] = None
    # Audio Offset (milliseconds) [range -30000..30000].
    audioOffset: Optional[float] = None
    # Thickness [range 0..1000].
    thickness: Optional[float] = None
    # Softness [range 0..100].
    softness: Optional[float] = None
    # Random Seed (Analog) [range 1..10000].
    randomSeed: Optional[float] = None
    # Inside Color.
    insideColor: Optional[Color4] = None
    # Outside Color.
    outsideColor: Optional[Color4] = None
    # Waveform Options (0: Mono, 1: Left, 2: Right).
    waveformOptions: Optional[int] = None
    # Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
    displayOptions: Optional[int] = None
    # Composite On Original.
    compositeOnOriginal: Optional[bool] = None

@dataclass
class CreateAutoColorOptions:
    """Request to create the `Auto Color` Color Correction effect."""
    # Temporal Smoothing (seconds) [range 0..4].
    temporalSmoothing: Optional[float] = None
    # Scene Detect.
    sceneDetect: Optional[bool] = None
    # Black Clip [range 0..49].
    blackClip: Optional[float] = None
    # White Clip [range 0..49].
    whiteClip: Optional[float] = None
    # Snap Neutral Midtones.
    snapNeutralMidtones: Optional[bool] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateAutoContrastOptions:
    """Request to create the `Auto Contrast` Color Correction effect."""
    # Temporal Smoothing (seconds) [range 0..4].
    temporalSmoothing: Optional[float] = None
    # Scene Detect.
    sceneDetect: Optional[bool] = None
    # Black Clip [range 0..49].
    blackClip: Optional[float] = None
    # White Clip [range 0..49].
    whiteClip: Optional[float] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateAutoLevelsOptions:
    """Request to create the `Auto Levels` Color Correction effect."""
    # Temporal Smoothing (seconds) [range 0..4].
    temporalSmoothing: Optional[float] = None
    # Scene Detect.
    sceneDetect: Optional[bool] = None
    # Black Clip [range 0..49].
    blackClip: Optional[float] = None
    # White Clip [range 0..49].
    whiteClip: Optional[float] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateBackwardsOptions:
    """Request to create the `Backwards` Audio effect."""
    # Swap Channels.
    swapChannels: Optional[bool] = None

@dataclass
class CreateBallGridOptions:
    """Request to create the `Ball Grid` Simulation effect."""
    # Grid Spacing [range 1..200].
    gridSpacing: Optional[float] = None
    # Ball Size [range 0..400].
    ballSize: Optional[float] = None
    # Coloring (0: Crisp, 1: Medium, 2: Smooth).
    coloring: Optional[int] = None
    # Shading [range -100..100].
    shading: Optional[float] = None
    # Scatter [range 0..2000].
    scatter: Optional[float] = None
    # Scatter Motion.
    scatterMotion: Optional[float] = None
    # Displace [range -1000..1000].
    displace: Optional[float] = None
    # Displace Property (0: Red, 1: Green, 2: Blue, 3: Brightness, 4: Saturation, 5: RGB, 6: Radius, 7: Diamond, 8: Spherize).
    displaceProperty: Optional[int] = None
    # Twist Angle.
    twistAngle: Optional[float] = None
    # Twist Property (0: X Axis, 1: Y Axis, 2: Radius, 3: Brightness).
    twistProperty: Optional[int] = None
    # Rotation Axis (0: X Axis, 1: Y Axis, 2: Z Axis, 3: XY Axis, 4: XZ Axis, 5: YZ Axis, 6: XYZ Axis).
    rotationAxis: Optional[int] = None
    # Rotation.
    rotation: Optional[float] = None

@dataclass
class CreateBasic3DOptions:
    """Request to create the `Basic 3D` Obsolete effect."""
    # Swivel.
    swivel: Optional[float] = None
    # Tilt.
    tilt: Optional[float] = None
    # Distance to Image [range -1000..30000].
    distanceToImage: Optional[float] = None
    # Specular Highlight.
    specularHighlight: Optional[bool] = None
    # Draw Preview Wireframe.
    previewDrawPreviewWireframe: Optional[bool] = None

@dataclass
class CreateBasicTextOptions:
    """Request to create the `Basic Text` Obsolete effect."""
    # Text.
    text: Optional[str] = None
    # Alignment (0: Left, 1: Center, 2: Right).
    alignment: Optional[int] = None
    # Position.
    position: Optional[Vector2] = None
    # Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
    fillAndStrokeDisplayOptions: Optional[int] = None
    # Fill Color.
    fillAndStrokeFillColor: Optional[Color4] = None
    # Stroke Color.
    fillAndStrokeStrokeColor: Optional[Color4] = None
    # Stroke Width [range 0..50].
    fillAndStrokeStrokeWidth: Optional[float] = None
    # Size [range 0..512].
    size: Optional[float] = None
    # Tracking [range -100..100].
    tracking: Optional[float] = None
    # Line Spacing [range 0..1000].
    lineSpacing: Optional[float] = None
    # Composite On Original.
    compositeOnOriginal: Optional[bool] = None

@dataclass
class CreateBassTrebleOptions:
    """Request to create the `Bass & Treble` Audio effect."""
    # Bass [range -100..100].
    bass: Optional[float] = None
    # Treble [range -100..100].
    treble: Optional[float] = None

@dataclass
class CreateBeamOptions:
    """Request to create the `Beam` Generate effect."""
    # Starting Point.
    startPoint: Optional[Vector2] = None
    # Ending Point.
    endPoint: Optional[Vector2] = None
    # Length [range 0..100].
    length: Optional[float] = None
    # Time [range 0..100].
    time: Optional[float] = None
    # Starting Thickness [range 0..4000].
    startThickness: Optional[float] = None
    # Ending Thickness [range 0..4000].
    endThickness: Optional[float] = None
    # Softness [range 0..100].
    softness: Optional[float] = None
    # Inside Color.
    insideColor: Optional[Color4] = None
    # Outside Color.
    outsideColor: Optional[Color4] = None
    # 3D Perspective.
    perspective3d: Optional[bool] = None
    # Composite On Original.
    compositeOnOriginal: Optional[bool] = None

@dataclass
class CreateBevelAlphaOptions:
    """Request to create the `Bevel Alpha` Perspective effect."""
    # Edge Thickness [range 0..200].
    edgeThickness: Optional[float] = None
    # Light Angle.
    lightAngle: Optional[float] = None
    # Light Color.
    lightColor: Optional[Color4] = None
    # Light Intensity [range 0..1].
    lightIntensity: Optional[float] = None

@dataclass
class CreateBevelEdgesOptions:
    """Request to create the `Bevel Edges` Perspective effect."""
    # Edge Thickness [range 0..0.5].
    edgeThickness: Optional[float] = None
    # Light Angle.
    lightAngle: Optional[float] = None
    # Light Color.
    lightColor: Optional[Color4] = None
    # Light Intensity [range 0..1].
    lightIntensity: Optional[float] = None

@dataclass
class CreateBezierWarpOptions:
    """Request to create the `Bezier Warp` Distort effect."""
    # Top Left Vertex.
    topLeftVertex: Optional[Vector2] = None
    # Top Left Tangent.
    topLeftTangent: Optional[Vector2] = None
    # Top Right Tangent.
    topRightTangent: Optional[Vector2] = None
    # Right Top Vertex.
    rightTopVertex: Optional[Vector2] = None
    # Right Top Tangent.
    rightTopTangent: Optional[Vector2] = None
    # Right Bottom Tangent.
    rightBottomTangent: Optional[Vector2] = None
    # Bottom Right Vertex.
    bottomRightVertex: Optional[Vector2] = None
    # Bottom Right Tangent.
    bottomRightTangent: Optional[Vector2] = None
    # Bottom Left Tangent.
    bottomLeftTangent: Optional[Vector2] = None
    # Left Bottom Vertex.
    leftBottomVertex: Optional[Vector2] = None
    # Left Bottom Tangent.
    leftBottomTangent: Optional[Vector2] = None
    # Left Top Tangent.
    leftTopTangent: Optional[Vector2] = None
    # Quality [range 1..10].
    quality: Optional[float] = None

@dataclass
class CreateBilateralBlurOptions:
    """Request to create the `Bilateral Blur` Blur & Sharpen effect."""
    # Radius [range 0..200].
    radius: Optional[float] = None
    # Threshold [range 0..100].
    threshold: Optional[float] = None
    # Colorize.
    colorize: Optional[bool] = None

@dataclass
class CreateBlackWhiteOptions:
    """Request to create the `Black & White` Color Correction effect."""
    # Reds [range -200..300].
    reds: Optional[float] = None
    # Yellows [range -200..300].
    yellows: Optional[float] = None
    # Greens [range -200..300].
    greens: Optional[float] = None
    # Cyans [range -200..300].
    cyans: Optional[float] = None
    # Blues [range -200..300].
    blues: Optional[float] = None
    # Magentas [range -200..300].
    magentas: Optional[float] = None
    # Tint.
    tint: Optional[bool] = None
    # Tint Color.
    tintColor: Optional[Color4] = None

@dataclass
class CreateBlendOptions:
    """Request to create the `Blend` Channel effect."""
    # Blend With Layer.
    blendWithLayer: Optional[int] = None
    # Mode (0: Crossfade, 1: Color Only, 2: Tint Only, 3: Darken Only, 4: Lighten Only).
    mode: Optional[int] = None
    # Blend With Original [range 0..100].
    blendWithOriginal: Optional[float] = None
    # If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
    ifLayerSizesDiffer: Optional[int] = None

@dataclass
class CreateBlockDissolveOptions:
    """Request to create the `Block Dissolve` Transition effect."""
    # Transition Completion [range 0..100].
    completion: Optional[float] = None
    # Block Width [range 1..4000].
    blockWidth: Optional[float] = None
    # Block Height [range 1..4000].
    blockHeight: Optional[float] = None
    # Feather [range 0..400].
    feather: Optional[float] = None
    # Soft Edges (Best Quality).
    softEdges: Optional[bool] = None

@dataclass
class CreateBlockRevealOptions:
    """Request to create the `Block Reveal` Stylize effect."""
    # Completion [range 0..100].
    completion: Optional[float] = None
    # Scans [range 1..32].
    scans: Optional[float] = None
    # Scanlines.
    scanlines: Optional[bool] = None
    # Smoothing.
    smoothing: Optional[bool] = None
    # Start Cleared.
    startCleared: Optional[bool] = None
    # Bilinear.
    bilinear: Optional[bool] = None

@dataclass
class CreateBrightnessContrastOptions:
    """Request to create the `Brightness & Contrast` Color Correction effect."""
    # Brightness [range -150..150].
    brightness: Optional[float] = None
    # Contrast [range -100..100].
    contrast: Optional[float] = None
    # Use Legacy.
    useLegacy: Optional[bool] = None

@dataclass
class CreateBroadcastColorsOptions:
    """Request to create the `Broadcast Colors` Color Correction effect."""
    # Broadcast Locale (0: NTSC, 1: PAL).
    locale: Optional[int] = None
    # How To Make Color Safe (0: Reduce Luminance, 1: Reduce Saturation, 2: Key Out Unsafe, 3: Key Out Safe).
    howToMakeSafe: Optional[int] = None
    # Maximum Signal Amplitude (IRE) [range 90..120].
    maxSignal: Optional[float] = None

@dataclass
class CreateBrushStrokesOptions:
    """Request to create the `Brush Strokes` Stylize effect."""
    # Stroke Angle.
    strokeAngle: Optional[float] = None
    # Brush Size [range 0..5].
    brushSize: Optional[float] = None
    # Stroke Length [range 0..40].
    strokeLength: Optional[float] = None
    # Stroke Density [range 0..2].
    strokeDensity: Optional[float] = None
    # Stroke Randomness [range 0..2].
    strokeRandomness: Optional[float] = None
    # Paint Surface (0: Paint On Original Image, 1: Paint On Transparent, 2: Paint On White, 3: Paint On Black).
    paintSurface: Optional[int] = None
    # Blend With Original [range 0..100].
    blendWithOriginal: Optional[float] = None

@dataclass
class CreateBubblesOptions:
    """Request to create the `Bubbles` Simulation effect."""
    # Bubble Amount [range 0..10000].
    bubbleAmount: Optional[float] = None
    # Bubble Speed [range -10..10].
    bubbleSpeed: Optional[float] = None
    # Wobble Amplitude [range 0..500].
    wobbleAmplitude: Optional[float] = None
    # Wobble Frequency [range 0..50].
    wobbleFrequency: Optional[float] = None
    # Bubble Size [range 0..20].
    bubbleSize: Optional[float] = None
    # Reflection Type (0: Liquid, 1: Metal).
    reflectionType: Optional[int] = None
    # Shading Type (0: None, 1: Lighten, 2: Darken, 3: Fade Inwards, 4: Fade Outwards).
    shadingType: Optional[int] = None

@dataclass
class CreateBulgeOptions:
    """Request to create the `Bulge` Distort effect."""
    # Horizontal Radius [range 0..4000].
    hradius: Optional[float] = None
    # Vertical Radius [range 0..4000].
    vradius: Optional[float] = None
    # Bulge Center.
    center: Optional[Vector2] = None
    # Bulge Height [range -4..4].
    height: Optional[float] = None
    # Taper Radius [range 0..100].
    taperRadius: Optional[float] = None
    # Antialiasing (Best Qual Only) (0: Low, 1: High).
    antialiasing: Optional[int] = None
    # Pin All Edges.
    pinAllEdges: Optional[bool] = None

@dataclass
class CreateCalculationsOptions:
    """Request to create the `Calculations` Channel effect."""
    # Input Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
    inputChannel: Optional[int] = None
    # Invert Input.
    invertInput: Optional[bool] = None
    # Second Layer.
    secondLayer: Optional[int] = None
    # Second Layer Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
    secondLayerChannel: Optional[int] = None
    # Second Layer Opacity [range 0..100].
    secondLayerOpacity: Optional[float] = None
    # Invert Second Layer.
    invertSecondLayer: Optional[bool] = None
    # Stretch Second Layer to Fit.
    stretchSecondLayerToFit: Optional[bool] = None
    # Blending Mode (0: Normal, 1: Darken, 2: Multiply, 3: Color Burn, 4: Linear Burn, 5: Add, 6: Lighten, 7: Screen, 8: Color Dodge, 9: Linear Dodge, 10: Overlay, 11: Soft Light, 12: Hard Light, 13: Linear Light, 14: Vivid Light, 15: Pin Light, 16: Hard Mix, 17: Difference, 18: Exclusion, 19: Hue, 20: Saturation, 21: Luminosity).
    blendingMode: Optional[int] = None
    # Preserve Transparency.
    preserveTransparency: Optional[bool] = None

@dataclass
class CreateCameraLensBlurOptions:
    """Request to create the `Camera Lens Blur` Blur & Sharpen effect."""
    # Blur Radius [range 0..500].
    blurRadius: Optional[float] = None
    # Shape (0: Triangle, 1: Square, 2: Pentagon, 3: Hexagon, 4: Heptagon, 5: Octagon, 6: Nonagon, 7: Decagon, 8: Circle).
    irisPropertiesIrisShape: Optional[int] = None
    # Roundness [range 0..100].
    irisPropertiesIrisRoundness: Optional[float] = None
    # Aspect Ratio [range 0.01..100].
    irisPropertiesIrisAspectRatio: Optional[float] = None
    # Rotation.
    irisPropertiesIrisRotation: Optional[float] = None
    # Diffraction Fringe [range 0..500].
    irisPropertiesDiffractionFringe: Optional[float] = None
    # Layer.
    blurMapBlurMapLayer: Optional[int] = None
    # Channel (0: Luminance, 1: Alpha, 2: Color).
    blurMapChannel: Optional[int] = None
    # Placement (0: Center, 1: Stretch).
    blurMapPlacement: Optional[int] = None
    # Blur Focal Distance [range 0..255].
    blurMapBlurFocalDistance: Optional[float] = None
    # Invert Blur Map.
    blurMapInvertBlurMap: Optional[bool] = None
    # Gain [range 0..100].
    highlightSpecularBrightness: Optional[float] = None
    # Threshold [range 0..255].
    highlightSpecularThreshold: Optional[float] = None
    # Saturation [range 0..100].
    highlightHighlightSaturation: Optional[float] = None
    # Repeat Edge Pixels.
    repeatEdge: Optional[bool] = None
    # Use Linear Working Space.
    useLinear: Optional[bool] = None

@dataclass
class CreateCameraShakeDeblurOptions:
    """Request to create the `Camera-Shake Deblur` Blur & Sharpen effect."""
    # Blur Duration [range 1..10].
    blurDuration: Optional[float] = None
    # Deblur Method (0: High Quality (slower), 1: Standard).
    deblurMethod: Optional[int] = None
    # Strength [range 100..200].
    strength: Optional[float] = None
    # Shake Sensitivity [range 0..100].
    shakeSensitivity: Optional[float] = None
    # Search Range [range 0..64].
    searchRange: Optional[float] = None
    # Patch Size [range 8..256].
    patchSize: Optional[float] = None
    # Threshold [range 0..500].
    threshold: Optional[float] = None
    # Show Blurry Frames.
    showBlurryFrames: Optional[bool] = None

@dataclass
class CreateCardDanceOptions:
    """Request to create the `Card Dance` Simulation effect."""
    # Rows & Columns (0: Independent, 1: Columns Follows Rows).
    rowsColumns: Optional[int] = None
    # Rows [range 1..1000].
    rows: Optional[float] = None
    # Columns [range 1..1000].
    columns: Optional[float] = None
    # Back Layer.
    backLayer: Optional[int] = None
    # Gradient Layer 1.
    gradientLayer1: Optional[int] = None
    # Gradient Layer 2.
    gradientLayer2: Optional[int] = None
    # Rotation Order (0: XYZ, 1: XZY, 2: YXZ, 3: YZX, 4: ZXY, 5: ZYX).
    rotationOrder: Optional[int] = None
    # Transformation Order (0: Scale, Rotate, Position, 1: Scale, Position, Rotate, 2: Rotate, Position, Scale, 3: Rotate, Scale, Position, 4: Position, Scale, Rotate, 5: Position, Rotate, Scale).
    transformationOrder: Optional[int] = None
    # Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
    xPositionXPosSource: Optional[int] = None
    # Multiplier [range -100..100].
    xPositionXPosMultiplier: Optional[float] = None
    # Offset [range -100..100].
    xPositionXPosOffset: Optional[float] = None
    # Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
    yPositionYPosSource: Optional[int] = None
    # Multiplier [range -100..100].
    yPositionYPosMultiplier: Optional[float] = None
    # Offset [range -100..100].
    yPositionYPosOffset: Optional[float] = None
    # Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
    zPositionZPosSource: Optional[int] = None
    # Multiplier [range -100..100].
    zPositionZPosMultiplier: Optional[float] = None
    # Offset [range -100..100].
    zPositionZPosOffset: Optional[float] = None
    # Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
    xRotationXRotSource: Optional[int] = None
    # Multiplier [range -3600..3600].
    xRotationXRotMultiplier: Optional[float] = None
    # Offset [range -3600..3600].
    xRotationXRotOffset: Optional[float] = None
    # Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
    yRotationYRotSource: Optional[int] = None
    # Multiplier [range -3600..3600].
    yRotationYRotMultiplier: Optional[float] = None
    # Offset [range -3600..3600].
    yRotationYRotOffset: Optional[float] = None
    # Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
    zRotationZRotSource: Optional[int] = None
    # Multiplier [range -3600..3600].
    zRotationZRotMultiplier: Optional[float] = None
    # Offset [range -3600..3600].
    zRotationZRotOffset: Optional[float] = None
    # Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
    xScaleXScaleSource: Optional[int] = None
    # Multiplier [range -100..100].
    xScaleXScaleMultiplier: Optional[float] = None
    # Offset [range -100..100].
    xScaleXScaleOffset: Optional[float] = None
    # Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
    yScaleYScaleSource: Optional[int] = None
    # Multiplier [range -100..100].
    yScaleYScaleMultiplier: Optional[float] = None
    # Offset [range -100..100].
    yScaleYScaleOffset: Optional[float] = None
    # Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
    cameraSystem: Optional[int] = None
    # X Rotation.
    cameraPositionXRotation: Optional[float] = None
    # Y Rotation.
    cameraPositionYRotation: Optional[float] = None
    # Z Rotation.
    cameraPositionZRotation: Optional[float] = None
    # X, Y Position.
    cameraPositionXyPosition: Optional[Vector2] = None
    # Z Position [range 0.05..10].
    cameraPositionCameraZ: Optional[float] = None
    # Focal Length [range 1..500].
    cameraPositionFocalLength: Optional[float] = None
    # Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
    cameraPositionTransformOrder: Optional[int] = None
    # Upper Left Corner.
    cornerPinsUpperLeftCorner: Optional[Vector2] = None
    # Upper Right Corner.
    cornerPinsUpperRightCorner: Optional[Vector2] = None
    # Lower Left Corner.
    cornerPinsLowerLeftCorner: Optional[Vector2] = None
    # Lower Right Corner.
    cornerPinsLowerRightCorner: Optional[Vector2] = None
    # Auto Focal Length.
    cornerPinsAutoFocalLength: Optional[bool] = None
    # Focal Length [range 1..500].
    cornerPinsFocalLength: Optional[float] = None
    # Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
    lightingLightType: Optional[int] = None
    # Light Intensity [range 0..4].
    lightingLightIntensity: Optional[float] = None
    # Light Color.
    lightingLightColor: Optional[Color4] = None
    # Light Position.
    lightingLightPosition: Optional[Vector2] = None
    # Light Depth [range -10..10].
    lightingLightDepth: Optional[float] = None
    # Ambient Light [range 0..2].
    lightingAmbientLight: Optional[float] = None
    # Diffuse Reflection [range 0..2].
    materialDiffuse: Optional[float] = None
    # Specular Reflection [range 0..2].
    materialSpecular: Optional[float] = None
    # Highlight Sharpness [range 1..100].
    materialHighlightSharpness: Optional[float] = None

@dataclass
class CreateCardWipeOptions:
    """Request to create the `Card Wipe` Transition effect."""
    # Transition Completion [range 0..100].
    completion: Optional[float] = None
    # Transition Width [range 1..100].
    transitionWidth: Optional[float] = None
    # Back Layer.
    backLayer: Optional[int] = None
    # Rows & Columns (0: Independent, 1: Columns Follows Rows).
    rowsAndColumns: Optional[int] = None
    # Rows [range 1..1000].
    rows: Optional[float] = None
    # Columns [range 1..1000].
    columns: Optional[float] = None
    # Card Scale [range 0.01..10].
    cardScale: Optional[float] = None
    # Flip Axis (0: X, 1: Y, 2: Random).
    flipAxis: Optional[int] = None
    # Flip Direction (0: Positive, 1: Negative, 2: Random).
    flipDirection: Optional[int] = None
    # Flip Order (0: Left to Right, 1: Right to Left, 2: Top to Bottom, 3: Bottom to Top, 4: Top Left to Bottom Right, 5: Top Right to Bottom Left, 6: Bottom Left to Top Right, 7: Bottom Right to Top Left, 8: Gradient).
    flipOrder: Optional[int] = None
    # Gradient Layer.
    gradientLayer: Optional[int] = None
    # Timing Randomness [range 0..1].
    timingRandomness: Optional[float] = None
    # Random Seed [range 0..10000].
    randomSeed: Optional[float] = None
    # Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
    cameraSystem: Optional[int] = None
    # X Rotation.
    cameraPositionXRotation: Optional[float] = None
    # Y Rotation.
    cameraPositionYRotation: Optional[float] = None
    # Z Rotation.
    cameraPositionZRotation: Optional[float] = None
    # X, Y Position.
    cameraPositionXyPosition: Optional[Vector2] = None
    # Z Position [range 0.05..10].
    cameraPositionCameraZ: Optional[float] = None
    # Focal Length [range 1..500].
    cameraPositionFocalLength: Optional[float] = None
    # Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
    cameraPositionTransformOrder: Optional[int] = None
    # Upper Left Corner.
    cornerPinsUpperLeftCorner: Optional[Vector2] = None
    # Upper Right Corner.
    cornerPinsUpperRightCorner: Optional[Vector2] = None
    # Lower Left Corner.
    cornerPinsLowerLeftCorner: Optional[Vector2] = None
    # Lower Right Corner.
    cornerPinsLowerRightCorner: Optional[Vector2] = None
    # Auto Focal Length.
    cornerPinsAutoFocalLength: Optional[bool] = None
    # Focal Length [range 1..500].
    cornerPinsFocalLength: Optional[float] = None
    # Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
    lightingLightType: Optional[int] = None
    # Light Intensity [range 0..4].
    lightingLightIntensity: Optional[float] = None
    # Light Color.
    lightingLightColor: Optional[Color4] = None
    # Light Position.
    lightingLightPosition: Optional[Vector2] = None
    # Light Depth [range -10..10].
    lightingLightDepth: Optional[float] = None
    # Ambient Light [range 0..2].
    lightingAmbientLight: Optional[float] = None
    # Diffuse Reflection [range 0..2].
    materialDiffuse: Optional[float] = None
    # Specular Reflection [range 0..2].
    materialSpecular: Optional[float] = None
    # Highlight Sharpness [range 1..100].
    materialHighlightSharpness: Optional[float] = None
    # X Jitter Amount [range 0..100].
    positionJitterXJitterAmount: Optional[float] = None
    # Jitter Speed [range 0..100].
    positionJitterJitterSpeed: Optional[float] = None
    # Y Jitter Amount [range 0..100].
    positionJitterYJitterAmount: Optional[float] = None
    # Y Jitter Speed [range 0..100].
    positionJitterYJitterSpeed: Optional[float] = None
    # Z Jitter Amount [range 0..100].
    positionJitterZJitterAmount: Optional[float] = None
    # Z Jitter Speed [range 0..100].
    positionJitterZJitterSpeed: Optional[float] = None
    # X Rot Jitter Amount [range 0..360].
    rotationJitterXRotJitterAmount: Optional[float] = None
    # Rot Jitter Speed [range 0..100].
    rotationJitterRotJitterSpeed: Optional[float] = None
    # Y Rot Jitter Amount [range 0..360].
    rotationJitterYRotJitterAmount: Optional[float] = None
    # Y Rot Jitter Speed [range 0..100].
    rotationJitterYRotJitterSpeed: Optional[float] = None
    # Z Rot Jitter Amount [range 0..360].
    rotationJitterZRotJitterAmount: Optional[float] = None
    # Z Rot Jitter Speed [range 0..100].
    rotationJitterZRotJitterSpeed: Optional[float] = None

@dataclass
class CreateCartoonOptions:
    """Request to create the `Cartoon` Stylize effect."""
    # Render (0: Fill, 1: Edges, 2: Fill & Edges).
    render: Optional[int] = None
    # Detail Radius [range 0..50].
    detailRadius: Optional[float] = None
    # Detail Threshold [range 0..100].
    detailThreshold: Optional[float] = None
    # Shading Steps [range 1..64].
    fillShadingSteps: Optional[float] = None
    # Shading Smoothness [range 0..100].
    fillShadingSmoothness: Optional[float] = None
    # Threshold [range 0..5].
    edgeEdgeThreshold: Optional[float] = None
    # Width [range 0..10].
    edgeEdgeWidth: Optional[float] = None
    # Softness [range 0..100].
    edgeEdgeSoftness: Optional[float] = None
    # Opacity [range 0..100].
    edgeEdgeOpacity: Optional[float] = None
    # Edge Enhancement [range -100..100].
    advancedEdgeEnhancement: Optional[float] = None
    # Edge Black Level [range 0..100].
    advancedEdgeBlackLevel: Optional[float] = None
    # Edge Contrast [range 0..1].
    advancedEdgeContrast: Optional[float] = None

@dataclass
class CreateCausticsOptions:
    """Request to create the `Caustics` Simulation effect."""
    # Bottom.
    bottomBottom: Optional[int] = None
    # Scaling [range 0.01..10].
    bottomScaling: Optional[float] = None
    # Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
    bottomRepeatMode: Optional[int] = None
    # If Layer Size Differs (0: Center, 1: Stretch to Fit).
    bottomBottomSizeDiffers: Optional[int] = None
    # Blur [range 0..100].
    bottomBlur: Optional[float] = None
    # Water Surface.
    waterWaterSurface: Optional[int] = None
    # Wave Height [range -1..1].
    waterWaveHeight: Optional[float] = None
    # Smoothing [range 0..100].
    waterSmoothing: Optional[float] = None
    # Water Depth [range 0..1].
    waterWaterDepth: Optional[float] = None
    # Refractive Index [range 1..3].
    waterRefractiveIndex: Optional[float] = None
    # Surface Color.
    waterSurfaceColor: Optional[Color4] = None
    # Surface Opacity [range 0..1].
    waterSurfaceOpacity: Optional[float] = None
    # Caustics Strength [range 0..1].
    waterCausticsStrength: Optional[float] = None
    # Sky.
    skySky: Optional[int] = None
    # Scaling [range 0.01..10].
    skyScaling: Optional[float] = None
    # Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
    skyRepeatMode: Optional[int] = None
    # If Layer Size Differs (0: Center, 1: Stretch to Fit).
    skySkySizeDiffers: Optional[int] = None
    # Intensity [range 0..1].
    skyIntensity: Optional[float] = None
    # Convergence [range 0..1].
    skyConvergence: Optional[float] = None
    # Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
    lightingLightType: Optional[int] = None
    # Light Intensity [range 0..4].
    lightingLightIntensity: Optional[float] = None
    # Light Color.
    lightingLightColor: Optional[Color4] = None
    # Light Position.
    lightingLightPosition: Optional[Vector2] = None
    # Light Height [range 0..10].
    lightingLightHeight: Optional[float] = None
    # Ambient Light [range 0..2].
    lightingAmbientLight: Optional[float] = None
    # Diffuse Reflection [range 0..2].
    materialDiffuse: Optional[float] = None
    # Specular Reflection [range 0..2].
    materialSpecular: Optional[float] = None
    # Highlight Sharpness [range 1..100].
    materialHighlightSharpness: Optional[float] = None

@dataclass
class CreateCellPatternOptions:
    """Request to create the `Cell Pattern` Generate effect."""
    # Cell Pattern (0: Bubbles, 1: Crystals, 2: Plates, 3: Static Plates, 4: Crystallize, 5: Pillow, 6: Crystals HQ, 7: Plates HQ, 8: Static Plates HQ, 9: Crystallize HQ, 10: Mixed Crystals HQ, 11: Tubular).
    cellPattern: Optional[int] = None
    # Invert.
    invert: Optional[bool] = None
    # Contrast [range 0..10000].
    contrast: Optional[float] = None
    # Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back).
    overflow: Optional[int] = None
    # Disperse [range 0..1.5].
    disperse: Optional[float] = None
    # Size [range 2..4000].
    size: Optional[float] = None
    # Offset.
    offset: Optional[Vector2] = None
    # Enable Tiling.
    tilingOptionsEnableTiling: Optional[bool] = None
    # Cells Horizontal [range 1..1000].
    tilingOptionsCellsHorizontal: Optional[float] = None
    # Cells Vertical [range 1..1000].
    tilingOptionsCellsVertical: Optional[float] = None
    # Evolution.
    evolution: Optional[float] = None
    # Cycle Evolution.
    evolutionOptionsCycleEvolution: Optional[bool] = None
    # Cycle (in Revolutions) [range 1..1000].
    evolutionOptionsCycle: Optional[float] = None
    # Random Seed [range 0..100000].
    evolutionOptionsRandomSeed: Optional[float] = None

@dataclass
class CreateChangeColorOptions:
    """Request to create the `Change Color` Color Correction effect."""
    # View (0: Corrected Layer, 1: Color Correction Mask).
    view: Optional[int] = None
    # Hue Transform [range -1800..1800].
    hueTransform: Optional[float] = None
    # Lightness Transform [range -100..100].
    lightnessTransform: Optional[float] = None
    # Saturation Transform [range -100..100].
    saturationTransform: Optional[float] = None
    # Color To Change.
    colorToChange: Optional[Color4] = None
    # Matching Tolerance [range 0..100].
    matchingTolerance: Optional[float] = None
    # Matching Softness [range 0..100].
    matchingSoftness: Optional[float] = None
    # Match Colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
    matchColors: Optional[int] = None
    # Invert Color Correction Mask.
    invertColorCorrectionMask: Optional[bool] = None

@dataclass
class CreateChangeToColorOptions:
    """Request to create the `Change to Color` Color Correction effect."""
    # From.
    from_: Optional[Color4] = None
    # To.
    to: Optional[Color4] = None
    # Change (0: Hue, 1: Hue & Lightness, 2: Hue & Saturation, 3: Hue, Lightness & Saturation).
    change: Optional[int] = None
    # Change By (0: Setting To Color, 1: Transforming To Color).
    changeBy: Optional[int] = None
    # Hue [range 0..100].
    toleranceGroupHue: Optional[float] = None
    # Lightness [range 0..100].
    toleranceGroupLightness: Optional[float] = None
    # Saturation [range 0..100].
    toleranceGroupSaturation: Optional[float] = None
    # Softness [range 0..100].
    softness: Optional[float] = None
    # View Correction Matte.
    viewCorrectionMatte: Optional[bool] = None

@dataclass
class CreateChannelBlurOptions:
    """Request to create the `Channel Blur` Blur & Sharpen effect."""
    # Red Blurriness [range 0..3000].
    redBlurriness: Optional[float] = None
    # Green Blurriness [range 0..3000].
    greenBlurriness: Optional[float] = None
    # Blue Blurriness [range 0..3000].
    blueBlurriness: Optional[float] = None
    # Alpha Blurriness [range 0..3000].
    alphaBlurriness: Optional[float] = None
    # Repeat Edge Pixels.
    repeatEdge: Optional[bool] = None
    # Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
    dimensions: Optional[int] = None

@dataclass
class CreateChannelCombinerOptions:
    """Request to create the `Channel Combiner` Channel effect."""
    # Use 2nd Layer.
    useSecondLayer: Optional[bool] = None
    # Source Layer.
    sourceLayer: Optional[int] = None
    # From (0: RGB to HLS, 1: HLS to RGB, 2: RGB to YUV, 3: YUV to RGB, 4: Red, 5: Green, 6: Blue, 7: Alpha, 8: Lightness, 9: Hue, 10: Saturation, 11: Luminance, 12: Max RGB, 13: Min RGB).
    from_: Optional[int] = None
    # To (0: Red Only, 1: Green Only, 2: Blue Only, 3: Alpha Only, 4: Lightness Only, 5: Hue Only, 6: Saturation Only, 7: Grayscale, 8: Saturation Multiplied).
    to: Optional[int] = None
    # Invert.
    invert: Optional[bool] = None
    # Solid Alpha.
    solidAlpha: Optional[bool] = None

@dataclass
class CreateChannelMixerOptions:
    """Request to create the `Channel Mixer` Color Correction effect."""
    # Red-Red [range -200..200].
    rr: Optional[float] = None
    # Red-Green [range -200..200].
    rg: Optional[float] = None
    # Red-Blue [range -200..200].
    rb: Optional[float] = None
    # Red-Const [range -200..200].
    rc: Optional[float] = None
    # Green-Red [range -200..200].
    gr: Optional[float] = None
    # Green-Green [range -200..200].
    gg: Optional[float] = None
    # Green-Blue [range -200..200].
    gb: Optional[float] = None
    # Green-Const [range -200..200].
    gc: Optional[float] = None
    # Blue-Red [range -200..200].
    br: Optional[float] = None
    # Blue-Green [range -200..200].
    bg: Optional[float] = None
    # Blue-Blue [range -200..200].
    bb: Optional[float] = None
    # Blue-Const [range -200..200].
    bc: Optional[float] = None
    # Monochrome.
    monochrome: Optional[bool] = None

@dataclass
class CreateChannelOffsetOptions:
    """Request to create the `Channel Offset` Color Correction effect."""
    # Red Phase.
    redPhase: Optional[float] = None
    # Green Phase.
    greenPhase: Optional[float] = None
    # Blue Phase.
    bluePhase: Optional[float] = None
    # Overflow (0: Wrap, 1: Solarize, 2: Polarize).
    overflow: Optional[int] = None

@dataclass
class CreateChannelThresholdOptions:
    """Request to create the `Channel Threshold` Stylize effect."""
    # Threshold [range 0..255].
    threshold: Optional[float] = None
    # Channel (0: Luminance, 1: RGB, 2: Saturation, 3: Alpha).
    channel: Optional[int] = None
    # Invert.
    invert: Optional[bool] = None
    # Blend w. Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateCheckboxControlOptions:
    """Request to create the `Checkbox Control` Expression Controls effect."""
    # Checkbox.
    checkbox: Optional[bool] = None

@dataclass
class CreateCheckerboardOptions:
    """Request to create the `Checkerboard` Generate effect."""
    # Anchor.
    anchor: Optional[Vector2] = None
    # Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
    sizeFrom: Optional[int] = None
    # Corner.
    corner: Optional[Vector2] = None
    # Width [range 1..4000].
    width: Optional[float] = None
    # Height [range 1..4000].
    height: Optional[float] = None
    # Width [range 0..1000].
    featherFeatherWidth: Optional[float] = None
    # Height [range 0..1000].
    featherFeatherHeight: Optional[float] = None
    # Color.
    color: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
    blendingMode: Optional[int] = None

@dataclass
class CreateCineonConverterOptions:
    """Request to create the `Cineon Converter` Utility effect."""
    # Conversion Type (0: Linear to Log, 1: Log to Linear, 2: Log to Log).
    conversionType: Optional[int] = None
    # 10 Bit Black Point [range 0..1023].
    tenBitBlackPoint: Optional[float] = None
    # Internal Black Point [range -1..2].
    internalBlackPoint: Optional[float] = None
    # 10 Bit White Point [range 0..1023].
    tenBitWhitePoint: Optional[float] = None
    # Internal White Point [range -1..2].
    internalWhitePoint: Optional[float] = None
    # Gamma [range 0.05..5].
    gamma: Optional[float] = None
    # Highlight Rolloff [range 0..100].
    highlightRolloff: Optional[float] = None

@dataclass
class CreateCircleOptions:
    """Request to create the `Circle` Generate effect."""
    # Center.
    center: Optional[Vector2] = None
    # Radius [range 0..4000].
    radius: Optional[float] = None
    # Edge (0: None, 1: Edge Radius, 2: Thickness, 3: Thickness * Radius, 4: Thickness & Feather * Radius).
    edge: Optional[int] = None
    # Edge Radius [range 0..4000].
    edgeRadius: Optional[float] = None
    # Thickness [range 0..4000].
    thickness: Optional[float] = None
    # Feather Outer Edge [range 0..1000].
    featherFeather: Optional[float] = None
    # Feather Inner Edge [range 0..1000].
    featherFeatherInner: Optional[float] = None
    # Invert Circle.
    invert: Optional[bool] = None
    # Color.
    color: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
    blendingMode: Optional[int] = None

@dataclass
class CreateColorBalanceHLSOptions:
    """Request to create the `Color Balance (HLS)` Color Correction effect."""
    # Hue.
    hue: Optional[float] = None
    # Lightness [range -100..100].
    lightness: Optional[float] = None
    # Saturation [range -100..100].
    saturation: Optional[float] = None

@dataclass
class CreateColorBalanceOptions:
    """Request to create the `Color Balance` Color Correction effect."""
    # Shadow Red Balance [range -100..100].
    shadowRed: Optional[float] = None
    # Shadow Green Balance [range -100..100].
    shadowGreen: Optional[float] = None
    # Shadow Blue Balance [range -100..100].
    shadowBlue: Optional[float] = None
    # Midtone Red Balance [range -100..100].
    midRed: Optional[float] = None
    # Midtone Green Balance [range -100..100].
    midGreen: Optional[float] = None
    # Midtone Blue Balance [range -100..100].
    midBlue: Optional[float] = None
    # Highlight Red Balance [range -100..100].
    hiRed: Optional[float] = None
    # Highlight Green Balance [range -100..100].
    hiGreen: Optional[float] = None
    # Highlight Blue Balance [range -100..100].
    hiBlue: Optional[float] = None
    # Preserve Luminosity.
    preserveLuminosity: Optional[bool] = None

@dataclass
class CreateColorControlOptions:
    """Request to create the `Color Control` Expression Controls effect."""
    # Color.
    color: Optional[Color4] = None

@dataclass
class CreateColorDifferenceKeyOptions:
    """Request to create the `Color Difference Key` Keying effect."""
    # View (0: Source, 1: Uncorrected Matte Partial A, 2: Corrected Matte Partial A, 3: Uncorrected Matte Partial B, 4: Corrected Matte Partial B, 5: Uncorrected Matte, 6: Corrected Matte, 7: Final Output, 8: [A, B, Matte] Corrected, Final).
    view: Optional[int] = None
    # Key Color.
    keyColor: Optional[Color4] = None
    # Color Matching Accuracy (0: Faster, 1: More Accurate).
    colorMatchingAccuracy: Optional[int] = None
    # Partial A In Black [range 0..255].
    partialAInBlack: Optional[float] = None
    # Partial A In White [range 0..255].
    partialAInWhite: Optional[float] = None
    # Partial A Gamma [range 0.01..10].
    partialAGamma: Optional[float] = None
    # Partial A Out Black [range 0..255].
    partialAOutBlack: Optional[float] = None
    # Partial A Out White [range 0..255].
    partialAOutWhite: Optional[float] = None
    # Partial B In Black [range 0..255].
    partialBInBlack: Optional[float] = None
    # Partial B In White [range 0..255].
    partialBInWhite: Optional[float] = None
    # Partial B Gamma [range 0.01..10].
    partialBGamma: Optional[float] = None
    # Partial B Out Black [range 0..255].
    partialBOutBlack: Optional[float] = None
    # Partial B Out White [range 0..255].
    partialBOutWhite: Optional[float] = None
    # Matte In Black [range 0..255].
    blackLevel: Optional[float] = None
    # Matte In White [range 0..255].
    whiteLevel: Optional[float] = None
    # Matte Gamma [range 0.01..10].
    gamma: Optional[float] = None

@dataclass
class CreateColorEmbossOptions:
    """Request to create the `Color Emboss` Stylize effect."""
    # Direction.
    direction: Optional[float] = None
    # Relief [range 0..10].
    relief: Optional[float] = None
    # Contrast [range 0..500].
    contrast: Optional[float] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateColorGradingOptions:
    """Request to create the `Color Grading` Color Correction effect."""
    # High Dynamic Range.
    highDynamicRange: Optional[bool] = None
    # Input LUT (0: None, 1: Custom).
    basicCorrectionInputLut: Optional[int] = None
    # Input LUT File.
    basicCorrectionInputLutFile: Optional[str] = None
    # Temperature [range -300..300].
    basicCorrectionWhiteBalanceTemperature: Optional[float] = None
    # Tint [range -300..300].
    basicCorrectionWhiteBalanceTint: Optional[float] = None
    # Exposure [range -7..7].
    basicCorrectionToneExposure: Optional[float] = None
    # Contrast [range -150..150].
    basicCorrectionToneContrast: Optional[float] = None
    # Highlights [range -150..150].
    basicCorrectionToneHighlights: Optional[float] = None
    # Shadows [range -150..150].
    basicCorrectionToneShadows: Optional[float] = None
    # Whites [range -150..150].
    basicCorrectionToneWhites: Optional[float] = None
    # Blacks [range -150..150].
    basicCorrectionToneBlacks: Optional[float] = None
    # HDR White [range 100..10000].
    basicCorrectionToneHdrWhite: Optional[float] = None
    # HDR Specular [range -150..150].
    basicCorrectionToneHdrSpecular: Optional[float] = None
    # Saturation [range 0..300].
    basicCorrectionSaturation: Optional[float] = None
    # Look (0: None, 1: Custom, 2: EC Warm Film, 3: EC Cool Night, 4: EC Bleach Bypass, 5: EC Teal & Orange, 6: EC Faded Matte, 7: EC Monochrome).
    creativeLook: Optional[int] = None
    # Look File.
    creativeLookFile: Optional[str] = None
    # Intensity [range 0..200].
    creativeLookIntensity: Optional[float] = None
    # Faded Film [range 0..150].
    creativeAdjustmentsFadedFilm: Optional[float] = None
    # Sharpen [range -100..100].
    creativeAdjustmentsSharpen: Optional[float] = None
    # Vibrance [range -100..100].
    creativeAdjustmentsVibrance: Optional[float] = None
    # Saturation [range 0..300].
    creativeAdjustmentsCreativeSaturation: Optional[float] = None
    # Shadow Tint.
    creativeAdjustmentsShadowTint: Optional[Color4] = None
    # Highlight Tint.
    creativeAdjustmentsHighlightTint: Optional[Color4] = None
    # Tint Balance [range -150..150].
    creativeAdjustmentsTintBalance: Optional[float] = None
    # RGB Curve Shadows [range -100..100].
    curvesCurveMasterShadows: Optional[float] = None
    # RGB Curve Midtones [range -100..100].
    curvesCurveMasterMidtones: Optional[float] = None
    # RGB Curve Highlights [range -100..100].
    curvesCurveMasterHighlights: Optional[float] = None
    # Red Curve Shadows [range -100..100].
    curvesCurveRedShadows: Optional[float] = None
    # Red Curve Midtones [range -100..100].
    curvesCurveRedMidtones: Optional[float] = None
    # Red Curve Highlights [range -100..100].
    curvesCurveRedHighlights: Optional[float] = None
    # Green Curve Shadows [range -100..100].
    curvesCurveGreenShadows: Optional[float] = None
    # Green Curve Midtones [range -100..100].
    curvesCurveGreenMidtones: Optional[float] = None
    # Green Curve Highlights [range -100..100].
    curvesCurveGreenHighlights: Optional[float] = None
    # Blue Curve Shadows [range -100..100].
    curvesCurveBlueShadows: Optional[float] = None
    # Blue Curve Midtones [range -100..100].
    curvesCurveBlueMidtones: Optional[float] = None
    # Blue Curve Highlights [range -100..100].
    curvesCurveBlueHighlights: Optional[float] = None
    # Shadows.
    colorWheelsShadowsWheel: Optional[Color4] = None
    # Midtones.
    colorWheelsMidtonesWheel: Optional[Color4] = None
    # Highlights.
    colorWheelsHighlightsWheel: Optional[Color4] = None
    # H.
    hslSecondaryKeyHueEnabled: Optional[bool] = None
    # Hue Center.
    hslSecondaryKeyHueCenter: Optional[float] = None
    # Hue Range [range 0..180].
    hslSecondaryKeyHueRange: Optional[float] = None
    # Hue Softness [range 0..180].
    hslSecondaryKeyHueSoftness: Optional[float] = None
    # S.
    hslSecondaryKeySaturationEnabled: Optional[bool] = None
    # Saturation Low [range 0..100].
    hslSecondaryKeySaturationLow: Optional[float] = None
    # Saturation High [range 0..100].
    hslSecondaryKeySaturationHigh: Optional[float] = None
    # Saturation Softness [range 0..100].
    hslSecondaryKeySaturationSoftness: Optional[float] = None
    # L.
    hslSecondaryKeyLightnessEnabled: Optional[bool] = None
    # Lightness Low [range 0..100].
    hslSecondaryKeyLightnessLow: Optional[float] = None
    # Lightness High [range 0..100].
    hslSecondaryKeyLightnessHigh: Optional[float] = None
    # Lightness Softness [range 0..100].
    hslSecondaryKeyLightnessSoftness: Optional[float] = None
    # Show Mask.
    hslSecondaryKeyShowMask: Optional[bool] = None
    # Mask Style (0: Color/Gray, 1: Color/Black, 2: White/Black).
    hslSecondaryKeyMaskStyle: Optional[int] = None
    # Invert Mask.
    hslSecondaryKeyInvertMask: Optional[bool] = None
    # Denoise [range 0..100].
    hslSecondaryRefineDenoise: Optional[float] = None
    # Blur [range 0..1000].
    hslSecondaryRefineBlur: Optional[float] = None
    # Correction.
    hslSecondaryCorrectionCorrectionWheel: Optional[Color4] = None
    # Temperature [range -300..300].
    hslSecondaryCorrectionTemperature: Optional[float] = None
    # Tint [range -300..300].
    hslSecondaryCorrectionTint: Optional[float] = None
    # Contrast [range -150..150].
    hslSecondaryCorrectionContrast: Optional[float] = None
    # Sharpen [range -100..100].
    hslSecondaryCorrectionSharpen: Optional[float] = None
    # Saturation [range 0..300].
    hslSecondaryCorrectionSaturation: Optional[float] = None
    # Amount [range -5..5].
    vignetteVignetteAmount: Optional[float] = None
    # Midpoint [range 0..100].
    vignetteVignetteMidpoint: Optional[float] = None
    # Roundness [range -100..100].
    vignetteVignetteRoundness: Optional[float] = None
    # Feather [range 0..100].
    vignetteVignetteFeather: Optional[float] = None

@dataclass
class CreateColorKeyOptions:
    """Request to create the `Color Key` Obsolete effect."""
    # Key Color.
    keyColor: Optional[Color4] = None
    # Color Tolerance [range 0..255].
    colorTolerance: Optional[float] = None
    # Edge Thin [range -5..5].
    edgeThin: Optional[float] = None
    # Edge Feather [range 0..100].
    edgeFeather: Optional[float] = None

@dataclass
class CreateColorLinkOptions:
    """Request to create the `Color Link` Color Correction effect."""
    # Source Layer.
    sourceLayer: Optional[int] = None
    # Sample (0: Average, 1: Median, 2: Brightest, 3: Darkest, 4: Max RGB, 5: Min RGB, 6: Average Alpha, 7: Median Alpha, 8: Max Alpha, 9: Min Alpha).
    sampleSource: Optional[int] = None
    # Clip [range 0..100].
    clip: Optional[float] = None
    # Stencil Original Alpha.
    stencilOriginalAlpha: Optional[bool] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Hue, 11: Color, 12: Luminosity).
    blendingMode: Optional[int] = None

@dataclass
class CreateColorNeutralizerOptions:
    """Request to create the `Color Neutralizer` Color Correction effect."""
    # Shadows Unbalance.
    shadowsUnbalance: Optional[Color4] = None
    # Shadows Balance.
    shadowsBalance: Optional[Color4] = None
    # Midtones Unbalance.
    midtonesUnbalance: Optional[Color4] = None
    # Midtones Balance.
    midtonesBalance: Optional[Color4] = None
    # Highlights Unbalance.
    highlightsUnbalance: Optional[Color4] = None
    # Highlights Balance.
    highlightsBalance: Optional[Color4] = None
    # Pinning [range 0..100].
    pinning: Optional[float] = None
    # Blend w. Original [range 0..100].
    blendWOriginal: Optional[float] = None
    # Darks [range -100..100].
    darks: Optional[float] = None
    # Brights [range -100..100].
    brights: Optional[float] = None
    # Contrast [range -100..100].
    contrast: Optional[float] = None
    # View (0: Final Output, 1: Correction).
    view: Optional[int] = None

@dataclass
class CreateColorProfileConverterOptions:
    """Request to create the `Color Profile Converter` Utility effect."""
    # Input Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
    inputProfile: Optional[int] = None
    # Linearize Input Profile.
    linearizeInputProfile: Optional[bool] = None
    # Output Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
    outputProfile: Optional[int] = None
    # Linearize Output Profile.
    linearizeOutputProfile: Optional[bool] = None
    # Intent (0: Perceptual, 1: Relative Colorimetric, 2: Saturation, 3: Absolute Colorimetric).
    intent: Optional[int] = None
    # Use Black Point Compensation.
    useBlackPointCompensation: Optional[bool] = None
    # Scene-ref. Profile Compensation (0: On, 1: Off, 2: Use Project Setting).
    sceneRefCompensation: Optional[int] = None

@dataclass
class CreateColorRangeOptions:
    """Request to create the `Color Range` Keying effect."""
    # Fuzziness [range 0..255].
    fuzziness: Optional[float] = None
    # Color Space (0: Lab, 1: YUV, 2: RGB).
    colorSpace: Optional[int] = None
    # Min (L, Y, R) [range 0..255].
    minL: Optional[float] = None
    # Max (L, Y, R) [range 0..255].
    maxL: Optional[float] = None
    # Min (a, U, G) [range 0..255].
    minA: Optional[float] = None
    # Max (a, U, G) [range 0..255].
    maxA: Optional[float] = None
    # Min (b, V, B) [range 0..255].
    minB: Optional[float] = None
    # Max (b, V, B) [range 0..255].
    maxB: Optional[float] = None

@dataclass
class CreateColorStabilizerOptions:
    """Request to create the `Color Stabilizer` Color Correction effect."""
    # Reference Frame (s) [range -100000..100000].
    referenceFrame: Optional[float] = None
    # Stabilize (0: Brightness, 1: Levels, 2: Curves).
    stabilize: Optional[int] = None
    # Black Point.
    blackPoint: Optional[Vector2] = None
    # Mid Point.
    midPoint: Optional[Vector2] = None
    # White Point.
    whitePoint: Optional[Vector2] = None
    # Sample Size [range 1..100].
    sampleSize: Optional[float] = None

@dataclass
class CreateColoramaOptions:
    """Request to create the `Colorama` Color Correction effect."""
    # Get Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
    inputPhaseMode: Optional[int] = None
    # Add Phase.
    inputPhaseAddPhase: Optional[int] = None
    # Add Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
    inputPhaseAddPhaseFrom: Optional[int] = None
    # Add Mode (0: Wrap, 1: Clamp, 2: Average, 3: Screen).
    inputPhaseAddMode: Optional[int] = None
    # Phase Shift.
    inputPhasePhaseShift: Optional[float] = None
    # Use Preset Palette (0: Hue Cycle, 1: Ramp Grayscale, 2: Fire, 3: Ice, 4: Ramp Red, 5: Ramp Green, 6: Ramp Blue, 7: Pastel Cycle, 8: Custom).
    outputCycleUsePresetPalette: Optional[int] = None
    # Output Cycle.
    outputCyclePalette: Optional[str] = None
    # Cycle Repetitions [range 0..100].
    outputCycleCycles: Optional[float] = None
    # Interpolate Palette.
    outputCycleInterpolatePalette: Optional[bool] = None
    # Modify (0: All, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Red & Green, 9: Green & Blue, 10: Blue & Red, 11: None).
    modifyModify: Optional[int] = None
    # Modify Alpha.
    modifyModifyAlpha: Optional[bool] = None
    # Change Empty Pixels.
    modifyChangeEmptyPixels: Optional[bool] = None
    # Matching Color.
    pixelSelectionMatchingColor: Optional[Color4] = None
    # Matching Tolerance [range 0..100].
    pixelSelectionMatchingTolerance: Optional[float] = None
    # Matching Softness [range 0..100].
    pixelSelectionMatchingSoftness: Optional[float] = None
    # Matching Mode (0: Off, 1: RGB, 2: Hue, 3: Chroma).
    pixelSelectionMatchingMode: Optional[int] = None
    # Mask Layer.
    maskingMaskLayer: Optional[int] = None
    # Masking Mode (0: Off, 1: Luminance, 2: Inverted Luminance, 3: Alpha, 4: Inverted Alpha).
    maskingMaskingMode: Optional[int] = None
    # Composite Over Layer.
    maskingCompositeOverLayer: Optional[bool] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateCompoundArithmeticOptions:
    """Request to create the `Compound Arithmetic` Channel effect."""
    # Second Source Layer.
    secondSource: Optional[int] = None
    # Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: And, 6: Or, 7: Xor, 8: Lighten, 9: Darken, 10: Minimum, 11: Maximum, 12: Screen, 13: Overlay, 14: Hard Light).
    operator: Optional[int] = None
    # Operate On Channels (0: RGB, 1: ARGB, 2: Alpha).
    operateOnChannels: Optional[int] = None
    # Overflow Behavior (0: Clip, 1: Wrap, 2: Scale).
    overflowBehavior: Optional[int] = None
    # Stretch Second Source to Fit.
    stretchSecondSourceToFit: Optional[bool] = None
    # Blend With Original [range 0..100].
    blendWithOriginal: Optional[float] = None

@dataclass
class CreateCompoundBlurOptions:
    """Request to create the `Compound Blur` Blur & Sharpen effect."""
    # Blur Layer.
    blurLayer: Optional[int] = None
    # Maximum Blur [range 0..1000].
    maximumBlur: Optional[float] = None
    # Stretch Map to Fit.
    stretchMapToFit: Optional[bool] = None
    # Invert Blur.
    invertBlur: Optional[bool] = None

@dataclass
class CreateCompressorOptions:
    """Request to create the `Compressor` Audio effect."""
    # Threshold (dB) [range -60..0].
    threshold: Optional[float] = None
    # Ratio (x:1) [range 0.4..30].
    ratio: Optional[float] = None
    # Knee (dB) [range 0..30].
    knee: Optional[float] = None
    # Attack (ms) [range 0..400].
    attack: Optional[float] = None
    # Release (ms) [range 1..4000].
    release: Optional[float] = None
    # Auto Release.
    autoRelease: Optional[bool] = None
    # Makeup Gain (dB) [range -30..30].
    makeupGain: Optional[float] = None
    # Output Limit (dB) [range -30..0].
    outputLimit: Optional[float] = None

@dataclass
class CreateConvolutionKernelOptions:
    """Request to create the `Convolution Kernel` Color Correction effect."""
    # Top Left [range -100..100].
    k1: Optional[float] = None
    # Top [range -100..100].
    k2: Optional[float] = None
    # Top Right [range -100..100].
    k3: Optional[float] = None
    # Left [range -100..100].
    k4: Optional[float] = None
    # Center [range -100..100].
    k5: Optional[float] = None
    # Right [range -100..100].
    k6: Optional[float] = None
    # Bottom Left [range -100..100].
    k7: Optional[float] = None
    # Bottom [range -100..100].
    k8: Optional[float] = None
    # Bottom Right [range -100..100].
    k9: Optional[float] = None
    # Scale [range -100..100].
    scale: Optional[float] = None
    # Offset [range -1..1].
    offset: Optional[float] = None
    # Absolute Value.
    absolute: Optional[bool] = None
    # Blend w. Original [range 0..100].
    blendWithOriginal: Optional[float] = None

@dataclass
class CreateCornerPinOptions:
    """Request to create the `Corner Pin` Distort effect."""
    # Upper Left.
    ul: Optional[Vector2] = None
    # Upper Right.
    ur: Optional[Vector2] = None
    # Lower Left.
    ll: Optional[Vector2] = None
    # Lower Right.
    lr: Optional[Vector2] = None

@dataclass
class CreateCrossBlurOptions:
    """Request to create the `Cross Blur` Blur & Sharpen effect."""
    # Radius X [range 0..500].
    radiusX: Optional[float] = None
    # Radius Y [range 0..500].
    radiusY: Optional[float] = None
    # Transfer Mode (0: Blend, 1: Add, 2: Screen, 3: Lighten).
    transferMode: Optional[int] = None
    # Repeat Edge Pixels.
    repeatEdge: Optional[bool] = None

@dataclass
class CreateCryptomatteOptions:
    """Request to create the `Cryptomatte` 3D Channel effect."""
    # Layer (0: CryptoObject, 1: CryptoMaterial, 2: CryptoAsset).
    layer: Optional[int] = None
    # Selection.
    selection: Optional[str] = None
    # Display (0: Colors, 1: Matte, 2: Preview).
    display: Optional[int] = None
    # Matte Only.
    matteOnly: Optional[bool] = None
    # Layer Name.
    layerName: Optional[str] = None

@dataclass
class CreateCurlNoiseOptions:
    """Request to create the `Curl Noise` Noise & Grain effect."""
    # View (0: Final Output, 1: Flow Field).
    view: Optional[int] = None
    # Displacement Amount [range -1000..1000].
    displacementAmount: Optional[float] = None
    # Scale [range 1..10000].
    scale: Optional[float] = None
    # Rotation.
    rotation: Optional[float] = None
    # Offset Turbulence.
    offset: Optional[Vector2] = None
    # Complexity [range 1..20].
    complexity: Optional[float] = None
    # Evolution.
    evolution: Optional[float] = None
    # Flow Steps [range 1..16].
    steps: Optional[float] = None
    # Edge Behavior (0: Clamp, 1: Wrap).
    edgeBehavior: Optional[int] = None
    # Random Seed [range 0..100000].
    randomSeed: Optional[float] = None

@dataclass
class CreateCylinderWrapOptions:
    """Request to create the `Cylinder Wrap` Perspective effect."""
    # Radius [range 0..30000].
    radius: Optional[float] = None
    # Position.
    position: Optional[Vector2] = None
    # Position Z [range -10000..10000].
    positionZ: Optional[float] = None
    # Rotation.
    rotation: Optional[float] = None
    # Rotation X.
    rotationX: Optional[float] = None
    # Rotation Y.
    rotationY: Optional[float] = None
    # Rotation Z.
    rotationZ: Optional[float] = None
    # Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).
    rotationOrder: Optional[int] = None
    # Render (0: Full, 1: Outside, 2: Inside).
    render: Optional[int] = None
    # Light Intensity [range 0..400].
    lightIntensity: Optional[float] = None
    # Light Color.
    lightColor: Optional[Color4] = None
    # Light Height [range -90..90].
    lightHeight: Optional[float] = None
    # Light Direction.
    lightDirection: Optional[float] = None
    # Ambient [range 0..200].
    ambient: Optional[float] = None
    # Diffuse [range 0..200].
    diffuse: Optional[float] = None
    # Specular [range 0..200].
    specular: Optional[float] = None
    # Roughness [range 0.001..0.5].
    roughness: Optional[float] = None
    # Metal [range 0..100].
    metal: Optional[float] = None

@dataclass
class CreateDelayOptions:
    """Request to create the `Delay` Audio effect."""
    # Delay Time (milliseconds) [range 1..10000].
    delayTime: Optional[float] = None
    # Delay Amount [range 0..100].
    delayAmount: Optional[float] = None
    # Feedback [range 0..100].
    feedback: Optional[float] = None
    # Dry Out [range 0..100].
    dryOut: Optional[float] = None
    # Wet Out [range 0..100].
    wetOut: Optional[float] = None

@dataclass
class CreateDepthMatteOptions:
    """Request to create the `Depth Matte` 3D Channel effect."""
    # Depth [range -1000000..1000000].
    depth: Optional[float] = None
    # Feather [range 0..1000000].
    feather: Optional[float] = None
    # Invert.
    invert: Optional[bool] = None

@dataclass
class CreateDepthOfFieldOptions:
    """Request to create the `Depth of Field` 3D Channel effect."""
    # Focal Plane [range -1000000..1000000].
    focalPlane: Optional[float] = None
    # Maximum Radius [range 0..500].
    maximumRadius: Optional[float] = None
    # Focal Plane Thickness [range 0..1000000].
    focalPlaneThickness: Optional[float] = None
    # Focal Bias [range 0..100].
    focalBias: Optional[float] = None

@dataclass
class CreateDetailPreservingUpscaleOptions:
    """Request to create the `Detail-preserving Upscale` Distort effect."""
    # Scale [range 100..1000].
    scale: Optional[float] = None
    # Reduce Noise [range 0..100].
    reduceNoise: Optional[float] = None
    # Detail [range 0..100].
    detail: Optional[float] = None
    # Alpha (0: Bilinear, 1: Bicubic).
    alpha: Optional[int] = None

@dataclass
class CreateDifferenceMatteOptions:
    """Request to create the `Difference Matte` Keying effect."""
    # View (0: Final Output, 1: Source Only, 2: Matte Only).
    view: Optional[int] = None
    # Difference Layer.
    differenceLayer: Optional[int] = None
    # If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
    ifLayerSizesDiffer: Optional[int] = None
    # Matching Tolerance [range 0..100].
    matchingTolerance: Optional[float] = None
    # Matching Softness [range 0..100].
    matchingSoftness: Optional[float] = None
    # Blur Before Difference [range 0..1000].
    blurBeforeDifference: Optional[float] = None

@dataclass
class CreateDirectionalBlurOptions:
    """Request to create the `Directional Blur` Blur & Sharpen effect."""
    # Direction.
    direction: Optional[float] = None
    # Blur Length [range 0..1000].
    length: Optional[float] = None

@dataclass
class CreateDirectionalSmearOptions:
    """Request to create the `Directional Smear` Distort effect."""
    # From.
    from_: Optional[Vector2] = None
    # To.
    to: Optional[Vector2] = None
    # Reach [range -100..100].
    reach: Optional[float] = None
    # Radius [range 0..4000].
    radius: Optional[float] = None
    # Tip Type (0: Rounded, 1: Flat).
    tipType: Optional[int] = None

@dataclass
class CreateDisplacementMapOptions:
    """Request to create the `Displacement Map` Distort effect."""
    # Displacement Map Layer.
    displacementMapLayer: Optional[int] = None
    # Use For Horizontal Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
    useForHorizontal: Optional[int] = None
    # Max Horizontal Displacement [range -32000..32000].
    maxHorizontal: Optional[float] = None
    # Use For Vertical Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
    useForVertical: Optional[int] = None
    # Max Vertical Displacement [range -32000..32000].
    maxVertical: Optional[float] = None
    # Displacement Map Behavior (0: Center Map, 1: Stretch Map to Fit, 2: Tile Map).
    displacementMapBehavior: Optional[int] = None
    # Wrap Pixels Around.
    wrapPixelsAround: Optional[bool] = None
    # Expand Output.
    expandOutput: Optional[bool] = None

@dataclass
class CreateDistortionOptions:
    """Request to create the `Distortion` Audio effect."""
    # Type (0: Soft Clip, 1: Hard Clip, 2: Saturation 1, 3: Saturation 2, 4: Tube, 5: Fuzz).
    distortionType: Optional[int] = None
    # Drive [range 0..100].
    drive: Optional[float] = None
    # Gain [range 0..300].
    gain: Optional[float] = None
    # Mix [range 0..100].
    mix: Optional[float] = None
    # Volume [range 0..100].
    volume: Optional[float] = None
    # Resolution (bit) [range 1..24].
    bitDepth: Optional[float] = None
    # Downsample (x) [range 1..64].
    downsample: Optional[float] = None

@dataclass
class CreateDropShadowOptions:
    """Request to create the `Drop Shadow` Perspective effect."""
    # Shadow Color.
    color: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Direction.
    direction: Optional[float] = None
    # Distance [range 0..32000].
    distance: Optional[float] = None
    # Softness [range 0..30000].
    softness: Optional[float] = None
    # Shadow Only.
    shadowOnly: Optional[bool] = None

@dataclass
class CreateDropdownMenuControlOptions:
    """Request to create the `Dropdown Menu Control` Expression Controls effect."""
    # Menu (0: Item 1, 1: Item 2, 2: Item 3).
    menu: Optional[int] = None

@dataclass
class CreateDualLensWarpOptions:
    """Request to create the `Dual Lens Warp` Distort effect."""
    # Finer Controls.
    finerControls: Optional[bool] = None
    # Knot 1.
    knot1: Optional[Vector2] = None
    # Amount 1 [range -400..100].
    amount1: Optional[float] = None
    # Knot 2.
    knot2: Optional[Vector2] = None
    # Amount 2 [range -400..100].
    amount2: Optional[float] = None
    # Tile Edges.
    tileEdges: Optional[bool] = None
    # Antialiasing (0: Low, 1: Medium, 2: High).
    antialiasing: Optional[int] = None
    # Falloff [range 0.01..10].
    falloff: Optional[float] = None

@dataclass
class CreateDualSplitWarpOptions:
    """Request to create the `Dual Split Warp` Distort effect."""
    # Point A.
    pointA: Optional[Vector2] = None
    # Point B.
    pointB: Optional[Vector2] = None
    # Split 1 [range 0..1000].
    split1: Optional[float] = None
    # Split 2 [range 0..1000].
    split2: Optional[float] = None

@dataclass
class CreateDustScratchesOptions:
    """Request to create the `Dust & Scratches` Noise & Grain effect."""
    # Radius [range 0..255].
    radius: Optional[float] = None
    # Threshold [range 0..255].
    threshold: Optional[float] = None
    # Operate On Alpha Channel.
    operateOnAlpha: Optional[bool] = None

@dataclass
class CreateEXtractoROptions:
    """Request to create the `EXtractoR` 3D Channel effect."""
    # Red.
    red: Optional[str] = None
    # Green.
    green: Optional[str] = None
    # Blue.
    blue: Optional[str] = None
    # Alpha.
    alpha: Optional[str] = None
    # Black Point [range -1000000..1000000].
    blackPoint: Optional[float] = None
    # White Point [range -1000000..1000000].
    whitePoint: Optional[float] = None
    # UnMult.
    unMult: Optional[bool] = None
    # Clip.
    clip: Optional[bool] = None

@dataclass
class CreateEchoOptions:
    """Request to create the `Echo` Time effect."""
    # Echo Time (seconds) [range -30..30].
    echoTime: Optional[float] = None
    # Number Of Echoes [range 0..255].
    numberOfEchoes: Optional[float] = None
    # Starting Intensity [range 0..1].
    startingIntensity: Optional[float] = None
    # Decay [range 0..1].
    decay: Optional[float] = None
    # Echo Operator (0: Add, 1: Maximum, 2: Minimum, 3: Screen, 4: Composite In Back, 5: Composite In Front, 6: Blend).
    echoOperator: Optional[int] = None

@dataclass
class CreateEdgeTileRepeatOptions:
    """Request to create the `Edge Tile Repeat` Stylize effect."""
    # Expand Right [range 0..4000].
    expandRight: Optional[float] = None
    # Expand Left [range 0..4000].
    expandLeft: Optional[float] = None
    # Expand Down [range 0..4000].
    expandDown: Optional[float] = None
    # Expand Up [range 0..4000].
    expandUp: Optional[float] = None
    # Tiling (0: Repeat, 1: Unfold, 2: Checker Flip H, 3: Checker Flip V, 4: Checker Flip).
    tiling: Optional[int] = None
    # Blend Borders [range 0..100].
    blendBorders: Optional[float] = None

@dataclass
class CreateEllipseOptions:
    """Request to create the `Ellipse` Generate effect."""
    # Center.
    center: Optional[Vector2] = None
    # Width [range 0..30000].
    width: Optional[float] = None
    # Height [range 0..30000].
    height: Optional[float] = None
    # Thickness [range 0..3000].
    thickness: Optional[float] = None
    # Softness [range 0..100].
    softness: Optional[float] = None
    # Inside Color.
    insideColor: Optional[Color4] = None
    # Outside Color.
    outsideColor: Optional[Color4] = None
    # Composite On Original.
    compositeOnOriginal: Optional[bool] = None

@dataclass
class CreateEmbossOptions:
    """Request to create the `Emboss` Stylize effect."""
    # Direction.
    direction: Optional[float] = None
    # Relief [range 0..10].
    relief: Optional[float] = None
    # Contrast [range 0..500].
    contrast: Optional[float] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateEnvironmentMapOptions:
    """Request to create the `Environment Map` Perspective effect."""
    # Environment.
    environment: Optional[int] = None
    # Mapping (0: Spherical, 1: Probe, 2: Vertical Cross).
    mapping: Optional[int] = None
    # Horizontal Pan.
    horizontalPan: Optional[float] = None
    # Filter Environment.
    filterEnvironment: Optional[bool] = None
    # Height [range 0..100].
    height: Optional[float] = None

@dataclass
class CreateEqualizeOptions:
    """Request to create the `Equalize` Color Correction effect."""
    # Equalize (0: RGB, 1: Brightness, 2: Photoshop Style).
    style: Optional[int] = None
    # Amount to Equalize [range 0..100].
    amount: Optional[float] = None

@dataclass
class CreateExposureOptions:
    """Request to create the `Exposure` Color Correction effect."""
    # Channels (0: Master, 1: Individual Channels).
    channels: Optional[int] = None
    # Exposure [range -100..100].
    masterExposure: Optional[float] = None
    # Offset [range -2..2].
    masterOffset: Optional[float] = None
    # Gamma Correction [range 0.1..10].
    masterGamma: Optional[float] = None
    # Exposure [range -100..100].
    redRedExposure: Optional[float] = None
    # Offset [range -2..2].
    redRedOffset: Optional[float] = None
    # Gamma Correction [range 0.1..10].
    redRedGamma: Optional[float] = None
    # Exposure [range -100..100].
    greenGreenExposure: Optional[float] = None
    # Offset [range -2..2].
    greenGreenOffset: Optional[float] = None
    # Gamma Correction [range 0.1..10].
    greenGreenGamma: Optional[float] = None
    # Exposure [range -100..100].
    blueBlueExposure: Optional[float] = None
    # Offset [range -2..2].
    blueBlueOffset: Optional[float] = None
    # Gamma Correction [range 0.1..10].
    blueBlueGamma: Optional[float] = None
    # Bypass Linear Light Conversion.
    bypassLinearLight: Optional[bool] = None

@dataclass
class CreateExtractOptions:
    """Request to create the `Extract` Keying effect."""
    # Channel (0: Luminance, 1: Red, 2: Green, 3: Blue, 4: Alpha).
    channel: Optional[int] = None
    # Black Point [range 0..255].
    blackPoint: Optional[float] = None
    # White Point [range 0..255].
    whitePoint: Optional[float] = None
    # Black Softness [range 0..255].
    blackSoftness: Optional[float] = None
    # White Softness [range 0..255].
    whiteSoftness: Optional[float] = None
    # Invert.
    invert: Optional[bool] = None

@dataclass
class CreateEyedropperFillOptions:
    """Request to create the `Eyedropper Fill` Generate effect."""
    # Sample Point.
    samplePoint: Optional[Vector2] = None
    # Sample Radius [range 0..1000].
    sampleRadius: Optional[float] = None
    # Average Pixel Colors (0: Skip Empty, 1: All, 2: All Premultiplied, 3: Including Alpha).
    averagePixelColors: Optional[int] = None
    # Maintain Original Alpha.
    maintainOriginalAlpha: Optional[bool] = None
    # Blend With Original [range 0..100].
    blendWithOriginal: Optional[float] = None

@dataclass
class CreateFaceMeasurementsOptions:
    """Request to create the `Face Measurements` Utility effect."""
    # Head Position X [range -100000..100000].
    headPositionX: Optional[float] = None
    # Head Position Y [range -100000..100000].
    headPositionY: Optional[float] = None
    # Head Scale [range -100000..100000].
    headScale: Optional[float] = None
    # Head Orientation X [range -180..180].
    headOrientationX: Optional[float] = None
    # Head Orientation Y [range -180..180].
    headOrientationY: Optional[float] = None
    # Head Orientation Z [range -180..180].
    headOrientationZ: Optional[float] = None
    # Left Eye Openness [range -100000..100000].
    leftEyeOpenness: Optional[float] = None
    # Right Eye Openness [range -100000..100000].
    rightEyeOpenness: Optional[float] = None
    # Left Eyebrow Distance from Eye [range -100000..100000].
    leftEyebrowRaise: Optional[float] = None
    # Right Eyebrow Distance from Eye [range -100000..100000].
    rightEyebrowRaise: Optional[float] = None
    # Mouth Openness [range -100000..100000].
    mouthOpenness: Optional[float] = None
    # Mouth Width [range -100000..100000].
    mouthWidth: Optional[float] = None
    # Mouth Offset X [range -100000..100000].
    mouthOffsetX: Optional[float] = None
    # Mouth Offset Y [range -100000..100000].
    mouthOffsetY: Optional[float] = None

@dataclass
class CreateFaceTrackPointsOptions:
    """Request to create the `Face Track Points` Utility effect."""
    # Left Eyebrow Inner.
    leftEyebrowInner: Optional[Vector2] = None
    # Left Eyebrow Middle.
    leftEyebrowMiddle: Optional[Vector2] = None
    # Left Eyebrow Outer.
    leftEyebrowOuter: Optional[Vector2] = None
    # Right Eyebrow Inner.
    rightEyebrowInner: Optional[Vector2] = None
    # Right Eyebrow Middle.
    rightEyebrowMiddle: Optional[Vector2] = None
    # Right Eyebrow Outer.
    rightEyebrowOuter: Optional[Vector2] = None
    # Left Eye Inner.
    leftEyeInner: Optional[Vector2] = None
    # Left Eye Outer.
    leftEyeOuter: Optional[Vector2] = None
    # Left Eye Top.
    leftEyeTop: Optional[Vector2] = None
    # Left Eye Bottom.
    leftEyeBottom: Optional[Vector2] = None
    # Left Pupil.
    leftPupil: Optional[Vector2] = None
    # Right Eye Inner.
    rightEyeInner: Optional[Vector2] = None
    # Right Eye Outer.
    rightEyeOuter: Optional[Vector2] = None
    # Right Eye Top.
    rightEyeTop: Optional[Vector2] = None
    # Right Eye Bottom.
    rightEyeBottom: Optional[Vector2] = None
    # Right Pupil.
    rightPupil: Optional[Vector2] = None
    # Nose Tip.
    noseTip: Optional[Vector2] = None
    # Left Nostril.
    leftNostril: Optional[Vector2] = None
    # Right Nostril.
    rightNostril: Optional[Vector2] = None
    # Mouth Left.
    mouthLeft: Optional[Vector2] = None
    # Mouth Right.
    mouthRight: Optional[Vector2] = None
    # Mouth Top.
    mouthTop: Optional[Vector2] = None
    # Mouth Bottom.
    mouthBottom: Optional[Vector2] = None
    # Chin.
    chin: Optional[Vector2] = None
    # Left Jaw.
    leftJaw: Optional[Vector2] = None
    # Right Jaw.
    rightJaw: Optional[Vector2] = None

@dataclass
class CreateFastBoxBlurOptions:
    """Request to create the `Fast Box Blur` Blur & Sharpen effect."""
    # Blur Radius [range 0..3000].
    radius: Optional[float] = None
    # Iterations [range 1..50].
    iterations: Optional[float] = None
    # Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
    dimensions: Optional[int] = None
    # Repeat Edge Pixels.
    repeatEdge: Optional[bool] = None

@dataclass
class CreateFastRadialBlurOptions:
    """Request to create the `Fast Radial Blur` Blur & Sharpen effect."""
    # Center.
    center: Optional[Vector2] = None
    # Amount [range 0..100].
    amount: Optional[float] = None
    # Zoom (0: Standard, 1: Brightest, 2: Darkest).
    zoom: Optional[int] = None

@dataclass
class CreateFillOptions:
    """Request to create the `Fill` Generate effect."""
    # Fill Mask.
    fillMask: Optional[float] = None
    # All Masks.
    allMasks: Optional[bool] = None
    # Color.
    color: Optional[Color4] = None
    # Invert.
    invert: Optional[bool] = None
    # Horizontal Feather [range 0..5000].
    horizontalFeather: Optional[float] = None
    # Vertical Feather [range 0..5000].
    verticalFeather: Optional[float] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None

@dataclass
class CreateFilmBurnOptions:
    """Request to create the `Film Burn` Stylize effect."""
    # Burn [range 0..100].
    burn: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Random Seed [range 0..10000].
    randomSeed: Optional[float] = None

@dataclass
class CreateFindEdgesOptions:
    """Request to create the `Find Edges` Stylize effect."""
    # Invert.
    invert: Optional[bool] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateFlangeChorusOptions:
    """Request to create the `Flange & Chorus` Audio effect."""
    # Voice Separation Time (ms) [range 0..100].
    voiceSeparationTime: Optional[float] = None
    # Voices [range 1..8].
    voices: Optional[float] = None
    # Modulation Rate [range 0..10].
    modulationRate: Optional[float] = None
    # Modulation Depth [range 0..100].
    modulationDepth: Optional[float] = None
    # Voice Phase Change.
    voicePhaseChange: Optional[float] = None
    # Invert Phase.
    invertPhase: Optional[bool] = None
    # Stereo Voices.
    stereoVoices: Optional[bool] = None
    # Dry Out [range 0..100].
    dryOut: Optional[float] = None
    # Wet Out [range 0..100].
    wetOut: Optional[float] = None

@dataclass
class CreateFlexibleBendOptions:
    """Request to create the `Flexible Bend` Distort effect."""
    # Amount [range -200..200].
    amount: Optional[float] = None
    # Style (0: Bend, 1: Marilyn, 2: Sharp, 3: Boxer).
    style: Optional[int] = None
    # Adjust To Distance.
    adjustToDistance: Optional[bool] = None
    # Top.
    top: Optional[Vector2] = None
    # Base.
    base: Optional[Vector2] = None

@dataclass
class CreateFoamOptions:
    """Request to create the `Foam` Simulation effect."""
    # View (0: Draft, 1: Draft + Flow Map, 2: Rendered).
    view: Optional[int] = None
    # Producer Point.
    producerProducerPoint: Optional[Vector2] = None
    # Producer X Size [range 0..2].
    producerProducerXSize: Optional[float] = None
    # Producer Y Size [range 0..2].
    producerProducerYSize: Optional[float] = None
    # Producer Orientation.
    producerProducerOrientation: Optional[float] = None
    # Zoom Producer Point.
    producerZoomProducerPoint: Optional[bool] = None
    # Production Rate [range 0..50].
    producerProductionRate: Optional[float] = None
    # Size [range 0..10].
    bubblesSize: Optional[float] = None
    # Size Variance [range 0..1].
    bubblesSizeVariance: Optional[float] = None
    # Lifespan [range 1..30000].
    bubblesLifespan: Optional[float] = None
    # Bubble Growth Speed [range 0.0001..10].
    bubblesGrowthSpeed: Optional[float] = None
    # Strength [range 0..100].
    bubblesStrength: Optional[float] = None
    # Initial Speed [range -100..100].
    physicsInitialSpeed: Optional[float] = None
    # Initial Direction.
    physicsInitialDirection: Optional[float] = None
    # Wind Speed [range -100..100].
    physicsWindSpeed: Optional[float] = None
    # Wind Direction.
    physicsWindDirection: Optional[float] = None
    # Turbulence [range 0..10].
    physicsTurbulence: Optional[float] = None
    # Wobble Amount [range 0..10].
    physicsWobbleAmount: Optional[float] = None
    # Repulsion [range 0..10].
    physicsRepulsion: Optional[float] = None
    # Pop Velocity [range -100..100].
    physicsPopVelocity: Optional[float] = None
    # Viscosity [range 0..1].
    physicsViscosity: Optional[float] = None
    # Stickiness [range 0..1].
    physicsStickiness: Optional[float] = None
    # Zoom [range 0.01..50].
    zoom: Optional[float] = None
    # Universe Size [range 0.01..10].
    universeSize: Optional[float] = None
    # Blend Mode (0: Transparent, 1: Solid Old on Top, 2: Solid New on Top).
    renderingBlendMode: Optional[int] = None
    # Bubble Texture (0: Default Bubble, 1: Spit, 2: Bubblegum, 3: Dishwater, 4: Milky, 5: User Defined).
    renderingBubbleTexture: Optional[int] = None
    # Bubble Texture Layer.
    renderingBubbleTextureLayer: Optional[int] = None
    # Bubble Orientation (0: Fixed, 1: Physical Orientation, 2: Bubble Velocity).
    renderingBubbleOrientation: Optional[int] = None
    # Environment Map.
    renderingEnvironmentMap: Optional[int] = None
    # Reflection Strength [range 0..1].
    renderingReflectionStrength: Optional[float] = None
    # Reflection Convergence [range 0..1].
    renderingReflectionConvergence: Optional[float] = None
    # Flow Map.
    flowMapFlowMap: Optional[int] = None
    # Flow Map Steepness [range -100..100].
    flowMapFlowMapSteepness: Optional[float] = None
    # Flow Map Fits (0: Background, 1: Universe).
    flowMapFlowMapFits: Optional[int] = None
    # Simulation Quality (0: Normal, 1: High, 2: Intense).
    flowMapSimulationQuality: Optional[int] = None
    # Random Seed [range 0..10000].
    randomSeed: Optional[float] = None

@dataclass
class CreateFog3DOptions:
    """Request to create the `Fog 3D` 3D Channel effect."""
    # Fog Color.
    fogColor: Optional[Color4] = None
    # Fog Start Depth [range -1000000..1000000].
    fogStartDepth: Optional[float] = None
    # Fog End Depth [range -1000000..1000000].
    fogEndDepth: Optional[float] = None
    # Fog Opacity [range 0..100].
    fogOpacity: Optional[float] = None
    # Scattering Density [range 0..100].
    scatteringDensity: Optional[float] = None
    # Foggy Background.
    foggyBackground: Optional[bool] = None
    # Gradient Layer.
    gradientLayer: Optional[int] = None
    # Layer Contribution [range 0..100].
    layerContribution: Optional[float] = None

@dataclass
class CreateFractalNoiseOptions:
    """Request to create the `Fractal Noise` Noise & Grain effect."""
    # Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).
    fractalType: Optional[int] = None
    # Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).
    noiseType: Optional[int] = None
    # Invert.
    invert: Optional[bool] = None
    # Contrast [range 0..10000].
    contrast: Optional[float] = None
    # Brightness [range -10000..10000].
    brightness: Optional[float] = None
    # Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).
    overflow: Optional[int] = None
    # Rotation.
    transformRotation: Optional[float] = None
    # Uniform Scaling.
    transformUniformScaling: Optional[bool] = None
    # Scale [range 1..10000].
    transformScale: Optional[float] = None
    # Scale Width [range 1..10000].
    transformScaleWidth: Optional[float] = None
    # Scale Height [range 1..10000].
    transformScaleHeight: Optional[float] = None
    # Offset Turbulence.
    transformOffset: Optional[Vector2] = None
    # Perspective Offset.
    transformPerspectiveOffset: Optional[bool] = None
    # Complexity [range 1..20].
    complexity: Optional[float] = None
    # Sub Influence (%) [range 0..100].
    subSettingsSubInfluence: Optional[float] = None
    # Sub Scaling [range 10..10000].
    subSettingsSubScaling: Optional[float] = None
    # Sub Rotation.
    subSettingsSubRotation: Optional[float] = None
    # Sub Offset.
    subSettingsSubOffset: Optional[Vector2] = None
    # Center Subscale.
    subSettingsCenterSubscale: Optional[bool] = None
    # Evolution.
    evolution: Optional[float] = None
    # Cycle Evolution.
    evolutionOptionsCycleEvolution: Optional[bool] = None
    # Cycle (in Revolutions) [range 1..1000].
    evolutionOptionsCycle: Optional[float] = None
    # Random Seed [range 0..100000].
    evolutionOptionsSeed: Optional[float] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).
    blendingMode: Optional[int] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateFractalOptions:
    """Request to create the `Fractal` Generate effect."""
    # Set Choice (0: Mandelbrot, 1: Mandelbrot Inverse, 2: Mandelbrot Over Julia, 3: Mandelbrot Inverse Over Julia, 4: Julia, 5: Julia Inverse).
    setChoice: Optional[int] = None
    # Equation (0: z = z^2 + c, 1: z = z^3 + c, 2: z = z^4 + c).
    equation: Optional[int] = None
    # X (Real) [range -2..2].
    mandelbrotMandelbrotX: Optional[float] = None
    # Y (Imaginary) [range -2..2].
    mandelbrotMandelbrotY: Optional[float] = None
    # Magnification [range -5..30].
    mandelbrotMandelbrotMagnification: Optional[float] = None
    # Escape Limit [range 1..1000].
    mandelbrotMandelbrotEscapeLimit: Optional[float] = None
    # X (Real) [range -2..2].
    juliaJuliaX: Optional[float] = None
    # Y (Imaginary) [range -2..2].
    juliaJuliaY: Optional[float] = None
    # Magnification [range -5..30].
    juliaJuliaMagnification: Optional[float] = None
    # Escape Limit [range 1..1000].
    juliaJuliaEscapeLimit: Optional[float] = None
    # X Offset [range -2..2].
    postInversionOffsetPostInversionX: Optional[float] = None
    # Y Offset [range -2..2].
    postInversionOffsetPostInversionY: Optional[float] = None
    # Overlay.
    fractalColorOverlay: Optional[bool] = None
    # Transparency.
    fractalColorTransparency: Optional[bool] = None
    # Palette (0: Lightness Gradient, 1: Hue Wheel, 2: Black And White, 3: Solid Color).
    fractalColorPalette: Optional[int] = None
    # Hue.
    fractalColorHue: Optional[float] = None
    # Cycle Steps [range 1..1000].
    fractalColorCycleSteps: Optional[float] = None
    # Cycle Offset.
    fractalColorCycleOffset: Optional[float] = None
    # Edge Highlight.
    fractalColorEdgeHighlight: Optional[bool] = None
    # Oversample Method (0: Edge Detect-Fast-May Miss Pixels, 1: Brute Force-Slow-Every Pixel).
    highQualitySettingsSamplingMethod: Optional[int] = None
    # Oversample Factor [range 1..9].
    highQualitySettingsSamplingFactor: Optional[float] = None

@dataclass
class CreateGammaPedestalGainOptions:
    """Request to create the `Gamma/Pedestal/Gain` Color Correction effect."""
    # Black Stretch [range 0..4].
    blackStretch: Optional[float] = None
    # Red Gamma [range 0.1..10].
    redGamma: Optional[float] = None
    # Red Pedestal [range -2..2].
    redPedestal: Optional[float] = None
    # Red Gain [range 0..4].
    redGain: Optional[float] = None
    # Green Gamma [range 0.1..10].
    greenGamma: Optional[float] = None
    # Green Pedestal [range -2..2].
    greenPedestal: Optional[float] = None
    # Green Gain [range 0..4].
    greenGain: Optional[float] = None
    # Blue Gamma [range 0.1..10].
    blueGamma: Optional[float] = None
    # Blue Pedestal [range -2..2].
    bluePedestal: Optional[float] = None
    # Blue Gain [range 0..4].
    blueGain: Optional[float] = None

@dataclass
class CreateGateOptions:
    """Request to create the `Gate` Audio effect."""
    # Threshold (dB) [range -60..0].
    threshold: Optional[float] = None
    # Attack (ms) [range 0..1000].
    attack: Optional[float] = None
    # Hold (ms) [range 0..2500].
    hold: Optional[float] = None
    # Release (ms) [range 5..4000].
    release: Optional[float] = None

@dataclass
class CreateGaussianBlurLegacyOptions:
    """Request to create the `Gaussian Blur (Legacy)` Obsolete effect."""
    # Blurriness [range 0..1000].
    blurriness: Optional[float] = None
    # Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
    blurDimensions: Optional[int] = None

@dataclass
class CreateGaussianBlurOptions:
    """Request to create the `Gaussian Blur` Blur & Sharpen effect."""
    # Blurriness [range 0..30000].
    blurriness: Optional[float] = None
    # Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
    dimensions: Optional[int] = None
    # Repeat Edge Pixels.
    repeatEdge: Optional[bool] = None

@dataclass
class CreateGlassReliefOptions:
    """Request to create the `Glass Relief` Stylize effect."""
    # Bump Map.
    bumpMap: Optional[int] = None
    # Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).
    property: Optional[int] = None
    # Softness [range 0..200].
    softness: Optional[float] = None
    # Height [range -100..100].
    height: Optional[float] = None
    # Displacement [range -500..500].
    displacement: Optional[float] = None
    # Using (0: Effect Light, 1: AE Lights).
    using: Optional[int] = None
    # Light Intensity [range 0..400].
    lightIntensity: Optional[float] = None
    # Light Color.
    lightColor: Optional[Color4] = None
    # Light Type (0: Distant Light, 1: Point Light).
    lightType: Optional[int] = None
    # Light Height [range -100..100].
    lightHeight: Optional[float] = None
    # Light Position.
    lightPosition: Optional[Vector2] = None
    # Light Direction.
    lightDirection: Optional[float] = None
    # Ambient [range 0..200].
    ambient: Optional[float] = None
    # Diffuse [range 0..200].
    diffuse: Optional[float] = None
    # Specular [range 0..200].
    specular: Optional[float] = None
    # Roughness [range 0.001..0.5].
    roughness: Optional[float] = None
    # Metal [range 0..100].
    metal: Optional[float] = None

@dataclass
class CreateGlassWipeOptions:
    """Request to create the `Glass Wipe` Transition effect."""
    # Completion [range 0..100].
    completion: Optional[float] = None
    # Layer to Reveal.
    layerToReveal: Optional[int] = None
    # Gradient Layer.
    gradientLayer: Optional[int] = None
    # Softness [range 0..100].
    softness: Optional[float] = None
    # Displacement Amount [range -100..100].
    displacementAmount: Optional[float] = None

@dataclass
class CreateGlowOptions:
    """Request to create the `Glow` Stylize effect."""
    # Glow Based On (0: Alpha Channel, 1: Color Channels).
    based: Optional[int] = None
    # Glow Threshold [range 0..100].
    threshold: Optional[float] = None
    # Glow Radius [range 0..1000].
    radius: Optional[float] = None
    # Glow Intensity [range 0..255].
    intensity: Optional[float] = None
    # Composite Original (0: On Top, 1: Behind, 2: None).
    operation: Optional[int] = None
    # Glow Operation (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Color Dodge, 8: Color Burn, 9: Darken, 10: Lighten, 11: Difference, 12: Exclusion, 13: Hue, 14: Saturation, 15: Color, 16: Luminosity).
    glowOperation: Optional[int] = None
    # Glow Colors (0: Original Colors, 1: A & B Colors, 2: Arbitrary Map).
    colors: Optional[int] = None
    # Color Looping (0: Sawtooth A>B, 1: Sawtooth B>A, 2: Triangle A>B>A, 3: Triangle B>A>B).
    colorLooping: Optional[int] = None
    # Color Loops [range 1..127].
    colorLoops: Optional[float] = None
    # Color Phase.
    colorPhase: Optional[float] = None
    # A & B Midpoint [range 0..100].
    abMidpoint: Optional[float] = None
    # Color A.
    colorA: Optional[Color4] = None
    # Color B.
    colorB: Optional[Color4] = None
    # Glow Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
    glowDimensions: Optional[int] = None

@dataclass
class CreateGradientRampOptions:
    """Request to create the `Gradient Ramp` Generate effect."""
    # Start of Ramp.
    start: Optional[Vector2] = None
    # Start Color.
    startColor: Optional[Color4] = None
    # End of Ramp.
    end: Optional[Vector2] = None
    # End Color.
    endColor: Optional[Color4] = None
    # Ramp Shape (0: Linear Ramp, 1: Radial Ramp).
    shape: Optional[int] = None
    # Ramp Scatter [range 0..512].
    scatter: Optional[float] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateGradientWipeOptions:
    """Request to create the `Gradient Wipe` Transition effect."""
    # Transition Completion [range 0..100].
    completion: Optional[float] = None
    # Transition Softness [range 0..100].
    softness: Optional[float] = None
    # Gradient Layer.
    gradientLayer: Optional[int] = None
    # Gradient Placement (0: Tile Gradient, 1: Center Gradient, 2: Stretch Gradient to Fit).
    gradientPlacement: Optional[int] = None
    # Invert Gradient.
    invert: Optional[bool] = None

@dataclass
class CreateGridOptions:
    """Request to create the `Grid` Generate effect."""
    # Anchor.
    anchor: Optional[Vector2] = None
    # Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
    sizeFrom: Optional[int] = None
    # Corner.
    corner: Optional[Vector2] = None
    # Width [range 1..4000].
    width: Optional[float] = None
    # Height [range 1..4000].
    height: Optional[float] = None
    # Border [range 0..2000].
    border: Optional[float] = None
    # Width [range 0..1000].
    featherFeatherWidth: Optional[float] = None
    # Height [range 0..1000].
    featherFeatherHeight: Optional[float] = None
    # Invert Grid.
    invertGrid: Optional[bool] = None
    # Color.
    color: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
    blendingMode: Optional[int] = None

@dataclass
class CreateGridWipeOptions:
    """Request to create the `Grid Wipe` Transition effect."""
    # Completion [range 0..100].
    completion: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Rotation.
    rotation: Optional[float] = None
    # Border [range 0..100].
    border: Optional[float] = None
    # Tiles [range 1..500].
    tiles: Optional[float] = None
    # Shape (0: Doors, 1: Radial, 2: Rectangular).
    shape: Optional[int] = None
    # Reverse Transition.
    reverse: Optional[bool] = None

@dataclass
class CreateGrowBoundsOptions:
    """Request to create the `Grow Bounds` Utility effect."""
    # Pixels [range 0..4000].
    pixels: Optional[float] = None

@dataclass
class CreateHDRCompanderOptions:
    """Request to create the `HDR Compander` Utility effect."""
    # Mode (0: Compress Range, 1: Expand Range).
    mode: Optional[int] = None
    # Gain [range 1..100].
    gain: Optional[float] = None
    # Gamma [range 0.1..10].
    gamma: Optional[float] = None

@dataclass
class CreateHDRHighlightCompressionOptions:
    """Request to create the `HDR Highlight Compression` Utility effect."""
    # Amount [range 0..100].
    amount: Optional[float] = None

@dataclass
class CreateHexagonalTilesOptions:
    """Request to create the `Hexagonal Tiles` Stylize effect."""
    # Render (0: Normal, 1: Mirrored, 2: Rotated).
    render: Optional[int] = None
    # Radius [range 1..4000].
    radius: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Lock Center Tile.
    lockCenterTile: Optional[bool] = None
    # Rotate.
    rotate: Optional[float] = None
    # Smearing [range 0..100].
    smearing: Optional[float] = None

@dataclass
class CreateHighLowPassOptions:
    """Request to create the `High-Low Pass` Audio effect."""
    # Filter Options (0: High Pass, 1: Low Pass).
    filterOptions: Optional[int] = None
    # Cutoff Frequency [range 20..20000].
    cutoffFrequency: Optional[float] = None
    # Dry Out [range 0..100].
    dryOut: Optional[float] = None
    # Wet Out [range 0..100].
    wetOut: Optional[float] = None

@dataclass
class CreateHueSaturationOptions:
    """Request to create the `Hue/Saturation` Color Correction effect."""
    # Channel Control (0: Master, 1: Reds, 2: Yellows, 3: Greens, 4: Cyans, 5: Blues, 6: Magentas).
    channelControl: Optional[int] = None
    # Master Hue.
    hue: Optional[float] = None
    # Master Saturation [range -100..100].
    saturation: Optional[float] = None
    # Master Lightness [range -100..100].
    lightness: Optional[float] = None
    # Red Hue.
    redsHue: Optional[float] = None
    # Red Saturation [range -100..100].
    redsSaturation: Optional[float] = None
    # Red Lightness [range -100..100].
    redsLightness: Optional[float] = None
    # Red Range Start [range -360..720].
    redsRangeStart: Optional[float] = None
    # Red Range End [range -360..720].
    redsRangeEnd: Optional[float] = None
    # Red Start Falloff [range 0..180].
    redsStartFalloff: Optional[float] = None
    # Red End Falloff [range 0..180].
    redsEndFalloff: Optional[float] = None
    # Yellow Hue.
    yellowsHue: Optional[float] = None
    # Yellow Saturation [range -100..100].
    yellowsSaturation: Optional[float] = None
    # Yellow Lightness [range -100..100].
    yellowsLightness: Optional[float] = None
    # Yellow Range Start [range -360..720].
    yellowsRangeStart: Optional[float] = None
    # Yellow Range End [range -360..720].
    yellowsRangeEnd: Optional[float] = None
    # Yellow Start Falloff [range 0..180].
    yellowsStartFalloff: Optional[float] = None
    # Yellow End Falloff [range 0..180].
    yellowsEndFalloff: Optional[float] = None
    # Green Hue.
    greensHue: Optional[float] = None
    # Green Saturation [range -100..100].
    greensSaturation: Optional[float] = None
    # Green Lightness [range -100..100].
    greensLightness: Optional[float] = None
    # Green Range Start [range -360..720].
    greensRangeStart: Optional[float] = None
    # Green Range End [range -360..720].
    greensRangeEnd: Optional[float] = None
    # Green Start Falloff [range 0..180].
    greensStartFalloff: Optional[float] = None
    # Green End Falloff [range 0..180].
    greensEndFalloff: Optional[float] = None
    # Cyan Hue.
    cyansHue: Optional[float] = None
    # Cyan Saturation [range -100..100].
    cyansSaturation: Optional[float] = None
    # Cyan Lightness [range -100..100].
    cyansLightness: Optional[float] = None
    # Cyan Range Start [range -360..720].
    cyansRangeStart: Optional[float] = None
    # Cyan Range End [range -360..720].
    cyansRangeEnd: Optional[float] = None
    # Cyan Start Falloff [range 0..180].
    cyansStartFalloff: Optional[float] = None
    # Cyan End Falloff [range 0..180].
    cyansEndFalloff: Optional[float] = None
    # Blue Hue.
    bluesHue: Optional[float] = None
    # Blue Saturation [range -100..100].
    bluesSaturation: Optional[float] = None
    # Blue Lightness [range -100..100].
    bluesLightness: Optional[float] = None
    # Blue Range Start [range -360..720].
    bluesRangeStart: Optional[float] = None
    # Blue Range End [range -360..720].
    bluesRangeEnd: Optional[float] = None
    # Blue Start Falloff [range 0..180].
    bluesStartFalloff: Optional[float] = None
    # Blue End Falloff [range 0..180].
    bluesEndFalloff: Optional[float] = None
    # Magenta Hue.
    magentasHue: Optional[float] = None
    # Magenta Saturation [range -100..100].
    magentasSaturation: Optional[float] = None
    # Magenta Lightness [range -100..100].
    magentasLightness: Optional[float] = None
    # Magenta Range Start [range -360..720].
    magentasRangeStart: Optional[float] = None
    # Magenta Range End [range -360..720].
    magentasRangeEnd: Optional[float] = None
    # Magenta Start Falloff [range 0..180].
    magentasStartFalloff: Optional[float] = None
    # Magenta End Falloff [range 0..180].
    magentasEndFalloff: Optional[float] = None
    # Colorize.
    colorize: Optional[bool] = None
    # Colorize Hue.
    colorizeHue: Optional[float] = None
    # Colorize Saturation [range 0..100].
    colorizeSaturation: Optional[float] = None
    # Colorize Lightness [range -100..100].
    colorizeLightness: Optional[float] = None

@dataclass
class CreateIDMatteOptions:
    """Request to create the `ID Matte` 3D Channel effect."""
    # Aux. Channel (0: Object ID, 1: Material ID).
    auxChannel: Optional[int] = None
    # ID Selection [range 0..65535].
    idSelection: Optional[float] = None
    # Feather [range 0..100].
    feather: Optional[float] = None
    # Invert.
    invert: Optional[bool] = None
    # Use Coverage.
    useCoverage: Optional[bool] = None

@dataclass
class CreateIDentifierOptions:
    """Request to create the `IDentifier` 3D Channel effect."""
    # Channel Type (0: Object ID, 1: Material ID).
    channelType: Optional[int] = None
    # Display (0: Colors, 1: Luma Matte, 2: Alpha Matte, 3: Raw).
    display: Optional[int] = None
    # ID [range 0..65535].
    id: Optional[float] = None

@dataclass
class CreateInnerOuterKeyOptions:
    """Request to create the `Inner/Outer Key` Keying effect."""
    # Foreground (Inside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    foreground: Optional[int] = None
    # Foreground 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalForegroundForeground1: Optional[int] = None
    # Foreground 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalForegroundForeground2: Optional[int] = None
    # Foreground 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalForegroundForeground3: Optional[int] = None
    # Foreground 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalForegroundForeground4: Optional[int] = None
    # Foreground 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalForegroundForeground5: Optional[int] = None
    # Foreground 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalForegroundForeground6: Optional[int] = None
    # Foreground 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalForegroundForeground7: Optional[int] = None
    # Foreground 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalForegroundForeground8: Optional[int] = None
    # Foreground 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalForegroundForeground9: Optional[int] = None
    # Foreground 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalForegroundForeground10: Optional[int] = None
    # Background (Outside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    background: Optional[int] = None
    # Background 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalBackgroundBackground1: Optional[int] = None
    # Background 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalBackgroundBackground2: Optional[int] = None
    # Background 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalBackgroundBackground3: Optional[int] = None
    # Background 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalBackgroundBackground4: Optional[int] = None
    # Background 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalBackgroundBackground5: Optional[int] = None
    # Background 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalBackgroundBackground6: Optional[int] = None
    # Background 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalBackgroundBackground7: Optional[int] = None
    # Background 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalBackgroundBackground8: Optional[int] = None
    # Background 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalBackgroundBackground9: Optional[int] = None
    # Background 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    additionalBackgroundBackground10: Optional[int] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupForegroundCleanupForeground1Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupForegroundCleanupForeground1BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupForegroundCleanupForeground1BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupForegroundCleanupForeground2Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupForegroundCleanupForeground2BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupForegroundCleanupForeground2BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupForegroundCleanupForeground3Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupForegroundCleanupForeground3BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupForegroundCleanupForeground3BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupForegroundCleanupForeground4Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupForegroundCleanupForeground4BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupForegroundCleanupForeground4BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupForegroundCleanupForeground5Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupForegroundCleanupForeground5BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupForegroundCleanupForeground5BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupForegroundCleanupForeground6Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupForegroundCleanupForeground6BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupForegroundCleanupForeground6BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupForegroundCleanupForeground7Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupForegroundCleanupForeground7BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupForegroundCleanupForeground7BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupForegroundCleanupForeground8Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupForegroundCleanupForeground8BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupForegroundCleanupForeground8BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupForegroundCleanupForeground9Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupForegroundCleanupForeground9BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupForegroundCleanupForeground9BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupForegroundCleanupForeground10Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupForegroundCleanupForeground10BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupForegroundCleanupForeground10BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupBackgroundCleanupBackground1Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupBackgroundCleanupBackground1BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupBackgroundCleanupBackground1BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupBackgroundCleanupBackground2Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupBackgroundCleanupBackground2BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupBackgroundCleanupBackground2BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupBackgroundCleanupBackground3Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupBackgroundCleanupBackground3BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupBackgroundCleanupBackground3BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupBackgroundCleanupBackground4Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupBackgroundCleanupBackground4BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupBackgroundCleanupBackground4BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupBackgroundCleanupBackground5Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupBackgroundCleanupBackground5BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupBackgroundCleanupBackground5BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupBackgroundCleanupBackground6Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupBackgroundCleanupBackground6BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupBackgroundCleanupBackground6BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupBackgroundCleanupBackground7Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupBackgroundCleanupBackground7BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupBackgroundCleanupBackground7BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupBackgroundCleanupBackground8Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupBackgroundCleanupBackground8BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupBackgroundCleanupBackground8BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupBackgroundCleanupBackground9Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupBackgroundCleanupBackground9BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupBackgroundCleanupBackground9BrushPressure: Optional[float] = None
    # Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    cleanupBackgroundCleanupBackground10Path: Optional[int] = None
    # Brush Radius [range 0..1000].
    cleanupBackgroundCleanupBackground10BrushRadius: Optional[float] = None
    # Brush Pressure [range 0..100].
    cleanupBackgroundCleanupBackground10BrushPressure: Optional[float] = None
    # Single Mask Highlight Radius [range 0..100].
    singleMaskHighlightRadius: Optional[float] = None
    # Edge Thin [range -10..10].
    edgeThin: Optional[float] = None
    # Edge Feather [range 0..100].
    edgeFeather: Optional[float] = None
    # Edge Threshold [range 0..100].
    edgeThreshold: Optional[float] = None
    # Invert Extraction.
    invertExtraction: Optional[bool] = None
    # Blend with Original [range 0..100].
    blendWithOriginal: Optional[float] = None

@dataclass
class CreateInvertOptions:
    """Request to create the `Invert` Channel effect."""
    # Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: HLS, 5: Hue, 6: Lightness, 7: Saturation, 8: YIQ, 9: Luminance, 10: In Phase Chrominance, 11: Quadrature Chrominance, 12: Alpha).
    channel: Optional[int] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateIrisWipeOptions:
    """Request to create the `Iris Wipe` Transition effect."""
    # Iris Center.
    center: Optional[Vector2] = None
    # Iris Points [range 6..32].
    points: Optional[float] = None
    # Outer Radius [range 0..32000].
    outerRadius: Optional[float] = None
    # Use Inner Radius.
    useInnerRadius: Optional[bool] = None
    # Inner Radius [range 0..32000].
    innerRadius: Optional[float] = None
    # Rotation.
    rotation: Optional[float] = None
    # Feather [range 0..1000].
    feather: Optional[float] = None

@dataclass
class CreateKaleidoscopeOptions:
    """Request to create the `Kaleidoscope` Stylize effect."""
    # Center.
    center: Optional[Vector2] = None
    # Size [range 1..1000].
    size: Optional[float] = None
    # Mirroring (0: Flower, 1: Starlish, 2: Unfold, 3: Wheel, 4: Triangles).
    mirroring: Optional[int] = None
    # Rotation.
    rotation: Optional[float] = None
    # Floating Center.
    floatingCenter: Optional[bool] = None

@dataclass
class CreateKeyCleanerOptions:
    """Request to create the `Key Cleaner` Keying effect."""
    # Additional Edge Radius [range 0..100].
    additionalEdgeRadius: Optional[float] = None
    # Reduce Chatter.
    reduceChatter: Optional[bool] = None
    # Alpha Contrast [range 100..500].
    alphaContrast: Optional[float] = None
    # Strength [range 0..100].
    strength: Optional[float] = None

@dataclass
class CreateLayerControlOptions:
    """Request to create the `Layer Control` Expression Controls effect."""
    # Layer.
    layer: Optional[int] = None

@dataclass
class CreateLeaveColorOptions:
    """Request to create the `Leave Color` Color Correction effect."""
    # Amount to Decolor [range 0..100].
    amount: Optional[float] = None
    # Color To Leave.
    color: Optional[Color4] = None
    # Tolerance [range 0..100].
    tolerance: Optional[float] = None
    # Edge Softness [range 0..100].
    edgeSoftness: Optional[float] = None
    # Match Colors (0: Using RGB, 1: Using Hue).
    matchColors: Optional[int] = None

@dataclass
class CreateLensDistortionOptions:
    """Request to create the `Lens Distortion` Distort effect."""
    # Center.
    center: Optional[Vector2] = None
    # Size [range 0..400].
    size: Optional[float] = None
    # Convergence [range -100..100].
    convergence: Optional[float] = None

@dataclass
class CreateLensFlareOptions:
    """Request to create the `Lens Flare` Generate effect."""
    # Flare Center.
    flareCenter: Optional[Vector2] = None
    # Flare Brightness [range 0..300].
    flareBrightness: Optional[float] = None
    # Lens Type (0: 50-300mm Zoom, 1: 35mm Prime, 2: 105mm Prime).
    lensType: Optional[int] = None
    # Blend With Original [range 0..100].
    blendWithOriginal: Optional[float] = None
    # Spike Rotation.
    spikeRotation: Optional[float] = None
    # Spike Length [range 0..400].
    spikeLength: Optional[float] = None
    # Flare Color.
    flareColor: Optional[Color4] = None
    # Spike Color.
    spikeColor: Optional[Color4] = None

@dataclass
class CreateLevelsIndividualControlsOptions:
    """Request to create the `Levels (Individual Controls)` Color Correction effect."""
    # Input Black [range -10000..10000].
    rgbRgbInBlack: Optional[float] = None
    # Input White [range -10000..10000].
    rgbRgbInWhite: Optional[float] = None
    # Gamma [range 0..10].
    rgbRgbGamma: Optional[float] = None
    # Output Black [range -10000..10000].
    rgbRgbOutBlack: Optional[float] = None
    # Output White [range -10000..10000].
    rgbRgbOutWhite: Optional[float] = None
    # Red Input Black [range -10000..10000].
    redRedInBlack: Optional[float] = None
    # Red Input White [range -10000..10000].
    redRedInWhite: Optional[float] = None
    # Red Gamma [range 0..10].
    redRedGamma: Optional[float] = None
    # Red Output Black [range -10000..10000].
    redRedOutBlack: Optional[float] = None
    # Red Output White [range -10000..10000].
    redRedOutWhite: Optional[float] = None
    # Green Input Black [range -10000..10000].
    greenGreenInBlack: Optional[float] = None
    # Green Input White [range -10000..10000].
    greenGreenInWhite: Optional[float] = None
    # Green Gamma [range 0..10].
    greenGreenGamma: Optional[float] = None
    # Green Output Black [range -10000..10000].
    greenGreenOutBlack: Optional[float] = None
    # Green Output White [range -10000..10000].
    greenGreenOutWhite: Optional[float] = None
    # Blue Input Black [range -10000..10000].
    blueBlueInBlack: Optional[float] = None
    # Blue Input White [range -10000..10000].
    blueBlueInWhite: Optional[float] = None
    # Blue Gamma [range 0..10].
    blueBlueGamma: Optional[float] = None
    # Blue Output Black [range -10000..10000].
    blueBlueOutBlack: Optional[float] = None
    # Blue Output White [range -10000..10000].
    blueBlueOutWhite: Optional[float] = None
    # Alpha Input Black [range -10000..10000].
    alphaAlphaInBlack: Optional[float] = None
    # Alpha Input White [range -10000..10000].
    alphaAlphaInWhite: Optional[float] = None
    # Alpha Gamma [range 0..10].
    alphaAlphaGamma: Optional[float] = None
    # Alpha Output Black [range -10000..10000].
    alphaAlphaOutBlack: Optional[float] = None
    # Alpha Output White [range -10000..10000].
    alphaAlphaOutWhite: Optional[float] = None
    # Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
    clipToOutputBlack: Optional[int] = None
    # Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
    clipToOutputWhite: Optional[int] = None

@dataclass
class CreateLevelsOptions:
    """Request to create the `Levels` Color Correction effect."""
    # Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha).
    channel: Optional[int] = None
    # Input Black [range -1..2].
    inBlack: Optional[float] = None
    # Input White [range -1..2].
    inWhite: Optional[float] = None
    # Gamma [range 0.1..10].
    gamma: Optional[float] = None
    # Output Black [range -1..2].
    outBlack: Optional[float] = None
    # Output White [range -1..2].
    outWhite: Optional[float] = None
    # Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
    clipToOutputBlack: Optional[int] = None
    # Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
    clipToOutputWhite: Optional[int] = None
    # Red Input Black [range -1..2].
    redInBlack: Optional[float] = None
    # Red Input White [range -1..2].
    redInWhite: Optional[float] = None
    # Red Gamma [range 0.1..10].
    redGamma: Optional[float] = None
    # Red Output Black [range -1..2].
    redOutBlack: Optional[float] = None
    # Red Output White [range -1..2].
    redOutWhite: Optional[float] = None
    # Red Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
    redClipToOutputBlack: Optional[int] = None
    # Red Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
    redClipToOutputWhite: Optional[int] = None
    # Green Input Black [range -1..2].
    greenInBlack: Optional[float] = None
    # Green Input White [range -1..2].
    greenInWhite: Optional[float] = None
    # Green Gamma [range 0.1..10].
    greenGamma: Optional[float] = None
    # Green Output Black [range -1..2].
    greenOutBlack: Optional[float] = None
    # Green Output White [range -1..2].
    greenOutWhite: Optional[float] = None
    # Green Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
    greenClipToOutputBlack: Optional[int] = None
    # Green Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
    greenClipToOutputWhite: Optional[int] = None
    # Blue Input Black [range -1..2].
    blueInBlack: Optional[float] = None
    # Blue Input White [range -1..2].
    blueInWhite: Optional[float] = None
    # Blue Gamma [range 0.1..10].
    blueGamma: Optional[float] = None
    # Blue Output Black [range -1..2].
    blueOutBlack: Optional[float] = None
    # Blue Output White [range -1..2].
    blueOutWhite: Optional[float] = None
    # Blue Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
    blueClipToOutputBlack: Optional[int] = None
    # Blue Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
    blueClipToOutputWhite: Optional[int] = None
    # Alpha Input Black [range -1..2].
    alphaInBlack: Optional[float] = None
    # Alpha Input White [range -1..2].
    alphaInWhite: Optional[float] = None
    # Alpha Gamma [range 0.1..10].
    alphaGamma: Optional[float] = None
    # Alpha Output Black [range -1..2].
    alphaOutBlack: Optional[float] = None
    # Alpha Output White [range -1..2].
    alphaOutWhite: Optional[float] = None
    # Alpha Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
    alphaClipToOutputBlack: Optional[int] = None
    # Alpha Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
    alphaClipToOutputWhite: Optional[int] = None

@dataclass
class CreateLightRaysOptions:
    """Request to create the `Light Rays` Generate effect."""
    # Intensity [range 0..600].
    intensity: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Radius [range 0..4000].
    radius: Optional[float] = None
    # Warp Softness [range 0..400].
    warpSoftness: Optional[float] = None
    # Shape (0: Round, 1: Square).
    shape: Optional[int] = None
    # Direction (0: Away From Center, 1: Toward Center).
    direction: Optional[int] = None
    # Color from Source.
    colorFromSource: Optional[bool] = None
    # Allow Brightening.
    allowBrightening: Optional[bool] = None
    # Color.
    color: Optional[Color4] = None
    # Transfer Mode (0: Add, 1: Lighten, 2: Screen, 3: None).
    transferMode: Optional[int] = None

@dataclass
class CreateLightSweepOptions:
    """Request to create the `Light Sweep` Generate effect."""
    # Center.
    center: Optional[Vector2] = None
    # Direction.
    direction: Optional[float] = None
    # Shape (0: Linear, 1: Smooth, 2: Sharp).
    shape: Optional[int] = None
    # Width [range 0..4000].
    width: Optional[float] = None
    # Sweep Intensity [range 0..500].
    sweepIntensity: Optional[float] = None
    # Edge Intensity [range 0..500].
    edgeIntensity: Optional[float] = None
    # Edge Thickness [range 0..100].
    edgeThickness: Optional[float] = None
    # Light Color.
    lightColor: Optional[Color4] = None
    # Light Reception (0: Add, 1: Composite, 2: Cutout).
    lightReceptionMode: Optional[int] = None

@dataclass
class CreateLightWipeOptions:
    """Request to create the `Light Wipe` Transition effect."""
    # Completion [range 0..100].
    completion: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Intensity [range 0..1000].
    intensity: Optional[float] = None
    # Shape (0: Doors, 1: Round, 2: Square).
    shape: Optional[int] = None
    # Direction.
    direction: Optional[float] = None
    # Color from Source.
    colorFromSource: Optional[bool] = None
    # Color.
    color: Optional[Color4] = None
    # Reverse Transition.
    reverse: Optional[bool] = None

@dataclass
class CreateLightningOptions:
    """Request to create the `Lightning` Obsolete effect."""
    # Start Point.
    startPoint: Optional[Vector2] = None
    # End Point.
    endPoint: Optional[Vector2] = None
    # Segments [range 1..64].
    segments: Optional[float] = None
    # Amplitude [range 0..1000].
    amplitude: Optional[float] = None
    # Detail Level [range 0..6].
    detailLevel: Optional[float] = None
    # Detail Amplitude [range 0..1].
    detailAmplitude: Optional[float] = None
    # Branching [range 0..1].
    branching: Optional[float] = None
    # Rebranching [range 0..1].
    rebranching: Optional[float] = None
    # Branch Angle.
    branchAngle: Optional[float] = None
    # Branch Seg. Length [range 0..2].
    branchSegLength: Optional[float] = None
    # Branch Segments [range 1..32].
    branchSegments: Optional[float] = None
    # Branch Width [range 0..1].
    branchWidth: Optional[float] = None
    # Speed [range -100..100].
    speed: Optional[float] = None
    # Stability [range 0..1].
    stability: Optional[float] = None
    # Fixed Endpoint.
    fixedEndpoint: Optional[bool] = None
    # Width [range 0..100].
    width: Optional[float] = None
    # Width Variation [range 0..1].
    widthVariation: Optional[float] = None
    # Core Width [range 0..1].
    coreWidth: Optional[float] = None
    # Outside Color.
    outsideColor: Optional[Color4] = None
    # Inside Color.
    insideColor: Optional[Color4] = None
    # Pull Force [range -100..100].
    pullForce: Optional[float] = None
    # Pull Direction.
    pullDirection: Optional[float] = None
    # Random Seed [range 0..10000].
    randomSeed: Optional[float] = None
    # Blending Mode (0: Normal, 1: Add, 2: Screen).
    blendingMode: Optional[int] = None
    # Rerun At Each Frame.
    rerunAtEachFrame: Optional[bool] = None

@dataclass
class CreateLineRemovalOptions:
    """Request to create the `Line Removal` Keying effect."""
    # Point A.
    pointA: Optional[Vector2] = None
    # Point B.
    pointB: Optional[Vector2] = None
    # Removal Style (0: Fade, 1: Frame Offset, 2: Displace, 3: Displace Horizontal).
    removalStyle: Optional[int] = None
    # Thickness [range 0..100].
    thickness: Optional[float] = None
    # Slope [range 0..100].
    slope: Optional[float] = None
    # Mirror Blend [range 0..100].
    mirrorBlend: Optional[float] = None
    # Frame Offset [range -100..100].
    frameOffset: Optional[float] = None

@dataclass
class CreateLineSweepOptions:
    """Request to create the `Line Sweep` Transition effect."""
    # Completion [range 0..100].
    completion: Optional[float] = None
    # Direction.
    direction: Optional[float] = None
    # Thickness [range 1..500].
    thickness: Optional[float] = None
    # Slant [range -500..500].
    slant: Optional[float] = None
    # Flip Direction.
    flipDirection: Optional[bool] = None

@dataclass
class CreateLinearColorKeyOptions:
    """Request to create the `Linear Color Key` Keying effect."""
    # View (0: Final Output, 1: Source Only, 2: Matte Only).
    view: Optional[int] = None
    # Key Color.
    keyColor: Optional[Color4] = None
    # Match colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
    matchColors: Optional[int] = None
    # Matching Tolerance [range 0..100].
    tolerance: Optional[float] = None
    # Matching Softness [range 0..100].
    softness: Optional[float] = None
    # Key Operation (0: Key Colors, 1: Keep Colors).
    keyOperation: Optional[int] = None

@dataclass
class CreateLinearWipeOptions:
    """Request to create the `Linear Wipe` Transition effect."""
    # Transition Completion [range 0..100].
    completion: Optional[float] = None
    # Wipe Angle.
    angle: Optional[float] = None
    # Feather [range 0..32000].
    feather: Optional[float] = None

@dataclass
class CreateLiquidParticlesOptions:
    """Request to create the `Liquid Particles` Simulation effect."""
    # Radius X [range 0..2000].
    radiusX: Optional[float] = None
    # Radius Y [range 0..2000].
    radiusY: Optional[float] = None
    # Producer.
    producer: Optional[Vector2] = None
    # Direction.
    direction: Optional[float] = None
    # Velocity [range -20..20].
    velocity: Optional[float] = None
    # Birth Rate [range 0..20].
    birthRate: Optional[float] = None
    # Longevity (sec) [range 0..100].
    longevity: Optional[float] = None
    # Gravity [range -20..20].
    gravity: Optional[float] = None
    # Resistance [range 0..20].
    resistance: Optional[float] = None
    # Extra [range 0..10].
    extra: Optional[float] = None
    # Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
    animation: Optional[int] = None
    # Blob Influence [range 0..400].
    blobInfluence: Optional[float] = None
    # Influence Map (0: Constant Blobs, 1: Blob In, 2: Blob Out, 3: Blob In & Out).
    influenceMap: Optional[int] = None
    # Blob Birth Size [range 0..10].
    blobBirthSize: Optional[float] = None
    # Blob Death Size [range 0..10].
    blobDeathSize: Optional[float] = None
    # Using (0: Effect Light, 1: Comp Lights).
    lightUsing: Optional[int] = None
    # Light Intensity [range 0..400].
    lightLightIntensity: Optional[float] = None
    # Light Color.
    lightLightColor: Optional[Color4] = None
    # Light Type (0: Distant Light, 1: Point Light).
    lightLightType: Optional[int] = None
    # Light Height [range -100..100].
    lightLightHeight: Optional[float] = None
    # Light Position.
    lightLightPosition: Optional[Vector2] = None
    # Light Direction.
    lightLightDirection: Optional[float] = None
    # Ambient [range -200..200].
    shadingAmbient: Optional[float] = None
    # Diffuse [range 0..200].
    shadingDiffuse: Optional[float] = None
    # Specular [range 0..200].
    shadingSpecular: Optional[float] = None
    # Roughness [range 0.001..1].
    shadingRoughness: Optional[float] = None
    # Metal [range 0..100].
    shadingMetal: Optional[float] = None
    # Material Opacity [range 0..100].
    shadingMaterialOpacity: Optional[float] = None

@dataclass
class CreateLiquifyOptions:
    """Request to create the `Liquify` Distort effect."""
    # Tool (0: Warp, 1: Turbulence, 2: Twirl Clockwise, 3: Twirl Counterclockwise, 4: Pucker, 5: Bloat, 6: Shift Pixels, 7: Reflection, 8: Clone, 9: Reconstruction, 10: Freeze, 11: Thaw).
    tool: Optional[int] = None
    # Brush Size [range 1..600].
    brushSize: Optional[float] = None
    # Brush Pressure [range 1..100].
    brushPressure: Optional[float] = None
    # Freeze Area Mask.
    freezeAreaMask: Optional[float] = None
    # Turbulent Jitter [range 1..100].
    turbulentJitter: Optional[float] = None
    # Reconstruction Mode (0: Revert, 1: Displace, 2: Amplitwist, 3: Affine).
    reconstructionMode: Optional[int] = None
    # View Freeze Area Mask.
    viewFreezeAreaMask: Optional[bool] = None
    # View Mesh.
    viewMesh: Optional[bool] = None
    # Mesh Size (0: Small, 1: Medium, 2: Large).
    meshSize: Optional[int] = None
    # Mesh Color.
    meshColor: Optional[Color4] = None
    # Distortion Mesh Offset.
    distortionMeshOffset: Optional[Vector2] = None
    # Distortion Percentage [range 0..200].
    distortionPercentage: Optional[float] = None
    # Distortion Display Quality (0: Draft, 1: Smooth).
    distortionDisplayQuality: Optional[int] = None

@dataclass
class CreateLumaKeyOptions:
    """Request to create the `Luma Key` Obsolete effect."""
    # Key Type (0: Key Out Brighter, 1: Key Out Darker, 2: Key Out Similar, 3: Key Out Dissimilar).
    keyType: Optional[int] = None
    # Threshold [range 0..255].
    threshold: Optional[float] = None
    # Tolerance [range 0..255].
    tolerance: Optional[float] = None
    # Edge Thin [range -5..5].
    edgeThin: Optional[float] = None
    # Edge Feather [range 0..100].
    edgeFeather: Optional[float] = None

@dataclass
class CreateLuminanceImageWipeOptions:
    """Request to create the `Luminance Image Wipe` Transition effect."""
    # Completion [range 0..100].
    completion: Optional[float] = None
    # Border Softness [range 0..100].
    borderSoftness: Optional[float] = None
    # Auto Softness.
    autoSoftness: Optional[bool] = None
    # Layer.
    layer: Optional[int] = None
    # Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Saturation).
    property: Optional[int] = None
    # Blur [range 0..200].
    blur: Optional[float] = None
    # Inverse Gradient.
    inverseGradient: Optional[bool] = None

@dataclass
class CreateMagnifyOptions:
    """Request to create the `Magnify` Distort effect."""
    # Shape (0: Circle, 1: Square).
    shape: Optional[int] = None
    # Center.
    center: Optional[Vector2] = None
    # Magnification [range 1..10000].
    magnification: Optional[float] = None
    # Link (0: None, 1: Size To Magnification, 2: Size & Feather To Magnification).
    link: Optional[int] = None
    # Size [range 0..4000].
    size: Optional[float] = None
    # Feather [range 0..4000].
    feather: Optional[float] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Scaling (0: Standard, 1: Soft, 2: Scatter).
    scaling: Optional[int] = None
    # Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
    blendingMode: Optional[int] = None
    # Resize Layer.
    resizeLayer: Optional[bool] = None

@dataclass
class CreateMatchGrainOptions:
    """Request to create the `Match Grain` Noise & Grain effect."""
    # Viewing Mode (0: Preview, 1: Noise Samples, 2: Compensation Samples, 3: Blending Matte, 4: Final Output).
    viewingMode: Optional[int] = None
    # Noise Source Layer.
    noiseSourceLayer: Optional[int] = None
    # Center.
    previewRegionCenter: Optional[Vector2] = None
    # Width [range 1..10000].
    previewRegionWidth: Optional[float] = None
    # Height [range 1..10000].
    previewRegionHeight: Optional[float] = None
    # Show Box.
    previewRegionShowBox: Optional[bool] = None
    # Box Color.
    previewRegionBoxColor: Optional[Color4] = None
    # Compensate for Existing Noise [range 0..100].
    compensateForExistingNoise: Optional[float] = None
    # Intensity [range 0..100].
    tweakingIntensity: Optional[float] = None
    # Size [range 0.05..100].
    tweakingSize: Optional[float] = None
    # Softness [range 0..100].
    tweakingSoftness: Optional[float] = None
    # Aspect Ratio [range 0.05..20].
    tweakingAspectRatio: Optional[float] = None
    # Red Intensity [range 0..10].
    tweakingChannelIntensitiesRedIntensity: Optional[float] = None
    # Green Intensity [range 0..10].
    tweakingChannelIntensitiesGreenIntensity: Optional[float] = None
    # Blue Intensity [range 0..10].
    tweakingChannelIntensitiesBlueIntensity: Optional[float] = None
    # Red Size [range 0..10].
    tweakingChannelSizeRedSize: Optional[float] = None
    # Green Size [range 0..10].
    tweakingChannelSizeGreenSize: Optional[float] = None
    # Blue Size [range 0..10].
    tweakingChannelSizeBlueSize: Optional[float] = None
    # Monochromatic.
    colorMonochromatic: Optional[bool] = None
    # Saturation [range 0..10].
    colorSaturation: Optional[float] = None
    # Tint Amount [range 0..1].
    colorTintAmount: Optional[float] = None
    # Tint Color.
    colorTintColor: Optional[Color4] = None
    # Red Balance [range 0..10].
    colorRedBalance: Optional[float] = None
    # Green Balance [range 0..10].
    colorGreenBalance: Optional[float] = None
    # Blue Balance [range 0..10].
    colorBlueBalance: Optional[float] = None
    # Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).
    applicationBlendingMode: Optional[int] = None
    # Shadows [range 0..10].
    applicationShadows: Optional[float] = None
    # Midtones [range 0..10].
    applicationMidtones: Optional[float] = None
    # Highlights [range 0..10].
    applicationHighlights: Optional[float] = None
    # Midpoint [range 0..1].
    applicationMidpoint: Optional[float] = None
    # Red Shadows [range 0..10].
    applicationChannelBalanceRedShadows: Optional[float] = None
    # Red Midtones [range 0..10].
    applicationChannelBalanceRedMidtones: Optional[float] = None
    # Red Highlights [range 0..10].
    applicationChannelBalanceRedHighlights: Optional[float] = None
    # Green Shadows [range 0..10].
    applicationChannelBalanceGreenShadows: Optional[float] = None
    # Green Midtones [range 0..10].
    applicationChannelBalanceGreenMidtones: Optional[float] = None
    # Green Highlights [range 0..10].
    applicationChannelBalanceGreenHighlights: Optional[float] = None
    # Blue Shadows [range 0..10].
    applicationChannelBalanceBlueShadows: Optional[float] = None
    # Blue Midtones [range 0..10].
    applicationChannelBalanceBlueMidtones: Optional[float] = None
    # Blue Highlights [range 0..10].
    applicationChannelBalanceBlueHighlights: Optional[float] = None
    # Source Frame [range -1..100000].
    samplingSourceFrame: Optional[float] = None
    # Number of Samples [range 1..500].
    samplingNumberOfSamples: Optional[float] = None
    # Sample Size [range 3..64].
    samplingSampleSize: Optional[float] = None
    # Sample Box Color.
    samplingSampleBoxColor: Optional[Color4] = None
    # Sampling Process (0: Automatic, 1: Manual).
    samplingSamplingProcess: Optional[int] = None
    # 1.
    samplingNoiseSamplePointsPoint1: Optional[Vector2] = None
    # 2.
    samplingNoiseSamplePointsPoint2: Optional[Vector2] = None
    # 3.
    samplingNoiseSamplePointsPoint3: Optional[Vector2] = None
    # 4.
    samplingNoiseSamplePointsPoint4: Optional[Vector2] = None
    # 5.
    samplingNoiseSamplePointsPoint5: Optional[Vector2] = None
    # 6.
    samplingNoiseSamplePointsPoint6: Optional[Vector2] = None
    # 7.
    samplingNoiseSamplePointsPoint7: Optional[Vector2] = None
    # 8.
    samplingNoiseSamplePointsPoint8: Optional[Vector2] = None
    # 9.
    samplingNoiseSamplePointsPoint9: Optional[Vector2] = None
    # 10.
    samplingNoiseSamplePointsPoint10: Optional[Vector2] = None
    # 1 [range 0..10].
    samplingIntensityIntensity1: Optional[float] = None
    # 2 [range 0..10].
    samplingIntensityIntensity2: Optional[float] = None
    # 3 [range 0..10].
    samplingIntensityIntensity3: Optional[float] = None
    # 4 [range 0..10].
    samplingIntensityIntensity4: Optional[float] = None
    # 5 [range 0..10].
    samplingIntensityIntensity5: Optional[float] = None
    # 6 [range 0..10].
    samplingIntensityIntensity6: Optional[float] = None
    # 7 [range 0..10].
    samplingIntensityIntensity7: Optional[float] = None
    # 8 [range 0..10].
    samplingIntensityIntensity8: Optional[float] = None
    # 9 [range 0..10].
    samplingIntensityIntensity9: Optional[float] = None
    # 10 [range 0..10].
    samplingIntensityIntensity10: Optional[float] = None
    # Animation Speed [range 0..100].
    animationAnimationSpeed: Optional[float] = None
    # Animate Smoothly.
    animationAnimateSmoothly: Optional[bool] = None
    # Random Seed [range 0..100000].
    animationRandomSeed: Optional[float] = None
    # Amount [range 0..100].
    blendWithOriginalAmount: Optional[float] = None
    # Combine Match and Mask Using (0: Add, 1: Multiply).
    blendWithOriginalCombineMatchAndMaskUsing: Optional[int] = None
    # Blur Matte [range 0..1000].
    blendWithOriginalBlurMatte: Optional[float] = None
    # Match Color Using (0: RGB, 1: Hue, 2: Chroma).
    blendWithOriginalColorMatchingMatchColorUsing: Optional[int] = None
    # Matching Color.
    blendWithOriginalColorMatchingMatchingColor: Optional[Color4] = None
    # Matching Tolerance [range 0..100].
    blendWithOriginalColorMatchingMatchingTolerance: Optional[float] = None
    # Matching Softness [range 0..100].
    blendWithOriginalColorMatchingMatchingSoftness: Optional[float] = None
    # Invert Match.
    blendWithOriginalColorMatchingInvertMatch: Optional[bool] = None
    # Mask Layer.
    blendWithOriginalMaskingLayerMaskLayer: Optional[int] = None
    # Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
    blendWithOriginalMaskingLayerMaskingMode: Optional[int] = None
    # If Mask Size Differs (0: Center, 1: Stretch to Fit).
    blendWithOriginalMaskingLayerIfMaskSizeDiffers: Optional[int] = None

@dataclass
class CreateMatteChokerOptions:
    """Request to create the `Matte Choker` Matte effect."""
    # Geometric Softness 1 [range 0..1000].
    geometricSoftness1: Optional[float] = None
    # Choke 1 [range -127..127].
    choke1: Optional[float] = None
    # Gray Level Softness 1 [range 0..100].
    grayLevelSoftness1: Optional[float] = None
    # Geometric Softness 2 [range 0..1000].
    geometricSoftness2: Optional[float] = None
    # Choke 2 [range -127..127].
    choke2: Optional[float] = None
    # Gray Level Softness 2 [range 0..100].
    grayLevelSoftness2: Optional[float] = None
    # Iterations [range 1..100].
    iterations: Optional[float] = None

@dataclass
class CreateMedianLegacyOptions:
    """Request to create the `Median (Legacy)` Noise & Grain effect."""
    # Radius [range 0..255].
    radius: Optional[float] = None
    # Operate On Alpha Channel.
    operateOnAlphaChannel: Optional[bool] = None

@dataclass
class CreateMedianOptions:
    """Request to create the `Median` Noise & Grain effect."""
    # Radius [range 0..255].
    radius: Optional[float] = None
    # Operate On Alpha Channel.
    operateOnAlpha: Optional[bool] = None

@dataclass
class CreateMeshWarpOptions:
    """Request to create the `Mesh Warp` Distort effect."""
    # Rows [range 1..31].
    rows: Optional[float] = None
    # Columns [range 1..31].
    columns: Optional[float] = None
    # Quality [range 1..10].
    quality: Optional[float] = None

@dataclass
class CreateMinimaxOptions:
    """Request to create the `Minimax` Channel effect."""
    # Operation (0: Minimum, 1: Maximum, 2: Minimum Then Maximum, 3: Maximum Then Minimum).
    operation: Optional[int] = None
    # Radius [range 0..500].
    radius: Optional[float] = None
    # Channel (0: Color, 1: Alpha, 2: Alpha and Color, 3: Red, 4: Green, 5: Blue).
    channel: Optional[int] = None
    # Direction (0: Horizontal & Vertical, 1: Just Horizontal, 2: Just Vertical).
    direction: Optional[int] = None
    # Don't Shrink Edges.
    dontShrinkEdges: Optional[bool] = None

@dataclass
class CreateMirrorOptions:
    """Request to create the `Mirror` Distort effect."""
    # Reflection Center.
    center: Optional[Vector2] = None
    # Reflection Angle.
    angle: Optional[float] = None

@dataclass
class CreateModulatorOptions:
    """Request to create the `Modulator` Audio effect."""
    # Modulation Type (0: Sine, 1: Triangle).
    modulationType: Optional[int] = None
    # Modulation Rate [range 0..100].
    modulationRate: Optional[float] = None
    # Modulation Depth [range 0..100].
    modulationDepth: Optional[float] = None
    # Amplitude Modulation [range 0..100].
    amplitudeModulation: Optional[float] = None

@dataclass
class CreateMosaicOptions:
    """Request to create the `Mosaic` Stylize effect."""
    # Horizontal Blocks [range 1..4000].
    horizontal: Optional[float] = None
    # Vertical Blocks [range 1..4000].
    vertical: Optional[float] = None
    # Sharp Colors.
    sharpColors: Optional[bool] = None

@dataclass
class CreateMotionTileOptions:
    """Request to create the `Motion Tile` Stylize effect."""
    # Tile Center.
    tileCenter: Optional[Vector2] = None
    # Tile Width [range 1..1000].
    tileWidth: Optional[float] = None
    # Tile Height [range 1..1000].
    tileHeight: Optional[float] = None
    # Output Width [range 1..1000].
    outputWidth: Optional[float] = None
    # Output Height [range 1..1000].
    outputHeight: Optional[float] = None
    # Mirror Edges.
    mirrorEdges: Optional[bool] = None
    # Phase.
    phase: Optional[float] = None
    # Horizontal Phase Shift.
    horizontalPhaseShift: Optional[bool] = None

@dataclass
class CreateMultiToneTintOptions:
    """Request to create the `Multi-Tone Tint` Color Correction effect."""
    # Tones (0: Duotone, 1: Tritone, 2: Pentone, 3: Solid).
    tones: Optional[int] = None
    # Highlights.
    highlights: Optional[Color4] = None
    # Brights.
    brights: Optional[Color4] = None
    # Midtones.
    midtones: Optional[Color4] = None
    # Darktones.
    darktones: Optional[Color4] = None
    # Shadows.
    shadows: Optional[Color4] = None
    # Blend w. Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateNoiseAlphaOptions:
    """Request to create the `Noise Alpha` Noise & Grain effect."""
    # Noise (0: Uniform Random, 1: Squared Random, 2: Uniform Animation, 3: Squared Animation).
    noise: Optional[int] = None
    # Amount [range 0..100].
    amount: Optional[float] = None
    # Original Alpha (0: Add, 1: Clamp, 2: Scale, 3: Edges).
    originalAlpha: Optional[int] = None
    # Overflow (0: Clip, 1: Wrap Back, 2: Wrap).
    overflow: Optional[int] = None
    # Random Seed [range 0..100000].
    randomSeed: Optional[float] = None
    # Noise Phase.
    noisePhase: Optional[float] = None
    # Cycle Noise.
    noiseOptionsCycleNoise: Optional[bool] = None
    # Cycle [range 1..100].
    noiseOptionsCycle: Optional[float] = None

@dataclass
class CreateNoiseHLSAutoOptions:
    """Request to create the `Noise HLS Auto` Noise & Grain effect."""
    # Noise (0: Uniform, 1: Squared, 2: Grain).
    noise: Optional[int] = None
    # Hue [range 0..1000].
    hue: Optional[float] = None
    # Lightness [range 0..1000].
    lightness: Optional[float] = None
    # Saturation [range 0..1000].
    saturation: Optional[float] = None
    # Grain Size [range 0..100].
    grainSize: Optional[float] = None
    # Noise Animation Speed [range 0..1000].
    noiseAnimationSpeed: Optional[float] = None

@dataclass
class CreateNoiseHLSOptions:
    """Request to create the `Noise HLS` Noise & Grain effect."""
    # Noise (0: Uniform, 1: Squared, 2: Grain).
    noise: Optional[int] = None
    # Hue [range 0..1000].
    hue: Optional[float] = None
    # Lightness [range 0..1000].
    lightness: Optional[float] = None
    # Saturation [range 0..1000].
    saturation: Optional[float] = None
    # Grain Size [range 0..100].
    grainSize: Optional[float] = None
    # Noise Phase.
    noisePhase: Optional[float] = None

@dataclass
class CreateNoiseOptions:
    """Request to create the `Noise` Noise & Grain effect."""
    # Amount of Noise [range 0..100].
    amount: Optional[float] = None
    # Use Color Noise.
    color: Optional[bool] = None
    # Clip Result Values.
    clip: Optional[bool] = None

@dataclass
class CreateNumbersOptions:
    """Request to create the `Numbers` Text effect."""
    # Type (0: Number, 1: Number [Leading Zeros], 2: Timecode [30], 3: Timecode [25], 4: Timecode [24], 5: Time, 6: Numerical Date, 7: Short Date, 8: Long Date, 9: Hexadecimal).
    formatType: Optional[int] = None
    # Random Values.
    formatRandomValues: Optional[bool] = None
    # Value/Offset/Random Max [range -30000..30000].
    formatValue: Optional[float] = None
    # Decimal Places [range 0..10].
    formatDecimalPlaces: Optional[float] = None
    # Current Time/Date.
    formatCurrentTimeDate: Optional[bool] = None
    # Position.
    fillAndStrokePosition: Optional[Vector2] = None
    # Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
    fillAndStrokeDisplayOptions: Optional[int] = None
    # Fill Color.
    fillAndStrokeFillColor: Optional[Color4] = None
    # Stroke Color.
    fillAndStrokeStrokeColor: Optional[Color4] = None
    # Stroke Width [range 0..50].
    fillAndStrokeStrokeWidth: Optional[float] = None
    # Size [range 0..512].
    size: Optional[float] = None
    # Tracking [range -100..100].
    tracking: Optional[float] = None
    # Proportional Spacing.
    proportionalSpacing: Optional[bool] = None
    # Composite On Original.
    compositeOnOriginal: Optional[bool] = None

@dataclass
class CreateOCIOCDLTransformOptions:
    """Request to create the `OCIO CDL Transform` Color Correction effect."""
    # File.
    file: Optional[str] = None
    # CCC ID.
    cccId: Optional[str] = None
    # Slope Red [range 0..100].
    slopeRed: Optional[float] = None
    # Slope Green [range 0..100].
    slopeGreen: Optional[float] = None
    # Slope Blue [range 0..100].
    slopeBlue: Optional[float] = None
    # Offset Red [range -100..100].
    offsetRed: Optional[float] = None
    # Offset Green [range -100..100].
    offsetGreen: Optional[float] = None
    # Offset Blue [range -100..100].
    offsetBlue: Optional[float] = None
    # Power Red [range 0..100].
    powerRed: Optional[float] = None
    # Power Green [range 0..100].
    powerGreen: Optional[float] = None
    # Power Blue [range 0..100].
    powerBlue: Optional[float] = None
    # Saturation [range 0..100].
    saturation: Optional[float] = None
    # Style (0: ASC CDL v1.2, 1: No Clamp).
    style: Optional[int] = None
    # Direction (0: Forward, 1: Inverse).
    direction: Optional[int] = None

@dataclass
class CreateOCIOColorSpaceTransformOptions:
    """Request to create the `OCIO Color Space Transform` Color Correction effect."""
    # Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
    config: Optional[int] = None
    # Config File (.ocio).
    configFile: Optional[str] = None
    # Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
    source: Optional[int] = None
    # Source (config name).
    sourceName: Optional[str] = None
    # Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
    destination: Optional[int] = None
    # Destination (config name).
    destinationName: Optional[str] = None
    # Direction (0: Forward, 1: Inverse).
    direction: Optional[int] = None

@dataclass
class CreateOCIODisplayTransformOptions:
    """Request to create the `OCIO Display Transform` Color Correction effect."""
    # Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
    config: Optional[int] = None
    # Config File (.ocio).
    configFile: Optional[str] = None
    # Input Color Space (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
    source: Optional[int] = None
    # Source (config name).
    sourceName: Optional[str] = None
    # Display Device (0: sRGB, 1: Rec.1886 Rec.709, 2: Display P3, 3: Rec.2100-PQ).
    display: Optional[int] = None
    # Display (config name).
    displayName: Optional[str] = None
    # View Transform (0: Standard, 1: Tone Mapped, 2: Raw).
    view: Optional[int] = None
    # View (config name).
    viewName: Optional[str] = None
    # Direction (0: Forward, 1: Inverse).
    direction: Optional[int] = None

@dataclass
class CreateOCIOFileTransformOptions:
    """Request to create the `OCIO File Transform` Color Correction effect."""
    # File.
    file: Optional[str] = None
    # CCC ID.
    cccId: Optional[str] = None
    # Interpolation (0: Nearest, 1: Linear, 2: Tetrahedral, 3: Best).
    interpolation: Optional[int] = None
    # Direction (0: Forward, 1: Inverse).
    direction: Optional[int] = None

@dataclass
class CreateOCIOLookTransformOptions:
    """Request to create the `OCIO Look Transform` Color Correction effect."""
    # Configuration (0: Built-in (EffectCraft minimal)).
    config: Optional[int] = None
    # Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
    source: Optional[int] = None
    # Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
    destination: Optional[int] = None
    # Look (0: None, 1: Warm, 2: Cool, 3: High Contrast, 4: Low Contrast, 5: Desaturated, 6: Vivid).
    look: Optional[int] = None
    # Looks.
    looks: Optional[str] = None
    # Direction (0: Forward, 1: Inverse).
    direction: Optional[int] = None

@dataclass
class CreateObjectMatteOptions:
    """Request to create the `Object Matte` Matte effect."""
    # Object Point.
    objectPoint: Optional[Vector2] = None
    # Use Box.
    useBox: Optional[bool] = None
    # Box Top Left.
    boxTopLeft: Optional[Vector2] = None
    # Box Bottom Right.
    boxBottomRight: Optional[Vector2] = None
    # Track Object.
    objectTrackingTrackObject: Optional[bool] = None
    # Reference Frame.
    objectTrackingReferenceFrame: Optional[float] = None
    # Frames Before [range 0..600].
    objectTrackingFramesBefore: Optional[float] = None
    # Frames After [range 0..600].
    objectTrackingFramesAfter: Optional[float] = None
    # Feather [range 0..100].
    objectMatteFeather: Optional[float] = None
    # Contrast [range 0..100].
    objectMatteContrast: Optional[float] = None
    # Shift Edge [range -100..100].
    objectMatteShiftEdge: Optional[float] = None
    # Invert.
    invert: Optional[bool] = None
    # View (0: Final Output, 1: Matte).
    view: Optional[int] = None

@dataclass
class CreateOffsetOptions:
    """Request to create the `Offset` Distort effect."""
    # Shift Center To.
    shift: Optional[Vector2] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateOpticsCompensationOptions:
    """Request to create the `Optics Compensation` Distort effect."""
    # Field Of View (FOV) [range 0..180].
    fieldOfView: Optional[float] = None
    # Reverse Lens Distortion.
    reverseLensDistortion: Optional[bool] = None
    # FOV Orientation (0: Horizontal, 1: Vertical, 2: Diagonal).
    fovOrientation: Optional[int] = None
    # View Center.
    viewCenter: Optional[Vector2] = None
    # Optimal Pixels (Invalidates Resize).
    optimalPixels: Optional[bool] = None
    # Resize (0: Off, 1: Max 2X, 2: Max 4X, 3: Unlimited).
    resize: Optional[int] = None

@dataclass
class CreateOrganicDisplacementOptions:
    """Request to create the `Organic Displacement` Distort effect."""
    # Blob Layer.
    blobLayer: Optional[int] = None
    # Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
    property: Optional[int] = None
    # Softness [range 0..500].
    softness: Optional[float] = None
    # Cut Away [range 0..100].
    cutAway: Optional[float] = None
    # Using (0: Effect Light, 1: AE Lights).
    using: Optional[int] = None
    # Light Intensity [range 0..1000].
    lightIntensity: Optional[float] = None
    # Light Color.
    lightColor: Optional[Color4] = None
    # Light Type (0: Distant Light, 1: Point Light).
    lightType: Optional[int] = None
    # Light Height [range 0..100].
    lightHeight: Optional[float] = None
    # Light Position.
    lightPosition: Optional[Vector2] = None
    # Light Direction.
    lightDirection: Optional[float] = None
    # Ambient [range 0..200].
    ambient: Optional[float] = None
    # Diffuse [range 0..200].
    diffuse: Optional[float] = None
    # Specular [range 0..200].
    specular: Optional[float] = None
    # Roughness [range 0.001..1].
    roughness: Optional[float] = None
    # Metal [range 0..100].
    metal: Optional[float] = None

@dataclass
class CreateOutOfRangeDisplayOptions:
    """Request to create the `Out-of-Range Display` Utility effect."""
    # Channel (0: Max RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha, 5: Luminance).
    channel: Optional[int] = None
    # Highlight Color.
    highlightColor: Optional[Color4] = None

@dataclass
class CreatePSArbitraryMapOptions:
    """Request to create the `PS Arbitrary Map` Color Correction effect."""
    # Phase [range -1000..1000].
    phase: Optional[float] = None
    # Apply Phase Map To Alpha.
    applyPhaseMapToAlpha: Optional[bool] = None

@dataclass
class CreatePageCurlOptions:
    """Request to create the `Page Curl` Distort effect."""
    # Controls (0: Classic UI, 1: Top Left Corner, 2: Top Right Corner, 3: Bottom Left Corner, 4: Bottom Right Corner).
    controls: Optional[int] = None
    # Fold Position.
    foldPosition: Optional[Vector2] = None
    # Fold Direction.
    foldDirection: Optional[float] = None
    # Fold Radius [range 0..1000].
    foldRadius: Optional[float] = None
    # Light Direction.
    lightDirection: Optional[float] = None
    # Render (0: Front & Back Page, 1: Back Page, 2: Front Page).
    render: Optional[int] = None
    # Back Page.
    backPage: Optional[int] = None
    # Back Opacity [range 0..100].
    backPageOpacity: Optional[float] = None
    # Paper Color.
    paperColor: Optional[Color4] = None

@dataclass
class CreatePaintBeadsOptions:
    """Request to create the `Paint Beads` Generate effect."""
    # Brush Position.
    brushPosition: Optional[Vector2] = None
    # Stroke Width [range 0..500].
    strokeWidth: Optional[float] = None
    # Density [range 0..32].
    density: Optional[float] = None
    # Time Span (sec) [range 0..60].
    timeSpan: Optional[float] = None
    # Reflection.
    reflection: Optional[float] = None
    # Strength [range 0..100].
    strength: Optional[float] = None
    # Style (0: Over Layer, 1: Glue Only).
    style: Optional[int] = None
    # Wobble Width [range 0..1000].
    wobbleWidth: Optional[float] = None
    # Wobble Height [range 0..1000].
    wobbleHeight: Optional[float] = None
    # Wobble Speed [range -100..100].
    wobbleSpeed: Optional[float] = None
    # Using (0: Effect Light, 1: AE Lights).
    lightUsing: Optional[int] = None
    # Light Intensity [range 0..1000].
    lightLightIntensity: Optional[float] = None
    # Light Color.
    lightLightColor: Optional[Color4] = None
    # Light Type (0: Distant Light, 1: Point Light).
    lightLightType: Optional[int] = None
    # Light Height [range -100..100].
    lightLightHeight: Optional[float] = None
    # Light Position.
    lightLightPosition: Optional[Vector2] = None
    # Light Direction.
    lightLightDirection: Optional[float] = None
    # Ambient [range 0..200].
    shadingAmbient: Optional[float] = None
    # Diffuse [range 0..200].
    shadingDiffuse: Optional[float] = None
    # Specular [range 0..200].
    shadingSpecular: Optional[float] = None
    # Roughness [range 0.001..1].
    shadingRoughness: Optional[float] = None
    # Metal [range 0..100].
    shadingMetal: Optional[float] = None

@dataclass
class CreatePaintBucketOptions:
    """Request to create the `Paint Bucket` Generate effect."""
    # Fill Point.
    fillPoint: Optional[Vector2] = None
    # Fill Selector (0: Color & Alpha, 1: Straight Color, 2: Transparency, 3: Opacity, 4: Alpha Channel).
    fillSelector: Optional[int] = None
    # Tolerance [range 0..255].
    tolerance: Optional[float] = None
    # View Threshold.
    viewThreshold: Optional[bool] = None
    # Stroke (0: Antialias, 1: Feather, 2: Spread, 3: Choke, 4: Stroke).
    stroke: Optional[int] = None
    # Feather Softness [range 0..100].
    featherSoftness: Optional[float] = None
    # Spread Radius [range 0..100].
    spreadRadius: Optional[float] = None
    # Stroke Width [range 0..100].
    strokeWidth: Optional[float] = None
    # Invert Fill.
    invertFill: Optional[bool] = None
    # Color.
    color: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Hue, 5: Saturation, 6: Color, 7: Luminosity, 8: Behind, 9: Fill Only).
    blendingMode: Optional[int] = None

@dataclass
class CreatePaintOptions:
    """Request to create the `Paint` Paint effect."""
    # Paint on Transparent.
    onTransparent: Optional[bool] = None

@dataclass
class CreatePaletteMapOptions:
    """Request to create the `Palette Map` Stylize effect."""
    # Flow Layer.
    flowLayer: Optional[int] = None
    # Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Hue, 7: Saturation).
    property: Optional[int] = None
    # Smoothness [range 0..200].
    smoothness: Optional[float] = None
    # Sample A.
    sampleA: Optional[Vector2] = None
    # Sample B.
    sampleB: Optional[Vector2] = None
    # Phase.
    phase: Optional[float] = None
    # Color Loop (0: 1x, 1: 2x, 2: 3x, 3: 4x).
    colorLoop: Optional[int] = None

@dataclass
class CreateParametricEQOptions:
    """Request to create the `Parametric EQ` Audio effect."""
    # Band 1 Enabled.
    band1Enable: Optional[bool] = None
    # Band 1 Frequency [range 20..20000].
    band1Frequency: Optional[float] = None
    # Band 1 Bandwidth [range 1..100].
    band1Bandwidth: Optional[float] = None
    # Band 1 Boost/Cut [range -24..24].
    band1BoostCut: Optional[float] = None
    # Band 2 Enabled.
    band2Enable: Optional[bool] = None
    # Band 2 Frequency [range 20..20000].
    band2Frequency: Optional[float] = None
    # Band 2 Bandwidth [range 1..100].
    band2Bandwidth: Optional[float] = None
    # Band 2 Boost/Cut [range -24..24].
    band2BoostCut: Optional[float] = None
    # Band 3 Enabled.
    band3Enable: Optional[bool] = None
    # Band 3 Frequency [range 20..20000].
    band3Frequency: Optional[float] = None
    # Band 3 Bandwidth [range 1..100].
    band3Bandwidth: Optional[float] = None
    # Band 3 Boost/Cut [range -24..24].
    band3BoostCut: Optional[float] = None

@dataclass
class CreateParticleEmitter2DOptions:
    """Request to create the `Particle Emitter 2D` Simulation effect."""
    # Birth Rate [range 0..100].
    birthRate: Optional[float] = None
    # Longevity (sec) [range 0..100].
    longevity: Optional[float] = None
    # Position.
    producerPosition: Optional[Vector2] = None
    # Radius X [range 0..2000].
    producerRadiusX: Optional[float] = None
    # Radius Y [range 0..2000].
    producerRadiusY: Optional[float] = None
    # Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
    physicsAnimation: Optional[int] = None
    # Velocity [range -20..20].
    physicsVelocity: Optional[float] = None
    # Inherit Velocity % [range -100..100].
    physicsInheritVelocity: Optional[float] = None
    # Gravity [range -20..20].
    physicsGravity: Optional[float] = None
    # Resistance [range 0..20].
    physicsResistance: Optional[float] = None
    # Direction.
    physicsDirection: Optional[float] = None
    # Extra [range 0..10].
    physicsExtra: Optional[float] = None
    # Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).
    particleParticleType: Optional[int] = None
    # Birth Size [range 0..20].
    particleBirthSize: Optional[float] = None
    # Death Size [range 0..20].
    particleDeathSize: Optional[float] = None
    # Size Variation [range 0..100].
    particleSizeVariation: Optional[float] = None
    # Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).
    particleOpacityMap: Optional[int] = None
    # Max Opacity [range 0..100].
    particleMaxOpacity: Optional[float] = None
    # Source Alpha Inheritance.
    particleSourceAlphaInheritance: Optional[bool] = None
    # Color Map (0: Birth to Death, 1: Origin to Death, 2: Origin Constant).
    particleColorMap: Optional[int] = None
    # Birth Color.
    particleBirthColor: Optional[Color4] = None
    # Death Color.
    particleDeathColor: Optional[Color4] = None
    # Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).
    particleTransferMode: Optional[int] = None
    # Random Seed [range 0..10000].
    randomSeed: Optional[float] = None

@dataclass
class CreateParticleEmitter3DOptions:
    """Request to create the `Particle Emitter 3D` Simulation effect."""
    # Birth Rate [range 0..100].
    birthRate: Optional[float] = None
    # Longevity (sec) [range 0..100].
    longevity: Optional[float] = None
    # Position X [range -10..10].
    producerProducerX: Optional[float] = None
    # Position Y [range -10..10].
    producerProducerY: Optional[float] = None
    # Position Z [range -10..10].
    producerProducerZ: Optional[float] = None
    # Radius X [range 0..10].
    producerRadiusX: Optional[float] = None
    # Radius Y [range 0..10].
    producerRadiusY: Optional[float] = None
    # Radius Z [range 0..10].
    producerRadiusZ: Optional[float] = None
    # Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
    physicsAnimation: Optional[int] = None
    # Velocity [range -10..10].
    physicsVelocity: Optional[float] = None
    # Inherit Velocity % [range -100..100].
    physicsInheritVelocity: Optional[float] = None
    # Gravity [range -10..10].
    physicsGravity: Optional[float] = None
    # Resistance [range 0..20].
    physicsResistance: Optional[float] = None
    # Extra [range 0..10].
    physicsExtra: Optional[float] = None
    # Extra Angle.
    physicsExtraAngle: Optional[float] = None
    # Floor Position [range -10..10].
    physicsFloorFloorPosition: Optional[float] = None
    # Particle Visibility (0: All, 1: Above Floor, 2: Below Floor).
    physicsFloorParticleVisibility: Optional[int] = None
    # Render Animation.
    physicsFloorRenderAnimation: Optional[bool] = None
    # Floor Action (0: None, 1: Bounce, 2: Stick).
    physicsFloorFloorAction: Optional[int] = None
    # Bounciness [range 0..200].
    physicsFloorBounciness: Optional[float] = None
    # Random Bounciness [range 0..100].
    physicsFloorRandomBounciness: Optional[float] = None
    # Bounce Spread [range 0..100].
    physicsFloorBounceSpread: Optional[float] = None
    # Axis X [range -1..1].
    physicsDirectionAxisAxisX: Optional[float] = None
    # Axis Y [range -1..1].
    physicsDirectionAxisAxisY: Optional[float] = None
    # Axis Z [range -1..1].
    physicsDirectionAxisAxisZ: Optional[float] = None
    # Gravity X [range -1..1].
    physicsGravityVectorGravityX: Optional[float] = None
    # Gravity Y [range -1..1].
    physicsGravityVectorGravityY: Optional[float] = None
    # Gravity Z [range -1..1].
    physicsGravityVectorGravityZ: Optional[float] = None
    # Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).
    particleParticleType: Optional[int] = None
    # Texture Layer.
    particleTextureTextureLayer: Optional[int] = None
    # Scatter [range 0..100].
    particleTextureScatter: Optional[float] = None
    # Texture Time (0: Current, 1: Birth).
    particleTextureTextureTime: Optional[int] = None
    # Align To Direction.
    particleTextureAlignToDirection: Optional[bool] = None
    # Rotation Speed (°/s) [range -3600..3600].
    particleRotationSpeed: Optional[float] = None
    # Initial Rotation.
    particleRotationInitial: Optional[float] = None
    # Random Initial Rotation [range 0..360].
    particleRotationInitialVariation: Optional[float] = None
    # Random Rotation Speed [range 0..100].
    particleRotationSpeedVariation: Optional[float] = None
    # Rotation Axis (0: Z Axis, 1: X Axis, 2: Y Axis, 3: Random Axis).
    particleRotationAxis: Optional[int] = None
    # Birth Size [range 0..10].
    particleBirthSize: Optional[float] = None
    # Death Size [range 0..10].
    particleDeathSize: Optional[float] = None
    # Size Variation [range 0..100].
    particleSizeVariation: Optional[float] = None
    # Max Opacity [range 0..100].
    particleMaxOpacity: Optional[float] = None
    # Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).
    particleOpacityMap: Optional[int] = None
    # Color Map (0: Birth to Death, 1: Custom).
    particleColorMap: Optional[int] = None
    # Birth Color.
    particleBirthColor: Optional[Color4] = None
    # Death Color.
    particleDeathColor: Optional[Color4] = None
    # Color At Birth.
    particleCustomColorMapColorAtBirth: Optional[Color4] = None
    # Color At 25%.
    particleCustomColorMapColorAt25: Optional[Color4] = None
    # Color At 50%.
    particleCustomColorMapColorAt50: Optional[Color4] = None
    # Color At 75%.
    particleCustomColorMapColorAt75: Optional[Color4] = None
    # Color At Death.
    particleCustomColorMapColorAtDeath: Optional[Color4] = None
    # Volume Shade (approx.) [range 0..100].
    particleVolumeShade: Optional[float] = None
    # Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).
    particleTransferMode: Optional[int] = None
    # Distance [range 0..100].
    extrasEffectCameraDistance: Optional[float] = None
    # Rotation X.
    extrasEffectCameraRotationX: Optional[float] = None
    # Rotation Y.
    extrasEffectCameraRotationY: Optional[float] = None
    # Rotation Z.
    extrasEffectCameraRotationZ: Optional[float] = None
    # FOV [range 1..179].
    extrasEffectCameraFov: Optional[float] = None
    # Type (0: None, 1: Fade, 2: Fog).
    extrasDepthCueType: Optional[int] = None
    # Distance [range 0.01..100].
    extrasDepthCueDistance: Optional[float] = None
    # Fog Color.
    extrasDepthCueFogColor: Optional[Color4] = None
    # Light X [range -1..1].
    extrasLightDirectionLightX: Optional[float] = None
    # Light Y [range -1..1].
    extrasLightDirectionLightY: Optional[float] = None
    # Light Z [range -1..1].
    extrasLightDirectionLightZ: Optional[float] = None
    # Hold Particle Release.
    extrasHoldParticleRelease: Optional[bool] = None
    # Composite With Original.
    extrasCompositeWithOriginal: Optional[bool] = None
    # Random Seed [range 0..10000].
    extrasRandomSeed: Optional[float] = None

@dataclass
class CreateParticlePlaygroundOptions:
    """Request to create the `Particle Playground` Simulation effect."""
    # Cannon Text.
    optionsCannonText: Optional[str] = None
    # Grid Text.
    optionsGridText: Optional[str] = None
    # Auto-Orient Rotation.
    optionsAutoOrientRotation: Optional[bool] = None
    # Position.
    cannonCannonPosition: Optional[Vector2] = None
    # Barrel Radius [range -1000..1000].
    cannonBarrelRadius: Optional[float] = None
    # Particles Per Second [range 0..5000].
    cannonParticlesPerSecond: Optional[float] = None
    # Direction.
    cannonBarrelAngle: Optional[float] = None
    # Direction Random Spread [range 0..3600].
    cannonDirectionRandomSpread: Optional[float] = None
    # Velocity [range 0..10000].
    cannonVelocity: Optional[float] = None
    # Velocity Random Spread [range 0..5000].
    cannonVelocityRandomSpread: Optional[float] = None
    # Color.
    cannonCannonColor: Optional[Color4] = None
    # Particle Radius [range 0..500].
    cannonCannonParticleRadius: Optional[float] = None
    # Position.
    gridGridPosition: Optional[Vector2] = None
    # Width [range 0..20000].
    gridGridWidth: Optional[float] = None
    # Height [range 0..20000].
    gridGridHeight: Optional[float] = None
    # Particles Across [range 0..1000].
    gridParticlesAcross: Optional[float] = None
    # Particles Down [range 0..1000].
    gridParticlesDown: Optional[float] = None
    # Color.
    gridGridColor: Optional[Color4] = None
    # Particle Radius [range 0..500].
    gridGridParticleRadius: Optional[float] = None
    # Explode Layer.
    layerExploderExplodeLayer: Optional[int] = None
    # Radius of New Particles [range 0..500].
    layerExploderRadiusOfNewParticles: Optional[float] = None
    # Velocity Dispersion [range 0..5000].
    layerExploderVelocityDispersion: Optional[float] = None
    # Radius of New Particles [range 0..500].
    particleExploderRadiusOfNewParticles: Optional[float] = None
    # Velocity Dispersion [range 0..5000].
    particleExploderVelocityDispersion: Optional[float] = None
    # Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
    particleExploderAffectsParticlesFrom: Optional[int] = None
    # Selection Map.
    particleExploderAffectsSelectionMap: Optional[int] = None
    # Characters.
    particleExploderAffectsCharacters: Optional[str] = None
    # Older/Younger than [range -1000..1000].
    particleExploderAffectsOlderYoungerThan: Optional[float] = None
    # Age Feather [range 0..1000].
    particleExploderAffectsAgeFeather: Optional[float] = None
    # Use Layer.
    layerMapLayerMapLayer: Optional[int] = None
    # Time Offset Type (0: Relative, 1: Absolute, 2: Relative Random, 3: Absolute Random).
    layerMapTimeOffsetType: Optional[int] = None
    # Time Offset [range -1000..1000].
    layerMapTimeOffset: Optional[float] = None
    # Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
    layerMapAffectsParticlesFrom: Optional[int] = None
    # Selection Map.
    layerMapAffectsSelectionMap: Optional[int] = None
    # Characters.
    layerMapAffectsCharacters: Optional[str] = None
    # Older/Younger than [range -1000..1000].
    layerMapAffectsOlderYoungerThan: Optional[float] = None
    # Age Feather [range 0..1000].
    layerMapAffectsAgeFeather: Optional[float] = None
    # Force [range 0..10000].
    gravityGravityForce: Optional[float] = None
    # Force Random Spread [range 0..1000].
    gravityGravityForceRandomSpread: Optional[float] = None
    # Direction.
    gravityGravityDirection: Optional[float] = None
    # Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
    gravityAffectsParticlesFrom: Optional[int] = None
    # Selection Map.
    gravityAffectsSelectionMap: Optional[int] = None
    # Characters.
    gravityAffectsCharacters: Optional[str] = None
    # Older/Younger than [range -1000..1000].
    gravityAffectsOlderYoungerThan: Optional[float] = None
    # Age Feather [range 0..1000].
    gravityAffectsAgeFeather: Optional[float] = None
    # Force [range -100..100].
    repelRepelForce: Optional[float] = None
    # Force Radius [range 0..1000].
    repelRepelForceRadius: Optional[float] = None
    # Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
    repelRepellerParticlesFrom: Optional[int] = None
    # Selection Map.
    repelRepellerSelectionMap: Optional[int] = None
    # Characters.
    repelRepellerCharacters: Optional[str] = None
    # Older/Younger than [range -1000..1000].
    repelRepellerOlderYoungerThan: Optional[float] = None
    # Age Feather [range 0..1000].
    repelRepellerAgeFeather: Optional[float] = None
    # Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
    repelAffectsParticlesFrom: Optional[int] = None
    # Selection Map.
    repelAffectsSelectionMap: Optional[int] = None
    # Characters.
    repelAffectsCharacters: Optional[str] = None
    # Older/Younger than [range -1000..1000].
    repelAffectsOlderYoungerThan: Optional[float] = None
    # Age Feather [range 0..1000].
    repelAffectsAgeFeather: Optional[float] = None
    # Boundary.
    wallWallBoundary: Optional[float] = None
    # Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
    wallAffectsParticlesFrom: Optional[int] = None
    # Selection Map.
    wallAffectsSelectionMap: Optional[int] = None
    # Characters.
    wallAffectsCharacters: Optional[str] = None
    # Older/Younger than [range -1000..1000].
    wallAffectsOlderYoungerThan: Optional[float] = None
    # Age Feather [range 0..1000].
    wallAffectsAgeFeather: Optional[float] = None
    # Use Layer As Map.
    persistentPropertyMapperUseLayerAsMap: Optional[int] = None
    # Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
    persistentPropertyMapperMapRedTo: Optional[int] = None
    # Min [range -10000..10000].
    persistentPropertyMapperRedMin: Optional[float] = None
    # Max [range -10000..10000].
    persistentPropertyMapperRedMax: Optional[float] = None
    # Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
    persistentPropertyMapperMapGreenTo: Optional[int] = None
    # Min [range -10000..10000].
    persistentPropertyMapperGreenMin: Optional[float] = None
    # Max [range -10000..10000].
    persistentPropertyMapperGreenMax: Optional[float] = None
    # Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
    persistentPropertyMapperMapBlueTo: Optional[int] = None
    # Min [range -10000..10000].
    persistentPropertyMapperBlueMin: Optional[float] = None
    # Max [range -10000..10000].
    persistentPropertyMapperBlueMax: Optional[float] = None
    # Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
    persistentPropertyMapperAffectsParticlesFrom: Optional[int] = None
    # Selection Map.
    persistentPropertyMapperAffectsSelectionMap: Optional[int] = None
    # Characters.
    persistentPropertyMapperAffectsCharacters: Optional[str] = None
    # Older/Younger than [range -1000..1000].
    persistentPropertyMapperAffectsOlderYoungerThan: Optional[float] = None
    # Age Feather [range 0..1000].
    persistentPropertyMapperAffectsAgeFeather: Optional[float] = None
    # Use Layer As Map.
    ephemeralPropertyMapperUseLayerAsMap: Optional[int] = None
    # Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
    ephemeralPropertyMapperMapRedTo: Optional[int] = None
    # Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
    ephemeralPropertyMapperRedOperator: Optional[int] = None
    # Min [range -10000..10000].
    ephemeralPropertyMapperRedMin: Optional[float] = None
    # Max [range -10000..10000].
    ephemeralPropertyMapperRedMax: Optional[float] = None
    # Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
    ephemeralPropertyMapperMapGreenTo: Optional[int] = None
    # Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
    ephemeralPropertyMapperGreenOperator: Optional[int] = None
    # Min [range -10000..10000].
    ephemeralPropertyMapperGreenMin: Optional[float] = None
    # Max [range -10000..10000].
    ephemeralPropertyMapperGreenMax: Optional[float] = None
    # Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
    ephemeralPropertyMapperMapBlueTo: Optional[int] = None
    # Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
    ephemeralPropertyMapperBlueOperator: Optional[int] = None
    # Min [range -10000..10000].
    ephemeralPropertyMapperBlueMin: Optional[float] = None
    # Max [range -10000..10000].
    ephemeralPropertyMapperBlueMax: Optional[float] = None
    # Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
    ephemeralPropertyMapperAffectsParticlesFrom: Optional[int] = None
    # Selection Map.
    ephemeralPropertyMapperAffectsSelectionMap: Optional[int] = None
    # Characters.
    ephemeralPropertyMapperAffectsCharacters: Optional[str] = None
    # Older/Younger than [range -1000..1000].
    ephemeralPropertyMapperAffectsOlderYoungerThan: Optional[float] = None
    # Age Feather [range 0..1000].
    ephemeralPropertyMapperAffectsAgeFeather: Optional[float] = None
    # Random Seed [range 0..10000].
    randomSeed: Optional[float] = None

@dataclass
class CreatePathTextOptions:
    """Request to create the `Path Text` Obsolete effect."""
    # Text.
    text: Optional[str] = None
    # Shape Type (0: Bezier, 1: Circle, 2: Loop, 3: Line).
    pathOptionsShapeType: Optional[int] = None
    # Tangent 1/Circle Point.
    pathOptionsControlPointsTangent1: Optional[Vector2] = None
    # Vertex 1/Circle Center.
    pathOptionsControlPointsVertex1: Optional[Vector2] = None
    # Tangent 2.
    pathOptionsControlPointsTangent2: Optional[Vector2] = None
    # Vertex 2/Line Right.
    pathOptionsControlPointsVertex2: Optional[Vector2] = None
    # Custom Path [range 0..32].
    pathOptionsCustomPath: Optional[float] = None
    # Reverse Path.
    pathOptionsReversePath: Optional[bool] = None
    # Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
    fillAndStrokeDisplayOptions: Optional[int] = None
    # Fill Color.
    fillAndStrokeFillColor: Optional[Color4] = None
    # Stroke Color.
    fillAndStrokeStrokeColor: Optional[Color4] = None
    # Stroke Width [range 0..50].
    fillAndStrokeStrokeWidth: Optional[float] = None
    # Size [range 0..512].
    characterSize: Optional[float] = None
    # Tracking [range -100..100].
    characterTracking: Optional[float] = None
    # Kerning.
    characterKerning: Optional[str] = None
    # Character Rotation.
    characterOrientationCharacterRotation: Optional[float] = None
    # Character Shear [range -70..70].
    characterOrientationCharacterShear: Optional[float] = None
    # Horizontal Shear [range -70..70].
    characterHorizontalShear: Optional[float] = None
    # Horizontal Scale [range 1..1000].
    characterHorizontalScale: Optional[float] = None
    # Vertical Scale [range 1..1000].
    characterVerticalScale: Optional[float] = None
    # Alignment (0: Left, 1: Right, 2: Center, 3: Force).
    paragraphAlignment: Optional[int] = None
    # Left Margin [range -10000..10000].
    paragraphLeftMargin: Optional[float] = None
    # Right Margin [range -10000..10000].
    paragraphRightMargin: Optional[float] = None
    # Line Spacing [range -1000..1000].
    paragraphLineSpacing: Optional[float] = None
    # Baseline Shift [range -1000..1000].
    paragraphBaselineShift: Optional[float] = None
    # Visible Characters [range 0..1024].
    advancedVisibleCharacters: Optional[float] = None
    # Fade Time [range 0..100].
    advancedFadeTime: Optional[float] = None
    # Baseline Jitter Max [range 0..1000].
    advancedJitterSettingsBaselineJitterMax: Optional[float] = None
    # Kerning Jitter Max [range 0..1000].
    advancedJitterSettingsKerningJitterMax: Optional[float] = None
    # Rotation Jitter Max [range 0..360].
    advancedJitterSettingsRotationJitterMax: Optional[float] = None
    # Scale Jitter Max [range 0..1000].
    advancedJitterSettingsScaleJitterMax: Optional[float] = None
    # Composite On Original.
    compositeOnOriginal: Optional[bool] = None

@dataclass
class CreatePerspectivePinOptions:
    """Request to create the `Perspective Pin` Distort effect."""
    # Top Left.
    topLeft: Optional[Vector2] = None
    # Top Right.
    topRight: Optional[Vector2] = None
    # Bottom Left.
    bottomLeft: Optional[Vector2] = None
    # Bottom Right.
    bottomRight: Optional[Vector2] = None
    # Perspective [range 0..100].
    perspective: Optional[float] = None
    # Unstretch.
    unstretch: Optional[bool] = None
    # Top [range -200..1000].
    expandTop: Optional[float] = None
    # Left [range -200..1000].
    expandLeft: Optional[float] = None
    # Right [range -200..1000].
    expandRight: Optional[float] = None
    # Bottom [range -200..1000].
    expandBottom: Optional[float] = None

@dataclass
class CreatePhotoFilterOptions:
    """Request to create the `Photo Filter` Color Correction effect."""
    # Filter (0: Warming Filter (85), 1: Warming Filter (LBA), 2: Warming Filter (81), 3: Cooling Filter (80), 4: Cooling Filter (LBB), 5: Cooling Filter (82), 6: Red, 7: Orange, 8: Yellow, 9: Green, 10: Cyan, 11: Blue, 12: Violet, 13: Magenta, 14: Sepia, 15: Deep Red, 16: Deep Blue, 17: Deep Emerald, 18: Deep Yellow, 19: Underwater, 20: Custom).
    filter: Optional[int] = None
    # Color.
    color: Optional[Color4] = None
    # Density [range 0..100].
    density: Optional[float] = None
    # Preserve Luminosity.
    preserveLuminosity: Optional[bool] = None

@dataclass
class CreatePixelMotionBlurOptions:
    """Request to create the `Pixel Motion Blur` Time effect."""
    # Shutter Control (0: Automatic, 1: Manual).
    shutterControl: Optional[int] = None
    # Shutter Angle [range 0..720].
    shutterAngle: Optional[float] = None
    # Shutter Samples [range 1..64].
    shutterSamples: Optional[float] = None
    # Vector Detail [range 0..100].
    vectorDetail: Optional[float] = None

@dataclass
class CreatePixelScatterOptions:
    """Request to create the `Pixel Scatter` Simulation effect."""
    # Scatter [range 0..1000].
    scatter: Optional[float] = None
    # Right Twist.
    rightTwist: Optional[float] = None
    # Left Twist.
    leftTwist: Optional[float] = None
    # Transfer Mode (0: Composite, 1: Add).
    transferMode: Optional[int] = None

@dataclass
class CreatePixelShatterOptions:
    """Request to create the `Pixel Shatter` Simulation effect."""
    # Force [range -1000..1000].
    force: Optional[float] = None
    # Gravity [range -20..20].
    gravity: Optional[float] = None
    # Spinning.
    spinning: Optional[float] = None
    # Force Center.
    forceCenter: Optional[Vector2] = None
    # Direction Randomness [range 0..100].
    directionRandomness: Optional[float] = None
    # Speed Randomness [range 0..100].
    speedRandomness: Optional[float] = None
    # Grid Spacing [range 1..500].
    gridSpacing: Optional[float] = None
    # Object (0: Polygon, 1: Textured Polygon, 2: Square, 3: Textured Square).
    object: Optional[int] = None
    # Enable Depth Sort.
    enableDepthSort: Optional[bool] = None
    # Start Time (sec) [range -1000..1000].
    startTime: Optional[float] = None

@dataclass
class CreatePlasticShadingOptions:
    """Request to create the `Plastic Shading` Stylize effect."""
    # Bump Layer.
    bumpLayer: Optional[int] = None
    # Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).
    property: Optional[int] = None
    # Softness [range 0..200].
    softness: Optional[float] = None
    # Height [range -100..100].
    height: Optional[float] = None
    # Cut Min [range 0..100].
    cutMin: Optional[float] = None
    # Cut Max [range 0..100].
    cutMax: Optional[float] = None
    # Using (0: Effect Light, 1: AE Lights).
    using: Optional[int] = None
    # Light Intensity [range 0..400].
    lightIntensity: Optional[float] = None
    # Light Color.
    lightColor: Optional[Color4] = None
    # Light Type (0: Distant Light, 1: Point Light).
    lightType: Optional[int] = None
    # Light Height [range -100..100].
    lightHeight: Optional[float] = None
    # Light Position.
    lightPosition: Optional[Vector2] = None
    # Light Direction.
    lightDirection: Optional[float] = None
    # Ambient Light Color.
    ambientLightColor: Optional[Color4] = None
    # Ambient [range 0..200].
    ambient: Optional[float] = None
    # Diffuse [range 0..200].
    diffuse: Optional[float] = None
    # Dust [range 0..100].
    dust: Optional[float] = None
    # Specular [range 0..200].
    specular: Optional[float] = None
    # Roughness [range 0.001..0.5].
    roughness: Optional[float] = None
    # Metal [range 0..100].
    metal: Optional[float] = None

@dataclass
class CreatePointControlOptions:
    """Request to create the `Point Control` Expression Controls effect."""
    # Point.
    point: Optional[Vector2] = None

@dataclass
class CreatePolarCoordinatesOptions:
    """Request to create the `Polar Coordinates` Distort effect."""
    # Interpolation [range 0..100].
    interpolation: Optional[float] = None
    # Type of Conversion (0: Rect to Polar, 1: Polar to Rect).
    conversion: Optional[int] = None

@dataclass
class CreatePosterizeOptions:
    """Request to create the `Posterize` Stylize effect."""
    # Level [range 2..255].
    level: Optional[float] = None

@dataclass
class CreatePosterizeTimeOptions:
    """Request to create the `Posterize Time` Time effect."""
    # Frame Rate [range 0.1..99].
    frameRate: Optional[float] = None

@dataclass
class CreatePulsedRippleOptions:
    """Request to create the `Pulsed Ripple` Distort effect."""
    # Center.
    center: Optional[Vector2] = None
    # Pulse Level (animate) [range -1000..1000].
    pulseLevel: Optional[float] = None
    # Time Span (sec) [range 0.01..100].
    timeSpan: Optional[float] = None
    # Amplitude [range -1000..1000].
    amplitude: Optional[float] = None
    # Render Bump As Well.
    renderBump: Optional[bool] = None

@dataclass
class CreatePuppetOptions:
    """Request to create the `Puppet` Distort effect."""
    # Mesh Rotation Refinement [range 0..100].
    refinement: Optional[float] = None

@dataclass
class CreateRGBThresholdOptions:
    """Request to create the `RGB Threshold` Stylize effect."""
    # Red Threshold [range 0..255].
    redThreshold: Optional[float] = None
    # Green Threshold [range 0..255].
    greenThreshold: Optional[float] = None
    # Blue Threshold [range 0..255].
    blueThreshold: Optional[float] = None
    # Invert Red Channel.
    invertRed: Optional[bool] = None
    # Invert Green Channel.
    invertGreen: Optional[bool] = None
    # Invert Blue Channel.
    invertBlue: Optional[bool] = None
    # Blend w. Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateRadialBlurOptions:
    """Request to create the `Radial Blur` Blur & Sharpen effect."""
    # Amount [range 0..1000].
    amount: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Type (0: Spin, 1: Zoom).
    type: Optional[int] = None
    # Antialiasing (Best Quality) (0: Low, 1: High).
    antialiasing: Optional[int] = None
    # Random Seed [range 0..100000].
    randomSeed: Optional[float] = None

@dataclass
class CreateRadialLightBurstOptions:
    """Request to create the `Radial Light Burst` Generate effect."""
    # Center.
    center: Optional[Vector2] = None
    # Intensity [range 0..600].
    intensity: Optional[float] = None
    # Ray Length [range 0..100].
    rayLength: Optional[float] = None
    # Burst (0: Straight, 1: Fade, 2: Center).
    burst: Optional[int] = None
    # Halo Alpha.
    haloAlpha: Optional[bool] = None
    # Set Color.
    setColor: Optional[bool] = None
    # Color.
    color: Optional[Color4] = None

@dataclass
class CreateRadialScaleWipeOptions:
    """Request to create the `Radial Scale Wipe` Transition effect."""
    # Completion [range 0..100].
    completion: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Reverse Transition.
    reverse: Optional[bool] = None

@dataclass
class CreateRadialShadowOptions:
    """Request to create the `Radial Shadow` Perspective effect."""
    # Shadow Color.
    color: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Light Source.
    lightSource: Optional[Vector2] = None
    # Projection Distance [range 0..1000].
    projectionDistance: Optional[float] = None
    # Softness [range 0..1000].
    softness: Optional[float] = None
    # Render (0: Regular, 1: Glass Edge).
    render: Optional[int] = None
    # Color Influence [range 0..100].
    colorInfluence: Optional[float] = None
    # Shadow Only.
    shadowOnly: Optional[bool] = None
    # Resize Layer.
    resizeLayer: Optional[bool] = None

@dataclass
class CreateRadialWipeOptions:
    """Request to create the `Radial Wipe` Transition effect."""
    # Transition Completion [range 0..100].
    completion: Optional[float] = None
    # Start Angle.
    startAngle: Optional[float] = None
    # Wipe Center.
    center: Optional[Vector2] = None
    # Wipe (0: Clockwise, 1: Counterclockwise, 2: Both).
    wipe: Optional[int] = None
    # Feather [range 0..32000].
    feather: Optional[float] = None

@dataclass
class CreateRadioWavesOptions:
    """Request to create the `Radio Waves` Generate effect."""
    # Producer Point.
    producerPoint: Optional[Vector2] = None
    # Parameters Are Set At (0: Birth, 1: Each Frame).
    parametersAreSetAt: Optional[int] = None
    # Render Quality [range 1..10].
    renderQuality: Optional[float] = None
    # Wave Type (0: Polygon, 1: Image Contours, 2: Mask).
    waveType: Optional[int] = None
    # Sides [range 3..64].
    polygonSides: Optional[float] = None
    # Curve Size [range 0..100].
    polygonCurveSize: Optional[float] = None
    # Curvyness [range -100..100].
    polygonCurvyness: Optional[float] = None
    # Star.
    polygonStar: Optional[bool] = None
    # Star Depth [range -1..1].
    polygonStarDepth: Optional[float] = None
    # Source Layer.
    imageContourSourceLayer: Optional[int] = None
    # Source Center.
    imageContourSourceCenter: Optional[Vector2] = None
    # Value Channel (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
    imageContourValueChannel: Optional[int] = None
    # Invert Input.
    imageContourInvertInput: Optional[bool] = None
    # Value Threshold [range 0..255].
    imageContourValueThreshold: Optional[float] = None
    # Pre-Blur [range 0..100].
    imageContourPreBlur: Optional[float] = None
    # Tolerance [range 0..100].
    imageContourTolerance: Optional[float] = None
    # Contour [range 0..100].
    imageContourContour: Optional[float] = None
    # Mask.
    waveMaskMask: Optional[float] = None
    # Frequency [range 0.01..100].
    waveMotionFrequency: Optional[float] = None
    # Expansion [range 0..10000].
    waveMotionExpansion: Optional[float] = None
    # Orientation.
    waveMotionOrientation: Optional[float] = None
    # Direction.
    waveMotionDirection: Optional[float] = None
    # Velocity [range 0..10000].
    waveMotionVelocity: Optional[float] = None
    # Spin [range -3600..3600].
    waveMotionSpin: Optional[float] = None
    # Lifespan (sec) [range 0.01..100].
    waveMotionLifespan: Optional[float] = None
    # Reflection.
    waveMotionReflection: Optional[bool] = None
    # Profile (0: Square, 1: Taper Front, 2: Taper Back, 3: Taper Both, 4: Sine, 5: Sawtooth Out, 6: Sawtooth In).
    waveStrokeProfile: Optional[int] = None
    # Color.
    waveStrokeColor: Optional[Color4] = None
    # Opacity [range 0..100].
    waveStrokeOpacity: Optional[float] = None
    # Fade-in Time [range 0..100].
    waveStrokeFadeInTime: Optional[float] = None
    # Fade-out Time [range 0..100].
    waveStrokeFadeOutTime: Optional[float] = None
    # Start Width [range 0..1000].
    waveStrokeStartWidth: Optional[float] = None
    # End Width [range 0..1000].
    waveStrokeEndWidth: Optional[float] = None

@dataclass
class CreateRainfallOptions:
    """Request to create the `Rainfall` Simulation effect."""
    # Drops [range 0..100000].
    drops: Optional[float] = None
    # Size [range 0..50].
    size: Optional[float] = None
    # Scene Depth [range 0..20000].
    sceneDepth: Optional[float] = None
    # Speed [range 0..20000].
    speed: Optional[float] = None
    # Wind [range -10000..10000].
    wind: Optional[float] = None
    # Variation % (Wind) [range 0..100].
    windVariation: Optional[float] = None
    # Spread [range 0..1000].
    spread: Optional[float] = None
    # Color.
    color: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Influence % [range 0..100].
    backgroundReflectionInfluence: Optional[float] = None
    # Spread Width [range 0..1000].
    backgroundReflectionSpreadWidth: Optional[float] = None
    # Spread Height [range 0..1000].
    backgroundReflectionSpreadHeight: Optional[float] = None
    # Transfer Mode (0: Composite, 1: Lighten).
    transferMode: Optional[int] = None
    # Composite With Original.
    compositeWithOriginal: Optional[bool] = None
    # Appearance (0: Refracting, 1: Soft Solid).
    extrasAppearance: Optional[int] = None
    # Offset.
    extrasOffset: Optional[Vector2] = None
    # Ground Level % [range 0..100].
    extrasGroundLevel: Optional[float] = None
    # Embed Depth % [range 0..100].
    extrasEmbedDepth: Optional[float] = None
    # Random Seed [range 0..10000].
    extrasRandomSeed: Optional[float] = None

@dataclass
class CreateReduceInterlaceFlickerOptions:
    """Request to create the `Reduce Interlace Flicker` Obsolete effect."""
    # Softness [range 0..100].
    softness: Optional[float] = None

@dataclass
class CreateRefineHardMatteOptions:
    """Request to create the `Refine Hard Matte` Matte effect."""
    # Smooth [range 0..100].
    smooth: Optional[float] = None
    # Feather [range 0..100].
    feather: Optional[float] = None
    # Choke [range -100..100].
    choke: Optional[float] = None
    # Reduce Chatter [range 0..100].
    reduceChatter: Optional[float] = None
    # Use Motion Blur.
    useMotionBlur: Optional[bool] = None
    # Motion Blur Samples [range 1..64].
    motionBlurMotionBlurSamples: Optional[float] = None
    # Shutter Angle [range 0..720].
    motionBlurShutterAngle: Optional[float] = None
    # Higher Quality.
    motionBlurHigherQuality: Optional[bool] = None
    # Decontaminate Edge Colors.
    decontaminate: Optional[bool] = None
    # Decontamination Amount [range 0..100].
    decontaminationAmount: Optional[float] = None
    # Extend Where Smoothed.
    extendWhereSmoothed: Optional[bool] = None
    # Increase Decontamination Radius [range 0..100].
    increaseDecontaminationRadius: Optional[float] = None
    # View Decontamination Map.
    viewDecontaminationMap: Optional[bool] = None
    # Additional Edge Radius [range 1..200].
    radius: Optional[float] = None
    # Alpha Contrast [range 100..1000].
    alphaContrast: Optional[float] = None
    # Invert.
    invert: Optional[bool] = None

@dataclass
class CreateRefineSoftMatteOptions:
    """Request to create the `Refine Soft Matte` Matte effect."""
    # Calculate Edge Details.
    calculateEdgeDetails: Optional[bool] = None
    # Additional Edge Radius [range 1..200].
    radius: Optional[float] = None
    # View Edge Region.
    viewEdgeRegion: Optional[bool] = None
    # Smooth [range 0..100].
    smooth: Optional[float] = None
    # Feather [range 0..100].
    feather: Optional[float] = None
    # Contrast [range 0..100].
    contrast: Optional[float] = None
    # Shift Edge [range -100..100].
    shiftEdge: Optional[float] = None
    # Chatter Reduction [range 1..4].
    chatterReduction: Optional[float] = None
    # Reduce Chatter [range 0..100].
    reduceChatter: Optional[float] = None
    # Use Motion Blur.
    useMotionBlur: Optional[bool] = None
    # Motion Blur Samples [range 1..64].
    motionBlurMotionBlurSamples: Optional[float] = None
    # Shutter Angle [range 0..720].
    motionBlurShutterAngle: Optional[float] = None
    # Higher Quality.
    motionBlurHigherQuality: Optional[bool] = None
    # Decontaminate Edge Colors.
    decontaminate: Optional[bool] = None
    # Decontamination Amount [range 0..100].
    decontaminationDecontaminationAmount: Optional[float] = None
    # Extend Where Smoothed.
    decontaminationExtendWhereSmoothed: Optional[bool] = None
    # Increase Decontamination Radius [range 0..100].
    decontaminationIncreaseDecontaminationRadius: Optional[float] = None
    # View Decontamination Map.
    decontaminationViewDecontaminationMap: Optional[bool] = None
    # Invert.
    invert: Optional[bool] = None

@dataclass
class CreateRemoveColorMattingOptions:
    """Request to create the `Remove Color Matting` Channel effect."""
    # Background Color.
    backgroundColor: Optional[Color4] = None
    # Clip HDR Values.
    clipHdr: Optional[bool] = None

@dataclass
class CreateRemoveGrainOptions:
    """Request to create the `Remove Grain` Noise & Grain effect."""
    # Viewing Mode (0: Preview, 1: Noise Samples, 2: Blending Matte, 3: Final Output).
    viewingMode: Optional[int] = None
    # Center.
    previewRegionCenter: Optional[Vector2] = None
    # Width [range 1..10000].
    previewRegionWidth: Optional[float] = None
    # Height [range 1..10000].
    previewRegionHeight: Optional[float] = None
    # Show Box.
    previewRegionShowBox: Optional[bool] = None
    # Box Color.
    previewRegionBoxColor: Optional[Color4] = None
    # Noise Reduction [range 0..100].
    noiseReductionSettingsNoiseReduction: Optional[float] = None
    # Passes [range 1..8].
    noiseReductionSettingsPasses: Optional[float] = None
    # Mode (0: Multichannel, 1: Single Channel).
    noiseReductionSettingsMode: Optional[int] = None
    # Red Noise Reduction [range 0..100].
    noiseReductionSettingsChannelNoiseReductionRedNoiseReduction: Optional[float] = None
    # Green Noise Reduction [range 0..100].
    noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction: Optional[float] = None
    # Blue Noise Reduction [range 0..100].
    noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction: Optional[float] = None
    # Chroma Suppression [range 0..10].
    fineTuningChromaSuppression: Optional[float] = None
    # Texture [range 0..1].
    fineTuningTexture: Optional[float] = None
    # Noise Size Bias [range -1..1].
    fineTuningNoiseSizeBias: Optional[float] = None
    # Clean Solid Areas [range 0..1].
    fineTuningCleanSolidAreas: Optional[float] = None
    # Enabled.
    temporalFilteringEnabled: Optional[bool] = None
    # Amount [range 0..100].
    temporalFilteringAmount: Optional[float] = None
    # Motion Sensitivity [range 0..1].
    temporalFilteringMotionSensitivity: Optional[float] = None
    # Amount [range 0..500].
    unsharpMaskAmount: Optional[float] = None
    # Radius [range 0.1..100].
    unsharpMaskRadius: Optional[float] = None
    # Threshold [range 0..255].
    unsharpMaskThreshold: Optional[float] = None
    # Source Frame [range -1..100000].
    samplingSourceFrame: Optional[float] = None
    # Number of Samples [range 1..500].
    samplingNumberOfSamples: Optional[float] = None
    # Sample Size [range 3..256].
    samplingSampleSize: Optional[float] = None
    # Sample Box Color.
    samplingSampleBoxColor: Optional[Color4] = None
    # Sampling Process (0: Automatic, 1: Manual).
    samplingSamplingProcess: Optional[int] = None
    # 1.
    samplingNoiseSamplePointsPoint1: Optional[Vector2] = None
    # 2.
    samplingNoiseSamplePointsPoint2: Optional[Vector2] = None
    # 3.
    samplingNoiseSamplePointsPoint3: Optional[Vector2] = None
    # 4.
    samplingNoiseSamplePointsPoint4: Optional[Vector2] = None
    # 5.
    samplingNoiseSamplePointsPoint5: Optional[Vector2] = None
    # 6.
    samplingNoiseSamplePointsPoint6: Optional[Vector2] = None
    # 7.
    samplingNoiseSamplePointsPoint7: Optional[Vector2] = None
    # 8.
    samplingNoiseSamplePointsPoint8: Optional[Vector2] = None
    # 9.
    samplingNoiseSamplePointsPoint9: Optional[Vector2] = None
    # 10.
    samplingNoiseSamplePointsPoint10: Optional[Vector2] = None
    # Amount [range 0..100].
    blendWithOriginalAmount: Optional[float] = None
    # Combine Match and Mask Using (0: Add, 1: Multiply).
    blendWithOriginalCombineMatchAndMaskUsing: Optional[int] = None
    # Blur Matte [range 0..1000].
    blendWithOriginalBlurMatte: Optional[float] = None
    # Match Color Using (0: RGB, 1: Hue, 2: Chroma).
    blendWithOriginalColorMatchingMatchColorUsing: Optional[int] = None
    # Matching Color.
    blendWithOriginalColorMatchingMatchingColor: Optional[Color4] = None
    # Matching Tolerance [range 0..100].
    blendWithOriginalColorMatchingMatchingTolerance: Optional[float] = None
    # Matching Softness [range 0..100].
    blendWithOriginalColorMatchingMatchingSoftness: Optional[float] = None
    # Invert Match.
    blendWithOriginalColorMatchingInvertMatch: Optional[bool] = None
    # Mask Layer.
    blendWithOriginalMaskingLayerMaskLayer: Optional[int] = None
    # Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
    blendWithOriginalMaskingLayerMaskingMode: Optional[int] = None
    # If Mask Size Differs (0: Center, 1: Stretch to Fit).
    blendWithOriginalMaskingLayerIfMaskSizeDiffers: Optional[int] = None

@dataclass
class CreateReshapeOptions:
    """Request to create the `Reshape` Distort effect."""
    # Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
    sourceMask: Optional[int] = None
    # Destination Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
    destinationMask: Optional[int] = None
    # Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
    boundaryMask: Optional[int] = None
    # Percent [range 0..100].
    percent: Optional[float] = None
    # Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
    elasticity: Optional[int] = None
    # Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).
    interpolation: Optional[int] = None

@dataclass
class CreateReverbOptions:
    """Request to create the `Reverb` Audio effect."""
    # Reverb Time (milliseconds) [range 1..5000].
    reverbTime: Optional[float] = None
    # Diffusion [range 0..100].
    diffusion: Optional[float] = None
    # Decay [range 0..100].
    decay: Optional[float] = None
    # Brightness [range 0..100].
    brightness: Optional[float] = None
    # Dry Out [range 0..100].
    dryOut: Optional[float] = None
    # Wet Out [range 0..100].
    wetOut: Optional[float] = None

@dataclass
class CreateRippleOptions:
    """Request to create the `Ripple` Distort effect."""
    # Radius [range 0..100].
    radius: Optional[float] = None
    # Center of Ripple.
    center: Optional[Vector2] = None
    # Type of Conversion (0: Asymmetric, 1: Symmetric).
    conversion: Optional[int] = None
    # Wave Speed [range -15..15].
    speed: Optional[float] = None
    # Wave Width [range 1..1000].
    waveWidth: Optional[float] = None
    # Wave Height [range 0..400].
    waveHeight: Optional[float] = None
    # Ripple Phase.
    phase: Optional[float] = None

@dataclass
class CreateRollingShutterRepairOptions:
    """Request to create the `Rolling Shutter Repair` Distort effect."""
    # Rolling Shutter Rate [range 0..100].
    rollingShutterRate: Optional[float] = None
    # Scan Direction (0: Top → Bottom, 1: Bottom → Top, 2: Left → Right, 3: Right → Left).
    scanDirection: Optional[int] = None
    # Method (0: Warp, 1: Pixel Motion).
    advancedMethod: Optional[int] = None
    # Detailed Analysis.
    advancedDetailedAnalysis: Optional[bool] = None
    # Pixel Motion Detail [range 0..100].
    advancedPixelMotionDetail: Optional[float] = None

@dataclass
class CreateRotoBrushRefineEdgeOptions:
    """Request to create the `Roto Brush & Refine Edge` Matte effect."""
    # Version (0: 1.0, 1: 2.0, 2: 3.0).
    version: Optional[int] = None
    # Quality (0: Standard, 1: Best).
    quality: Optional[int] = None
    # Search Radius [range 0..100].
    rotoBrushPropagationSearchRadius: Optional[float] = None
    # Motion Threshold [range 0..100].
    rotoBrushPropagationMotionThreshold: Optional[float] = None
    # Motion Damping [range 0..100].
    rotoBrushPropagationMotionDamping: Optional[float] = None
    # View Search Region.
    rotoBrushPropagationViewSearchRegion: Optional[bool] = None
    # Feather [range 0..100].
    rotoBrushMatteFeather: Optional[float] = None
    # Contrast [range 0..100].
    rotoBrushMatteContrast: Optional[float] = None
    # Shift Edge [range -100..100].
    rotoBrushMatteShiftEdge: Optional[float] = None
    # Reduce Chatter [range 0..100].
    rotoBrushMatteReduceChatter: Optional[float] = None
    # Show Object [range 0..32].
    rotoBrushMatteObject: Optional[float] = None
    # Smooth [range 0..100].
    refineEdgeMatteSmooth: Optional[float] = None
    # Feather [range 0..100].
    refineEdgeMatteFeather: Optional[float] = None
    # Contrast [range 0..100].
    refineEdgeMatteContrast: Optional[float] = None
    # Shift Edge [range -100..100].
    refineEdgeMatteShiftEdge: Optional[float] = None
    # Reduce Chatter [range 0..100].
    refineEdgeMatteReduceChatter: Optional[float] = None
    # Use Motion Blur.
    refineEdgeMatteUseMotionBlur: Optional[bool] = None
    # Samples [range 1..64].
    refineEdgeMatteMotionBlurMotionBlurSamples: Optional[float] = None
    # Shutter Angle [range 0..720].
    refineEdgeMatteMotionBlurShutterAngle: Optional[float] = None
    # Higher Quality.
    refineEdgeMatteMotionBlurHigherQuality: Optional[bool] = None
    # Decontaminate Edge Colors.
    refineEdgeMatteDecontaminateEdgeColors: Optional[bool] = None
    # Decontamination Amount [range 0..100].
    refineEdgeMatteDecontaminationDecontaminationAmount: Optional[float] = None
    # Extend Where Smoothed.
    refineEdgeMatteDecontaminationExtendWhereSmoothed: Optional[bool] = None
    # Increase Decontamination Radius [range 0..100].
    refineEdgeMatteDecontaminationIncreaseDecontaminationRadius: Optional[float] = None
    # View Decontamination Map.
    refineEdgeMatteDecontaminationViewDecontaminationMap: Optional[bool] = None

@dataclass
class CreateRoughenEdgesOptions:
    """Request to create the `Roughen Edges` Stylize effect."""
    # Edge Type (0: Roughen, 1: Roughen Color, 2: Cut, 3: Spiky, 4: Rusty, 5: Rusty Color, 6: Photocopy, 7: Photocopy Color).
    edgeType: Optional[int] = None
    # Edge Color.
    edgeColor: Optional[Color4] = None
    # Border [range 0..500].
    border: Optional[float] = None
    # Edge Sharpness [range 0..10].
    edgeSharpness: Optional[float] = None
    # Fractal Influence [range 0..1].
    fractalInfluence: Optional[float] = None
    # Scale [range 10..1000].
    scale: Optional[float] = None
    # Stretch Width or Height [range -10..10].
    stretch: Optional[float] = None
    # Offset (Turbulence).
    offset: Optional[Vector2] = None
    # Complexity [range 1..10].
    complexity: Optional[float] = None
    # Evolution.
    evolution: Optional[float] = None
    # Cycle Evolution.
    evolutionOptionsCycleEvolution: Optional[bool] = None
    # Cycle (in Revolutions) [range 1..1000].
    evolutionOptionsCycle: Optional[float] = None
    # Random Seed [range 0..10000].
    evolutionOptionsRandomSeed: Optional[float] = None

@dataclass
class CreateSampleOptions:
    """Create a sound sample on a layer."""
    # The sample path (relative to the mapset).
    path: str
    # The sample time in milliseconds.
    time: float
    # The sample volume (`0..=100`).
    volume: Optional[float] = None
    # The target layer name.
    layer: Optional[str] = None

@dataclass
class CreateScaleWipeOptions:
    """Request to create the `Scale Wipe` Transition effect."""
    # Stretch [range 0..1000].
    stretch: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Direction.
    direction: Optional[float] = None

@dataclass
class CreateScaledTilesOptions:
    """Request to create the `Scaled Tiles` Distort effect."""
    # Scale [range 1..10000].
    scale: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Blend w. Original [range 0..100].
    blendWithOriginal: Optional[float] = None

@dataclass
class CreateScatterOptions:
    """Request to create the `Scatter` Stylize effect."""
    # Scatter Amount [range 0..1000].
    amount: Optional[float] = None
    # Grain (0: Both, 1: Horizontal, 2: Vertical).
    grain: Optional[int] = None
    # Scatter Randomness.
    randomizeEveryFrame: Optional[bool] = None

@dataclass
class CreateScreenColorKeyOptions:
    """Request to create the `Screen Color Key` Keying effect."""
    # View (0: Source, 1: Source Alpha, 2: Corrected Source, 3: Colour Correction Edges, 4: Screen Matte, 5: Inside Mask, 6: Outside Mask, 7: Combined Matte, 8: Status, 9: Intermediate Result, 10: Final Result).
    view: Optional[int] = None
    # Unpremultiply Result.
    unpremultiplyResult: Optional[bool] = None
    # Screen Colour.
    screenColour: Optional[Color4] = None
    # Screen Gain [range 0..200].
    screenGain: Optional[float] = None
    # Screen Balance [range 0..100].
    screenBalance: Optional[float] = None
    # Despill Bias.
    despillBias: Optional[Color4] = None
    # Alpha Bias.
    alphaBias: Optional[Color4] = None
    # Lock Biases Together.
    lockBiasesTogether: Optional[bool] = None
    # Screen Pre-blur [range 0..100].
    screenPreblur: Optional[float] = None
    # Clip Black [range 0..100].
    screenMatteClipBlack: Optional[float] = None
    # Clip White [range 0..100].
    screenMatteClipWhite: Optional[float] = None
    # Clip Rollback [range 0..100].
    screenMatteClipRollback: Optional[float] = None
    # Screen Shrink/Grow [range -100..100].
    screenMatteScreenShrinkGrow: Optional[float] = None
    # Screen Softness [range 0..100].
    screenMatteScreenSoftness: Optional[float] = None
    # Screen Despot Black [range 0..100].
    screenMatteScreenDespotBlack: Optional[float] = None
    # Screen Despot White [range 0..100].
    screenMatteScreenDespotWhite: Optional[float] = None
    # Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
    screenMatteReplaceMethod: Optional[int] = None
    # Replace Colour.
    screenMatteReplaceColour: Optional[Color4] = None
    # Inside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    insideMaskInsideMask: Optional[int] = None
    # Inside Mask Softness [range 0..100].
    insideMaskInsideMaskSoftness: Optional[float] = None
    # Invert.
    insideMaskInvertInsideMask: Optional[bool] = None
    # Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
    insideMaskInsideReplaceMethod: Optional[int] = None
    # Replace Colour.
    insideMaskInsideReplaceColour: Optional[Color4] = None
    # Source Alpha (0: Ignore, 1: Add to Inside Mask, 2: Normal).
    insideMaskSourceAlpha: Optional[int] = None
    # Outside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
    outsideMaskOutsideMask: Optional[int] = None
    # Outside Mask Softness [range 0..100].
    outsideMaskOutsideMaskSoftness: Optional[float] = None
    # Invert.
    outsideMaskInvertOutsideMask: Optional[bool] = None
    # Enable Colour Correction.
    foregroundColourCorrectionEnableColourCorrection: Optional[bool] = None
    # Saturation [range 0..400].
    foregroundColourCorrectionSaturation: Optional[float] = None
    # Contrast [range -100..100].
    foregroundColourCorrectionContrast: Optional[float] = None
    # Brightness [range -100..100].
    foregroundColourCorrectionBrightness: Optional[float] = None
    # Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
    foregroundColourCorrectionColourSuppression: Optional[int] = None
    # Suppression Balance [range 0..100].
    foregroundColourCorrectionSuppressionBalance: Optional[float] = None
    # Suppression Amount [range 0..100].
    foregroundColourCorrectionSuppressionAmount: Optional[float] = None
    # Colour Balance Hue.
    foregroundColourCorrectionColourBalanceHue: Optional[float] = None
    # Colour Balance Saturation [range 0..100].
    foregroundColourCorrectionColourBalanceSaturation: Optional[float] = None
    # Enable Edge Colour Correction.
    edgeColourCorrectionEnableEdgeColourCorrection: Optional[bool] = None
    # Edge Hardness [range 0..100].
    edgeColourCorrectionEdgeHardness: Optional[float] = None
    # Edge Softness [range 0..100].
    edgeColourCorrectionEdgeSoftness: Optional[float] = None
    # Edge Grow [range 0..100].
    edgeColourCorrectionEdgeGrow: Optional[float] = None
    # Saturation [range 0..400].
    edgeColourCorrectionEdgeSaturation: Optional[float] = None
    # Contrast [range -100..100].
    edgeColourCorrectionEdgeContrast: Optional[float] = None
    # Brightness [range -100..100].
    edgeColourCorrectionEdgeBrightness: Optional[float] = None
    # Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
    edgeColourCorrectionEdgeColourSuppression: Optional[int] = None
    # Suppression Balance [range 0..100].
    edgeColourCorrectionEdgeSuppressionBalance: Optional[float] = None
    # Suppression Amount [range 0..100].
    edgeColourCorrectionEdgeSuppressionAmount: Optional[float] = None
    # Colour Balance Hue.
    edgeColourCorrectionEdgeColourBalanceHue: Optional[float] = None
    # Colour Balance Saturation [range 0..100].
    edgeColourCorrectionEdgeColourBalanceSaturation: Optional[float] = None
    # X Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
    sourceCropsXMethod: Optional[int] = None
    # Y Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
    sourceCropsYMethod: Optional[int] = None
    # Edge Colour.
    sourceCropsEdgeColour: Optional[Color4] = None
    # Edge Colour Alpha [range 0..100].
    sourceCropsEdgeColourAlpha: Optional[float] = None
    # Left [range 0..100].
    sourceCropsCropLeft: Optional[float] = None
    # Right [range 0..100].
    sourceCropsCropRight: Optional[float] = None
    # Top [range 0..100].
    sourceCropsCropTop: Optional[float] = None
    # Bottom [range 0..100].
    sourceCropsCropBottom: Optional[float] = None

@dataclass
class CreateScreenKeyOptions:
    """Request to create the `Screen Key` Keying effect."""
    # View (0: Final Result, 1: Screen Matte, 2: Status, 3: Source).
    view: Optional[int] = None
    # Screen Colour.
    screenColor: Optional[Color4] = None
    # Screen Gain [range 0..200].
    screenGain: Optional[float] = None
    # Screen Balance [range 0..100].
    screenBalance: Optional[float] = None
    # Despill [range 0..100].
    despill: Optional[float] = None
    # Clip Black [range 0..100].
    clipBlack: Optional[float] = None
    # Clip White [range 0..100].
    clipWhite: Optional[float] = None
    # Screen Pre-blur [range 0..100].
    screenPreblur: Optional[float] = None
    # Screen Shrink/Grow [range -50..50].
    screenShrinkGrow: Optional[float] = None
    # Screen Softness [range 0..100].
    screenSoftness: Optional[float] = None
    # Edge Colour (0: Screen Subtract, 1: Source).
    edgeColor: Optional[int] = None

@dataclass
class CreateScribbleOptions:
    """Request to create the `Scribble` Generate effect."""
    # Scribble (0: Single Mask, 1: All Masks, 2: All Masks Using Modes).
    scribble: Optional[int] = None
    # Mask.
    mask: Optional[float] = None
    # Fill Type (0: Inside, 1: Centered Edge, 2: Inside Edge, 3: Outside Edge, 4: Left Edge, 5: Right Edge).
    fillType: Optional[int] = None
    # Edge Width [range 0..1000].
    edgeOptionsEdgeWidth: Optional[float] = None
    # End Cap (0: Round, 1: Butt, 2: Projecting).
    edgeOptionsEndCap: Optional[int] = None
    # Join (0: Round, 1: Miter, 2: Bevel).
    edgeOptionsJoin: Optional[int] = None
    # Miter Limit [range 1..100].
    edgeOptionsMiterLimit: Optional[float] = None
    # Color.
    color: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Angle.
    angle: Optional[float] = None
    # Stroke Width [range 0.1..50].
    strokeWidth: Optional[float] = None
    # Curviness [range 0..100].
    strokeOptionsCurviness: Optional[float] = None
    # Curviness Variation [range 0..100].
    strokeOptionsCurvinessVariation: Optional[float] = None
    # Spacing [range 0.1..100].
    strokeOptionsSpacing: Optional[float] = None
    # Spacing Variation [range 0..100].
    strokeOptionsSpacingVariation: Optional[float] = None
    # Path Overlap [range -100..100].
    strokeOptionsPathOverlap: Optional[float] = None
    # Path Overlap Variation [range 0..100].
    strokeOptionsPathOverlapVariation: Optional[float] = None
    # Start [range 0..100].
    start: Optional[float] = None
    # End [range 0..100].
    end: Optional[float] = None
    # Start/End Apply To (0: All Strokes, 1: Each Stroke).
    startEndApplyTo: Optional[int] = None
    # Fill Paths Sequentially.
    fillPathsSequentially: Optional[bool] = None
    # Wiggle Type (0: Static, 1: Jumpy, 2: Smooth).
    wiggleType: Optional[int] = None
    # Wiggles/Second [range 0..100].
    wigglesPerSecond: Optional[float] = None
    # Random Seed [range 0..10000].
    randomSeed: Optional[float] = None
    # Composite (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
    composite: Optional[int] = None

@dataclass
class CreateSelectiveColorOptions:
    """Request to create the `Selective Color` Color Correction effect."""
    # Method (0: Relative, 1: Absolute).
    method: Optional[int] = None
    # Colors (0: Reds, 1: Yellows, 2: Greens, 3: Cyans, 4: Blues, 5: Magentas, 6: Whites, 7: Neutrals, 8: Blacks).
    colors: Optional[int] = None
    # Reds Cyan [range -100..100].
    detailsRedsRedsCyan: Optional[float] = None
    # Reds Magenta [range -100..100].
    detailsRedsRedsMagenta: Optional[float] = None
    # Reds Yellow [range -100..100].
    detailsRedsRedsYellow: Optional[float] = None
    # Reds Black [range -100..100].
    detailsRedsRedsBlack: Optional[float] = None
    # Yellows Cyan [range -100..100].
    detailsYellowsYellowsCyan: Optional[float] = None
    # Yellows Magenta [range -100..100].
    detailsYellowsYellowsMagenta: Optional[float] = None
    # Yellows Yellow [range -100..100].
    detailsYellowsYellowsYellow: Optional[float] = None
    # Yellows Black [range -100..100].
    detailsYellowsYellowsBlack: Optional[float] = None
    # Greens Cyan [range -100..100].
    detailsGreensGreensCyan: Optional[float] = None
    # Greens Magenta [range -100..100].
    detailsGreensGreensMagenta: Optional[float] = None
    # Greens Yellow [range -100..100].
    detailsGreensGreensYellow: Optional[float] = None
    # Greens Black [range -100..100].
    detailsGreensGreensBlack: Optional[float] = None
    # Cyans Cyan [range -100..100].
    detailsCyansCyansCyan: Optional[float] = None
    # Cyans Magenta [range -100..100].
    detailsCyansCyansMagenta: Optional[float] = None
    # Cyans Yellow [range -100..100].
    detailsCyansCyansYellow: Optional[float] = None
    # Cyans Black [range -100..100].
    detailsCyansCyansBlack: Optional[float] = None
    # Blues Cyan [range -100..100].
    detailsBluesBluesCyan: Optional[float] = None
    # Blues Magenta [range -100..100].
    detailsBluesBluesMagenta: Optional[float] = None
    # Blues Yellow [range -100..100].
    detailsBluesBluesYellow: Optional[float] = None
    # Blues Black [range -100..100].
    detailsBluesBluesBlack: Optional[float] = None
    # Magentas Cyan [range -100..100].
    detailsMagentasMagentasCyan: Optional[float] = None
    # Magentas Magenta [range -100..100].
    detailsMagentasMagentasMagenta: Optional[float] = None
    # Magentas Yellow [range -100..100].
    detailsMagentasMagentasYellow: Optional[float] = None
    # Magentas Black [range -100..100].
    detailsMagentasMagentasBlack: Optional[float] = None
    # Whites Cyan [range -100..100].
    detailsWhitesWhitesCyan: Optional[float] = None
    # Whites Magenta [range -100..100].
    detailsWhitesWhitesMagenta: Optional[float] = None
    # Whites Yellow [range -100..100].
    detailsWhitesWhitesYellow: Optional[float] = None
    # Whites Black [range -100..100].
    detailsWhitesWhitesBlack: Optional[float] = None
    # Neutrals Cyan [range -100..100].
    detailsNeutralsNeutralsCyan: Optional[float] = None
    # Neutrals Magenta [range -100..100].
    detailsNeutralsNeutralsMagenta: Optional[float] = None
    # Neutrals Yellow [range -100..100].
    detailsNeutralsNeutralsYellow: Optional[float] = None
    # Neutrals Black [range -100..100].
    detailsNeutralsNeutralsBlack: Optional[float] = None
    # Blacks Cyan [range -100..100].
    detailsBlacksBlacksCyan: Optional[float] = None
    # Blacks Magenta [range -100..100].
    detailsBlacksBlacksMagenta: Optional[float] = None
    # Blacks Yellow [range -100..100].
    detailsBlacksBlacksYellow: Optional[float] = None
    # Blacks Black [range -100..100].
    detailsBlacksBlacksBlack: Optional[float] = None

@dataclass
class CreateSerratedWipeOptions:
    """Request to create the `Serrated Wipe` Transition effect."""
    # Completion [range 0..100].
    completion: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Direction.
    direction: Optional[float] = None
    # Height [range 0..100].
    height: Optional[float] = None
    # Width [range 1..1000].
    width: Optional[float] = None
    # Shape (0: Spikes, 1: RoboJaw, 2: Block, 3: Waves).
    shape: Optional[int] = None

@dataclass
class CreateSetChannelsOptions:
    """Request to create the `Set Channels` Channel effect."""
    # Source Layer 1.
    sourceLayer1: Optional[int] = None
    # Set Red To Source 1's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
    setRedTo: Optional[int] = None
    # Source Layer 2.
    sourceLayer2: Optional[int] = None
    # Set Green To Source 2's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
    setGreenTo: Optional[int] = None
    # Source Layer 3.
    sourceLayer3: Optional[int] = None
    # Set Blue To Source 3's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
    setBlueTo: Optional[int] = None
    # Source Layer 4.
    sourceLayer4: Optional[int] = None
    # Set Alpha To Source 4's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
    setAlphaTo: Optional[int] = None
    # Stretch Layers to Fit.
    stretchLayersToFit: Optional[bool] = None

@dataclass
class CreateSetMatteOptions:
    """Request to create the `Set Matte` Channel effect."""
    # Take Matte From Layer.
    takeMatteFromLayer: Optional[int] = None
    # Use For Matte (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Off).
    takeMatteFrom: Optional[int] = None
    # Invert Matte.
    invertMatte: Optional[bool] = None
    # Stretch Matte to Fit.
    stretchMatteToFit: Optional[bool] = None
    # Composite Matte with Original.
    compositeMatteWithOriginal: Optional[bool] = None
    # Premultiply Matte Layer.
    premultiplyMatteLayer: Optional[bool] = None

@dataclass
class CreateShadowHighlightOptions:
    """Request to create the `Shadow/Highlight` Color Correction effect."""
    # Auto Amounts.
    autoAmounts: Optional[bool] = None
    # Shadow Amount [range 0..100].
    shadowAmount: Optional[float] = None
    # Highlight Amount [range 0..100].
    highlightAmount: Optional[float] = None
    # Temporal Smoothing (seconds) [range 0..4].
    temporalSmoothing: Optional[float] = None
    # Scene Detect.
    sceneDetect: Optional[bool] = None
    # Shadow Tonal Width [range 0..100].
    moreOptionsShadowTonalWidth: Optional[float] = None
    # Shadow Radius [range 0..2500].
    moreOptionsShadowRadius: Optional[float] = None
    # Highlight Tonal Width [range 0..100].
    moreOptionsHighlightTonalWidth: Optional[float] = None
    # Highlight Radius [range 0..2500].
    moreOptionsHighlightRadius: Optional[float] = None
    # Color Correction [range -100..100].
    moreOptionsColorCorrection: Optional[float] = None
    # Midtone Contrast [range -100..100].
    moreOptionsMidtoneContrast: Optional[float] = None
    # Black Clip [range 0..49].
    moreOptionsBlackClip: Optional[float] = None
    # White Clip [range 0..49].
    moreOptionsWhiteClip: Optional[float] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateSharpenOptions:
    """Request to create the `Sharpen` Blur & Sharpen effect."""
    # Sharpen Amount [range 0..4000].
    amount: Optional[float] = None

@dataclass
class CreateShatterOptions:
    """Request to create the `Shatter` Simulation effect."""
    # View (0: Rendered, 1: Wireframe Front View, 2: Wireframe, 3: Wireframe Front View + Forces, 4: Wireframe + Forces).
    view: Optional[int] = None
    # Render (0: All, 1: Layer, 2: Pieces).
    render: Optional[int] = None
    # Pattern (0: Bricks, 1: Glass, 2: Hexagons, 3: Squares, 4: Triangles, 5: Custom).
    shapePattern: Optional[int] = None
    # Repetitions [range 1..500].
    shapeRepetitions: Optional[float] = None
    # Direction.
    shapeDirection: Optional[float] = None
    # Origin.
    shapeOrigin: Optional[Vector2] = None
    # Custom Shatter Map.
    shapeCustomShatterMap: Optional[int] = None
    # White Tiles Fixed.
    shapeWhiteTilesFixed: Optional[bool] = None
    # Extrusion Depth [range 0..1].
    shapeExtrusionDepth: Optional[float] = None
    # Position.
    force1Force1Position: Optional[Vector2] = None
    # Depth [range -1..1].
    force1Force1Depth: Optional[float] = None
    # Radius [range 0..4].
    force1Force1Radius: Optional[float] = None
    # Strength [range -20..20].
    force1Force1Strength: Optional[float] = None
    # Position.
    force2Force2Position: Optional[Vector2] = None
    # Depth [range -1..1].
    force2Force2Depth: Optional[float] = None
    # Radius [range 0..4].
    force2Force2Radius: Optional[float] = None
    # Strength [range -20..20].
    force2Force2Strength: Optional[float] = None
    # Rotation Speed [range 0..5].
    physicsRotationSpeed: Optional[float] = None
    # Tumble Axis (0: Free, 1: None, 2: X, 3: Y, 4: Z, 5: XY, 6: XZ, 7: YZ).
    physicsTumbleAxis: Optional[int] = None
    # Randomness [range 0..1].
    physicsRandomness: Optional[float] = None
    # Viscosity [range 0..1].
    physicsViscosity: Optional[float] = None
    # Mass Variance [range 0..100].
    physicsMassVariance: Optional[float] = None
    # Gravity [range 0..100].
    physicsGravity: Optional[float] = None
    # Gravity Direction.
    physicsGravityDirection: Optional[float] = None
    # Gravity Inclination [range -90..90].
    physicsGravityInclination: Optional[float] = None
    # Shatter Threshold [range 0..100].
    gradientShatterThreshold: Optional[float] = None
    # Gradient Layer.
    gradientGradientLayer: Optional[int] = None
    # Invert Gradient.
    gradientInvertGradient: Optional[bool] = None
    # Color.
    texturesColor: Optional[Color4] = None
    # Opacity [range 0..1].
    texturesOpacity: Optional[float] = None
    # Front Mode (0: Color, 1: Layer, 2: Tinted Layer).
    texturesFrontMode: Optional[int] = None
    # Side Mode (0: Color, 1: Layer, 2: Tinted Layer).
    texturesSideMode: Optional[int] = None
    # Back Mode (0: Color, 1: Layer, 2: Tinted Layer).
    texturesBackMode: Optional[int] = None
    # Front Layer.
    texturesFrontLayer: Optional[int] = None
    # Side Layer.
    texturesSideLayer: Optional[int] = None
    # Back Layer.
    texturesBackLayer: Optional[int] = None
    # Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
    cameraSystem: Optional[int] = None
    # X Rotation.
    cameraPositionXRotation: Optional[float] = None
    # Y Rotation.
    cameraPositionYRotation: Optional[float] = None
    # Z Rotation.
    cameraPositionZRotation: Optional[float] = None
    # X, Y Position.
    cameraPositionXyPosition: Optional[Vector2] = None
    # Z Position [range 0.05..10].
    cameraPositionCameraZ: Optional[float] = None
    # Focal Length [range 1..500].
    cameraPositionFocalLength: Optional[float] = None
    # Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
    cameraPositionTransformOrder: Optional[int] = None
    # Upper Left Corner.
    cornerPinsUpperLeftCorner: Optional[Vector2] = None
    # Upper Right Corner.
    cornerPinsUpperRightCorner: Optional[Vector2] = None
    # Lower Left Corner.
    cornerPinsLowerLeftCorner: Optional[Vector2] = None
    # Lower Right Corner.
    cornerPinsLowerRightCorner: Optional[Vector2] = None
    # Auto Focal Length.
    cornerPinsAutoFocalLength: Optional[bool] = None
    # Focal Length [range 1..500].
    cornerPinsFocalLength: Optional[float] = None
    # Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
    lightingLightType: Optional[int] = None
    # Light Intensity [range 0..4].
    lightingLightIntensity: Optional[float] = None
    # Light Color.
    lightingLightColor: Optional[Color4] = None
    # Light Position.
    lightingLightPosition: Optional[Vector2] = None
    # Light Depth [range -10..10].
    lightingLightDepth: Optional[float] = None
    # Ambient Light [range 0..2].
    lightingAmbientLight: Optional[float] = None
    # Diffuse Reflection [range 0..2].
    materialDiffuse: Optional[float] = None
    # Specular Reflection [range 0..2].
    materialSpecular: Optional[float] = None
    # Highlight Sharpness [range 1..100].
    materialHighlightSharpness: Optional[float] = None
    # Random Seed [range 0..10000].
    randomSeed: Optional[float] = None

@dataclass
class CreateShiftChannelsOptions:
    """Request to create the `Shift Channels` Channel effect."""
    # Take Alpha From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
    takeAlphaFrom: Optional[int] = None
    # Take Red From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
    takeRedFrom: Optional[int] = None
    # Take Green From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
    takeGreenFrom: Optional[int] = None
    # Take Blue From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
    takeBlueFrom: Optional[int] = None

@dataclass
class CreateSimpleChokerOptions:
    """Request to create the `Simple Choker` Matte effect."""
    # View (0: Final Output, 1: Matte).
    view: Optional[int] = None
    # Choke Matte [range -100..100].
    chokeMatte: Optional[float] = None

@dataclass
class CreateSlantOptions:
    """Request to create the `Slant` Distort effect."""
    # Slant [range -1000..1000].
    slant: Optional[float] = None
    # Stretching.
    stretching: Optional[bool] = None
    # Height [range -1000..1000].
    height: Optional[float] = None
    # Floor.
    floor: Optional[Vector2] = None
    # Set Color.
    setColor: Optional[bool] = None
    # Color.
    color: Optional[Color4] = None

@dataclass
class CreateSliderControlOptions:
    """Request to create the `Slider Control` Expression Controls effect."""
    # Slider [range -1000000..1000000].
    slider: Optional[float] = None

@dataclass
class CreateSmartBlurOptions:
    """Request to create the `Smart Blur` Blur & Sharpen effect."""
    # Radius [range 0..100].
    radius: Optional[float] = None
    # Threshold [range 0..100].
    threshold: Optional[float] = None
    # Mode (0: Normal, 1: Edge Only, 2: Overlay Edge).
    mode: Optional[int] = None

@dataclass
class CreateSmearOptions:
    """Request to create the `Smear` Distort effect."""
    # Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
    sourceMask: Optional[int] = None
    # Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
    boundaryMask: Optional[int] = None
    # Mask Offset.
    maskOffset: Optional[Vector2] = None
    # Mask Rotation.
    maskRotation: Optional[float] = None
    # Mask Scale [range 1..1000].
    maskScale: Optional[float] = None
    # Percent [range 0..100].
    percent: Optional[float] = None
    # Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
    elasticity: Optional[int] = None
    # Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).
    interpolation: Optional[int] = None

@dataclass
class CreateSnowfallOptions:
    """Request to create the `Snowfall` Simulation effect."""
    # Flakes [range 0..200000].
    flakes: Optional[float] = None
    # Size [range 0..50].
    size: Optional[float] = None
    # Variation % (Size) [range 0..100].
    sizeVariation: Optional[float] = None
    # Scene Depth [range 0..20000].
    sceneDepth: Optional[float] = None
    # Speed [range 0..5000].
    speed: Optional[float] = None
    # Variation % (Speed) [range 0..100].
    speedVariation: Optional[float] = None
    # Wind [range -5000..5000].
    wind: Optional[float] = None
    # Variation % (Wind) [range 0..100].
    windVariation: Optional[float] = None
    # Spread [range 0..1000].
    spread: Optional[float] = None
    # Amount [range 0..100].
    wiggleWiggleAmount: Optional[float] = None
    # Variation % (Amount) [range 0..100].
    wiggleWiggleAmountVariation: Optional[float] = None
    # Frequency [range 0..20].
    wiggleWiggleFrequency: Optional[float] = None
    # Variation % (Frequency) [range 0..100].
    wiggleWiggleFrequencyVariation: Optional[float] = None
    # Stochastic Wiggle.
    wiggleStochasticWiggle: Optional[bool] = None
    # Flake Flatness % [range 0..100].
    wiggleFlakeFlatness: Optional[float] = None
    # Color.
    color: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Influence % [range 0..100].
    backgroundIlluminationInfluence: Optional[float] = None
    # Spread Width [range 0..1000].
    backgroundIlluminationSpreadWidth: Optional[float] = None
    # Spread Height [range 0..1000].
    backgroundIlluminationSpreadHeight: Optional[float] = None
    # Transfer Mode (0: Composite, 1: Lighten).
    transferMode: Optional[int] = None
    # Composite With Original.
    compositeWithOriginal: Optional[bool] = None
    # Offset.
    extrasOffset: Optional[Vector2] = None
    # Ground Level % [range 0..100].
    extrasGroundLevel: Optional[float] = None
    # Embed Depth % [range 0..100].
    extrasEmbedDepth: Optional[float] = None
    # Random Seed [range 0..10000].
    extrasRandomSeed: Optional[float] = None

@dataclass
class CreateSolidCompositeOptions:
    """Request to create the `Solid Composite` Channel effect."""
    # Source Opacity [range 0..100].
    sourceOpacity: Optional[float] = None
    # Color.
    color: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Color, 11: Luminosity).
    blendingMode: Optional[int] = None

@dataclass
class CreateSourceCompositeOptions:
    """Request to create the `Source Composite` Channel effect."""
    # Top Layer.
    topLayer: Optional[int] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Composite Original (0: In Front, 1: In Back, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Darken, 9: Lighten, 10: Difference, 11: Hue, 12: Saturation, 13: Color, 14: Luminosity, 15: Stencil Alpha).
    compositeOriginal: Optional[int] = None
    # RGB Only.
    rgbOnly: Optional[bool] = None

@dataclass
class CreateSphereWrapOptions:
    """Request to create the `Sphere Wrap` Perspective effect."""
    # Radius [range 0..4000].
    radius: Optional[float] = None
    # Offset.
    offset: Optional[Vector2] = None
    # Rotation X.
    rotationX: Optional[float] = None
    # Rotation Y.
    rotationY: Optional[float] = None
    # Rotation Z.
    rotationZ: Optional[float] = None
    # Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).
    rotationOrder: Optional[int] = None
    # Render (0: Full, 1: Outside, 2: Inside).
    render: Optional[int] = None
    # Light Intensity [range 0..400].
    lightIntensity: Optional[float] = None
    # Light Color.
    lightColor: Optional[Color4] = None
    # Light Height [range -90..90].
    lightHeight: Optional[float] = None
    # Light Direction.
    lightDirection: Optional[float] = None
    # Ambient [range 0..200].
    ambient: Optional[float] = None
    # Diffuse [range 0..200].
    diffuse: Optional[float] = None
    # Specular [range 0..200].
    specular: Optional[float] = None
    # Roughness [range 0.001..0.5].
    roughness: Optional[float] = None
    # Metal [range 0..100].
    metal: Optional[float] = None
    # Reflective [range 0..100].
    reflective: Optional[float] = None
    # Reflection Map.
    reflectionMap: Optional[int] = None
    # Internal Shadows [range 0..100].
    internalShadows: Optional[float] = None
    # Transparency Falloff [range 0..100].
    transparencyFalloff: Optional[float] = None

@dataclass
class CreateSpherizeOptions:
    """Request to create the `Spherize` Distort effect."""
    # Radius [range 0..2500].
    radius: Optional[float] = None
    # Center of Sphere.
    center: Optional[Vector2] = None

@dataclass
class CreateSpillSuppressorOptions:
    """Request to create the `Spill Suppressor` Obsolete effect."""
    # Color To Suppress.
    colorToSuppress: Optional[Color4] = None
    # Color Accuracy (0: Faster, 1: Better).
    colorAccuracy: Optional[int] = None
    # Suppression [range 0..200].
    suppression: Optional[float] = None

@dataclass
class CreateSplitWarpOptions:
    """Request to create the `Split Warp` Distort effect."""
    # Point A.
    pointA: Optional[Vector2] = None
    # Point B.
    pointB: Optional[Vector2] = None
    # Split [range 0..1000].
    split: Optional[float] = None

@dataclass
class CreateSpriteOptions:
    """Create a sprite."""
    # The texture path (relative to the mapset).
    path: str
    # The sprite anchor origin.
    origin: OsbOrigin
    # The initial position; omitted means the sprite's default.
    position: Optional[Vector2] = None
    # The target layer name.
    layer: Optional[str] = None

@dataclass
class CreateStarfieldOptions:
    """Request to create the `Starfield` Simulation effect."""
    # Grid Spacing [range 1..100].
    gridSpacing: Optional[float] = None
    # Size [range 0..1000].
    size: Optional[float] = None
    # Shading [range -100..100].
    shading: Optional[float] = None
    # Scatter [range 0..1000].
    scatter: Optional[float] = None
    # Speed [range -10..10].
    speed: Optional[float] = None
    # Phase.
    phase: Optional[float] = None
    # Blend w. Original [range 0..100].
    blendWithOriginal: Optional[float] = None

@dataclass
class CreateStereo3DControlsOptions:
    """Request to create the `Stereo 3D Controls` Expression Controls effect."""
    # Configuration (0: Stereo Pair (Left & Right), 1: Center & Right, 2: Center & Left).
    configuration: Optional[int] = None
    # Stereo Scene Depth [range 0..100].
    sceneDepth: Optional[float] = None
    # Enable Convergence.
    convergence: Optional[bool] = None
    # Convergence Of (0: Camera Point of Interest, 1: Camera Zoom Plane).
    convergenceOf: Optional[int] = None
    # Convergence Z Offset [range -100000..100000].
    zOffset: Optional[float] = None

@dataclass
class CreateStereoMixerOptions:
    """Request to create the `Stereo Mixer` Audio effect."""
    # Left Level [range 0..400].
    leftLevel: Optional[float] = None
    # Right Level [range 0..400].
    rightLevel: Optional[float] = None
    # Left Pan [range -100..100].
    leftPan: Optional[float] = None
    # Right Pan [range -100..100].
    rightPan: Optional[float] = None
    # Invert Phase.
    invertPhase: Optional[bool] = None

@dataclass
class CreateStrobeLightOptions:
    """Request to create the `Strobe Light` Stylize effect."""
    # Strobe Color.
    strobeColor: Optional[Color4] = None
    # Blend With Original [range 0..100].
    blendWithOriginal: Optional[float] = None
    # Strobe Duration (secs) [range 0..30].
    strobeDuration: Optional[float] = None
    # Strobe Period (secs) [range 0..30].
    strobePeriod: Optional[float] = None
    # Random Strobe Probability [range 0..100].
    randomStrobeProbability: Optional[float] = None
    # Strobe (0: Operates On Color Only, 1: Makes Layer Transparent).
    strobe: Optional[int] = None
    # Strobe Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: Screen, 6: Lighten, 7: Darken).
    strobeOperator: Optional[int] = None
    # Random Seed [range 0..100000].
    randomSeed: Optional[float] = None

@dataclass
class CreateStrokeOptions:
    """Request to create the `Stroke` Generate effect."""
    # Path.
    path: Optional[float] = None
    # All Masks.
    allMasks: Optional[bool] = None
    # Stroke Sequentially.
    strokeSequentially: Optional[bool] = None
    # Color.
    color: Optional[Color4] = None
    # Brush Size [range 0..200].
    brushSize: Optional[float] = None
    # Brush Hardness [range 0..100].
    brushHardness: Optional[float] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Start [range 0..100].
    start: Optional[float] = None
    # End [range 0..100].
    end: Optional[float] = None
    # Spacing [range 0..100].
    spacing: Optional[float] = None
    # Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
    paintStyle: Optional[int] = None

@dataclass
class CreateSurfaceFibersOptions:
    """Request to create the `Surface Fibers` Simulation effect."""
    # Length [range 0..2000].
    length: Optional[float] = None
    # Thickness [range 0.05..20].
    thickness: Optional[float] = None
    # Weight [range -10..10].
    weight: Optional[float] = None
    # Constant Mass.
    constantMass: Optional[bool] = None
    # Density [range 0..10000].
    density: Optional[float] = None
    # Map Strength [range 0..100].
    hairfallMapMapStrength: Optional[float] = None
    # Map Layer.
    hairfallMapMapLayer: Optional[int] = None
    # Map Property (0: Length, 1: Thickness, 2: Density).
    hairfallMapMapProperty: Optional[int] = None
    # Map Softness [range 0..1000].
    hairfallMapMapSoftness: Optional[float] = None
    # Add Noise [range 0..100].
    hairfallMapAddNoise: Optional[float] = None
    # Color.
    hairColorHairColor: Optional[Color4] = None
    # Brightness [range 0..4000].
    hairColorBrightness: Optional[float] = None
    # Opacity [range 0..100].
    hairColorOpacity: Optional[float] = None
    # Color Inheritance [range 0..100].
    hairColorColorInheritance: Optional[float] = None
    # Light Intensity [range 0..4000].
    lightLightIntensity: Optional[float] = None
    # Light Direction.
    lightLightDirection: Optional[float] = None
    # Ambient [range 0..100].
    shadingAmbient: Optional[float] = None
    # Diffuse [range 0..100].
    shadingDiffuse: Optional[float] = None
    # Specular [range 0..100].
    shadingSpecular: Optional[float] = None
    # Roughness [range 0..100].
    shadingRoughness: Optional[float] = None
    # Random Seed [range 0..10000].
    randomSeed: Optional[float] = None

@dataclass
class CreateSurfaceSpotlightOptions:
    """Request to create the `Surface Spotlight` Perspective effect."""
    # From.
    from_: Optional[Vector2] = None
    # To.
    to: Optional[Vector2] = None
    # Height [range 0..1000].
    height: Optional[float] = None
    # Cone Angle [range 0.1..89.9].
    coneAngle: Optional[float] = None
    # Edge Softness [range 0..100].
    edgeSoftness: Optional[float] = None
    # Color.
    color: Optional[Color4] = None
    # Intensity [range 0..400].
    intensity: Optional[float] = None
    # Render (0: Light, 1: Light Only).
    render: Optional[int] = None
    # Gel Layer.
    gelLayer: Optional[int] = None

@dataclass
class CreateTemporalBlendOptions:
    """Request to create the `Temporal Blend` Time effect."""
    # Forward Steps [range 0..45].
    forwardSteps: Optional[float] = None
    # Backward Steps [range 0..45].
    backwardSteps: Optional[float] = None
    # Native Motion Blur (0: Off, 1: On).
    nativeMotionBlur: Optional[int] = None

@dataclass
class CreateTemporalMotionBlurOptions:
    """Request to create the `Temporal Motion Blur` Time effect."""
    # Motion Blur Levels [range 2..64].
    motionBlurLevels: Optional[float] = None
    # Override Shutter Angle.
    overrideShutterAngle: Optional[bool] = None
    # Shutter Angle [range 0..3600].
    shutterAngle: Optional[float] = None
    # Shutter Phase [range -3600..3600].
    shutterPhase: Optional[float] = None
    # Native Motion Blur (0: Off, 1: On).
    nativeMotionBlur: Optional[int] = None

@dataclass
class CreateTexturizeOptions:
    """Request to create the `Texturize` Stylize effect."""
    # Texture Layer.
    textureLayer: Optional[int] = None
    # Light Direction.
    lightDirection: Optional[float] = None
    # Texture Contrast [range 0..2].
    textureContrast: Optional[float] = None
    # Texture Placement (0: Tile Texture, 1: Center Texture, 2: Stretch Texture to Fit).
    texturePlacement: Optional[int] = None

@dataclass
class CreateThresholdOptions:
    """Request to create the `Threshold` Stylize effect."""
    # Level [range 0..255].
    level: Optional[float] = None

@dataclass
class CreateTileGridOptions:
    """Request to create the `Tile Grid` Distort effect."""
    # Horizontal Scale [range 1..1000].
    horizontalScale: Optional[float] = None
    # Vertical Scale [range 1..1000].
    verticalScale: Optional[float] = None
    # Tile Size [range 0.5..100].
    tileSize: Optional[float] = None
    # Rotation.
    rotation: Optional[float] = None
    # Cut Tiles.
    cutTiles: Optional[bool] = None

@dataclass
class CreateTimeDifferenceOptions:
    """Request to create the `Time Difference` Time effect."""
    # Target.
    targetLayer: Optional[int] = None
    # Time Offset (sec) [range -30..30].
    timeOffset: Optional[float] = None
    # Contrast [range 0..100].
    contrast: Optional[float] = None
    # Absolute Difference.
    absoluteDifference: Optional[bool] = None
    # Alpha Channel (0: Original, 1: Target, 2: Blend, 3: Max, 4: Full On, 5: Lightness Of Result, 6: Max Of Result, 7: Alpha Difference, 8: Alpha Difference Only).
    alphaChannel: Optional[int] = None

@dataclass
class CreateTimeDisplacementOptions:
    """Request to create the `Time Displacement` Time effect."""
    # Time Displacement Layer.
    displacementMapLayer: Optional[int] = None
    # Max Displacement Time (sec) [range -30..30].
    maxDisplacementTime: Optional[float] = None
    # Time Resolution (fps) [range 1..999].
    timeResolution: Optional[float] = None
    # Stretch Map To Fit.
    stretchMap: Optional[bool] = None

@dataclass
class CreateTimecodeOptions:
    """Request to create the `Timecode` Text effect."""
    # Display Format (0: SMPTE HH:MM:SS:FF, 1: Frames, 2: Feet + Frames (35mm), 3: Feet + Frames (16mm)).
    displayFormat: Optional[int] = None
    # Time Source (0: Layer Source, 1: Composition, 2: Custom).
    timeSource: Optional[int] = None
    # Time Units [range 1..120].
    timeUnits: Optional[float] = None
    # Drop Frame.
    dropFrame: Optional[bool] = None
    # Starting Frame [range -1000000..1000000].
    startingFrame: Optional[float] = None
    # Text Position.
    textPosition: Optional[Vector2] = None
    # Text Size [range 0..512].
    textSize: Optional[float] = None
    # Text Color.
    textColor: Optional[Color4] = None
    # Show Box.
    showBox: Optional[bool] = None
    # Box Color.
    boxColor: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Composite on Original.
    renderOnOriginal: Optional[bool] = None

@dataclass
class CreateTimewarpOptions:
    """Request to create the `Timewarp` Time effect."""
    # Method (0: Whole Frames, 1: Frame Mix, 2: Pixel Motion).
    method: Optional[int] = None
    # Adjust Time By (0: Speed, 1: Source Frame).
    adjustTimeBy: Optional[int] = None
    # Speed [range -10000..10000].
    speed: Optional[float] = None
    # Source Frame [range -100000..100000].
    sourceFrame: Optional[float] = None
    # Vector Detail [range 0..100].
    tuningVectorDetail: Optional[float] = None
    # Global Smoothness [range 0..1].
    tuningSmoothingGlobalSmoothness: Optional[float] = None
    # Local Smoothness [range 0..1].
    tuningSmoothingLocalSmoothness: Optional[float] = None
    # Smoothing Iterations [range 0..200].
    tuningSmoothingSmoothingIterations: Optional[float] = None
    # Build From One Image.
    tuningBuildFromOneImage: Optional[bool] = None
    # Correct Luminance Changes.
    tuningCorrectLuminanceChanges: Optional[bool] = None
    # Filtering (0: Normal, 1: Extreme).
    tuningFiltering: Optional[int] = None
    # Error Threshold [range 0..100].
    tuningErrorThreshold: Optional[float] = None
    # Block Size [range 4..64].
    tuningBlockSize: Optional[float] = None
    # Red Weighting [range 0..1].
    tuningWeightingRedWeighting: Optional[float] = None
    # Green Weighting [range 0..1].
    tuningWeightingGreenWeighting: Optional[float] = None
    # Blue Weighting [range 0..1].
    tuningWeightingBlueWeighting: Optional[float] = None
    # Enable Motion Blur.
    motionBlurEnableMotionBlur: Optional[bool] = None
    # Shutter Control (0: Automatic, 1: Manual).
    motionBlurShutterControl: Optional[int] = None
    # Shutter Angle [range 0..720].
    motionBlurShutterAngle: Optional[float] = None
    # Shutter Samples [range 1..64].
    motionBlurShutterSamples: Optional[float] = None
    # Matte Layer.
    matteLayer: Optional[int] = None
    # Matte Channel (0: Alpha, 1: Inverted Alpha, 2: Luminance, 3: Inverted Luminance).
    matteChannel: Optional[int] = None
    # Warp Layer.
    warpLayer: Optional[int] = None
    # Show (0: Normal, 1: Foreground Only, 2: Background Only, 3: Matte).
    show: Optional[int] = None
    # Left Crop [range 0..4000].
    sourceCropsLeftCrop: Optional[float] = None
    # Right Crop [range 0..4000].
    sourceCropsRightCrop: Optional[float] = None
    # Bottom Crop [range 0..4000].
    sourceCropsBottomCrop: Optional[float] = None
    # Top Crop [range 0..4000].
    sourceCropsTopCrop: Optional[float] = None

@dataclass
class CreateTintOptions:
    """Request to create the `Tint` Color Correction effect."""
    # Map Black To.
    black: Optional[Color4] = None
    # Map White To.
    white: Optional[Color4] = None
    # Amount to Tint [range 0..100].
    amount: Optional[float] = None

@dataclass
class CreateToneOptions:
    """Request to create the `Tone` Audio effect."""
    # Waveform Options (0: Sine, 1: Triangle, 2: Saw, 3: Square, 4: White Noise).
    waveformOptions: Optional[int] = None
    # Frequency 1 [range 0..22000].
    frequency1: Optional[float] = None
    # Frequency 2 [range 0..22000].
    frequency2: Optional[float] = None
    # Frequency 3 [range 0..22000].
    frequency3: Optional[float] = None
    # Frequency 4 [range 0..22000].
    frequency4: Optional[float] = None
    # Frequency 5 [range 0..22000].
    frequency5: Optional[float] = None
    # Level [range 0..100].
    level: Optional[float] = None

@dataclass
class CreateTrackedShapeMatteOptions:
    """Request to create the `Tracked Shape Matte` Matte effect."""
    # Blend mode (0: Add, 1: Subtract, 2: Intersect, 3: Difference).
    blendMode: Optional[int] = None
    # Invert.
    invert: Optional[bool] = None
    # Render edge width.
    renderEdgeWidth: Optional[bool] = None
    # Render type (0: Shape cutout, 1: Color composite, 2: Color shape cutout).
    renderType: Optional[int] = None
    # Shape colour.
    shapeColour: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None

@dataclass
class CreateTransformOptions:
    """Request to create the `Transform` Distort effect."""
    # Anchor Point.
    anchor: Optional[Vector2] = None
    # Position.
    position: Optional[Vector2] = None
    # Uniform Scale.
    uniform: Optional[bool] = None
    # Scale Height [range -30000..30000].
    scaleHeight: Optional[float] = None
    # Scale Width [range -30000..30000].
    scaleWidth: Optional[float] = None
    # Skew [range -70..70].
    skew: Optional[float] = None
    # Skew Axis.
    skewAxis: Optional[float] = None
    # Rotation.
    rotation: Optional[float] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Use Composition's Shutter Angle.
    useCompositionShutterAngle: Optional[bool] = None
    # Shutter Angle [range 0..720].
    shutterAngle: Optional[float] = None
    # Sampling (0: Bilinear, 1: Bicubic).
    sampling: Optional[int] = None

@dataclass
class CreateTritoneOptions:
    """Request to create the `Tritone` Color Correction effect."""
    # Highlights.
    highlights: Optional[Color4] = None
    # Midtones.
    midtones: Optional[Color4] = None
    # Shadows.
    shadows: Optional[Color4] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateTurbulentDisplaceOptions:
    """Request to create the `Turbulent Displace` Distort effect."""
    # Displacement (0: Turbulent, 1: Bulge, 2: Twist, 3: Turbulent Smoother, 4: Bulge Smoother, 5: Twist Smoother, 6: Vertical Displacement, 7: Horizontal Displacement, 8: Cross Displacement).
    displacement: Optional[int] = None
    # Amount [range -10000..10000].
    amount: Optional[float] = None
    # Size [range 2..4000].
    size: Optional[float] = None
    # Offset (Turbulence).
    offset: Optional[Vector2] = None
    # Complexity [range 1..10].
    complexity: Optional[float] = None
    # Evolution.
    evolution: Optional[float] = None
    # Cycle Evolution.
    evolutionOptionsCycleEvolution: Optional[bool] = None
    # Cycle (in Revolutions) [range 1..1000].
    evolutionOptionsCycle: Optional[float] = None
    # Random Seed [range 0..100000].
    evolutionOptionsRandomSeed: Optional[float] = None
    # Pinning (0: None, 1: Pin All, 2: Pin Horizontal, 3: Pin Vertical, 4: Pin Left, 5: Pin Top, 6: Pin Right, 7: Pin Bottom, 8: Pin All Locked, 9: Pin Horizontal Locked, 10: Pin Vertical Locked, 11: Pin Left Locked, 12: Pin Top Locked, 13: Pin Right Locked, 14: Pin Bottom Locked).
    pinning: Optional[int] = None
    # Resize Layer.
    resizeLayer: Optional[bool] = None
    # Antialiasing for Best Quality (0: Low, 1: High).
    antialiasing: Optional[int] = None

@dataclass
class CreateTurbulentNoiseOptions:
    """Request to create the `Turbulent Noise` Noise & Grain effect."""
    # Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).
    fractalType: Optional[int] = None
    # Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).
    noiseType: Optional[int] = None
    # Invert.
    invert: Optional[bool] = None
    # Contrast [range 0..10000].
    contrast: Optional[float] = None
    # Brightness [range -10000..10000].
    brightness: Optional[float] = None
    # Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).
    overflow: Optional[int] = None
    # Rotation.
    transformRotation: Optional[float] = None
    # Uniform Scaling.
    transformUniformScaling: Optional[bool] = None
    # Scale [range 1..10000].
    transformScale: Optional[float] = None
    # Scale Width [range 1..10000].
    transformScaleWidth: Optional[float] = None
    # Scale Height [range 1..10000].
    transformScaleHeight: Optional[float] = None
    # Offset Turbulence.
    transformOffset: Optional[Vector2] = None
    # Perspective Offset.
    transformPerspectiveOffset: Optional[bool] = None
    # Complexity [range 1..20].
    complexity: Optional[float] = None
    # Sub Influence (%) [range 0..100].
    subSettingsSubInfluence: Optional[float] = None
    # Sub Scaling [range 10..10000].
    subSettingsSubScaling: Optional[float] = None
    # Evolution.
    evolution: Optional[float] = None
    # Turbulence Factor [range 0..10].
    evolutionOptionsTurbulenceFactor: Optional[float] = None
    # Random Seed [range 0..100000].
    evolutionOptionsRandomSeed: Optional[float] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).
    blendingMode: Optional[int] = None
    # Blend With Original [range 0..100].
    blend: Optional[float] = None

@dataclass
class CreateTwirlLegacyOptions:
    """Request to create the `Twirl (Legacy)` Distort effect."""
    # Angle.
    angle: Optional[float] = None
    # Twirl Radius [range 0..100].
    radius: Optional[float] = None
    # Twirl Center.
    center: Optional[Vector2] = None

@dataclass
class CreateTwirlOptions:
    """Request to create the `Twirl` Distort effect."""
    # Angle.
    angle: Optional[float] = None
    # Twirl Radius [range 0..100].
    radius: Optional[float] = None
    # Twirl Center.
    center: Optional[Vector2] = None

@dataclass
class CreateTwistWipeOptions:
    """Request to create the `Twist Wipe` Transition effect."""
    # Completion [range 0..100].
    completion: Optional[float] = None
    # Backside.
    backside: Optional[int] = None
    # Shading.
    shading: Optional[bool] = None
    # Center.
    center: Optional[Vector2] = None
    # Axis.
    axis: Optional[float] = None

@dataclass
class CreateTwoPointBendOptions:
    """Request to create the `Two-Point Bend` Distort effect."""
    # Bend.
    bend: Optional[float] = None
    # Start.
    start: Optional[Vector2] = None
    # End.
    end: Optional[Vector2] = None
    # Render Prestart (0: None, 1: Static).
    renderPrestart: Optional[int] = None
    # Distort (0: Normal, 1: Preserve Length).
    distort: Optional[int] = None

@dataclass
class CreateUnmultOptions:
    """Request to create the `Unmult` Keying effect."""
    # Background Color (0: Black, 1: White).
    backgroundColor: Optional[int] = None
    # Black Level [range 0..100].
    blackLevel: Optional[float] = None
    # White Level [range 0..100].
    whiteLevel: Optional[float] = None
    # Softness [range 0..100].
    softness: Optional[float] = None
    # Remove Color Matting.
    removeColorMatting: Optional[bool] = None
    # Clip HDR Results.
    clipHdrResults: Optional[bool] = None

@dataclass
class CreateUnsharpMaskOptions:
    """Request to create the `Unsharp Mask` Blur & Sharpen effect."""
    # Amount [range 0..500].
    amount: Optional[float] = None
    # Radius [range 0.1..500].
    radius: Optional[float] = None
    # Threshold [range 0..255].
    threshold: Optional[float] = None

@dataclass
class CreateVRBlurOptions:
    """Request to create the `VR Blur` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Horizontal Field of View [range 1..360].
    horizontalFieldOfView: Optional[float] = None
    # Vertical Field of View [range 1..180].
    verticalFieldOfView: Optional[float] = None
    # Blurriness [range 0..1000].
    blurriness: Optional[float] = None

@dataclass
class CreateVRChromaticAberrationsOptions:
    """Request to create the `VR Chromatic Aberrations` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Horizontal Field of View [range 1..360].
    horizontalFieldOfView: Optional[float] = None
    # Vertical Field of View [range 1..180].
    verticalFieldOfView: Optional[float] = None
    # Center Tilt.
    centerTilt: Optional[float] = None
    # Center Pan.
    centerPan: Optional[float] = None
    # Aberration (Red) [range -100..100].
    aberrationRed: Optional[float] = None
    # Aberration (Green) [range -100..100].
    aberrationGreen: Optional[float] = None
    # Aberration (Blue) [range -100..100].
    aberrationBlue: Optional[float] = None
    # Falloff Distance [range 0..100].
    falloff: Optional[float] = None
    # Falloff Invert.
    falloffInvert: Optional[bool] = None

@dataclass
class CreateVRColorGradientsOptions:
    """Request to create the `VR Color Gradients` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Horizontal Field of View [range 1..360].
    horizontalFieldOfView: Optional[float] = None
    # Vertical Field of View [range 1..180].
    verticalFieldOfView: Optional[float] = None
    # Enable Point 1.
    enablePoint1: Optional[bool] = None
    # Point 1.
    point1: Optional[Vector2] = None
    # Color 1.
    color1: Optional[Color4] = None
    # Enable Point 2.
    enablePoint2: Optional[bool] = None
    # Point 2.
    point2: Optional[Vector2] = None
    # Color 2.
    color2: Optional[Color4] = None
    # Enable Point 3.
    enablePoint3: Optional[bool] = None
    # Point 3.
    point3: Optional[Vector2] = None
    # Color 3.
    color3: Optional[Color4] = None
    # Enable Point 4.
    enablePoint4: Optional[bool] = None
    # Point 4.
    point4: Optional[Vector2] = None
    # Color 4.
    color4: Optional[Color4] = None
    # Enable Point 5.
    enablePoint5: Optional[bool] = None
    # Point 5.
    point5: Optional[Vector2] = None
    # Color 5.
    color5: Optional[Color4] = None
    # Gradient Power [range 0.1..10].
    blend: Optional[float] = None
    # Gradient Blend [range 0..100].
    gradientBlend: Optional[float] = None
    # Enable Point 6.
    enablePoint6: Optional[bool] = None
    # Point 6.
    point6: Optional[Vector2] = None
    # Color 6.
    color6: Optional[Color4] = None
    # Enable Point 7.
    enablePoint7: Optional[bool] = None
    # Point 7.
    point7: Optional[Vector2] = None
    # Color 7.
    color7: Optional[Color4] = None
    # Enable Point 8.
    enablePoint8: Optional[bool] = None
    # Point 8.
    point8: Optional[Vector2] = None
    # Color 8.
    color8: Optional[Color4] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).
    blendingMode: Optional[int] = None

@dataclass
class CreateVRConverterOptions:
    """Request to create the `VR Converter` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Source Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
    sourceProjection: Optional[int] = None
    # Source Horizontal FOV [range 1..360].
    sourceHorizontalFov: Optional[float] = None
    # Target Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
    targetProjection: Optional[int] = None
    # Target Horizontal FOV [range 1..360].
    targetHorizontalFov: Optional[float] = None
    # Output Frame Width [range 0..16384].
    outputFrameWidth: Optional[float] = None
    # Tilt (X Axis).
    tilt: Optional[float] = None
    # Pan (Y Axis).
    pan: Optional[float] = None
    # Roll (Z Axis).
    roll: Optional[float] = None
    # Invert Rotation.
    invertRotation: Optional[bool] = None
    # Source FullDome FOV [range 1..360].
    sourceFullDomeFov: Optional[float] = None
    # Target FullDome FOV [range 1..360].
    targetFullDomeFov: Optional[float] = None

@dataclass
class CreateVRDeNoiseOptions:
    """Request to create the `VR De-Noise` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Horizontal Field of View [range 1..360].
    horizontalFieldOfView: Optional[float] = None
    # Vertical Field of View [range 1..180].
    verticalFieldOfView: Optional[float] = None
    # Noise Type (0: Random Valued, 1: Salt-and-Pepper).
    noiseType: Optional[int] = None
    # Noise Level [range 0..100].
    noiseLevel: Optional[float] = None
    # Detail [range 0..100].
    detail: Optional[float] = None

@dataclass
class CreateVRDigitalGlitchOptions:
    """Request to create the `VR Digital Glitch` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Horizontal Field of View [range 1..360].
    horizontalFieldOfView: Optional[float] = None
    # Vertical Field of View [range 1..180].
    verticalFieldOfView: Optional[float] = None
    # POI Scale [range 0..1000].
    poiScale: Optional[float] = None
    # POI Aspect [range 0.01..100].
    poiAspect: Optional[float] = None
    # Master Amplitude [range 0..500].
    masterAmplitude: Optional[float] = None
    # Distortion Rate [range 0..60].
    distortionRate: Optional[float] = None
    # Distortion Complexity [range 1..100].
    distortionComplexity: Optional[float] = None
    # Distortion Evolution.
    distortionEvolution: Optional[float] = None
    # Cycle Evolution.
    evolutionOptionsCycleEvolution: Optional[bool] = None
    # Cycle (in Revolutions) [range 1..1000].
    evolutionOptionsCycle: Optional[float] = None
    # Geometric Distortion [range 0..100].
    geometricDistortion: Optional[float] = None
    # Geometry Distortion X [range 0..400].
    geometryDistortionX: Optional[float] = None
    # Geometry Distortion Y [range 0..400].
    geometryDistortionY: Optional[float] = None
    # Geometry Distortion Z [range 0..400].
    geometryDistortionZ: Optional[float] = None
    # Horizontal Displacement [range 0..400].
    geometricHorizontalDisplacement: Optional[float] = None
    # Vertical Displacement [range 0..400].
    geometricVerticalDisplacement: Optional[float] = None
    # Color Distortion [range 0..100].
    colorDistortion: Optional[float] = None
    # Color Evolution.
    colorEvolution: Optional[float] = None
    # Red Offset [range -10..10].
    colorRedOffset: Optional[float] = None
    # Green Offset [range -10..10].
    colorGreenOffset: Optional[float] = None
    # Blue Offset [range -10..10].
    colorBlueOffset: Optional[float] = None
    # Scanlines [range 0..100].
    scanlines: Optional[float] = None
    # Scanline Spacing [range 2..100].
    scanlineSpacing: Optional[float] = None
    # Target Tilt.
    targetTilt: Optional[float] = None
    # Target Pan.
    targetPan: Optional[float] = None
    # Target Radius [range 0..180].
    targetRadius: Optional[float] = None
    # Target Feather [range 0..180].
    targetFeather: Optional[float] = None
    # Scale X [range 1..10000].
    transformScaleX: Optional[float] = None
    # Scale Y [range 1..10000].
    transformScaleY: Optional[float] = None
    # Scale Z [range 1..10000].
    transformScaleZ: Optional[float] = None
    # Translate X [range -10000..10000].
    transformTranslateX: Optional[float] = None
    # Translate Y [range -10000..10000].
    transformTranslateY: Optional[float] = None
    # Translate Z [range -10000..10000].
    transformTranslateZ: Optional[float] = None
    # Sub Influence [range 0..100].
    subSettingsSubInfluence: Optional[float] = None
    # Sub Scaling [range 10..100].
    subSettingsSubScaling: Optional[float] = None
    # Noise Strength [range 0..100].
    noiseStrength: Optional[float] = None
    # Noise Quantity [range 0..100].
    noiseQuantity: Optional[float] = None
    # Noise Scale [range 1..100].
    noiseScale: Optional[float] = None
    # Noise Evolution.
    noiseEvolution: Optional[float] = None
    # Color Noise [range 0..100].
    noiseColorNoise: Optional[float] = None
    # Random Seed [range 0..10000].
    randomSeed: Optional[float] = None

@dataclass
class CreateVRFractalNoiseOptions:
    """Request to create the `VR Fractal Noise` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Horizontal Field of View [range 1..360].
    horizontalFieldOfView: Optional[float] = None
    # Vertical Field of View [range 1..180].
    verticalFieldOfView: Optional[float] = None
    # Fractal Type (0: Basic, 1: Turbulent Sharp, 2: Max, 3: Strings).
    fractalType: Optional[int] = None
    # Contrast [range 0..10000].
    contrast: Optional[float] = None
    # Brightness [range -10000..10000].
    brightness: Optional[float] = None
    # Invert.
    invert: Optional[bool] = None
    # Complexity [range 1..20].
    complexity: Optional[float] = None
    # Evolution.
    evolution: Optional[float] = None
    # Scale [range 1..10000].
    transformScale: Optional[float] = None
    # Tilt (X Axis).
    transformTilt: Optional[float] = None
    # Pan (Y Axis).
    transformPan: Optional[float] = None
    # Roll (Z Axis).
    transformRoll: Optional[float] = None
    # Sub Influence [range 0..100].
    subSettingsSubInfluence: Optional[float] = None
    # Sub Scaling [range 10..100].
    subSettingsSubScaling: Optional[float] = None
    # Sub Tilt (X Axis).
    subSettingsSubTilt: Optional[float] = None
    # Sub Pan (Y Axis).
    subSettingsSubPan: Optional[float] = None
    # Sub Roll (Z Axis).
    subSettingsSubRoll: Optional[float] = None
    # Random Seed [range 0..10000].
    randomSeed: Optional[float] = None
    # Opacity [range 0..100].
    opacity: Optional[float] = None
    # Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).
    blendingMode: Optional[int] = None

@dataclass
class CreateVRGlowOptions:
    """Request to create the `VR Glow` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Horizontal Field of View [range 1..360].
    horizontalFieldOfView: Optional[float] = None
    # Vertical Field of View [range 1..180].
    verticalFieldOfView: Optional[float] = None
    # Luma Threshold [range 0..100].
    luminanceThreshold: Optional[float] = None
    # Glow Radius [range 0..1000].
    glowRadius: Optional[float] = None
    # Glow Brightness [range 0..1000].
    glowBrightness: Optional[float] = None
    # Glow Saturation [range 0..400].
    glowSaturation: Optional[float] = None
    # Use Tint Color.
    useTintColor: Optional[bool] = None
    # Tint Color.
    tintColor: Optional[Color4] = None

@dataclass
class CreateVRPlaneToSphereOptions:
    """Request to create the `VR Plane to Sphere` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Horizontal Field of View [range 1..360].
    horizontalFieldOfView: Optional[float] = None
    # Vertical Field of View [range 1..180].
    verticalFieldOfView: Optional[float] = None
    # Scale (Degrees) [range 1..179].
    scale: Optional[float] = None
    # Stereo Disparity (Degrees) [range -90..90].
    stereoDisparity: Optional[float] = None
    # Feather [range 0..100].
    feather: Optional[float] = None
    # Tilt (X Axis).
    tilt: Optional[float] = None
    # Pan (Y Axis).
    pan: Optional[float] = None
    # Roll (Z Axis).
    roll: Optional[float] = None
    # Projection Tilt (X Axis).
    rotateProjectionTilt: Optional[float] = None
    # Projection Pan (Y Axis).
    rotateProjectionPan: Optional[float] = None
    # Projection Roll (Z Axis).
    rotateProjectionRoll: Optional[float] = None

@dataclass
class CreateVRRotateSphereOptions:
    """Request to create the `VR Rotate Sphere` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Horizontal Field of View [range 1..360].
    horizontalFieldOfView: Optional[float] = None
    # Vertical Field of View [range 1..180].
    verticalFieldOfView: Optional[float] = None
    # Invert Rotation.
    invertRotation: Optional[bool] = None
    # Tilt (X Axis).
    tilt: Optional[float] = None
    # Pan (Y Axis).
    pan: Optional[float] = None
    # Roll (Z Axis).
    roll: Optional[float] = None

@dataclass
class CreateVRSharpenOptions:
    """Request to create the `VR Sharpen` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Horizontal Field of View [range 1..360].
    horizontalFieldOfView: Optional[float] = None
    # Vertical Field of View [range 1..180].
    verticalFieldOfView: Optional[float] = None
    # Sharpen Amount [range 0..100].
    sharpenAmount: Optional[float] = None

@dataclass
class CreateVRSphereToPlaneOptions:
    """Request to create the `VR Sphere to Plane` Immersive Video effect."""
    # Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
    frameLayout: Optional[int] = None
    # Input Format (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
    inputFormat: Optional[int] = None
    # Output Frame Width [range 0..16384].
    outputFrameWidth: Optional[float] = None
    # Output Frame Ratio [range 0..20].
    outputFrameRatio: Optional[float] = None
    # Horizontal FOV [range 1..179].
    horizontalFov: Optional[float] = None
    # Tilt (X Axis).
    tilt: Optional[float] = None
    # Pan (Y Axis).
    pan: Optional[float] = None
    # Roll (Z Axis).
    roll: Optional[float] = None
    # Invert Rotation.
    invertRotation: Optional[bool] = None

@dataclass
class CreateVariableRadialBlurOptions:
    """Request to create the `Variable Radial Blur` Blur & Sharpen effect."""
    # Type (0: Straight Zoom, 1: Fading Zoom, 2: Centered, 3: Rotate, 4: Rotate Fading).
    type: Optional[int] = None
    # Amount [range -100..100].
    amount: Optional[float] = None
    # Quality [range 1..100].
    quality: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None

@dataclass
class CreateVectorBlurOptions:
    """Request to create the `Vector Blur` Blur & Sharpen effect."""
    # Type (0: Natural, 1: Constant Length, 2: Perpendicular, 3: Direction Center, 4: Direction Fading).
    type: Optional[int] = None
    # Amount [range 0..500].
    amount: Optional[float] = None
    # Angle Offset.
    angleOffset: Optional[float] = None
    # Ridge Smoothness [range 0..100].
    ridgeSmoothness: Optional[float] = None
    # Vector Map.
    vectorMap: Optional[int] = None
    # Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
    property: Optional[int] = None
    # Map Softness [range 0..100].
    mapSoftness: Optional[float] = None

@dataclass
class CreateVegasOptions:
    """Request to create the `Vegas` Generate effect."""
    # Stroke (0: Image Contours, 1: Mask/Path).
    stroke: Optional[int] = None
    # Image Contours: Input Layer.
    inputLayer: Optional[int] = None
    # Image Contours: Invert Input.
    invertInput: Optional[bool] = None
    # Image Contours: If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
    ifLayerSizesDiffer: Optional[int] = None
    # Image Contours: Channel (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Alpha).
    channel: Optional[int] = None
    # Image Contours: Threshold [range 0..100].
    threshold: Optional[float] = None
    # Image Contours: Pre-Blur [range 0..100].
    preBlur: Optional[float] = None
    # Image Contours: Tolerance [range 0..1].
    tolerance: Optional[float] = None
    # Image Contours: Render (0: All Contours, 1: Selected Contour).
    renderMode: Optional[int] = None
    # Image Contours: Selected Contour [range 1..1000].
    selectedContour: Optional[float] = None
    # Image Contours: Shorter Contours Have (0: Same Number of Segments, 1: Fewer Segments).
    shorterContoursHave: Optional[int] = None
    # Mask/Path: Path.
    path: Optional[float] = None
    # Segments: Segments [range 1..1000].
    segments: Optional[float] = None
    # Segments: Length [range 0..1].
    length: Optional[float] = None
    # Segments: Segment Distribution (0: Bunched, 1: Even).
    segmentDistribution: Optional[int] = None
    # Segments: Rotation.
    rotation: Optional[float] = None
    # Segments: Random Phase.
    randomPhase: Optional[bool] = None
    # Segments: Random Seed [range 1..10000].
    randomSeed: Optional[float] = None
    # Rendering: Blend Mode (0: Transparent, 1: Over, 2: Under, 3: Stencil).
    blendMode: Optional[int] = None
    # Rendering: Color.
    color: Optional[Color4] = None
    # Rendering: Width [range 0..100].
    width: Optional[float] = None
    # Rendering: Hardness [range 0..1].
    hardness: Optional[float] = None
    # Rendering: Start Opacity [range 0..1].
    startOpacity: Optional[float] = None
    # Rendering: Mid-point Opacity [range 0..1].
    midpointOpacity: Optional[float] = None
    # Rendering: Mid-point Position [range 0..1].
    midpointPosition: Optional[float] = None
    # Rendering: End Opacity [range 0..1].
    endOpacity: Optional[float] = None

@dataclass
class CreateVenetianBlindsOptions:
    """Request to create the `Venetian Blinds` Transition effect."""
    # Transition Completion [range 0..100].
    completion: Optional[float] = None
    # Direction.
    direction: Optional[float] = None
    # Width [range 1..32000].
    width: Optional[float] = None
    # Feather [range 0..32000].
    feather: Optional[float] = None

@dataclass
class CreateVibranceOptions:
    """Request to create the `Vibrance` Color Correction effect."""
    # Vibrance [range -100..100].
    vibrance: Optional[float] = None
    # Saturation [range -100..100].
    saturation: Optional[float] = None

@dataclass
class CreateVideoLimiterOptions:
    """Request to create the `Video Limiter` Color Correction effect."""
    # Clip Level (0: 90%, 1: 95%, 2: 100%, 3: 105%, 4: 109%).
    clipLevel: Optional[int] = None
    # Clip Method (0: Luma, 1: Chroma, 2: Smart Limit).
    clipMethod: Optional[int] = None
    # Compression before Clipping (0: None, 1: 3%, 2: 5%, 3: 10%, 4: 20%).
    compressionBeforeClipping: Optional[int] = None
    # Gamut Warning.
    gamutWarning: Optional[bool] = None
    # Gamut Warning Color.
    gamutWarningColor: Optional[Color4] = None

@dataclass
class CreateVignetteOptions:
    """Request to create the `Vignette` Stylize effect."""
    # Amount [range -100..100].
    amount: Optional[float] = None
    # Angle of View [range 0..179].
    angleOfView: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Pin Highlights [range 0..100].
    pinHighlights: Optional[float] = None

@dataclass
class CreateWarpDissolveOptions:
    """Request to create the `Warp Dissolve` Transition effect."""
    # Completion [range 0..100].
    completion: Optional[float] = None
    # Layer to Reveal.
    layerToReveal: Optional[int] = None
    # Reactor Layer.
    reactorLayer: Optional[int] = None
    # Reactor (0: Brightness, 1: Contrast Differences, 2: Local Differences).
    reactor: Optional[int] = None
    # Smoothness [range 0..200].
    smoothness: Optional[float] = None
    # Warp Amount [range -1000..1000].
    warpAmount: Optional[float] = None
    # Warp Direction (0: Joint, 1: Opposing, 2: Twisting).
    warpDirection: Optional[int] = None
    # Blend Span [range 0..100].
    blendSpan: Optional[float] = None

@dataclass
class CreateWarpOptions:
    """Request to create the `Warp` Distort effect."""
    # Warp Style (0: Arc, 1: Arc Lower, 2: Arc Upper, 3: Arch, 4: Bulge, 5: Shell Lower, 6: Shell Upper, 7: Flag, 8: Wave, 9: Fish, 10: Rise, 11: Fisheye, 12: Inflate, 13: Squeeze, 14: Twist).
    warpStyle: Optional[int] = None
    # Warp Axis (0: Horizontal, 1: Vertical).
    warpAxis: Optional[int] = None
    # Bend [range -100..100].
    bend: Optional[float] = None
    # Horizontal Distortion [range -100..100].
    horizontalDistortion: Optional[float] = None
    # Vertical Distortion [range -100..100].
    verticalDistortion: Optional[float] = None

@dataclass
class CreateWarpStabilizerOptions:
    """Request to create the `Warp Stabilizer` Distort effect."""
    # Result (0: Smooth Motion, 1: No Motion).
    stabilizationResult: Optional[int] = None
    # Smoothness [range 0..1000].
    stabilizationSmoothness: Optional[float] = None
    # Method (0: Position, 1: Position, Scale, Rotation, 2: Perspective, 3: Subspace Warp).
    stabilizationMethod: Optional[int] = None
    # Preserve Scale.
    stabilizationPreserveScale: Optional[bool] = None
    # Framing (0: Stabilize Only, 1: Stabilize, Crop, 2: Stabilize, Crop, Auto-scale, 3: Stabilize, Synthesize Edges).
    bordersFraming: Optional[int] = None
    # Maximum Scale [range 100..1000].
    bordersAutoScaleMaximumScale: Optional[float] = None
    # Action-safe Margin [range 0..45].
    bordersAutoScaleActionSafeMargin: Optional[float] = None
    # Additional Scale [range 1..1000].
    bordersAdditionalScale: Optional[float] = None
    # Detailed Analysis.
    advancedDetailedAnalysis: Optional[bool] = None
    # Fast Analysis.
    advancedFastAnalysis: Optional[bool] = None
    # Rolling Shutter Ripple (0: Automatic Reduction, 1: Enhanced Reduction).
    advancedRollingShutterRipple: Optional[int] = None
    # Crop Less <-> Smooth More [range 0..100].
    advancedCropLessSmoothMore: Optional[float] = None
    # Synthesis Input Range (seconds) [range 0..10].
    advancedSynthesizeInputRange: Optional[float] = None
    # Synthesis Edge Feather [range 0..100].
    advancedSynthesizeEdgeFeather: Optional[float] = None
    # Left [range 0..1000].
    advancedEdgeCroppingLeft: Optional[float] = None
    # Top [range 0..1000].
    advancedEdgeCroppingTop: Optional[float] = None
    # Right [range 0..1000].
    advancedEdgeCroppingRight: Optional[float] = None
    # Bottom [range 0..1000].
    advancedEdgeCroppingBottom: Optional[float] = None
    # Objective (0: Stabilize This Layer, 1: Stabilize Target Layer).
    advancedObjective: Optional[int] = None
    # Target Layer.
    advancedTargetLayer: Optional[int] = None
    # Hide Warning Banner.
    advancedHideWarningBanner: Optional[bool] = None
    # Show Track Points.
    advancedShowTrackPoints: Optional[bool] = None
    # Track Point Size [range 0..1000].
    advancedTrackPointSize: Optional[float] = None
    # Auto-delete Points Across Time.
    advancedAutoDeletePoints: Optional[bool] = None

@dataclass
class CreateWaterRipplesOptions:
    """Request to create the `Water Ripples` Simulation effect."""
    # Drip Rate [range 0..200].
    dripRate: Optional[float] = None
    # Longevity (sec) [range 0..30].
    longevity: Optional[float] = None
    # Rippling.
    rippling: Optional[float] = None
    # Displacement [range 0..100].
    displacement: Optional[float] = None
    # Ripple Height [range 0..200].
    rippleHeight: Optional[float] = None
    # Spreading [range 0..1000].
    spreading: Optional[float] = None
    # Using (0: Effect Light, 1: Comp Lights).
    lightUsing: Optional[int] = None
    # Light Intensity [range 0..400].
    lightLightIntensity: Optional[float] = None
    # Light Color.
    lightLightColor: Optional[Color4] = None
    # Light Type (0: Distant Light, 1: Point Light).
    lightLightType: Optional[int] = None
    # Light Height [range -100..100].
    lightLightHeight: Optional[float] = None
    # Light Position.
    lightLightPosition: Optional[Vector2] = None
    # Light Direction.
    lightLightDirection: Optional[float] = None
    # Ambient [range -200..200].
    shadingAmbient: Optional[float] = None
    # Diffuse [range 0..200].
    shadingDiffuse: Optional[float] = None
    # Specular [range 0..200].
    shadingSpecular: Optional[float] = None
    # Roughness [range 0.001..1].
    shadingRoughness: Optional[float] = None
    # Metal [range 0..100].
    shadingMetal: Optional[float] = None

@dataclass
class CreateWaveWarpOptions:
    """Request to create the `Wave Warp` Distort effect."""
    # Wave Type (0: Sine, 1: Square, 2: Triangle, 3: Sawtooth, 4: Circle, 5: Semicircle, 6: Uncircle, 7: Noise, 8: Smooth Noise).
    waveType: Optional[int] = None
    # Wave Height [range -1000..1000].
    height: Optional[float] = None
    # Wave Width [range 1..10000].
    width: Optional[float] = None
    # Direction.
    direction: Optional[float] = None
    # Wave Speed [range -100..100].
    speed: Optional[float] = None
    # Pinning (0: None, 1: All Edges, 2: Center, 3: Left Edge, 4: Top Edge, 5: Right Edge, 6: Bottom Edge, 7: Horizontal Edges, 8: Vertical Edges).
    pinning: Optional[int] = None
    # Phase.
    phase: Optional[float] = None
    # Antialiasing (Best Quality) (0: Low, 1: High).
    antialiasing: Optional[int] = None

@dataclass
class CreateWaveWorldOptions:
    """Request to create the `Wave World` Simulation effect."""
    # View (0: Wireframe Preview, 1: Height Map).
    view: Optional[int] = None
    # Horizontal Rotation.
    wireframeControlsHorizontalRotation: Optional[float] = None
    # Vertical Rotation [range 0..90].
    wireframeControlsVerticalRotation: Optional[float] = None
    # Vertical Scale [range 0..10].
    wireframeControlsVerticalScale: Optional[float] = None
    # Brightness [range -1..2].
    heightMapControlsBrightness: Optional[float] = None
    # Contrast [range 0..4].
    heightMapControlsContrast: Optional[float] = None
    # Gamma Adjustment [range 0.01..10].
    heightMapControlsGamma: Optional[float] = None
    # Render Dry Areas As (0: Solid, 1: Transparent).
    heightMapControlsRenderDryAreasAs: Optional[int] = None
    # Transparency [range 0..1].
    heightMapControlsTransparency: Optional[float] = None
    # Grid Resolution [range 1..400].
    simulationGridResolution: Optional[float] = None
    # Grid Res Downsamples.
    simulationGridResDownsamples: Optional[bool] = None
    # Wave Speed [range 0..5].
    simulationWaveSpeed: Optional[float] = None
    # Damping [range 0..5].
    simulationDamping: Optional[float] = None
    # Reflect Edges (0: None, 1: Left, 2: Top, 3: Right, 4: Bottom, 5: All).
    simulationReflectEdges: Optional[int] = None
    # Pre-roll (seconds) [range 0..30].
    simulationPreRoll: Optional[float] = None
    # Ground.
    groundGround: Optional[int] = None
    # Steepness [range 0..2].
    groundSteepness: Optional[float] = None
    # Height [range 0..2].
    groundHeight: Optional[float] = None
    # Wave Strength [range 0..1].
    groundWaveStrength: Optional[float] = None
    # Type (0: Ring, 1: Line).
    producer1Producer1Type: Optional[int] = None
    # Position.
    producer1Producer1Position: Optional[Vector2] = None
    # Height/Length [range 0..2].
    producer1Producer1Length: Optional[float] = None
    # Width [range 0..2].
    producer1Producer1Width: Optional[float] = None
    # Angle.
    producer1Producer1Angle: Optional[float] = None
    # Amplitude [range -5..5].
    producer1Producer1Amplitude: Optional[float] = None
    # Frequency [range 0..30].
    producer1Producer1Frequency: Optional[float] = None
    # Phase.
    producer1Producer1Phase: Optional[float] = None
    # Type (0: Ring, 1: Line).
    producer2Producer2Type: Optional[int] = None
    # Position.
    producer2Producer2Position: Optional[Vector2] = None
    # Height/Length [range 0..2].
    producer2Producer2Length: Optional[float] = None
    # Width [range 0..2].
    producer2Producer2Width: Optional[float] = None
    # Angle.
    producer2Producer2Angle: Optional[float] = None
    # Amplitude [range -5..5].
    producer2Producer2Amplitude: Optional[float] = None
    # Frequency [range 0..30].
    producer2Producer2Frequency: Optional[float] = None
    # Phase.
    producer2Producer2Phase: Optional[float] = None

@dataclass
class CreateWovenThreadsOptions:
    """Request to create the `Woven Threads` Generate effect."""
    # Width [range 1..1000].
    width: Optional[float] = None
    # Height [range 1..1000].
    height: Optional[float] = None
    # Overlaps [range 1..20].
    overlaps: Optional[float] = None
    # Direction.
    direction: Optional[float] = None
    # Center.
    center: Optional[Vector2] = None
    # Coverage [range 0..100].
    coverage: Optional[float] = None
    # Shadowing [range 0..100].
    shadowing: Optional[float] = None
    # Texture [range 0..100].
    texture: Optional[float] = None

@dataclass
class CreateWriteOnOptions:
    """Request to create the `Write-on` Generate effect."""
    # Brush Position.
    brushPosition: Optional[Vector2] = None
    # Color.
    color: Optional[Color4] = None
    # Brush Size [range 0..200].
    brushSize: Optional[float] = None
    # Brush Hardness [range 0..100].
    brushHardness: Optional[float] = None
    # Brush Opacity [range 0..100].
    brushOpacity: Optional[float] = None
    # Stroke Length (secs) [range 0..30].
    strokeLength: Optional[float] = None
    # Brush Spacing (secs) [range 0.001..5].
    brushSpacing: Optional[float] = None
    # Paint Time Properties (0: None, 1: Opacity, 2: Color).
    paintTimeProperties: Optional[int] = None
    # Brush Time Properties (0: None, 1: Size, 2: Hardness, 3: Size & Hardness).
    brushTimeProperties: Optional[int] = None
    # Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
    paintStyle: Optional[int] = None

@dataclass
class CurveDistanceOptions:
    """A curve hit-test request."""
    # The curve.
    curve: CurveSpec
    # The query point.
    point: Vector2

@dataclass
class CurveOffsetOptions:
    """A curve offset request."""
    # The curve.
    curve: CurveSpec
    # The signed offset along the curve's local normal.
    distance: float

@dataclass
class CurvePointOptions:
    """A curve query at a parametric or arc-length position."""
    # The curve.
    curve: CurveSpec
    # The position in `0.0..=1.0`.
    t: float
    # Sample by arc length instead of the raw parameter (default `false`).
    byArcLength: Optional[bool] = None

@dataclass
class CurveOptions:
    """A curve query."""
    # The curve.
    curve: CurveSpec

@dataclass
class CurveSampleOptions:
    """A curve sampling request."""
    # The curve.
    curve: CurveSpec
    # The number of points to sample.
    count: int
    # Sample by arc length instead of the raw parameter (default `false`).
    byArcLength: Optional[bool] = None

@dataclass
class DiagnoseBeatmapOptions:
    """A diagnostics request for the beatmap model."""
    # The beatmap model.
    beatmap: Beatmap

@dataclass
class DiagnoseStoryboardOptions:
    """A diagnostics request for the storyboard model."""
    # The storyboard model.
    storyboard: Storyboard

@dataclass
class DifficultyRangeOptions:
    """Scale a difficulty setting between min, mid and max across difficulty 0..10."""
    # The difficulty setting value in `0..=10`.
    difficulty: float
    # The output value at difficulty `0`.
    min: float
    # The output value at difficulty `5`.
    mid: float
    # The output value at difficulty `10`.
    max: float

@dataclass
class EasingAmplifyBezierOptions:
    """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount."""
    # The cubic-bezier x1 control point.
    x1: float
    # The cubic-bezier y1 control point.
    y1: float
    # The cubic-bezier x2 control point.
    x2: float
    # The cubic-bezier y2 control point.
    y2: float
    # The normalized time.
    t: float
    # The amplification amount (default `2`).
    amount: Optional[float] = None

@dataclass
class EasingAmplifyEasingOptions:
    """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed."""
    # The easing function.
    easing: OsbEasing
    # The normalized time.
    t: float
    # The amplification amount.
    amount: float

@dataclass
class EasingBezierValueOptions:
    """Evaluate a cubic-bezier easing curve at normalized time t."""
    # The cubic-bezier x1 control point.
    x1: float
    # The cubic-bezier y1 control point.
    y1: float
    # The cubic-bezier x2 control point.
    x2: float
    # The cubic-bezier y2 control point.
    y2: float
    # The normalized time.
    t: float

@dataclass
class EasingBlendEasingOptions:
    """Blend the outputs of two easing functions by an amount in 0..1."""
    # The first easing.
    a: OsbEasing
    # The second easing.
    b: OsbEasing
    # The normalized time.
    t: float
    # The blend amount (default `0.5`).
    amount: Optional[float] = None

@dataclass
class EasingComposeEasingOptions:
    """Compose two easing functions as outer(inner(t))."""
    # The outer easing.
    outer: OsbEasing
    # The inner easing.
    inner: OsbEasing
    # The normalized time.
    t: float

@dataclass
class EasingIntensityCreateOptions:
    """`Generator.createEasingIntensity`: build an easing intensity."""
    # The easing intensity.
    intensity: float
    # The command kinds to re-ease (default: every command).
    kinds: Optional[List[StoryboardCommandKind]] = None

@dataclass
class EasingMirrorEasingOptions:
    """Mirror an easing about t = 0.5 while keeping the endpoints fixed."""
    # The easing function.
    easing: OsbEasing
    # The normalized time.
    t: float

@dataclass
class EasingPingPongEasingOptions:
    """Run an easing forward over the first half and backward over the second."""
    # The easing function.
    easing: OsbEasing
    # The normalized time.
    t: float

@dataclass
class EasingRemapEasingOptions:
    """Evaluate a piecewise easing remap defined by segments."""
    # The piecewise remap segments.
    segments: List[EasingSegment]
    # The normalized time.
    t: float

@dataclass
class EasingRepeatEasingOptions:
    """Tile an easing function a number of times across normalized time."""
    # The easing function.
    easing: OsbEasing
    # The normalized time.
    t: float
    # The repeat count (default `2`).
    count: Optional[int] = None

@dataclass
class EasingReverseEasingOptions:
    """Time-reverse an easing function while keeping the endpoints fixed."""
    # The easing function.
    easing: OsbEasing
    # The normalized time.
    t: float

@dataclass
class EasingSampleBezierOptions:
    """Sample a cubic-bezier easing curve into a list of values."""
    # The cubic-bezier x1 control point.
    x1: float
    # The cubic-bezier y1 control point.
    y1: float
    # The cubic-bezier x2 control point.
    x2: float
    # The cubic-bezier y2 control point.
    y2: float
    # The sample count (default `8`).
    count: Optional[int] = None

@dataclass
class EasingSampleEasingOptions:
    """Sample a named easing function into a list of evenly spaced values."""
    # The easing function.
    easing: OsbEasing
    # The sample count (default `8`).
    count: Optional[int] = None

@dataclass
class EasingStaggerEasingOptions:
    """Return the stagger offset for an element index and step."""
    # The stagger index.
    index: int
    # The stagger step.
    step: float

@dataclass
class EasingStretchEasingOptions:
    """Evaluate an easing over a subrange by remapping normalized time before applying it."""
    # The easing function.
    easing: OsbEasing
    # The normalized time.
    t: float
    # The remap range start.
    from_: float
    # The remap range end.
    to: float

@dataclass
class EasingValueOptions:
    """A named-or-custom easing evaluation request."""
    # The normalized time in `0.0..=1.0`.
    t: float
    # The easing function or custom cubic-bezier curve.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None

@dataclass
class EffectLayer2dAddEffectsOptions:
    """Add several effects to a 2D layer (`EffectLayer2d.addEffects`)."""
    # The effects to add.
    effects: List[Effect]

@dataclass
class EffectLayer2dAddOptions:
    """Add one effect to a 2D layer (`EffectLayer2d.addEffect`)."""
    # The effect to add.
    effect: Effect
    # An optional insertion index (appends when omitted).
    index: Optional[int] = None

@dataclass
class EffectLayer2dGetOptions:
    """Look up one effect on a 2D layer (`EffectLayer2d.getEffect`)."""
    # The effect index to look up.
    index: int

@dataclass
class EffectLayer2dRemoveEffectsOptions:
    """Remove several effects from a 2D layer (`EffectLayer2d.removeEffects`)."""
    # The effect indexes to remove.
    indexes: List[int]

@dataclass
class EffectLayer2dRemoveOptions:
    """Remove one effect from a 2D layer (`EffectLayer2d.removeEffect`)."""
    # The effect index to remove.
    index: int

@dataclass
class EffectLayer3dAddEffectsOptions:
    """Add several effects to a 3D layer (`EffectLayer3d.addEffects`)."""
    # The effects to add.
    effects: List[Effect]

@dataclass
class EffectLayer3dAddOptions:
    """Add one effect to a 3D layer (`EffectLayer3d.addEffect`)."""
    # The effect to add.
    effect: Effect
    # An optional insertion index (appends when omitted).
    index: Optional[int] = None

@dataclass
class EffectLayer3dGetOptions:
    """Look up one effect on a 3D layer (`EffectLayer3d.getEffect`)."""
    # The effect index to look up.
    index: int

@dataclass
class EffectLayer3dRemoveEffectsOptions:
    """Remove several effects from a 3D layer (`EffectLayer3d.removeEffects`)."""
    # The effect indexes to remove.
    indexes: List[int]

@dataclass
class EffectLayer3dRemoveOptions:
    """Remove one effect from a 3D layer (`EffectLayer3d.removeEffect`)."""
    # The effect index to remove.
    index: int

@dataclass
class EffectLayerAddEffectsOptions:
    """Add several effects to a layer handle (`EffectLayer.addEffects`)."""
    # The effects to add.
    effects: List[Effect]

@dataclass
class EffectLayerAddOptions:
    """Add one effect to a layer handle (`EffectLayer.addEffect`)."""
    # The effect to add.
    effect: Effect
    # An optional insertion index (appends when omitted).
    index: Optional[int] = None

@dataclass
class EffectLayerCreateOptions:
    """Create an effect layer (or resolve an existing layer bound to the
effect-layer model)."""
    # The layer index to look up.
    index: Optional[int] = None
    # The layer name. When supplied without an index, the layer is created on
    # first use.
    name: Optional[str] = None
    # The standard osu! layer to assign when creating a custom layer.
    osbLayer: Optional[OsbLayer] = None

@dataclass
class EffectLayerGetOptions:
    """Look up one effect on a layer handle (`EffectLayer.getEffect`)."""
    # The effect index to look up.
    index: int

@dataclass
class EffectLayerRemoveEffectsOptions:
    """Remove several effects from a layer handle (`EffectLayer.removeEffects`)."""
    # The effect indexes to remove.
    indexes: List[int]

@dataclass
class EffectLayerRemoveOptions:
    """Remove one effect from a layer handle (`EffectLayer.removeEffect`)."""
    # The effect index to remove.
    index: int

@dataclass
class EllipseOptions:
    """An ellipse sampling request."""
    # The ellipse centre.
    center: Vector2
    # The horizontal radius.
    radiusX: float
    # The vertical radius.
    radiusY: float
    # The number of points (default `64`).
    count: Optional[int] = None

@dataclass
class EncodeVideoOptions:
    """An image-sequence encoding request (frames -> video)."""
    # The input filename pattern (e.g. `frames/frame_%04d.png`).
    inputPattern: str
    # The output video path.
    output: str
    # The frame rate.
    fps: float
    # The video codec (default `libx264`).
    codec: Optional[VideoCodec] = None
    # The constant-rate-factor quality (`0`-`51`; lower is better).
    crf: Optional[int] = None
    # The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
    ffmpegPath: Optional[str] = None
    # The `ffprobe` executable for this call (default: `Media.setTools`, then next to
    # `ffmpeg`, then `PATH`).
    ffprobePath: Optional[str] = None
    # The output pixel format (default `yuv420p`).
    pixelFormat: Optional[PixelFormat] = None

@dataclass
class EngineConfigureMemoryOptions:
    """`Engine.configureMemory`: the limits to change; absent fields keep their value."""
    # The most bytes the in-memory caches keep (`0` disables them).
    cacheBytes: Optional[int] = None
    # Release memory once an idle runtime retains at least this many bytes
    # (`0` = never).
    recycleBytes: Optional[int] = None
    # How long the runtime must be idle before that release, in milliseconds
    # (`0` = never).
    recycleIdleMs: Optional[int] = None

@dataclass
class ExportOsbOptions:
    """A direct `.osb` export request from raw text."""
    # The `.osb` storyboard text to re-export.
    text: str
    # Optional writer/export settings.
    exportSettings: Optional[ExportSettings] = None

@dataclass
class ExportOsuOptions:
    """A request to export a beatmap as `.osu` text."""
    # The beatmap to serialize.
    beatmap: Beatmap

@dataclass
class ExportStoryboardOptions:
    """A direct `.osb` export request from a storyboard model."""
    # The storyboard model to export.
    storyboard: Storyboard
    # Optional writer/export settings.
    exportSettings: Optional[ExportSettings] = None

@dataclass
class ExtractAudioOptions:
    """An audio-extraction request (media -> audio file)."""
    # The input media path.
    input: str
    # The output audio path (its extension selects the format).
    output: str
    # The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
    ffmpegPath: Optional[str] = None

@dataclass
class ExtractFramesOptions:
    """A frame-extraction request (video -> image sequence)."""
    # The input media path.
    input: str
    # The directory to write frames into.
    outputDir: str
    # The maximum number of frames to extract.
    count: Optional[int] = None
    # The end time in seconds (exclusive).
    end: Optional[float] = None
    # The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
    ffmpegPath: Optional[str] = None
    # The sampling rate (frames per second); defaults to the source rate.
    fps: Optional[float] = None
    # Scale frames to this height.
    height: Optional[int] = None
    # The output pixel format (default `png` for frames).
    pixelFormat: Optional[PixelFormat] = None
    # The start time in seconds.
    start: Optional[float] = None
    # Scale frames to this width.
    width: Optional[int] = None

@dataclass
class FftFrequencyOptions:
    """Query the FFT frequency for an audio path or custom override."""
    # A positive custom frequency override in hertz.
    customFrequency: Optional[float] = None
    # Optional audio path (relative to the mapset root) to inspect.
    path: Optional[str] = None

@dataclass
class FftOptions:
    """An FFT request against a `.wav` file."""
    # Path to the audio file.
    path: str
    # A normalization cut-off fraction in `0..=1`.
    cutoff: Optional[float] = None
    # The easing applied across the bins.
    easing: Optional[OsbEasing] = None
    # Number of raw FFT floating-point values (default 1024).
    floatingPointValues: Optional[int] = None
    # A frequency cut-off in hertz.
    frequencyCutoff: Optional[float] = None
    # Output length multiplier (source default 10 for advanced sampling).
    lengthMultiplier: Optional[int] = None
    # Number of frequency bins.
    magnitudes: Optional[int] = None
    # Whether to duplicate each bin into separate channel values.
    splitChannels: Optional[bool] = None
    # Spectrum stretch factor (1.0 by default).
    stretch: Optional[float] = None
    # Sample time in milliseconds.
    time: Optional[float] = None

@dataclass
class FitOptions:
    """A curve-fitting request: approximate a polyline with cubic Béziers."""
    # The points to fit.
    points: List[Vector2]
    # The maximum allowed deviation.
    tolerance: float

@dataclass
class FrameStatsRequestOptions:
    """A frame-load analysis request for the storyboard model."""
    # The storyboard model.
    storyboard: Storyboard
    # How the frames are sampled (every 100ms over the storyboard by default).
    options: Optional[FrameStatsOptions] = None

@dataclass
class GenerateFilterCreateOptions:
    """`Generator.createGenerateFilter`: build an include or exclude filter."""
    # Sprite or object names.
    names: Optional[List[str]] = None
    # Stored object ids.
    ids: Optional[List[int]] = None
    # Command kinds.
    kinds: Optional[List[StoryboardCommandKind]] = None
    # Storyboard layer identifiers.
    layers: Optional[List[str]] = None
    # Sprite texture paths.
    texturePaths: Optional[List[str]] = None

@dataclass
class GenerateOptionsCreateOptions:
    """`Generator.createGenerateOptions`: build generate options."""
    # The command sampling, from `Generator.createSampling`.
    sampling: Optional[CommandSampling] = None
    # The sample step in milliseconds for baked objects.
    timeStep: Optional[float] = None
    # Use Adobe After Effects disk-cache composition frames (default true).
    adobeDiskCache: Optional[bool] = None
    # Additional Adobe After Effects disk-cache folders to search.
    adobeDiskCacheDirectories: Optional[List[str]] = None
    # Adobe After Effects disk-cache folder (created when missing).
    adobeDiskCacheDirectory: Optional[str] = None
    # Render resolution multiplier for generated animation frames.
    animationScale: Optional[float] = None
    # Processing backend preference (`auto`/`cpu`/`gpu`).
    backend: Optional[ProcessingBackend] = None
    # Cache generated results in the shared memory/disk cache (true by
    # default; false disables cache reads and writes).
    cache: Optional[bool] = None
    # Cache folder paths.
    cacheDirectories: Optional[List[str]] = None
    # Explicit logical CPU core indices.
    cpuCores: Optional[List[int]] = None
    # Store generated artifacts in a disk cache.
    diskCache: Optional[bool] = None
    # Converts selected easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # Easing intensities, from `Generator.createEasingIntensity`.
    easingIntensities: Optional[List[EasingIntensity]] = None
    # What to drop, from `Generator.createGenerateFilter`.
    exclude: Optional[GenerateFilter] = None
    # Preferred GPU adapter name substring.
    gpuAdapter: Optional[str] = None
    # Explicit GPU adapter index.
    gpuIndex: Optional[int] = None
    # Enable GPU hardware acceleration where available (default true; false
    # forces CPU processing and reports GPU-only effects as skipped).
    hardwareAcceleration: Optional[bool] = None
    # What to keep, from `Generator.createGenerateFilter`.
    include: Optional[GenerateFilter] = None
    # Loop groups, from `Generator.createCommandLoop`.
    loops: Optional[List[CommandLoop]] = None
    # Maximum CPU worker threads.
    maxCpuCores: Optional[int] = None
    # Maximum GPU frames allowed in flight.
    maxGpuFrames: Optional[int] = None
    # Maximum GPU VRAM budget in MiB.
    maxGpuVramMb: Optional[int] = None
    # Maximum CPU memory budget in MiB.
    maxMemoryMb: Optional[int] = None
    # Generate concurrently with multiple threads (default `true`).
    multithreaded: Optional[bool] = None
    # Occlusion culling / hidden-surface removal / visible-surface
    # determination options applied to the bake.
    occlusion: Optional[OcclusionOptions] = None
    # Time offsets, from `Generator.createCommandOffset`.
    offsets: Optional[List[CommandOffset]] = None
    # How 3D layers and cameras are projected (`auto`/`flat2d`/
    # `orthographic`/`perspective`).
    projection: Optional[AeProjectionMode] = None
    # Fade/clip layers near or behind the camera (default true).
    projectionDepthFade: Optional[bool] = None
    # Perspective-correctly warp baked 3D textures into screen space (default
    # true).
    projectionWarp: Optional[bool] = None
    # Render resolution multiplier for generated sprites.
    spriteScale: Optional[float] = None

@dataclass
class GeneratorAssignDifficultyOptions:
    """A generator runtime difficulty assignment request."""
    # The `.osu` beatmap difficulty to assign.
    beatmap: Beatmap
    # The target mapset name (defaults to the active mapset).
    mapset: Optional[str] = None
    # Whether to activate the difficulty (default `true`).
    select: Optional[bool] = None
    # The target timeline index (defaults to the active timeline).
    timeline: Optional[int] = None

@dataclass
class GeneratorAssignMapsetOptions:
    """A generator runtime mapset assignment request."""
    # The mapset to assign.
    mapset: Mapset
    # Whether to activate the mapset (default `true`).
    select: Optional[bool] = None
    # The target timeline index (defaults to the active timeline).
    timeline: Optional[int] = None

@dataclass
class GeneratorCamera2dCreateOptions:
    """Create a 2D camera value for a generator runtime."""
    # An optional camera selection index.
    index: Optional[int] = None
    # An optional camera name for generator lookups.
    name: Optional[str] = None

@dataclass
class GeneratorCamera3dCreateOptions:
    """Create a 3D camera value for a generator runtime."""
    # An optional camera selection index.
    index: Optional[int] = None
    # The 3D projection kind (default perspective).
    kind: Optional[Camera3dKind] = None
    # An optional camera name for generator lookups.
    name: Optional[str] = None
    # Occlusion culling / hidden-surface removal options.
    occlusion: Optional[OcclusionOptions] = None

@dataclass
class GeneratorContextOptions:
    """Configure generator context paths and metadata."""
    # The script base identifier.
    baseName: Optional[str] = None
    # The filesystem context (`native` or `memory`; default `native`).
    filesystem: Optional[FilesystemContext] = None
    # The storyboard height in pixels (default `480`).
    height: Optional[float] = None
    # The mapset root directory.
    mapsetPath: Optional[str] = None
    # Whether the effect is marked multithreaded (default `true`).
    multithreaded: Optional[bool] = None
    # The script name.
    name: Optional[str] = None
    # The project root directory.
    projectPath: Optional[str] = None
    # Optionally reseed the deterministic RNG.
    randomSeed: Optional[int] = None
    # The storyboard folder name.
    storyboardFolder: Optional[str] = None
    # The storyboard width in pixels (default `640`).
    width: Optional[float] = None

@dataclass
class GeneratorGenerateOptions:
    """`Generator.generate`: options for the built storyboard."""
    # The generate options (time step, sampling, filters, easing intensities,
    # offsets and loops), from `Generator.createGenerateOptions`.
    options: Optional[GenerateOptions] = None

@dataclass
class GeneratorSelectDifficultyOptions:
    """A generator runtime difficulty selection request."""
    # The difficulty name (`.osu` `version`) to activate.
    difficulty: str
    # The mapset name (defaults to the active mapset).
    mapset: Optional[str] = None
    # The target timeline index (defaults to the active timeline).
    timeline: Optional[int] = None

@dataclass
class GeneratorSelectMapsetOptions:
    """A generator runtime mapset selection request."""
    # The mapset name to activate.
    name: str
    # The target timeline index (defaults to the active timeline).
    timeline: Optional[int] = None

@dataclass
class GeneratorTimelineCreateOptions:
    """Wire request for `Generator.createTimeline` with its payload fields."""
    # The timeline's selection index.
    index: Optional[int] = None
    # An optional label for the timeline.
    name: Optional[str] = None

@dataclass
class GeneratorTimelineInfoOptions:
    """A generator runtime timeline context info query."""
    # The time in milliseconds used for the BPM sample (default `0`).
    time: Optional[float] = None
    # The target timeline index (defaults to the active timeline).
    timeline: Optional[int] = None

@dataclass
class GeneratorTimelineSelectOptions:
    """A generator runtime timeline reference/selection request."""
    # The timeline index to select (by list position when `name` is absent).
    index: Optional[int] = None
    # The timeline name to select.
    name: Optional[str] = None

@dataclass
class GetFftOptions:
    """An FFT request against the runtime's loaded audio."""
    # Sample time in milliseconds.
    time: float
    # Number of frequency bins.
    magnitudes: int
    # A normalization cut-off fraction in `0..=1`.
    cutoff: Optional[float] = None
    # The easing applied across the bins.
    easing: Optional[OsbEasing] = None
    # Number of raw FFT floating-point values (default 1024).
    floatingPointValues: Optional[int] = None
    # A frequency cut-off in hertz (enables advanced spectrum sampling).
    frequencyCutoff: Optional[float] = None
    # Output length multiplier (source default 10 for advanced sampling).
    lengthMultiplier: Optional[int] = None
    # Optional audio path (relative to the mapset root) to sample instead of
    # the loaded audio.
    path: Optional[str] = None
    # Whether to duplicate each bin into separate channel values.
    splitChannels: Optional[bool] = None
    # Spectrum stretch factor (1.0 by default).
    stretch: Optional[float] = None

@dataclass
class GetOriginVectorOptions:
    """The anchor offset for an origin."""
    # The sprite anchor origin.
    origin: OsbOrigin
    # The sprite width.
    width: float
    # The sprite height.
    height: float

@dataclass
class GroupAddIndexOptions:
    """Record a depth index on a group."""
    # The index to record.
    index: float

@dataclass
class GroupBoundsOptions:
    """Check whether a group's sampled bounds intersect the screen."""
    # The sample time in milliseconds.
    time: float
    # The group bitmap size in pixels.
    size: Vector2
    # A custom storyboard bounds rectangle (defaults to the widescreen area).
    bounds: Optional[Box2] = None
    # An additional origin offset in texture pixels.
    originOffset: Optional[Vector2] = None

@dataclass
class GroupChangePositionOptions:
    """Move a group to another osu! layer (`ChangePosition`)."""
    # The destination osu! layer.
    osbLayer: OsbLayer

@dataclass
class GroupClearCommandsOptions:
    """Clear commands of one kind on a group, optionally within a time range."""
    # The command kind to clear.
    kind: StoryboardCommandKind
    # Split/trim overlapping commands at the cut boundaries (default `true`).
    cleanCut: Optional[bool] = None
    # The range start in milliseconds (unbounded when omitted).
    fromTime: Optional[float] = None
    # The range end in milliseconds (unbounded when omitted).
    toTime: Optional[float] = None

@dataclass
class GroupClearOptions:
    """Clear all commands on a group, optionally within a time range."""
    # Split/trim overlapping commands at the cut boundaries (default `true`).
    cleanCut: Optional[bool] = None
    # The range start in milliseconds (unbounded when omitted).
    fromTime: Optional[float] = None
    # The range end in milliseconds (unbounded when omitted).
    toTime: Optional[float] = None

@dataclass
class GroupCommandOptions:
    """Append a transform command to a group."""
    # The command kind.
    kind: CommandRequestKind
    # The command start time in milliseconds.
    startTime: float
    # The command end time in milliseconds.
    endTime: float
    # The easing function or custom cubic-bezier curve.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The typed start value (scalar, point, color or parameter).
    start: Optional[CommandValue] = None
    # The typed end value (scalar, point, color or parameter).
    end: Optional[CommandValue] = None
    # The parameter kind for a `parameter` command.
    parameter: Optional[ParameterType] = None

@dataclass
class GroupInitialStateOptions:
    """Update a group's initial transform state."""
    # The new initial additive flag.
    additive: Optional[bool] = None
    # The new initial origin anchor offset.
    anchor: Optional[Vector2] = None
    # The new initial color tint.
    color: Optional[Color4] = None
    # The new initial horizontal-flip flag.
    flipH: Optional[bool] = None
    # The new initial vertical-flip flag.
    flipV: Optional[bool] = None
    # The new initial opacity in `0..=1`.
    opacity: Optional[float] = None
    # The new initial position.
    position: Optional[Vector2] = None
    # The new initial rotation in radians.
    rotation: Optional[float] = None
    # The new initial scale.
    scale: Optional[Vector2] = None

@dataclass
class GroupReverseDepthOptions:
    """Set a group's reverse-depth flag."""
    # Whether children are emitted in reverse order.
    value: bool

@dataclass
class GroupTimeOptions:
    """Sample a group's transform at a time."""
    # The sample time in milliseconds.
    time: float

@dataclass
class HelperOptions:
    """A motion-graphics helper call: a helper `name` plus its input."""
    # The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
    name: str
    # The helper's input (a keyframe channel, a command list, or its parameters).
    input: Optional[Any] = None

@dataclass
class HitObjectPositionOptions:
    """A position query against one hit object."""
    # The hit object to sample (only this object is sent, not its beatmap).
    hitObject: HitObject
    # The query time in milliseconds.
    time: float

@dataclass
class ImageAdjustOptions:
    """A request to apply one scalar adjustment to an image."""
    # The input image path.
    path: str
    # The output image path (its extension selects the format).
    output: str
    # The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
    amount: float

@dataclass
class ImageBevelCreateOptions:
    """A request to create a bevel effect."""
    # The bevel strength in `0..=255`.
    strength: int
    # The highlight colour (lit from the top-left).
    highlight: ImageColor
    # The shadow colour (away from the light).
    shadow: ImageColor

@dataclass
class ImageBevelOptions:
    """A request to bevel an image's alpha edges."""
    # The input image path.
    path: str
    # The output image path (its extension selects the format).
    output: str
    # The bevel strength in `0..=255`.
    strength: int
    # The highlight colour (lit from the top-left).
    highlight: ImageColor
    # The shadow colour (away from the light).
    shadow: ImageColor

@dataclass
class ImageColorCreateOptions:
    """A request to create an 8-bit RGBA image color."""
    # The red channel.
    r: int
    # The green channel.
    g: int
    # The blue channel.
    b: int
    # The alpha channel.
    a: int

@dataclass
class ImageDropShadowCreateOptions:
    """A request to create a drop-shadow effect."""
    # The horizontal offset in pixels.
    offsetX: int
    # The vertical offset in pixels.
    offsetY: int
    # The Gaussian blur radius.
    blur: int
    # The shadow colour.
    color: ImageColor

@dataclass
class ImageDropShadowOptions:
    """A request to draw a drop shadow behind an image."""
    # The input image path.
    path: str
    # The output image path (its extension selects the format).
    output: str
    # The horizontal offset in pixels.
    offsetX: int
    # The vertical offset in pixels.
    offsetY: int
    # The Gaussian blur radius.
    blur: int
    # The shadow colour.
    color: ImageColor

@dataclass
class ImageFilterOptions:
    """A request to apply a parameterless filter to an image."""
    # The input image path.
    path: str
    # The output image path (its extension selects the format).
    output: str

@dataclass
class ImageGlowCreateOptions:
    """A request to create a glow effect."""
    # The Gaussian blur radius.
    radius: int
    # The glow colour.
    color: ImageColor

@dataclass
class ImageGlowOptions:
    """A request to draw a glow behind an image."""
    # The input image path.
    path: str
    # The output image path (its extension selects the format).
    output: str
    # The Gaussian blur radius.
    radius: int
    # The glow colour.
    color: ImageColor

@dataclass
class ImageGradientMapCreateOptions:
    """A request to create a gradient-map effect."""
    # The colour mapped to black.
    black: ImageColor
    # The colour mapped to white.
    white: ImageColor

@dataclass
class ImageGradientMapOptions:
    """A request to remap an image's luminance between two colors."""
    # The input image path.
    path: str
    # The output image path (its extension selects the format).
    output: str
    # The colour mapped to black.
    black: ImageColor
    # The colour mapped to white.
    white: ImageColor

@dataclass
class ImageOutlineCreateOptions:
    """A request to create an outline effect."""
    # The outline width in pixels.
    width: int
    # The outline colour.
    color: ImageColor

@dataclass
class ImageOutlineOptions:
    """A request to draw an outline behind an image."""
    # The input image path.
    path: str
    # The output image path (its extension selects the format).
    output: str
    # The outline width in pixels.
    width: int
    # The outline colour.
    color: ImageColor

@dataclass
class ImagePatternCreateOptions:
    """A request to create a pattern effect."""
    # The pattern kind.
    kind: ImagePatternKind
    # The cell size in pixels.
    size: int
    # The pattern colour.
    color: ImageColor
    # The pattern opacity in `0.0..=1.0`.
    opacity: float

@dataclass
class ImagePatternOptions:
    """A request to overlay a repeating pattern on an image."""
    # The input image path.
    path: str
    # The output image path (its extension selects the format).
    output: str
    # The pattern kind.
    kind: ImagePatternKind
    # The cell size in pixels.
    size: int
    # The pattern colour.
    color: ImageColor
    # The pattern opacity in `0.0..=1.0`.
    opacity: float

@dataclass
class ImageProcessOptions:
    """An image processing request: read `path`, apply `options`, write `output`."""
    # The input file path.
    path: str
    # The output file path (its extension selects the format).
    output: str
    # The processing options.
    options: ImageOptions

@dataclass
class ImageResizeOptions:
    """A request to resize an image (a missing side keeps the aspect ratio)."""
    # The input image path.
    path: str
    # The output image path (its extension selects the format).
    output: str
    # The target width in pixels.
    width: Optional[int] = None
    # The target height in pixels.
    height: Optional[int] = None

@dataclass
class ImportOsbOptions:
    """A request importing an `.osb` file from disk."""
    # The `.osb` file path.
    path: str
    # Detect consistently repeating commands and turn them into loop groups
    # (default `true`; `false` keeps the authored command layout).
    detectLoops: Optional[bool] = None

@dataclass
class ImportPlanBaseNameOptions:
    """`ImportPlan.baseName`."""
    # The mapset folder name (e.g. `37292 Chata - Remind`).
    mapset: str
    # The beatmap artist.
    artist: Optional[str] = None
    # The beatmap title.
    title: Optional[str] = None

@dataclass
class ImportPlanCreateOptions:
    """`ImportPlan.create`."""
    # The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give
    # `text` instead to parse and plan in one call.
    storyboard: Optional[Storyboard] = None
    # The plan options.
    options: Optional[ImportPlanOptions] = None
    # The `.osb` or `.osu` text to parse and plan (alternative to
    # `storyboard`), honouring `options.detectLoops`.
    text: Optional[str] = None

@dataclass
class ImportPlanEstimateOptions:
    """`ImportPlan.estimate`."""
    # The plan to estimate.
    plan: ImportPlan
    # At most this many layers per composition (`0`/absent = no cap).
    maxLayersPerComp: Optional[int] = None

@dataclass
class ImportPlanFromAeProjectOptions:
    """`ImportPlan.fromAeProject`."""
    # The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
    # Give `snapshot` instead to parse a live snapshot and bake in one call.
    project: Optional[AeProject] = None
    # The baking options.
    options: Optional[AeStoryboardOptions] = None
    # Generate options applied to the layers' keyframes before baking: per-kind
    # sampling, kind filters, easing intensities, offsets and loops.
    generate: Optional[GenerateOptions] = None
    # `ImportPlan.bakeAeProject` only: also export the baked storyboard as
    # `.osb` text with these settings and return `osb` instead of `storyboard`.
    exportSettings: Optional[ExportSettings] = None
    # Live After Effects rows to parse with the default parse options
    # (alternative to `project`, as `AfterEffects.parseLive` would).
    snapshot: Optional[AeLiveSnapshot] = None

@dataclass
class InScreenBoundsOptions:
    """Whether a rotated sprite's bounding box intersects the widescreen
storyboard area."""
    # The sprite centre position.
    position: Vector2
    # The sprite size.
    size: Vector2
    # The rotation in radians.
    rotation: float
    # The anchor offset (from `GetOriginVector`).
    origin: Vector2

@dataclass
class InjectOsuEventsOptions:
    """`IO.injectOsuEvents`: write a storyboard's events into a `.osu` file."""
    # The `.osu` file text.
    osu: str
    # The storyboard whose events are written.
    storyboard: Storyboard
    # Only the objects on these osu! layers (difficulty-specific layers); every
    # layer when empty.
    layers: Optional[List[OsbLayer]] = None
    # Optional writer/export settings.
    exportSettings: Optional[ExportSettings] = None

@dataclass
class IoCreateTempDirOptions:
    """A request to create a unique temporary directory."""
    # The directory-name prefix (default `osbtk`).
    prefix: Optional[str] = None

@dataclass
class IoListEntriesOptions:
    """A request to list a directory's entries with their stats."""
    # The directory path.
    path: str
    # Whether to include everything below the directory (default `false`).
    recursive: Optional[bool] = None

@dataclass
class IoPickerOptions:
    """A request for a native file, folder or save picker dialog."""
    # File-type filters (ignored by folder pickers); macOS uses its native
    # panel default and does not apply extension filters.
    filters: Optional[List[IoPickerFilter]] = None
    # The directory shown initially when it exists.
    initialDirectory: Optional[str] = None
    # Suggested file name shown by save pickers (ignored by open pickers).
    suggestedName: Optional[str] = None
    # The dialog title (the host default when omitted).
    title: Optional[str] = None

@dataclass
class IoReadStreamChunkOptions:
    """A request to read the next chunk of an open read stream."""
    # The stream session id returned by `IO.openReadStream`.
    id: str
    # The maximum number of bytes to return (default 65536).
    maxBytes: Optional[float] = None

@dataclass
class IoSetModifiedOptions:
    """A request to set when a file was last modified."""
    # The file path.
    path: str
    # The modification time in milliseconds since the Unix epoch (default: now).
    modifiedMs: Optional[float] = None

@dataclass
class IoStreamIdOptions:
    """A request naming an open stream session."""
    # The stream session id.
    id: str

@dataclass
class IoTempPathOptions:
    """A request for a unique path inside the temporary directory."""
    # The file-name prefix (default `osbtk`).
    prefix: Optional[str] = None

@dataclass
class IoTransferOptions:
    """A request to copy or rename a path."""
    # The source path.
    from_: str
    # The destination path.
    to: str

@dataclass
class IoWriteBlobOptions:
    """A request to write or append a blob to a file."""
    # The destination file path.
    path: str
    # The blob to write.
    blob: IoBlob

@dataclass
class IoWriteBufferOptions:
    """A request to write or append a byte buffer to a file."""
    # The destination file path.
    path: str
    # The buffer to write.
    buffer: IoBuffer

@dataclass
class IoWriteOptions:
    """A request to write raw bytes to a file."""
    # The destination file path.
    path: str
    # The bytes to write.
    content: List[int]

@dataclass
class IoWriteStreamChunkOptions:
    """A request to append a chunk to an open write stream."""
    # The stream session id returned by `IO.openWriteStream`.
    id: str
    # The bytes to append to the stream.
    content: List[int]

@dataclass
class IoWriteTextOptions:
    """A request to write UTF-8 text to a file."""
    # The destination file path.
    path: str
    # The UTF-8 text to write.
    content: str

@dataclass
class KeyframeAlignKeyframesOptions:
    """Snap keyframe times to a beat grid with optional offset and subdivision."""
    # The alignment beat duration.
    beat: Optional[float] = None
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None
    # The alignment offset.
    offset: Optional[float] = None
    # The alignment subdivision.
    subdivision: Optional[int] = None

@dataclass
class KeyframeEaseKeyframesOptions:
    """Re-ease keyframe spans by inserting intermediate samples for the requested easing."""
    # The easing function.
    easing: Union[OsbEasing, CubicBezierEasing, Easing]
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None
    # The sample count.
    samples: Optional[int] = None

@dataclass
class KeyframeFlattenOptions:
    """Collapse a keyframe channel to a constant value using the chosen mode."""
    # The channel axis.
    axis: Optional[ChannelAxis] = None
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None
    # The flatten mode.
    mode: Optional[FlattenMode] = None
    # The constant value when `mode` is `value`.
    value: Optional[float] = None

@dataclass
class KeyframeLoopKeyframesOptions:
    """Repeat a keyframe channel several times, optionally ping-ponging copies."""
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The repeat count.
    count: Optional[int] = None
    # The range end time.
    end: Optional[float] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None
    # Whether repeats ping-pong.
    pingPong: Optional[bool] = None
    # The range start time.
    start: Optional[float] = None

@dataclass
class KeyframeMergeKeyframesOptions:
    """Blend a second keyframe channel into the first by the requested amount."""
    # The second keyframe channel.
    other: Channel2d
    # The merge amount.
    amount: Optional[float] = None
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None

@dataclass
class KeyframeMirrorOptions:
    """Reflect keyframe values about a pivot value."""
    # The channel axis.
    axis: Optional[ChannelAxis] = None
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None
    # The mirror pivot value.
    pivot: Optional[float] = None

@dataclass
class KeyframeOffsetKeyframesOptions:
    """Offset keyframe values by a scalar delta or a delta channel."""
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The offset delta.
    delta: Optional[float] = None
    # A delta channel for offsetting.
    deltaChannel: Optional[Channel2d] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None

@dataclass
class KeyframePulseOptions:
    """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase."""
    # The pulse amplitude.
    amplitude: Optional[float] = None
    # The pulse base value.
    base: Optional[float] = None
    # The pulse duration.
    duration: Optional[float] = None
    # The pulse frequency.
    frequency: Optional[float] = None
    # The pulse phase.
    phase: Optional[float] = None
    # The sample step.
    step: Optional[float] = None

@dataclass
class KeyframeRandomizeOptions:
    """Add seeded jitter to keyframe values within the requested range and step."""
    # The channel axis.
    axis: Optional[ChannelAxis] = None
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None
    # The randomization maximum.
    max: Optional[float] = None
    # The randomization minimum.
    min: Optional[float] = None
    # The deterministic randomization seed.
    seed: Optional[int] = None
    # The sample step.
    step: Optional[float] = None

@dataclass
class KeyframeRepeatKeyframesOptions:
    """Repeat a keyframe channel several times across a time span."""
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The repeat count.
    count: Optional[int] = None
    # The range end time.
    end: Optional[float] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None
    # Whether repeats ping-pong.
    pingPong: Optional[bool] = None
    # The range start time.
    start: Optional[float] = None

@dataclass
class KeyframeResampleKeyframesOptions:
    """Resample a keyframe channel to a fixed time step or sample count."""
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The sample count.
    count: Optional[int] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None
    # The sample step.
    step: Optional[float] = None

@dataclass
class KeyframeReverseKeyframesOptions:
    """Reverse keyframe timing within a time range while preserving values."""
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The range end time.
    end: Optional[float] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None
    # The range start time.
    start: Optional[float] = None

@dataclass
class KeyframeScaleKeyframesOptions:
    """Multiply keyframe values by a scaling factor."""
    # The scaling factor.
    factor: float
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None

@dataclass
class KeyframeScatterOptions:
    """Generate seeded scattered 3D points around a center with a spread."""
    # The point count.
    count: Optional[int] = None
    # The maximum corner.
    max: Optional[Vector4] = None
    # The minimum corner.
    min: Optional[Vector4] = None
    # The deterministic randomization seed.
    seed: Optional[int] = None
    # The scatter spread.
    spread: Optional[float] = None

@dataclass
class KeyframeSimplifyKeyframesOptions:
    """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision."""
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The decimal precision.
    decimals: Optional[int] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None
    # The simplification tolerance.
    tolerance: Optional[float] = None

@dataclass
class KeyframeSmoothKeyframesOptions:
    """Smooth keyframe values with a moving-average window."""
    # The keyframe channel to transform.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The command kind for command-based transforms.
    kind: Optional[StoryboardCommandKind] = None
    # The smoothing window size.
    window: Optional[int] = None

@dataclass
class KeyframeStaggerOptions:
    """Return the stagger offset for an element index and step."""
    # The stagger index.
    index: int
    # The stagger step.
    step: float

@dataclass
class Layer2dAutopilotCursorCreateOptions:
    """Create an autopilot/replay cursor on a 2D layer as one node of sprite children."""
    # The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
    beatmap: Optional[Beatmap] = None
    # An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
    replayPath: Optional[str] = None
    # How the cursor replay is produced when no `replayPath` is given
    # (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
    replayMode: Optional[ReplayMode] = None
    # Gameplay appearance options shared with `Media.exportStoryboardVideo`.
    gameplay: Optional[GameplayOptions] = None
    # Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
    # Omitting them uses NoMod for layer operations.
    mods: Optional[List[str]] = None
    # A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
    skinPath: Optional[str] = None
    # The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
    directory: Optional[str] = None
    # An optional group/node label for `Layer2d`/`Layer3d` operations.
    name: Optional[str] = None

@dataclass
class Layer2dHitobjectsCreateOptions:
    """Create the beatmap's hit objects on a 2D layer as one node of sprite children."""
    # The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
    beatmap: Optional[Beatmap] = None
    # Gameplay appearance options shared with `Media.exportStoryboardVideo`.
    gameplay: Optional[GameplayOptions] = None
    # Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
    # Omitting them uses NoMod for layer operations.
    mods: Optional[List[str]] = None
    # A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
    skinPath: Optional[str] = None
    # The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
    directory: Optional[str] = None
    # An optional group/node label for `Layer2d`/`Layer3d` operations.
    name: Optional[str] = None

@dataclass
class Layer2dLineCreateOptions:
    """Create a 2D line on a layer."""
    # The line texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The line anchor origin.
    origin: Optional[OsbOrigin] = None
    # An optional line node name for generator lookups.
    name: Optional[str] = None

@dataclass
class Layer2dMeshCreateOptions:
    """Create a 2D mesh on a layer."""
    # The default texture path.
    texturePath: Optional[str] = None
    # The texture anchor origin.
    origin: Optional[OsbOrigin] = None
    # A label for debugging.
    name: Optional[str] = None
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None

@dataclass
class Layer2dObjectOptions:
    """Look up a 2D object created on a layer by index or name."""
    # The object index among the layer's objects of the requested kind.
    index: Optional[int] = None
    # The object name. Objects without a name never match.
    name: Optional[str] = None

@dataclass
class Layer2dSpinnerCreateOptions:
    """Create the beatmap's spinners on a 2D layer as one node of sprite children."""
    # The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
    beatmap: Optional[Beatmap] = None
    # Gameplay appearance options shared with `Media.exportStoryboardVideo`.
    gameplay: Optional[GameplayOptions] = None
    # Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
    # Omitting them uses NoMod for layer operations.
    mods: Optional[List[str]] = None
    # A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
    skinPath: Optional[str] = None
    # The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
    directory: Optional[str] = None
    # An optional group/node label for `Layer2d`/`Layer3d` operations.
    name: Optional[str] = None

@dataclass
class Layer2dSpriteCreateOptions:
    """Create a 2D sprite or animation on a layer."""
    # The sprite texture path.
    texturePath: str
    # The 2D anchor origin.
    origin: Optional[OsbOrigin] = None
    # An optional sprite node name for generator lookups.
    name: Optional[str] = None
    # Whether the sprite composites additively.
    additive: Optional[bool] = None
    # Whether depth-of-field fallbacks are disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # Optional animation frame delay in milliseconds.
    frameDelay: Optional[float] = None
    # Optional animation frame count.
    frames: Optional[int] = None
    # Whether level-of-detail fallbacks are disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # Optional animation loop mode.
    loopType: Optional[OsbLoopType] = None

@dataclass
class Layer2dTextCreateOptions:
    """Create a text on a 2D layer: a parent node at `position` holding one centred
sprite child per letter, word, sentence, line or paragraph, in reading order."""
    # The text to render.
    text: str
    # Where the text's anchor is placed.
    position: Optional[Vector2] = None
    # Which units become separate sprites.
    unit: Optional[TextUnit] = None
    # The text style.
    style: Optional[TextStyle] = None
    # The point of the text placed at `position`.
    anchor: Optional[OsbOrigin] = None
    # The mapset-relative directory the unit images are written to.
    directory: Optional[str] = None
    # An optional node name.
    name: Optional[str] = None

@dataclass
class Layer2dTriangleCreateOptions:
    """Create a 2D triangle on a layer."""
    # The triangle texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The triangle anchor origin.
    origin: Optional[OsbOrigin] = None
    # An optional triangle node name for generator lookups.
    name: Optional[str] = None

@dataclass
class Layer3dAutopilotCursorCreateOptions:
    """Create an autopilot/replay cursor on a 3D layer as one node of sprite children."""
    # The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
    beatmap: Optional[Beatmap] = None
    # An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
    replayPath: Optional[str] = None
    # How the cursor replay is produced when no `replayPath` is given
    # (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
    replayMode: Optional[ReplayMode] = None
    # Gameplay appearance options shared with `Media.exportStoryboardVideo`.
    gameplay: Optional[GameplayOptions] = None
    # Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
    # Omitting them uses NoMod for layer operations.
    mods: Optional[List[str]] = None
    # A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
    skinPath: Optional[str] = None
    # The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
    directory: Optional[str] = None
    # An optional group/node label for `Layer2d`/`Layer3d` operations.
    name: Optional[str] = None

@dataclass
class Layer3dHitobjectsCreateOptions:
    """Create the beatmap's hit objects on a 3D layer as one node of sprite children."""
    # The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
    beatmap: Optional[Beatmap] = None
    # Gameplay appearance options shared with `Media.exportStoryboardVideo`.
    gameplay: Optional[GameplayOptions] = None
    # Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
    # Omitting them uses NoMod for layer operations.
    mods: Optional[List[str]] = None
    # A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
    skinPath: Optional[str] = None
    # The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
    directory: Optional[str] = None
    # An optional group/node label for `Layer2d`/`Layer3d` operations.
    name: Optional[str] = None

@dataclass
class Layer3dLineCreateOptions:
    """Create a 3D line on a layer."""
    # The line texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The line anchor origin id (`0..8`).
    origin: Optional[int] = None
    # An optional line node name for generator lookups.
    name: Optional[str] = None

@dataclass
class Layer3dLineExCreateOptions:
    """Create an extended 3D line (edge/cap sprites) on a layer."""
    # The body texture path.
    texturePath: str
    # Optional edge texture path.
    edgeSprite: Optional[str] = None
    # Optional cap texture path.
    capSprite: Optional[str] = None
    # The line anchor origin id (`0..8`).
    origin: Optional[int] = None
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # Cap overlap distance.
    capOverlap: Optional[float] = None
    # Minimum visible edge height.
    edgeOverlap: Optional[float] = None
    # Whether the end cap is enabled.
    enableEndCap: Optional[bool] = None
    # Whether the start cap is enabled.
    enableStartCap: Optional[bool] = None
    # Initial end thickness multiplier.
    endThickness: Optional[float] = None
    # Whether caps rotate with the line direction.
    orientedCaps: Optional[bool] = None
    # Initial start thickness multiplier.
    startThickness: Optional[float] = None

@dataclass
class Layer3dMeshCreateOptions:
    """Create a 3D mesh on a layer."""
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Layer3dObjectOptions:
    """Look up a 3D object created on a layer by index or name."""
    # The object index among the layer's objects of the requested kind.
    index: Optional[int] = None
    # The object name. Objects without a name never match.
    name: Optional[str] = None

@dataclass
class Layer3dSpinnerCreateOptions:
    """Create the beatmap's spinners on a 3D layer as one node of sprite children."""
    # The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
    beatmap: Optional[Beatmap] = None
    # Gameplay appearance options shared with `Media.exportStoryboardVideo`.
    gameplay: Optional[GameplayOptions] = None
    # Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
    # Omitting them uses NoMod for layer operations.
    mods: Optional[List[str]] = None
    # A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
    skinPath: Optional[str] = None
    # The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
    directory: Optional[str] = None
    # An optional group/node label for `Layer2d`/`Layer3d` operations.
    name: Optional[str] = None

@dataclass
class Layer3dSpriteCreateOptions:
    """Create a 3D sprite or animation on a layer."""
    # The sprite texture path.
    texturePath: str
    # The 3D anchor origin id (`0..8`).
    origin: Optional[int] = None
    # An optional sprite node name for generator lookups.
    name: Optional[str] = None
    # Whether the sprite composites additively.
    additive: Optional[bool] = None
    # Whether depth-of-field fallbacks are disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # Optional animation frame delay in milliseconds.
    frameDelay: Optional[float] = None
    # Optional animation frame count.
    frames: Optional[int] = None
    # Whether level-of-detail fallbacks are disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # Optional animation loop mode.
    loopType: Optional[OsbLoopType] = None

@dataclass
class Layer3dTextCreateOptions:
    """Create a text on a 3D layer: a parent node at `position` holding one centred
sprite child per letter, word, sentence, line or paragraph, in reading order,
laid out on the node's XY plane."""
    # The text to render.
    text: str
    # Where the text's anchor is placed.
    position: Optional[Vector3] = None
    # Which units become separate sprites.
    unit: Optional[TextUnit] = None
    # The text style.
    style: Optional[TextStyle] = None
    # The point of the text placed at `position`.
    anchor: Optional[OsbOrigin] = None
    # The mapset-relative directory the unit images are written to.
    directory: Optional[str] = None
    # An optional node name.
    name: Optional[str] = None

@dataclass
class Layer3dTriangleCreateOptions:
    """Create a 3D triangle on a layer."""
    # The triangle texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The triangle anchor origin id (`0..8`).
    origin: Optional[int] = None
    # An optional triangle node name for generator lookups.
    name: Optional[str] = None

@dataclass
class LayerAutopilotCursorCreateOptions:
    """Create an autopilot/replay cursor on a layer."""
    # The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
    beatmap: Optional[Beatmap] = None
    # An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
    replayPath: Optional[str] = None
    # How the cursor replay is produced when no `replayPath` is given
    # (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
    replayMode: Optional[ReplayMode] = None
    # Gameplay appearance options shared with `Media.exportStoryboardVideo`.
    gameplay: Optional[GameplayOptions] = None
    # Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
    # Omitting them uses NoMod for layer operations.
    mods: Optional[List[str]] = None
    # A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
    skinPath: Optional[str] = None
    # The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
    directory: Optional[str] = None
    # An optional group/node label for `Layer2d`/`Layer3d` operations.
    name: Optional[str] = None

@dataclass
class LayerConfigureOptions:
    """Set a layer's or group's static configuration: reverse depth and in/out
points applied to every sprite and sample in it (intersected with their own)."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them). Either point of a pair may be left
    # open: it then runs to the first or last command. Pairs are resolved into
    # ordered, merged timespans.
    activeSpans: Optional[List[ActiveSpan]] = None
    # Whether children are emitted in reverse order.
    reverseDepth: Optional[bool] = None

@dataclass
class LayerHandleOptions:
    """Resolve or create a layer by name or index."""
    # The layer name. When supplied without an index, the layer is created on
    # first use.
    name: Optional[str] = None
    # The standard osu! layer to assign when creating a custom layer, or to
    # constrain an index lookup to layers on that osu! layer. When omitted,
    # standard layer names keep their matching layer and custom names default
    # to `Foreground`.
    osbLayer: Optional[OsbLayer] = None
    # The layer index to look up, optionally constrained by `osbLayer`.
    index: Optional[int] = None

@dataclass
class LayerHitobjectsCreateOptions:
    """Create the beatmap's hit objects (circles, sliders and spinners) on a layer."""
    # The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
    beatmap: Optional[Beatmap] = None
    # Gameplay appearance options shared with `Media.exportStoryboardVideo`.
    gameplay: Optional[GameplayOptions] = None
    # Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
    # Omitting them uses NoMod for layer operations.
    mods: Optional[List[str]] = None
    # A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
    skinPath: Optional[str] = None
    # The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
    directory: Optional[str] = None
    # An optional group/node label for `Layer2d`/`Layer3d` operations.
    name: Optional[str] = None

@dataclass
class LayerObjectOptions:
    """Look up a sprite, animation or sample on a layer or group by index."""
    # The index among the layer's sprites, animations or samples.
    index: int

@dataclass
class LayerSpinnerCreateOptions:
    """Create the beatmap's spinners on a layer."""
    # The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
    beatmap: Optional[Beatmap] = None
    # Gameplay appearance options shared with `Media.exportStoryboardVideo`.
    gameplay: Optional[GameplayOptions] = None
    # Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
    # Omitting them uses NoMod for layer operations.
    mods: Optional[List[str]] = None
    # A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
    skinPath: Optional[str] = None
    # The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
    directory: Optional[str] = None
    # An optional group/node label for `Layer2d`/`Layer3d` operations.
    name: Optional[str] = None

@dataclass
class LayerTextCreateOptions:
    """A request to create a text as a sprite group on a layer: one sprite per
unit inside a group positioned at `position`, so group commands move the
whole text and sprite commands move single units."""
    # The text.
    text: str
    # The group position in storyboard pixels.
    position: Optional[Vector2] = None
    # How the text is split into sprites.
    unit: Optional[TextUnit] = None
    # The style.
    style: Optional[TextStyle] = None
    # Which point of the text block sits at `position`.
    anchor: Optional[OsbOrigin] = None
    # The unit image folder, relative to the mapset.
    directory: Optional[str] = None

@dataclass
class Line2dConfigureOptions:
    """Set a 2D line's static configuration and geometry."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # The line end channel.
    end: Optional[Channel2d] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin.
    origin: Optional[OsbOrigin] = None
    # The line start channel.
    start: Optional[Channel2d] = None
    # The sprite texture path.
    texturePath: Optional[str] = None
    # The line thickness channel.
    thickness: Optional[Channel2d] = None

@dataclass
class Line2dCreateOptions:
    """Create a 2D line node referencing a line texture with optional origin and bitmap size."""
    # The line texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The line anchor origin.
    origin: Optional[OsbOrigin] = None
    # An optional line node name for generator lookups.
    name: Optional[str] = None

@dataclass
class Line3dConfigureOptions:
    """Set a 3D line's static configuration and geometry."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The extended-line cap overlap.
    capOverlap: Optional[float] = None
    # The optional extended-line cap sprite.
    capSprite: Optional[str] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The extended-line edge overlap.
    edgeOverlap: Optional[float] = None
    # The optional extended-line edge sprite.
    edgeSprite: Optional[str] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the extended-line end cap is enabled.
    enableEndCap: Optional[bool] = None
    # Whether the extended-line start cap is enabled.
    enableStartCap: Optional[bool] = None
    # The line end keyframes.
    end: Optional[List[Keyframe3]] = None
    # Extended-line end thickness keyframes.
    endThickness: Optional[List[Keyframe1]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # Whether extended-line caps rotate with the line direction.
    orientedCaps: Optional[bool] = None
    # The sprite anchor origin id (`0..8`).
    origin: Optional[int] = None
    # The local pivot.
    pivot: Optional[Vector3] = None
    # The child ordering strategy.
    sorter: Optional[SorterType] = None
    # The sort key used by index sorters.
    sortIndex: Optional[float] = None
    # The line start keyframes.
    start: Optional[List[Keyframe3]] = None
    # Extended-line start thickness keyframes.
    startThickness: Optional[List[Keyframe1]] = None
    # The texture path.
    texturePath: Optional[str] = None
    # The line thickness keyframes.
    thickness: Optional[List[Keyframe1]] = None
    # The painter's-algorithm depth.
    zDepth: Optional[float] = None

@dataclass
class Line3dCreateOptions:
    """Create a 3D line node referencing a line texture with optional origin and bitmap size."""
    # The line texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The line anchor origin id (`0..8`).
    origin: Optional[int] = None
    # An optional line node name for generator lookups.
    name: Optional[str] = None

@dataclass
class Line3dExCreateOptions:
    """A `Line3d.createEx` request (extended line with separate start/end thickness)."""
    # The body texture path.
    texturePath: str
    # Optional edge texture path.
    edgeSprite: Optional[str] = None
    # Optional cap texture path.
    capSprite: Optional[str] = None
    # The line anchor origin id (`0..8`).
    origin: Optional[int] = None
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # Cap overlap distance.
    capOverlap: Optional[float] = None
    # Minimum visible edge height.
    edgeOverlap: Optional[float] = None
    # Whether the end cap is enabled.
    enableEndCap: Optional[bool] = None
    # Whether the start cap is enabled.
    enableStartCap: Optional[bool] = None
    # Initial end thickness multiplier.
    endThickness: Optional[float] = None
    # Whether caps rotate with the line direction.
    orientedCaps: Optional[bool] = None
    # Initial start thickness multiplier.
    startThickness: Optional[float] = None

@dataclass
class LineIntersectOptions:
    """A line-segment intersection request."""
    # The first segment's start.
    a1: Vector2
    # The first segment's end.
    a2: Vector2
    # The second segment's start.
    b1: Vector2
    # The second segment's end.
    b2: Vector2

@dataclass
class LoopDetectOptions:
    """Detect a repeating loop period in a channel or sample sequence."""
    # The sampled signal.
    samples: List[LoopSample]
    # Minimum candidate period.
    minPeriod: float
    # Maximum candidate period.
    maxPeriod: float
    # Maximum allowed mismatch.
    tolerance: float

@dataclass
class MaskLayerOptions:
    """`Mask.layer`."""
    # The storyboard.
    storyboard: Storyboard
    # The identifier of the layer whose sprites are masked.
    layer: str
    # The mask.
    mask: Mask
    # The masking options.
    options: Optional[MaskOptions] = None

@dataclass
class MaskSpriteOptions:
    """`Mask.sprite`."""
    # The sprite to mask.
    sprite: StoryboardSprite
    # The mask.
    mask: Mask
    # The masking options.
    options: Optional[MaskOptions] = None

@dataclass
class MathAbsOptions:
    """Return the absolute value."""
    # The scalar operand.
    value: float

@dataclass
class MathAcosOptions:
    """Return the arccosine in radians."""
    # The scalar operand.
    value: float

@dataclass
class MathAsinOptions:
    """Return the arcsine in radians."""
    # The scalar operand.
    value: float

@dataclass
class MathAtan2Options:
    """Return the four-quadrant arctangent of `y / x`."""
    # The numerator (Y coordinate).
    y: float
    # The denominator (X coordinate).
    x: float

@dataclass
class MathAtanOptions:
    """Return the arctangent in radians."""
    # The scalar operand.
    value: float

@dataclass
class MathCeilOptions:
    """Round up to the nearest integer."""
    # The scalar operand.
    value: float

@dataclass
class MathClamp01Options:
    """Clamp a value to the interval `0.0..=1.0`."""
    # The value to clamp.
    value: float

@dataclass
class MathClampOptions:
    """Clamp a value to the inclusive range `min..=max`."""
    # The value to clamp.
    value: float
    # The lower bound.
    min: float
    # The upper bound.
    max: float

@dataclass
class MathCosOptions:
    """Return the cosine of an angle in radians."""
    # The scalar operand.
    value: float

@dataclass
class MathDegreesOptions:
    """Convert radians to degrees."""
    # The angle in radians.
    radians: float

@dataclass
class MathExpOptions:
    """Return `e` raised to the value."""
    # The scalar operand.
    value: float

@dataclass
class MathFloorOptions:
    """Round down to the nearest integer."""
    # The scalar operand.
    value: float

@dataclass
class MathHypotOptions:
    """Return the Euclidean distance from the origin to the point `(a, b)`."""
    # The first leg.
    a: float
    # The second leg.
    b: float

@dataclass
class MathLerpOptions:
    """Linearly interpolate between two scalars by `t`."""
    # The value at `t = 0`.
    a: float
    # The value at `t = 1`.
    b: float
    # The interpolation factor.
    t: float

@dataclass
class MathLog10Options:
    """Return the base-10 logarithm."""
    # The scalar operand.
    value: float

@dataclass
class MathLog2Options:
    """Return the base-2 logarithm."""
    # The scalar operand.
    value: float

@dataclass
class MathLogOptions:
    """Return the natural logarithm."""
    # The scalar operand.
    value: float

@dataclass
class MathMapRangeOptions:
    """Remap a value from one range to another."""
    # The value to remap.
    value: float
    # The input range start.
    inMin: float
    # The input range end.
    inMax: float
    # The output value at `inMin`.
    outMin: float
    # The output value at `inMax`.
    outMax: float

@dataclass
class MathMaxOptions:
    """Return the larger of two scalars."""
    # The first scalar operand.
    a: float
    # The second scalar operand.
    b: float

@dataclass
class MathMinOptions:
    """Return the smaller of two scalars."""
    # The first scalar operand.
    a: float
    # The second scalar operand.
    b: float

@dataclass
class MathPowOptions:
    """Raise `a` to the power `b`."""
    # The base.
    a: float
    # The exponent.
    b: float

@dataclass
class MathRadiansOptions:
    """Convert degrees to radians."""
    # The angle in degrees.
    degrees: float

@dataclass
class MathRoundOptions:
    """Round to the nearest integer."""
    # The scalar operand.
    value: float

@dataclass
class MathRoundToOptions:
    """Round a value to the requested number of decimal digits."""
    # The value to round.
    value: float
    # The number of decimal places.
    digits: int

@dataclass
class MathSignOptions:
    """Return the sign of a value (`-1`, `0` or `1`)."""
    # The scalar operand.
    value: float

@dataclass
class MathSinOptions:
    """Return the sine of an angle in radians."""
    # The scalar operand.
    value: float

@dataclass
class MathSmoothstepOptions:
    """Evaluate a smooth Hermite interpolation between two edges."""
    # The lower edge.
    edge0: float
    # The upper edge.
    edge1: float
    # The sample point.
    x: float

@dataclass
class MathSqrtOptions:
    """Return the square root."""
    # The scalar operand.
    value: float

@dataclass
class MathTanOptions:
    """Return the tangent of an angle in radians."""
    # The scalar operand.
    value: float

@dataclass
class MathTruncOptions:
    """Truncate toward zero."""
    # The scalar operand.
    value: float

@dataclass
class Matrix4DeterminantOptions:
    """Compute the determinant of a 4x4 matrix."""
    # The input matrix.
    value: Matrix4

@dataclass
class Matrix4FromEulerOptions:
    """Build a rotation matrix from intrinsic XYZ Euler angles (radians)."""
    # The X rotation in radians.
    x: float
    # The Y rotation in radians.
    y: float
    # The Z rotation in radians.
    z: float

@dataclass
class Matrix4FromQuaternionOptions:
    """Convert a quaternion to a rotation matrix."""
    # The quaternion to convert.
    quaternion: Quaternion

@dataclass
class Matrix4LookAtOptions:
    """Build a right-handed look-at view matrix."""
    # The eye position.
    eye: Vector3
    # The look-at target.
    target: Vector3
    # The up vector.
    up: Vector3

@dataclass
class Matrix4MultiplyOptions:
    """Multiply two 4x4 matrices."""
    # The left matrix.
    a: Matrix4
    # The right matrix.
    b: Matrix4

@dataclass
class Matrix4OrthographicOptions:
    """Build a right-handed orthographic projection matrix."""
    # The left clip plane.
    left: float
    # The right clip plane.
    right: float
    # The bottom clip plane.
    bottom: float
    # The top clip plane.
    top: float
    # The near clip distance.
    near: float
    # The far clip distance.
    far: float

@dataclass
class Matrix4PerspectiveOptions:
    """Build a right-handed perspective projection matrix."""
    # The vertical field of view in radians.
    fovY: float
    # The aspect ratio (width / height).
    aspect: float
    # The near clip distance.
    near: float
    # The far clip distance.
    far: float

@dataclass
class Matrix4RotationXOptions:
    """Build a rotation matrix around the X axis (radians)."""
    # The rotation angle in radians.
    angle: float

@dataclass
class Matrix4RotationYOptions:
    """Build a rotation matrix around the Y axis (radians)."""
    # The rotation angle in radians.
    angle: float

@dataclass
class Matrix4RotationZOptions:
    """Build a rotation matrix around the Z axis (radians)."""
    # The rotation angle in radians.
    angle: float

@dataclass
class Matrix4ScaleOptions:
    """Build a scale matrix."""
    # The per-axis scale.
    scale: Vector3

@dataclass
class Matrix4TransformPointOptions:
    """Project a 3D point through a 4x4 matrix."""
    # The transform matrix.
    matrix: Matrix4
    # The point to transform.
    point: Vector3

@dataclass
class Matrix4TransformVectorOptions:
    """Transform a 4D vector by a 4x4 matrix."""
    # The transform matrix.
    matrix: Matrix4
    # The vector to transform.
    vector: Vector4

@dataclass
class Matrix4TranslationOptions:
    """Build a translation matrix."""
    # The translation vector.
    translation: Vector3

@dataclass
class Matrix4TransposeOptions:
    """Transpose a 4x4 matrix."""
    # The matrix to transpose.
    value: Matrix4

@dataclass
class MediaInfoOptions:
    """A media probe request (`Media.info`)."""
    # The media file to read.
    path: str
    # The `ffprobe` executable for this call (default: `Media.setTools`, then next to
    # `ffmpeg`, then `PATH`).
    ffprobePath: Optional[str] = None

@dataclass
class MediaSetToolsOptions:
    """A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later
media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins)."""
    # The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
    ffmpeg: Optional[str] = None
    # The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`.
    ffprobe: Optional[str] = None

@dataclass
class Mesh2dConfigureOptions:
    """Set a 2D mesh's static configuration and geometry."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The mesh faces.
    faces: Optional[List[MeshFace]] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # Material name to sprite path.
    materials: Optional[Any] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin.
    origin: Optional[OsbOrigin] = None
    # The mesh point channels.
    points: Optional[List[Channel2d]] = None
    # The sprite texture path.
    texturePath: Optional[str] = None
    # The mesh vertices.
    vertices: Optional[List[Vector2]] = None

@dataclass
class Mesh2dCreateOptions:
    """Create a 2D mesh node with optional texture, origin and bitmap size."""
    # The default texture path.
    texturePath: Optional[str] = None
    # The texture anchor origin.
    origin: Optional[OsbOrigin] = None
    # A label for debugging.
    name: Optional[str] = None
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None

@dataclass
class Mesh2dRotationFlipOptions:
    """A request to reflect a 2D mesh state across its local axes."""
    # The state to update.
    state: Object2dState
    # Whether to negate the rotation.
    flip: Optional[bool] = None

@dataclass
class Mesh3dConfigureOptions:
    """Set a 3D mesh's static configuration and geometry."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The mesh faces.
    faces: Optional[List[MeshFace]] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # Material name to sprite path.
    materials: Optional[Any] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin id (`0..8`).
    origin: Optional[int] = None
    # The local pivot.
    pivot: Optional[Vector3] = None
    # The mesh point channels.
    points: Optional[List[List[Keyframe3]]] = None
    # The child ordering strategy.
    sorter: Optional[SorterType] = None
    # The sort key used by index sorters.
    sortIndex: Optional[float] = None
    # The texture path.
    texturePath: Optional[str] = None
    # The mesh vertices.
    vertices: Optional[List[Vector3]] = None
    # The painter's-algorithm depth.
    zDepth: Optional[float] = None

@dataclass
class Mesh3dCreateOptions:
    """Create a 3D mesh node with optional name, texture, origin and bitmap size."""
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Mesh3dRotationFlipOptions:
    """A request to reflect a 3D mesh state across its local axes."""
    # The state to update.
    state: Object3dState
    # Whether to negate the rotation.
    flip: Optional[bool] = None

@dataclass
class Node2dAddChildOptions:
    """Append a child node, sprite or sprite group to a 2D group node and return
the updated node."""
    # The node to update.
    node: Node2d
    # The child node, storyboard sprite or storyboard layer/group to append.
    child: Union[StoryboardSprite, StoryboardLayer, Node2d]

@dataclass
class Node2dAddChildrenOptions:
    """Append several child nodes, sprites and sprite groups to a 2D group node and
return the updated node."""
    # The node to update.
    node: Node2d
    # The child nodes, storyboard sprites and storyboard layers/groups to append.
    children: List[Union[StoryboardSprite, StoryboardLayer, Node2d]]

@dataclass
class Node2dBoundsOptions:
    """A node screen-bounds query."""
    # The sample time in milliseconds.
    time: float
    # The sprite size including depth.
    size: Vector3
    # A custom bounds rectangle.
    bounds: Optional[Box2] = None
    # An additional origin offset.
    originOffset: Optional[Vector2] = None

@dataclass
class Node2dClearOptions:
    """A node command-clear request."""
    # Whether overlapping commands are trimmed.
    cleanCut: Optional[bool] = None
    # The range start in milliseconds.
    fromTime: Optional[float] = None
    # The optional command kind to clear.
    kind: Optional[StoryboardCommandKind] = None
    # The range end in milliseconds.
    toTime: Optional[float] = None

@dataclass
class Node2dCommandOptions:
    """A 2D node command request (also used by scene-embedded nodes)."""
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command start time in milliseconds.
    startTime: Optional[float] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The command's start value payload.
    start: Optional[CommandValue] = None
    # The command's end value payload.
    end: Optional[CommandValue] = None
    # The parameter kind for a parameter command.
    parameter: Optional[ParameterType] = None
    # The command kind.
    kind: Optional[StoryboardCommandKind] = None

@dataclass
class Node2dConfigureOptions:
    """Set a 2D node's static configuration (the shared object configuration plus its origin)."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin.
    origin: Optional[OsbOrigin] = None

@dataclass
class Node2dCreateOptions:
    """Create an empty 2D group node with an optional name and layer."""
    # The target layer: an osu! layer assignment or a storyboard layer handle.
    layer: Optional[OsbLayer] = None
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Node2dLoopOptions:
    """A node loop-group start request."""
    # The number of iterations.
    count: Optional[float] = None
    # The loop start time in milliseconds.
    startTime: Optional[float] = None

@dataclass
class Node2dNameOptions:
    """A node name update request."""
    # The new display name.
    name: Optional[str] = None

@dataclass
class Node2dOrientationOptions:
    """An orientation command request for a 2D node using quaternion interpolation."""
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command start time in milliseconds.
    startTime: Optional[float] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The starting orientation quaternion.
    start: Optional[Vector4] = None
    # The ending orientation quaternion.
    end: Optional[Vector4] = None
    # The axes locked during quaternion interpolation.
    lockedAxes: Optional[List[ChannelAxis]] = None

@dataclass
class Node2dParameterCommandOptions:
    """A parameter command request for a 2D node."""
    # The command start time in milliseconds.
    startTime: float
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The parameter kind.
    parameter: Optional[ParameterType] = None
    # The starting scalar amount.
    start: Optional[float] = None
    # The ending scalar amount.
    end: Optional[float] = None

@dataclass
class Node2dScalarCommandOptions:
    """A scalar command request for a 2D node."""
    # The command start time in milliseconds.
    startTime: float
    # The starting scalar value.
    start: float
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The ending scalar value.
    end: Optional[float] = None

@dataclass
class Node2dTimeRangeOptions:
    """Return the 2D node subtree's keyframed time span."""
    # The node to inspect.
    node: Node2d

@dataclass
class Node2dToggleCommandOptions:
    """A toggle command request (additive, flipH, flipV) for a 2D node."""
    # The time the toggle starts in milliseconds.
    startTime: float
    # The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
    endTime: Optional[float] = None

@dataclass
class Node2dTriggerOptions:
    """A node trigger-group start request."""
    # The trigger end time in milliseconds.
    endTime: Optional[float] = None
    # The trigger group index.
    group: Optional[int] = None
    # The trigger name.
    name: Optional[str] = None
    # The trigger start time in milliseconds.
    startTime: Optional[float] = None

@dataclass
class Node2dVectorCommandOptions:
    """A vector command request for a 2D node."""
    # The command start time in milliseconds.
    startTime: float
    # The starting vector value.
    start: Vector2
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The ending vector value.
    end: Optional[Vector2] = None

@dataclass
class Node3dAddChildOptions:
    """Append a child node, sprite or sprite group to a 3D group node and return
the updated node."""
    # The node to update.
    node: Node3d
    # The child node, storyboard sprite or storyboard layer/group to append.
    child: Union[StoryboardSprite, StoryboardLayer, Node3d]

@dataclass
class Node3dAddChildrenOptions:
    """Append several child nodes, sprites and sprite groups to a 3D group node and
return the updated node."""
    # The node to update.
    node: Node3d
    # The child nodes, storyboard sprites and storyboard layers/groups to append.
    children: List[Union[StoryboardSprite, StoryboardLayer, Node3d]]

@dataclass
class Node3dBoundsOptions:
    """A node screen-bounds query in 3D."""
    # The sample time in milliseconds.
    time: float
    # The sprite size including depth.
    size: Vector3
    # A custom bounds rectangle.
    bounds: Optional[Box2] = None
    # An additional origin offset.
    originOffset: Optional[Vector2] = None

@dataclass
class Node3dClearOptions:
    """A 3D node command-clear request."""
    # Whether overlapping commands are trimmed.
    cleanCut: Optional[bool] = None
    # The range start in milliseconds.
    fromTime: Optional[float] = None
    # The optional command kind to clear.
    kind: Optional[StoryboardCommandKind] = None
    # The range end in milliseconds.
    toTime: Optional[float] = None

@dataclass
class Node3dCommandOptions:
    """A 3D node command request."""
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command start time in milliseconds.
    startTime: Optional[float] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The command's start value payload.
    start: Optional[CommandValue] = None
    # The command's end value payload.
    end: Optional[CommandValue] = None
    # The parameter kind for a parameter command.
    parameter: Optional[ParameterType] = None
    # The command kind.
    kind: Optional[StoryboardCommandKind] = None

@dataclass
class Node3dConfigureOptions:
    """Set a 3D node's static configuration (the shared object configuration plus origin, pivot, depth and sorting)."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin id (`0..8`).
    origin: Optional[int] = None
    # The local pivot.
    pivot: Optional[Vector3] = None
    # The child ordering strategy.
    sorter: Optional[SorterType] = None
    # The sort key used by index sorters.
    sortIndex: Optional[float] = None
    # The painter's-algorithm depth.
    zDepth: Optional[float] = None

@dataclass
class Node3dCreateOptions:
    """A `Node3d.create` request: an empty group node."""
    # The target layer: an osu! layer assignment or a storyboard layer handle.
    layer: Optional[OsbLayer] = None
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Node3dLoopOptions:
    """A 3D node loop-group start request."""
    # The number of iterations.
    count: Optional[float] = None
    # The loop start time in milliseconds.
    startTime: Optional[float] = None

@dataclass
class Node3dNameOptions:
    """A 3D node name update request."""
    # The new display name.
    name: Optional[str] = None

@dataclass
class Node3dOrientationOptions:
    """An orientation command request for a 3D node using quaternion interpolation."""
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command start time in milliseconds.
    startTime: Optional[float] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The starting orientation quaternion.
    start: Optional[Vector4] = None
    # The ending orientation quaternion.
    end: Optional[Vector4] = None
    # The axes locked during quaternion interpolation.
    lockedAxes: Optional[List[ChannelAxis]] = None

@dataclass
class Node3dParameterCommandOptions:
    """A parameter command request for a 3D node."""
    # The command start time in milliseconds.
    startTime: float
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The parameter kind.
    parameter: Optional[ParameterType] = None
    # The starting scalar amount.
    start: Optional[float] = None
    # The ending scalar amount.
    end: Optional[float] = None

@dataclass
class Node3dScalarCommandOptions:
    """A scalar command request for a 3D node."""
    # The command start time in milliseconds.
    startTime: float
    # The starting scalar value.
    start: float
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The ending scalar value.
    end: Optional[float] = None

@dataclass
class Node3dTimeRangeOptions:
    """Return the 3D node subtree's keyframed time span."""
    # The node to inspect.
    node: Node3d

@dataclass
class Node3dToggleCommandOptions:
    """A toggle command request (additive, flipH, flipV) for a 3D node."""
    # The time the toggle starts in milliseconds.
    startTime: float
    # The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
    endTime: Optional[float] = None

@dataclass
class Node3dTriggerOptions:
    """A 3D node trigger-group start request."""
    # The trigger end time in milliseconds.
    endTime: Optional[float] = None
    # The trigger group index.
    group: Optional[int] = None
    # The trigger name.
    name: Optional[str] = None
    # The trigger start time in milliseconds.
    startTime: Optional[float] = None

@dataclass
class Node3dVectorCommandOptions:
    """A vector command request for a 3D node."""
    # The command start time in milliseconds.
    startTime: float
    # The starting vector value.
    start: Vector3
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The ending vector value.
    end: Optional[Vector3] = None

@dataclass
class Object2dAddChildOptions:
    """Append a child to a 2D object."""
    # The child node, storyboard sprite or storyboard layer/group to append.
    child: Union[StoryboardSprite, StoryboardLayer, Node2d]

@dataclass
class Object2dAddChildrenOptions:
    """Append several children to a 2D object."""
    # The child nodes, storyboard sprites and storyboard layers/groups to append.
    children: List[Union[StoryboardSprite, StoryboardLayer, Node2d]]

@dataclass
class Object2dAdditiveOptions:
    """An additive-blend mutation request for a 2D sprite."""
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command start time in milliseconds.
    startTime: Optional[float] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # Whether additive blending is enabled.
    additive: Optional[bool] = None

@dataclass
class Object2dColorOptions:
    """A 2D object color mutation request."""
    # The command start time in milliseconds.
    startTime: float
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The color at the start.
    start: Optional[Color4] = None
    # The color at the end.
    end: Optional[Color4] = None
    # A constant color value.
    color: Optional[Color4] = None

@dataclass
class Object2dConfigureOptions:
    """Set a 2D object's static configuration and return its information.

Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Object2dExcludeOptions:
    """A 2D object exclusion mutation request."""
    # Whether the object is excluded from output.
    exclude: bool

@dataclass
class Object2dFadeOptions:
    """A 2D object fade-opacity mutation request."""
    # The command start time in milliseconds.
    startTime: float
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The opacity at the start.
    start: Optional[float] = None
    # The opacity at the end.
    end: Optional[float] = None
    # A constant opacity value.
    opacity: Optional[float] = None

@dataclass
class Object2dGetChildOptions:
    """Look up a child of a 2D object by index."""
    # The zero-based child index.
    index: int

@dataclass
class Object2dRemoveChildOptions:
    """Remove a child from a 2D object by index."""
    # The zero-based child index.
    index: int

@dataclass
class Object2dRemoveChildrenOptions:
    """Remove several children from a 2D object by index."""
    # The zero-based child indexes.
    indexes: List[int]

@dataclass
class Object2dStateOptions:
    """A request to sample a 2D node."""
    # The sample time in milliseconds.
    time: float

@dataclass
class Object2dTimeOptions:
    """An active-state query for a 2D object."""
    # The sample time in milliseconds.
    time: float

@dataclass
class Object2dWriteOsbOptions:
    """A `.osb` write request for a 2D object."""
    # Optional writer/export settings.
    exportSettings: Optional[ExportSettings] = None

@dataclass
class Object3dAddChildOptions:
    """Append a child to a 3D object."""
    # The child node, storyboard sprite or storyboard layer/group to append.
    child: Union[StoryboardSprite, StoryboardLayer, Node3d]

@dataclass
class Object3dAddChildrenOptions:
    """Append several children to a 3D object."""
    # The child nodes, storyboard sprites and storyboard layers/groups to append.
    children: List[Union[StoryboardSprite, StoryboardLayer, Node3d]]

@dataclass
class Object3dAdditiveOptions:
    """An additive-blend mutation request for a 3D sprite."""
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command start time in milliseconds.
    startTime: Optional[float] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # Whether additive blending is enabled.
    additive: Optional[bool] = None

@dataclass
class Object3dColorOptions:
    """A 3D object color mutation request."""
    # The command start time in milliseconds.
    startTime: float
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The color at the start.
    start: Optional[Color4] = None
    # The color at the end.
    end: Optional[Color4] = None
    # A constant color value.
    color: Optional[Color4] = None

@dataclass
class Object3dConfigureOptions:
    """Set a 3D object's static configuration and return its information.

Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Object3dExcludeOptions:
    """A 3D object exclusion mutation request."""
    # Whether the object is excluded from output.
    exclude: bool

@dataclass
class Object3dFadeOptions:
    """A 3D object fade-opacity mutation request."""
    # The command start time in milliseconds.
    startTime: float
    # The easing function.
    easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]] = None
    # The command end time in milliseconds.
    endTime: Optional[float] = None
    # The opacity at the start.
    start: Optional[float] = None
    # The opacity at the end.
    end: Optional[float] = None
    # A constant opacity value.
    opacity: Optional[float] = None

@dataclass
class Object3dGetChildOptions:
    """Look up a child of a 3D object by index."""
    # The zero-based child index.
    index: int

@dataclass
class Object3dRemoveChildOptions:
    """Remove a child from a 3D object by index."""
    # The zero-based child index.
    index: int

@dataclass
class Object3dRemoveChildrenOptions:
    """Remove several children from a 3D object by index."""
    # The zero-based child indexes.
    indexes: List[int]

@dataclass
class Object3dRotationFlipOptions:
    """An `Object3d.rotationFlip` request: optionally negates a state's rotation."""
    # The state to update.
    state: Object3dState
    # Whether to negate the rotation.
    flip: Optional[bool] = None

@dataclass
class Object3dStateOptions:
    """A request to sample a 3D node."""
    # The sample time in milliseconds.
    time: float

@dataclass
class Object3dTimeOptions:
    """An active-state query for a 3D object."""
    # The sample time in milliseconds.
    time: float

@dataclass
class Object3dWriteOsbOptions:
    """A `.osb` write request for a 3D object."""
    # Optional writer/export settings.
    exportSettings: Optional[ExportSettings] = None

@dataclass
class OptimizeOsuOptions:
    """An `.osu` optimization request."""
    # The `.osu` beatmap text.
    text: str

@dataclass
class OptimizeReduceCommandsOptions:
    """`Optimize.reduceCommands`: resample and simplify an existing storyboard's
commands with the generate sampling (per kind; loops and triggers kept)."""
    # The storyboard model. Give `text` instead to parse, reduce and (with
    # `exportSettings`) export in one call.
    storyboard: Optional[Storyboard] = None
    # The per-kind sampling (the generate defaults when absent).
    sampling: Optional[CommandSampling] = None
    # The sample step in milliseconds when the sampling sets none (default `16`).
    timeStep: Optional[float] = None
    # Detect repeating commands as loops when parsing `text` (default `true`).
    detectLoops: Optional[bool] = None
    # Converts selected easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # Export the reduced storyboard as `.osb` text with these settings and
    # return `osb` instead of `storyboard`.
    exportSettings: Optional[ExportSettings] = None
    # `.osb` or `.osu` text to parse (alternative to `storyboard`).
    text: Optional[str] = None

@dataclass
class OptimizeReduceKeyframesOptions:
    """`Optimize.reduceKeyframes`: simplify a keyframe list on its own."""
    # The keyframes (any number of value components).
    keyframes: List[ChannelKeyframe]
    # Converts selected easings into sampled linear keyframes (disabled by default).
    easingBake: Optional[EasingBake] = None
    # How they are reduced.
    sampling: Optional[KeyframeSampling] = None

@dataclass
class OptimizeRequestOptions:
    """An `.osb` optimization request."""
    # The `.osb` storyboard text.
    text: str
    # The optimization options.
    options: OptimizeOptions
    # Optional writer/export settings for the optimized `.osb` text.
    exportSettings: Optional[ExportSettings] = None

@dataclass
class OptimizeSmoothKeyframesOptions:
    """`Optimize.smoothKeyframes`: remove jitter from a keyframe list without
reducing it."""
    # The keyframes (any number of value components).
    keyframes: List[ChannelKeyframe]
    # Converts selected easings into sampled linear keyframes (disabled by default).
    easingBake: Optional[EasingBake] = None
    # The One Euro filter settings (defaults when absent).
    smoothing: Optional[MotionSmoothing] = None

@dataclass
class OptimizeStoryboardOptions:
    """A live-model optimization/export request."""
    # The storyboard model (`Generator.storyboard` shape).
    storyboard: Storyboard
    # The optimization options.
    options: OptimizeOptions
    # Optional writer/export settings for the optimized `.osb` text.
    exportSettings: Optional[ExportSettings] = None

@dataclass
class OrientationResolveOptions:
    """Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context."""
    # The orientation algorithm.
    orientation: SpriteOrientation
    # The projected sprite context.
    context: ProjectionContext

@dataclass
class OriginGetOriginVectorOptions:
    """Return an anchor origin's offset vector for an image size."""
    # The anchor origin.
    origin: OsbOrigin
    # The image width.
    width: float
    # The image height.
    height: float

@dataclass
class OriginInScreenBoundsOptions:
    """Check whether a rotated sprite's bounds intersect the screen."""
    # The sprite centre.
    position: Vector2
    # The sprite size.
    size: Vector2
    # The rotation in radians.
    rotation: float
    # The resolved origin offset.
    origin: Vector2

@dataclass
class OriginResolveAnchor3dOptions:
    """Resolve a 3D anchor point relative to an image size and origin."""
    # The anchor origin.
    origin: OsbOrigin
    # The anchor offset in texture pixels.
    anchor: Vector3
    # The image width.
    width: float
    # The image height.
    height: float

@dataclass
class OriginResolveAnchorOptions:
    """Resolve a 2D anchor point relative to an image size and origin."""
    # The anchor origin.
    origin: OsbOrigin
    # The anchor offset in texture pixels.
    anchor: Vector2
    # The image width.
    width: float
    # The image height.
    height: float

@dataclass
class OszExportOptions:
    """An `.osz` export request."""
    # The output `.osz` path.
    output: str
    # The files to pack (they are stored under their base names).
    files: List[str]

@dataclass
class OszImportOptions:
    """An `.osz` import request."""
    # The `.osz` path.
    path: str
    # The directory to extract into.
    outputDir: str

@dataclass
class ParentOptions:
    """A request for the current object's parent in a tree."""
    # The root scene, when resolving a scene child parent.
    scene: Optional[Scene2d] = None
    # The root 3D scene, when resolving a scene child parent.
    scene3d: Optional[Scene3d] = None

@dataclass
class ParseBytesOptions:
    """A binary STL/GLB parsing request."""
    # The file bytes.
    bytes: List[int]
    # Parsing/material options.
    parseOptions: Optional[ObjParseOptions] = None

@dataclass
class ParseObjOptions:
    """A text-based OBJ parsing request."""
    # The OBJ text.
    text: str
    # Parsing/material options.
    parseOptions: Optional[ObjParseOptions] = None

@dataclass
class ParseStoryboardOptions:
    """A request parsing storyboard text into the storyboard model."""
    # The `.osb` or `.osu [Events]` text payload.
    text: str
    # Detect consistently repeating commands and turn them into loop groups
    # (default `true`; `false` keeps the authored command layout).
    detectLoops: Optional[bool] = None

@dataclass
class PathOptions:
    """A request carrying a single file path."""
    # The input file path.
    path: str

@dataclass
class ProjectBytesOptions:
    """An archive's bytes."""
    # The archive bytes.
    bytes: List[int]

@dataclass
class ProjectClearDataOptions:
    """`Project.clearData`: a project folder and the tables whose rows stay."""
    # The project root.
    root: str
    # Tables to leave untouched (ignoring ASCII case), such as a settings table.
    keep: Optional[List[str]] = None
    # The manifest file name (`osbp.yaml` by default).
    manifestFile: Optional[str] = None

@dataclass
class ProjectFolderOptions:
    """A project folder."""
    # The project root.
    root: str
    # The manifest file name (`osbp.yaml` by default).
    manifestFile: Optional[str] = None

@dataclass
class ProjectManifestOptions:
    """A manifest."""
    # The manifest.
    manifest: ProjectManifest

@dataclass
class ProjectPackFolderOptions:
    """`Project.packFolder`."""
    # The project root.
    root: str
    # Extra files (e.g. the After Effects project), replacing collected files
    # with the same path.
    extraEntries: Optional[List[ArchiveEntry]] = None
    # Extra files read from disk (e.g. a large After Effects project), so
    # their bytes are not sent with the request. They replace collected
    # files and `extra_entries` with the same path.
    extraFiles: Optional[List[ArchiveFile]] = None
    # The gzip level (0-9, default 6).
    level: Optional[int] = None
    # The manifest file name (`osbp.yaml` by default).
    manifestFile: Optional[str] = None
    # Write the archive to this file instead of returning its bytes.
    output: Optional[str] = None

@dataclass
class ProjectPackOptions:
    """`Project.pack`: archive entries."""
    # The files to archive.
    entries: List[ArchiveEntry]
    # The gzip level (0-9, default 6).
    level: Optional[int] = None

@dataclass
class ProjectSetExtensionOptions:
    """`Project.setExtension`."""
    # The manifest.
    manifest: ProjectManifest
    # The adapter id.
    adapterId: str
    # The adapter's data (`null` removes it).
    value: Any

@dataclass
class ProjectUnpackFolderOptions:
    """`Project.unpackFolder`."""
    # The folder to extract into.
    target: str
    # The archive bytes (used when `path` is absent).
    bytes: Optional[List[int]] = None
    # The manifest file name (`osbp.yaml` by default).
    manifestFile: Optional[str] = None
    # The archive file.
    path: Optional[str] = None

@dataclass
class QuaternionConjugateOptions:
    """Return the conjugate of a quaternion."""
    # The input quaternion.
    quaternion: Quaternion

@dataclass
class QuaternionDotOptions:
    """Compute the dot product of two quaternions."""
    # The first quaternion.
    a: Quaternion
    # The second quaternion.
    b: Quaternion

@dataclass
class QuaternionFromAxisAngleOptions:
    """Build a quaternion from an axis and an angle (radians)."""
    # The rotation axis.
    axis: Vector3
    # The rotation angle in radians.
    angle: float

@dataclass
class QuaternionFromEulerOptions:
    """Build a quaternion from intrinsic XYZ Euler angles (radians)."""
    # The X rotation in radians.
    x: float
    # The Y rotation in radians.
    y: float
    # The Z rotation in radians.
    z: float

@dataclass
class QuaternionLengthOptions:
    """Return the length of a quaternion."""
    # The input quaternion.
    quaternion: Quaternion

@dataclass
class QuaternionMultiplyOptions:
    """Multiply two quaternions."""
    # The left quaternion.
    a: Quaternion
    # The right quaternion.
    b: Quaternion

@dataclass
class QuaternionNormalizeOptions:
    """Normalize a quaternion to unit length."""
    # The quaternion to normalize.
    quaternion: Quaternion

@dataclass
class QuaternionRotateVectorOptions:
    """Rotate a 3D vector by a quaternion."""
    # The rotation quaternion.
    quaternion: Quaternion
    # The vector to rotate.
    vector: Vector3

@dataclass
class QuaternionSlerpOptions:
    """Spherically interpolate between two quaternions."""
    # The quaternion at `t = 0`.
    a: Quaternion
    # The quaternion at `t = 1`.
    b: Quaternion
    # The interpolation factor.
    t: float

@dataclass
class QuaternionToMatrixOptions:
    """Convert a quaternion to a rotation matrix."""
    # The quaternion to convert.
    quaternion: Quaternion

@dataclass
class RandomIntOptions:
    """An integer random request (`min..max` with an exclusive upper bound)."""
    # The inclusive lower bound.
    min: int
    # The exclusive upper bound.
    max: int

@dataclass
class RandomOptions:
    """A deterministic random request."""
    # The inclusive lower bound.
    min: float
    # The exclusive upper bound.
    max: float

@dataclass
class RandomSeedOptions:
    """Set the deterministic RNG seed."""
    # The new RNG seed.
    seed: int

@dataclass
class RenderPlanBakesOptions:
    """`Render.planBakes`."""
    # The After Effects project.
    project: AeProject
    # The planning options.
    options: Optional[BakePlanOptions] = None

@dataclass
class RenderShapesOptions:
    """A shape-rendering request: a canvas, a background and a shape list."""
    # The canvas width in pixels.
    width: int
    # The canvas height in pixels.
    height: int
    # The shapes to draw, in order.
    shapes: List[Shape]
    # The output file path (its extension selects the format).
    output: str
    # The background colour (default transparent).
    background: Optional[RgbaColor] = None
    # Render at `n`x and downsample for anti-aliasing (default `1`).
    supersample: Optional[int] = None

@dataclass
class RuntimeObjectLookupOptions:
    """A generic object lookup request against a scene or the generator runtime."""
    # The object index to look up.
    index: Optional[int] = None
    # The object name to look up.
    name: Optional[str] = None

@dataclass
class SampleConfigureOptions:
    """Set a sample's static configuration: export flag and in/out points (a
sample playing outside them is dropped from output)."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them). Either point of a pair may be left
    # open: it then runs to the first or last command. Pairs are resolved into
    # ordered, merged timespans.
    activeSpans: Optional[List[ActiveSpan]] = None
    # Whether the sample is excluded from output.
    exclude: Optional[bool] = None

@dataclass
class SampleExcludeOptions:
    """Set a sample's excluded flag."""
    # Whether the sample is excluded from output.
    exclude: bool

@dataclass
class SampleWriteOsbOptions:
    """Write one sample to its `.osb` text line with writer settings."""
    # Optional writer/export settings.
    exportSettings: Optional[ExportSettings] = None

@dataclass
class SamplingColorOptions:
    """Create or configure the sampling of generated `color` commands."""
    # The reduction algorithm.
    algorithm: Optional[SamplingAlgorithm] = None
    # The largest error a reduced command may have, in this kind's units.
    tolerance: Optional[float] = None
    # The sample step in milliseconds.
    timeStep: Optional[float] = None
    # Decimal places each value is rounded to.
    decimals: Optional[int] = None
    # Converts easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # Milliseconds before the last keyframe kept as sampled (not reduced).
    endThreshold: Optional[float] = None
    # A sampling value to start from; the other fields override it.
    sampling: Optional[ColorSampling] = None
    # Removes jitter before reducing (inherits the sampling default; off by default).
    smoothing: Optional[MotionSmoothing] = None
    # Milliseconds from the first keyframe kept as sampled (not reduced).
    startThreshold: Optional[float] = None
    # Milliseconds at the start of the command set kept as sampled (not
    # reduced); sets both thresholds when `startThreshold`/`endThreshold`
    # are unset.
    threshold: Optional[float] = None

@dataclass
class SamplingFadeOptions:
    """Create or configure the sampling of generated `fade` commands."""
    # The reduction algorithm.
    algorithm: Optional[SamplingAlgorithm] = None
    # The largest error a reduced command may have, in this kind's units.
    tolerance: Optional[float] = None
    # The sample step in milliseconds.
    timeStep: Optional[float] = None
    # Decimal places each value is rounded to.
    decimals: Optional[int] = None
    # Converts easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # Milliseconds before the last keyframe kept as sampled (not reduced).
    endThreshold: Optional[float] = None
    # A sampling value to start from; the other fields override it.
    sampling: Optional[FadeSampling] = None
    # Removes jitter before reducing (inherits the sampling default; off by default).
    smoothing: Optional[MotionSmoothing] = None
    # Milliseconds from the first keyframe kept as sampled (not reduced).
    startThreshold: Optional[float] = None
    # Milliseconds at the start of the command set kept as sampled (not
    # reduced); sets both thresholds when `startThreshold`/`endThreshold`
    # are unset.
    threshold: Optional[float] = None

@dataclass
class SamplingMoveOptions:
    """Create or configure the sampling of generated `move` commands."""
    # The reduction algorithm.
    algorithm: Optional[SamplingAlgorithm] = None
    # The largest error a reduced command may have, in this kind's units.
    tolerance: Optional[float] = None
    # The sample step in milliseconds.
    timeStep: Optional[float] = None
    # Decimal places each value is rounded to.
    decimals: Optional[int] = None
    # Converts easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # Milliseconds before the last keyframe kept as sampled (not reduced).
    endThreshold: Optional[float] = None
    # A sampling value to start from; the other fields override it.
    sampling: Optional[MoveSampling] = None
    # Removes jitter before reducing (inherits the sampling default; off by default).
    smoothing: Optional[MotionSmoothing] = None
    # Milliseconds from the first keyframe kept as sampled (not reduced).
    startThreshold: Optional[float] = None
    # Milliseconds at the start of the command set kept as sampled (not
    # reduced); sets both thresholds when `startThreshold`/`endThreshold`
    # are unset.
    threshold: Optional[float] = None

@dataclass
class SamplingMoveXOptions:
    """Create or configure the sampling of generated `moveX` commands."""
    # The reduction algorithm.
    algorithm: Optional[SamplingAlgorithm] = None
    # The largest error a reduced command may have, in this kind's units.
    tolerance: Optional[float] = None
    # The sample step in milliseconds.
    timeStep: Optional[float] = None
    # Decimal places each value is rounded to.
    decimals: Optional[int] = None
    # Converts easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # Milliseconds before the last keyframe kept as sampled (not reduced).
    endThreshold: Optional[float] = None
    # A sampling value to start from; the other fields override it.
    sampling: Optional[MoveXSampling] = None
    # Removes jitter before reducing (inherits the sampling default; off by default).
    smoothing: Optional[MotionSmoothing] = None
    # Milliseconds from the first keyframe kept as sampled (not reduced).
    startThreshold: Optional[float] = None
    # Milliseconds at the start of the command set kept as sampled (not
    # reduced); sets both thresholds when `startThreshold`/`endThreshold`
    # are unset.
    threshold: Optional[float] = None

@dataclass
class SamplingMoveYOptions:
    """Create or configure the sampling of generated `moveY` commands."""
    # The reduction algorithm.
    algorithm: Optional[SamplingAlgorithm] = None
    # The largest error a reduced command may have, in this kind's units.
    tolerance: Optional[float] = None
    # The sample step in milliseconds.
    timeStep: Optional[float] = None
    # Decimal places each value is rounded to.
    decimals: Optional[int] = None
    # Converts easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # Milliseconds before the last keyframe kept as sampled (not reduced).
    endThreshold: Optional[float] = None
    # A sampling value to start from; the other fields override it.
    sampling: Optional[MoveYSampling] = None
    # Removes jitter before reducing (inherits the sampling default; off by default).
    smoothing: Optional[MotionSmoothing] = None
    # Milliseconds from the first keyframe kept as sampled (not reduced).
    startThreshold: Optional[float] = None
    # Milliseconds at the start of the command set kept as sampled (not
    # reduced); sets both thresholds when `startThreshold`/`endThreshold`
    # are unset.
    threshold: Optional[float] = None

@dataclass
class SamplingOptions:
    """Create or configure the sampling of every generated command kind."""
    # The default reduction algorithm for every kind.
    algorithm: Optional[SamplingAlgorithm] = None
    # The default sample step in milliseconds for every kind.
    timeStep: Optional[float] = None
    # `color` sampling.
    color: Optional[ColorSampling] = None
    # The default decimal places for every kind.
    decimals: Optional[int] = None
    # Converts selected easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # The default end threshold (ms before the last keyframe kept as sampled).
    endThreshold: Optional[float] = None
    # `fade` sampling.
    fade: Optional[FadeSampling] = None
    # `move` sampling.
    move: Optional[MoveSampling] = None
    # `moveX` sampling.
    moveX: Optional[MoveXSampling] = None
    # `moveY` sampling.
    moveY: Optional[MoveYSampling] = None
    # `rotate` sampling.
    rotate: Optional[RotateSampling] = None
    # A sampling value to start from; the other fields override it.
    sampling: Optional[CommandSampling] = None
    # `scale` sampling.
    scale: Optional[ScaleSampling] = None
    # `scaleVec` sampling.
    scaleVec: Optional[ScaleVecSampling] = None
    # The default jitter smoothing for every kind (off by default).
    smoothing: Optional[MotionSmoothing] = None
    # The default start threshold (ms from the first keyframe kept as sampled).
    startThreshold: Optional[float] = None
    # The default start and end threshold (ms kept as sampled) for every kind.
    threshold: Optional[float] = None

@dataclass
class SamplingRotateOptions:
    """Create or configure the sampling of generated `rotate` commands."""
    # The reduction algorithm.
    algorithm: Optional[SamplingAlgorithm] = None
    # The largest error a reduced command may have, in this kind's units.
    tolerance: Optional[float] = None
    # The sample step in milliseconds.
    timeStep: Optional[float] = None
    # Decimal places each value is rounded to.
    decimals: Optional[int] = None
    # Converts easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # Milliseconds before the last keyframe kept as sampled (not reduced).
    endThreshold: Optional[float] = None
    # A sampling value to start from; the other fields override it.
    sampling: Optional[RotateSampling] = None
    # Removes jitter before reducing (inherits the sampling default; off by default).
    smoothing: Optional[MotionSmoothing] = None
    # Milliseconds from the first keyframe kept as sampled (not reduced).
    startThreshold: Optional[float] = None
    # Milliseconds at the start of the command set kept as sampled (not
    # reduced); sets both thresholds when `startThreshold`/`endThreshold`
    # are unset.
    threshold: Optional[float] = None

@dataclass
class SamplingScaleOptions:
    """Create or configure the sampling of generated `scale` commands."""
    # The reduction algorithm.
    algorithm: Optional[SamplingAlgorithm] = None
    # The largest error a reduced command may have, in this kind's units.
    tolerance: Optional[float] = None
    # The sample step in milliseconds.
    timeStep: Optional[float] = None
    # Decimal places each value is rounded to.
    decimals: Optional[int] = None
    # Converts easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # Milliseconds before the last keyframe kept as sampled (not reduced).
    endThreshold: Optional[float] = None
    # A sampling value to start from; the other fields override it.
    sampling: Optional[ScaleSampling] = None
    # Removes jitter before reducing (inherits the sampling default; off by default).
    smoothing: Optional[MotionSmoothing] = None
    # Milliseconds from the first keyframe kept as sampled (not reduced).
    startThreshold: Optional[float] = None
    # Milliseconds at the start of the command set kept as sampled (not
    # reduced); sets both thresholds when `startThreshold`/`endThreshold`
    # are unset.
    threshold: Optional[float] = None

@dataclass
class SamplingScaleVecOptions:
    """Create or configure the sampling of generated `scaleVec` commands."""
    # The reduction algorithm.
    algorithm: Optional[SamplingAlgorithm] = None
    # The largest error a reduced command may have, in this kind's units.
    tolerance: Optional[float] = None
    # The sample step in milliseconds.
    timeStep: Optional[float] = None
    # Decimal places each value is rounded to.
    decimals: Optional[int] = None
    # Converts easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # Milliseconds before the last keyframe kept as sampled (not reduced).
    endThreshold: Optional[float] = None
    # A sampling value to start from; the other fields override it.
    sampling: Optional[ScaleVecSampling] = None
    # Removes jitter before reducing (inherits the sampling default; off by default).
    smoothing: Optional[MotionSmoothing] = None
    # Milliseconds from the first keyframe kept as sampled (not reduced).
    startThreshold: Optional[float] = None
    # Milliseconds at the start of the command set kept as sampled (not
    # reduced); sets both thresholds when `startThreshold`/`endThreshold`
    # are unset.
    threshold: Optional[float] = None

@dataclass
class Scene2dAddChildOptions:
    """A `Scene2d.addChild` request: append a child node, sprite or group to a
scene's root."""
    # The scene to update.
    scene: Scene2d
    # The child node, storyboard sprite or storyboard layer/group to append.
    child: Union[StoryboardSprite, StoryboardLayer, Node2d]

@dataclass
class Scene2dAddChildrenOptions:
    """A `Scene2d.addChildren` request: append several children to a scene's root."""
    # The scene to update.
    scene: Scene2d
    # The child nodes, storyboard sprites and storyboard layers/groups to append.
    children: List[Union[StoryboardSprite, StoryboardLayer, Node2d]]

@dataclass
class Scene2dAddTimelineOptions:
    """Wire request for `Scene2d.addTimeline` with its payload fields."""
    # The timeline to add.
    timeline: TimelineContext

@dataclass
class Scene2dConfigureOptions:
    """Set a 2D scene's static configuration and return its information."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Scene2dCreateNodeOptions:
    """A `Scene2d.createNode` request: an empty group node."""
    # The target layer: an osu! layer assignment or a storyboard layer handle.
    layer: Optional[OsbLayer] = None
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Scene2dGenerateOptions:
    """A `Scene2d.generate` request: a plain 2D scene."""
    # The 2D scene.
    input: Scene2d

@dataclass
class Scene2dStateOptions:
    """A 2D scene sampling request."""
    # The sample time in milliseconds.
    time: float

@dataclass
class Scene2dTimeRangeOptions:
    """A `Scene2d.timeRange` request: read a scene's keyframed span."""
    # The scene to inspect.
    scene: Scene2d

@dataclass
class Scene3dAddChildOptions:
    """A `Scene3d.addChild` request: append a child node, sprite or group to a
scene's root list."""
    # The scene to update.
    scene: Scene3d
    # The child node, storyboard sprite or storyboard layer/group to append.
    child: Union[StoryboardSprite, StoryboardLayer, Node3d]

@dataclass
class Scene3dAddChildrenOptions:
    """A `Scene3d.addChildren` request: append several children to a scene's root list."""
    # The scene to update.
    scene: Scene3d
    # The child nodes, storyboard sprites and storyboard layers/groups to append.
    children: List[Union[StoryboardSprite, StoryboardLayer, Node3d]]

@dataclass
class Scene3dAddTimelineOptions:
    """Wire request for `Scene3d.addTimeline` with its payload fields."""
    # The timeline to add.
    timeline: TimelineContext

@dataclass
class Scene3dConfigureOptions:
    """Set a 3D scene's static configuration and return its information."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Scene3dGenerateOptions:
    """A `Scene3d.generate` request: a plain 3D scene."""
    # The 3D scene.
    input: Scene3d

@dataclass
class Scene3dStateOptions:
    """A 3D scene sampling request."""
    # The sample time in milliseconds.
    time: float

@dataclass
class Scene3dTimeRangeOptions:
    """A `Scene3d.timeRange` request: read a scene's keyframed span."""
    # The scene to inspect.
    scene: Scene3d

@dataclass
class SceneCamera3dCreateOptions:
    """A 3D scene camera factory request."""
    # An optional camera selection index.
    index: Optional[int] = None
    # The 3D projection kind.
    kind: Optional[Camera3dKind] = None
    # An optional camera name.
    name: Optional[str] = None
    # Occlusion culling / hidden-surface removal options.
    occlusion: Optional[OcclusionOptions] = None

@dataclass
class SceneCameraCreateOptions:
    """A 2D scene camera factory request."""
    # An optional camera selection index.
    index: Optional[int] = None
    # An optional camera name.
    name: Optional[str] = None

@dataclass
class SceneCameraLookupOptions:
    """A scene camera lookup request."""
    # The camera index to look up.
    index: Optional[int] = None
    # The camera name to look up.
    name: Optional[str] = None

@dataclass
class SceneCreateOptions:
    """A `Generator.createScene2d` / `createScene3d` request: optional scene metadata."""
    # An optional scene selection index.
    index: Optional[int] = None
    # An optional scene name for generator lookups.
    name: Optional[str] = None

@dataclass
class SceneGenerateOptions:
    """A `Generator.generateScene` request: the scene to bake."""
    # The 2D or 3D scene.
    scene: Scene
    # The generate options (time step, sampling, filters, easing intensities,
    # offsets and loops), from `Generator.createGenerateOptions`.
    options: Optional[GenerateOptions] = None

@dataclass
class SceneTargetOptions:
    """A scene object factory request with a target scene."""
    # An optional layer.
    layer: Optional[OsbLayer] = None
    # An optional object name.
    name: Optional[str] = None
    # The target scene.
    scene: Optional[Scene2d] = None
    # The target 3D scene.
    scene3d: Optional[Scene3d] = None

@dataclass
class ScriptgenAeBrewOptions:
    """`Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`."""
    # The storyboard to mirror.
    storyboard: Optional[Storyboard] = None
    # The script options.
    options: Optional[AeBrewScriptOptions] = None
    # The baking options for `project`.
    bake: Optional[AeStoryboardOptions] = None
    # Generate options applied to `project`'s keyframes before baking.
    generate: Optional[GenerateOptions] = None
    # The After Effects project to bake (used when `storyboard` is omitted).
    project: Optional[AeProject] = None

@dataclass
class ScriptgenSdkOptions:
    """`Scriptgen.sdk`."""
    # The After Effects project.
    project: AeProject
    # The language to emit.
    language: Optional[SdkLanguage] = None
    # The module (class/constant) name (`AeProject` by default).
    module: Optional[str] = None

@dataclass
class ScriptgenStorybrewOptions:
    """`Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard`
composition) or from baking `project` (one source file per composition)."""
    # The storyboard to mirror.
    storyboard: Optional[Storyboard] = None
    # The script options.
    options: Optional[StorybrewScriptOptions] = None
    # The baking options for `project`.
    bake: Optional[AeStoryboardOptions] = None
    # Generate options applied to `project`'s keyframes before baking.
    generate: Optional[GenerateOptions] = None
    # The After Effects project to bake (used when `storyboard` is omitted).
    project: Optional[AeProject] = None

@dataclass
class SimplifyOptions:
    """A Douglas-Peucker simplification request."""
    # The polyline to simplify.
    points: List[Vector2]
    # The maximum deviation to allow.
    tolerance: float

@dataclass
class Sprite2dConfigureOptions:
    """Set a 2D sprite's static configuration (the node configuration plus its texture)."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin.
    origin: Optional[OsbOrigin] = None
    # The sprite texture path.
    texturePath: Optional[str] = None

@dataclass
class Sprite2dCreateOptions:
    """Create a 2D sprite node value."""
    # The sprite texture path.
    texturePath: str
    # The 2D anchor origin.
    origin: Optional[OsbOrigin] = None
    # An optional sprite node name for generator lookups.
    name: Optional[str] = None
    # Whether the sprite composites additively.
    additive: Optional[bool] = None
    # Whether depth-of-field fallbacks are disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # Optional animation frame delay in milliseconds.
    frameDelay: Optional[float] = None
    # Optional animation frame count.
    frames: Optional[int] = None
    # Whether level-of-detail fallbacks are disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # Optional animation loop mode.
    loopType: Optional[OsbLoopType] = None

@dataclass
class Sprite3dConfigureOptions:
    """Set a 3D sprite's static configuration (the node configuration plus its texture)."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin id (`0..8`).
    origin: Optional[int] = None
    # The local pivot.
    pivot: Optional[Vector3] = None
    # The child ordering strategy.
    sorter: Optional[SorterType] = None
    # The sort key used by index sorters.
    sortIndex: Optional[float] = None
    # The texture path.
    texturePath: Optional[str] = None
    # The painter's-algorithm depth.
    zDepth: Optional[float] = None

@dataclass
class Sprite3dCreateOptions:
    """Create a 3D sprite node value."""
    # The sprite texture path.
    texturePath: str
    # The 3D anchor origin id (`0..8`).
    origin: Optional[int] = None
    # An optional sprite node name for generator lookups.
    name: Optional[str] = None
    # Whether the sprite composites additively.
    additive: Optional[bool] = None
    # Whether depth-of-field fallbacks are disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # Optional animation frame delay in milliseconds.
    frameDelay: Optional[float] = None
    # Optional animation frame count.
    frames: Optional[int] = None
    # Whether level-of-detail fallbacks are disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # Optional animation loop mode.
    loopType: Optional[OsbLoopType] = None

@dataclass
class SpriteBoundsOptions:
    """An instance screen-bounds query."""
    # The sample time in milliseconds.
    time: float
    # The sprite's bitmap size in pixels.
    size: Vector2
    # A custom storyboard bounds rectangle (defaults to the widescreen area).
    bounds: Optional[Box2] = None
    # An additional origin offset in texture pixels.
    originOffset: Optional[Vector2] = None

@dataclass
class SpriteClearCommandsOptions:
    """Clear commands of one kind on a sprite, optionally within a time range."""
    # The command kind to clear.
    kind: StoryboardCommandKind
    # Split/trim overlapping commands at the cut boundaries (default `true`).
    cleanCut: Optional[bool] = None
    # The range start in milliseconds (unbounded when omitted).
    fromTime: Optional[float] = None
    # The range end in milliseconds (unbounded when omitted).
    toTime: Optional[float] = None

@dataclass
class SpriteClearOptions:
    """Clear all commands on a sprite, optionally within a time range."""
    # Split/trim overlapping commands at the cut boundaries (default `true`).
    cleanCut: Optional[bool] = None
    # The range start in milliseconds (unbounded when omitted).
    fromTime: Optional[float] = None
    # The range end in milliseconds (unbounded when omitted).
    toTime: Optional[float] = None

@dataclass
class SpriteConfigureOptions:
    """Set a sprite's (or animation's) static configuration: name, export flags and
After Effects-style in/out points. Output clips the commands to the points:
commands crossing a point are split there and the state at the in point is
held, like a texture switch, so motion stays continuous."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them). Either point of a pair may be left
    # open: it then runs to the first or last command. Pairs are resolved into
    # ordered, merged timespans.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether the sprite is excluded from output.
    exclude: Optional[bool] = None
    # The sprite's name.
    name: Optional[str] = None

@dataclass
class SpriteExcludeOptions:
    """Set a sprite's excluded flag."""
    # Whether the sprite is excluded from output.
    exclude: bool

@dataclass
class SpriteGenerateOptions:
    """Generate procedural sprite resources and return the manifest of written files."""
    # The projected sprite context.
    context: ProjectionContext
    # The source sprite path.
    sourcePath: str
    # The output directory.
    outDir: str
    # The sprite anchor in local `0..1` space.
    anchor: List[float]
    # The subdivision strategy.
    projection: SpriteProjection
    # The source bitmap size.
    bitmapSize: Vector2

@dataclass
class SpriteInitialStateOptions:
    """Update a sprite's initial state, name or exclusion flag."""
    # The new initial additive flag.
    additive: Optional[bool] = None
    # The new initial color.
    color: Optional[Color4] = None
    # The new command split threshold.
    commandSplitThreshold: Optional[float] = None
    # The new excluded flag.
    exclude: Optional[bool] = None
    # The new initial horizontal-flip flag.
    flipH: Optional[bool] = None
    # The new initial vertical-flip flag.
    flipV: Optional[bool] = None
    # The new sprite name.
    name: Optional[str] = None
    # The new initial opacity in `0..=1`.
    opacity: Optional[float] = None
    # The new anchor origin.
    origin: Optional[OsbOrigin] = None
    # The new initial position.
    position: Optional[Vector2] = None
    # The new initial rotation in radians.
    rotation: Optional[float] = None
    # The new initial scale.
    scale: Optional[Vector2] = None
    # The new texture path.
    texturePath: Optional[str] = None

@dataclass
class SpriteNameOptions:
    """Set a sprite's name."""
    # The new sprite name.
    name: str

@dataclass
class SpriteSwitchTextureOptions:
    """A request to switch a sprite to another texture at a time with a hard cut."""
    # The switch time in milliseconds.
    time: float
    # The new texture path (relative to the mapset).
    texturePath: str
    # How long the old sprite keeps drawing after `time`, in milliseconds.
    overlap: Optional[float] = None

@dataclass
class SpriteTimeOptions:
    """A sprite handle pair plus a sample time."""
    # The sample time in milliseconds.
    time: float

@dataclass
class SpriteWriteOsbOptions:
    """Write one sprite to its `.osb` text form with writer settings."""
    # Optional writer/export settings.
    exportSettings: Optional[ExportSettings] = None

@dataclass
class SqliteBatchOptions:
    """Several `;`-separated statements without parameters."""
    # The database handle from `Sqlite.open`.
    handle: int
    # The SQL statements.
    sql: str

@dataclass
class SqliteHandleOptions:
    """A request naming an open database."""
    # The database handle from `Sqlite.open`.
    handle: int

@dataclass
class SqliteMigrateOptions:
    """A request to migrate a database's schema."""
    # The database handle from `Sqlite.open`.
    handle: int
    # The migrations, in any order; those above the database's version and
    # up to the target run in version order.
    migrations: List[SqliteMigration]
    # The version to end at (default: the highest migration version).
    targetVersion: Optional[int] = None

@dataclass
class SqliteMountOptions:
    """A request to mount a database as the `IO` file system."""
    # The database handle from `Sqlite.open`.
    handle: int
    # The column names (each defaults to the configured default column).
    columns: Optional[SqliteFileColumns] = None
    # The table that holds the files (default: the configured default table,
    # `osbtk_files` unless changed; created when missing). ASCII letters,
    # digits and `_`, not starting with a digit or `sqlite_`.
    table: Optional[str] = None

@dataclass
class SqliteOpenOptions:
    """A request to open a SQLite database."""
    # Create the file when it is missing (default `true`; ignored when read-only).
    create: Optional[bool] = None
    # The database file path, or `:memory:` for a database that lives only in
    # memory (default: the configured default path, `osbtk.db` unless changed
    # with `Sqlite.setDefaults`).
    path: Optional[str] = None
    # Open the database read-only (default `false`).
    readonly: Optional[bool] = None

@dataclass
class SqliteSetDefaultsOptions:
    """A `Sqlite.setDefaults` request: only the given fields change."""
    # The file table's column names; only the given ones change.
    columns: Optional[SqliteFileColumns] = None
    # The database `Sqlite.open` uses when given no path.
    path: Optional[str] = None
    # The file table `Sqlite.mount` uses.
    table: Optional[str] = None
    # The schema version stamped on databases `Sqlite.open` creates; `0`
    # stamps nothing.
    userVersion: Optional[int] = None

@dataclass
class SqliteStatementOptions:
    """One SQL statement and its parameters."""
    # The database handle from `Sqlite.open`.
    handle: int
    # The SQL statement.
    sql: str
    # The parameters: an array for `?` placeholders, or an object for named
    # ones (`:name`, `@name` or `$name`, with or without the prefix). Values
    # are `null`, booleans (stored as `0`/`1`), numbers, strings, or blobs as
    # `{"$blob": [bytes]}`; other arrays and objects are stored as JSON text.
    params: Optional[Any] = None

@dataclass
class SqliteUserVersionOptions:
    """A request to set a database's schema version."""
    # The database handle from `Sqlite.open`.
    handle: int
    # The schema version (`PRAGMA user_version`).
    version: int

@dataclass
class StartLoopGroupOptions:
    """Start a loop group."""
    # The loop start time in milliseconds.
    startTime: float
    # The number of iterations.
    count: float

@dataclass
class StartTriggerGroupOptions:
    """Start a trigger group."""
    # The trigger name (matches a hit object).
    name: str
    # The trigger start time in milliseconds.
    startTime: float
    # The trigger end time in milliseconds.
    endTime: float
    # The trigger group index.
    group: int

@dataclass
class StoryboardVideoOptions:
    """A storyboard-to-video export request."""
    # The `.osb` storyboard text.
    text: str
    # The directory textures are resolved against.
    resourceDir: str
    # The output path: the video/GIF file, or the output directory for
    # exported frames.
    output: str
    # The output width in pixels.
    width: int
    # The output height in pixels.
    height: int
    # The audio bitrate in kbit/s (unset: the encoder's default).
    audioBitrate: Optional[int] = None
    # The audio codec. Default: `aac`, or `opus` for `.webm` and `.mkv`.
    audioCodec: Optional[AudioCodec] = None
    # An optional audio track to mux.
    audioPath: Optional[str] = None
    # Processing backend preference for frame rendering (`auto`/`cpu`/`gpu`).
    backend: Optional[ProcessingBackend] = None
    # An optional beatmap model: its audio timeline, metadata, background,
    # hit objects and replay timing are used for the export.
    beatmap: Optional[Beatmap] = None
    # The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`.
    # The container follows the output's extension (`.mp4`, `.mov`, `.webm`,
    # `.mkv`, ...).
    codec: Optional[VideoCodec] = None
    # Explicit logical CPU core indices to use.
    cpuCores: Optional[List[int]] = None
    # The constant-rate-factor quality (`0`-`51`; lower is better). In the
    # browser it is the encoder's quantizer.
    crf: Optional[int] = None
    # Embed the beatmap metadata as video metadata (default when a beatmap is
    # given).
    embedMetadata: Optional[bool] = None
    # Embed a thumbnail in the video (default when a beatmap or thumbnail is
    # available).
    embedThumbnail: Optional[bool] = None
    # The end time in seconds (default: the last command's end time, even past the soundtrack).
    end: Optional[float] = None
    # The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
    ffmpegPath: Optional[str] = None
    # The `ffprobe` executable for this call (default: `Media.setTools`, then next to
    # `ffmpeg`, then `PATH`).
    ffprobePath: Optional[str] = None
    # The image format for `Media.exportStoryboardFrames` (default PNG).
    format: Optional[FrameImageFormat] = None
    # The frame rate (default `60`).
    fps: Optional[float] = None
    # Gameplay rendering options and per-element visibility toggles.
    gameplay: Optional[GameplayOptions] = None
    # Opacity of the whole gameplay composite (all hit objects, follow
    # points, overlays and the replay cursor grouped together), from `0`
    # (transparent) to `1` (opaque; default). The composite is flattened
    # before fading, so hit-object pieces never show through each other.
    gameplayOpacity: Optional[float] = None
    # Preferred GPU adapter name substring.
    gpuAdapter: Optional[str] = None
    # Explicit GPU adapter index.
    gpuIndex: Optional[int] = None
    # Use GPU hardware acceleration for frame rendering when available (default `true`).
    hardwareAcceleration: Optional[bool] = None
    # Draw the beatmap's osu! hit objects (default when a beatmap is given).
    hitobjects: Optional[bool] = None
    # Enable gameplay hitsounds mixed into the soundtrack (default: enabled
    # when a beatmap is supplied). Samples come from `mapsetPath` when given,
    # otherwise from the skin.
    hitsounds: Optional[bool] = None
    # The JPEG quality for exported frames (`1`-`100`, default `90`).
    jpegQuality: Optional[int] = None
    # The mapset folder (or `.osz` archive / `.osu` file) used to load
    # beatmap hitsound samples and default audio/background assets.
    mapsetPath: Optional[str] = None
    # Maximum CPU worker threads used while rendering frames.
    maxCpuCores: Optional[int] = None
    # Maximum number of GPU frames in flight.
    maxGpuFrames: Optional[int] = None
    # Maximum GPU VRAM budget in MiB.
    maxGpuVramMb: Optional[int] = None
    # Maximum CPU memory budget in MiB.
    maxMemoryMb: Optional[int] = None
    # Enabled osu!standard mods by acronym or name (for example `["HD",
    # "HR"]`). Defaults to `["CN"]` (Cinema, which auto-plays and hides
    # gameplay for storyboard showcases) when neither `replayPath` nor
    # `replayMode` is given; an empty list enables NoMod (visible gameplay).
    mods: Optional[List[str]] = None
    # The output directory for `Media.exportStoryboardFrames` (overrides
    # `output` when set).
    outputDir: Optional[str] = None
    # The output pixel format (default `yuv420p`).
    pixelFormat: Optional[PixelFormat] = None
    # The encoder speed/size trade-off (ffmpeg `-preset`; native only).
    preset: Optional[VideoPreset] = None
    # How to produce cursor input when no `replayPath` is given (default:
    # generated by the active automation mod; an explicit `replayPath` wins).
    replayMode: Optional[ReplayMode] = None
    # An `.osr` replay file whose cursor is rendered over the gameplay.
    replayPath: Optional[str] = None
    # The storyboard playfield width in pixels (default `854`, the widescreen
    # field centered on `x = 320` with bounds `-107..747`).
    resolutionX: Optional[float] = None
    # The storyboard playfield height in pixels (default `480`).
    resolutionY: Optional[float] = None
    # Export several time ranges at once: one video/GIF file or frame
    # directory per segment. Each segment's missing `start`/`end` falls back
    # to the request's.
    segments: Optional[List[ExportSegment]] = None
    # Use the skin's hitsound samples instead of samples from `mapsetPath`
    # (default `false`).
    skinHitsounds: Optional[bool] = None
    # A skin folder path or `.osk` archive used to draw hit objects and
    # resolve skin hitsounds (default: the bundled Crystler -reloaded- [mapping] skin).
    skinPath: Optional[str] = None
    # The start time in seconds in the beatmap/audio timeline (default: the
    # beatmap's `PreviewTime` when set, otherwise `0` for a beatmap/audio
    # timeline or the storyboard's first command without one; negative
    # storyboard pre-roll is preserved by shifting).
    start: Optional[float] = None
    # How much to darken the storyboard under the gameplay (`0` = none, `1` =
    # fully black); values above `1` are treated as percentages.
    storyboardDim: Optional[float] = None
    # Opacity of the storyboard composite (all storyboard sprites grouped
    # together, above and below the gameplay layer), from `0` (transparent)
    # to `1` (opaque; default). The composite is flattened before fading.
    storyboardOpacity: Optional[float] = None
    # An explicit thumbnail image path (default: the beatmap background, or a
    # frame at `PreviewTime + 5s` when available).
    thumbnailPath: Optional[str] = None
    # The thumbnail frame time in seconds (overrides `PreviewTime + 5s`).
    thumbnailTime: Optional[float] = None
    # `Media.exportStoryboardFrames` only: export just the frame at this time
    # in seconds (same timeline as `start`).
    time: Optional[float] = None
    # `Media.exportStoryboardFrames` only: export just the frames at these
    # times in seconds (same timeline as `start`), one file each.
    times: Optional[List[float]] = None
    # The video bitrate in kbit/s (unset: quality-based, from `crf`).
    videoBitrate: Optional[int] = None

@dataclass
class StrokeOptions:
    """A polyline stroking request."""
    # The centreline points.
    points: List[Vector2]
    # The total stroke width.
    width: float
    # Whether the centreline is closed (default `false`).
    closed: Optional[bool] = None

@dataclass
class SubdivisionOptions:
    """Subdivide a sprite into cells across a grid for rendering or spatial indexing."""
    # The projected sprite context.
    context: ProjectionContext
    # The sprite anchor in local `0..1` space.
    anchor: List[float]
    # The subdivision strategy.
    projection: SpriteProjection
    # The source bitmap size.
    bitmapSize: Vector2

@dataclass
class TextLayoutOptions:
    """A text layout/plane request."""
    # The text.
    text: str
    # The glyph atlas.
    atlas: GlyphAtlas
    # The layout options.
    layoutOptions: Optional[TextOptions] = None

@dataclass
class TextMeasureOptions:
    """A request to measure a text without rendering it."""
    # The text.
    text: str
    # The style.
    style: Optional[TextStyle] = None

@dataclass
class TextRenderOptions:
    """A request to render a whole text into one image."""
    # The text.
    text: str
    # The output image path (its extension selects the format).
    output: str
    # The style.
    style: Optional[TextStyle] = None

@dataclass
class TextRequestOptions:
    """A request carrying a block of text (an effect script, `.osu` or `.osb`)."""
    # The text payload.
    text: str

@dataclass
class TextStyleCreateOptions:
    """A request to create a text style with defaults filled in."""
    # The font size in pixels (the em height).
    size: Optional[float] = None
    # The fill color.
    color: Optional[Color4] = None
    # The font.
    font: Optional[TextFont] = None
    # How lines align inside the block.
    align: Optional[TextAlign] = None
    # Paragraph box height; glyphs outside are clipped when rendered.
    boxHeight: Optional[float] = None
    # Paragraph box width used for wrapping and alignment.
    boxWidth: Optional[float] = None
    # The reading direction.
    direction: Optional[TextDirection] = None
    # Image effects (glow, shadow, outline, gradient, pattern, ...) applied to each rendered image.
    effects: Optional[ImageOptions] = None
    # Paragraph justification; overrides `align` when set.
    justify: Optional[TextJustify] = None
    # Per-character manual kerning runs.
    kerning: Optional[List[TextKernRun]] = None
    # Extra space between characters in pixels (tracking).
    letterSpacing: Optional[float] = None
    # The line height as a multiple of the font's natural line height.
    lineHeight: Optional[float] = None
    # Wrap horizontal lines longer than this many pixels at word boundaries.
    maxWidth: Optional[float] = None
    # Transparent pixels around each rendered image, leaving room for effects.
    padding: Optional[int] = None
    # Per-character style runs.
    runs: Optional[List[TextStyleRun]] = None
    # Extra space added to whitespace characters in pixels.
    wordSpacing: Optional[float] = None

@dataclass
class TextUnitsOptions:
    """A request to render each unit of a text into its own cached image."""
    # The text.
    text: str
    # The output folder for the unit images.
    directory: str
    # How the text is split.
    unit: Optional[TextUnit] = None
    # The style.
    style: Optional[TextStyle] = None
    # Reuse an existing image with the same content hash instead of re-rendering it.
    cache: Optional[bool] = None
    # Delete images in `directory` with `prefix` that this text no longer uses.
    cleanup: Optional[bool] = None
    # The file name prefix of the unit images.
    prefix: Optional[str] = None

@dataclass
class TimeOptions:
    """A time query."""
    # The time in milliseconds.
    time: float

@dataclass
class TimelineAddOptions:
    """Add a keyframe channel clip to a timeline at a start time."""
    # The timeline tree.
    timeline: TimelineTree
    # The channel to add as a clip.
    channel: Channel2d
    # The clip start time.
    start: Optional[float] = None

@dataclass
class TimelineAllClipsOptions:
    """Return every clip in a timeline tree in shared time coordinates."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineChildCountOptions:
    """Return the number of direct child timelines."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineClipCountOptions:
    """Return the total number of clips across a timeline tree."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineContextAddSceneOptions:
    """Wire request for `TimelineContext.addScene` with its payload fields."""
    # The timeline to update.
    timeline: TimelineContext
    # The scene to add.
    scene: Scene

@dataclass
class TimelineContextAssignDifficultyOptions:
    """Wire request for `TimelineContext.assignDifficulty` with its payload fields."""
    # The timeline to update.
    timeline: TimelineContext
    # The `.osu` beatmap to assign as a difficulty.
    beatmap: Beatmap
    # The target mapset name (defaults to the active mapset).
    mapset: Optional[str] = None
    # Whether to select the newly assigned difficulty (default `true`).
    select: Optional[bool] = None

@dataclass
class TimelineContextAssignMapsetOptions:
    """Wire request for `TimelineContext.assignMapset` with its payload fields."""
    # The timeline to update.
    timeline: TimelineContext
    # The mapset to assign (replaces a same-named mapset).
    mapset: Mapset
    # Whether to select the newly assigned mapset (default `true`).
    select: Optional[bool] = None

@dataclass
class TimelineContextCreateOptions:
    """Wire request for `TimelineContext.create` with its payload fields."""
    # The timeline's end time in milliseconds.
    endTime: Optional[float] = None
    # The timeline's selection index.
    index: Optional[int] = None
    # An optional label for the timeline.
    name: Optional[str] = None
    # The timeline's start time in milliseconds.
    startTime: Optional[float] = None

@dataclass
class TimelineContextOptions:
    """A timeline inspection request."""
    # The timeline to inspect.
    timeline: TimelineContext

@dataclass
class TimelineContextSelectDifficultyOptions:
    """Wire request for `TimelineContext.selectDifficulty` with its payload fields."""
    # The timeline to update.
    timeline: TimelineContext
    # The difficulty name (`.osu` `version`) to activate.
    difficulty: str
    # The mapset name (defaults to the active mapset).
    mapset: Optional[str] = None

@dataclass
class TimelineContextSelectMapsetOptions:
    """Wire request for `TimelineContext.selectMapset` with its payload fields."""
    # The timeline to update.
    timeline: TimelineContext
    # The mapset name to activate.
    name: str

@dataclass
class TimelineContextTimeOptions:
    """A timeline context info query at a time."""
    # The timeline to inspect.
    timeline: TimelineContext
    # The time in milliseconds used for the BPM sample (default `0`).
    time: Optional[float] = None

@dataclass
class TimelineDurationOptions:
    """Return a timeline tree's latest clip end time."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineFlushOptions:
    """Flatten a timeline tree and resolve every clip to absolute time."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineGroupOptions:
    """Add a child timeline group and return the updated timeline."""
    # The timeline tree.
    timeline: TimelineTree
    # The child timeline to group.
    child: Optional[TimelineTree] = None

@dataclass
class TimelineMergeOptions:
    """Overlay another timeline's clips and children onto a timeline."""
    # The timeline tree.
    timeline: TimelineTree
    # The other timeline.
    other: TimelineTree

@dataclass
class TimelineRepeatOptions:
    """Tile a timeline several times, optionally ping-ponging alternate copies."""
    # The timeline tree.
    timeline: TimelineTree
    # The repeat count.
    count: Optional[int] = None
    # Whether alternating copies ping-pong.
    pingPong: Optional[bool] = None

@dataclass
class TimelineReverseOptions:
    """Reverse a timeline in time about a start and end time."""
    # The timeline tree.
    timeline: TimelineTree
    # The range end.
    end: Optional[float] = None
    # The range start.
    start: Optional[float] = None

@dataclass
class TimelineScaleOptions:
    """Scale a timeline in time about an anchor by a factor."""
    # The timeline tree.
    timeline: TimelineTree
    # The scaling factor.
    factor: float
    # The scaling anchor time.
    anchor: Optional[float] = None

@dataclass
class TimelineShiftOptions:
    """Shift a timeline and its children by a delta in milliseconds."""
    # The timeline tree.
    timeline: TimelineTree
    # The shift delta.
    delta: float

@dataclass
class TimelineSliceOptions:
    """Extract a sub-timeline over a time range and rebase it to zero."""
    # The timeline tree.
    timeline: TimelineTree
    # The slice start.
    start: float
    # The slice end.
    end: Optional[float] = None

@dataclass
class TimelineStaggerOptions:
    """Offset each clip in a timeline by an index times a step."""
    # The timeline tree.
    timeline: TimelineTree
    # The stagger step.
    step: float

@dataclass
class TimelineTimeRangeOptions:
    """Return a timeline's occupied start and end time, or null when empty."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimingTickOptions:
    """A stateless `Beatmap.timingTicks` request."""
    # The range start time in milliseconds.
    startTime: float
    # The range end time in milliseconds.
    endTime: float
    # The subdivision count per beat (for example `4` for quarter beats).
    snapDivisor: int

@dataclass
class TimingTickSpanOptions:
    """A runtime `Generator.timingTicks` request against the active beatmap."""
    # The range start time in milliseconds.
    startTime: float
    # The range end time in milliseconds.
    endTime: float
    # The subdivision count per beat (for example `4` for quarter beats).
    snapDivisor: int

@dataclass
class Triangle2dConfigureOptions:
    """Set a 2D triangle's static configuration and geometry."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin.
    origin: Optional[OsbOrigin] = None
    # The triangle point channels.
    points: Optional[List[Channel2d]] = None
    # The sprite texture path.
    texturePath: Optional[str] = None

@dataclass
class Triangle2dCreateOptions:
    """Create a 2D triangle node with optional texture, origin and bitmap size."""
    # The triangle texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The triangle anchor origin.
    origin: Optional[OsbOrigin] = None
    # An optional triangle node name for generator lookups.
    name: Optional[str] = None

@dataclass
class Triangle3dConfigureOptions:
    """Set a 3D triangle's static configuration and geometry."""
    # The in/out point pairs the object is active in, replacing the current
    # ones (an empty list clears them): its sprites start and end exactly at
    # each resolved span, one sprite per span, like an After Effects layer.
    # Children inherit them.
    activeSpans: Optional[List[ActiveSpan]] = None
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The command split threshold for `.osb` export.
    commandSplitThreshold: Optional[float] = None
    # Whether depth-of-field processing is disabled.
    dofDisabled: Optional[bool] = None
    # The active depth-of-field level.
    dofLevel: Optional[int] = None
    # Depth-of-field fallback textures.
    dofSprites: Optional[List[DOFSpriteInfo]] = None
    # The effects applied to this object and its descendants.
    effects: Optional[List[Effect]] = None
    # Whether the object is excluded from output.
    exclude: Optional[bool] = None
    # The osu! layer assignment.
    layer: Optional[OsbLayer] = None
    # Whether level-of-detail processing is disabled.
    lodDisabled: Optional[bool] = None
    # The active level-of-detail level.
    lodLevel: Optional[int] = None
    # Level-of-detail fallback textures.
    lodSprites: Optional[List[LODSpriteInfo]] = None
    # A label for debugging.
    name: Optional[str] = None
    # The sprite anchor origin id (`0..8`).
    origin: Optional[int] = None
    # The local pivot.
    pivot: Optional[Vector3] = None
    # The triangle point channels.
    points: Optional[List[List[Keyframe3]]] = None
    # The child ordering strategy.
    sorter: Optional[SorterType] = None
    # The sort key used by index sorters.
    sortIndex: Optional[float] = None
    # The texture path.
    texturePath: Optional[str] = None
    # The painter's-algorithm depth.
    zDepth: Optional[float] = None

@dataclass
class Triangle3dCreateOptions:
    """Create a 3D triangle node with optional texture, origin and bitmap size."""
    # The triangle texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The triangle anchor origin id (`0..8`).
    origin: Optional[int] = None
    # An optional triangle node name for generator lookups.
    name: Optional[str] = None

@dataclass
class Vector2AddOptions:
    """Add two 2D vectors."""
    # The first 2D vector.
    a: Vector2
    # The second 2D vector.
    b: Vector2

@dataclass
class Vector2DistanceOptions:
    """Return the distance between two 2D vectors."""
    # The first 2D vector.
    a: Vector2
    # The second 2D vector.
    b: Vector2

@dataclass
class Vector2DotOptions:
    """Compute the dot product of two 2D vectors."""
    # The first 2D vector.
    a: Vector2
    # The second 2D vector.
    b: Vector2

@dataclass
class Vector2LengthOptions:
    """Return the length of a 2D vector."""
    # The input vector.
    value: Vector2

@dataclass
class Vector2LengthSquaredOptions:
    """Return the squared length of a 2D vector."""
    # The input vector.
    value: Vector2

@dataclass
class Vector2LerpOptions:
    """Linearly interpolate between two 2D vectors."""
    # The vector at `t = 0`.
    a: Vector2
    # The vector at `t = 1`.
    b: Vector2
    # The interpolation factor.
    t: float

@dataclass
class Vector2MaxOptions:
    """Return the component-wise maximum of two 2D vectors."""
    # The first 2D vector.
    a: Vector2
    # The second 2D vector.
    b: Vector2

@dataclass
class Vector2MinOptions:
    """Return the component-wise minimum of two 2D vectors."""
    # The first 2D vector.
    a: Vector2
    # The second 2D vector.
    b: Vector2

@dataclass
class Vector2MultiplyOptions:
    """Multiply two 2D vectors component-wise."""
    # The first 2D vector.
    a: Vector2
    # The second 2D vector.
    b: Vector2

@dataclass
class Vector2NegateOptions:
    """Negate a 2D vector."""
    # The vector to negate.
    value: Vector2

@dataclass
class Vector2NormalizeOptions:
    """Normalize a 2D vector to unit length."""
    # The vector to normalize.
    value: Vector2

@dataclass
class Vector2PerpendicularOptions:
    """Return a 2D vector rotated 90 degrees counter-clockwise."""
    # The input vector.
    value: Vector2

@dataclass
class Vector2ReflectOptions:
    """Reflect a 2D vector about a normal."""
    # The vector to reflect.
    vector: Vector2
    # The reflection normal.
    normal: Vector2

@dataclass
class Vector2ScaleOptions:
    """Scale a 2D vector by a scalar."""
    # The vector to scale.
    value: Vector2
    # The scale factor.
    factor: float

@dataclass
class Vector2SubtractOptions:
    """Subtract two 2D vectors."""
    # The first 2D vector.
    a: Vector2
    # The second 2D vector.
    b: Vector2

@dataclass
class Vector3AddOptions:
    """Add two 3D vectors."""
    # The first 3D vector.
    a: Vector3
    # The second 3D vector.
    b: Vector3

@dataclass
class Vector3CrossOptions:
    """Compute the cross product of two 3D vectors."""
    # The first 3D vector.
    a: Vector3
    # The second 3D vector.
    b: Vector3

@dataclass
class Vector3DotOptions:
    """Compute the dot product of two 3D vectors."""
    # The first 3D vector.
    a: Vector3
    # The second 3D vector.
    b: Vector3

@dataclass
class Vector3LengthOptions:
    """Return the length of a 3D vector."""
    # The input vector.
    value: Vector3

@dataclass
class Vector3LerpOptions:
    """Linearly interpolate between two 3D vectors."""
    # The vector at `t = 0`.
    a: Vector3
    # The vector at `t = 1`.
    b: Vector3
    # The interpolation factor.
    t: float

@dataclass
class Vector3MultiplyOptions:
    """Multiply two 3D vectors component-wise."""
    # The first 3D vector.
    a: Vector3
    # The second 3D vector.
    b: Vector3

@dataclass
class Vector3NegateOptions:
    """Negate a 3D vector."""
    # The vector to negate.
    value: Vector3

@dataclass
class Vector3NormalizeOptions:
    """Normalize a 3D vector to unit length."""
    # The vector to normalize.
    value: Vector3

@dataclass
class Vector3ScaleOptions:
    """Scale a 3D vector by a scalar."""
    # The vector to scale.
    value: Vector3
    # The scale factor.
    factor: float

@dataclass
class Vector3SubtractOptions:
    """Subtract two 3D vectors."""
    # The first 3D vector.
    a: Vector3
    # The second 3D vector.
    b: Vector3

@dataclass
class Vector3XyOptions:
    """Return the XY components of a 3D vector."""
    # The input vector.
    value: Vector3

@dataclass
class Vector4AddOptions:
    """Add two 4D vectors."""
    # The first 4D vector.
    a: Vector4
    # The second 4D vector.
    b: Vector4

@dataclass
class Vector4DotOptions:
    """Compute the dot product of two 4D vectors."""
    # The first 4D vector.
    a: Vector4
    # The second 4D vector.
    b: Vector4

@dataclass
class Vector4LengthOptions:
    """Return the length of a 4D vector."""
    # The input vector.
    value: Vector4

@dataclass
class Vector4NormalizeOptions:
    """Normalize a 4D vector to unit length."""
    # The vector to normalize.
    value: Vector4

@dataclass
class Vector4ScaleOptions:
    """Scale a 4D vector by a scalar."""
    # The vector to scale.
    value: Vector4
    # The scale factor.
    factor: float

@dataclass
class Vector4SubtractOptions:
    """Subtract two 4D vectors."""
    # The first 4D vector.
    a: Vector4
    # The second 4D vector.
    b: Vector4

@dataclass
class WorldAddCameraOptions:
    """Wire request for `World.addCamera` with its payload fields."""
    # The camera to add.
    camera: SceneCameraValue

@dataclass
class WorldAddSceneOptions:
    """Wire request for `World.addScene` with its payload fields."""
    # The scene to add.
    scene: Scene

@dataclass
class WorldAddTimelineOptions:
    """Wire request for `World.addTimeline` with its payload fields."""
    # The timeline to add.
    timeline: TimelineContext

@dataclass
class WorldCreateOptions:
    """Wire request for `World.create` / `Generator.createWorld` with its payload fields."""
    # Top-level nodes hosted by the world; they inherit the world node transform.
    children: Optional[List[Node3d]] = None
    # World-root tint keyframes applied to elements in the world.
    color: Optional[List[Keyframe4]] = None
    # An optional label for the world.
    name: Optional[str] = None
    # World-root opacity keyframes applied to elements in the world.
    opacity: Optional[List[Keyframe1]] = None
    # World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
    orientation: Optional[List[Keyframe4]] = None
    # World-root pivot keyframes applied to elements in the world.
    pivot: Optional[List[Keyframe3]] = None
    # World-root position keyframes applied to elements in the world.
    position: Optional[List[Keyframe3]] = None
    # World-root Euler rotation keyframes in radians applied to elements in the world.
    rotation: Optional[List[Keyframe3]] = None
    # World-root X-axis rotation keyframes applied to elements in the world.
    rotationX: Optional[List[Keyframe1]] = None
    # World-root Y-axis rotation keyframes applied to elements in the world.
    rotationY: Optional[List[Keyframe1]] = None
    # World-root Z-axis rotation keyframes applied to elements in the world.
    rotationZ: Optional[List[Keyframe1]] = None
    # World-root scale keyframes applied to elements in the world.
    scale: Optional[List[Keyframe3]] = None
    # The world space configuration.
    space: Optional[WorldSpace] = None
    # The world node's per-field transform timeline applied to elements in the world.
    timeline: Optional[TransformTimeline3d] = None
    # World-root depth-offset keyframes applied to elements in the world.
    zDepth: Optional[List[Keyframe1]] = None

@dataclass
class WorldGenerateOptions:
    """Wire request for `World.generate` with its payload fields."""
    # The bake options.
    options: Optional[BakeOptions] = None

@dataclass
class WorldTimeOptions:
    """A world active-selection query at a time."""
    # The query time in milliseconds (any time when omitted).
    time: Optional[float] = None

@dataclass
class GeneratorOptions(GeneratorContextOptions):
    """Global options for a Generator runtime."""
    # The client configuration used to execute generated API requests.
    configuration: Optional[ApiClient] = None

@dataclass
class StoryboardOptions(GeneratorContextOptions):
    """Global options for a scoped storyboard runtime."""
    # Whether to close the runtime after the callback completes (default `True`).
    dispose: bool = True


_FIELD_NAMES: Dict[str, str] = {
    "from_": "from",
}

def _option_value(value: Any) -> Any:
    """Nested option dataclasses become dicts; models and other values pass through uncopied."""
    if is_dataclass(value) and not isinstance(value, type):
        return {field.name: _option_value(getattr(value, field.name)) for field in fields(value)}
    if isinstance(value, list):
        return [_option_value(item) for item in value] if any(is_dataclass(item) for item in value[:1]) else value
    return value


def to_kwargs(options: object) -> Dict[str, Any]:
    """Convert an osb_client options dataclass to request model keyword arguments."""
    # Shallow on purpose: `dataclasses.asdict` deep-copies every value, which
    # copies a whole storyboard model before it is sent.
    data = {_FIELD_NAMES.get(key, key): _option_value(value) for key, value in ((field.name, getattr(options, field.name)) for field in fields(options)) if value is not None}
    if "easing" in data:
        data["easing"] = normalize_command_easing(data["easing"])
    return data


def normalize_command_kind(kind: Any) -> CommandRequestKind:
    """Coerce a command kind string or enum into CommandRequestKind."""
    if isinstance(kind, CommandRequestKind):
        return kind
    return CommandRequestKind(kind)

def normalize_command_value(value: Any) -> Optional[CommandValue]:
    """Coerce a scalar, vector, color, wire mapping or CommandValue into CommandValue."""
    if value is None or isinstance(value, CommandValue):
        return value
    if isinstance(value, CommandValueScalar):
        return CommandValue(value)
    if isinstance(value, CommandValueVector2):
        return CommandValue(value)
    if isinstance(value, CommandValueColor):
        return CommandValue(value)
    if isinstance(value, CommandValueParameter):
        return CommandValue(value)
    if isinstance(value, CommandValueNone):
        return CommandValue(value)
    if isinstance(value, (bool,)):
        return CommandValue(CommandValueScalar(kind="scalar", value=float(value)))
    if isinstance(value, (int, float)):
        return CommandValue(CommandValueScalar(kind="scalar", value=float(value)))
    if isinstance(value, Vector2):
        return CommandValue(CommandValueVector2(kind="vector2", value=value))
    if isinstance(value, Color4):
        return CommandValue(CommandValueColor(kind="color", value=value))
    if isinstance(value, dict):
        if "kind" in value:
            return CommandValue.from_dict(value)
        if "x" in value and "y" in value:
            return CommandValue(CommandValueVector2(kind="vector2", value=Vector2(**value)))
        if all(channel in value for channel in ("r", "g", "b", "a")):
            return CommandValue(CommandValueColor(kind="color", value=Color4(**value)))
    if isinstance(value, (list, tuple)) and len(value) == 2:
        return CommandValue(
            CommandValueVector2(kind="vector2", value=Vector2(x=value[0], y=value[1]))
        )
    raise TypeError(f"Unsupported command value: {value!r}")

def normalize_command_easing(easing: Any) -> Any:
    """Normalize a named easing, easing wrapper, cubic-bezier model, or control-point array."""
    if easing is None:
        return OsbEasing.NONE
    if isinstance(easing, OsbEasing):
        return easing
    if isinstance(easing, str):
        return OsbEasing(easing)
    if isinstance(easing, Easing):
        return easing
    if isinstance(easing, CubicBezierEasing):
        return easing
    if isinstance(easing, dict):
        if "value" in easing:
            return Easing(
                OsbEasing(easing["value"]),
                easing.get("intensity", 1),
            )
        return CubicBezierEasing.from_dict(easing)
    if isinstance(easing, (list, tuple)):
        if len(easing) != 4:
            raise ValueError("Cubic-bezier easing needs four control points [x1, y1, x2, y2]")
        return CubicBezierEasing(x1=easing[0], y1=easing[1], x2=easing[2], y2=easing[3])
    return easing
