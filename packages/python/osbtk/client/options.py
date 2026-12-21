from __future__ import annotations

from dataclasses import asdict, dataclass
from typing import Any, Dict, List, Optional, Union
from osbtk.api_client import ApiClient

from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.interop.adapter_descriptor import AdapterDescriptor
from osbtk.models.interop.ae_brew_script_options import AeBrewScriptOptions
from osbtk.models.interop.ae_document import AeDocument
from osbtk.models.interop.ae_document_format import AeDocumentFormat
from osbtk.models.interop.ae_live_enrichment import AeLiveEnrichment
from osbtk.models.interop.ae_live_snapshot import AeLiveSnapshot
from osbtk.models.interop.ae_parse_options import AeParseOptions
from osbtk.models.interop.ae_project import AeProject
from osbtk.models.interop.ae_projection_mode import AeProjectionMode
from osbtk.models.interop.ae_storyboard_options import AeStoryboardOptions
from osbtk.models.project.archive_entry import ArchiveEntry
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
    # The storyboard to import (e.g. from `Parsing.parseStoryboard`).
    storyboard: Storyboard
    # The plan options.
    options: Optional[ImportPlanOptions] = None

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
    project: AeProject
    # The baking options.
    options: Optional[AeStoryboardOptions] = None
    # Generate options applied to the layers' keyframes before baking: per-kind
    # sampling, kind filters, easing intensities, offsets and loops.
    generate: Optional[GenerateOptions] = None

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
    # The storyboard model.
    storyboard: Storyboard
    # Converts selected easings into sampled linear commands (disabled by default).
    easingBake: Optional[EasingBake] = None
    # The per-kind sampling (the generate defaults when absent).
    sampling: Optional[CommandSampling] = None
    # The sample step in milliseconds when the sampling sets none (default `16`).
    timeStep: Optional[float] = None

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
    # An optional beatmap model: its audio timeline, metadata, background,
    # hit objects and replay timing are used for the export.
    beatmap: Optional[Beatmap] = None
    # The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`.
    # The container follows the output's extension (`.mp4`, `.mov`, `.webm`,
    # `.mkv`, ...). In the browser the codec maps to its WebCodecs family (H.264,
    # HEVC, VP8, VP9, AV1 or ProRes).
    codec: Optional[VideoCodec] = None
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
    # The storyboard playfield width (default `640`).
    resolutionX: Optional[float] = None
    # The storyboard playfield height (default `480`).
    resolutionY: Optional[float] = None
    # Use the skin's hitsound samples instead of samples from `mapsetPath`
    # (default `false`).
    skinHitsounds: Optional[bool] = None
    # A skin folder path or `.osk` archive used to draw hit objects and
    # resolve skin hitsounds (default: the bundled Crystler -reloaded- [mapping] skin).
    skinPath: Optional[str] = None
    # The start time in seconds (default: the beatmap audio timeline's start,
    # usually `0`; an explicit negative pre-roll starts at the storyboard's
    # first command).
    start: Optional[float] = None
    # How much to darken the storyboard under the gameplay (`0` = none, `1` =
    # fully black); values above `1` are treated as percentages.
    storyboardDim: Optional[float] = None
    # An explicit thumbnail image path (default: the beatmap background, or a
    # frame at `PreviewTime + 5s` when available).
    thumbnailPath: Optional[str] = None
    # The thumbnail frame time in seconds (overrides `PreviewTime + 5s`).
    thumbnailTime: Optional[float] = None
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

def to_kwargs(options: object) -> Dict[str, Any]:
    """Convert an osb_client options dataclass to request model keyword arguments."""
    data = {_FIELD_NAMES.get(key, key): value for key, value in asdict(options).items() if value is not None}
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
