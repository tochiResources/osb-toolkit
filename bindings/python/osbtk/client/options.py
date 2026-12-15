from __future__ import annotations

from dataclasses import asdict, dataclass
from typing import Any, Dict, List, Optional, Union

from ..models.beatmap import Beatmap
from ..models.boolean_operation import BooleanOperation
from ..models.box2 import Box2
from ..models.camera2d_input import Camera2dInput
from ..models.camera3d_input import Camera3dInput
from ..models.camera3d_kind import Camera3dKind
from ..models.camera3d_state import Camera3dState
from ..models.channel2d import Channel2d
from ..models.color4 import Color4
from ..models.color_stop_input import ColorStopInput
from ..models.command_value import CommandValue
from ..models.control_point import ControlPoint
from ..models.cubic_bezier_easing import CubicBezierEasing
from ..models.curve_spec import CurveSpec
from ..models.easing import Easing
from ..models.easing_segment_input import EasingSegmentInput
from ..models.export_settings_input import ExportSettingsInput
from ..models.glyph_atlas_input import GlyphAtlasInput
from ..models.image_options import ImageOptions
from ..models.layer_handle import LayerHandle
from ..models.loop_sample_input import LoopSampleInput
from ..models.matrix4 import Matrix4
from ..models.node2d_input import Node2dInput
from ..models.node3d_input import Node3dInput
from ..models.obj_parse_options_input import ObjParseOptionsInput
from ..models.object3d_state import Object3dState
from ..models.optimize_options_input import OptimizeOptionsInput
from ..models.osb_layer import OsbLayer
from ..models.osb_loop_type import OsbLoopType
from ..models.osb_origin import OsbOrigin
from ..models.parameter_type import ParameterType
from ..models.projection_context_input import ProjectionContextInput
from ..models.rgba_color import RgbaColor
from ..models.scene2d_input import Scene2dInput
from ..models.scene3d_input import Scene3dInput
from ..models.scene_input import SceneInput
from ..models.scene_kind import SceneKind
from ..models.shape import Shape
from ..models.sprite_orientation_input import SpriteOrientationInput
from ..models.sprite_projection_input import SpriteProjectionInput
from ..models.storyboard import Storyboard
from ..models.storyboard_command import StoryboardCommand
from ..models.storyboard_command_kind import StoryboardCommandKind
from ..models.text_options_input import TextOptionsInput
from ..models.timeline_tree import TimelineTree
from ..models.vector2 import Vector2
from ..models.vector3 import Vector3

@dataclass
class ApplyEasingOptions:
    """An easing evaluation request."""
    # The easing function.
    easing: Easing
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
class AtlasOptions:
    """A sprite-atlas packing request."""
    # The maximum atlas width in pixels.
    maxWidth: int
    # The atlas output path.
    output: str
    # The frame image paths.
    paths: List[str]
    # The padding between frames in pixels (default `0`).
    padding: Optional[int] = None

@dataclass
class BeatmapNameOptions:
    """A request naming a beatmap difficulty."""
    # The beatmap difficulty name (`version`).
    name: str

@dataclass
class BeatmapTimeOptions:
    """A `Beatmap.*` value query."""
    # The beatmap value.
    beatmap: Beatmap
    # The query time in milliseconds.
    time: float

@dataclass
class BeatmapValueOptions:
    """A value request carrying a beatmap."""
    # The beatmap model.
    beatmap: Beatmap

@dataclass
class BooleanOptions:
    """A polygon boolean request."""
    # The clip polygon.
    clip: List[Vector2]
    # The operation to apply.
    operation: BooleanOperation
    # The subject polygon.
    subject: List[Vector2]

@dataclass
class Camera2dStateOptions:
    """A request to sample a 2D camera."""
    # The camera to sample.
    camera: Camera2dInput
    # The sample time in milliseconds.
    time: float

@dataclass
class Camera3dCreateOptions:
    """A `Camera3d.create` request."""
    # The `kind` value.
    kind: Optional[Camera3dKind] = None

@dataclass
class Camera3dLinearizeZOptions:
    """A `Camera3d.linearizeZ` request."""
    # The sampled camera state.
    camera: Camera3dState
    # The normalized device depth.
    z: float

@dataclass
class Camera3dOpacityAtOptions:
    """A `Camera3d.opacityAt` request."""
    # The sampled camera state.
    camera: Camera3dState
    # The projected `w` distance.
    distance: float

@dataclass
class Camera3dStateOptions:
    """A request to sample a 3D camera."""
    # The camera to sample.
    camera: Camera3dInput
    # The sample time in milliseconds.
    time: float

@dataclass
class Camera3dToScreenSpaceOptions:
    """A `Camera3d.toScreenSpace` request."""
    # The sampled camera state.
    camera: Camera3dState
    # The world-space point to project.
    point: Vector3
    # The world-view-projection transform.
    transform: Matrix4

@dataclass
class ColorAdjustHueOptions:
    """A `Color.adjustHue` request."""
    # The input color.
    color: Color4
    # The hue rotation in degrees.
    degrees: float

@dataclass
class ColorApplyChannelOptions:
    """A `Color.applyChannel` request."""
    # The color keyframe channel.
    channel: Channel2d
    # The named color operation.
    op: str
    # The target alpha.
    alpha: Optional[float] = None
    # The operation amount.
    amount: Optional[float] = None
    # The component index.
    component: Optional[int] = None
    # The hue rotation in degrees.
    degrees: Optional[float] = None
    # The `other` value.
    other: Optional[Color4] = None
    # The color space.
    space: Optional[str] = None
    # The component value.
    value: Optional[float] = None
    # The mixing weight.
    weight: Optional[float] = None

@dataclass
class ColorApplyOptions:
    """A `Color.apply` request."""
    # The input color.
    color: Color4
    # The named color operation.
    op: str
    # The target alpha.
    alpha: Optional[float] = None
    # The operation amount.
    amount: Optional[float] = None
    # The component index.
    component: Optional[int] = None
    # The hue rotation in degrees.
    degrees: Optional[float] = None
    # The `other` value.
    other: Optional[Color4] = None
    # The color space.
    space: Optional[str] = None
    # The component value.
    value: Optional[float] = None
    # The mixing weight.
    weight: Optional[float] = None

@dataclass
class ColorComplementOptions:
    """A `Color.complement` request."""
    # The input color.
    color: Color4

@dataclass
class ColorDarkenOptions:
    """A `Color.darken` request."""
    # The operation amount.
    amount: float
    # The input color.
    color: Color4

@dataclass
class ColorDesaturateOptions:
    """A `Color.desaturate` request."""
    # The operation amount.
    amount: float
    # The input color.
    color: Color4

@dataclass
class ColorFadeInOptions:
    """A `Color.fadeIn` request."""
    # The operation amount.
    amount: float
    # The input color.
    color: Color4

@dataclass
class ColorFadeOutOptions:
    """A `Color.fadeOut` request."""
    # The operation amount.
    amount: float
    # The input color.
    color: Color4

@dataclass
class ColorFadeOptions:
    """A `Color.fade` request."""
    # The target alpha.
    alpha: float
    # The input color.
    color: Color4

@dataclass
class ColorFromSpaceOptions:
    """A `Color.fromSpace` request."""
    # The color components in the source space.
    value: List[float]
    # The color space (default `rgb`).
    space: Optional[str] = None

@dataclass
class ColorGradientChannelOptions:
    """A `Color.gradientChannel` request."""
    # The gradient stops.
    stops: List[ColorStopInput]
    # The sample count (default `16`).
    count: Optional[int] = None
    # The range end.
    end: Optional[float] = None
    # Whether the gradient repeats.
    repeat: Optional[bool] = None
    # The color space (default `rgb`).
    space: Optional[str] = None
    # The range start.
    start: Optional[float] = None

@dataclass
class ColorGradientOptions:
    """A `Color.gradient` request."""
    # The gradient stops.
    stops: List[ColorStopInput]
    # The sample time.
    t: float
    # Whether the gradient repeats.
    repeat: Optional[bool] = None
    # The color space (default `rgb`).
    space: Optional[str] = None

@dataclass
class ColorGrayscaleOptions:
    """A `Color.grayscale` request."""
    # The input color.
    color: Color4

@dataclass
class ColorInvertOptions:
    """A `Color.invert` request."""
    # The input color.
    color: Color4

@dataclass
class ColorLightenOptions:
    """A `Color.lighten` request."""
    # The operation amount.
    amount: float
    # The input color.
    color: Color4

@dataclass
class ColorMixOptions:
    """A `Color.mix` request."""
    # The input color.
    color: Color4
    # The second color.
    other: Color4
    # The color space (default `rgb`).
    space: Optional[str] = None
    # The mixing weight (default `0.5`).
    weight: Optional[float] = None

@dataclass
class ColorOffsetChannelOptions:
    """A `Color.offsetChannel` request."""
    # The color keyframe channel.
    channel: Channel2d
    # The per-component delta.
    delta: List[float]
    # The color space (default `rgb`).
    space: Optional[str] = None

@dataclass
class ColorOffsetOptions:
    """A `Color.offset` request."""
    # The input color.
    color: Color4
    # The per-component delta.
    delta: List[float]
    # The color space (default `rgb`).
    space: Optional[str] = None

@dataclass
class ColorOpacifyOptions:
    """A `Color.opacify` request."""
    # The operation amount.
    amount: float
    # The input color.
    color: Color4

@dataclass
class ColorRandomizeChannelOptions:
    """A `Color.randomizeChannel` request."""
    # The color keyframe channel.
    channel: Channel2d
    # The maximum component offset.
    max: Optional[List[float]] = None
    # The minimum component offset.
    min: Optional[List[float]] = None
    # The deterministic randomization seed.
    seed: Optional[int] = None
    # The color space (default `rgb`).
    space: Optional[str] = None

@dataclass
class ColorRandomizeOptions:
    """A `Color.randomize` request."""
    # The input color.
    color: Color4
    # The maximum component offset.
    max: Optional[List[float]] = None
    # The minimum component offset.
    min: Optional[List[float]] = None
    # The deterministic randomization seed.
    seed: Optional[int] = None
    # The color space (default `rgb`).
    space: Optional[str] = None

@dataclass
class ColorRotateHueOptions:
    """A `Color.rotateHue` request."""
    # The input color.
    color: Color4
    # The hue rotation in degrees.
    degrees: float

@dataclass
class ColorSaturateOptions:
    """A `Color.saturate` request."""
    # The operation amount.
    amount: float
    # The input color.
    color: Color4

@dataclass
class ColorScaleChannelOptions:
    """A `Color.scaleChannel` request."""
    # The color keyframe channel.
    channel: Channel2d
    # The per-component factor.
    factor: List[float]
    # The color space (default `rgb`).
    space: Optional[str] = None

@dataclass
class ColorScaleOptions:
    """A `Color.scale` request."""
    # The input color.
    color: Color4
    # The per-component factor.
    factor: List[float]
    # The color space (default `rgb`).
    space: Optional[str] = None

@dataclass
class ColorSetComponentOptions:
    """A `Color.setComponent` request."""
    # The input color.
    color: Color4
    # The component index.
    component: int
    # The new component value.
    value: float
    # The color space (default `rgb`).
    space: Optional[str] = None

@dataclass
class ColorShadeOptions:
    """A `Color.shade` request."""
    # The input color.
    color: Color4
    # The color space (default `rgb`).
    space: Optional[str] = None
    # The shade weight (default `0.5`).
    weight: Optional[float] = None

@dataclass
class ColorTintOptions:
    """A `Color.tint` request."""
    # The input color.
    color: Color4
    # The color space (default `rgb`).
    space: Optional[str] = None
    # The tint weight (default `0.5`).
    weight: Optional[float] = None

@dataclass
class ColorToSpaceOptions:
    """A `Color.toSpace` request."""
    # The input color.
    color: Color4
    # The color space (default `rgb`).
    space: Optional[str] = None

@dataclass
class ColorTransparentizeOptions:
    """A `Color.transparentize` request."""
    # The operation amount.
    amount: float
    # The input color.
    color: Color4

@dataclass
class ColorWithAlphaOptions:
    """A `Color.withAlpha` request."""
    # The target alpha.
    alpha: float
    # The input color.
    color: Color4

@dataclass
class CommandAlignCommandsOptions:
    """A `Command.alignCommands` request."""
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
    """A `Command.applyBezier` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The command kind.
    kind: StoryboardCommandKind
    # The cubic-bezier x1 control point.
    x1: float
    # The cubic-bezier x2 control point.
    x2: float
    # The cubic-bezier y1 control point.
    y1: float
    # The cubic-bezier y2 control point.
    y2: float
    # The sample count.
    samples: Optional[int] = None

@dataclass
class CommandApplyEasingOptions:
    """A `Command.applyEasing` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The easing function.
    easing: Easing
    # The command kind.
    kind: StoryboardCommandKind
    # The sample count.
    samples: Optional[int] = None

@dataclass
class CommandDuplicateCommandsOptions:
    """A `Command.duplicateCommands` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The duplication count.
    count: Optional[int] = None
    # The duplication time offset.
    offset: Optional[float] = None

@dataclass
class CommandFilterCommandsOptions:
    """A `Command.filterCommands` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The range end.
    end: Optional[float] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The range start.
    start: Optional[float] = None

@dataclass
class CommandFlattenCommandsOptions:
    """A `Command.flattenCommands` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The flatten mode.
    mode: Optional[str] = None
    # The constant value when `mode` is `value`.
    value: Optional[float] = None

@dataclass
class CommandMapCommandsOptions:
    """A `Command.mapCommands` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The value offset.
    valueOffset: Optional[float] = None
    # The value scale.
    valueScale: Optional[float] = None

@dataclass
class CommandMergeCommandsOptions:
    """A `Command.mergeCommands` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The merge tolerance.
    tolerance: Optional[float] = None

@dataclass
class CommandQuantizeCommandsOptions:
    """A `Command.quantizeCommands` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The time quantization step.
    timeStep: Optional[float] = None
    # The value quantization step.
    valueStep: Optional[float] = None

@dataclass
class CommandRandomizeCommandsOptions:
    """A `Command.randomizeCommands` request."""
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
    """A `Command.removeCommands` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The range end.
    end: Optional[float] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The range start.
    start: Optional[float] = None

@dataclass
class CommandOptions:
    """A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4`
depending on `kind`."""
    # The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
    # `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
    # `flipV`, `additive`).
    kind: str
    # The command start time in milliseconds.
    startTime: float
    # The command end time in milliseconds.
    endTime: float
    # The easing function.
    easing: Union[Easing, CubicBezierEasing, List[float]]
    # The start value (scalar, point or color).
    start: Optional[Any] = None
    # The end value (scalar, point or color).
    end: Optional[Any] = None
    # The `parameter` value.
    parameter: Optional[ParameterType] = None
    # The `cubicBezier` value.
    cubicBezier: Optional[Union[CubicBezierEasing, List[float]]] = None
    # The `endValue` value.
    endValue: Optional[CommandValue] = None
    # The `startValue` value.
    startValue: Optional[CommandValue] = None

@dataclass
class CommandReverseCommandsOptions:
    """A `Command.reverseCommands` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The range end.
    end: float
    # The range start.
    start: float

@dataclass
class CommandScaleCommandsOptions:
    """A `Command.scaleCommands` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The scaling factor.
    factor: float
    # The scaling anchor time.
    anchor: Optional[float] = None

@dataclass
class CommandSelectCommandsOptions:
    """A `Command.selectCommands` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The range end.
    end: Optional[float] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The range start.
    start: Optional[float] = None

@dataclass
class CommandSetEasingOptions:
    """A `Command.setEasing` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The easing function.
    easing: Easing

@dataclass
class CommandShiftCommandsOptions:
    """A `Command.shiftCommands` request."""
    # The input commands.
    commands: List[StoryboardCommand]
    # The shift delta.
    delta: float

@dataclass
class CommandSplitCommandsOptions:
    """A `Command.splitCommands` request."""
    # The split time.
    at: float
    # The input commands.
    commands: List[StoryboardCommand]

@dataclass
class ControlPointValueOptions:
    """A `ControlPoint.*` value query."""
    # The control point value.
    controlPoint: ControlPoint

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
    # The target layer name (omitted when `layerHandle` is set).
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
    # The target layer name (omitted when `layerHandle` is set).
    layer: Optional[str] = None

@dataclass
class CreateSpriteOptions:
    """Create a sprite."""
    # The texture path (relative to the mapset).
    path: str
    # The sprite anchor origin.
    origin: OsbOrigin
    # The `position` value.
    position: Optional[Vector2] = None
    # The target layer name (omitted when `layerHandle` is set).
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
    # The number of points to sample.
    count: int
    # The curve.
    curve: CurveSpec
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
    """A `Beatmap.difficultyRange` request."""
    # The difficulty setting value in `0..=10`.
    difficulty: float
    # The output value at difficulty `10`.
    max: float
    # The output value at difficulty `5`.
    mid: float
    # The output value at difficulty `0`.
    min: float

@dataclass
class EasingAmplifyBezierOptions:
    """A `Easing.amplifyBezier` request."""
    # The normalized time.
    t: float
    # The cubic-bezier x1 control point.
    x1: float
    # The cubic-bezier x2 control point.
    x2: float
    # The cubic-bezier y1 control point.
    y1: float
    # The cubic-bezier y2 control point.
    y2: float
    # The amplification amount (default `2`).
    amount: Optional[float] = None

@dataclass
class EasingAmplifyEasingOptions:
    """A `Easing.amplifyEasing` request."""
    # The amplification amount.
    amount: float
    # The easing function.
    easing: Easing
    # The normalized time.
    t: float

@dataclass
class EasingBezierValueOptions:
    """A `Easing.bezierValue` request."""
    # The normalized time.
    t: float
    # The cubic-bezier x1 control point.
    x1: float
    # The cubic-bezier x2 control point.
    x2: float
    # The cubic-bezier y1 control point.
    y1: float
    # The cubic-bezier y2 control point.
    y2: float

@dataclass
class EasingBlendEasingOptions:
    """A `Easing.blendEasing` request."""
    # The first easing.
    a: Easing
    # The second easing.
    b: Easing
    # The normalized time.
    t: float
    # The blend amount (default `0.5`).
    amount: Optional[float] = None

@dataclass
class EasingComposeEasingOptions:
    """A `Easing.composeEasing` request."""
    # The inner easing.
    inner: Easing
    # The outer easing.
    outer: Easing
    # The normalized time.
    t: float

@dataclass
class EasingMirrorEasingOptions:
    """A `Easing.mirrorEasing` request."""
    # The easing function.
    easing: Easing
    # The normalized time.
    t: float

@dataclass
class EasingPingPongEasingOptions:
    """A `Easing.pingPongEasing` request."""
    # The easing function.
    easing: Easing
    # The normalized time.
    t: float

@dataclass
class EasingRemapEasingOptions:
    """A `Easing.remapEasing` request."""
    # The piecewise remap segments.
    segments: List[EasingSegmentInput]
    # The normalized time.
    t: float

@dataclass
class EasingRepeatEasingOptions:
    """A `Easing.repeatEasing` request."""
    # The easing function.
    easing: Easing
    # The normalized time.
    t: float
    # The repeat count (default `2`).
    count: Optional[int] = None

@dataclass
class EasingReverseEasingOptions:
    """A `Easing.reverseEasing` request."""
    # The easing function.
    easing: Easing
    # The normalized time.
    t: float

@dataclass
class EasingSampleBezierOptions:
    """A `Easing.sampleBezier` request."""
    # The cubic-bezier x1 control point.
    x1: float
    # The cubic-bezier x2 control point.
    x2: float
    # The cubic-bezier y1 control point.
    y1: float
    # The cubic-bezier y2 control point.
    y2: float
    # The sample count (default `8`).
    count: Optional[int] = None

@dataclass
class EasingSampleEasingOptions:
    """A `Easing.sampleEasing` request."""
    # The easing function.
    easing: Easing
    # The sample count (default `8`).
    count: Optional[int] = None

@dataclass
class EasingStaggerEasingOptions:
    """A `Easing.staggerEasing` request."""
    # The stagger index.
    index: int
    # The stagger step.
    step: float

@dataclass
class EasingStretchEasingOptions:
    """A `Easing.stretchEasing` request."""
    # The easing function.
    easing: Easing
    # The remap range start.
    from_: float
    # The normalized time.
    t: float
    # The remap range end.
    to: float

@dataclass
class EasingValueOptions:
    """A named-or-custom easing evaluation request."""
    # The normalized time in `0.0..=1.0`.
    t: float
    # The `easing` value.
    easing: Optional[Easing] = None
    # The `cubicBezier` value.
    cubicBezier: Optional[CubicBezierEasing] = None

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
    codec: Optional[str] = None
    # The constant-rate-factor quality (`0`-`51`; lower is better).
    crf: Optional[int] = None
    # The output pixel format (default `yuv420p`).
    pixelFormat: Optional[str] = None

@dataclass
class ExportOsbOptions:
    """A direct `.osb` export request from raw text."""
    # The `.osb` storyboard text to re-export.
    text: str
    # The `exportSettings` value.
    exportSettings: Optional[ExportSettingsInput] = None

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
    # The `exportSettings` value.
    exportSettings: Optional[ExportSettingsInput] = None

@dataclass
class ExtractAudioOptions:
    """An audio-extraction request (media -> audio file)."""
    # The input media path.
    input: str
    # The output audio path (its extension selects the format).
    output: str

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
    # The sampling rate (frames per second); defaults to the source rate.
    fps: Optional[float] = None
    # Scale frames to this height.
    height: Optional[int] = None
    # The output pixel format (default `png` for frames).
    pixelFormat: Optional[str] = None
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
    # The `easing` value.
    easing: Optional[Easing] = None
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
class GeneratorCameraCreateOptions:
    """A `Generator.createCamera` request."""
    # The scene dimension.
    dimension: SceneKind
    # The `kind` value.
    kind: Optional[Camera3dKind] = None

@dataclass
class GeneratorContextOptions:
    """Configure generator context paths and metadata."""
    # The script base identifier.
    baseName: Optional[str] = None
    # The mapset root directory.
    mapsetPath: Optional[str] = None
    # Whether the effect is marked multithreaded.
    multithreaded: Optional[bool] = None
    # The script name.
    name: Optional[str] = None
    # The project root directory.
    projectPath: Optional[str] = None
    # Optionally reseed the deterministic RNG.
    randomSeed: Optional[int] = None
    # The storyboard folder name.
    storyboardFolder: Optional[str] = None

@dataclass
class GeneratorGroupOptions:
    """A `Generator.createGroup` request."""
    # The parent layer or group handle.
    parent: LayerHandle

@dataclass
class GeneratorNodeCreateOptions:
    """A `Generator.createNode` request."""
    # The scene dimension.
    dimension: SceneKind
    # The `layer` value.
    layer: Optional[OsbLayer] = None
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class GeneratorSpriteCreateOptions:
    """A `Generator.createSprite` request."""
    # The scene dimension.
    dimension: SceneKind
    # The sprite texture path.
    texturePath: str
    # Whether the sprite composites additively.
    additive: Optional[bool] = None
    # The `origin` value.
    origin: Optional[OsbOrigin] = None
    # The 3D anchor origin id (used for `scene3d`).
    origin3d: Optional[int] = None

@dataclass
class GetFftOptions:
    """An FFT request against the runtime's loaded audio."""
    # Sample time in milliseconds.
    time: float
    # Number of frequency bins.
    magnitudes: int
    # A normalization cut-off fraction in `0..=1`.
    cutoff: Optional[float] = None
    # The `easing` value.
    easing: Optional[Easing] = None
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
    # The group bitmap size in pixels.
    size: Vector2
    # The sample time in milliseconds.
    time: float
    # The `bounds` value.
    bounds: Optional[Box2] = None
    # The `originOffset` value.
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
    # The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
    # `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
    # `flipV`, `additive`).
    kind: str
    # The command start time in milliseconds.
    startTime: float
    # The command end time in milliseconds.
    endTime: float
    # The easing function.
    easing: Union[Easing, CubicBezierEasing, List[float]]
    # The start value (scalar, point or color).
    start: Optional[Any] = None
    # The end value (scalar, point or color).
    end: Optional[Any] = None
    # The `parameter` value.
    parameter: Optional[ParameterType] = None
    # The `cubicBezier` value.
    cubicBezier: Optional[Union[CubicBezierEasing, List[float]]] = None
    # The `endValue` value.
    endValue: Optional[CommandValue] = None
    # The `startValue` value.
    startValue: Optional[CommandValue] = None

@dataclass
class GroupInitialStateOptions:
    """Update a group's initial transform state."""
    # The new initial additive flag.
    additive: Optional[bool] = None
    # The `anchor` value.
    anchor: Optional[Vector2] = None
    # The `color` value.
    color: Optional[Color4] = None
    # The new initial horizontal-flip flag.
    flipH: Optional[bool] = None
    # The new initial vertical-flip flag.
    flipV: Optional[bool] = None
    # The new initial opacity in `0..=1`.
    opacity: Optional[float] = None
    # The `position` value.
    position: Optional[Vector2] = None
    # The new initial rotation in radians.
    rotation: Optional[float] = None
    # The `scale` value.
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
class ImageProcessOptions:
    """An image processing request: read `path`, apply `options`, write `output`."""
    # The processing options.
    options: ImageOptions
    # The output file path (its extension selects the format).
    output: str
    # The input file path.
    path: str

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
class KeyframeAlignKeyframesOptions:
    """A `Keyframe.alignKeyframes` request."""
    # The alignment beat duration.
    beat: Optional[float] = None
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The alignment offset.
    offset: Optional[float] = None
    # The alignment subdivision.
    subdivision: Optional[int] = None

@dataclass
class KeyframeEaseKeyframesOptions:
    """A `Keyframe.easeKeyframes` request."""
    # The easing function.
    easing: Easing
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The sample count.
    samples: Optional[int] = None

@dataclass
class KeyframeFlattenOptions:
    """A `Keyframe.flatten` request."""
    # The channel axis.
    axis: Optional[str] = None
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The flatten mode.
    mode: Optional[str] = None
    # The constant value when `mode` is `value`.
    value: Optional[float] = None

@dataclass
class KeyframeLoopKeyframesOptions:
    """A `Keyframe.loopKeyframes` request."""
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The repeat count.
    count: Optional[int] = None
    # The range end time.
    end: Optional[float] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # Whether repeats ping-pong.
    pingPong: Optional[bool] = None
    # The range start time.
    start: Optional[float] = None

@dataclass
class KeyframeMergeKeyframesOptions:
    """A `Keyframe.mergeKeyframes` request."""
    # The second keyframe channel.
    other: Channel2d
    # The merge amount.
    amount: Optional[float] = None
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None

@dataclass
class KeyframeMirrorOptions:
    """A `Keyframe.mirror` request."""
    # The channel axis.
    axis: Optional[str] = None
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The mirror pivot value.
    pivot: Optional[float] = None

@dataclass
class KeyframeOffsetKeyframesOptions:
    """A `Keyframe.offsetKeyframes` request."""
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The offset delta.
    delta: Optional[float] = None
    # The `deltaChannel` value.
    deltaChannel: Optional[Channel2d] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None

@dataclass
class KeyframePulseOptions:
    """A `Keyframe.pulse` request."""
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
    """A `Keyframe.randomize` request."""
    # The channel axis.
    axis: Optional[str] = None
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The `kind` value.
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
    """A `Keyframe.repeatKeyframes` request."""
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The repeat count.
    count: Optional[int] = None
    # The range end time.
    end: Optional[float] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # Whether repeats ping-pong.
    pingPong: Optional[bool] = None
    # The range start time.
    start: Optional[float] = None

@dataclass
class KeyframeResampleKeyframesOptions:
    """A `Keyframe.resampleKeyframes` request."""
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The sample count.
    count: Optional[int] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The sample step.
    step: Optional[float] = None

@dataclass
class KeyframeReverseKeyframesOptions:
    """A `Keyframe.reverseKeyframes` request."""
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The range end time.
    end: Optional[float] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The range start time.
    start: Optional[float] = None

@dataclass
class KeyframeScaleKeyframesOptions:
    """A `Keyframe.scaleKeyframes` request."""
    # The scaling factor.
    factor: float
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None

@dataclass
class KeyframeScatterOptions:
    """A `Keyframe.scatter` request."""
    # The point count.
    count: Optional[int] = None
    # The maximum corner.
    max: Optional[List[float]] = None
    # The minimum corner.
    min: Optional[List[float]] = None
    # The deterministic randomization seed.
    seed: Optional[int] = None
    # The scatter spread.
    spread: Optional[float] = None

@dataclass
class KeyframeSimplifyKeyframesOptions:
    """A `Keyframe.simplifyKeyframes` request."""
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The decimal precision.
    decimals: Optional[int] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The simplification tolerance.
    tolerance: Optional[float] = None

@dataclass
class KeyframeSmoothKeyframesOptions:
    """A `Keyframe.smoothKeyframes` request."""
    # The `channel` value.
    channel: Optional[Channel2d] = None
    # A command list to transform through its keyframe channel.
    commands: Optional[List[StoryboardCommand]] = None
    # The `kind` value.
    kind: Optional[StoryboardCommandKind] = None
    # The smoothing window size.
    window: Optional[int] = None

@dataclass
class KeyframeStaggerOptions:
    """A `Keyframe.stagger` request."""
    # The stagger index.
    index: int
    # The stagger step.
    step: float

@dataclass
class LayerHandleOptions:
    """Create or resolve a layer by name."""
    # The layer name.
    name: str
    # The `osbLayer` value.
    osbLayer: Optional[OsbLayer] = None

@dataclass
class Line2dCreateOptions:
    """A `Line2d.create` request."""
    # The line texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The `origin` value.
    origin: Optional[OsbOrigin] = None

@dataclass
class Line3dCreateOptions:
    """A `Line3d.create` request."""
    # The line texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The line anchor origin id (`0..8`).
    origin: Optional[int] = None

@dataclass
class Line3dExCreateOptions:
    """A `Line3d.createEx` request (extended line with separate start/end thickness)."""
    # The body texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # Cap overlap distance.
    capOverlap: Optional[float] = None
    # Optional cap texture path.
    capSprite: Optional[str] = None
    # Minimum visible edge height.
    edgeOverlap: Optional[float] = None
    # Optional edge texture path.
    edgeSprite: Optional[str] = None
    # Whether the end cap is enabled.
    enableEndCap: Optional[bool] = None
    # Whether the start cap is enabled.
    enableStartCap: Optional[bool] = None
    # Initial end thickness multiplier.
    endThickness: Optional[float] = None
    # Whether caps rotate with the line direction.
    orientedCaps: Optional[bool] = None
    # The line anchor origin id (`0..8`).
    origin: Optional[int] = None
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
    """A `Loop.detect` request."""
    # Maximum candidate period.
    maxPeriod: float
    # Minimum candidate period.
    minPeriod: float
    # The sampled signal.
    samples: List[LoopSampleInput]
    # Maximum allowed mismatch.
    tolerance: float

@dataclass
class MathOptions:
    """A stateless math operation: a function name plus its positional arguments."""
    # The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
    name: str
    # The positional arguments (numbers, vectors, matrices, quaternions, ...).
    args: Optional[List[Any]] = None

@dataclass
class Mesh2dCreateOptions:
    """A `Mesh2d.create` request."""
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # A label for debugging.
    name: Optional[str] = None
    # The `origin` value.
    origin: Optional[OsbOrigin] = None
    # The default texture path.
    texturePath: Optional[str] = None

@dataclass
class Mesh3dCreateOptions:
    """A `Mesh3d.create` request."""
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Node2dAddChildOptions:
    """A `Node2d.addChild` request."""
    # The child to append.
    child: Node2dInput
    # The node to update.
    node: Node2dInput

@dataclass
class Node2dCreateOptions:
    """A `Node2d.create` request."""
    # The `layer` value.
    layer: Optional[OsbLayer] = None
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Node2dTimeRangeOptions:
    """A `Node2d.timeRange` request."""
    # The node to inspect.
    node: Node2dInput

@dataclass
class Node3dAddChildOptions:
    """A `Node3d.addChild` request."""
    # The child to append.
    child: Node3dInput
    # The node to update.
    node: Node3dInput

@dataclass
class Node3dCreateOptions:
    """A `Node3d.create` request: an empty group node."""
    # The `layer` value.
    layer: Optional[OsbLayer] = None
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Node3dTimeRangeOptions:
    """A `Node3d.timeRange` request."""
    # The node to inspect.
    node: Node3dInput

@dataclass
class Object2dStateOptions:
    """A request to sample a 2D node."""
    # The node to sample.
    node: Node2dInput
    # The sample time in milliseconds.
    time: float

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
    # The node to sample.
    node: Node3dInput
    # The sample time in milliseconds.
    time: float

@dataclass
class OptimizeOsuOptions:
    """An `.osu` optimization request."""
    # The `.osu` beatmap text.
    text: str

@dataclass
class OptimizeOptions:
    """An `.osb` optimization request."""
    # The optimization options.
    options: OptimizeOptionsInput
    # The `.osb` storyboard text.
    text: str
    # The `exportSettings` value.
    exportSettings: Optional[ExportSettingsInput] = None

@dataclass
class OptimizeStoryboardOptions:
    """A live-model optimization/export request."""
    # The optimization options.
    options: OptimizeOptionsInput
    # The storyboard model (`Generator.storyboard` shape).
    storyboard: Storyboard
    # The `exportSettings` value.
    exportSettings: Optional[ExportSettingsInput] = None

@dataclass
class OrientationResolveOptions:
    """An `Orientation.resolve` request."""
    # The projected sprite context.
    context: ProjectionContextInput
    # The orientation algorithm.
    orientation: SpriteOrientationInput

@dataclass
class OriginGetOriginVectorOptions:
    """An `Origin.getOriginVector` request."""
    # The image height.
    height: float
    # The anchor origin.
    origin: OsbOrigin
    # The image width.
    width: float

@dataclass
class OriginInScreenBoundsOptions:
    """An `Origin.inScreenBounds` request."""
    # The resolved origin offset.
    origin: Vector2
    # The sprite centre.
    position: Vector2
    # The rotation in radians.
    rotation: float
    # The sprite size.
    size: Vector2

@dataclass
class OriginResolveAnchor3dOptions:
    """An `Origin.resolveAnchor3d` request."""
    # The anchor offset in texture pixels.
    anchor: Vector3
    # The image height.
    height: float
    # The anchor origin.
    origin: OsbOrigin
    # The image width.
    width: float

@dataclass
class OriginResolveAnchorOptions:
    """An `Origin.resolveAnchor` request."""
    # The anchor offset in texture pixels.
    anchor: Vector2
    # The image height.
    height: float
    # The anchor origin.
    origin: OsbOrigin
    # The image width.
    width: float

@dataclass
class OszExportOptions:
    """An `.osz` export request."""
    # The files to pack (they are stored under their base names).
    files: List[str]
    # The output `.osz` path.
    output: str

@dataclass
class OszImportOptions:
    """An `.osz` import request."""
    # The directory to extract into.
    outputDir: str
    # The `.osz` path.
    path: str

@dataclass
class ParseBytesOptions:
    """A binary STL/GLB parsing request."""
    # The file bytes.
    bytes: List[int]
    # Parsing/material options.
    parseOptions: Optional[ObjParseOptionsInput] = None

@dataclass
class ParseObjOptions:
    """A text-based OBJ parsing request."""
    # The OBJ text.
    text: str
    # Parsing/material options.
    parseOptions: Optional[ObjParseOptionsInput] = None

@dataclass
class PathOptions:
    """A request carrying a single file path."""
    # The input file path.
    path: str

@dataclass
class RandomIntOptions:
    """An integer random request (`min..max` with an exclusive upper bound)."""
    # The exclusive upper bound.
    max: int
    # The inclusive lower bound.
    min: int

@dataclass
class RandomOptions:
    """A deterministic random request."""
    # The exclusive upper bound.
    max: float
    # The inclusive lower bound.
    min: float

@dataclass
class RandomSeedOptions:
    """Set the deterministic RNG seed."""
    # The new RNG seed.
    seed: int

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
    # The `background` value.
    background: Optional[RgbaColor] = None
    # Render at `n`x and downsample for anti-aliasing (default `1`).
    supersample: Optional[int] = None

@dataclass
class SampleExcludeOptions:
    """Set a sample's excluded flag."""
    # Whether the sample is excluded from output.
    exclude: bool

@dataclass
class SampleWriteOsbOptions:
    """Write one sample to its `.osb` text line with writer settings."""
    # The `exportSettings` value.
    exportSettings: Optional[ExportSettingsInput] = None

@dataclass
class Scene2dAddChildOptions:
    """A `Scene2d.addChild` request: append a node to a scene's root."""
    # The node to append.
    child: Node2dInput
    # The scene to update.
    scene: Scene2dInput

@dataclass
class Scene2dCreateNodeOptions:
    """A `Scene2d.createNode` request: an empty group node."""
    # The `layer` value.
    layer: Optional[OsbLayer] = None
    # A label for debugging.
    name: Optional[str] = None

@dataclass
class Scene2dCreateSpriteOptions:
    """A `Scene2d.createSprite` request: a sprite leaf."""
    # The sprite anchor origin.
    origin: OsbOrigin
    # The texture path (relative to the mapset).
    texturePath: str
    # Whether the sprite composites additively.
    additive: Optional[bool] = None

@dataclass
class Scene2dGenerateOptions:
    """A `Scene2d.generate` request: a plain 2D scene."""
    # The 2D scene.
    input: Scene2dInput

@dataclass
class Scene2dTimeRangeOptions:
    """A `Scene2d.timeRange` request: read a scene's keyframed span."""
    # The scene to inspect.
    scene: Scene2dInput

@dataclass
class Scene3dAddChildOptions:
    """A `Scene3d.addChild` request: append a node to a scene's root list."""
    # The node to append.
    child: Node3dInput
    # The scene to update.
    scene: Scene3dInput

@dataclass
class Scene3dCreateSpriteOptions:
    """A `Scene3d.createSprite` request: a sprite node."""
    # The sprite texture path.
    texturePath: str
    # Whether the sprite composites additively.
    additive: Optional[bool] = None
    # The sprite anchor origin id (`0..8`).
    origin: Optional[int] = None

@dataclass
class Scene3dGenerateOptions:
    """A `Scene3d.generate` request: a plain 3D scene."""
    # The 3D scene.
    input: Scene3dInput

@dataclass
class Scene3dTimeRangeOptions:
    """A `Scene3d.timeRange` request: read a scene's keyframed span."""
    # The scene to inspect.
    scene: Scene3dInput

@dataclass
class SceneCreateOptions:
    """A `Generator.createScene` request: the scene dimension."""
    # The dimension of the empty scene.
    kind: SceneKind

@dataclass
class SceneGenerateOptions:
    """A `Generator.generateScene` request: the scene to bake."""
    # The 2D or 3D scene.
    scene: SceneInput

@dataclass
class SimplifyOptions:
    """A Douglas-Peucker simplification request."""
    # The polyline to simplify.
    points: List[Vector2]
    # The maximum deviation to allow.
    tolerance: float

@dataclass
class Sprite3dCreateOptions:
    """A `Sprite3d.create` request."""
    # The sprite texture path.
    texturePath: str
    # Whether the sprite composites additively.
    additive: Optional[bool] = None
    # The sprite anchor origin id (`0..8`).
    origin: Optional[int] = None

@dataclass
class SpriteBoundsOptions:
    """An instance screen-bounds query."""
    # The sprite's bitmap size in pixels.
    size: Vector2
    # The sample time in milliseconds.
    time: float
    # The `bounds` value.
    bounds: Optional[Box2] = None
    # The `originOffset` value.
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
class SpriteExcludeOptions:
    """Set a sprite's excluded flag."""
    # Whether the sprite is excluded from output.
    exclude: bool

@dataclass
class SpriteGenerateOptions:
    """A `Procedural.generate` request."""
    # The sprite anchor in local `0..1` space.
    anchor: List[float]
    # The source bitmap size.
    bitmapSize: Vector2
    # The projected sprite context.
    context: ProjectionContextInput
    # The output directory.
    outDir: str
    # The subdivision strategy.
    projection: SpriteProjectionInput
    # The source sprite path.
    sourcePath: str

@dataclass
class SpriteInitialStateOptions:
    """Update a sprite's initial state, name or exclusion flag."""
    # The new initial additive flag.
    additive: Optional[bool] = None
    # The `color` value.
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
    # The `origin` value.
    origin: Optional[OsbOrigin] = None
    # The `position` value.
    position: Optional[Vector2] = None
    # The new initial rotation in radians.
    rotation: Optional[float] = None
    # The `scale` value.
    scale: Optional[Vector2] = None
    # The new texture path.
    texturePath: Optional[str] = None

@dataclass
class SpriteNameOptions:
    """Set a sprite's name."""
    # The new sprite name.
    name: str

@dataclass
class SpriteTimeOptions:
    """A sprite handle pair plus a sample time."""
    # The sample time in milliseconds.
    time: float

@dataclass
class SpriteWriteOsbOptions:
    """Write one sprite to its `.osb` text form with writer settings."""
    # The `exportSettings` value.
    exportSettings: Optional[ExportSettingsInput] = None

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
    # The output height in pixels.
    height: int
    # The output video path.
    output: str
    # The directory textures are resolved against.
    resourceDir: str
    # The `.osb` storyboard text.
    text: str
    # The output width in pixels.
    width: int
    # An optional audio track to mux.
    audioPath: Optional[str] = None
    # The constant-rate-factor quality (`0`-`51`; lower is better).
    crf: Optional[int] = None
    # The end time in seconds (defaults to the storyboard's duration).
    end: Optional[float] = None
    # The frame rate (default `60`).
    fps: Optional[float] = None
    # The output pixel format (default `yuv420p`).
    pixelFormat: Optional[str] = None
    # The storyboard playfield width (default `640`).
    resolutionX: Optional[float] = None
    # The storyboard playfield height (default `480`).
    resolutionY: Optional[float] = None
    # The start time in seconds.
    start: Optional[float] = None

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
    """A `Subdivision.sprite` request."""
    # The sprite anchor in local `0..1` space.
    anchor: List[float]
    # The source bitmap size.
    bitmapSize: Vector2
    # The projected sprite context.
    context: ProjectionContextInput
    # The subdivision strategy.
    projection: SpriteProjectionInput

@dataclass
class TextLayoutOptions:
    """A text layout/plane request."""
    # The glyph atlas.
    atlas: GlyphAtlasInput
    # The text.
    text: str
    # The layout options.
    layoutOptions: Optional[TextOptionsInput] = None

@dataclass
class TextOptions:
    """A request carrying a block of text (an effect script, `.osu` or `.osb`)."""
    # The text payload.
    text: str

@dataclass
class TimeOptions:
    """A time query."""
    # The time in milliseconds.
    time: float

@dataclass
class TimelineAddOptions:
    """A `Timeline.add` request."""
    # The channel to add as a clip.
    channel: Channel2d
    # The timeline tree.
    timeline: TimelineTree
    # The clip start time.
    start: Optional[float] = None

@dataclass
class TimelineAllClipsOptions:
    """A `Timeline.allClips` request."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineChildCountOptions:
    """A `Timeline.childCount` request."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineClipCountOptions:
    """A `Timeline.clipCount` request."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineDurationOptions:
    """A `Timeline.duration` request."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineFlushOptions:
    """A `Timeline.flush` request."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineGroupOptions:
    """A `Timeline.group` request."""
    # The timeline tree.
    timeline: TimelineTree
    # The `child` value.
    child: Optional[TimelineTree] = None

@dataclass
class TimelineMergeOptions:
    """A `Timeline.merge` request."""
    # The other timeline.
    other: TimelineTree
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineRepeatOptions:
    """A `Timeline.repeat` request."""
    # The timeline tree.
    timeline: TimelineTree
    # The repeat count.
    count: Optional[int] = None
    # Whether alternating copies ping-pong.
    pingPong: Optional[bool] = None

@dataclass
class TimelineReverseOptions:
    """A `Timeline.reverse` request."""
    # The timeline tree.
    timeline: TimelineTree
    # The range end.
    end: Optional[float] = None
    # The range start.
    start: Optional[float] = None

@dataclass
class TimelineScaleOptions:
    """A `Timeline.scale` request."""
    # The scaling factor.
    factor: float
    # The timeline tree.
    timeline: TimelineTree
    # The scaling anchor time.
    anchor: Optional[float] = None

@dataclass
class TimelineShiftOptions:
    """A `Timeline.shift` request."""
    # The shift delta.
    delta: float
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineSliceOptions:
    """A `Timeline.slice` request."""
    # The slice start.
    start: float
    # The timeline tree.
    timeline: TimelineTree
    # The slice end.
    end: Optional[float] = None

@dataclass
class TimelineStaggerOptions:
    """A `Timeline.stagger` request."""
    # The stagger step.
    step: float
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimelineTimeRangeOptions:
    """A `Timeline.timeRange` request."""
    # The timeline tree.
    timeline: TimelineTree

@dataclass
class TimingTickOptions:
    """A stateless `Beatmap.timingTicks` request."""
    # The beatmap model.
    beatmap: Beatmap
    # The range end time in milliseconds.
    endTime: float
    # The subdivision count per beat (for example `4` for quarter beats).
    snapDivisor: int
    # The range start time in milliseconds.
    startTime: float

@dataclass
class TimingTickSpanOptions:
    """A runtime `Generator.timingTicks` request against the active beatmap."""
    # The range end time in milliseconds.
    endTime: float
    # The subdivision count per beat (for example `4` for quarter beats).
    snapDivisor: int
    # The range start time in milliseconds.
    startTime: float

@dataclass
class Triangle2dCreateOptions:
    """A `Triangle2d.create` request."""
    # The triangle texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The `origin` value.
    origin: Optional[OsbOrigin] = None

@dataclass
class Triangle3dCreateOptions:
    """A `Triangle3d.create` request."""
    # The triangle texture path.
    texturePath: str
    # The texture size used for scale conversion.
    bitmapSize: Optional[List[float]] = None
    # The triangle anchor origin id (`0..8`).
    origin: Optional[int] = None


_FIELD_NAMES: Dict[str, str] = {
    "from_": "from",
}

def to_kwargs(options: object) -> Dict[str, Any]:
    """Convert an osb_client options dataclass to request model keyword arguments."""
    return {_FIELD_NAMES.get(key, key): value for key, value in asdict(options).items() if value is not None}

def normalize_command_easing(easing: Any, cubic_bezier: Any = None) -> tuple[Any, Any]:
    """Normalize a named, cubic-bezier model, or control-point array command easing."""
    def as_cubic(value: Any) -> CubicBezierEasing:
        """Coerce a cubic-bezier model, mapping, or point sequence."""
        if isinstance(value, CubicBezierEasing):
            return value
        if isinstance(value, dict):
            return CubicBezierEasing.from_dict(value)
        if isinstance(value, (list, tuple)):
            if len(value) != 4:
                raise ValueError("Cubic-bezier easing needs four control points [x1, y1, x2, y2]")
            return CubicBezierEasing(x1=value[0], y1=value[1], x2=value[2], y2=value[3])
        raise TypeError("Unsupported cubic-bezier easing value")

    if isinstance(easing, (CubicBezierEasing, list, tuple)) or (
        isinstance(easing, dict) and "x1" in easing
    ):
        return Easing.NONE, as_cubic(easing)
    if cubic_bezier is not None and not isinstance(cubic_bezier, CubicBezierEasing):
        cubic_bezier = as_cubic(cubic_bezier)
    if easing is None:
        easing = Easing.NONE
    return easing, cubic_bezier
