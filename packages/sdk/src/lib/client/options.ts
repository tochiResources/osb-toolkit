import type { Beatmap } from '../models/Beatmap';
import type { BooleanOperation } from '../models/BooleanOperation';
import type { Box2 } from '../models/Box2';
import type { Camera2dInput } from '../models/Camera2dInput';
import type { Camera3dInput } from '../models/Camera3dInput';
import type { Camera3dKind } from '../models/Camera3dKind';
import type { Camera3dState } from '../models/Camera3dState';
import type { Color4 } from '../models/Color4';
import type { ColorStopInput } from '../models/ColorStopInput';
import type { CommandValue } from '../models/CommandValue';
import type { ControlPoint } from '../models/ControlPoint';
import type { CurveSpec } from '../models/CurveSpec';
import type { Easing } from '../models/Easing';
import type { EasingSegmentInput } from '../models/EasingSegmentInput';
import type { ExportSettingsInput } from '../models/ExportSettingsInput';
import type { GlyphAtlasInput } from '../models/GlyphAtlasInput';
import type { ImageOptions } from '../models/ImageOptions';
import type { LayerHandle } from '../models/LayerHandle';
import type { LoopSampleInput } from '../models/LoopSampleInput';
import type { Matrix4 } from '../models/Matrix4';
import type { Node2dInput } from '../models/Node2dInput';
import type { Node3dInput } from '../models/Node3dInput';
import type { ObjParseOptionsInput } from '../models/ObjParseOptionsInput';
import type { Object3dState } from '../models/Object3dState';
import type { OptimizeOptionsInput } from '../models/OptimizeOptionsInput';
import type { OsbLayer } from '../models/OsbLayer';
import type { OsbLoopType } from '../models/OsbLoopType';
import type { OsbOrigin } from '../models/OsbOrigin';
import type { ParameterType } from '../models/ParameterType';
import type { ProjectionContextInput } from '../models/ProjectionContextInput';
import type { RgbaColor } from '../models/RgbaColor';
import type { Scene2dInput } from '../models/Scene2dInput';
import type { Scene3dInput } from '../models/Scene3dInput';
import type { SceneInput } from '../models/SceneInput';
import type { SceneKind } from '../models/SceneKind';
import type { Shape } from '../models/Shape';
import type { SpriteOrientationInput } from '../models/SpriteOrientationInput';
import type { SpriteProjectionInput } from '../models/SpriteProjectionInput';
import type { Storyboard } from '../models/Storyboard';
import type { StoryboardCommand } from '../models/StoryboardCommand';
import type { StoryboardCommandKind } from '../models/StoryboardCommandKind';
import type { TextOptionsInput } from '../models/TextOptionsInput';
import type { Vector2 } from '../models/Vector2';
import type { Vector3 } from '../models/Vector3';

/**
 * An easing evaluation request.
 */
export interface ApplyEasingOptions {
    /**
     * The easing function.
     */
    easing: Easing;
    /**
     * The normalized time in `0.0..=1.0`.
     */
    t: number;
}

/** Type guard for {@link ApplyEasingOptions}. */
export function isApplyEasingOptions(value: unknown): value is ApplyEasingOptions {
    return typeof value === 'object' && value !== null && ('easing' in value && 't' in value);
}

/**
 * A circular-arc sampling request.
 */
export interface ArcOptions {
    /**
     * The arc centre.
     */
    center: Vector2;
    /**
     * The number of points (default `64`).
     */
    count?: number | null;
    /**
     * The radius.
     */
    radius: number;
    /**
     * The start angle in degrees.
     */
    startAngle: number;
    /**
     * The sweep angle in degrees.
     */
    sweepAngle: number;
}

/** Type guard for {@link ArcOptions}. */
export function isArcOptions(value: unknown): value is ArcOptions {
    return typeof value === 'object' && value !== null && ('center' in value && 'radius' in value && 'startAngle' in value && 'sweepAngle' in value);
}

/**
 * A sprite-atlas packing request.
 */
export interface AtlasOptions {
    /**
     * The maximum atlas width in pixels.
     */
    maxWidth: number;
    /**
     * The atlas output path.
     */
    output: string;
    /**
     * The padding between frames in pixels (default `0`).
     */
    padding?: number | null;
    /**
     * The frame image paths.
     */
    paths: string[];
}

/** Type guard for {@link AtlasOptions}. */
export function isAtlasOptions(value: unknown): value is AtlasOptions {
    return typeof value === 'object' && value !== null && ('maxWidth' in value && 'output' in value && 'paths' in value);
}

/**
 * A request naming a beatmap difficulty.
 */
export interface BeatmapNameOptions {
    /**
     * The beatmap difficulty name (`version`).
     */
    name: string;
}

/** Type guard for {@link BeatmapNameOptions}. */
export function isBeatmapNameOptions(value: unknown): value is BeatmapNameOptions {
    return typeof value === 'object' && value !== null && ('name' in value);
}

/**
 * A `Beatmap.*` value query.
 */
export interface BeatmapTimeOptions {
    /**
     * The beatmap value.
     */
    beatmap: Beatmap;
    /**
     * The query time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link BeatmapTimeOptions}. */
export function isBeatmapTimeOptions(value: unknown): value is BeatmapTimeOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value && 'time' in value);
}

/**
 * A value request carrying a beatmap.
 */
export interface BeatmapValueOptions {
    /**
     * The beatmap model.
     */
    beatmap: Beatmap;
}

/** Type guard for {@link BeatmapValueOptions}. */
export function isBeatmapValueOptions(value: unknown): value is BeatmapValueOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value);
}

/**
 * A polygon boolean request.
 */
export interface BooleanOptions {
    /**
     * The clip polygon.
     */
    clip: Vector2[];
    /**
     * The operation to apply.
     */
    operation: BooleanOperation;
    /**
     * The subject polygon.
     */
    subject: Vector2[];
}

/** Type guard for {@link BooleanOptions}. */
export function isBooleanOptions(value: unknown): value is BooleanOptions {
    return typeof value === 'object' && value !== null && ('clip' in value && 'operation' in value && 'subject' in value);
}

/**
 * A request to sample a 2D camera.
 */
export interface Camera2dStateOptions {
    /**
     * The camera to sample.
     */
    camera: Camera2dInput;
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Camera2dStateOptions}. */
export function isCamera2dStateOptions(value: unknown): value is Camera2dStateOptions {
    return typeof value === 'object' && value !== null && ('camera' in value && 'time' in value);
}

/**
 * A `Camera3d.create` request.
 */
export interface Camera3dCreateOptions {
    /**
     * The `kind` value.
     */
    kind?: Camera3dKind | null;
}

/** Type guard for {@link Camera3dCreateOptions}. */
export function isCamera3dCreateOptions(value: unknown): value is Camera3dCreateOptions {
    return typeof value === 'object' && value !== null && ('kind' in value);
}

/**
 * A `Camera3d.linearizeZ` request.
 */
export interface Camera3dLinearizeZOptions {
    /**
     * The sampled camera state.
     */
    camera: Camera3dState;
    /**
     * The normalized device depth.
     */
    z: number;
}

/** Type guard for {@link Camera3dLinearizeZOptions}. */
export function isCamera3dLinearizeZOptions(value: unknown): value is Camera3dLinearizeZOptions {
    return typeof value === 'object' && value !== null && ('camera' in value && 'z' in value);
}

/**
 * A `Camera3d.opacityAt` request.
 */
export interface Camera3dOpacityAtOptions {
    /**
     * The sampled camera state.
     */
    camera: Camera3dState;
    /**
     * The projected `w` distance.
     */
    distance: number;
}

/** Type guard for {@link Camera3dOpacityAtOptions}. */
export function isCamera3dOpacityAtOptions(value: unknown): value is Camera3dOpacityAtOptions {
    return typeof value === 'object' && value !== null && ('camera' in value && 'distance' in value);
}

/**
 * A request to sample a 3D camera.
 */
export interface Camera3dStateOptions {
    /**
     * The camera to sample.
     */
    camera: Camera3dInput;
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Camera3dStateOptions}. */
export function isCamera3dStateOptions(value: unknown): value is Camera3dStateOptions {
    return typeof value === 'object' && value !== null && ('camera' in value && 'time' in value);
}

/**
 * A `Camera3d.toScreenSpace` request.
 */
export interface Camera3dToScreenSpaceOptions {
    /**
     * The sampled camera state.
     */
    camera: Camera3dState;
    /**
     * The world-space point to project.
     */
    point: Vector3;
    /**
     * The world-view-projection transform.
     */
    transform: Matrix4;
}

/** Type guard for {@link Camera3dToScreenSpaceOptions}. */
export function isCamera3dToScreenSpaceOptions(value: unknown): value is Camera3dToScreenSpaceOptions {
    return typeof value === 'object' && value !== null && ('camera' in value && 'point' in value && 'transform' in value);
}

/**
 * A color helper's typed input.
 */
export interface ColorOptions {
    /**
     * The target alpha.
     */
    alpha?: number | null;
    /**
     * The operation amount/weight.
     */
    amount?: number | null;
    /**
     * A color keyframe channel.
     */
    channel?: unknown;
    /**
     * The `color` value.
     */
    color?: Color4 | null;
    /**
     * The component index for setComponent.
     */
    component?: number | null;
    /**
     * The gradient channel sample count.
     */
    count?: number | null;
    /**
     * The hue rotation in degrees.
     */
    degrees?: number | null;
    /**
     * A vec4 delta for offset/offsetChannel/randomize.
     */
    delta?: unknown;
    /**
     * The gradient channel range end.
     */
    end?: number | null;
    /**
     * A vec4 factor for scale/scaleChannel.
     */
    factor?: unknown;
    /**
     * The maximum vec4 for randomize.
     */
    max?: unknown;
    /**
     * The minimum vec4 for randomize.
     */
    min?: unknown;
    /**
     * The named color operation for `apply`/`applyChannel`.
     */
    op?: string | null;
    /**
     * The `other` value.
     */
    other?: Color4 | null;
    /**
     * Whether gradients repeat.
     */
    repeat?: boolean | null;
    /**
     * The randomization seed.
     */
    seed?: number | null;
    /**
     * The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     */
    space?: string | null;
    /**
     * The gradient channel range start.
     */
    start?: number | null;
    /**
     * Gradient stops.
     */
    stops?: ColorStopInput[] | null;
    /**
     * The gradient sample time.
     */
    t?: number | null;
    /**
     * A numeric value (setComponent/fromSpace vector).
     */
    value?: unknown;
    /**
     * The mixing/tint weight.
     */
    weight?: number | null;
}

/** Type guard for {@link ColorOptions}. */
export function isColorOptions(value: unknown): value is ColorOptions {
    return typeof value === 'object' && value !== null && ('alpha' in value || 'amount' in value || 'channel' in value || 'color' in value || 'component' in value || 'count' in value || 'degrees' in value || 'delta' in value || 'end' in value || 'factor' in value || 'max' in value || 'min' in value || 'op' in value || 'other' in value || 'repeat' in value || 'seed' in value || 'space' in value || 'start' in value || 'stops' in value || 't' in value || 'value' in value || 'weight' in value);
}

/**
 * A 2D command helper's typed input.
 */
export interface CommandHelperOptions {
    /**
     * The scaling anchor time.
     */
    anchor?: number | null;
    /**
     * The split time.
     */
    at?: number | null;
    /**
     * The alignment beat duration.
     */
    beat?: number | null;
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The duplication count.
     */
    count?: number | null;
    /**
     * The shift delta.
     */
    delta?: number | null;
    /**
     * The `easing` value.
     */
    easing?: Easing | null;
    /**
     * The range end time.
     */
    end?: number | null;
    /**
     * The scaling factor.
     */
    factor?: number | null;
    /**
     * The `kind` value.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The randomization maximum.
     */
    max?: number | null;
    /**
     * The randomization minimum.
     */
    min?: number | null;
    /**
     * The flatten mode.
     */
    mode?: string | null;
    /**
     * The duplication time offset.
     */
    offset?: number | null;
    /**
     * The easing sample count.
     */
    samples?: number | null;
    /**
     * The randomization seed.
     */
    seed?: number | null;
    /**
     * The range start time.
     */
    start?: number | null;
    /**
     * The alignment subdivision.
     */
    subdivision?: number | null;
    /**
     * The quantize time step.
     */
    timeStep?: number | null;
    /**
     * The merge tolerance.
     */
    tolerance?: number | null;
    /**
     * The value offset for mapCommands.
     */
    valueOffset?: number | null;
    /**
     * The value scale for mapCommands.
     */
    valueScale?: number | null;
    /**
     * The alignment/quantize value step.
     */
    valueStep?: number | null;
    /**
     * The cubic-bezier x1 control point.
     */
    x1?: number | null;
    /**
     * The cubic-bezier x2 control point.
     */
    x2?: number | null;
    /**
     * The cubic-bezier y1 control point.
     */
    y1?: number | null;
    /**
     * The cubic-bezier y2 control point.
     */
    y2?: number | null;
}

/** Type guard for {@link CommandHelperOptions}. */
export function isCommandHelperOptions(value: unknown): value is CommandHelperOptions {
    return typeof value === 'object' && value !== null && ('commands' in value);
}

/**
 * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4`
 * depending on `kind`.
 */
export interface CommandOptions {
    /**
     * An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
     */
    cubicBezier?: number[] | null;
    /**
     * The easing function.
     */
    easing: Easing;
    /**
     * The end value (scalar, point or color).
     */
    end?: unknown;
    /**
     * The command end time in milliseconds.
     */
    endTime: number;
    /**
     * The `endValue` value.
     */
    endValue?: CommandValue | null;
    /**
     * The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
     * `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
     * `flipV`, `additive`).
     */
    kind: string;
    /**
     * The `parameter` value.
     */
    parameter?: ParameterType | null;
    /**
     * The start value (scalar, point or color).
     */
    start?: unknown;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
    /**
     * The `startValue` value.
     */
    startValue?: CommandValue | null;
}

/** Type guard for {@link CommandOptions}. */
export function isCommandOptions(value: unknown): value is CommandOptions {
    return typeof value === 'object' && value !== null && ('easing' in value && 'endTime' in value && 'kind' in value && 'startTime' in value);
}

/**
 * A `ControlPoint.*` value query.
 */
export interface ControlPointValueOptions {
    /**
     * The control point value.
     */
    controlPoint: ControlPoint;
}

/** Type guard for {@link ControlPointValueOptions}. */
export function isControlPointValueOptions(value: unknown): value is ControlPointValueOptions {
    return typeof value === 'object' && value !== null && ('controlPoint' in value);
}

/**
 * Create an animation sprite.
 */
export interface CreateAnimationOptions {
    /**
     * Delay between frames, in milliseconds.
     */
    frameDelay: number;
    /**
     * The number of frames.
     */
    frames: number;
    /**
     * The target layer name (omitted when `layerHandle` is set).
     */
    layer?: string | null;
    /**
     * How the animation loops.
     */
    loopType: OsbLoopType;
    /**
     * The sprite anchor origin.
     */
    origin: OsbOrigin;
    /**
     * The texture path (relative to the mapset).
     */
    path: string;
    /**
     * The initial position.
     */
    position: Vector2;
}

/** Type guard for {@link CreateAnimationOptions}. */
export function isCreateAnimationOptions(value: unknown): value is CreateAnimationOptions {
    return typeof value === 'object' && value !== null && ('frameDelay' in value && 'frames' in value && 'loopType' in value && 'origin' in value && 'path' in value && 'position' in value);
}

/**
 * Create a sound sample on a layer.
 */
export interface CreateSampleOptions {
    /**
     * The target layer name (omitted when `layerHandle` is set).
     */
    layer?: string | null;
    /**
     * The sample path (relative to the mapset).
     */
    path: string;
    /**
     * The sample time in milliseconds.
     */
    time: number;
    /**
     * The sample volume (`0..=100`).
     */
    volume?: number | null;
}

/** Type guard for {@link CreateSampleOptions}. */
export function isCreateSampleOptions(value: unknown): value is CreateSampleOptions {
    return typeof value === 'object' && value !== null && ('path' in value && 'time' in value);
}

/**
 * Create a sprite.
 */
export interface CreateSpriteOptions {
    /**
     * The target layer name (omitted when `layerHandle` is set).
     */
    layer?: string | null;
    /**
     * The sprite anchor origin.
     */
    origin: OsbOrigin;
    /**
     * The texture path (relative to the mapset).
     */
    path: string;
    /**
     * The `position` value.
     */
    position?: Vector2 | null;
}

/** Type guard for {@link CreateSpriteOptions}. */
export function isCreateSpriteOptions(value: unknown): value is CreateSpriteOptions {
    return typeof value === 'object' && value !== null && ('origin' in value && 'path' in value);
}

/**
 * A curve hit-test request.
 */
export interface CurveDistanceOptions {
    /**
     * The curve.
     */
    curve: CurveSpec;
    /**
     * The query point.
     */
    point: Vector2;
}

/** Type guard for {@link CurveDistanceOptions}. */
export function isCurveDistanceOptions(value: unknown): value is CurveDistanceOptions {
    return typeof value === 'object' && value !== null && ('curve' in value && 'point' in value);
}

/**
 * A curve offset request.
 */
export interface CurveOffsetOptions {
    /**
     * The curve.
     */
    curve: CurveSpec;
    /**
     * The signed offset along the curve's local normal.
     */
    distance: number;
}

/** Type guard for {@link CurveOffsetOptions}. */
export function isCurveOffsetOptions(value: unknown): value is CurveOffsetOptions {
    return typeof value === 'object' && value !== null && ('curve' in value && 'distance' in value);
}

/**
 * A curve query at a parametric or arc-length position.
 */
export interface CurvePointOptions {
    /**
     * Sample by arc length instead of the raw parameter (default `false`).
     */
    byArcLength?: boolean | null;
    /**
     * The curve.
     */
    curve: CurveSpec;
    /**
     * The position in `0.0..=1.0`.
     */
    t: number;
}

/** Type guard for {@link CurvePointOptions}. */
export function isCurvePointOptions(value: unknown): value is CurvePointOptions {
    return typeof value === 'object' && value !== null && ('curve' in value && 't' in value);
}

/**
 * A curve query.
 */
export interface CurveOptions {
    /**
     * The curve.
     */
    curve: CurveSpec;
}

/** Type guard for {@link CurveOptions}. */
export function isCurveOptions(value: unknown): value is CurveOptions {
    return typeof value === 'object' && value !== null && ('curve' in value);
}

/**
 * A curve sampling request.
 */
export interface CurveSampleOptions {
    /**
     * Sample by arc length instead of the raw parameter (default `false`).
     */
    byArcLength?: boolean | null;
    /**
     * The number of points to sample.
     */
    count: number;
    /**
     * The curve.
     */
    curve: CurveSpec;
}

/** Type guard for {@link CurveSampleOptions}. */
export function isCurveSampleOptions(value: unknown): value is CurveSampleOptions {
    return typeof value === 'object' && value !== null && ('count' in value && 'curve' in value);
}

/**
 * A diagnostics request for the beatmap model.
 */
export interface DiagnoseBeatmapOptions {
    /**
     * The beatmap model.
     */
    beatmap: Beatmap;
}

/** Type guard for {@link DiagnoseBeatmapOptions}. */
export function isDiagnoseBeatmapOptions(value: unknown): value is DiagnoseBeatmapOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value);
}

/**
 * A diagnostics request for the storyboard model.
 */
export interface DiagnoseStoryboardOptions {
    /**
     * The storyboard model.
     */
    storyboard: Storyboard;
}

/** Type guard for {@link DiagnoseStoryboardOptions}. */
export function isDiagnoseStoryboardOptions(value: unknown): value is DiagnoseStoryboardOptions {
    return typeof value === 'object' && value !== null && ('storyboard' in value);
}

/**
 * A `Beatmap.difficultyRange` request.
 */
export interface DifficultyRangeOptions {
    /**
     * The difficulty setting value in `0..=10`.
     */
    difficulty: number;
    /**
     * The output value at difficulty `10`.
     */
    max: number;
    /**
     * The output value at difficulty `5`.
     */
    mid: number;
    /**
     * The output value at difficulty `0`.
     */
    min: number;
}

/** Type guard for {@link DifficultyRangeOptions}. */
export function isDifficultyRangeOptions(value: unknown): value is DifficultyRangeOptions {
    return typeof value === 'object' && value !== null && ('difficulty' in value && 'max' in value && 'mid' in value && 'min' in value);
}

/**
 * An easing helper's typed input.
 */
export interface EasingHelperOptions {
    /**
     * The `a` value.
     */
    a?: Easing | null;
    /**
     * The amplification amount.
     */
    amount?: number | null;
    /**
     * The `b` value.
     */
    b?: Easing | null;
    /**
     * The repeat/sample count.
     */
    count?: number | null;
    /**
     * The `easing` value.
     */
    easing?: Easing | null;
    /**
     * The remap range start.
     */
    from?: number | null;
    /**
     * The stagger index.
     */
    index?: number | null;
    /**
     * The `inner` value.
     */
    inner?: Easing | null;
    /**
     * The `outer` value.
     */
    outer?: Easing | null;
    /**
     * The piecewise remap segments.
     */
    segments?: EasingSegmentInput[] | null;
    /**
     * The stagger step.
     */
    step?: number | null;
    /**
     * The normalized time.
     */
    t?: number | null;
    /**
     * The remap range end.
     */
    to?: number | null;
    /**
     * The cubic-bezier x1 control point.
     */
    x1?: number | null;
    /**
     * The cubic-bezier x2 control point.
     */
    x2?: number | null;
    /**
     * The cubic-bezier y1 control point.
     */
    y1?: number | null;
    /**
     * The cubic-bezier y2 control point.
     */
    y2?: number | null;
}

/** Type guard for {@link EasingHelperOptions}. */
export function isEasingHelperOptions(value: unknown): value is EasingHelperOptions {
    return typeof value === 'object' && value !== null && ('a' in value || 'amount' in value || 'b' in value || 'count' in value || 'easing' in value || 'from' in value || 'index' in value || 'inner' in value || 'outer' in value || 'segments' in value || 'step' in value || 't' in value || 'to' in value || 'x1' in value || 'x2' in value || 'y1' in value || 'y2' in value);
}

/**
 * A named-or-custom easing evaluation request.
 */
export interface EasingValueOptions {
    /**
     * A CSS-style cubic-bezier's control points `[x1, y1, x2, y2]`.
     */
    cubicBezier?: number[] | null;
    /**
     * The `easing` value.
     */
    easing?: Easing | null;
    /**
     * The normalized time in `0.0..=1.0`.
     */
    t: number;
}

/** Type guard for {@link EasingValueOptions}. */
export function isEasingValueOptions(value: unknown): value is EasingValueOptions {
    return typeof value === 'object' && value !== null && ('t' in value);
}

/**
 * An ellipse sampling request.
 */
export interface EllipseOptions {
    /**
     * The ellipse centre.
     */
    center: Vector2;
    /**
     * The number of points (default `64`).
     */
    count?: number | null;
    /**
     * The horizontal radius.
     */
    radiusX: number;
    /**
     * The vertical radius.
     */
    radiusY: number;
}

/** Type guard for {@link EllipseOptions}. */
export function isEllipseOptions(value: unknown): value is EllipseOptions {
    return typeof value === 'object' && value !== null && ('center' in value && 'radiusX' in value && 'radiusY' in value);
}

/**
 * An image-sequence encoding request (frames -> video).
 */
export interface EncodeVideoOptions {
    /**
     * The video codec (default `libx264`).
     */
    codec?: string | null;
    /**
     * The constant-rate-factor quality (`0`-`51`; lower is better).
     */
    crf?: number | null;
    /**
     * The frame rate.
     */
    fps: number;
    /**
     * The input filename pattern (e.g. `frames/frame_%04d.png`).
     */
    inputPattern: string;
    /**
     * The output video path.
     */
    output: string;
    /**
     * The output pixel format (default `yuv420p`).
     */
    pixelFormat?: string | null;
}

/** Type guard for {@link EncodeVideoOptions}. */
export function isEncodeVideoOptions(value: unknown): value is EncodeVideoOptions {
    return typeof value === 'object' && value !== null && ('fps' in value && 'inputPattern' in value && 'output' in value);
}

/**
 * A direct `.osb` export request from raw text.
 */
export interface ExportOsbOptions {
    /**
     * The `exportSettings` value.
     */
    exportSettings?: ExportSettingsInput | null;
    /**
     * The `.osb` storyboard text to re-export.
     */
    text: string;
}

/** Type guard for {@link ExportOsbOptions}. */
export function isExportOsbOptions(value: unknown): value is ExportOsbOptions {
    return typeof value === 'object' && value !== null && ('text' in value);
}

/**
 * A request to export a beatmap as `.osu` text.
 */
export interface ExportOsuOptions {
    /**
     * The beatmap to serialize.
     */
    beatmap: Beatmap;
}

/** Type guard for {@link ExportOsuOptions}. */
export function isExportOsuOptions(value: unknown): value is ExportOsuOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value);
}

/**
 * A direct `.osb` export request from a storyboard model.
 */
export interface ExportStoryboardOptions {
    /**
     * The `exportSettings` value.
     */
    exportSettings?: ExportSettingsInput | null;
    /**
     * The storyboard model to export.
     */
    storyboard: Storyboard;
}

/** Type guard for {@link ExportStoryboardOptions}. */
export function isExportStoryboardOptions(value: unknown): value is ExportStoryboardOptions {
    return typeof value === 'object' && value !== null && ('storyboard' in value);
}

/**
 * An audio-extraction request (media -> audio file).
 */
export interface ExtractAudioOptions {
    /**
     * The input media path.
     */
    input: string;
    /**
     * The output audio path (its extension selects the format).
     */
    output: string;
}

/** Type guard for {@link ExtractAudioOptions}. */
export function isExtractAudioOptions(value: unknown): value is ExtractAudioOptions {
    return typeof value === 'object' && value !== null && ('input' in value && 'output' in value);
}

/**
 * A frame-extraction request (video -> image sequence).
 */
export interface ExtractFramesOptions {
    /**
     * The maximum number of frames to extract.
     */
    count?: number | null;
    /**
     * The end time in seconds (exclusive).
     */
    end?: number | null;
    /**
     * The sampling rate (frames per second); defaults to the source rate.
     */
    fps?: number | null;
    /**
     * Scale frames to this height.
     */
    height?: number | null;
    /**
     * The input media path.
     */
    input: string;
    /**
     * The directory to write frames into.
     */
    outputDir: string;
    /**
     * The output pixel format (default `png` for frames).
     */
    pixelFormat?: string | null;
    /**
     * The start time in seconds.
     */
    start?: number | null;
    /**
     * Scale frames to this width.
     */
    width?: number | null;
}

/** Type guard for {@link ExtractFramesOptions}. */
export function isExtractFramesOptions(value: unknown): value is ExtractFramesOptions {
    return typeof value === 'object' && value !== null && ('input' in value && 'outputDir' in value);
}

/**
 * Query the FFT frequency for an audio path or custom override.
 */
export interface FftFrequencyOptions {
    /**
     * A positive custom frequency override in hertz.
     */
    customFrequency?: number | null;
    /**
     * Optional audio path (relative to the mapset root) to inspect.
     */
    path?: string | null;
}

/** Type guard for {@link FftFrequencyOptions}. */
export function isFftFrequencyOptions(value: unknown): value is FftFrequencyOptions {
    return typeof value === 'object' && value !== null && ('customFrequency' in value || 'path' in value);
}

/**
 * An FFT request against a `.wav` file.
 */
export interface FftOptions {
    /**
     * A normalization cut-off fraction in `0..=1`.
     */
    cutoff?: number | null;
    /**
     * The `easing` value.
     */
    easing?: Easing | null;
    /**
     * Number of raw FFT floating-point values (default 1024).
     */
    floatingPointValues?: number | null;
    /**
     * A frequency cut-off in hertz.
     */
    frequencyCutoff?: number | null;
    /**
     * Output length multiplier (source default 10 for advanced sampling).
     */
    lengthMultiplier?: number | null;
    /**
     * Number of frequency bins.
     */
    magnitudes?: number | null;
    /**
     * Path to the audio file.
     */
    path: string;
    /**
     * Whether to duplicate each bin into separate channel values.
     */
    splitChannels?: boolean | null;
    /**
     * Spectrum stretch factor (1.0 by default).
     */
    stretch?: number | null;
    /**
     * Sample time in milliseconds.
     */
    time?: number | null;
}

/** Type guard for {@link FftOptions}. */
export function isFftOptions(value: unknown): value is FftOptions {
    return typeof value === 'object' && value !== null && ('path' in value);
}

/**
 * A curve-fitting request: approximate a polyline with cubic Béziers.
 */
export interface FitOptions {
    /**
     * The points to fit.
     */
    points: Vector2[];
    /**
     * The maximum allowed deviation.
     */
    tolerance: number;
}

/** Type guard for {@link FitOptions}. */
export function isFitOptions(value: unknown): value is FitOptions {
    return typeof value === 'object' && value !== null && ('points' in value && 'tolerance' in value);
}

/**
 * A `Generator.createCamera` request.
 */
export interface GeneratorCameraCreateOptions {
    /**
     * The scene dimension.
     */
    dimension: SceneKind;
    /**
     * The `kind` value.
     */
    kind?: Camera3dKind | null;
}

/** Type guard for {@link GeneratorCameraCreateOptions}. */
export function isGeneratorCameraCreateOptions(value: unknown): value is GeneratorCameraCreateOptions {
    return typeof value === 'object' && value !== null && ('dimension' in value);
}

/**
 * Configure generator context paths and metadata.
 */
export interface GeneratorContextOptions {
    /**
     * The script base identifier.
     */
    baseName?: string | null;
    /**
     * The mapset root directory.
     */
    mapsetPath?: string | null;
    /**
     * Whether the effect is marked multithreaded.
     */
    multithreaded?: boolean | null;
    /**
     * The script name.
     */
    name?: string | null;
    /**
     * The project root directory.
     */
    projectPath?: string | null;
    /**
     * Optionally reseed the deterministic RNG.
     */
    randomSeed?: number | null;
    /**
     * The storyboard folder name.
     */
    storyboardFolder?: string | null;
}

/** Type guard for {@link GeneratorContextOptions}. */
export function isGeneratorContextOptions(value: unknown): value is GeneratorContextOptions {
    return typeof value === 'object' && value !== null && ('baseName' in value || 'mapsetPath' in value || 'multithreaded' in value || 'name' in value || 'projectPath' in value || 'randomSeed' in value || 'storyboardFolder' in value);
}

/**
 * A `Generator.createGroup` request.
 */
export interface GeneratorGroupOptions {
    /**
     * The parent layer or group handle.
     */
    parent: LayerHandle;
}

/** Type guard for {@link GeneratorGroupOptions}. */
export function isGeneratorGroupOptions(value: unknown): value is GeneratorGroupOptions {
    return typeof value === 'object' && value !== null && ('parent' in value);
}

/**
 * A `Generator.createNode` request.
 */
export interface GeneratorNodeCreateOptions {
    /**
     * The scene dimension.
     */
    dimension: SceneKind;
    /**
     * The `layer` value.
     */
    layer?: OsbLayer | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
}

/** Type guard for {@link GeneratorNodeCreateOptions}. */
export function isGeneratorNodeCreateOptions(value: unknown): value is GeneratorNodeCreateOptions {
    return typeof value === 'object' && value !== null && ('dimension' in value);
}

/**
 * A `Generator.createSprite` request.
 */
export interface GeneratorSpriteCreateOptions {
    /**
     * Whether the sprite composites additively.
     */
    additive?: boolean | null;
    /**
     * The scene dimension.
     */
    dimension: SceneKind;
    /**
     * The `origin` value.
     */
    origin?: OsbOrigin | null;
    /**
     * The 3D anchor origin id (used for `scene3d`).
     */
    origin3d?: number | null;
    /**
     * The sprite texture path.
     */
    texturePath: string;
}

/** Type guard for {@link GeneratorSpriteCreateOptions}. */
export function isGeneratorSpriteCreateOptions(value: unknown): value is GeneratorSpriteCreateOptions {
    return typeof value === 'object' && value !== null && ('dimension' in value && 'texturePath' in value);
}

/**
 * An FFT request against the runtime's loaded audio.
 */
export interface GetFftOptions {
    /**
     * A normalization cut-off fraction in `0..=1`.
     */
    cutoff?: number | null;
    /**
     * The `easing` value.
     */
    easing?: Easing | null;
    /**
     * Number of raw FFT floating-point values (default 1024).
     */
    floatingPointValues?: number | null;
    /**
     * A frequency cut-off in hertz (enables advanced spectrum sampling).
     */
    frequencyCutoff?: number | null;
    /**
     * Output length multiplier (source default 10 for advanced sampling).
     */
    lengthMultiplier?: number | null;
    /**
     * Number of frequency bins.
     */
    magnitudes: number;
    /**
     * Optional audio path (relative to the mapset root) to sample instead of
     * the loaded audio.
     */
    path?: string | null;
    /**
     * Whether to duplicate each bin into separate channel values.
     */
    splitChannels?: boolean | null;
    /**
     * Spectrum stretch factor (1.0 by default).
     */
    stretch?: number | null;
    /**
     * Sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link GetFftOptions}. */
export function isGetFftOptions(value: unknown): value is GetFftOptions {
    return typeof value === 'object' && value !== null && ('magnitudes' in value && 'time' in value);
}

/**
 * The anchor offset for an origin.
 */
export interface GetOriginVectorOptions {
    /**
     * The sprite height.
     */
    height: number;
    /**
     * The sprite anchor origin.
     */
    origin: OsbOrigin;
    /**
     * The sprite width.
     */
    width: number;
}

/** Type guard for {@link GetOriginVectorOptions}. */
export function isGetOriginVectorOptions(value: unknown): value is GetOriginVectorOptions {
    return typeof value === 'object' && value !== null && ('height' in value && 'origin' in value && 'width' in value);
}

/**
 * Record a depth index on a group.
 */
export interface GroupAddIndexOptions {
    /**
     * The index to record.
     */
    index: number;
}

/** Type guard for {@link GroupAddIndexOptions}. */
export function isGroupAddIndexOptions(value: unknown): value is GroupAddIndexOptions {
    return typeof value === 'object' && value !== null && ('index' in value);
}

/**
 * Check whether a group's sampled bounds intersect the screen.
 */
export interface GroupBoundsOptions {
    /**
     * The `bounds` value.
     */
    bounds?: Box2 | null;
    /**
     * The `originOffset` value.
     */
    originOffset?: Vector2 | null;
    /**
     * The group bitmap size in pixels.
     */
    size: Vector2;
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link GroupBoundsOptions}. */
export function isGroupBoundsOptions(value: unknown): value is GroupBoundsOptions {
    return typeof value === 'object' && value !== null && ('size' in value && 'time' in value);
}

/**
 * Move a group to another osu! layer (`ChangePosition`).
 */
export interface GroupChangePositionOptions {
    /**
     * The destination osu! layer.
     */
    osbLayer: OsbLayer;
}

/** Type guard for {@link GroupChangePositionOptions}. */
export function isGroupChangePositionOptions(value: unknown): value is GroupChangePositionOptions {
    return typeof value === 'object' && value !== null && ('osbLayer' in value);
}

/**
 * Clear commands of one kind on a group, optionally within a time range.
 */
export interface GroupClearCommandsOptions {
    /**
     * Split/trim overlapping commands at the cut boundaries (default `true`).
     */
    cleanCut?: boolean | null;
    /**
     * The range start in milliseconds (unbounded when omitted).
     */
    fromTime?: number | null;
    /**
     * The command kind to clear.
     */
    kind: StoryboardCommandKind;
    /**
     * The range end in milliseconds (unbounded when omitted).
     */
    toTime?: number | null;
}

/** Type guard for {@link GroupClearCommandsOptions}. */
export function isGroupClearCommandsOptions(value: unknown): value is GroupClearCommandsOptions {
    return typeof value === 'object' && value !== null && ('kind' in value);
}

/**
 * Clear all commands on a group, optionally within a time range.
 */
export interface GroupClearOptions {
    /**
     * Split/trim overlapping commands at the cut boundaries (default `true`).
     */
    cleanCut?: boolean | null;
    /**
     * The range start in milliseconds (unbounded when omitted).
     */
    fromTime?: number | null;
    /**
     * The range end in milliseconds (unbounded when omitted).
     */
    toTime?: number | null;
}

/** Type guard for {@link GroupClearOptions}. */
export function isGroupClearOptions(value: unknown): value is GroupClearOptions {
    return typeof value === 'object' && value !== null && ('cleanCut' in value || 'fromTime' in value || 'toTime' in value);
}

/**
 * Append a transform command to a group.
 */
export interface GroupCommandOptions {
    /**
     * An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
     */
    cubicBezier?: number[] | null;
    /**
     * The easing function.
     */
    easing: Easing;
    /**
     * The end value (scalar, point or color).
     */
    end?: unknown;
    /**
     * The command end time in milliseconds.
     */
    endTime: number;
    /**
     * The `endValue` value.
     */
    endValue?: CommandValue | null;
    /**
     * The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
     * `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
     * `flipV`, `additive`).
     */
    kind: string;
    /**
     * The `parameter` value.
     */
    parameter?: ParameterType | null;
    /**
     * The start value (scalar, point or color).
     */
    start?: unknown;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
    /**
     * The `startValue` value.
     */
    startValue?: CommandValue | null;
}

/** Type guard for {@link GroupCommandOptions}. */
export function isGroupCommandOptions(value: unknown): value is GroupCommandOptions {
    return typeof value === 'object' && value !== null && ('easing' in value && 'endTime' in value && 'kind' in value && 'startTime' in value);
}

/**
 * Update a group's initial transform state.
 */
export interface GroupInitialStateOptions {
    /**
     * The new initial additive flag.
     */
    additive?: boolean | null;
    /**
     * The `anchor` value.
     */
    anchor?: Vector2 | null;
    /**
     * The `color` value.
     */
    color?: Color4 | null;
    /**
     * The new initial horizontal-flip flag.
     */
    flipH?: boolean | null;
    /**
     * The new initial vertical-flip flag.
     */
    flipV?: boolean | null;
    /**
     * The new initial opacity in `0..=1`.
     */
    opacity?: number | null;
    /**
     * The `position` value.
     */
    position?: Vector2 | null;
    /**
     * The new initial rotation in radians.
     */
    rotation?: number | null;
    /**
     * The `scale` value.
     */
    scale?: Vector2 | null;
}

/** Type guard for {@link GroupInitialStateOptions}. */
export function isGroupInitialStateOptions(value: unknown): value is GroupInitialStateOptions {
    return typeof value === 'object' && value !== null && ('additive' in value || 'anchor' in value || 'color' in value || 'flipH' in value || 'flipV' in value || 'opacity' in value || 'position' in value || 'rotation' in value || 'scale' in value);
}

/**
 * Set a group's reverse-depth flag.
 */
export interface GroupReverseDepthOptions {
    /**
     * Whether children are emitted in reverse order.
     */
    value: boolean;
}

/** Type guard for {@link GroupReverseDepthOptions}. */
export function isGroupReverseDepthOptions(value: unknown): value is GroupReverseDepthOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Sample a group's transform at a time.
 */
export interface GroupTimeOptions {
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link GroupTimeOptions}. */
export function isGroupTimeOptions(value: unknown): value is GroupTimeOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * A motion-graphics helper call: a helper `name` plus its input.
 */
export interface HelperOptions {
    /**
     * The helper's input (a keyframe channel, a command list, or its parameters).
     */
    input?: unknown;
    /**
     * The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     */
    name: string;
}

/** Type guard for {@link HelperOptions}. */
export function isHelperOptions(value: unknown): value is HelperOptions {
    return typeof value === 'object' && value !== null && ('name' in value);
}

/**
 * An image processing request: read `path`, apply `options`, write `output`.
 */
export interface ImageProcessOptions {
    /**
     * The processing options.
     */
    options: ImageOptions;
    /**
     * The output file path (its extension selects the format).
     */
    output: string;
    /**
     * The input file path.
     */
    path: string;
}

/** Type guard for {@link ImageProcessOptions}. */
export function isImageProcessOptions(value: unknown): value is ImageProcessOptions {
    return typeof value === 'object' && value !== null && ('options' in value && 'output' in value && 'path' in value);
}

/**
 * Whether a rotated sprite's bounding box intersects the widescreen
 * storyboard area.
 */
export interface InScreenBoundsOptions {
    /**
     * The anchor offset (from `GetOriginVector`).
     */
    origin: Vector2;
    /**
     * The sprite centre position.
     */
    position: Vector2;
    /**
     * The rotation in radians.
     */
    rotation: number;
    /**
     * The sprite size.
     */
    size: Vector2;
}

/** Type guard for {@link InScreenBoundsOptions}. */
export function isInScreenBoundsOptions(value: unknown): value is InScreenBoundsOptions {
    return typeof value === 'object' && value !== null && ('origin' in value && 'position' in value && 'rotation' in value && 'size' in value);
}

/**
 * A keyframe helper's typed input (channel/command transforms and constructors).
 */
export interface KeyframeOptions {
    /**
     * The merge/blend amount.
     */
    amount?: number | null;
    /**
     * The pulse amplitude.
     */
    amplitude?: number | null;
    /**
     * The channel axis (`x`, `y` or `z`).
     */
    axis?: string | null;
    /**
     * The pulse base value.
     */
    base?: number | null;
    /**
     * The alignment beat duration.
     */
    beat?: number | null;
    /**
     * A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
     */
    channel?: unknown;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The repeat/resample/scatter count.
     */
    count?: number | null;
    /**
     * The simplification decimal precision.
     */
    decimals?: number | null;
    /**
     * The offset delta.
     */
    delta?: number | null;
    /**
     * A delta channel for offsetKeyframes.
     */
    deltaChannel?: unknown;
    /**
     * The pulse duration.
     */
    duration?: number | null;
    /**
     * The `easing` value.
     */
    easing?: Easing | null;
    /**
     * The range end time.
     */
    end?: number | null;
    /**
     * The scaling factor.
     */
    factor?: number | null;
    /**
     * The pulse frequency.
     */
    frequency?: number | null;
    /**
     * The stagger index.
     */
    index?: number | null;
    /**
     * The `kind` value.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The maximum randomization value (number or vec3 array depending on op).
     */
    max?: unknown;
    /**
     * The minimum randomization value (number or vec3 array depending on op).
     */
    min?: unknown;
    /**
     * The flatten mode (`mean`, `first`, `last` or `value`).
     */
    mode?: string | null;
    /**
     * The alignment offset.
     */
    offset?: number | null;
    /**
     * A second channel for mergeKeyframes.
     */
    other?: unknown;
    /**
     * The pulse phase.
     */
    phase?: number | null;
    /**
     * Whether repeats ping-pong.
     */
    pingPong?: boolean | null;
    /**
     * The mirror pivot value.
     */
    pivot?: number | null;
    /**
     * The easing sample count.
     */
    samples?: number | null;
    /**
     * The deterministic randomization seed.
     */
    seed?: number | null;
    /**
     * The scatter spread.
     */
    spread?: number | null;
    /**
     * The range start time.
     */
    start?: number | null;
    /**
     * The time/randomization step.
     */
    step?: number | null;
    /**
     * The alignment subdivision.
     */
    subdivision?: number | null;
    /**
     * The simplification tolerance.
     */
    tolerance?: number | null;
    /**
     * The flatten value when `mode` is `value`.
     */
    value?: number | null;
    /**
     * The smoothing window size.
     */
    window?: number | null;
}

/** Type guard for {@link KeyframeOptions}. */
export function isKeyframeOptions(value: unknown): value is KeyframeOptions {
    return typeof value === 'object' && value !== null && ('amount' in value || 'amplitude' in value || 'axis' in value || 'base' in value || 'beat' in value || 'channel' in value || 'commands' in value || 'count' in value || 'decimals' in value || 'delta' in value || 'deltaChannel' in value || 'duration' in value || 'easing' in value || 'end' in value || 'factor' in value || 'frequency' in value || 'index' in value || 'kind' in value || 'max' in value || 'min' in value || 'mode' in value || 'offset' in value || 'other' in value || 'phase' in value || 'pingPong' in value || 'pivot' in value || 'samples' in value || 'seed' in value || 'spread' in value || 'start' in value || 'step' in value || 'subdivision' in value || 'tolerance' in value || 'value' in value || 'window' in value);
}

/**
 * Create or resolve a layer by name.
 */
export interface LayerHandleOptions {
    /**
     * The layer name.
     */
    name: string;
    /**
     * The `osbLayer` value.
     */
    osbLayer?: OsbLayer | null;
}

/** Type guard for {@link LayerHandleOptions}. */
export function isLayerHandleOptions(value: unknown): value is LayerHandleOptions {
    return typeof value === 'object' && value !== null && ('name' in value);
}

/**
 * A `Line2d.create` request.
 */
export interface Line2dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * The `origin` value.
     */
    origin?: OsbOrigin | null;
    /**
     * The line texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Line2dCreateOptions}. */
export function isLine2dCreateOptions(value: unknown): value is Line2dCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * A `Line3d.create` request.
 */
export interface Line3dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * The line anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The line texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Line3dCreateOptions}. */
export function isLine3dCreateOptions(value: unknown): value is Line3dCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * A `Line3d.createEx` request (extended line with separate start/end thickness).
 */
export interface Line3dExCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * Cap overlap distance.
     */
    capOverlap?: number | null;
    /**
     * Optional cap texture path.
     */
    capSprite?: string | null;
    /**
     * Minimum visible edge height.
     */
    edgeOverlap?: number | null;
    /**
     * Optional edge texture path.
     */
    edgeSprite?: string | null;
    /**
     * Whether the end cap is enabled.
     */
    enableEndCap?: boolean | null;
    /**
     * Whether the start cap is enabled.
     */
    enableStartCap?: boolean | null;
    /**
     * Initial end thickness multiplier.
     */
    endThickness?: number | null;
    /**
     * Whether caps rotate with the line direction.
     */
    orientedCaps?: boolean | null;
    /**
     * The line anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * Initial start thickness multiplier.
     */
    startThickness?: number | null;
    /**
     * The body texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Line3dExCreateOptions}. */
export function isLine3dExCreateOptions(value: unknown): value is Line3dExCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * A line-segment intersection request.
 */
export interface LineIntersectOptions {
    /**
     * The first segment's start.
     */
    a1: Vector2;
    /**
     * The first segment's end.
     */
    a2: Vector2;
    /**
     * The second segment's start.
     */
    b1: Vector2;
    /**
     * The second segment's end.
     */
    b2: Vector2;
}

/** Type guard for {@link LineIntersectOptions}. */
export function isLineIntersectOptions(value: unknown): value is LineIntersectOptions {
    return typeof value === 'object' && value !== null && ('a1' in value && 'a2' in value && 'b1' in value && 'b2' in value);
}

/**
 * A `Loop.detect` request.
 */
export interface LoopDetectOptions {
    /**
     * Maximum candidate period.
     */
    maxPeriod: number;
    /**
     * Minimum candidate period.
     */
    minPeriod: number;
    /**
     * The sampled signal.
     */
    samples: LoopSampleInput[];
    /**
     * Maximum allowed mismatch.
     */
    tolerance: number;
}

/** Type guard for {@link LoopDetectOptions}. */
export function isLoopDetectOptions(value: unknown): value is LoopDetectOptions {
    return typeof value === 'object' && value !== null && ('maxPeriod' in value && 'minPeriod' in value && 'samples' in value && 'tolerance' in value);
}

/**
 * A stateless math operation: a function name plus its positional arguments.
 */
export interface MathOptions {
    /**
     * The positional arguments (numbers, vectors, matrices, quaternions, ...).
     */
    args?: unknown[];
    /**
     * The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
     */
    name: string;
}

/** Type guard for {@link MathOptions}. */
export function isMathOptions(value: unknown): value is MathOptions {
    return typeof value === 'object' && value !== null && ('name' in value);
}

/**
 * A `Mesh2d.create` request.
 */
export interface Mesh2dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The `origin` value.
     */
    origin?: OsbOrigin | null;
    /**
     * The default texture path.
     */
    texturePath?: string | null;
}

/** Type guard for {@link Mesh2dCreateOptions}. */
export function isMesh2dCreateOptions(value: unknown): value is Mesh2dCreateOptions {
    return typeof value === 'object' && value !== null && ('bitmapSize' in value || 'name' in value || 'origin' in value || 'texturePath' in value);
}

/**
 * A `Mesh3d.create` request.
 */
export interface Mesh3dCreateOptions {
    /**
     * A label for debugging.
     */
    name?: string | null;
}

/** Type guard for {@link Mesh3dCreateOptions}. */
export function isMesh3dCreateOptions(value: unknown): value is Mesh3dCreateOptions {
    return typeof value === 'object' && value !== null && ('name' in value);
}

/**
 * A `Node2d.addChild` request.
 */
export interface Node2dAddChildOptions {
    /**
     * The child to append.
     */
    child: Node2dInput;
    /**
     * The node to update.
     */
    node: Node2dInput;
}

/** Type guard for {@link Node2dAddChildOptions}. */
export function isNode2dAddChildOptions(value: unknown): value is Node2dAddChildOptions {
    return typeof value === 'object' && value !== null && ('child' in value && 'node' in value);
}

/**
 * A `Node2d.create` request.
 */
export interface Node2dCreateOptions {
    /**
     * The `layer` value.
     */
    layer?: OsbLayer | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
}

/** Type guard for {@link Node2dCreateOptions}. */
export function isNode2dCreateOptions(value: unknown): value is Node2dCreateOptions {
    return typeof value === 'object' && value !== null && ('layer' in value || 'name' in value);
}

/**
 * A `Node2d.timeRange` request.
 */
export interface Node2dTimeRangeOptions {
    /**
     * The node to inspect.
     */
    node: Node2dInput;
}

/** Type guard for {@link Node2dTimeRangeOptions}. */
export function isNode2dTimeRangeOptions(value: unknown): value is Node2dTimeRangeOptions {
    return typeof value === 'object' && value !== null && ('node' in value);
}

/**
 * A `Node3d.addChild` request.
 */
export interface Node3dAddChildOptions {
    /**
     * The child to append.
     */
    child: Node3dInput;
    /**
     * The node to update.
     */
    node: Node3dInput;
}

/** Type guard for {@link Node3dAddChildOptions}. */
export function isNode3dAddChildOptions(value: unknown): value is Node3dAddChildOptions {
    return typeof value === 'object' && value !== null && ('child' in value && 'node' in value);
}

/**
 * A `Node3d.create` request: an empty group node.
 */
export interface Node3dCreateOptions {
    /**
     * The `layer` value.
     */
    layer?: OsbLayer | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
}

/** Type guard for {@link Node3dCreateOptions}. */
export function isNode3dCreateOptions(value: unknown): value is Node3dCreateOptions {
    return typeof value === 'object' && value !== null && ('layer' in value || 'name' in value);
}

/**
 * A `Node3d.timeRange` request.
 */
export interface Node3dTimeRangeOptions {
    /**
     * The node to inspect.
     */
    node: Node3dInput;
}

/** Type guard for {@link Node3dTimeRangeOptions}. */
export function isNode3dTimeRangeOptions(value: unknown): value is Node3dTimeRangeOptions {
    return typeof value === 'object' && value !== null && ('node' in value);
}

/**
 * A request to sample a 2D node.
 */
export interface Object2dStateOptions {
    /**
     * The node to sample.
     */
    node: Node2dInput;
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Object2dStateOptions}. */
export function isObject2dStateOptions(value: unknown): value is Object2dStateOptions {
    return typeof value === 'object' && value !== null && ('node' in value && 'time' in value);
}

/**
 * An `Object3d.rotationFlip` request: optionally negates a state's rotation.
 */
export interface Object3dRotationFlipOptions {
    /**
     * Whether to negate the rotation.
     */
    flip?: boolean | null;
    /**
     * The state to update.
     */
    state: Object3dState;
}

/** Type guard for {@link Object3dRotationFlipOptions}. */
export function isObject3dRotationFlipOptions(value: unknown): value is Object3dRotationFlipOptions {
    return typeof value === 'object' && value !== null && ('state' in value);
}

/**
 * A request to sample a 3D node.
 */
export interface Object3dStateOptions {
    /**
     * The node to sample.
     */
    node: Node3dInput;
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Object3dStateOptions}. */
export function isObject3dStateOptions(value: unknown): value is Object3dStateOptions {
    return typeof value === 'object' && value !== null && ('node' in value && 'time' in value);
}

/**
 * An `.osu` optimization request.
 */
export interface OptimizeOsuOptions {
    /**
     * The `.osu` beatmap text.
     */
    text: string;
}

/** Type guard for {@link OptimizeOsuOptions}. */
export function isOptimizeOsuOptions(value: unknown): value is OptimizeOsuOptions {
    return typeof value === 'object' && value !== null && ('text' in value);
}

/**
 * An `.osb` optimization request.
 */
export interface OptimizeOptions {
    /**
     * The `exportSettings` value.
     */
    exportSettings?: ExportSettingsInput | null;
    /**
     * The optimization options.
     */
    options: OptimizeOptionsInput;
    /**
     * The `.osb` storyboard text.
     */
    text: string;
}

/** Type guard for {@link OptimizeOptions}. */
export function isOptimizeOptions(value: unknown): value is OptimizeOptions {
    return typeof value === 'object' && value !== null && ('options' in value && 'text' in value);
}

/**
 * A live-model optimization/export request.
 */
export interface OptimizeStoryboardOptions {
    /**
     * The `exportSettings` value.
     */
    exportSettings?: ExportSettingsInput | null;
    /**
     * The optimization options.
     */
    options: OptimizeOptionsInput;
    /**
     * The storyboard model (`Generator.storyboard` shape).
     */
    storyboard: Storyboard;
}

/** Type guard for {@link OptimizeStoryboardOptions}. */
export function isOptimizeStoryboardOptions(value: unknown): value is OptimizeStoryboardOptions {
    return typeof value === 'object' && value !== null && ('options' in value && 'storyboard' in value);
}

/**
 * An `Orientation.resolve` request.
 */
export interface OrientationResolveOptions {
    /**
     * The projected sprite context.
     */
    context: ProjectionContextInput;
    /**
     * The orientation algorithm.
     */
    orientation: SpriteOrientationInput;
}

/** Type guard for {@link OrientationResolveOptions}. */
export function isOrientationResolveOptions(value: unknown): value is OrientationResolveOptions {
    return typeof value === 'object' && value !== null && ('context' in value && 'orientation' in value);
}

/**
 * An origin helper's typed input.
 */
export interface OriginHelperOptions {
    /**
     * The `anchor` value.
     */
    anchor?: Vector3 | null;
    /**
     * The image height.
     */
    height?: number | null;
    /**
     * The `origin` value.
     */
    origin?: OsbOrigin | null;
    /**
     * The `originOffset` value.
     */
    originOffset?: Vector2 | null;
    /**
     * The `position` value.
     */
    position?: Vector2 | null;
    /**
     * The rotation in radians for inScreenBounds.
     */
    rotation?: number | null;
    /**
     * The `size` value.
     */
    size?: Vector2 | null;
    /**
     * The image width.
     */
    width?: number | null;
}

/** Type guard for {@link OriginHelperOptions}. */
export function isOriginHelperOptions(value: unknown): value is OriginHelperOptions {
    return typeof value === 'object' && value !== null && ('anchor' in value || 'height' in value || 'origin' in value || 'originOffset' in value || 'position' in value || 'rotation' in value || 'size' in value || 'width' in value);
}

/**
 * An `.osz` export request.
 */
export interface OszExportOptions {
    /**
     * The files to pack (they are stored under their base names).
     */
    files: string[];
    /**
     * The output `.osz` path.
     */
    output: string;
}

/** Type guard for {@link OszExportOptions}. */
export function isOszExportOptions(value: unknown): value is OszExportOptions {
    return typeof value === 'object' && value !== null && ('files' in value && 'output' in value);
}

/**
 * An `.osz` import request.
 */
export interface OszImportOptions {
    /**
     * The directory to extract into.
     */
    outputDir: string;
    /**
     * The `.osz` path.
     */
    path: string;
}

/** Type guard for {@link OszImportOptions}. */
export function isOszImportOptions(value: unknown): value is OszImportOptions {
    return typeof value === 'object' && value !== null && ('outputDir' in value && 'path' in value);
}

/**
 * A binary STL/GLB parsing request.
 */
export interface ParseBytesOptions {
    /**
     * The file bytes.
     */
    bytes: number[];
    /**
     * Parsing/material options.
     */
    parseOptions?: ObjParseOptionsInput;
}

/** Type guard for {@link ParseBytesOptions}. */
export function isParseBytesOptions(value: unknown): value is ParseBytesOptions {
    return typeof value === 'object' && value !== null && ('bytes' in value);
}

/**
 * A text-based OBJ parsing request.
 */
export interface ParseObjOptions {
    /**
     * Parsing/material options.
     */
    parseOptions?: ObjParseOptionsInput;
    /**
     * The OBJ text.
     */
    text: string;
}

/** Type guard for {@link ParseObjOptions}. */
export function isParseObjOptions(value: unknown): value is ParseObjOptions {
    return typeof value === 'object' && value !== null && ('text' in value);
}

/**
 * A request carrying a single file path.
 */
export interface PathOptions {
    /**
     * The input file path.
     */
    path: string;
}

/** Type guard for {@link PathOptions}. */
export function isPathOptions(value: unknown): value is PathOptions {
    return typeof value === 'object' && value !== null && ('path' in value);
}

/**
 * An integer random request (`min..max` with an exclusive upper bound).
 */
export interface RandomIntOptions {
    /**
     * The exclusive upper bound.
     */
    max: number;
    /**
     * The inclusive lower bound.
     */
    min: number;
}

/** Type guard for {@link RandomIntOptions}. */
export function isRandomIntOptions(value: unknown): value is RandomIntOptions {
    return typeof value === 'object' && value !== null && ('max' in value && 'min' in value);
}

/**
 * A deterministic random request.
 */
export interface RandomOptions {
    /**
     * The exclusive upper bound.
     */
    max: number;
    /**
     * The inclusive lower bound.
     */
    min: number;
}

/** Type guard for {@link RandomOptions}. */
export function isRandomOptions(value: unknown): value is RandomOptions {
    return typeof value === 'object' && value !== null && ('max' in value && 'min' in value);
}

/**
 * Set the deterministic RNG seed.
 */
export interface RandomSeedOptions {
    /**
     * The new RNG seed.
     */
    seed: number;
}

/** Type guard for {@link RandomSeedOptions}. */
export function isRandomSeedOptions(value: unknown): value is RandomSeedOptions {
    return typeof value === 'object' && value !== null && ('seed' in value);
}

/**
 * A shape-rendering request: a canvas, a background and a shape list.
 */
export interface RenderShapesOptions {
    /**
     * The `background` value.
     */
    background?: RgbaColor | null;
    /**
     * The canvas height in pixels.
     */
    height: number;
    /**
     * The output file path (its extension selects the format).
     */
    output: string;
    /**
     * The shapes to draw, in order.
     */
    shapes: Shape[];
    /**
     * Render at `n`x and downsample for anti-aliasing (default `1`).
     */
    supersample?: number | null;
    /**
     * The canvas width in pixels.
     */
    width: number;
}

/** Type guard for {@link RenderShapesOptions}. */
export function isRenderShapesOptions(value: unknown): value is RenderShapesOptions {
    return typeof value === 'object' && value !== null && ('height' in value && 'output' in value && 'shapes' in value && 'width' in value);
}

/**
 * Set a sample's excluded flag.
 */
export interface SampleExcludeOptions {
    /**
     * Whether the sample is excluded from output.
     */
    exclude: boolean;
}

/** Type guard for {@link SampleExcludeOptions}. */
export function isSampleExcludeOptions(value: unknown): value is SampleExcludeOptions {
    return typeof value === 'object' && value !== null && ('exclude' in value);
}

/**
 * Write one sample to its `.osb` text line with writer settings.
 */
export interface SampleWriteOsbOptions {
    /**
     * The `exportSettings` value.
     */
    exportSettings?: ExportSettingsInput | null;
}

/** Type guard for {@link SampleWriteOsbOptions}. */
export function isSampleWriteOsbOptions(value: unknown): value is SampleWriteOsbOptions {
    return typeof value === 'object' && value !== null && ('exportSettings' in value);
}

/**
 * A `Scene2d.addChild` request: append a node to a scene's root.
 */
export interface Scene2dAddChildOptions {
    /**
     * The node to append.
     */
    child: Node2dInput;
    /**
     * The scene to update.
     */
    scene: Scene2dInput;
}

/** Type guard for {@link Scene2dAddChildOptions}. */
export function isScene2dAddChildOptions(value: unknown): value is Scene2dAddChildOptions {
    return typeof value === 'object' && value !== null && ('child' in value && 'scene' in value);
}

/**
 * A `Scene2d.createNode` request: an empty group node.
 */
export interface Scene2dCreateNodeOptions {
    /**
     * The `layer` value.
     */
    layer?: OsbLayer | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
}

/** Type guard for {@link Scene2dCreateNodeOptions}. */
export function isScene2dCreateNodeOptions(value: unknown): value is Scene2dCreateNodeOptions {
    return typeof value === 'object' && value !== null && ('layer' in value || 'name' in value);
}

/**
 * A `Scene2d.createSprite` request: a sprite leaf.
 */
export interface Scene2dCreateSpriteOptions {
    /**
     * Whether the sprite composites additively.
     */
    additive?: boolean | null;
    /**
     * The sprite anchor origin.
     */
    origin: OsbOrigin;
    /**
     * The texture path (relative to the mapset).
     */
    texturePath: string;
}

/** Type guard for {@link Scene2dCreateSpriteOptions}. */
export function isScene2dCreateSpriteOptions(value: unknown): value is Scene2dCreateSpriteOptions {
    return typeof value === 'object' && value !== null && ('origin' in value && 'texturePath' in value);
}

/**
 * A `Scene2d.generate` request: a plain 2D scene.
 */
export interface Scene2dGenerateOptions {
    /**
     * The 2D scene.
     */
    input: Scene2dInput;
}

/** Type guard for {@link Scene2dGenerateOptions}. */
export function isScene2dGenerateOptions(value: unknown): value is Scene2dGenerateOptions {
    return typeof value === 'object' && value !== null && ('input' in value);
}

/**
 * A `Scene2d.timeRange` request: read a scene's keyframed span.
 */
export interface Scene2dTimeRangeOptions {
    /**
     * The scene to inspect.
     */
    scene: Scene2dInput;
}

/** Type guard for {@link Scene2dTimeRangeOptions}. */
export function isScene2dTimeRangeOptions(value: unknown): value is Scene2dTimeRangeOptions {
    return typeof value === 'object' && value !== null && ('scene' in value);
}

/**
 * A `Scene3d.addChild` request: append a node to a scene's root list.
 */
export interface Scene3dAddChildOptions {
    /**
     * The node to append.
     */
    child: Node3dInput;
    /**
     * The scene to update.
     */
    scene: Scene3dInput;
}

/** Type guard for {@link Scene3dAddChildOptions}. */
export function isScene3dAddChildOptions(value: unknown): value is Scene3dAddChildOptions {
    return typeof value === 'object' && value !== null && ('child' in value && 'scene' in value);
}

/**
 * A `Scene3d.createSprite` request: a sprite node.
 */
export interface Scene3dCreateSpriteOptions {
    /**
     * Whether the sprite composites additively.
     */
    additive?: boolean | null;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The sprite texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Scene3dCreateSpriteOptions}. */
export function isScene3dCreateSpriteOptions(value: unknown): value is Scene3dCreateSpriteOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * A `Scene3d.generate` request: a plain 3D scene.
 */
export interface Scene3dGenerateOptions {
    /**
     * The 3D scene.
     */
    input: Scene3dInput;
}

/** Type guard for {@link Scene3dGenerateOptions}. */
export function isScene3dGenerateOptions(value: unknown): value is Scene3dGenerateOptions {
    return typeof value === 'object' && value !== null && ('input' in value);
}

/**
 * A `Scene3d.timeRange` request: read a scene's keyframed span.
 */
export interface Scene3dTimeRangeOptions {
    /**
     * The scene to inspect.
     */
    scene: Scene3dInput;
}

/** Type guard for {@link Scene3dTimeRangeOptions}. */
export function isScene3dTimeRangeOptions(value: unknown): value is Scene3dTimeRangeOptions {
    return typeof value === 'object' && value !== null && ('scene' in value);
}

/**
 * A `Generator.createScene` request: the scene dimension.
 */
export interface SceneCreateOptions {
    /**
     * The dimension of the empty scene.
     */
    kind: SceneKind;
}

/** Type guard for {@link SceneCreateOptions}. */
export function isSceneCreateOptions(value: unknown): value is SceneCreateOptions {
    return typeof value === 'object' && value !== null && ('kind' in value);
}

/**
 * A `Generator.generateScene` request: the scene to bake.
 */
export interface SceneGenerateOptions {
    /**
     * The 2D or 3D scene.
     */
    scene: SceneInput;
}

/** Type guard for {@link SceneGenerateOptions}. */
export function isSceneGenerateOptions(value: unknown): value is SceneGenerateOptions {
    return typeof value === 'object' && value !== null && ('scene' in value);
}

/**
 * A Douglas-Peucker simplification request.
 */
export interface SimplifyOptions {
    /**
     * The polyline to simplify.
     */
    points: Vector2[];
    /**
     * The maximum deviation to allow.
     */
    tolerance: number;
}

/** Type guard for {@link SimplifyOptions}. */
export function isSimplifyOptions(value: unknown): value is SimplifyOptions {
    return typeof value === 'object' && value !== null && ('points' in value && 'tolerance' in value);
}

/**
 * A `Sprite3d.create` request.
 */
export interface Sprite3dCreateOptions {
    /**
     * Whether the sprite composites additively.
     */
    additive?: boolean | null;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The sprite texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Sprite3dCreateOptions}. */
export function isSprite3dCreateOptions(value: unknown): value is Sprite3dCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * An instance screen-bounds query.
 */
export interface SpriteBoundsOptions {
    /**
     * The `bounds` value.
     */
    bounds?: Box2 | null;
    /**
     * The `originOffset` value.
     */
    originOffset?: Vector2 | null;
    /**
     * The sprite's bitmap size in pixels.
     */
    size: Vector2;
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link SpriteBoundsOptions}. */
export function isSpriteBoundsOptions(value: unknown): value is SpriteBoundsOptions {
    return typeof value === 'object' && value !== null && ('size' in value && 'time' in value);
}

/**
 * Clear commands of one kind on a sprite, optionally within a time range.
 */
export interface SpriteClearCommandsOptions {
    /**
     * Split/trim overlapping commands at the cut boundaries (default `true`).
     */
    cleanCut?: boolean | null;
    /**
     * The range start in milliseconds (unbounded when omitted).
     */
    fromTime?: number | null;
    /**
     * The command kind to clear.
     */
    kind: StoryboardCommandKind;
    /**
     * The range end in milliseconds (unbounded when omitted).
     */
    toTime?: number | null;
}

/** Type guard for {@link SpriteClearCommandsOptions}. */
export function isSpriteClearCommandsOptions(value: unknown): value is SpriteClearCommandsOptions {
    return typeof value === 'object' && value !== null && ('kind' in value);
}

/**
 * Clear all commands on a sprite, optionally within a time range.
 */
export interface SpriteClearOptions {
    /**
     * Split/trim overlapping commands at the cut boundaries (default `true`).
     */
    cleanCut?: boolean | null;
    /**
     * The range start in milliseconds (unbounded when omitted).
     */
    fromTime?: number | null;
    /**
     * The range end in milliseconds (unbounded when omitted).
     */
    toTime?: number | null;
}

/** Type guard for {@link SpriteClearOptions}. */
export function isSpriteClearOptions(value: unknown): value is SpriteClearOptions {
    return typeof value === 'object' && value !== null && ('cleanCut' in value || 'fromTime' in value || 'toTime' in value);
}

/**
 * Set a sprite's excluded flag.
 */
export interface SpriteExcludeOptions {
    /**
     * Whether the sprite is excluded from output.
     */
    exclude: boolean;
}

/** Type guard for {@link SpriteExcludeOptions}. */
export function isSpriteExcludeOptions(value: unknown): value is SpriteExcludeOptions {
    return typeof value === 'object' && value !== null && ('exclude' in value);
}

/**
 * A `Procedural.generate` request.
 */
export interface SpriteGenerateOptions {
    /**
     * The sprite anchor in local `0..1` space.
     */
    anchor: number[];
    /**
     * The source bitmap size.
     */
    bitmapSize: Vector2;
    /**
     * The projected sprite context.
     */
    context: ProjectionContextInput;
    /**
     * The output directory.
     */
    outDir: string;
    /**
     * The subdivision strategy.
     */
    projection: SpriteProjectionInput;
    /**
     * The source sprite path.
     */
    sourcePath: string;
}

/** Type guard for {@link SpriteGenerateOptions}. */
export function isSpriteGenerateOptions(value: unknown): value is SpriteGenerateOptions {
    return typeof value === 'object' && value !== null && ('anchor' in value && 'bitmapSize' in value && 'context' in value && 'outDir' in value && 'projection' in value && 'sourcePath' in value);
}

/**
 * Update a sprite's initial state, name or exclusion flag.
 */
export interface SpriteInitialStateOptions {
    /**
     * The new initial additive flag.
     */
    additive?: boolean | null;
    /**
     * The `color` value.
     */
    color?: Color4 | null;
    /**
     * The new command split threshold.
     */
    commandSplitThreshold?: number | null;
    /**
     * The new excluded flag.
     */
    exclude?: boolean | null;
    /**
     * The new initial horizontal-flip flag.
     */
    flipH?: boolean | null;
    /**
     * The new initial vertical-flip flag.
     */
    flipV?: boolean | null;
    /**
     * The new sprite name.
     */
    name?: string | null;
    /**
     * The new initial opacity in `0..=1`.
     */
    opacity?: number | null;
    /**
     * The `origin` value.
     */
    origin?: OsbOrigin | null;
    /**
     * The `position` value.
     */
    position?: Vector2 | null;
    /**
     * The new initial rotation in radians.
     */
    rotation?: number | null;
    /**
     * The `scale` value.
     */
    scale?: Vector2 | null;
    /**
     * The new texture path.
     */
    texturePath?: string | null;
}

/** Type guard for {@link SpriteInitialStateOptions}. */
export function isSpriteInitialStateOptions(value: unknown): value is SpriteInitialStateOptions {
    return typeof value === 'object' && value !== null && ('additive' in value || 'color' in value || 'commandSplitThreshold' in value || 'exclude' in value || 'flipH' in value || 'flipV' in value || 'name' in value || 'opacity' in value || 'origin' in value || 'position' in value || 'rotation' in value || 'scale' in value || 'texturePath' in value);
}

/**
 * Set a sprite's name.
 */
export interface SpriteNameOptions {
    /**
     * The new sprite name.
     */
    name: string;
}

/** Type guard for {@link SpriteNameOptions}. */
export function isSpriteNameOptions(value: unknown): value is SpriteNameOptions {
    return typeof value === 'object' && value !== null && ('name' in value);
}

/**
 * A sprite handle pair plus a sample time.
 */
export interface SpriteTimeOptions {
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link SpriteTimeOptions}. */
export function isSpriteTimeOptions(value: unknown): value is SpriteTimeOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * Write one sprite to its `.osb` text form with writer settings.
 */
export interface SpriteWriteOsbOptions {
    /**
     * The `exportSettings` value.
     */
    exportSettings?: ExportSettingsInput | null;
}

/** Type guard for {@link SpriteWriteOsbOptions}. */
export function isSpriteWriteOsbOptions(value: unknown): value is SpriteWriteOsbOptions {
    return typeof value === 'object' && value !== null && ('exportSettings' in value);
}

/**
 * Start a loop group.
 */
export interface StartLoopGroupOptions {
    /**
     * The number of iterations.
     */
    count: number;
    /**
     * The loop start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link StartLoopGroupOptions}. */
export function isStartLoopGroupOptions(value: unknown): value is StartLoopGroupOptions {
    return typeof value === 'object' && value !== null && ('count' in value && 'startTime' in value);
}

/**
 * Start a trigger group.
 */
export interface StartTriggerGroupOptions {
    /**
     * The trigger end time in milliseconds.
     */
    endTime: number;
    /**
     * The trigger group index.
     */
    group: number;
    /**
     * The trigger name (matches a hit object).
     */
    name: string;
    /**
     * The trigger start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link StartTriggerGroupOptions}. */
export function isStartTriggerGroupOptions(value: unknown): value is StartTriggerGroupOptions {
    return typeof value === 'object' && value !== null && ('endTime' in value && 'group' in value && 'name' in value && 'startTime' in value);
}

/**
 * A storyboard-to-video export request.
 */
export interface StoryboardVideoOptions {
    /**
     * An optional audio track to mux.
     */
    audioPath?: string | null;
    /**
     * The constant-rate-factor quality (`0`-`51`; lower is better).
     */
    crf?: number | null;
    /**
     * The end time in seconds (defaults to the storyboard's duration).
     */
    end?: number | null;
    /**
     * The frame rate (default `60`).
     */
    fps?: number | null;
    /**
     * The output height in pixels.
     */
    height: number;
    /**
     * The output video path.
     */
    output: string;
    /**
     * The output pixel format (default `yuv420p`).
     */
    pixelFormat?: string | null;
    /**
     * The storyboard playfield width (default `640`).
     */
    resolutionX?: number | null;
    /**
     * The storyboard playfield height (default `480`).
     */
    resolutionY?: number | null;
    /**
     * The directory textures are resolved against.
     */
    resourceDir: string;
    /**
     * The start time in seconds.
     */
    start?: number | null;
    /**
     * The `.osb` storyboard text.
     */
    text: string;
    /**
     * The output width in pixels.
     */
    width: number;
}

/** Type guard for {@link StoryboardVideoOptions}. */
export function isStoryboardVideoOptions(value: unknown): value is StoryboardVideoOptions {
    return typeof value === 'object' && value !== null && ('height' in value && 'output' in value && 'resourceDir' in value && 'text' in value && 'width' in value);
}

/**
 * A polyline stroking request.
 */
export interface StrokeOptions {
    /**
     * Whether the centreline is closed (default `false`).
     */
    closed?: boolean | null;
    /**
     * The centreline points.
     */
    points: Vector2[];
    /**
     * The total stroke width.
     */
    width: number;
}

/** Type guard for {@link StrokeOptions}. */
export function isStrokeOptions(value: unknown): value is StrokeOptions {
    return typeof value === 'object' && value !== null && ('points' in value && 'width' in value);
}

/**
 * A `Subdivision.sprite` request.
 */
export interface SubdivisionOptions {
    /**
     * The sprite anchor in local `0..1` space.
     */
    anchor: number[];
    /**
     * The source bitmap size.
     */
    bitmapSize: Vector2;
    /**
     * The projected sprite context.
     */
    context: ProjectionContextInput;
    /**
     * The subdivision strategy.
     */
    projection: SpriteProjectionInput;
}

/** Type guard for {@link SubdivisionOptions}. */
export function isSubdivisionOptions(value: unknown): value is SubdivisionOptions {
    return typeof value === 'object' && value !== null && ('anchor' in value && 'bitmapSize' in value && 'context' in value && 'projection' in value);
}

/**
 * A text layout/plane request.
 */
export interface TextLayoutOptions {
    /**
     * The glyph atlas.
     */
    atlas: GlyphAtlasInput;
    /**
     * The layout options.
     */
    layoutOptions?: TextOptionsInput;
    /**
     * The text.
     */
    text: string;
}

/** Type guard for {@link TextLayoutOptions}. */
export function isTextLayoutOptions(value: unknown): value is TextLayoutOptions {
    return typeof value === 'object' && value !== null && ('atlas' in value && 'text' in value);
}

/**
 * A request carrying a block of text (an effect script, `.osu` or `.osb`).
 */
export interface TextOptions {
    /**
     * The text payload.
     */
    text: string;
}

/** Type guard for {@link TextOptions}. */
export function isTextOptions(value: unknown): value is TextOptions {
    return typeof value === 'object' && value !== null && ('text' in value);
}

/**
 * A time query.
 */
export interface TimeOptions {
    /**
     * The time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link TimeOptions}. */
export function isTimeOptions(value: unknown): value is TimeOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * A timeline helper's typed input.
 */
export interface TimelineOptions {
    /**
     * The scaling anchor time.
     */
    anchor?: number | null;
    /**
     * A channel to add as a clip.
     */
    channel?: unknown;
    /**
     * A child timeline to group.
     */
    child?: unknown;
    /**
     * The repeat count.
     */
    count?: number | null;
    /**
     * The shift delta.
     */
    delta?: number | null;
    /**
     * The range end time.
     */
    end?: number | null;
    /**
     * The scaling factor.
     */
    factor?: number | null;
    /**
     * Another timeline for merge.
     */
    other?: unknown;
    /**
     * Whether repeats ping-pong.
     */
    pingPong?: boolean | null;
    /**
     * The range start time.
     */
    start?: number | null;
    /**
     * The stagger step.
     */
    step?: number | null;
    /**
     * The timeline model (`{ clips, children }`).
     */
    timeline?: unknown;
}

/** Type guard for {@link TimelineOptions}. */
export function isTimelineOptions(value: unknown): value is TimelineOptions {
    return typeof value === 'object' && value !== null && ('anchor' in value || 'channel' in value || 'child' in value || 'count' in value || 'delta' in value || 'end' in value || 'factor' in value || 'other' in value || 'pingPong' in value || 'start' in value || 'step' in value || 'timeline' in value);
}

/**
 * A stateless `Beatmap.timingTicks` request.
 */
export interface TimingTickOptions {
    /**
     * The beatmap model.
     */
    beatmap: Beatmap;
    /**
     * The range end time in milliseconds.
     */
    endTime: number;
    /**
     * The subdivision count per beat (for example `4` for quarter beats).
     */
    snapDivisor: number;
    /**
     * The range start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link TimingTickOptions}. */
export function isTimingTickOptions(value: unknown): value is TimingTickOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value && 'endTime' in value && 'snapDivisor' in value && 'startTime' in value);
}

/**
 * A runtime `Generator.timingTicks` request against the active beatmap.
 */
export interface TimingTickSpanOptions {
    /**
     * The range end time in milliseconds.
     */
    endTime: number;
    /**
     * The subdivision count per beat (for example `4` for quarter beats).
     */
    snapDivisor: number;
    /**
     * The range start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link TimingTickSpanOptions}. */
export function isTimingTickSpanOptions(value: unknown): value is TimingTickSpanOptions {
    return typeof value === 'object' && value !== null && ('endTime' in value && 'snapDivisor' in value && 'startTime' in value);
}

/**
 * A `Triangle2d.create` request.
 */
export interface Triangle2dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * The `origin` value.
     */
    origin?: OsbOrigin | null;
    /**
     * The triangle texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Triangle2dCreateOptions}. */
export function isTriangle2dCreateOptions(value: unknown): value is Triangle2dCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * A `Triangle3d.create` request.
 */
export interface Triangle3dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * The triangle anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The triangle texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Triangle3dCreateOptions}. */
export function isTriangle3dCreateOptions(value: unknown): value is Triangle3dCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}
