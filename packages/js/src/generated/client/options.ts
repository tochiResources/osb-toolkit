import type { IOContext } from '@tochii/osb-sdk-wasm/types';
import type { Configuration } from '../runtime';
import type { Layer } from './runtime/storyboard/Layer';
import type { ActiveSpan } from '../models/storyboard/ActiveSpan';
import type { AdapterDescriptor } from '../models/interop/AdapterDescriptor';
import type { AeBrewScriptOptions } from '../models/interop/AeBrewScriptOptions';
import type { AeDocument } from '../models/interop/AeDocument';
import type { AeDocumentFormat } from '../models/interop/AeDocumentFormat';
import type { AeLiveEnrichment } from '../models/interop/AeLiveEnrichment';
import type { AeLiveSnapshot } from '../models/interop/AeLiveSnapshot';
import type { AeParseOptions } from '../models/interop/AeParseOptions';
import type { AeProject } from '../models/interop/AeProject';
import type { AeProjectionMode } from '../models/interop/AeProjectionMode';
import type { AeStoryboardOptions } from '../models/interop/AeStoryboardOptions';
import type { ArchiveEntry } from '../models/project/ArchiveEntry';
import type { AssetCopyEntry } from '../models/project/AssetCopyEntry';
import type { AssetManifestEntry } from '../models/project/AssetManifestEntry';
import type { AssetSource } from '../models/project/AssetSource';
import type { AudioCodec } from '../models/media/AudioCodec';
import type { BakeOptions } from '../models/scene/BakeOptions';
import type { BakePlanOptions } from '../models/interop/BakePlanOptions';
import type { Beatmap } from '../models/beatmap/Beatmap';
import type { BeatmapBreak } from '../models/beatmap/BeatmapBreak';
import type { BooleanOperation } from '../models/curve/BooleanOperation';
import type { Box2 } from '../models/core/Box2';
import type { Camera3dKind } from '../models/scene/Camera3dKind';
import type { Camera3dState } from '../models/scene/Camera3dState';
import type { Channel2d } from '../models/keyframe/Channel2d';
import type { ChannelAxis } from '../models/keyframe/ChannelAxis';
import type { ChannelKeyframe } from '../models/keyframe/ChannelKeyframe';
import type { Color4 } from '../models/color/Color4';
import type { ColorApplyOp } from '../models/color/ColorApplyOp';
import type { ColorName } from '../models/color/ColorName';
import type { ColorSampling } from '../models/storyboard/ColorSampling';
import type { ColorSpace } from '../models/color/ColorSpace';
import type { ColorStop } from '../models/color/ColorStop';
import type { CommandLoop } from '../models/storyboard/CommandLoop';
import type { CommandOffset } from '../models/storyboard/CommandOffset';
import type { CommandRequestKind } from '../models/command/CommandRequestKind';
import type { CommandSampling } from '../models/storyboard/CommandSampling';
import type { CommandValue } from '../models/command/CommandValue';
import type { ControlPoint } from '../models/beatmap/ControlPoint';
import type { CubicBezierEasing } from '../models/easing/CubicBezierEasing';
import type { CurveSpec } from '../models/curve/CurveSpec';
import type { DOFSpriteInfo } from '../models/storyboard/DOFSpriteInfo';
import type { Easing } from '../models/easing/Easing';
import type { EasingBake } from '../models/easing/EasingBake';
import type { EasingIntensity } from '../models/storyboard/EasingIntensity';
import type { EasingSegment } from '../models/easing/EasingSegment';
import type { ExportSettings } from '../models/io/ExportSettings';
import type { FadeSampling } from '../models/storyboard/FadeSampling';
import type { FilesystemContext } from '../models/core/FilesystemContext';
import type { FlattenMode } from '../models/keyframe/FlattenMode';
import type { FrameImageFormat } from '../models/media/FrameImageFormat';
import type { FrameStatsOptions } from '../models/diagnostics/FrameStatsOptions';
import type { GameplayOptions } from '../models/media/GameplayOptions';
import type { GenerateFilter } from '../models/storyboard/GenerateFilter';
import type { GenerateOptions } from '../models/storyboard/GenerateOptions';
import type { GlyphAtlas } from '../models/text/GlyphAtlas';
import type { HitObject } from '../models/beatmap/HitObject';
import type { ImageColor } from '../models/image/ImageColor';
import type { ImageOptions } from '../models/image/ImageOptions';
import type { ImagePatternKind } from '../models/image/ImagePatternKind';
import type { ImportPlan } from '../models/interop/ImportPlan';
import type { ImportPlanOptions } from '../models/interop/ImportPlanOptions';
import type { IoBlob } from '../models/io/IoBlob';
import type { IoBuffer } from '../models/io/IoBuffer';
import type { Keyframe1 } from '../models/keyframe/Keyframe1';
import type { Keyframe3 } from '../models/keyframe/Keyframe3';
import type { Keyframe4 } from '../models/keyframe/Keyframe4';
import type { KeyframeSampling } from '../models/optimize/KeyframeSampling';
import type { LODSpriteInfo } from '../models/storyboard/LODSpriteInfo';
import type { LoopSample } from '../models/loops/LoopSample';
import type { Mapset } from '../models/timeline/Mapset';
import type { Mask } from '../models/storyboard/Mask';
import type { MaskOptions } from '../models/storyboard/MaskOptions';
import type { Matrix4 } from '../models/core/Matrix4';
import type { MeshFace } from '../models/storyboard/MeshFace';
import type { MotionSmoothing } from '../models/storyboard/MotionSmoothing';
import type { MoveSampling } from '../models/storyboard/MoveSampling';
import type { MoveXSampling } from '../models/storyboard/MoveXSampling';
import type { MoveYSampling } from '../models/storyboard/MoveYSampling';
import type { Node2d } from '../models/storyboard/Node2d';
import type { Node2dChild } from '../models/storyboard/Node2dChild';
import type { Node3d } from '../models/storyboard/Node3d';
import type { Node3dChild } from '../models/storyboard/Node3dChild';
import type { ObjParseOptions } from '../models/parsing/ObjParseOptions';
import type { Object2dState } from '../models/storyboard/Object2dState';
import type { Object3dState } from '../models/storyboard/Object3dState';
import type { OptimizeOptions } from '../models/optimize/OptimizeOptions';
import type { OsbEasing } from '../models/easing/OsbEasing';
import type { OsbLayer } from '../models/core/OsbLayer';
import type { OsbLoopType } from '../models/core/OsbLoopType';
import type { OsbOrigin } from '../models/core/OsbOrigin';
import type { ParameterType } from '../models/command/ParameterType';
import type { PixelFormat } from '../models/media/PixelFormat';
import type { ProcessingBackend } from '../models/interop/ProcessingBackend';
import type { ProjectManifest } from '../models/project/ProjectManifest';
import type { ProjectionContext } from '../models/orientation/ProjectionContext';
import type { Quaternion } from '../models/core/Quaternion';
import type { ReplayMode } from '../models/media/ReplayMode';
import type { RgbaColor } from '../models/color/RgbaColor';
import type { RotateSampling } from '../models/storyboard/RotateSampling';
import type { SampleSet } from '../models/beatmap/SampleSet';
import type { SamplingAlgorithm } from '../models/storyboard/SamplingAlgorithm';
import type { ScaleSampling } from '../models/storyboard/ScaleSampling';
import type { ScaleVecSampling } from '../models/storyboard/ScaleVecSampling';
import type { Scene } from '../models/scene/Scene';
import type { Scene2d } from '../models/scene/Scene2d';
import type { Scene3d } from '../models/scene/Scene3d';
import type { SceneCameraValue } from '../models/scene/SceneCameraValue';
import type { SdkLanguage } from '../models/interop/SdkLanguage';
import type { Shape } from '../models/image/Shape';
import type { SorterType } from '../models/storyboard/SorterType';
import type { SpriteOrientation } from '../models/orientation/SpriteOrientation';
import type { SpriteProjection } from '../models/orientation/SpriteProjection';
import type { SqliteFileColumns } from '../models/io/SqliteFileColumns';
import type { SqliteMigration } from '../models/io/SqliteMigration';
import type { Storyboard } from '../models/storyboard/Storyboard';
import type { StoryboardCommand } from '../models/command/StoryboardCommand';
import type { StoryboardCommandKind } from '../models/command/StoryboardCommandKind';
import type { StoryboardSprite } from '../models/storyboard/StoryboardSprite';
import type { StorybrewScriptOptions } from '../models/interop/StorybrewScriptOptions';
import type { TextAlign } from '../models/text/TextAlign';
import type { TextDirection } from '../models/text/TextDirection';
import type { TextFont } from '../models/text/TextFont';
import type { TextJustify } from '../models/text/TextJustify';
import type { TextKernRun } from '../models/text/TextKernRun';
import type { TextOptions } from '../models/text/TextOptions';
import type { TextStyle } from '../models/text/TextStyle';
import type { TextStyleRun } from '../models/text/TextStyleRun';
import type { TextUnit } from '../models/text/TextUnit';
import type { TimelineContext } from '../models/timeline/TimelineContext';
import type { TimelineTree } from '../models/timeline/TimelineTree';
import type { TransformTimeline3d } from '../models/storyboard/TransformTimeline3d';
import type { Vector2 } from '../models/core/Vector2';
import type { Vector3 } from '../models/core/Vector3';
import type { Vector4 } from '../models/core/Vector4';
import type { VideoCodec } from '../models/media/VideoCodec';
import type { VideoPreset } from '../models/media/VideoPreset';
import type { WorldSpace } from '../models/scene/WorldSpace';

/**
 * `Adapter.get` / `Adapter.unregister`.
 */
export interface AdapterIdOptions {
    /**
     * The adapter id.
     */
    id: string;
}

/** Type guard for {@link AdapterIdOptions}. */
export function isAdapterIdOptions(value: unknown): value is AdapterIdOptions {
    return typeof value === 'object' && value !== null && ('id' in value);
}

/**
 * `Adapter.register`.
 */
export interface AdapterRegisterOptions {
    /**
     * The adapter to register.
     */
    adapter: AdapterDescriptor;
}

/** Type guard for {@link AdapterRegisterOptions}. */
export function isAdapterRegisterOptions(value: unknown): value is AdapterRegisterOptions {
    return typeof value === 'object' && value !== null && ('adapter' in value);
}

/**
 * `AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree.
 */
export interface AeDocumentParseOptions {
    /**
     * The file bytes.
     */
    bytes?: number[];
    /**
     * The format; inferred from the path extension or content when absent.
     */
    format?: AeDocumentFormat | null;
    /**
     * The file path (used when `bytes` is empty).
     */
    path?: string | null;
}

/** Type guard for {@link AeDocumentParseOptions}. */
export function isAeDocumentParseOptions(value: unknown): value is AeDocumentParseOptions {
    return typeof value === 'object' && value !== null && ('bytes' in value || 'format' in value || 'path' in value);
}

/**
 * `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
 */
export interface AeParseAepOptions {
    /**
     * The `.aep` file bytes.
     */
    bytes?: number[];
    /**
     * How keyframes are parsed (custom easing intensity, ...).
     */
    options?: AeParseOptions | null;
    /**
     * The `.aep` file path (used when `bytes` is empty).
     */
    path?: string | null;
}

/** Type guard for {@link AeParseAepOptions}. */
export function isAeParseAepOptions(value: unknown): value is AeParseAepOptions {
    return typeof value === 'object' && value !== null && ('bytes' in value || 'options' in value || 'path' in value);
}

/**
 * `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
 */
export interface AeParseAepxOptions {
    /**
     * How keyframes are parsed (custom easing intensity, ...).
     */
    options?: AeParseOptions | null;
    /**
     * The `.aepx` file path (used when `text` is absent).
     */
    path?: string | null;
    /**
     * The `.aepx` document text.
     */
    text?: string | null;
}

/** Type guard for {@link AeParseAepxOptions}. */
export function isAeParseAepxOptions(value: unknown): value is AeParseAepxOptions {
    return typeof value === 'object' && value !== null && ('options' in value || 'path' in value || 'text' in value);
}

/**
 * `AfterEffects.parseLive`: the live-extraction rows of a project database.
 */
export interface AeParseLiveOptions {
    /**
     * An optional static `.aep`/`.aepx` project used to fill missing structural
     * metadata and act as a differential oracle; live values and timing win.
     */
    enrichment?: AeLiveEnrichment | null;
    /**
     * How keyframes are parsed (custom easing intensity, ...).
     */
    options?: AeParseOptions | null;
    /**
     * The rows (from `Project.snapshotAe` or a live extraction).
     */
    snapshot: AeLiveSnapshot;
}

/** Type guard for {@link AeParseLiveOptions}. */
export function isAeParseLiveOptions(value: unknown): value is AeParseLiveOptions {
    return typeof value === 'object' && value !== null && ('snapshot' in value);
}

/**
 * `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
 */
export interface AeWriteDocumentOptions {
    /**
     * Write even when the target format reports losses (default false).
     */
    allowLosses?: boolean;
    /**
     * The document to serialise.
     */
    document: AeDocument;
    /**
     * Optional file path to write the bytes to as well.
     */
    path?: string | null;
}

/** Type guard for {@link AeWriteDocumentOptions}. */
export function isAeWriteDocumentOptions(value: unknown): value is AeWriteDocumentOptions {
    return typeof value === 'object' && value !== null && ('document' in value);
}

/**
 * Set a 2D animation's static configuration.
 */
export interface Animation2dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin.
     */
    origin?: OsbOrigin | null;
    /**
     * The sprite texture path.
     */
    texturePath?: string | null;
}

/** Type guard for {@link Animation2dConfigureOptions}. */
export function isAnimation2dConfigureOptions(value: unknown): value is Animation2dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'origin' in value || 'texturePath' in value);
}

/**
 * Set a 3D animation's static configuration.
 */
export interface Animation3dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The local pivot.
     */
    pivot?: Vector3 | null;
    /**
     * The child ordering strategy.
     */
    sorter?: SorterType | null;
    /**
     * The sort key used by index sorters.
     */
    sortIndex?: number | null;
    /**
     * The texture path.
     */
    texturePath?: string | null;
    /**
     * The painter's-algorithm depth.
     */
    zDepth?: number | null;
}

/** Type guard for {@link Animation3dConfigureOptions}. */
export function isAnimation3dConfigureOptions(value: unknown): value is Animation3dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'origin' in value || 'pivot' in value || 'sorter' in value || 'sortIndex' in value || 'texturePath' in value || 'zDepth' in value);
}

/**
 * An easing evaluation request.
 */
export interface ApplyEasingOptions {
    /**
     * The easing function.
     */
    easing: OsbEasing;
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
 * `Assets.copyPlan`.
 */
export interface AssetCopyPlanOptions {
    /**
     * The manifest entries.
     */
    entries: AssetManifestEntry[];
    /**
     * The absolute mapset root.
     */
    mapsetRoot: string;
    /**
     * The absolute project root.
     */
    projectRoot: string;
}

/** Type guard for {@link AssetCopyPlanOptions}. */
export function isAssetCopyPlanOptions(value: unknown): value is AssetCopyPlanOptions {
    return typeof value === 'object' && value !== null && ('entries' in value && 'mapsetRoot' in value && 'projectRoot' in value);
}

/**
 * `Assets.copy`.
 */
export interface AssetCopyOptions {
    /**
     * The copies to run (from `Assets.copyPlan`).
     */
    entries: AssetCopyEntry[];
}

/** Type guard for {@link AssetCopyOptions}. */
export function isAssetCopyOptions(value: unknown): value is AssetCopyOptions {
    return typeof value === 'object' && value !== null && ('entries' in value);
}

/**
 * `Assets.manifest`.
 */
export interface AssetManifestOptions {
    /**
     * The project assets.
     */
    assets: AssetSource[];
    /**
     * The storyboard folder inside the mapset (`sb/` by default).
     */
    sbPrefix?: string | null;
}

/** Type guard for {@link AssetManifestOptions}. */
export function isAssetManifestOptions(value: unknown): value is AssetManifestOptions {
    return typeof value === 'object' && value !== null && ('assets' in value);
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
 * A beatmap update request.
 */
export interface BeatmapConfigureOptions {
    /**
     * The map artist.
     */
    artist?: string | null;
    /**
     * The audio filename.
     */
    audioFilename?: string | null;
    /**
     * The map creator.
     */
    creator?: string | null;
    /**
     * The map title.
     */
    title?: string | null;
    /**
     * The difficulty name.
     */
    version?: string | null;
}

/** Type guard for {@link BeatmapConfigureOptions}. */
export function isBeatmapConfigureOptions(value: unknown): value is BeatmapConfigureOptions {
    return typeof value === 'object' && value !== null && ('artist' in value || 'audioFilename' in value || 'creator' in value || 'title' in value || 'version' in value);
}

/**
 * A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
 */
export interface BeatmapCreateOptions {
    /**
     * Approach rate.
     */
    approachRate?: number;
    /**
     * The map artist.
     */
    artist?: string;
    /**
     * The map artist in its original script.
     */
    artistUnicode?: string;
    /**
     * The audio filename.
     */
    audioFilename?: string;
    /**
     * `[General]` `AudioLeadIn` in milliseconds.
     */
    audioLeadIn?: number;
    /**
     * The mapset background filename.
     */
    backgroundPath?: string | null;
    /**
     * The beatmap set id.
     */
    beatmapSetId?: number;
    /**
     * Editor bookmark timestamps.
     */
    bookmarks?: number[];
    /**
     * Break intervals.
     */
    breaks?: BeatmapBreak[];
    /**
     * Circle size.
     */
    circleSize?: number;
    /**
     * Combo colors.
     */
    comboColors?: Color4[];
    /**
     * The map creator.
     */
    creator?: string;
    /**
     * The `.osu` format version.
     */
    formatVersion?: number;
    /**
     * Hit objects.
     */
    hitObjects?: HitObject[];
    /**
     * HP drain rate.
     */
    hpDrainRate?: number;
    /**
     * The beatmap id.
     */
    id?: number;
    /**
     * The ruleset mode.
     */
    mode?: number;
    /**
     * Overall difficulty.
     */
    overallDifficulty?: number;
    /**
     * `[General]` `PreviewTime` in milliseconds (`-1` when unset).
     */
    previewTime?: number;
    /**
     * Slider velocity multiplier.
     */
    sliderMultiplier?: number;
    /**
     * Slider tick rate.
     */
    sliderTickRate?: number;
    /**
     * The map's source.
     */
    source?: string;
    /**
     * Stack leniency.
     */
    stackLeniency?: number;
    /**
     * The map's tags.
     */
    tags?: string;
    /**
     * Timing points.
     */
    timingPoints?: ControlPoint[];
    /**
     * The map title.
     */
    title?: string;
    /**
     * The map title in its original script.
     */
    titleUnicode?: string;
    /**
     * The difficulty name.
     */
    version?: string;
}

/** Type guard for {@link BeatmapCreateOptions}. */
export function isBeatmapCreateOptions(value: unknown): value is BeatmapCreateOptions {
    return typeof value === 'object' && value !== null && ('approachRate' in value || 'artist' in value || 'artistUnicode' in value || 'audioFilename' in value || 'audioLeadIn' in value || 'backgroundPath' in value || 'beatmapSetId' in value || 'bookmarks' in value || 'breaks' in value || 'circleSize' in value || 'comboColors' in value || 'creator' in value || 'formatVersion' in value || 'hitObjects' in value || 'hpDrainRate' in value || 'id' in value || 'mode' in value || 'overallDifficulty' in value || 'previewTime' in value || 'sliderMultiplier' in value || 'sliderTickRate' in value || 'source' in value || 'stackLeniency' in value || 'tags' in value || 'timingPoints' in value || 'title' in value || 'titleUnicode' in value || 'version' in value);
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
 * A timing query against a beatmap model.
 */
export interface BeatmapTimeOptions {
    /**
     * The query time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link BeatmapTimeOptions}. */
export function isBeatmapTimeOptions(value: unknown): value is BeatmapTimeOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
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
 * Return the center point of a 2D bounding box.
 */
export interface Box2CenterOptions {
    /**
     * The input box.
     */
    value: Box2;
}

/** Type guard for {@link Box2CenterOptions}. */
export function isBox2CenterOptions(value: unknown): value is Box2CenterOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Return whether a point lies inside or on a 2D bounding box.
 */
export interface Box2ContainsOptions {
    /**
     * The point to test.
     */
    point: Vector2;
    /**
     * The input box.
     */
    value: Box2;
}

/** Type guard for {@link Box2ContainsOptions}. */
export function isBox2ContainsOptions(value: unknown): value is Box2ContainsOptions {
    return typeof value === 'object' && value !== null && ('point' in value && 'value' in value);
}

/**
 * Build a 2D bounding box from its center and size.
 */
export interface Box2FromCenterSizeOptions {
    /**
     * The box center.
     */
    center: Vector2;
    /**
     * The box width and height.
     */
    size: Vector2;
}

/** Type guard for {@link Box2FromCenterSizeOptions}. */
export function isBox2FromCenterSizeOptions(value: unknown): value is Box2FromCenterSizeOptions {
    return typeof value === 'object' && value !== null && ('center' in value && 'size' in value);
}

/**
 * Return the width and height of a 2D bounding box as a vector.
 */
export interface Box2SizeOptions {
    /**
     * The input box.
     */
    value: Box2;
}

/** Type guard for {@link Box2SizeOptions}. */
export function isBox2SizeOptions(value: unknown): value is Box2SizeOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Set a 2D camera's static configuration.
 */
export interface Camera2dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin.
     */
    origin?: OsbOrigin | null;
}

/** Type guard for {@link Camera2dConfigureOptions}. */
export function isCamera2dConfigureOptions(value: unknown): value is Camera2dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'origin' in value);
}

/**
 * A 2D camera distance query for DOF/LOD sampling.
 */
export interface Camera2dDistanceOptions {
    /**
     * The distance in world units.
     */
    distance: number;
}

/** Type guard for {@link Camera2dDistanceOptions}. */
export function isCamera2dDistanceOptions(value: unknown): value is Camera2dDistanceOptions {
    return typeof value === 'object' && value !== null && ('distance' in value);
}

/**
 * A request to sample a 2D camera.
 */
export interface Camera2dStateOptions {
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Camera2dStateOptions}. */
export function isCamera2dStateOptions(value: unknown): value is Camera2dStateOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * A 2D camera time request.
 */
export interface Camera2dTimeOptions {
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Camera2dTimeOptions}. */
export function isCamera2dTimeOptions(value: unknown): value is Camera2dTimeOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * Set a 3D camera's static configuration.
 */
export interface Camera3dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The local pivot.
     */
    pivot?: Vector3 | null;
    /**
     * The child ordering strategy.
     */
    sorter?: SorterType | null;
    /**
     * The sort key used by index sorters.
     */
    sortIndex?: number | null;
    /**
     * The painter's-algorithm depth.
     */
    zDepth?: number | null;
}

/** Type guard for {@link Camera3dConfigureOptions}. */
export function isCamera3dConfigureOptions(value: unknown): value is Camera3dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'origin' in value || 'pivot' in value || 'sorter' in value || 'sortIndex' in value || 'zDepth' in value);
}

/**
 * Create an empty 3D camera value of the requested kind.
 */
export interface Camera3dCreateOptions {
    /**
     * The camera projection (default perspective).
     */
    kind?: Camera3dKind | null;
}

/** Type guard for {@link Camera3dCreateOptions}. */
export function isCamera3dCreateOptions(value: unknown): value is Camera3dCreateOptions {
    return typeof value === 'object' && value !== null && ('kind' in value);
}

/**
 * A 3D camera distance query for DOF/LOD sampling.
 */
export interface Camera3dDistanceOptions {
    /**
     * The distance in world units.
     */
    distance: number;
}

/** Type guard for {@link Camera3dDistanceOptions}. */
export function isCamera3dDistanceOptions(value: unknown): value is Camera3dDistanceOptions {
    return typeof value === 'object' && value !== null && ('distance' in value);
}

/**
 * Linearize a normalized device depth value through the camera's clip planes.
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
 * Evaluate the camera's near/far distance fade opacity at a depth.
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
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Camera3dStateOptions}. */
export function isCamera3dStateOptions(value: unknown): value is Camera3dStateOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * A 3D camera time request.
 */
export interface Camera3dTimeOptions {
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Camera3dTimeOptions}. */
export function isCamera3dTimeOptions(value: unknown): value is Camera3dTimeOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * Project a 3D point through the camera into screen-space x, y, depth and w.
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
 * Rotate a color's HSL hue by the given angle in degrees.
 */
export interface ColorAdjustHueOptions {
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The hue rotation in degrees.
     */
    degrees: number;
}

/** Type guard for {@link ColorAdjustHueOptions}. */
export function isColorAdjustHueOptions(value: unknown): value is ColorAdjustHueOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'degrees' in value);
}

/**
 * Apply a named color operation to every keyframe in a color channel.
 */
export interface ColorApplyChannelOptions {
    /**
     * The target alpha.
     */
    alpha?: number | null;
    /**
     * The operation amount.
     */
    amount?: number | null;
    /**
     * The color keyframe channel.
     */
    channel: Channel2d;
    /**
     * The component index.
     */
    component?: number | null;
    /**
     * The hue rotation in degrees.
     */
    degrees?: number | null;
    /**
     * The named color operation.
     */
    op: ColorApplyOp;
    /**
     * The second color for `mix`.
     */
    other?: Color4 | null;
    /**
     * The color space.
     */
    space?: ColorSpace | null;
    /**
     * The numeric component operand applied to each channel keyframe.
     */
    value?: number | null;
    /**
     * The mixing weight.
     */
    weight?: number | null;
}

/** Type guard for {@link ColorApplyChannelOptions}. */
export function isColorApplyChannelOptions(value: unknown): value is ColorApplyChannelOptions {
    return typeof value === 'object' && value !== null && ('channel' in value && 'op' in value);
}

/**
 * Apply a named color operation to a single color.
 */
export interface ColorApplyOptions {
    /**
     * The target alpha.
     */
    alpha?: number | null;
    /**
     * The operation amount.
     */
    amount?: number | null;
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The component index.
     */
    component?: number | null;
    /**
     * The hue rotation in degrees.
     */
    degrees?: number | null;
    /**
     * The named color operation.
     */
    op: ColorApplyOp;
    /**
     * The second color for `mix`.
     */
    other?: Color4 | null;
    /**
     * The color space.
     */
    space?: ColorSpace | null;
    /**
     * The numeric component operand for the color operation.
     */
    value?: number | null;
    /**
     * The mixing weight.
     */
    weight?: number | null;
}

/** Type guard for {@link ColorApplyOptions}. */
export function isColorApplyOptions(value: unknown): value is ColorApplyOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'op' in value);
}

/**
 * Return the color with its HSL hue rotated by 180 degrees.
 */
export interface ColorComplementOptions {
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorComplementOptions}. */
export function isColorComplementOptions(value: unknown): value is ColorComplementOptions {
    return typeof value === 'object' && value !== null && ('color' in value);
}

/**
 * Reduce a color's HSL lightness by the given amount.
 */
export interface ColorDarkenOptions {
    /**
     * The operation amount.
     */
    amount: number;
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorDarkenOptions}. */
export function isColorDarkenOptions(value: unknown): value is ColorDarkenOptions {
    return typeof value === 'object' && value !== null && ('amount' in value && 'color' in value);
}

/**
 * Reduce a color's HSL saturation by the given amount.
 */
export interface ColorDesaturateOptions {
    /**
     * The operation amount.
     */
    amount: number;
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorDesaturateOptions}. */
export function isColorDesaturateOptions(value: unknown): value is ColorDesaturateOptions {
    return typeof value === 'object' && value !== null && ('amount' in value && 'color' in value);
}

/**
 * Raise a color's alpha channel by the given amount.
 */
export interface ColorFadeInOptions {
    /**
     * The operation amount.
     */
    amount: number;
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorFadeInOptions}. */
export function isColorFadeInOptions(value: unknown): value is ColorFadeInOptions {
    return typeof value === 'object' && value !== null && ('amount' in value && 'color' in value);
}

/**
 * Lower a color's alpha channel by the given amount.
 */
export interface ColorFadeOutOptions {
    /**
     * The operation amount.
     */
    amount: number;
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorFadeOutOptions}. */
export function isColorFadeOutOptions(value: unknown): value is ColorFadeOutOptions {
    return typeof value === 'object' && value !== null && ('amount' in value && 'color' in value);
}

/**
 * Set a color's alpha channel to the given alpha value.
 */
export interface ColorFadeOptions {
    /**
     * The target alpha.
     */
    alpha: number;
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorFadeOptions}. */
export function isColorFadeOptions(value: unknown): value is ColorFadeOptions {
    return typeof value === 'object' && value !== null && ('alpha' in value && 'color' in value);
}

/**
 * Build a color from hue/saturation/brightness/alpha components.
 */
export interface ColorFromHsbOptions {
    /**
     * The alpha.
     */
    alpha: number;
    /**
     * The brightness.
     */
    brightness: number;
    /**
     * The hue in turns.
     */
    hue: number;
    /**
     * The saturation.
     */
    saturation: number;
}

/** Type guard for {@link ColorFromHsbOptions}. */
export function isColorFromHsbOptions(value: unknown): value is ColorFromHsbOptions {
    return typeof value === 'object' && value !== null && ('alpha' in value && 'brightness' in value && 'hue' in value && 'saturation' in value);
}

/**
 * Build a color from an HSL vector `[h, s, l, a]`.
 */
export interface ColorFromHslOptions {
    /**
     * The hue/saturation/lightness/alpha vector.
     */
    hsl: Vector4;
}

/** Type guard for {@link ColorFromHslOptions}. */
export function isColorFromHslOptions(value: unknown): value is ColorFromHslOptions {
    return typeof value === 'object' && value !== null && ('hsl' in value);
}

/**
 * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
 */
export interface ColorFromSpaceOptions {
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
    /**
     * The color components in the source space.
     */
    value: Vector4;
}

/** Type guard for {@link ColorFromSpaceOptions}. */
export function isColorFromSpaceOptions(value: unknown): value is ColorFromSpaceOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Build a color keyframe channel by sampling a gradient across a time range.
 */
export interface ColorGradientChannelOptions {
    /**
     * The sample count (default `16`).
     */
    count?: number | null;
    /**
     * The range end.
     */
    end?: number | null;
    /**
     * Whether the gradient repeats.
     */
    repeat?: boolean | null;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
    /**
     * The range start.
     */
    start?: number | null;
    /**
     * The gradient stops.
     */
    stops: ColorStop[];
}

/** Type guard for {@link ColorGradientChannelOptions}. */
export function isColorGradientChannelOptions(value: unknown): value is ColorGradientChannelOptions {
    return typeof value === 'object' && value !== null && ('stops' in value);
}

/**
 * Sample a multi-stop gradient at a normalized time in the chosen color space.
 */
export interface ColorGradientOptions {
    /**
     * Whether the gradient repeats.
     */
    repeat?: boolean | null;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
    /**
     * The gradient stops.
     */
    stops: ColorStop[];
    /**
     * The sample time.
     */
    t: number;
}

/** Type guard for {@link ColorGradientOptions}. */
export function isColorGradientOptions(value: unknown): value is ColorGradientOptions {
    return typeof value === 'object' && value !== null && ('stops' in value && 't' in value);
}

/**
 * Drop HSL saturation to zero while preserving lightness and alpha.
 */
export interface ColorGrayscaleOptions {
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorGrayscaleOptions}. */
export function isColorGrayscaleOptions(value: unknown): value is ColorGrayscaleOptions {
    return typeof value === 'object' && value !== null && ('color' in value);
}

/**
 * Invert RGB channels while keeping alpha unchanged.
 */
export interface ColorInvertOptions {
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorInvertOptions}. */
export function isColorInvertOptions(value: unknown): value is ColorInvertOptions {
    return typeof value === 'object' && value !== null && ('color' in value);
}

/**
 * Linearly interpolate between two colors.
 */
export interface ColorLerpOptions {
    /**
     * The color at `t = 0`.
     */
    a: Color4;
    /**
     * The color at `t = 1`.
     */
    b: Color4;
    /**
     * The interpolation factor.
     */
    t: number;
}

/** Type guard for {@link ColorLerpOptions}. */
export function isColorLerpOptions(value: unknown): value is ColorLerpOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value && 't' in value);
}

/**
 * Raise a color's HSL lightness by the given amount.
 */
export interface ColorLightenOptions {
    /**
     * The operation amount.
     */
    amount: number;
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorLightenOptions}. */
export function isColorLightenOptions(value: unknown): value is ColorLightenOptions {
    return typeof value === 'object' && value !== null && ('amount' in value && 'color' in value);
}

/**
 * Blend two colors using a weighted mix that accounts for alpha.
 */
export interface ColorMixOptions {
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The second color.
     */
    other: Color4;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
    /**
     * The mixing weight (default `0.5`).
     */
    weight?: number | null;
}

/** Type guard for {@link ColorMixOptions}. */
export function isColorMixOptions(value: unknown): value is ColorMixOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'other' in value);
}

/**
 * Multiply a color RGB channels by a factor, preserving alpha.
 */
export interface ColorMultiplyRgbOptions {
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The RGB multiplier.
     */
    factor: number;
}

/** Type guard for {@link ColorMultiplyRgbOptions}. */
export function isColorMultiplyRgbOptions(value: unknown): value is ColorMultiplyRgbOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'factor' in value);
}

/**
 * Return a named color from the OpenTK palette.
 */
export interface ColorNamedOptions {
    /**
     * The palette color name.
     */
    name: ColorName;
}

/** Type guard for {@link ColorNamedOptions}. */
export function isColorNamedOptions(value: unknown): value is ColorNamedOptions {
    return typeof value === 'object' && value !== null && ('name' in value);
}

/**
 * Offset every keyframe in a color channel by a per-component delta.
 */
export interface ColorOffsetChannelOptions {
    /**
     * The color keyframe channel.
     */
    channel: Channel2d;
    /**
     * The per-component delta.
     */
    delta: Vector4;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
}

/** Type guard for {@link ColorOffsetChannelOptions}. */
export function isColorOffsetChannelOptions(value: unknown): value is ColorOffsetChannelOptions {
    return typeof value === 'object' && value !== null && ('channel' in value && 'delta' in value);
}

/**
 * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
 */
export interface ColorOffsetOptions {
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The per-component delta.
     */
    delta: Vector4;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
}

/** Type guard for {@link ColorOffsetOptions}. */
export function isColorOffsetOptions(value: unknown): value is ColorOffsetOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'delta' in value);
}

/**
 * Increase a color's alpha channel by the given amount.
 */
export interface ColorOpacifyOptions {
    /**
     * The operation amount.
     */
    amount: number;
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorOpacifyOptions}. */
export function isColorOpacifyOptions(value: unknown): value is ColorOpacifyOptions {
    return typeof value === 'object' && value !== null && ('amount' in value && 'color' in value);
}

/**
 * Jitter every keyframe of a color channel within seeded per-component ranges.
 */
export interface ColorRandomizeChannelOptions {
    /**
     * The color keyframe channel.
     */
    channel: Channel2d;
    /**
     * The maximum component offset.
     */
    max?: Vector4 | null;
    /**
     * The minimum component offset.
     */
    min?: Vector4 | null;
    /**
     * The deterministic randomization seed.
     */
    seed?: number | null;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
}

/** Type guard for {@link ColorRandomizeChannelOptions}. */
export function isColorRandomizeChannelOptions(value: unknown): value is ColorRandomizeChannelOptions {
    return typeof value === 'object' && value !== null && ('channel' in value);
}

/**
 * Jitter a color's components within seeded per-component ranges in the chosen space.
 */
export interface ColorRandomizeOptions {
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The maximum component offset.
     */
    max?: Vector4 | null;
    /**
     * The minimum component offset.
     */
    min?: Vector4 | null;
    /**
     * The deterministic randomization seed.
     */
    seed?: number | null;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
}

/** Type guard for {@link ColorRandomizeOptions}. */
export function isColorRandomizeOptions(value: unknown): value is ColorRandomizeOptions {
    return typeof value === 'object' && value !== null && ('color' in value);
}

/**
 * Rotate a color's HSL hue by the given angle in degrees.
 */
export interface ColorRotateHueOptions {
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The hue rotation in degrees.
     */
    degrees: number;
}

/** Type guard for {@link ColorRotateHueOptions}. */
export function isColorRotateHueOptions(value: unknown): value is ColorRotateHueOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'degrees' in value);
}

/**
 * Raise a color's HSL saturation by the given amount.
 */
export interface ColorSaturateOptions {
    /**
     * The operation amount.
     */
    amount: number;
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorSaturateOptions}. */
export function isColorSaturateOptions(value: unknown): value is ColorSaturateOptions {
    return typeof value === 'object' && value !== null && ('amount' in value && 'color' in value);
}

/**
 * Multiply every keyframe of a color channel by a per-component factor.
 */
export interface ColorScaleChannelOptions {
    /**
     * The color keyframe channel.
     */
    channel: Channel2d;
    /**
     * The per-component factor.
     */
    factor: Vector4;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
}

/** Type guard for {@link ColorScaleChannelOptions}. */
export function isColorScaleChannelOptions(value: unknown): value is ColorScaleChannelOptions {
    return typeof value === 'object' && value !== null && ('channel' in value && 'factor' in value);
}

/**
 * Multiply a color's components by a per-component factor in the chosen color space.
 */
export interface ColorScaleOptions {
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The per-component factor.
     */
    factor: Vector4;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
}

/** Type guard for {@link ColorScaleOptions}. */
export function isColorScaleOptions(value: unknown): value is ColorScaleOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'factor' in value);
}

/**
 * Replace one component of a color in the chosen color space.
 */
export interface ColorSetComponentOptions {
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The component index.
     */
    component: number;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
    /**
     * The new component value.
     */
    value: number;
}

/** Type guard for {@link ColorSetComponentOptions}. */
export function isColorSetComponentOptions(value: unknown): value is ColorSetComponentOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'component' in value && 'value' in value);
}

/**
 * Mix a color toward black by the given weight.
 */
export interface ColorShadeOptions {
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
    /**
     * The shade weight (default `0.5`).
     */
    weight?: number | null;
}

/** Type guard for {@link ColorShadeOptions}. */
export function isColorShadeOptions(value: unknown): value is ColorShadeOptions {
    return typeof value === 'object' && value !== null && ('color' in value);
}

/**
 * Mix a color toward white by the given weight.
 */
export interface ColorTintOptions {
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
    /**
     * The tint weight (default `0.5`).
     */
    weight?: number | null;
}

/** Type guard for {@link ColorTintOptions}. */
export function isColorTintOptions(value: unknown): value is ColorTintOptions {
    return typeof value === 'object' && value !== null && ('color' in value);
}

/**
 * Convert a color to its HSL vector `[h, s, l, a]`.
 */
export interface ColorToHslOptions {
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorToHslOptions}. */
export function isColorToHslOptions(value: unknown): value is ColorToHslOptions {
    return typeof value === 'object' && value !== null && ('color' in value);
}

/**
 * Convert a color to 8-bit RGBA channels.
 */
export interface ColorToRgba8Options {
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorToRgba8Options}. */
export function isColorToRgba8Options(value: unknown): value is ColorToRgba8Options {
    return typeof value === 'object' && value !== null && ('color' in value);
}

/**
 * Convert a color to an (x, y, z, w) tuple in the chosen color space.
 */
export interface ColorToSpaceOptions {
    /**
     * The input color.
     */
    color: Color4;
    /**
     * The color space (default `rgb`).
     */
    space?: ColorSpace | null;
}

/** Type guard for {@link ColorToSpaceOptions}. */
export function isColorToSpaceOptions(value: unknown): value is ColorToSpaceOptions {
    return typeof value === 'object' && value !== null && ('color' in value);
}

/**
 * Decrease a color's alpha channel by the given amount.
 */
export interface ColorTransparentizeOptions {
    /**
     * The operation amount.
     */
    amount: number;
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorTransparentizeOptions}. */
export function isColorTransparentizeOptions(value: unknown): value is ColorTransparentizeOptions {
    return typeof value === 'object' && value !== null && ('amount' in value && 'color' in value);
}

/**
 * Return a color with its alpha channel set to the given value.
 */
export interface ColorWithAlphaOptions {
    /**
     * The target alpha.
     */
    alpha: number;
    /**
     * The input color.
     */
    color: Color4;
}

/** Type guard for {@link ColorWithAlphaOptions}. */
export function isColorWithAlphaOptions(value: unknown): value is ColorWithAlphaOptions {
    return typeof value === 'object' && value !== null && ('alpha' in value && 'color' in value);
}

/**
 * Snap command times to a beat grid and quantize scalar values to a step.
 */
export interface CommandAlignCommandsOptions {
    /**
     * The beat duration.
     */
    beat?: number | null;
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The alignment offset.
     */
    offset?: number | null;
    /**
     * The alignment subdivision.
     */
    subdivision?: number | null;
    /**
     * The value quantization step.
     */
    valueStep?: number | null;
}

/** Type guard for {@link CommandAlignCommandsOptions}. */
export function isCommandAlignCommandsOptions(value: unknown): value is CommandAlignCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value);
}

/**
 * Re-ease command spans using a cubic-bezier control curve.
 */
export interface CommandApplyBezierOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The command kind.
     */
    kind: StoryboardCommandKind;
    /**
     * The sample count.
     */
    samples?: number | null;
    /**
     * The cubic-bezier x1 control point.
     */
    x1: number;
    /**
     * The cubic-bezier x2 control point.
     */
    x2: number;
    /**
     * The cubic-bezier y1 control point.
     */
    y1: number;
    /**
     * The cubic-bezier y2 control point.
     */
    y2: number;
}

/** Type guard for {@link CommandApplyBezierOptions}. */
export function isCommandApplyBezierOptions(value: unknown): value is CommandApplyBezierOptions {
    return typeof value === 'object' && value !== null && ('commands' in value && 'kind' in value && 'x1' in value && 'x2' in value && 'y1' in value && 'y2' in value);
}

/**
 * Re-ease command spans using the requested easing function.
 */
export interface CommandApplyEasingOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The easing function.
     */
    easing: CommandEasing;
    /**
     * The command kind.
     */
    kind: StoryboardCommandKind;
    /**
     * The sample count.
     */
    samples?: number | null;
}

/** Type guard for {@link CommandApplyEasingOptions}. */
export function isCommandApplyEasingOptions(value: unknown): value is CommandApplyEasingOptions {
    return typeof value === 'object' && value !== null && ('commands' in value && 'easing' in value && 'kind' in value);
}

/**
 * A request to build a color command (color, colorHsb).
 */
export interface CommandColorCreateOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The end field of CommandColorCreateRequest.
     */
    end?: Color4 | null;
    /**
     * The command end time in milliseconds; defaults to `startTime`.
     */
    endTime?: number | null;
    /**
     * The start field of CommandColorCreateRequest.
     */
    start: Color4;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link CommandColorCreateOptions}. */
export function isCommandColorCreateOptions(value: unknown): value is CommandColorCreateOptions {
    return typeof value === 'object' && value !== null && ('start' in value && 'startTime' in value);
}

/**
 * A request to build a command of any kind from typed endpoint values.
 */
export interface CommandCreateOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The value at the end time; defaults to `start`.
     */
    end?: CommandValue | null;
    /**
     * The command end time in milliseconds; defaults to `startTime`.
     */
    endTime?: number | null;
    /**
     * The command kind.
     */
    kind: StoryboardCommandKind;
    /**
     * The value at the start time.
     */
    start: CommandValue;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link CommandCreateOptions}. */
export function isCommandCreateOptions(value: unknown): value is CommandCreateOptions {
    return typeof value === 'object' && value !== null && ('kind' in value && 'start' in value && 'startTime' in value);
}

/**
 * Clone a command set several times, shifting each copy by an offset in milliseconds.
 */
export interface CommandDuplicateCommandsOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The duplication count.
     */
    count?: number | null;
    /**
     * The duplication time offset.
     */
    offset?: number | null;
}

/** Type guard for {@link CommandDuplicateCommandsOptions}. */
export function isCommandDuplicateCommandsOptions(value: unknown): value is CommandDuplicateCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value);
}

/**
 * Keep only commands matching the kind or time range.
 */
export interface CommandFilterCommandsOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The range end.
     */
    end?: number | null;
    /**
     * A command kind filter.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The range start.
     */
    start?: number | null;
}

/** Type guard for {@link CommandFilterCommandsOptions}. */
export function isCommandFilterCommandsOptions(value: unknown): value is CommandFilterCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value);
}

/**
 * Collapse commands to a single constant span using the chosen flatten mode.
 */
export interface CommandFlattenCommandsOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * A command kind filter.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The flatten mode.
     */
    mode?: FlattenMode | null;
    /**
     * The constant value when `mode` is `value`.
     */
    value?: number | null;
}

/** Type guard for {@link CommandFlattenCommandsOptions}. */
export function isCommandFlattenCommandsOptions(value: unknown): value is CommandFlattenCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value);
}

/**
 * `Generator.createCommandLoop`: build a command loop.
 */
export interface CommandLoopCreateOptions {
    /**
     * How many times the loop repeats.
     */
    count: number;
    /**
     * The command kinds to wrap (default: every top-level command).
     */
    kinds?: StoryboardCommandKind[];
    /**
     * The loop start time in milliseconds (default: the first wrapped command).
     */
    startTime?: number | null;
}

/** Type guard for {@link CommandLoopCreateOptions}. */
export function isCommandLoopCreateOptions(value: unknown): value is CommandLoopCreateOptions {
    return typeof value === 'object' && value !== null && ('count' in value);
}

/**
 * Map scalar command values through a scale and offset transform.
 */
export interface CommandMapCommandsOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The value offset.
     */
    valueOffset?: number | null;
    /**
     * The value scale.
     */
    valueScale?: number | null;
}

/** Type guard for {@link CommandMapCommandsOptions}. */
export function isCommandMapCommandsOptions(value: unknown): value is CommandMapCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value);
}

/**
 * Merge adjacent continuous commands of the same kind within a tolerance.
 */
export interface CommandMergeCommandsOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The merge tolerance.
     */
    tolerance?: number | null;
}

/** Type guard for {@link CommandMergeCommandsOptions}. */
export function isCommandMergeCommandsOptions(value: unknown): value is CommandMergeCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value);
}

/**
 * `Generator.createCommandOffset`: build a command time offset.
 */
export interface CommandOffsetCreateOptions {
    /**
     * The command kinds to shift (default: every command).
     */
    kinds?: StoryboardCommandKind[];
    /**
     * The offset in milliseconds.
     */
    offset: number;
}

/** Type guard for {@link CommandOffsetCreateOptions}. */
export function isCommandOffsetCreateOptions(value: unknown): value is CommandOffsetCreateOptions {
    return typeof value === 'object' && value !== null && ('offset' in value);
}

/**
 * A request to build a parameter command (additive, flipH, flipV).
 */
export interface CommandParameterCreateOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The command end time in milliseconds; defaults to `startTime`.
     */
    endTime?: number | null;
    /**
     * The parameter to apply.
     */
    parameter: ParameterType;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link CommandParameterCreateOptions}. */
export function isCommandParameterCreateOptions(value: unknown): value is CommandParameterCreateOptions {
    return typeof value === 'object' && value !== null && ('parameter' in value && 'startTime' in value);
}

/**
 * Round command times and scalar values to the requested steps.
 */
export interface CommandQuantizeCommandsOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The time quantization step.
     */
    timeStep?: number | null;
    /**
     * The value quantization step.
     */
    valueStep?: number | null;
}

/** Type guard for {@link CommandQuantizeCommandsOptions}. */
export function isCommandQuantizeCommandsOptions(value: unknown): value is CommandQuantizeCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value);
}

/**
 * Add seeded jitter to command endpoint values within a range.
 */
export interface CommandRandomizeCommandsOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The randomization maximum.
     */
    max?: number | null;
    /**
     * The randomization minimum.
     */
    min?: number | null;
    /**
     * The deterministic randomization seed.
     */
    seed?: number | null;
}

/** Type guard for {@link CommandRandomizeCommandsOptions}. */
export function isCommandRandomizeCommandsOptions(value: unknown): value is CommandRandomizeCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value);
}

/**
 * Remove commands matching the kind or time range.
 */
export interface CommandRemoveCommandsOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The range end.
     */
    end?: number | null;
    /**
     * A command kind filter.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The range start.
     */
    start?: number | null;
}

/** Type guard for {@link CommandRemoveCommandsOptions}. */
export function isCommandRemoveCommandsOptions(value: unknown): value is CommandRemoveCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value);
}

/**
 * A sprite command with typed endpoint values.
 */
export interface CommandOptions {
    /**
     * The easing function or custom cubic-bezier curve.
     */
    easing?: CommandEasing;
    /**
     * The typed end value (scalar, point, color or parameter).
     */
    end?: CommandValue | null;
    /**
     * The command end time in milliseconds.
     */
    endTime: number;
    /**
     * The command kind.
     */
    kind: CommandRequestKind;
    /**
     * The parameter kind for a `parameter` command.
     */
    parameter?: ParameterType | null;
    /**
     * The typed start value (scalar, point, color or parameter).
     */
    start?: CommandValue | null;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link CommandOptions}. */
export function isCommandOptions(value: unknown): value is CommandOptions {
    return typeof value === 'object' && value !== null && ('endTime' in value && 'kind' in value && 'startTime' in value);
}

/**
 * Reverse command order and values in time about a span.
 */
export interface CommandReverseCommandsOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The range end.
     */
    end: number;
    /**
     * The range start.
     */
    start: number;
}

/** Type guard for {@link CommandReverseCommandsOptions}. */
export function isCommandReverseCommandsOptions(value: unknown): value is CommandReverseCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value && 'end' in value && 'start' in value);
}

/**
 * A request to build a scalar command (moveX, moveY, scale, rotate, fade).
 */
export interface CommandScalarCreateOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The end field of CommandScalarCreateRequest.
     */
    end?: number | null;
    /**
     * The command end time in milliseconds; defaults to `startTime`.
     */
    endTime?: number | null;
    /**
     * The start field of CommandScalarCreateRequest.
     */
    start: number;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link CommandScalarCreateOptions}. */
export function isCommandScalarCreateOptions(value: unknown): value is CommandScalarCreateOptions {
    return typeof value === 'object' && value !== null && ('start' in value && 'startTime' in value);
}

/**
 * Scale command times about an anchor by a factor.
 */
export interface CommandScaleCommandsOptions {
    /**
     * The scaling anchor time.
     */
    anchor?: number | null;
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The scaling factor.
     */
    factor: number;
}

/** Type guard for {@link CommandScaleCommandsOptions}. */
export function isCommandScaleCommandsOptions(value: unknown): value is CommandScaleCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value && 'factor' in value);
}

/**
 * Select commands matching a kind and/or time range without mutating the input.
 */
export interface CommandSelectCommandsOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The range end.
     */
    end?: number | null;
    /**
     * A command kind filter.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The range start.
     */
    start?: number | null;
}

/** Type guard for {@link CommandSelectCommandsOptions}. */
export function isCommandSelectCommandsOptions(value: unknown): value is CommandSelectCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value);
}

/**
 * Set the easing function on every command in the set.
 */
export interface CommandSetEasingOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The easing function.
     */
    easing: CommandEasing;
}

/** Type guard for {@link CommandSetEasingOptions}. */
export function isCommandSetEasingOptions(value: unknown): value is CommandSetEasingOptions {
    return typeof value === 'object' && value !== null && ('commands' in value && 'easing' in value);
}

/**
 * Shift every command's start and end time by a delta in milliseconds.
 */
export interface CommandShiftCommandsOptions {
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
    /**
     * The shift delta.
     */
    delta: number;
}

/** Type guard for {@link CommandShiftCommandsOptions}. */
export function isCommandShiftCommandsOptions(value: unknown): value is CommandShiftCommandsOptions {
    return typeof value === 'object' && value !== null && ('commands' in value && 'delta' in value);
}

/**
 * Split commands spanning a time into two linear pieces.
 */
export interface CommandSplitCommandsOptions {
    /**
     * The split time.
     */
    at: number;
    /**
     * The input commands.
     */
    commands: StoryboardCommand[];
}

/** Type guard for {@link CommandSplitCommandsOptions}. */
export function isCommandSplitCommandsOptions(value: unknown): value is CommandSplitCommandsOptions {
    return typeof value === 'object' && value !== null && ('at' in value && 'commands' in value);
}

/**
 * A request to build a vector command (move, scaleVec, anchor).
 */
export interface CommandVectorCreateOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The end field of CommandVectorCreateRequest.
     */
    end?: Vector2 | null;
    /**
     * The command end time in milliseconds; defaults to `startTime`.
     */
    endTime?: number | null;
    /**
     * The start field of CommandVectorCreateRequest.
     */
    start: Vector2;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link CommandVectorCreateOptions}. */
export function isCommandVectorCreateOptions(value: unknown): value is CommandVectorCreateOptions {
    return typeof value === 'object' && value !== null && ('start' in value && 'startTime' in value);
}

/**
 * A control-point update request.
 */
export interface ControlPointConfigureOptions {
    /**
     * Whether kiai time is active.
     */
    isKiai?: boolean | null;
    /**
     * The point's start time in milliseconds.
     */
    time?: number | null;
    /**
     * The default sample volume.
     */
    volume?: number | null;
}

/** Type guard for {@link ControlPointConfigureOptions}. */
export function isControlPointConfigureOptions(value: unknown): value is ControlPointConfigureOptions {
    return typeof value === 'object' && value !== null && ('isKiai' in value || 'time' in value || 'volume' in value);
}

/**
 * A `ControlPoint` create request.
 */
export interface ControlPointCreateOptions {
    /**
     * Beat duration in milliseconds.
     */
    beatDuration?: number;
    /**
     * Beats per measure.
     */
    beatPerMeasure?: number;
    /**
     * The custom sample-set index.
     */
    customSampleSet?: number;
    /**
     * The osu! effect flags bitfield.
     */
    effectFlags?: number;
    /**
     * Whether kiai time is active.
     */
    isKiai?: boolean;
    /**
     * Whether the first bar line is omitted.
     */
    omitFirstBarLine?: boolean;
    /**
     * The sample set.
     */
    sampleSet?: SampleSet;
    /**
     * Slider velocity multiplier.
     */
    speedMultiplier?: number;
    /**
     * The point's start time in milliseconds.
     */
    time?: number;
    /**
     * Whether this is a red line.
     */
    timingChange?: boolean;
    /**
     * The default sample volume.
     */
    volume?: number;
}

/** Type guard for {@link ControlPointCreateOptions}. */
export function isControlPointCreateOptions(value: unknown): value is ControlPointCreateOptions {
    return typeof value === 'object' && value !== null && ('beatDuration' in value || 'beatPerMeasure' in value || 'customSampleSet' in value || 'effectFlags' in value || 'isKiai' in value || 'omitFirstBarLine' in value || 'sampleSet' in value || 'speedMultiplier' in value || 'time' in value || 'timingChange' in value || 'volume' in value);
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
     * The target layer name.
     */
    layer?: Layer | OsbLayer | string | null;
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
     * The target layer name.
     */
    layer?: Layer | OsbLayer | string | null;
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
     * The target layer name.
     */
    layer?: Layer | OsbLayer | string | null;
    /**
     * The sprite anchor origin.
     */
    origin: OsbOrigin;
    /**
     * The texture path (relative to the mapset).
     */
    path: string;
    /**
     * The initial position; omitted means the sprite's default.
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
 * Scale a difficulty setting between min, mid and max across difficulty 0..10.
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
 * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
 */
export interface EasingAmplifyBezierOptions {
    /**
     * The amplification amount (default `2`).
     */
    amount?: number | null;
    /**
     * The normalized time.
     */
    t: number;
    /**
     * The cubic-bezier x1 control point.
     */
    x1: number;
    /**
     * The cubic-bezier x2 control point.
     */
    x2: number;
    /**
     * The cubic-bezier y1 control point.
     */
    y1: number;
    /**
     * The cubic-bezier y2 control point.
     */
    y2: number;
}

/** Type guard for {@link EasingAmplifyBezierOptions}. */
export function isEasingAmplifyBezierOptions(value: unknown): value is EasingAmplifyBezierOptions {
    return typeof value === 'object' && value !== null && ('t' in value && 'x1' in value && 'x2' in value && 'y1' in value && 'y2' in value);
}

/**
 * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
 */
export interface EasingAmplifyEasingOptions {
    /**
     * The amplification amount.
     */
    amount: number;
    /**
     * The easing function.
     */
    easing: OsbEasing;
    /**
     * The normalized time.
     */
    t: number;
}

/** Type guard for {@link EasingAmplifyEasingOptions}. */
export function isEasingAmplifyEasingOptions(value: unknown): value is EasingAmplifyEasingOptions {
    return typeof value === 'object' && value !== null && ('amount' in value && 'easing' in value && 't' in value);
}

/**
 * Evaluate a cubic-bezier easing curve at normalized time t.
 */
export interface EasingBezierValueOptions {
    /**
     * The normalized time.
     */
    t: number;
    /**
     * The cubic-bezier x1 control point.
     */
    x1: number;
    /**
     * The cubic-bezier x2 control point.
     */
    x2: number;
    /**
     * The cubic-bezier y1 control point.
     */
    y1: number;
    /**
     * The cubic-bezier y2 control point.
     */
    y2: number;
}

/** Type guard for {@link EasingBezierValueOptions}. */
export function isEasingBezierValueOptions(value: unknown): value is EasingBezierValueOptions {
    return typeof value === 'object' && value !== null && ('t' in value && 'x1' in value && 'x2' in value && 'y1' in value && 'y2' in value);
}

/**
 * Blend the outputs of two easing functions by an amount in 0..1.
 */
export interface EasingBlendEasingOptions {
    /**
     * The first easing.
     */
    a: OsbEasing;
    /**
     * The blend amount (default `0.5`).
     */
    amount?: number | null;
    /**
     * The second easing.
     */
    b: OsbEasing;
    /**
     * The normalized time.
     */
    t: number;
}

/** Type guard for {@link EasingBlendEasingOptions}. */
export function isEasingBlendEasingOptions(value: unknown): value is EasingBlendEasingOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value && 't' in value);
}

/**
 * Compose two easing functions as outer(inner(t)).
 */
export interface EasingComposeEasingOptions {
    /**
     * The inner easing.
     */
    inner: OsbEasing;
    /**
     * The outer easing.
     */
    outer: OsbEasing;
    /**
     * The normalized time.
     */
    t: number;
}

/** Type guard for {@link EasingComposeEasingOptions}. */
export function isEasingComposeEasingOptions(value: unknown): value is EasingComposeEasingOptions {
    return typeof value === 'object' && value !== null && ('inner' in value && 'outer' in value && 't' in value);
}

/**
 * `Generator.createEasingIntensity`: build an easing intensity.
 */
export interface EasingIntensityCreateOptions {
    /**
     * The easing intensity.
     */
    intensity: number;
    /**
     * The command kinds to re-ease (default: every command).
     */
    kinds?: StoryboardCommandKind[];
}

/** Type guard for {@link EasingIntensityCreateOptions}. */
export function isEasingIntensityCreateOptions(value: unknown): value is EasingIntensityCreateOptions {
    return typeof value === 'object' && value !== null && ('intensity' in value);
}

/**
 * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
 */
export interface EasingMirrorEasingOptions {
    /**
     * The easing function.
     */
    easing: OsbEasing;
    /**
     * The normalized time.
     */
    t: number;
}

/** Type guard for {@link EasingMirrorEasingOptions}. */
export function isEasingMirrorEasingOptions(value: unknown): value is EasingMirrorEasingOptions {
    return typeof value === 'object' && value !== null && ('easing' in value && 't' in value);
}

/**
 * Run an easing forward over the first half and backward over the second.
 */
export interface EasingPingPongEasingOptions {
    /**
     * The easing function.
     */
    easing: OsbEasing;
    /**
     * The normalized time.
     */
    t: number;
}

/** Type guard for {@link EasingPingPongEasingOptions}. */
export function isEasingPingPongEasingOptions(value: unknown): value is EasingPingPongEasingOptions {
    return typeof value === 'object' && value !== null && ('easing' in value && 't' in value);
}

/**
 * Evaluate a piecewise easing remap defined by segments.
 */
export interface EasingRemapEasingOptions {
    /**
     * The piecewise remap segments.
     */
    segments: EasingSegment[];
    /**
     * The normalized time.
     */
    t: number;
}

/** Type guard for {@link EasingRemapEasingOptions}. */
export function isEasingRemapEasingOptions(value: unknown): value is EasingRemapEasingOptions {
    return typeof value === 'object' && value !== null && ('segments' in value && 't' in value);
}

/**
 * Tile an easing function a number of times across normalized time.
 */
export interface EasingRepeatEasingOptions {
    /**
     * The repeat count (default `2`).
     */
    count?: number | null;
    /**
     * The easing function.
     */
    easing: OsbEasing;
    /**
     * The normalized time.
     */
    t: number;
}

/** Type guard for {@link EasingRepeatEasingOptions}. */
export function isEasingRepeatEasingOptions(value: unknown): value is EasingRepeatEasingOptions {
    return typeof value === 'object' && value !== null && ('easing' in value && 't' in value);
}

/**
 * Time-reverse an easing function while keeping the endpoints fixed.
 */
export interface EasingReverseEasingOptions {
    /**
     * The easing function.
     */
    easing: OsbEasing;
    /**
     * The normalized time.
     */
    t: number;
}

/** Type guard for {@link EasingReverseEasingOptions}. */
export function isEasingReverseEasingOptions(value: unknown): value is EasingReverseEasingOptions {
    return typeof value === 'object' && value !== null && ('easing' in value && 't' in value);
}

/**
 * Sample a cubic-bezier easing curve into a list of values.
 */
export interface EasingSampleBezierOptions {
    /**
     * The sample count (default `8`).
     */
    count?: number | null;
    /**
     * The cubic-bezier x1 control point.
     */
    x1: number;
    /**
     * The cubic-bezier x2 control point.
     */
    x2: number;
    /**
     * The cubic-bezier y1 control point.
     */
    y1: number;
    /**
     * The cubic-bezier y2 control point.
     */
    y2: number;
}

/** Type guard for {@link EasingSampleBezierOptions}. */
export function isEasingSampleBezierOptions(value: unknown): value is EasingSampleBezierOptions {
    return typeof value === 'object' && value !== null && ('x1' in value && 'x2' in value && 'y1' in value && 'y2' in value);
}

/**
 * Sample a named easing function into a list of evenly spaced values.
 */
export interface EasingSampleEasingOptions {
    /**
     * The sample count (default `8`).
     */
    count?: number | null;
    /**
     * The easing function.
     */
    easing: OsbEasing;
}

/** Type guard for {@link EasingSampleEasingOptions}. */
export function isEasingSampleEasingOptions(value: unknown): value is EasingSampleEasingOptions {
    return typeof value === 'object' && value !== null && ('easing' in value);
}

/**
 * Return the stagger offset for an element index and step.
 */
export interface EasingStaggerEasingOptions {
    /**
     * The stagger index.
     */
    index: number;
    /**
     * The stagger step.
     */
    step: number;
}

/** Type guard for {@link EasingStaggerEasingOptions}. */
export function isEasingStaggerEasingOptions(value: unknown): value is EasingStaggerEasingOptions {
    return typeof value === 'object' && value !== null && ('index' in value && 'step' in value);
}

/**
 * Evaluate an easing over a subrange by remapping normalized time before applying it.
 */
export interface EasingStretchEasingOptions {
    /**
     * The easing function.
     */
    easing: OsbEasing;
    /**
     * The remap range start.
     */
    from: number;
    /**
     * The normalized time.
     */
    t: number;
    /**
     * The remap range end.
     */
    to: number;
}

/** Type guard for {@link EasingStretchEasingOptions}. */
export function isEasingStretchEasingOptions(value: unknown): value is EasingStretchEasingOptions {
    return typeof value === 'object' && value !== null && ('easing' in value && 'from' in value && 't' in value && 'to' in value);
}

/**
 * A named-or-custom easing evaluation request.
 */
export interface EasingValueOptions {
    /**
     * The easing function or custom cubic-bezier curve.
     */
    easing?: CommandEasing;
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
    codec?: VideoCodec | null;
    /**
     * The constant-rate-factor quality (`0`-`51`; lower is better).
     */
    crf?: number | null;
    /**
     * The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
     */
    ffmpegPath?: string | null;
    /**
     * The `ffprobe` executable for this call (default: `Media.setTools`, then next to
     * `ffmpeg`, then `PATH`).
     */
    ffprobePath?: string | null;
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
    pixelFormat?: PixelFormat | null;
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
     * Optional writer/export settings.
     */
    exportSettings?: ExportSettings | null;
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
     * Optional writer/export settings.
     */
    exportSettings?: ExportSettings | null;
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
     * The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
     */
    ffmpegPath?: string | null;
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
     * The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
     */
    ffmpegPath?: string | null;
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
    pixelFormat?: PixelFormat | null;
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
     * The easing applied across the bins.
     */
    easing?: OsbEasing | null;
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
 * A frame-load analysis request for the storyboard model.
 */
export interface FrameStatsRequestOptions {
    /**
     * How the frames are sampled (every 100ms over the storyboard by default).
     */
    options?: FrameStatsOptions | null;
    /**
     * The storyboard model.
     */
    storyboard: Storyboard;
}

/** Type guard for {@link FrameStatsRequestOptions}. */
export function isFrameStatsRequestOptions(value: unknown): value is FrameStatsRequestOptions {
    return typeof value === 'object' && value !== null && ('storyboard' in value);
}

/**
 * `Generator.createGenerateFilter`: build an include or exclude filter.
 */
export interface GenerateFilterCreateOptions {
    /**
     * Stored object ids.
     */
    ids?: number[];
    /**
     * Command kinds.
     */
    kinds?: StoryboardCommandKind[];
    /**
     * Storyboard layer identifiers.
     */
    layers?: string[];
    /**
     * Sprite or object names.
     */
    names?: string[];
    /**
     * Sprite texture paths.
     */
    texturePaths?: string[];
}

/** Type guard for {@link GenerateFilterCreateOptions}. */
export function isGenerateFilterCreateOptions(value: unknown): value is GenerateFilterCreateOptions {
    return typeof value === 'object' && value !== null && ('ids' in value || 'kinds' in value || 'layers' in value || 'names' in value || 'texturePaths' in value);
}

/**
 * `Generator.createGenerateOptions`: build generate options.
 */
export interface GenerateOptionsCreateOptions {
    /**
     * Use Adobe After Effects disk-cache composition frames (default true).
     */
    adobeDiskCache?: boolean;
    /**
     * Additional Adobe After Effects disk-cache folders to search.
     */
    adobeDiskCacheDirectories?: string[];
    /**
     * Adobe After Effects disk-cache folder (created when missing).
     */
    adobeDiskCacheDirectory?: string | null;
    /**
     * Render resolution multiplier for generated animation frames.
     */
    animationScale?: number | null;
    /**
     * Processing backend preference (`auto`/`cpu`/`gpu`).
     */
    backend?: ProcessingBackend;
    /**
     * Cache generated results in the shared memory/disk cache (true by
     * default; false disables cache reads and writes).
     */
    cache?: boolean;
    /**
     * Cache folder paths.
     */
    cacheDirectories?: string[];
    /**
     * Explicit logical CPU core indices.
     */
    cpuCores?: number[];
    /**
     * Store generated artifacts in a disk cache.
     */
    diskCache?: boolean;
    /**
     * Converts selected easings into sampled linear commands (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * Easing intensities, from `Generator.createEasingIntensity`.
     */
    easingIntensities?: EasingIntensity[];
    /**
     * What to drop, from `Generator.createGenerateFilter`.
     */
    exclude?: GenerateFilter | null;
    /**
     * Preferred GPU adapter name substring.
     */
    gpuAdapter?: string | null;
    /**
     * Explicit GPU adapter index.
     */
    gpuIndex?: number | null;
    /**
     * Enable GPU hardware acceleration where available (default true; false
     * forces CPU processing and reports GPU-only effects as skipped).
     */
    hardwareAcceleration?: boolean;
    /**
     * What to keep, from `Generator.createGenerateFilter`.
     */
    include?: GenerateFilter | null;
    /**
     * Loop groups, from `Generator.createCommandLoop`.
     */
    loops?: CommandLoop[];
    /**
     * Maximum CPU worker threads.
     */
    maxCpuCores?: number | null;
    /**
     * Maximum GPU frames allowed in flight.
     */
    maxGpuFrames?: number | null;
    /**
     * Maximum GPU VRAM budget in MiB.
     */
    maxGpuVramMb?: number | null;
    /**
     * Maximum CPU memory budget in MiB.
     */
    maxMemoryMb?: number | null;
    /**
     * Generate concurrently with multiple threads (default `true`).
     */
    multithreaded?: boolean;
    /**
     * Time offsets, from `Generator.createCommandOffset`.
     */
    offsets?: CommandOffset[];
    /**
     * How 3D layers and cameras are projected (`auto`/`flat2d`/
     * `orthographic`/`perspective`).
     */
    projection?: AeProjectionMode;
    /**
     * Fade/clip layers near or behind the camera (default true).
     */
    projectionDepthFade?: boolean;
    /**
     * Perspective-correctly warp baked 3D textures into screen space (default
     * true).
     */
    projectionWarp?: boolean;
    /**
     * The command sampling, from `Generator.createSampling`.
     */
    sampling?: CommandSampling | null;
    /**
     * Render resolution multiplier for generated sprites.
     */
    spriteScale?: number | null;
    /**
     * The sample step in milliseconds for baked objects.
     */
    timeStep?: number | null;
}

/** Type guard for {@link GenerateOptionsCreateOptions}. */
export function isGenerateOptionsCreateOptions(value: unknown): value is GenerateOptionsCreateOptions {
    return typeof value === 'object' && value !== null && ('adobeDiskCache' in value || 'adobeDiskCacheDirectories' in value || 'adobeDiskCacheDirectory' in value || 'animationScale' in value || 'backend' in value || 'cache' in value || 'cacheDirectories' in value || 'cpuCores' in value || 'diskCache' in value || 'easingBake' in value || 'easingIntensities' in value || 'exclude' in value || 'gpuAdapter' in value || 'gpuIndex' in value || 'hardwareAcceleration' in value || 'include' in value || 'loops' in value || 'maxCpuCores' in value || 'maxGpuFrames' in value || 'maxGpuVramMb' in value || 'maxMemoryMb' in value || 'multithreaded' in value || 'offsets' in value || 'projection' in value || 'projectionDepthFade' in value || 'projectionWarp' in value || 'sampling' in value || 'spriteScale' in value || 'timeStep' in value);
}

/**
 * A generator runtime difficulty assignment request.
 */
export interface GeneratorAssignDifficultyOptions {
    /**
     * The `.osu` beatmap difficulty to assign.
     */
    beatmap: Beatmap;
    /**
     * The target mapset name (defaults to the active mapset).
     */
    mapset?: string | null;
    /**
     * Whether to activate the difficulty (default `true`).
     */
    select?: boolean | null;
    /**
     * The target timeline index (defaults to the active timeline).
     */
    timeline?: number | null;
}

/** Type guard for {@link GeneratorAssignDifficultyOptions}. */
export function isGeneratorAssignDifficultyOptions(value: unknown): value is GeneratorAssignDifficultyOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value);
}

/**
 * A generator runtime mapset assignment request.
 */
export interface GeneratorAssignMapsetOptions {
    /**
     * The mapset to assign.
     */
    mapset: Mapset;
    /**
     * Whether to activate the mapset (default `true`).
     */
    select?: boolean | null;
    /**
     * The target timeline index (defaults to the active timeline).
     */
    timeline?: number | null;
}

/** Type guard for {@link GeneratorAssignMapsetOptions}. */
export function isGeneratorAssignMapsetOptions(value: unknown): value is GeneratorAssignMapsetOptions {
    return typeof value === 'object' && value !== null && ('mapset' in value);
}

/**
 * Create a 2D camera value for a generator runtime.
 */
export interface GeneratorCamera2dCreateOptions {
    /**
     * An optional camera selection index.
     */
    index?: number | null;
    /**
     * An optional camera name for generator lookups.
     */
    name?: string | null;
}

/** Type guard for {@link GeneratorCamera2dCreateOptions}. */
export function isGeneratorCamera2dCreateOptions(value: unknown): value is GeneratorCamera2dCreateOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'name' in value);
}

/**
 * Create a 3D camera value for a generator runtime.
 */
export interface GeneratorCamera3dCreateOptions {
    /**
     * An optional camera selection index.
     */
    index?: number | null;
    /**
     * The 3D projection kind (default perspective).
     */
    kind?: Camera3dKind | null;
    /**
     * An optional camera name for generator lookups.
     */
    name?: string | null;
}

/** Type guard for {@link GeneratorCamera3dCreateOptions}. */
export function isGeneratorCamera3dCreateOptions(value: unknown): value is GeneratorCamera3dCreateOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'kind' in value || 'name' in value);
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
     * The filesystem context (`native` or `memory`; default `native`).
     */
    filesystem?: FilesystemContext | IOContext | null;
    /**
     * The storyboard height in pixels (default `480`).
     */
    height?: number | null;
    /**
     * The mapset root directory.
     */
    mapsetPath?: string | null;
    /**
     * Whether the effect is marked multithreaded (default `true`).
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
    /**
     * The storyboard width in pixels (default `640`).
     */
    width?: number | null;
}

/** Type guard for {@link GeneratorContextOptions}. */
export function isGeneratorContextOptions(value: unknown): value is GeneratorContextOptions {
    return typeof value === 'object' && value !== null && ('baseName' in value || 'filesystem' in value || 'height' in value || 'mapsetPath' in value || 'multithreaded' in value || 'name' in value || 'projectPath' in value || 'randomSeed' in value || 'storyboardFolder' in value || 'width' in value);
}

/**
 * `Generator.generate`: options for the built storyboard.
 */
export interface GeneratorGenerateOptions {
    /**
     * The generate options (time step, sampling, filters, easing intensities,
     * offsets and loops), from `Generator.createGenerateOptions`.
     */
    options?: GenerateOptions | null;
}

/** Type guard for {@link GeneratorGenerateOptions}. */
export function isGeneratorGenerateOptions(value: unknown): value is GeneratorGenerateOptions {
    return typeof value === 'object' && value !== null && ('options' in value);
}

/**
 * A generator runtime difficulty selection request.
 */
export interface GeneratorSelectDifficultyOptions {
    /**
     * The difficulty name (`.osu` `version`) to activate.
     */
    difficulty: string;
    /**
     * The mapset name (defaults to the active mapset).
     */
    mapset?: string | null;
    /**
     * The target timeline index (defaults to the active timeline).
     */
    timeline?: number | null;
}

/** Type guard for {@link GeneratorSelectDifficultyOptions}. */
export function isGeneratorSelectDifficultyOptions(value: unknown): value is GeneratorSelectDifficultyOptions {
    return typeof value === 'object' && value !== null && ('difficulty' in value);
}

/**
 * A generator runtime mapset selection request.
 */
export interface GeneratorSelectMapsetOptions {
    /**
     * The mapset name to activate.
     */
    name: string;
    /**
     * The target timeline index (defaults to the active timeline).
     */
    timeline?: number | null;
}

/** Type guard for {@link GeneratorSelectMapsetOptions}. */
export function isGeneratorSelectMapsetOptions(value: unknown): value is GeneratorSelectMapsetOptions {
    return typeof value === 'object' && value !== null && ('name' in value);
}

/**
 * Wire request for `Generator.createTimeline` with its payload fields.
 */
export interface GeneratorTimelineCreateOptions {
    /**
     * The timeline's selection index.
     */
    index?: number | null;
    /**
     * An optional label for the timeline.
     */
    name?: string | null;
}

/** Type guard for {@link GeneratorTimelineCreateOptions}. */
export function isGeneratorTimelineCreateOptions(value: unknown): value is GeneratorTimelineCreateOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'name' in value);
}

/**
 * A generator runtime timeline context info query.
 */
export interface GeneratorTimelineInfoOptions {
    /**
     * The time in milliseconds used for the BPM sample (default `0`).
     */
    time?: number | null;
    /**
     * The target timeline index (defaults to the active timeline).
     */
    timeline?: number | null;
}

/** Type guard for {@link GeneratorTimelineInfoOptions}. */
export function isGeneratorTimelineInfoOptions(value: unknown): value is GeneratorTimelineInfoOptions {
    return typeof value === 'object' && value !== null && ('time' in value || 'timeline' in value);
}

/**
 * A generator runtime timeline reference/selection request.
 */
export interface GeneratorTimelineSelectOptions {
    /**
     * The timeline index to select (by list position when `name` is absent).
     */
    index?: number | null;
    /**
     * The timeline name to select.
     */
    name?: string | null;
}

/** Type guard for {@link GeneratorTimelineSelectOptions}. */
export function isGeneratorTimelineSelectOptions(value: unknown): value is GeneratorTimelineSelectOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'name' in value);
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
     * The easing applied across the bins.
     */
    easing?: OsbEasing | null;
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
     * A custom storyboard bounds rectangle (defaults to the widescreen area).
     */
    bounds?: Box2 | null;
    /**
     * An additional origin offset in texture pixels.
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
     * The easing function or custom cubic-bezier curve.
     */
    easing?: CommandEasing;
    /**
     * The typed end value (scalar, point, color or parameter).
     */
    end?: CommandValue | null;
    /**
     * The command end time in milliseconds.
     */
    endTime: number;
    /**
     * The command kind.
     */
    kind: CommandRequestKind;
    /**
     * The parameter kind for a `parameter` command.
     */
    parameter?: ParameterType | null;
    /**
     * The typed start value (scalar, point, color or parameter).
     */
    start?: CommandValue | null;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link GroupCommandOptions}. */
export function isGroupCommandOptions(value: unknown): value is GroupCommandOptions {
    return typeof value === 'object' && value !== null && ('endTime' in value && 'kind' in value && 'startTime' in value);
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
     * The new initial origin anchor offset.
     */
    anchor?: Vector2 | null;
    /**
     * The new initial color tint.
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
     * The new initial position.
     */
    position?: Vector2 | null;
    /**
     * The new initial rotation in radians.
     */
    rotation?: number | null;
    /**
     * The new initial scale.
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
 * A request to apply one scalar adjustment to an image.
 */
export interface ImageAdjustOptions {
    /**
     * The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     */
    amount: number;
    /**
     * The output image path (its extension selects the format).
     */
    output: string;
    /**
     * The input image path.
     */
    path: string;
}

/** Type guard for {@link ImageAdjustOptions}. */
export function isImageAdjustOptions(value: unknown): value is ImageAdjustOptions {
    return typeof value === 'object' && value !== null && ('amount' in value && 'output' in value && 'path' in value);
}

/**
 * A request to create a bevel effect.
 */
export interface ImageBevelCreateOptions {
    /**
     * The highlight colour (lit from the top-left).
     */
    highlight: ImageColor;
    /**
     * The shadow colour (away from the light).
     */
    shadow: ImageColor;
    /**
     * The bevel strength in `0..=255`.
     */
    strength: number;
}

/** Type guard for {@link ImageBevelCreateOptions}. */
export function isImageBevelCreateOptions(value: unknown): value is ImageBevelCreateOptions {
    return typeof value === 'object' && value !== null && ('highlight' in value && 'shadow' in value && 'strength' in value);
}

/**
 * A request to bevel an image's alpha edges.
 */
export interface ImageBevelOptions {
    /**
     * The highlight colour (lit from the top-left).
     */
    highlight: ImageColor;
    /**
     * The output image path (its extension selects the format).
     */
    output: string;
    /**
     * The input image path.
     */
    path: string;
    /**
     * The shadow colour (away from the light).
     */
    shadow: ImageColor;
    /**
     * The bevel strength in `0..=255`.
     */
    strength: number;
}

/** Type guard for {@link ImageBevelOptions}. */
export function isImageBevelOptions(value: unknown): value is ImageBevelOptions {
    return typeof value === 'object' && value !== null && ('highlight' in value && 'output' in value && 'path' in value && 'shadow' in value && 'strength' in value);
}

/**
 * A request to create an 8-bit RGBA image color.
 */
export interface ImageColorCreateOptions {
    /**
     * The alpha channel.
     */
    a: number;
    /**
     * The blue channel.
     */
    b: number;
    /**
     * The green channel.
     */
    g: number;
    /**
     * The red channel.
     */
    r: number;
}

/** Type guard for {@link ImageColorCreateOptions}. */
export function isImageColorCreateOptions(value: unknown): value is ImageColorCreateOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value && 'g' in value && 'r' in value);
}

/**
 * A request to create a drop-shadow effect.
 */
export interface ImageDropShadowCreateOptions {
    /**
     * The Gaussian blur radius.
     */
    blur: number;
    /**
     * The shadow colour.
     */
    color: ImageColor;
    /**
     * The horizontal offset in pixels.
     */
    offsetX: number;
    /**
     * The vertical offset in pixels.
     */
    offsetY: number;
}

/** Type guard for {@link ImageDropShadowCreateOptions}. */
export function isImageDropShadowCreateOptions(value: unknown): value is ImageDropShadowCreateOptions {
    return typeof value === 'object' && value !== null && ('blur' in value && 'color' in value && 'offsetX' in value && 'offsetY' in value);
}

/**
 * A request to draw a drop shadow behind an image.
 */
export interface ImageDropShadowOptions {
    /**
     * The Gaussian blur radius.
     */
    blur: number;
    /**
     * The shadow colour.
     */
    color: ImageColor;
    /**
     * The horizontal offset in pixels.
     */
    offsetX: number;
    /**
     * The vertical offset in pixels.
     */
    offsetY: number;
    /**
     * The output image path (its extension selects the format).
     */
    output: string;
    /**
     * The input image path.
     */
    path: string;
}

/** Type guard for {@link ImageDropShadowOptions}. */
export function isImageDropShadowOptions(value: unknown): value is ImageDropShadowOptions {
    return typeof value === 'object' && value !== null && ('blur' in value && 'color' in value && 'offsetX' in value && 'offsetY' in value && 'output' in value && 'path' in value);
}

/**
 * A request to apply a parameterless filter to an image.
 */
export interface ImageFilterOptions {
    /**
     * The output image path (its extension selects the format).
     */
    output: string;
    /**
     * The input image path.
     */
    path: string;
}

/** Type guard for {@link ImageFilterOptions}. */
export function isImageFilterOptions(value: unknown): value is ImageFilterOptions {
    return typeof value === 'object' && value !== null && ('output' in value && 'path' in value);
}

/**
 * A request to create a glow effect.
 */
export interface ImageGlowCreateOptions {
    /**
     * The glow colour.
     */
    color: ImageColor;
    /**
     * The Gaussian blur radius.
     */
    radius: number;
}

/** Type guard for {@link ImageGlowCreateOptions}. */
export function isImageGlowCreateOptions(value: unknown): value is ImageGlowCreateOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'radius' in value);
}

/**
 * A request to draw a glow behind an image.
 */
export interface ImageGlowOptions {
    /**
     * The glow colour.
     */
    color: ImageColor;
    /**
     * The output image path (its extension selects the format).
     */
    output: string;
    /**
     * The input image path.
     */
    path: string;
    /**
     * The Gaussian blur radius.
     */
    radius: number;
}

/** Type guard for {@link ImageGlowOptions}. */
export function isImageGlowOptions(value: unknown): value is ImageGlowOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'output' in value && 'path' in value && 'radius' in value);
}

/**
 * A request to create a gradient-map effect.
 */
export interface ImageGradientMapCreateOptions {
    /**
     * The colour mapped to black.
     */
    black: ImageColor;
    /**
     * The colour mapped to white.
     */
    white: ImageColor;
}

/** Type guard for {@link ImageGradientMapCreateOptions}. */
export function isImageGradientMapCreateOptions(value: unknown): value is ImageGradientMapCreateOptions {
    return typeof value === 'object' && value !== null && ('black' in value && 'white' in value);
}

/**
 * A request to remap an image's luminance between two colors.
 */
export interface ImageGradientMapOptions {
    /**
     * The colour mapped to black.
     */
    black: ImageColor;
    /**
     * The output image path (its extension selects the format).
     */
    output: string;
    /**
     * The input image path.
     */
    path: string;
    /**
     * The colour mapped to white.
     */
    white: ImageColor;
}

/** Type guard for {@link ImageGradientMapOptions}. */
export function isImageGradientMapOptions(value: unknown): value is ImageGradientMapOptions {
    return typeof value === 'object' && value !== null && ('black' in value && 'output' in value && 'path' in value && 'white' in value);
}

/**
 * A request to create an outline effect.
 */
export interface ImageOutlineCreateOptions {
    /**
     * The outline colour.
     */
    color: ImageColor;
    /**
     * The outline width in pixels.
     */
    width: number;
}

/** Type guard for {@link ImageOutlineCreateOptions}. */
export function isImageOutlineCreateOptions(value: unknown): value is ImageOutlineCreateOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'width' in value);
}

/**
 * A request to draw an outline behind an image.
 */
export interface ImageOutlineOptions {
    /**
     * The outline colour.
     */
    color: ImageColor;
    /**
     * The output image path (its extension selects the format).
     */
    output: string;
    /**
     * The input image path.
     */
    path: string;
    /**
     * The outline width in pixels.
     */
    width: number;
}

/** Type guard for {@link ImageOutlineOptions}. */
export function isImageOutlineOptions(value: unknown): value is ImageOutlineOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'output' in value && 'path' in value && 'width' in value);
}

/**
 * A request to create a pattern effect.
 */
export interface ImagePatternCreateOptions {
    /**
     * The pattern colour.
     */
    color: ImageColor;
    /**
     * The pattern kind.
     */
    kind: ImagePatternKind;
    /**
     * The pattern opacity in `0.0..=1.0`.
     */
    opacity: number;
    /**
     * The cell size in pixels.
     */
    size: number;
}

/** Type guard for {@link ImagePatternCreateOptions}. */
export function isImagePatternCreateOptions(value: unknown): value is ImagePatternCreateOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'kind' in value && 'opacity' in value && 'size' in value);
}

/**
 * A request to overlay a repeating pattern on an image.
 */
export interface ImagePatternOptions {
    /**
     * The pattern colour.
     */
    color: ImageColor;
    /**
     * The pattern kind.
     */
    kind: ImagePatternKind;
    /**
     * The pattern opacity in `0.0..=1.0`.
     */
    opacity: number;
    /**
     * The output image path (its extension selects the format).
     */
    output: string;
    /**
     * The input image path.
     */
    path: string;
    /**
     * The cell size in pixels.
     */
    size: number;
}

/** Type guard for {@link ImagePatternOptions}. */
export function isImagePatternOptions(value: unknown): value is ImagePatternOptions {
    return typeof value === 'object' && value !== null && ('color' in value && 'kind' in value && 'opacity' in value && 'output' in value && 'path' in value && 'size' in value);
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
 * A request to resize an image (a missing side keeps the aspect ratio).
 */
export interface ImageResizeOptions {
    /**
     * The target height in pixels.
     */
    height?: number | null;
    /**
     * The output image path (its extension selects the format).
     */
    output: string;
    /**
     * The input image path.
     */
    path: string;
    /**
     * The target width in pixels.
     */
    width?: number | null;
}

/** Type guard for {@link ImageResizeOptions}. */
export function isImageResizeOptions(value: unknown): value is ImageResizeOptions {
    return typeof value === 'object' && value !== null && ('output' in value && 'path' in value);
}

/**
 * `ImportPlan.baseName`.
 */
export interface ImportPlanBaseNameOptions {
    /**
     * The beatmap artist.
     */
    artist?: string | null;
    /**
     * The mapset folder name (e.g. `37292 Chata - Remind`).
     */
    mapset: string;
    /**
     * The beatmap title.
     */
    title?: string | null;
}

/** Type guard for {@link ImportPlanBaseNameOptions}. */
export function isImportPlanBaseNameOptions(value: unknown): value is ImportPlanBaseNameOptions {
    return typeof value === 'object' && value !== null && ('mapset' in value);
}

/**
 * `ImportPlan.create`.
 */
export interface ImportPlanCreateOptions {
    /**
     * The plan options.
     */
    options?: ImportPlanOptions | null;
    /**
     * The storyboard to import (e.g. from `Parsing.parseStoryboard`).
     */
    storyboard: Storyboard;
}

/** Type guard for {@link ImportPlanCreateOptions}. */
export function isImportPlanCreateOptions(value: unknown): value is ImportPlanCreateOptions {
    return typeof value === 'object' && value !== null && ('storyboard' in value);
}

/**
 * `ImportPlan.estimate`.
 */
export interface ImportPlanEstimateOptions {
    /**
     * At most this many layers per composition (`0`/absent = no cap).
     */
    maxLayersPerComp?: number | null;
    /**
     * The plan to estimate.
     */
    plan: ImportPlan;
}

/** Type guard for {@link ImportPlanEstimateOptions}. */
export function isImportPlanEstimateOptions(value: unknown): value is ImportPlanEstimateOptions {
    return typeof value === 'object' && value !== null && ('plan' in value);
}

/**
 * `ImportPlan.fromAeProject`.
 */
export interface ImportPlanFromAeProjectOptions {
    /**
     * Generate options applied to the layers' keyframes before baking: per-kind
     * sampling, kind filters, easing intensities, offsets and loops.
     */
    generate?: GenerateOptions | null;
    /**
     * The baking options.
     */
    options?: AeStoryboardOptions | null;
    /**
     * The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     */
    project: AeProject;
}

/** Type guard for {@link ImportPlanFromAeProjectOptions}. */
export function isImportPlanFromAeProjectOptions(value: unknown): value is ImportPlanFromAeProjectOptions {
    return typeof value === 'object' && value !== null && ('project' in value);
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
 * `IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.
 */
export interface InjectOsuEventsOptions {
    /**
     * Optional writer/export settings.
     */
    exportSettings?: ExportSettings | null;
    /**
     * Only the objects on these osu! layers (difficulty-specific layers); every
     * layer when empty.
     */
    layers?: OsbLayer[];
    /**
     * The `.osu` file text.
     */
    osu: string;
    /**
     * The storyboard whose events are written.
     */
    storyboard: Storyboard;
}

/** Type guard for {@link InjectOsuEventsOptions}. */
export function isInjectOsuEventsOptions(value: unknown): value is InjectOsuEventsOptions {
    return typeof value === 'object' && value !== null && ('osu' in value && 'storyboard' in value);
}

/**
 * A request to create a unique temporary directory.
 */
export interface IoCreateTempDirOptions {
    /**
     * The directory-name prefix (default `osbtk`).
     */
    prefix?: string | null;
}

/** Type guard for {@link IoCreateTempDirOptions}. */
export function isIoCreateTempDirOptions(value: unknown): value is IoCreateTempDirOptions {
    return typeof value === 'object' && value !== null && ('prefix' in value);
}

/**
 * A request to list a directory's entries with their stats.
 */
export interface IoListEntriesOptions {
    /**
     * The directory path.
     */
    path: string;
    /**
     * Whether to include everything below the directory (default `false`).
     */
    recursive?: boolean | null;
}

/** Type guard for {@link IoListEntriesOptions}. */
export function isIoListEntriesOptions(value: unknown): value is IoListEntriesOptions {
    return typeof value === 'object' && value !== null && ('path' in value);
}

/**
 * A request to read the next chunk of an open read stream.
 */
export interface IoReadStreamChunkOptions {
    /**
     * The stream session id returned by `IO.openReadStream`.
     */
    id: string;
    /**
     * The maximum number of bytes to return (default 65536).
     */
    maxBytes?: number | null;
}

/** Type guard for {@link IoReadStreamChunkOptions}. */
export function isIoReadStreamChunkOptions(value: unknown): value is IoReadStreamChunkOptions {
    return typeof value === 'object' && value !== null && ('id' in value);
}

/**
 * A request to set when a file was last modified.
 */
export interface IoSetModifiedOptions {
    /**
     * The modification time in milliseconds since the Unix epoch (default: now).
     */
    modifiedMs?: number | null;
    /**
     * The file path.
     */
    path: string;
}

/** Type guard for {@link IoSetModifiedOptions}. */
export function isIoSetModifiedOptions(value: unknown): value is IoSetModifiedOptions {
    return typeof value === 'object' && value !== null && ('path' in value);
}

/**
 * A request naming an open stream session.
 */
export interface IoStreamIdOptions {
    /**
     * The stream session id.
     */
    id: string;
}

/** Type guard for {@link IoStreamIdOptions}. */
export function isIoStreamIdOptions(value: unknown): value is IoStreamIdOptions {
    return typeof value === 'object' && value !== null && ('id' in value);
}

/**
 * A request for a unique path inside the temporary directory.
 */
export interface IoTempPathOptions {
    /**
     * The file-name prefix (default `osbtk`).
     */
    prefix?: string | null;
}

/** Type guard for {@link IoTempPathOptions}. */
export function isIoTempPathOptions(value: unknown): value is IoTempPathOptions {
    return typeof value === 'object' && value !== null && ('prefix' in value);
}

/**
 * A request to copy or rename a path.
 */
export interface IoTransferOptions {
    /**
     * The source path.
     */
    from: string;
    /**
     * The destination path.
     */
    to: string;
}

/** Type guard for {@link IoTransferOptions}. */
export function isIoTransferOptions(value: unknown): value is IoTransferOptions {
    return typeof value === 'object' && value !== null && ('from' in value && 'to' in value);
}

/**
 * A request to write or append a blob to a file.
 */
export interface IoWriteBlobOptions {
    /**
     * The blob to write.
     */
    blob: IoBlob;
    /**
     * The destination file path.
     */
    path: string;
}

/** Type guard for {@link IoWriteBlobOptions}. */
export function isIoWriteBlobOptions(value: unknown): value is IoWriteBlobOptions {
    return typeof value === 'object' && value !== null && ('blob' in value && 'path' in value);
}

/**
 * A request to write or append a byte buffer to a file.
 */
export interface IoWriteBufferOptions {
    /**
     * The buffer to write.
     */
    buffer: IoBuffer;
    /**
     * The destination file path.
     */
    path: string;
}

/** Type guard for {@link IoWriteBufferOptions}. */
export function isIoWriteBufferOptions(value: unknown): value is IoWriteBufferOptions {
    return typeof value === 'object' && value !== null && ('buffer' in value && 'path' in value);
}

/**
 * A request to write raw bytes to a file.
 */
export interface IoWriteOptions {
    /**
     * The bytes to write.
     */
    content: number[];
    /**
     * The destination file path.
     */
    path: string;
}

/** Type guard for {@link IoWriteOptions}. */
export function isIoWriteOptions(value: unknown): value is IoWriteOptions {
    return typeof value === 'object' && value !== null && ('content' in value && 'path' in value);
}

/**
 * A request to append a chunk to an open write stream.
 */
export interface IoWriteStreamChunkOptions {
    /**
     * The bytes to append to the stream.
     */
    content: number[];
    /**
     * The stream session id returned by `IO.openWriteStream`.
     */
    id: string;
}

/** Type guard for {@link IoWriteStreamChunkOptions}. */
export function isIoWriteStreamChunkOptions(value: unknown): value is IoWriteStreamChunkOptions {
    return typeof value === 'object' && value !== null && ('content' in value && 'id' in value);
}

/**
 * A request to write UTF-8 text to a file.
 */
export interface IoWriteTextOptions {
    /**
     * The UTF-8 text to write.
     */
    content: string;
    /**
     * The destination file path.
     */
    path: string;
}

/** Type guard for {@link IoWriteTextOptions}. */
export function isIoWriteTextOptions(value: unknown): value is IoWriteTextOptions {
    return typeof value === 'object' && value !== null && ('content' in value && 'path' in value);
}

/**
 * Snap keyframe times to a beat grid with optional offset and subdivision.
 */
export interface KeyframeAlignKeyframesOptions {
    /**
     * The alignment beat duration.
     */
    beat?: number | null;
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The alignment offset.
     */
    offset?: number | null;
    /**
     * The alignment subdivision.
     */
    subdivision?: number | null;
}

/** Type guard for {@link KeyframeAlignKeyframesOptions}. */
export function isKeyframeAlignKeyframesOptions(value: unknown): value is KeyframeAlignKeyframesOptions {
    return typeof value === 'object' && value !== null && ('beat' in value || 'channel' in value || 'commands' in value || 'kind' in value || 'offset' in value || 'subdivision' in value);
}

/**
 * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
 */
export interface KeyframeEaseKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The easing function.
     */
    easing: CommandEasing;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The sample count.
     */
    samples?: number | null;
}

/** Type guard for {@link KeyframeEaseKeyframesOptions}. */
export function isKeyframeEaseKeyframesOptions(value: unknown): value is KeyframeEaseKeyframesOptions {
    return typeof value === 'object' && value !== null && ('easing' in value);
}

/**
 * Collapse a keyframe channel to a constant value using the chosen mode.
 */
export interface KeyframeFlattenOptions {
    /**
     * The channel axis.
     */
    axis?: ChannelAxis | null;
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The flatten mode.
     */
    mode?: FlattenMode | null;
    /**
     * The constant value when `mode` is `value`.
     */
    value?: number | null;
}

/** Type guard for {@link KeyframeFlattenOptions}. */
export function isKeyframeFlattenOptions(value: unknown): value is KeyframeFlattenOptions {
    return typeof value === 'object' && value !== null && ('axis' in value || 'channel' in value || 'commands' in value || 'kind' in value || 'mode' in value || 'value' in value);
}

/**
 * Repeat a keyframe channel several times, optionally ping-ponging copies.
 */
export interface KeyframeLoopKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The repeat count.
     */
    count?: number | null;
    /**
     * The range end time.
     */
    end?: number | null;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * Whether repeats ping-pong.
     */
    pingPong?: boolean | null;
    /**
     * The range start time.
     */
    start?: number | null;
}

/** Type guard for {@link KeyframeLoopKeyframesOptions}. */
export function isKeyframeLoopKeyframesOptions(value: unknown): value is KeyframeLoopKeyframesOptions {
    return typeof value === 'object' && value !== null && ('channel' in value || 'commands' in value || 'count' in value || 'end' in value || 'kind' in value || 'pingPong' in value || 'start' in value);
}

/**
 * Blend a second keyframe channel into the first by the requested amount.
 */
export interface KeyframeMergeKeyframesOptions {
    /**
     * The merge amount.
     */
    amount?: number | null;
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The second keyframe channel.
     */
    other: Channel2d;
}

/** Type guard for {@link KeyframeMergeKeyframesOptions}. */
export function isKeyframeMergeKeyframesOptions(value: unknown): value is KeyframeMergeKeyframesOptions {
    return typeof value === 'object' && value !== null && ('other' in value);
}

/**
 * Reflect keyframe values about a pivot value.
 */
export interface KeyframeMirrorOptions {
    /**
     * The channel axis.
     */
    axis?: ChannelAxis | null;
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The mirror pivot value.
     */
    pivot?: number | null;
}

/** Type guard for {@link KeyframeMirrorOptions}. */
export function isKeyframeMirrorOptions(value: unknown): value is KeyframeMirrorOptions {
    return typeof value === 'object' && value !== null && ('axis' in value || 'channel' in value || 'commands' in value || 'kind' in value || 'pivot' in value);
}

/**
 * Offset keyframe values by a scalar delta or a delta channel.
 */
export interface KeyframeOffsetKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The offset delta.
     */
    delta?: number | null;
    /**
     * A delta channel for offsetting.
     */
    deltaChannel?: Channel2d | null;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
}

/** Type guard for {@link KeyframeOffsetKeyframesOptions}. */
export function isKeyframeOffsetKeyframesOptions(value: unknown): value is KeyframeOffsetKeyframesOptions {
    return typeof value === 'object' && value !== null && ('channel' in value || 'commands' in value || 'delta' in value || 'deltaChannel' in value || 'kind' in value);
}

/**
 * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
 */
export interface KeyframePulseOptions {
    /**
     * The pulse amplitude.
     */
    amplitude?: number | null;
    /**
     * The pulse base value.
     */
    base?: number | null;
    /**
     * The pulse duration.
     */
    duration?: number | null;
    /**
     * The pulse frequency.
     */
    frequency?: number | null;
    /**
     * The pulse phase.
     */
    phase?: number | null;
    /**
     * The sample step.
     */
    step?: number | null;
}

/** Type guard for {@link KeyframePulseOptions}. */
export function isKeyframePulseOptions(value: unknown): value is KeyframePulseOptions {
    return typeof value === 'object' && value !== null && ('amplitude' in value || 'base' in value || 'duration' in value || 'frequency' in value || 'phase' in value || 'step' in value);
}

/**
 * Add seeded jitter to keyframe values within the requested range and step.
 */
export interface KeyframeRandomizeOptions {
    /**
     * The channel axis.
     */
    axis?: ChannelAxis | null;
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The command kind for command-based transforms.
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
     * The deterministic randomization seed.
     */
    seed?: number | null;
    /**
     * The sample step.
     */
    step?: number | null;
}

/** Type guard for {@link KeyframeRandomizeOptions}. */
export function isKeyframeRandomizeOptions(value: unknown): value is KeyframeRandomizeOptions {
    return typeof value === 'object' && value !== null && ('axis' in value || 'channel' in value || 'commands' in value || 'kind' in value || 'max' in value || 'min' in value || 'seed' in value || 'step' in value);
}

/**
 * Repeat a keyframe channel several times across a time span.
 */
export interface KeyframeRepeatKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The repeat count.
     */
    count?: number | null;
    /**
     * The range end time.
     */
    end?: number | null;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * Whether repeats ping-pong.
     */
    pingPong?: boolean | null;
    /**
     * The range start time.
     */
    start?: number | null;
}

/** Type guard for {@link KeyframeRepeatKeyframesOptions}. */
export function isKeyframeRepeatKeyframesOptions(value: unknown): value is KeyframeRepeatKeyframesOptions {
    return typeof value === 'object' && value !== null && ('channel' in value || 'commands' in value || 'count' in value || 'end' in value || 'kind' in value || 'pingPong' in value || 'start' in value);
}

/**
 * Resample a keyframe channel to a fixed time step or sample count.
 */
export interface KeyframeResampleKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The sample count.
     */
    count?: number | null;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The sample step.
     */
    step?: number | null;
}

/** Type guard for {@link KeyframeResampleKeyframesOptions}. */
export function isKeyframeResampleKeyframesOptions(value: unknown): value is KeyframeResampleKeyframesOptions {
    return typeof value === 'object' && value !== null && ('channel' in value || 'commands' in value || 'count' in value || 'kind' in value || 'step' in value);
}

/**
 * Reverse keyframe timing within a time range while preserving values.
 */
export interface KeyframeReverseKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The range end time.
     */
    end?: number | null;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The range start time.
     */
    start?: number | null;
}

/** Type guard for {@link KeyframeReverseKeyframesOptions}. */
export function isKeyframeReverseKeyframesOptions(value: unknown): value is KeyframeReverseKeyframesOptions {
    return typeof value === 'object' && value !== null && ('channel' in value || 'commands' in value || 'end' in value || 'kind' in value || 'start' in value);
}

/**
 * Multiply keyframe values by a scaling factor.
 */
export interface KeyframeScaleKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The scaling factor.
     */
    factor: number;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
}

/** Type guard for {@link KeyframeScaleKeyframesOptions}. */
export function isKeyframeScaleKeyframesOptions(value: unknown): value is KeyframeScaleKeyframesOptions {
    return typeof value === 'object' && value !== null && ('factor' in value);
}

/**
 * Generate seeded scattered 3D points around a center with a spread.
 */
export interface KeyframeScatterOptions {
    /**
     * The point count.
     */
    count?: number | null;
    /**
     * The maximum corner.
     */
    max?: Vector4 | null;
    /**
     * The minimum corner.
     */
    min?: Vector4 | null;
    /**
     * The deterministic randomization seed.
     */
    seed?: number | null;
    /**
     * The scatter spread.
     */
    spread?: number | null;
}

/** Type guard for {@link KeyframeScatterOptions}. */
export function isKeyframeScatterOptions(value: unknown): value is KeyframeScatterOptions {
    return typeof value === 'object' && value !== null && ('count' in value || 'max' in value || 'min' in value || 'seed' in value || 'spread' in value);
}

/**
 * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
 */
export interface KeyframeSimplifyKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The decimal precision.
     */
    decimals?: number | null;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The simplification tolerance.
     */
    tolerance?: number | null;
}

/** Type guard for {@link KeyframeSimplifyKeyframesOptions}. */
export function isKeyframeSimplifyKeyframesOptions(value: unknown): value is KeyframeSimplifyKeyframesOptions {
    return typeof value === 'object' && value !== null && ('channel' in value || 'commands' in value || 'decimals' in value || 'kind' in value || 'tolerance' in value);
}

/**
 * Smooth keyframe values with a moving-average window.
 */
export interface KeyframeSmoothKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    channel?: Channel2d | null;
    /**
     * A command list to transform through its keyframe channel.
     */
    commands?: StoryboardCommand[] | null;
    /**
     * The command kind for command-based transforms.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The smoothing window size.
     */
    window?: number | null;
}

/** Type guard for {@link KeyframeSmoothKeyframesOptions}. */
export function isKeyframeSmoothKeyframesOptions(value: unknown): value is KeyframeSmoothKeyframesOptions {
    return typeof value === 'object' && value !== null && ('channel' in value || 'commands' in value || 'kind' in value || 'window' in value);
}

/**
 * Return the stagger offset for an element index and step.
 */
export interface KeyframeStaggerOptions {
    /**
     * The stagger index.
     */
    index: number;
    /**
     * The stagger step.
     */
    step: number;
}

/** Type guard for {@link KeyframeStaggerOptions}. */
export function isKeyframeStaggerOptions(value: unknown): value is KeyframeStaggerOptions {
    return typeof value === 'object' && value !== null && ('index' in value && 'step' in value);
}

/**
 * Create an autopilot/replay cursor on a 2D layer as one node of sprite children.
 */
export interface Layer2dAutopilotCursorCreateOptions {
    /**
     * The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     */
    beatmap?: Beatmap | null;
    /**
     * The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     */
    directory?: string;
    /**
     * Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     */
    gameplay?: GameplayOptions | null;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
     * Omitting them uses NoMod for layer operations.
     */
    mods?: string[] | null;
    /**
     * An optional group/node label for `Layer2d`/`Layer3d` operations.
     */
    name?: string | null;
    /**
     * How the cursor replay is produced when no `replayPath` is given
     * (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     */
    replayMode?: ReplayMode | null;
    /**
     * An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     */
    replayPath?: string | null;
    /**
     * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    skinPath?: string | null;
}

/** Type guard for {@link Layer2dAutopilotCursorCreateOptions}. */
export function isLayer2dAutopilotCursorCreateOptions(value: unknown): value is Layer2dAutopilotCursorCreateOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value || 'directory' in value || 'gameplay' in value || 'mods' in value || 'name' in value || 'replayMode' in value || 'replayPath' in value || 'skinPath' in value);
}

/**
 * Create the beatmap's hit objects on a 2D layer as one node of sprite children.
 */
export interface Layer2dHitobjectsCreateOptions {
    /**
     * The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     */
    beatmap?: Beatmap | null;
    /**
     * The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     */
    directory?: string;
    /**
     * Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     */
    gameplay?: GameplayOptions | null;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
     * Omitting them uses NoMod for layer operations.
     */
    mods?: string[] | null;
    /**
     * An optional group/node label for `Layer2d`/`Layer3d` operations.
     */
    name?: string | null;
    /**
     * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    skinPath?: string | null;
}

/** Type guard for {@link Layer2dHitobjectsCreateOptions}. */
export function isLayer2dHitobjectsCreateOptions(value: unknown): value is Layer2dHitobjectsCreateOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value || 'directory' in value || 'gameplay' in value || 'mods' in value || 'name' in value || 'skinPath' in value);
}

/**
 * Create a 2D line on a layer.
 */
export interface Layer2dLineCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * An optional line node name for generator lookups.
     */
    name?: string | null;
    /**
     * The line anchor origin.
     */
    origin?: OsbOrigin | null;
    /**
     * The line texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Layer2dLineCreateOptions}. */
export function isLayer2dLineCreateOptions(value: unknown): value is Layer2dLineCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * Create a 2D mesh on a layer.
 */
export interface Layer2dMeshCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The texture anchor origin.
     */
    origin?: OsbOrigin | null;
    /**
     * The default texture path.
     */
    texturePath?: string | null;
}

/** Type guard for {@link Layer2dMeshCreateOptions}. */
export function isLayer2dMeshCreateOptions(value: unknown): value is Layer2dMeshCreateOptions {
    return typeof value === 'object' && value !== null && ('bitmapSize' in value || 'name' in value || 'origin' in value || 'texturePath' in value);
}

/**
 * Look up a 2D object created on a layer by index or name.
 */
export interface Layer2dObjectOptions {
    /**
     * The object index among the layer's objects of the requested kind.
     */
    index?: number | null;
    /**
     * The object name. Objects without a name never match.
     */
    name?: string | null;
}

/** Type guard for {@link Layer2dObjectOptions}. */
export function isLayer2dObjectOptions(value: unknown): value is Layer2dObjectOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'name' in value);
}

/**
 * Create the beatmap's spinners on a 2D layer as one node of sprite children.
 */
export interface Layer2dSpinnerCreateOptions {
    /**
     * The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     */
    beatmap?: Beatmap | null;
    /**
     * The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     */
    directory?: string;
    /**
     * Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     */
    gameplay?: GameplayOptions | null;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
     * Omitting them uses NoMod for layer operations.
     */
    mods?: string[] | null;
    /**
     * An optional group/node label for `Layer2d`/`Layer3d` operations.
     */
    name?: string | null;
    /**
     * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    skinPath?: string | null;
}

/** Type guard for {@link Layer2dSpinnerCreateOptions}. */
export function isLayer2dSpinnerCreateOptions(value: unknown): value is Layer2dSpinnerCreateOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value || 'directory' in value || 'gameplay' in value || 'mods' in value || 'name' in value || 'skinPath' in value);
}

/**
 * Create a 2D sprite or animation on a layer.
 */
export interface Layer2dSpriteCreateOptions {
    /**
     * Whether the sprite composites additively.
     */
    additive?: boolean | null;
    /**
     * Whether depth-of-field fallbacks are disabled.
     */
    dofDisabled?: boolean;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[];
    /**
     * Optional animation frame delay in milliseconds.
     */
    frameDelay?: number | null;
    /**
     * Optional animation frame count.
     */
    frames?: number | null;
    /**
     * Whether level-of-detail fallbacks are disabled.
     */
    lodDisabled?: boolean;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[];
    /**
     * Optional animation loop mode.
     */
    loopType?: OsbLoopType | null;
    /**
     * An optional sprite node name for generator lookups.
     */
    name?: string | null;
    /**
     * The 2D anchor origin.
     */
    origin?: OsbOrigin | null;
    /**
     * The sprite texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Layer2dSpriteCreateOptions}. */
export function isLayer2dSpriteCreateOptions(value: unknown): value is Layer2dSpriteCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * Create a text on a 2D layer: a parent node at `position` holding one centred
 * sprite child per letter, word, sentence, line or paragraph, in reading order.
 */
export interface Layer2dTextCreateOptions {
    /**
     * The point of the text placed at `position`.
     */
    anchor?: OsbOrigin;
    /**
     * The mapset-relative directory the unit images are written to.
     */
    directory?: string;
    /**
     * An optional node name.
     */
    name?: string | null;
    /**
     * Where the text's anchor is placed.
     */
    position?: Vector2;
    /**
     * The text style.
     */
    style?: TextStyle;
    /**
     * The text to render.
     */
    text: string;
    /**
     * Which units become separate sprites.
     */
    unit?: TextUnit;
}

/** Type guard for {@link Layer2dTextCreateOptions}. */
export function isLayer2dTextCreateOptions(value: unknown): value is Layer2dTextCreateOptions {
    return typeof value === 'object' && value !== null && ('text' in value);
}

/**
 * Create a 2D triangle on a layer.
 */
export interface Layer2dTriangleCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * An optional triangle node name for generator lookups.
     */
    name?: string | null;
    /**
     * The triangle anchor origin.
     */
    origin?: OsbOrigin | null;
    /**
     * The triangle texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Layer2dTriangleCreateOptions}. */
export function isLayer2dTriangleCreateOptions(value: unknown): value is Layer2dTriangleCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * Create an autopilot/replay cursor on a 3D layer as one node of sprite children.
 */
export interface Layer3dAutopilotCursorCreateOptions {
    /**
     * The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     */
    beatmap?: Beatmap | null;
    /**
     * The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     */
    directory?: string;
    /**
     * Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     */
    gameplay?: GameplayOptions | null;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
     * Omitting them uses NoMod for layer operations.
     */
    mods?: string[] | null;
    /**
     * An optional group/node label for `Layer2d`/`Layer3d` operations.
     */
    name?: string | null;
    /**
     * How the cursor replay is produced when no `replayPath` is given
     * (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     */
    replayMode?: ReplayMode | null;
    /**
     * An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     */
    replayPath?: string | null;
    /**
     * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    skinPath?: string | null;
}

/** Type guard for {@link Layer3dAutopilotCursorCreateOptions}. */
export function isLayer3dAutopilotCursorCreateOptions(value: unknown): value is Layer3dAutopilotCursorCreateOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value || 'directory' in value || 'gameplay' in value || 'mods' in value || 'name' in value || 'replayMode' in value || 'replayPath' in value || 'skinPath' in value);
}

/**
 * Create the beatmap's hit objects on a 3D layer as one node of sprite children.
 */
export interface Layer3dHitobjectsCreateOptions {
    /**
     * The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     */
    beatmap?: Beatmap | null;
    /**
     * The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     */
    directory?: string;
    /**
     * Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     */
    gameplay?: GameplayOptions | null;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
     * Omitting them uses NoMod for layer operations.
     */
    mods?: string[] | null;
    /**
     * An optional group/node label for `Layer2d`/`Layer3d` operations.
     */
    name?: string | null;
    /**
     * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    skinPath?: string | null;
}

/** Type guard for {@link Layer3dHitobjectsCreateOptions}. */
export function isLayer3dHitobjectsCreateOptions(value: unknown): value is Layer3dHitobjectsCreateOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value || 'directory' in value || 'gameplay' in value || 'mods' in value || 'name' in value || 'skinPath' in value);
}

/**
 * Create a 3D line on a layer.
 */
export interface Layer3dLineCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * An optional line node name for generator lookups.
     */
    name?: string | null;
    /**
     * The line anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The line texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Layer3dLineCreateOptions}. */
export function isLayer3dLineCreateOptions(value: unknown): value is Layer3dLineCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * Create an extended 3D line (edge/cap sprites) on a layer.
 */
export interface Layer3dLineExCreateOptions {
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

/** Type guard for {@link Layer3dLineExCreateOptions}. */
export function isLayer3dLineExCreateOptions(value: unknown): value is Layer3dLineExCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * Create a 3D mesh on a layer.
 */
export interface Layer3dMeshCreateOptions {
    /**
     * A label for debugging.
     */
    name?: string | null;
}

/** Type guard for {@link Layer3dMeshCreateOptions}. */
export function isLayer3dMeshCreateOptions(value: unknown): value is Layer3dMeshCreateOptions {
    return typeof value === 'object' && value !== null && ('name' in value);
}

/**
 * Look up a 3D object created on a layer by index or name.
 */
export interface Layer3dObjectOptions {
    /**
     * The object index among the layer's objects of the requested kind.
     */
    index?: number | null;
    /**
     * The object name. Objects without a name never match.
     */
    name?: string | null;
}

/** Type guard for {@link Layer3dObjectOptions}. */
export function isLayer3dObjectOptions(value: unknown): value is Layer3dObjectOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'name' in value);
}

/**
 * Create the beatmap's spinners on a 3D layer as one node of sprite children.
 */
export interface Layer3dSpinnerCreateOptions {
    /**
     * The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     */
    beatmap?: Beatmap | null;
    /**
     * The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     */
    directory?: string;
    /**
     * Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     */
    gameplay?: GameplayOptions | null;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
     * Omitting them uses NoMod for layer operations.
     */
    mods?: string[] | null;
    /**
     * An optional group/node label for `Layer2d`/`Layer3d` operations.
     */
    name?: string | null;
    /**
     * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    skinPath?: string | null;
}

/** Type guard for {@link Layer3dSpinnerCreateOptions}. */
export function isLayer3dSpinnerCreateOptions(value: unknown): value is Layer3dSpinnerCreateOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value || 'directory' in value || 'gameplay' in value || 'mods' in value || 'name' in value || 'skinPath' in value);
}

/**
 * Create a 3D sprite or animation on a layer.
 */
export interface Layer3dSpriteCreateOptions {
    /**
     * Whether the sprite composites additively.
     */
    additive?: boolean | null;
    /**
     * Whether depth-of-field fallbacks are disabled.
     */
    dofDisabled?: boolean;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[];
    /**
     * Optional animation frame delay in milliseconds.
     */
    frameDelay?: number | null;
    /**
     * Optional animation frame count.
     */
    frames?: number | null;
    /**
     * Whether level-of-detail fallbacks are disabled.
     */
    lodDisabled?: boolean;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[];
    /**
     * Optional animation loop mode.
     */
    loopType?: OsbLoopType | null;
    /**
     * An optional sprite node name for generator lookups.
     */
    name?: string | null;
    /**
     * The 3D anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The sprite texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Layer3dSpriteCreateOptions}. */
export function isLayer3dSpriteCreateOptions(value: unknown): value is Layer3dSpriteCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * Create a text on a 3D layer: a parent node at `position` holding one centred
 * sprite child per letter, word, sentence, line or paragraph, in reading order,
 * laid out on the node's XY plane.
 */
export interface Layer3dTextCreateOptions {
    /**
     * The point of the text placed at `position`.
     */
    anchor?: OsbOrigin;
    /**
     * The mapset-relative directory the unit images are written to.
     */
    directory?: string;
    /**
     * An optional node name.
     */
    name?: string | null;
    /**
     * Where the text's anchor is placed.
     */
    position?: Vector3;
    /**
     * The text style.
     */
    style?: TextStyle;
    /**
     * The text to render.
     */
    text: string;
    /**
     * Which units become separate sprites.
     */
    unit?: TextUnit;
}

/** Type guard for {@link Layer3dTextCreateOptions}. */
export function isLayer3dTextCreateOptions(value: unknown): value is Layer3dTextCreateOptions {
    return typeof value === 'object' && value !== null && ('text' in value);
}

/**
 * Create a 3D triangle on a layer.
 */
export interface Layer3dTriangleCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * An optional triangle node name for generator lookups.
     */
    name?: string | null;
    /**
     * The triangle anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The triangle texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Layer3dTriangleCreateOptions}. */
export function isLayer3dTriangleCreateOptions(value: unknown): value is Layer3dTriangleCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * Create an autopilot/replay cursor on a layer.
 */
export interface LayerAutopilotCursorCreateOptions {
    /**
     * The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     */
    beatmap?: Beatmap | null;
    /**
     * The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     */
    directory?: string;
    /**
     * Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     */
    gameplay?: GameplayOptions | null;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
     * Omitting them uses NoMod for layer operations.
     */
    mods?: string[] | null;
    /**
     * An optional group/node label for `Layer2d`/`Layer3d` operations.
     */
    name?: string | null;
    /**
     * How the cursor replay is produced when no `replayPath` is given
     * (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     */
    replayMode?: ReplayMode | null;
    /**
     * An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     */
    replayPath?: string | null;
    /**
     * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    skinPath?: string | null;
}

/** Type guard for {@link LayerAutopilotCursorCreateOptions}. */
export function isLayerAutopilotCursorCreateOptions(value: unknown): value is LayerAutopilotCursorCreateOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value || 'directory' in value || 'gameplay' in value || 'mods' in value || 'name' in value || 'replayMode' in value || 'replayPath' in value || 'skinPath' in value);
}

/**
 * Set a layer's or group's static configuration: reverse depth and in/out
 * points applied to every sprite and sample in it (intersected with their own).
 */
export interface LayerConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them). Either point of a pair may be left
     * open: it then runs to the first or last command. Pairs are resolved into
     * ordered, merged timespans.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * Whether children are emitted in reverse order.
     */
    reverseDepth?: boolean | null;
}

/** Type guard for {@link LayerConfigureOptions}. */
export function isLayerConfigureOptions(value: unknown): value is LayerConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'reverseDepth' in value);
}

/**
 * Resolve or create a layer by name or index.
 */
export interface LayerHandleOptions {
    /**
     * The layer index to look up, optionally constrained by `osbLayer`.
     */
    index?: number | null;
    /**
     * The layer name. When supplied without an index, the layer is created on
     * first use.
     */
    name?: string | null;
    /**
     * The standard osu! layer to assign when creating a custom layer, or to
     * constrain an index lookup to layers on that osu! layer. When omitted,
     * standard layer names keep their matching layer and custom names default
     * to `Foreground`.
     */
    osbLayer?: OsbLayer | null;
}

/** Type guard for {@link LayerHandleOptions}. */
export function isLayerHandleOptions(value: unknown): value is LayerHandleOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'name' in value || 'osbLayer' in value);
}

/**
 * Create the beatmap's hit objects (circles, sliders and spinners) on a layer.
 */
export interface LayerHitobjectsCreateOptions {
    /**
     * The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     */
    beatmap?: Beatmap | null;
    /**
     * The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     */
    directory?: string;
    /**
     * Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     */
    gameplay?: GameplayOptions | null;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
     * Omitting them uses NoMod for layer operations.
     */
    mods?: string[] | null;
    /**
     * An optional group/node label for `Layer2d`/`Layer3d` operations.
     */
    name?: string | null;
    /**
     * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    skinPath?: string | null;
}

/** Type guard for {@link LayerHitobjectsCreateOptions}. */
export function isLayerHitobjectsCreateOptions(value: unknown): value is LayerHitobjectsCreateOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value || 'directory' in value || 'gameplay' in value || 'mods' in value || 'name' in value || 'skinPath' in value);
}

/**
 * Look up a sprite, animation or sample on a layer or group by index.
 */
export interface LayerObjectOptions {
    /**
     * The index among the layer's sprites, animations or samples.
     */
    index: number;
}

/** Type guard for {@link LayerObjectOptions}. */
export function isLayerObjectOptions(value: unknown): value is LayerObjectOptions {
    return typeof value === 'object' && value !== null && ('index' in value);
}

/**
 * Create the beatmap's spinners on a layer.
 */
export interface LayerSpinnerCreateOptions {
    /**
     * The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     */
    beatmap?: Beatmap | null;
    /**
     * The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     */
    directory?: string;
    /**
     * Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     */
    gameplay?: GameplayOptions | null;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
     * Omitting them uses NoMod for layer operations.
     */
    mods?: string[] | null;
    /**
     * An optional group/node label for `Layer2d`/`Layer3d` operations.
     */
    name?: string | null;
    /**
     * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    skinPath?: string | null;
}

/** Type guard for {@link LayerSpinnerCreateOptions}. */
export function isLayerSpinnerCreateOptions(value: unknown): value is LayerSpinnerCreateOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value || 'directory' in value || 'gameplay' in value || 'mods' in value || 'name' in value || 'skinPath' in value);
}

/**
 * A request to create a text as a sprite group on a layer: one sprite per
 * unit inside a group positioned at `position`, so group commands move the
 * whole text and sprite commands move single units.
 */
export interface LayerTextCreateOptions {
    /**
     * Which point of the text block sits at `position`.
     */
    anchor?: OsbOrigin;
    /**
     * The unit image folder, relative to the mapset.
     */
    directory?: string;
    /**
     * The group position in storyboard pixels.
     */
    position?: Vector2;
    /**
     * The style.
     */
    style?: TextStyle;
    /**
     * The text.
     */
    text: string;
    /**
     * How the text is split into sprites.
     */
    unit?: TextUnit;
}

/** Type guard for {@link LayerTextCreateOptions}. */
export function isLayerTextCreateOptions(value: unknown): value is LayerTextCreateOptions {
    return typeof value === 'object' && value !== null && ('text' in value);
}

/**
 * Set a 2D line's static configuration and geometry.
 */
export interface Line2dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * The line end channel.
     */
    end?: Channel2d | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin.
     */
    origin?: OsbOrigin | null;
    /**
     * The line start channel.
     */
    start?: Channel2d | null;
    /**
     * The sprite texture path.
     */
    texturePath?: string | null;
    /**
     * The line thickness channel.
     */
    thickness?: Channel2d | null;
}

/** Type guard for {@link Line2dConfigureOptions}. */
export function isLine2dConfigureOptions(value: unknown): value is Line2dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'bitmapSize' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'end' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'origin' in value || 'start' in value || 'texturePath' in value || 'thickness' in value);
}

/**
 * Create a 2D line node referencing a line texture with optional origin and bitmap size.
 */
export interface Line2dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * An optional line node name for generator lookups.
     */
    name?: string | null;
    /**
     * The line anchor origin.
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
 * Set a 3D line's static configuration and geometry.
 */
export interface Line3dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * The extended-line cap overlap.
     */
    capOverlap?: number | null;
    /**
     * The optional extended-line cap sprite.
     */
    capSprite?: string | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * The extended-line edge overlap.
     */
    edgeOverlap?: number | null;
    /**
     * The optional extended-line edge sprite.
     */
    edgeSprite?: string | null;
    /**
     * Whether the extended-line end cap is enabled.
     */
    enableEndCap?: boolean | null;
    /**
     * Whether the extended-line start cap is enabled.
     */
    enableStartCap?: boolean | null;
    /**
     * The line end keyframes.
     */
    end?: Keyframe3[];
    /**
     * Extended-line end thickness keyframes.
     */
    endThickness?: Keyframe1[];
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * Whether extended-line caps rotate with the line direction.
     */
    orientedCaps?: boolean | null;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The local pivot.
     */
    pivot?: Vector3 | null;
    /**
     * The child ordering strategy.
     */
    sorter?: SorterType | null;
    /**
     * The sort key used by index sorters.
     */
    sortIndex?: number | null;
    /**
     * The line start keyframes.
     */
    start?: Keyframe3[];
    /**
     * Extended-line start thickness keyframes.
     */
    startThickness?: Keyframe1[];
    /**
     * The texture path.
     */
    texturePath?: string | null;
    /**
     * The line thickness keyframes.
     */
    thickness?: Keyframe1[];
    /**
     * The painter's-algorithm depth.
     */
    zDepth?: number | null;
}

/** Type guard for {@link Line3dConfigureOptions}. */
export function isLine3dConfigureOptions(value: unknown): value is Line3dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'bitmapSize' in value || 'capOverlap' in value || 'capSprite' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'edgeOverlap' in value || 'edgeSprite' in value || 'enableEndCap' in value || 'enableStartCap' in value || 'end' in value || 'endThickness' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'orientedCaps' in value || 'origin' in value || 'pivot' in value || 'sorter' in value || 'sortIndex' in value || 'start' in value || 'startThickness' in value || 'texturePath' in value || 'thickness' in value || 'zDepth' in value);
}

/**
 * Create a 3D line node referencing a line texture with optional origin and bitmap size.
 */
export interface Line3dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * An optional line node name for generator lookups.
     */
    name?: string | null;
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
 * Detect a repeating loop period in a channel or sample sequence.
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
    samples: LoopSample[];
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
 * `Mask.layer`.
 */
export interface MaskLayerOptions {
    /**
     * The identifier of the layer whose sprites are masked.
     */
    layer: string;
    /**
     * The mask.
     */
    mask: Mask;
    /**
     * The masking options.
     */
    options?: MaskOptions | null;
    /**
     * The storyboard.
     */
    storyboard: Storyboard;
}

/** Type guard for {@link MaskLayerOptions}. */
export function isMaskLayerOptions(value: unknown): value is MaskLayerOptions {
    return typeof value === 'object' && value !== null && ('layer' in value && 'mask' in value && 'storyboard' in value);
}

/**
 * `Mask.sprite`.
 */
export interface MaskSpriteOptions {
    /**
     * The mask.
     */
    mask: Mask;
    /**
     * The masking options.
     */
    options?: MaskOptions | null;
    /**
     * The sprite to mask.
     */
    sprite: StoryboardSprite;
}

/** Type guard for {@link MaskSpriteOptions}. */
export function isMaskSpriteOptions(value: unknown): value is MaskSpriteOptions {
    return typeof value === 'object' && value !== null && ('mask' in value && 'sprite' in value);
}

/**
 * Return the absolute value.
 */
export interface MathAbsOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathAbsOptions}. */
export function isMathAbsOptions(value: unknown): value is MathAbsOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Return the arccosine in radians.
 */
export interface MathAcosOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathAcosOptions}. */
export function isMathAcosOptions(value: unknown): value is MathAcosOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Return the arcsine in radians.
 */
export interface MathAsinOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathAsinOptions}. */
export function isMathAsinOptions(value: unknown): value is MathAsinOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Return the four-quadrant arctangent of `y / x`.
 */
export interface MathAtan2Options {
    /**
     * The denominator (X coordinate).
     */
    x: number;
    /**
     * The numerator (Y coordinate).
     */
    y: number;
}

/** Type guard for {@link MathAtan2Options}. */
export function isMathAtan2Options(value: unknown): value is MathAtan2Options {
    return typeof value === 'object' && value !== null && ('x' in value && 'y' in value);
}

/**
 * Return the arctangent in radians.
 */
export interface MathAtanOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathAtanOptions}. */
export function isMathAtanOptions(value: unknown): value is MathAtanOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Round up to the nearest integer.
 */
export interface MathCeilOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathCeilOptions}. */
export function isMathCeilOptions(value: unknown): value is MathCeilOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Clamp a value to the interval `0.0..=1.0`.
 */
export interface MathClamp01Options {
    /**
     * The value to clamp.
     */
    value: number;
}

/** Type guard for {@link MathClamp01Options}. */
export function isMathClamp01Options(value: unknown): value is MathClamp01Options {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Clamp a value to the inclusive range `min..=max`.
 */
export interface MathClampOptions {
    /**
     * The upper bound.
     */
    max: number;
    /**
     * The lower bound.
     */
    min: number;
    /**
     * The value to clamp.
     */
    value: number;
}

/** Type guard for {@link MathClampOptions}. */
export function isMathClampOptions(value: unknown): value is MathClampOptions {
    return typeof value === 'object' && value !== null && ('max' in value && 'min' in value && 'value' in value);
}

/**
 * Return the cosine of an angle in radians.
 */
export interface MathCosOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathCosOptions}. */
export function isMathCosOptions(value: unknown): value is MathCosOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Convert radians to degrees.
 */
export interface MathDegreesOptions {
    /**
     * The angle in radians.
     */
    radians: number;
}

/** Type guard for {@link MathDegreesOptions}. */
export function isMathDegreesOptions(value: unknown): value is MathDegreesOptions {
    return typeof value === 'object' && value !== null && ('radians' in value);
}

/**
 * Return `e` raised to the value.
 */
export interface MathExpOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathExpOptions}. */
export function isMathExpOptions(value: unknown): value is MathExpOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Round down to the nearest integer.
 */
export interface MathFloorOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathFloorOptions}. */
export function isMathFloorOptions(value: unknown): value is MathFloorOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Return the Euclidean distance from the origin to the point `(a, b)`.
 */
export interface MathHypotOptions {
    /**
     * The first leg.
     */
    a: number;
    /**
     * The second leg.
     */
    b: number;
}

/** Type guard for {@link MathHypotOptions}. */
export function isMathHypotOptions(value: unknown): value is MathHypotOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Linearly interpolate between two scalars by `t`.
 */
export interface MathLerpOptions {
    /**
     * The value at `t = 0`.
     */
    a: number;
    /**
     * The value at `t = 1`.
     */
    b: number;
    /**
     * The interpolation factor.
     */
    t: number;
}

/** Type guard for {@link MathLerpOptions}. */
export function isMathLerpOptions(value: unknown): value is MathLerpOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value && 't' in value);
}

/**
 * Return the base-10 logarithm.
 */
export interface MathLog10Options {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathLog10Options}. */
export function isMathLog10Options(value: unknown): value is MathLog10Options {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Return the base-2 logarithm.
 */
export interface MathLog2Options {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathLog2Options}. */
export function isMathLog2Options(value: unknown): value is MathLog2Options {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Return the natural logarithm.
 */
export interface MathLogOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathLogOptions}. */
export function isMathLogOptions(value: unknown): value is MathLogOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Remap a value from one range to another.
 */
export interface MathMapRangeOptions {
    /**
     * The input range end.
     */
    inMax: number;
    /**
     * The input range start.
     */
    inMin: number;
    /**
     * The output value at `inMax`.
     */
    outMax: number;
    /**
     * The output value at `inMin`.
     */
    outMin: number;
    /**
     * The value to remap.
     */
    value: number;
}

/** Type guard for {@link MathMapRangeOptions}. */
export function isMathMapRangeOptions(value: unknown): value is MathMapRangeOptions {
    return typeof value === 'object' && value !== null && ('inMax' in value && 'inMin' in value && 'outMax' in value && 'outMin' in value && 'value' in value);
}

/**
 * Return the larger of two scalars.
 */
export interface MathMaxOptions {
    /**
     * The first scalar operand.
     */
    a: number;
    /**
     * The second scalar operand.
     */
    b: number;
}

/** Type guard for {@link MathMaxOptions}. */
export function isMathMaxOptions(value: unknown): value is MathMaxOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Return the smaller of two scalars.
 */
export interface MathMinOptions {
    /**
     * The first scalar operand.
     */
    a: number;
    /**
     * The second scalar operand.
     */
    b: number;
}

/** Type guard for {@link MathMinOptions}. */
export function isMathMinOptions(value: unknown): value is MathMinOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Raise `a` to the power `b`.
 */
export interface MathPowOptions {
    /**
     * The base.
     */
    a: number;
    /**
     * The exponent.
     */
    b: number;
}

/** Type guard for {@link MathPowOptions}. */
export function isMathPowOptions(value: unknown): value is MathPowOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Convert degrees to radians.
 */
export interface MathRadiansOptions {
    /**
     * The angle in degrees.
     */
    degrees: number;
}

/** Type guard for {@link MathRadiansOptions}. */
export function isMathRadiansOptions(value: unknown): value is MathRadiansOptions {
    return typeof value === 'object' && value !== null && ('degrees' in value);
}

/**
 * Round to the nearest integer.
 */
export interface MathRoundOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathRoundOptions}. */
export function isMathRoundOptions(value: unknown): value is MathRoundOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Round a value to the requested number of decimal digits.
 */
export interface MathRoundToOptions {
    /**
     * The number of decimal places.
     */
    digits: number;
    /**
     * The value to round.
     */
    value: number;
}

/** Type guard for {@link MathRoundToOptions}. */
export function isMathRoundToOptions(value: unknown): value is MathRoundToOptions {
    return typeof value === 'object' && value !== null && ('digits' in value && 'value' in value);
}

/**
 * Return the sign of a value (`-1`, `0` or `1`).
 */
export interface MathSignOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathSignOptions}. */
export function isMathSignOptions(value: unknown): value is MathSignOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Return the sine of an angle in radians.
 */
export interface MathSinOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathSinOptions}. */
export function isMathSinOptions(value: unknown): value is MathSinOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Evaluate a smooth Hermite interpolation between two edges.
 */
export interface MathSmoothstepOptions {
    /**
     * The lower edge.
     */
    edge0: number;
    /**
     * The upper edge.
     */
    edge1: number;
    /**
     * The sample point.
     */
    x: number;
}

/** Type guard for {@link MathSmoothstepOptions}. */
export function isMathSmoothstepOptions(value: unknown): value is MathSmoothstepOptions {
    return typeof value === 'object' && value !== null && ('edge0' in value && 'edge1' in value && 'x' in value);
}

/**
 * Return the square root.
 */
export interface MathSqrtOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathSqrtOptions}. */
export function isMathSqrtOptions(value: unknown): value is MathSqrtOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Return the tangent of an angle in radians.
 */
export interface MathTanOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathTanOptions}. */
export function isMathTanOptions(value: unknown): value is MathTanOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Truncate toward zero.
 */
export interface MathTruncOptions {
    /**
     * The scalar operand.
     */
    value: number;
}

/** Type guard for {@link MathTruncOptions}. */
export function isMathTruncOptions(value: unknown): value is MathTruncOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Compute the determinant of a 4x4 matrix.
 */
export interface Matrix4DeterminantOptions {
    /**
     * The input matrix.
     */
    value: Matrix4;
}

/** Type guard for {@link Matrix4DeterminantOptions}. */
export function isMatrix4DeterminantOptions(value: unknown): value is Matrix4DeterminantOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
 */
export interface Matrix4FromEulerOptions {
    /**
     * The X rotation in radians.
     */
    x: number;
    /**
     * The Y rotation in radians.
     */
    y: number;
    /**
     * The Z rotation in radians.
     */
    z: number;
}

/** Type guard for {@link Matrix4FromEulerOptions}. */
export function isMatrix4FromEulerOptions(value: unknown): value is Matrix4FromEulerOptions {
    return typeof value === 'object' && value !== null && ('x' in value && 'y' in value && 'z' in value);
}

/**
 * Convert a quaternion to a rotation matrix.
 */
export interface Matrix4FromQuaternionOptions {
    /**
     * The quaternion to convert.
     */
    quaternion: Quaternion;
}

/** Type guard for {@link Matrix4FromQuaternionOptions}. */
export function isMatrix4FromQuaternionOptions(value: unknown): value is Matrix4FromQuaternionOptions {
    return typeof value === 'object' && value !== null && ('quaternion' in value);
}

/**
 * Build a right-handed look-at view matrix.
 */
export interface Matrix4LookAtOptions {
    /**
     * The eye position.
     */
    eye: Vector3;
    /**
     * The look-at target.
     */
    target: Vector3;
    /**
     * The up vector.
     */
    up: Vector3;
}

/** Type guard for {@link Matrix4LookAtOptions}. */
export function isMatrix4LookAtOptions(value: unknown): value is Matrix4LookAtOptions {
    return typeof value === 'object' && value !== null && ('eye' in value && 'target' in value && 'up' in value);
}

/**
 * Multiply two 4x4 matrices.
 */
export interface Matrix4MultiplyOptions {
    /**
     * The left matrix.
     */
    a: Matrix4;
    /**
     * The right matrix.
     */
    b: Matrix4;
}

/** Type guard for {@link Matrix4MultiplyOptions}. */
export function isMatrix4MultiplyOptions(value: unknown): value is Matrix4MultiplyOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Build a right-handed orthographic projection matrix.
 */
export interface Matrix4OrthographicOptions {
    /**
     * The bottom clip plane.
     */
    bottom: number;
    /**
     * The far clip distance.
     */
    far: number;
    /**
     * The left clip plane.
     */
    left: number;
    /**
     * The near clip distance.
     */
    near: number;
    /**
     * The right clip plane.
     */
    right: number;
    /**
     * The top clip plane.
     */
    top: number;
}

/** Type guard for {@link Matrix4OrthographicOptions}. */
export function isMatrix4OrthographicOptions(value: unknown): value is Matrix4OrthographicOptions {
    return typeof value === 'object' && value !== null && ('bottom' in value && 'far' in value && 'left' in value && 'near' in value && 'right' in value && 'top' in value);
}

/**
 * Build a right-handed perspective projection matrix.
 */
export interface Matrix4PerspectiveOptions {
    /**
     * The aspect ratio (width / height).
     */
    aspect: number;
    /**
     * The far clip distance.
     */
    far: number;
    /**
     * The vertical field of view in radians.
     */
    fovY: number;
    /**
     * The near clip distance.
     */
    near: number;
}

/** Type guard for {@link Matrix4PerspectiveOptions}. */
export function isMatrix4PerspectiveOptions(value: unknown): value is Matrix4PerspectiveOptions {
    return typeof value === 'object' && value !== null && ('aspect' in value && 'far' in value && 'fovY' in value && 'near' in value);
}

/**
 * Build a rotation matrix around the X axis (radians).
 */
export interface Matrix4RotationXOptions {
    /**
     * The rotation angle in radians.
     */
    angle: number;
}

/** Type guard for {@link Matrix4RotationXOptions}. */
export function isMatrix4RotationXOptions(value: unknown): value is Matrix4RotationXOptions {
    return typeof value === 'object' && value !== null && ('angle' in value);
}

/**
 * Build a rotation matrix around the Y axis (radians).
 */
export interface Matrix4RotationYOptions {
    /**
     * The rotation angle in radians.
     */
    angle: number;
}

/** Type guard for {@link Matrix4RotationYOptions}. */
export function isMatrix4RotationYOptions(value: unknown): value is Matrix4RotationYOptions {
    return typeof value === 'object' && value !== null && ('angle' in value);
}

/**
 * Build a rotation matrix around the Z axis (radians).
 */
export interface Matrix4RotationZOptions {
    /**
     * The rotation angle in radians.
     */
    angle: number;
}

/** Type guard for {@link Matrix4RotationZOptions}. */
export function isMatrix4RotationZOptions(value: unknown): value is Matrix4RotationZOptions {
    return typeof value === 'object' && value !== null && ('angle' in value);
}

/**
 * Build a scale matrix.
 */
export interface Matrix4ScaleOptions {
    /**
     * The per-axis scale.
     */
    scale: Vector3;
}

/** Type guard for {@link Matrix4ScaleOptions}. */
export function isMatrix4ScaleOptions(value: unknown): value is Matrix4ScaleOptions {
    return typeof value === 'object' && value !== null && ('scale' in value);
}

/**
 * Project a 3D point through a 4x4 matrix.
 */
export interface Matrix4TransformPointOptions {
    /**
     * The transform matrix.
     */
    matrix: Matrix4;
    /**
     * The point to transform.
     */
    point: Vector3;
}

/** Type guard for {@link Matrix4TransformPointOptions}. */
export function isMatrix4TransformPointOptions(value: unknown): value is Matrix4TransformPointOptions {
    return typeof value === 'object' && value !== null && ('matrix' in value && 'point' in value);
}

/**
 * Transform a 4D vector by a 4x4 matrix.
 */
export interface Matrix4TransformVectorOptions {
    /**
     * The transform matrix.
     */
    matrix: Matrix4;
    /**
     * The vector to transform.
     */
    vector: Vector4;
}

/** Type guard for {@link Matrix4TransformVectorOptions}. */
export function isMatrix4TransformVectorOptions(value: unknown): value is Matrix4TransformVectorOptions {
    return typeof value === 'object' && value !== null && ('matrix' in value && 'vector' in value);
}

/**
 * Build a translation matrix.
 */
export interface Matrix4TranslationOptions {
    /**
     * The translation vector.
     */
    translation: Vector3;
}

/** Type guard for {@link Matrix4TranslationOptions}. */
export function isMatrix4TranslationOptions(value: unknown): value is Matrix4TranslationOptions {
    return typeof value === 'object' && value !== null && ('translation' in value);
}

/**
 * Transpose a 4x4 matrix.
 */
export interface Matrix4TransposeOptions {
    /**
     * The matrix to transpose.
     */
    value: Matrix4;
}

/** Type guard for {@link Matrix4TransposeOptions}. */
export function isMatrix4TransposeOptions(value: unknown): value is Matrix4TransposeOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * A media probe request (`Media.info`).
 */
export interface MediaInfoOptions {
    /**
     * The `ffprobe` executable for this call (default: `Media.setTools`, then next to
     * `ffmpeg`, then `PATH`).
     */
    ffprobePath?: string | null;
    /**
     * The media file to read.
     */
    path: string;
}

/** Type guard for {@link MediaInfoOptions}. */
export function isMediaInfoOptions(value: unknown): value is MediaInfoOptions {
    return typeof value === 'object' && value !== null && ('path' in value);
}

/**
 * A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later
 * media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
 */
export interface MediaSetToolsOptions {
    /**
     * The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
     */
    ffmpeg?: string | null;
    /**
     * The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`.
     */
    ffprobe?: string | null;
}

/** Type guard for {@link MediaSetToolsOptions}. */
export function isMediaSetToolsOptions(value: unknown): value is MediaSetToolsOptions {
    return typeof value === 'object' && value !== null && ('ffmpeg' in value || 'ffprobe' in value);
}

/**
 * Set a 2D mesh's static configuration and geometry.
 */
export interface Mesh2dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The mesh faces.
     */
    faces?: MeshFace[];
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * Material name to sprite path.
     */
    materials?: unknown;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin.
     */
    origin?: OsbOrigin | null;
    /**
     * The mesh point channels.
     */
    points?: Channel2d[];
    /**
     * The sprite texture path.
     */
    texturePath?: string | null;
    /**
     * The mesh vertices.
     */
    vertices?: Vector2[];
}

/** Type guard for {@link Mesh2dConfigureOptions}. */
export function isMesh2dConfigureOptions(value: unknown): value is Mesh2dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'bitmapSize' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'faces' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'materials' in value || 'name' in value || 'origin' in value || 'points' in value || 'texturePath' in value || 'vertices' in value);
}

/**
 * Create a 2D mesh node with optional texture, origin and bitmap size.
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
     * The texture anchor origin.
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
 * A request to reflect a 2D mesh state across its local axes.
 */
export interface Mesh2dRotationFlipOptions {
    /**
     * Whether to negate the rotation.
     */
    flip?: boolean | null;
    /**
     * The state to update.
     */
    state: Object2dState;
}

/** Type guard for {@link Mesh2dRotationFlipOptions}. */
export function isMesh2dRotationFlipOptions(value: unknown): value is Mesh2dRotationFlipOptions {
    return typeof value === 'object' && value !== null && ('state' in value);
}

/**
 * Set a 3D mesh's static configuration and geometry.
 */
export interface Mesh3dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The mesh faces.
     */
    faces?: MeshFace[];
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * Material name to sprite path.
     */
    materials?: unknown;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The local pivot.
     */
    pivot?: Vector3 | null;
    /**
     * The mesh point channels.
     */
    points?: Keyframe3[][];
    /**
     * The child ordering strategy.
     */
    sorter?: SorterType | null;
    /**
     * The sort key used by index sorters.
     */
    sortIndex?: number | null;
    /**
     * The texture path.
     */
    texturePath?: string | null;
    /**
     * The mesh vertices.
     */
    vertices?: Vector3[];
    /**
     * The painter's-algorithm depth.
     */
    zDepth?: number | null;
}

/** Type guard for {@link Mesh3dConfigureOptions}. */
export function isMesh3dConfigureOptions(value: unknown): value is Mesh3dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'bitmapSize' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'faces' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'materials' in value || 'name' in value || 'origin' in value || 'pivot' in value || 'points' in value || 'sorter' in value || 'sortIndex' in value || 'texturePath' in value || 'vertices' in value || 'zDepth' in value);
}

/**
 * Create a 3D mesh node with optional name, texture, origin and bitmap size.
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
 * A request to reflect a 3D mesh state across its local axes.
 */
export interface Mesh3dRotationFlipOptions {
    /**
     * Whether to negate the rotation.
     */
    flip?: boolean | null;
    /**
     * The state to update.
     */
    state: Object3dState;
}

/** Type guard for {@link Mesh3dRotationFlipOptions}. */
export function isMesh3dRotationFlipOptions(value: unknown): value is Mesh3dRotationFlipOptions {
    return typeof value === 'object' && value !== null && ('state' in value);
}

/**
 * Append a child node, sprite or sprite group to a 2D group node and return
 * the updated node.
 */
export interface Node2dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    child: Node2dChild;
    /**
     * The node to update.
     */
    node: Node2d;
}

/** Type guard for {@link Node2dAddChildOptions}. */
export function isNode2dAddChildOptions(value: unknown): value is Node2dAddChildOptions {
    return typeof value === 'object' && value !== null && ('child' in value && 'node' in value);
}

/**
 * Append several child nodes, sprites and sprite groups to a 2D group node and
 * return the updated node.
 */
export interface Node2dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    children: Node2dChild[];
    /**
     * The node to update.
     */
    node: Node2d;
}

/** Type guard for {@link Node2dAddChildrenOptions}. */
export function isNode2dAddChildrenOptions(value: unknown): value is Node2dAddChildrenOptions {
    return typeof value === 'object' && value !== null && ('children' in value && 'node' in value);
}

/**
 * A node screen-bounds query.
 */
export interface Node2dBoundsOptions {
    /**
     * A custom bounds rectangle.
     */
    bounds?: Box2 | null;
    /**
     * An additional origin offset.
     */
    originOffset?: Vector2 | null;
    /**
     * The sprite size including depth.
     */
    size: Vector3;
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Node2dBoundsOptions}. */
export function isNode2dBoundsOptions(value: unknown): value is Node2dBoundsOptions {
    return typeof value === 'object' && value !== null && ('size' in value && 'time' in value);
}

/**
 * A node command-clear request.
 */
export interface Node2dClearOptions {
    /**
     * Whether overlapping commands are trimmed.
     */
    cleanCut?: boolean | null;
    /**
     * The range start in milliseconds.
     */
    fromTime?: number | null;
    /**
     * The optional command kind to clear.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The range end in milliseconds.
     */
    toTime?: number | null;
}

/** Type guard for {@link Node2dClearOptions}. */
export function isNode2dClearOptions(value: unknown): value is Node2dClearOptions {
    return typeof value === 'object' && value !== null && ('cleanCut' in value || 'fromTime' in value || 'kind' in value || 'toTime' in value);
}

/**
 * A 2D node command request (also used by scene-embedded nodes).
 */
export interface Node2dCommandOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The command's end value payload.
     */
    end?: CommandValue | null;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The command kind.
     */
    kind?: StoryboardCommandKind;
    /**
     * The parameter kind for a parameter command.
     */
    parameter?: ParameterType | null;
    /**
     * The command's start value payload.
     */
    start?: CommandValue | null;
    /**
     * The command start time in milliseconds.
     */
    startTime?: number;
}

/** Type guard for {@link Node2dCommandOptions}. */
export function isNode2dCommandOptions(value: unknown): value is Node2dCommandOptions {
    return typeof value === 'object' && value !== null && ('easing' in value || 'end' in value || 'endTime' in value || 'kind' in value || 'parameter' in value || 'start' in value || 'startTime' in value);
}

/**
 * Set a 2D node's static configuration (the shared object configuration plus its origin).
 */
export interface Node2dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin.
     */
    origin?: OsbOrigin | null;
}

/** Type guard for {@link Node2dConfigureOptions}. */
export function isNode2dConfigureOptions(value: unknown): value is Node2dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'origin' in value);
}

/**
 * Create an empty 2D group node with an optional name and layer.
 */
export interface Node2dCreateOptions {
    /**
     * The target layer: an osu! layer assignment or a storyboard layer handle.
     */
    layer?: Layer | OsbLayer | string | null;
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
 * A node loop-group start request.
 */
export interface Node2dLoopOptions {
    /**
     * The number of iterations.
     */
    count?: number;
    /**
     * The loop start time in milliseconds.
     */
    startTime?: number;
}

/** Type guard for {@link Node2dLoopOptions}. */
export function isNode2dLoopOptions(value: unknown): value is Node2dLoopOptions {
    return typeof value === 'object' && value !== null && ('count' in value || 'startTime' in value);
}

/**
 * A node name update request.
 */
export interface Node2dNameOptions {
    /**
     * The new display name.
     */
    name?: string;
}

/** Type guard for {@link Node2dNameOptions}. */
export function isNode2dNameOptions(value: unknown): value is Node2dNameOptions {
    return typeof value === 'object' && value !== null && ('name' in value);
}

/**
 * An orientation command request for a 2D node using quaternion interpolation.
 */
export interface Node2dOrientationOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The ending orientation quaternion.
     */
    end?: Vector4;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The axes locked during quaternion interpolation.
     */
    lockedAxes?: ChannelAxis[];
    /**
     * The starting orientation quaternion.
     */
    start?: Vector4;
    /**
     * The command start time in milliseconds.
     */
    startTime?: number;
}

/** Type guard for {@link Node2dOrientationOptions}. */
export function isNode2dOrientationOptions(value: unknown): value is Node2dOrientationOptions {
    return typeof value === 'object' && value !== null && ('easing' in value || 'end' in value || 'endTime' in value || 'lockedAxes' in value || 'start' in value || 'startTime' in value);
}

/**
 * A parameter command request for a 2D node.
 */
export interface Node2dParameterCommandOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The ending scalar amount.
     */
    end?: number;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The parameter kind.
     */
    parameter?: ParameterType | null;
    /**
     * The starting scalar amount.
     */
    start?: number;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Node2dParameterCommandOptions}. */
export function isNode2dParameterCommandOptions(value: unknown): value is Node2dParameterCommandOptions {
    return typeof value === 'object' && value !== null && ('startTime' in value);
}

/**
 * A scalar command request for a 2D node.
 */
export interface Node2dScalarCommandOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The ending scalar value.
     */
    end?: number;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The starting scalar value.
     */
    start: number;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Node2dScalarCommandOptions}. */
export function isNode2dScalarCommandOptions(value: unknown): value is Node2dScalarCommandOptions {
    return typeof value === 'object' && value !== null && ('start' in value && 'startTime' in value);
}

/**
 * Return the 2D node subtree's keyframed time span.
 */
export interface Node2dTimeRangeOptions {
    /**
     * The node to inspect.
     */
    node: Node2d;
}

/** Type guard for {@link Node2dTimeRangeOptions}. */
export function isNode2dTimeRangeOptions(value: unknown): value is Node2dTimeRangeOptions {
    return typeof value === 'object' && value !== null && ('node' in value);
}

/**
 * A toggle command request (additive, flipH, flipV) for a 2D node.
 */
export interface Node2dToggleCommandOptions {
    /**
     * The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     */
    endTime?: number;
    /**
     * The time the toggle starts in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Node2dToggleCommandOptions}. */
export function isNode2dToggleCommandOptions(value: unknown): value is Node2dToggleCommandOptions {
    return typeof value === 'object' && value !== null && ('startTime' in value);
}

/**
 * A node trigger-group start request.
 */
export interface Node2dTriggerOptions {
    /**
     * The trigger end time in milliseconds.
     */
    endTime?: number;
    /**
     * The trigger group index.
     */
    group?: number;
    /**
     * The trigger name.
     */
    name?: string;
    /**
     * The trigger start time in milliseconds.
     */
    startTime?: number;
}

/** Type guard for {@link Node2dTriggerOptions}. */
export function isNode2dTriggerOptions(value: unknown): value is Node2dTriggerOptions {
    return typeof value === 'object' && value !== null && ('endTime' in value || 'group' in value || 'name' in value || 'startTime' in value);
}

/**
 * A vector command request for a 2D node.
 */
export interface Node2dVectorCommandOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The ending vector value.
     */
    end?: Vector2;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The starting vector value.
     */
    start: Vector2;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Node2dVectorCommandOptions}. */
export function isNode2dVectorCommandOptions(value: unknown): value is Node2dVectorCommandOptions {
    return typeof value === 'object' && value !== null && ('start' in value && 'startTime' in value);
}

/**
 * Append a child node, sprite or sprite group to a 3D group node and return
 * the updated node.
 */
export interface Node3dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    child: Node3dChild;
    /**
     * The node to update.
     */
    node: Node3d;
}

/** Type guard for {@link Node3dAddChildOptions}. */
export function isNode3dAddChildOptions(value: unknown): value is Node3dAddChildOptions {
    return typeof value === 'object' && value !== null && ('child' in value && 'node' in value);
}

/**
 * Append several child nodes, sprites and sprite groups to a 3D group node and
 * return the updated node.
 */
export interface Node3dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    children: Node3dChild[];
    /**
     * The node to update.
     */
    node: Node3d;
}

/** Type guard for {@link Node3dAddChildrenOptions}. */
export function isNode3dAddChildrenOptions(value: unknown): value is Node3dAddChildrenOptions {
    return typeof value === 'object' && value !== null && ('children' in value && 'node' in value);
}

/**
 * A node screen-bounds query in 3D.
 */
export interface Node3dBoundsOptions {
    /**
     * A custom bounds rectangle.
     */
    bounds?: Box2 | null;
    /**
     * An additional origin offset.
     */
    originOffset?: Vector2 | null;
    /**
     * The sprite size including depth.
     */
    size: Vector3;
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Node3dBoundsOptions}. */
export function isNode3dBoundsOptions(value: unknown): value is Node3dBoundsOptions {
    return typeof value === 'object' && value !== null && ('size' in value && 'time' in value);
}

/**
 * A 3D node command-clear request.
 */
export interface Node3dClearOptions {
    /**
     * Whether overlapping commands are trimmed.
     */
    cleanCut?: boolean | null;
    /**
     * The range start in milliseconds.
     */
    fromTime?: number | null;
    /**
     * The optional command kind to clear.
     */
    kind?: StoryboardCommandKind | null;
    /**
     * The range end in milliseconds.
     */
    toTime?: number | null;
}

/** Type guard for {@link Node3dClearOptions}. */
export function isNode3dClearOptions(value: unknown): value is Node3dClearOptions {
    return typeof value === 'object' && value !== null && ('cleanCut' in value || 'fromTime' in value || 'kind' in value || 'toTime' in value);
}

/**
 * A 3D node command request.
 */
export interface Node3dCommandOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The command's end value payload.
     */
    end?: CommandValue | null;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The command kind.
     */
    kind?: StoryboardCommandKind;
    /**
     * The parameter kind for a parameter command.
     */
    parameter?: ParameterType | null;
    /**
     * The command's start value payload.
     */
    start?: CommandValue | null;
    /**
     * The command start time in milliseconds.
     */
    startTime?: number;
}

/** Type guard for {@link Node3dCommandOptions}. */
export function isNode3dCommandOptions(value: unknown): value is Node3dCommandOptions {
    return typeof value === 'object' && value !== null && ('easing' in value || 'end' in value || 'endTime' in value || 'kind' in value || 'parameter' in value || 'start' in value || 'startTime' in value);
}

/**
 * Set a 3D node's static configuration (the shared object configuration plus origin, pivot, depth and sorting).
 */
export interface Node3dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The local pivot.
     */
    pivot?: Vector3 | null;
    /**
     * The child ordering strategy.
     */
    sorter?: SorterType | null;
    /**
     * The sort key used by index sorters.
     */
    sortIndex?: number | null;
    /**
     * The painter's-algorithm depth.
     */
    zDepth?: number | null;
}

/** Type guard for {@link Node3dConfigureOptions}. */
export function isNode3dConfigureOptions(value: unknown): value is Node3dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'origin' in value || 'pivot' in value || 'sorter' in value || 'sortIndex' in value || 'zDepth' in value);
}

/**
 * A `Node3d.create` request: an empty group node.
 */
export interface Node3dCreateOptions {
    /**
     * The target layer: an osu! layer assignment or a storyboard layer handle.
     */
    layer?: Layer | OsbLayer | string | null;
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
 * A 3D node loop-group start request.
 */
export interface Node3dLoopOptions {
    /**
     * The number of iterations.
     */
    count?: number;
    /**
     * The loop start time in milliseconds.
     */
    startTime?: number;
}

/** Type guard for {@link Node3dLoopOptions}. */
export function isNode3dLoopOptions(value: unknown): value is Node3dLoopOptions {
    return typeof value === 'object' && value !== null && ('count' in value || 'startTime' in value);
}

/**
 * A 3D node name update request.
 */
export interface Node3dNameOptions {
    /**
     * The new display name.
     */
    name?: string;
}

/** Type guard for {@link Node3dNameOptions}. */
export function isNode3dNameOptions(value: unknown): value is Node3dNameOptions {
    return typeof value === 'object' && value !== null && ('name' in value);
}

/**
 * An orientation command request for a 3D node using quaternion interpolation.
 */
export interface Node3dOrientationOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The ending orientation quaternion.
     */
    end?: Vector4;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The axes locked during quaternion interpolation.
     */
    lockedAxes?: ChannelAxis[];
    /**
     * The starting orientation quaternion.
     */
    start?: Vector4;
    /**
     * The command start time in milliseconds.
     */
    startTime?: number;
}

/** Type guard for {@link Node3dOrientationOptions}. */
export function isNode3dOrientationOptions(value: unknown): value is Node3dOrientationOptions {
    return typeof value === 'object' && value !== null && ('easing' in value || 'end' in value || 'endTime' in value || 'lockedAxes' in value || 'start' in value || 'startTime' in value);
}

/**
 * A parameter command request for a 3D node.
 */
export interface Node3dParameterCommandOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The ending scalar amount.
     */
    end?: number;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The parameter kind.
     */
    parameter?: ParameterType | null;
    /**
     * The starting scalar amount.
     */
    start?: number;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Node3dParameterCommandOptions}. */
export function isNode3dParameterCommandOptions(value: unknown): value is Node3dParameterCommandOptions {
    return typeof value === 'object' && value !== null && ('startTime' in value);
}

/**
 * A scalar command request for a 3D node.
 */
export interface Node3dScalarCommandOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The ending scalar value.
     */
    end?: number;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The starting scalar value.
     */
    start: number;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Node3dScalarCommandOptions}. */
export function isNode3dScalarCommandOptions(value: unknown): value is Node3dScalarCommandOptions {
    return typeof value === 'object' && value !== null && ('start' in value && 'startTime' in value);
}

/**
 * Return the 3D node subtree's keyframed time span.
 */
export interface Node3dTimeRangeOptions {
    /**
     * The node to inspect.
     */
    node: Node3d;
}

/** Type guard for {@link Node3dTimeRangeOptions}. */
export function isNode3dTimeRangeOptions(value: unknown): value is Node3dTimeRangeOptions {
    return typeof value === 'object' && value !== null && ('node' in value);
}

/**
 * A toggle command request (additive, flipH, flipV) for a 3D node.
 */
export interface Node3dToggleCommandOptions {
    /**
     * The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     */
    endTime?: number;
    /**
     * The time the toggle starts in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Node3dToggleCommandOptions}. */
export function isNode3dToggleCommandOptions(value: unknown): value is Node3dToggleCommandOptions {
    return typeof value === 'object' && value !== null && ('startTime' in value);
}

/**
 * A 3D node trigger-group start request.
 */
export interface Node3dTriggerOptions {
    /**
     * The trigger end time in milliseconds.
     */
    endTime?: number;
    /**
     * The trigger group index.
     */
    group?: number;
    /**
     * The trigger name.
     */
    name?: string;
    /**
     * The trigger start time in milliseconds.
     */
    startTime?: number;
}

/** Type guard for {@link Node3dTriggerOptions}. */
export function isNode3dTriggerOptions(value: unknown): value is Node3dTriggerOptions {
    return typeof value === 'object' && value !== null && ('endTime' in value || 'group' in value || 'name' in value || 'startTime' in value);
}

/**
 * A vector command request for a 3D node.
 */
export interface Node3dVectorCommandOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The ending vector value.
     */
    end?: Vector3;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The starting vector value.
     */
    start: Vector3;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Node3dVectorCommandOptions}. */
export function isNode3dVectorCommandOptions(value: unknown): value is Node3dVectorCommandOptions {
    return typeof value === 'object' && value !== null && ('start' in value && 'startTime' in value);
}

/**
 * Append a child to a 2D object.
 */
export interface Object2dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    child: Node2dChild;
}

/** Type guard for {@link Object2dAddChildOptions}. */
export function isObject2dAddChildOptions(value: unknown): value is Object2dAddChildOptions {
    return typeof value === 'object' && value !== null && ('child' in value);
}

/**
 * Append several children to a 2D object.
 */
export interface Object2dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    children: Node2dChild[];
}

/** Type guard for {@link Object2dAddChildrenOptions}. */
export function isObject2dAddChildrenOptions(value: unknown): value is Object2dAddChildrenOptions {
    return typeof value === 'object' && value !== null && ('children' in value);
}

/**
 * An additive-blend mutation request for a 2D sprite.
 */
export interface Object2dAdditiveOptions {
    /**
     * Whether additive blending is enabled.
     */
    additive?: boolean | null;
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The command start time in milliseconds.
     */
    startTime?: number;
}

/** Type guard for {@link Object2dAdditiveOptions}. */
export function isObject2dAdditiveOptions(value: unknown): value is Object2dAdditiveOptions {
    return typeof value === 'object' && value !== null && ('additive' in value || 'easing' in value || 'endTime' in value || 'startTime' in value);
}

/**
 * A 2D object color mutation request.
 */
export interface Object2dColorOptions {
    /**
     * A constant color value.
     */
    color?: Color4 | null;
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The color at the end.
     */
    end?: Color4 | null;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The color at the start.
     */
    start?: Color4 | null;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Object2dColorOptions}. */
export function isObject2dColorOptions(value: unknown): value is Object2dColorOptions {
    return typeof value === 'object' && value !== null && ('startTime' in value);
}

/**
 * Set a 2D object's static configuration and return its information.
 *
 * Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.
 */
export interface Object2dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
}

/** Type guard for {@link Object2dConfigureOptions}. */
export function isObject2dConfigureOptions(value: unknown): value is Object2dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value);
}

/**
 * A 2D object exclusion mutation request.
 */
export interface Object2dExcludeOptions {
    /**
     * Whether the object is excluded from output.
     */
    exclude: boolean;
}

/** Type guard for {@link Object2dExcludeOptions}. */
export function isObject2dExcludeOptions(value: unknown): value is Object2dExcludeOptions {
    return typeof value === 'object' && value !== null && ('exclude' in value);
}

/**
 * A 2D object fade-opacity mutation request.
 */
export interface Object2dFadeOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The opacity at the end.
     */
    end?: number | null;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * A constant opacity value.
     */
    opacity?: number | null;
    /**
     * The opacity at the start.
     */
    start?: number | null;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Object2dFadeOptions}. */
export function isObject2dFadeOptions(value: unknown): value is Object2dFadeOptions {
    return typeof value === 'object' && value !== null && ('startTime' in value);
}

/**
 * Look up a child of a 2D object by index.
 */
export interface Object2dGetChildOptions {
    /**
     * The zero-based child index.
     */
    index: number;
}

/** Type guard for {@link Object2dGetChildOptions}. */
export function isObject2dGetChildOptions(value: unknown): value is Object2dGetChildOptions {
    return typeof value === 'object' && value !== null && ('index' in value);
}

/**
 * Remove a child from a 2D object by index.
 */
export interface Object2dRemoveChildOptions {
    /**
     * The zero-based child index.
     */
    index: number;
}

/** Type guard for {@link Object2dRemoveChildOptions}. */
export function isObject2dRemoveChildOptions(value: unknown): value is Object2dRemoveChildOptions {
    return typeof value === 'object' && value !== null && ('index' in value);
}

/**
 * Remove several children from a 2D object by index.
 */
export interface Object2dRemoveChildrenOptions {
    /**
     * The zero-based child indexes.
     */
    indexes: number[];
}

/** Type guard for {@link Object2dRemoveChildrenOptions}. */
export function isObject2dRemoveChildrenOptions(value: unknown): value is Object2dRemoveChildrenOptions {
    return typeof value === 'object' && value !== null && ('indexes' in value);
}

/**
 * A request to sample a 2D node.
 */
export interface Object2dStateOptions {
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Object2dStateOptions}. */
export function isObject2dStateOptions(value: unknown): value is Object2dStateOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * An active-state query for a 2D object.
 */
export interface Object2dTimeOptions {
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Object2dTimeOptions}. */
export function isObject2dTimeOptions(value: unknown): value is Object2dTimeOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * A `.osb` write request for a 2D object.
 */
export interface Object2dWriteOsbOptions {
    /**
     * Optional writer/export settings.
     */
    exportSettings?: ExportSettings | null;
}

/** Type guard for {@link Object2dWriteOsbOptions}. */
export function isObject2dWriteOsbOptions(value: unknown): value is Object2dWriteOsbOptions {
    return typeof value === 'object' && value !== null && ('exportSettings' in value);
}

/**
 * Append a child to a 3D object.
 */
export interface Object3dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    child: Node3dChild;
}

/** Type guard for {@link Object3dAddChildOptions}. */
export function isObject3dAddChildOptions(value: unknown): value is Object3dAddChildOptions {
    return typeof value === 'object' && value !== null && ('child' in value);
}

/**
 * Append several children to a 3D object.
 */
export interface Object3dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    children: Node3dChild[];
}

/** Type guard for {@link Object3dAddChildrenOptions}. */
export function isObject3dAddChildrenOptions(value: unknown): value is Object3dAddChildrenOptions {
    return typeof value === 'object' && value !== null && ('children' in value);
}

/**
 * An additive-blend mutation request for a 3D sprite.
 */
export interface Object3dAdditiveOptions {
    /**
     * Whether additive blending is enabled.
     */
    additive?: boolean | null;
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The command start time in milliseconds.
     */
    startTime?: number;
}

/** Type guard for {@link Object3dAdditiveOptions}. */
export function isObject3dAdditiveOptions(value: unknown): value is Object3dAdditiveOptions {
    return typeof value === 'object' && value !== null && ('additive' in value || 'easing' in value || 'endTime' in value || 'startTime' in value);
}

/**
 * A 3D object color mutation request.
 */
export interface Object3dColorOptions {
    /**
     * A constant color value.
     */
    color?: Color4 | null;
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The color at the end.
     */
    end?: Color4 | null;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * The color at the start.
     */
    start?: Color4 | null;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Object3dColorOptions}. */
export function isObject3dColorOptions(value: unknown): value is Object3dColorOptions {
    return typeof value === 'object' && value !== null && ('startTime' in value);
}

/**
 * Set a 3D object's static configuration and return its information.
 *
 * Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.
 */
export interface Object3dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
}

/** Type guard for {@link Object3dConfigureOptions}. */
export function isObject3dConfigureOptions(value: unknown): value is Object3dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value);
}

/**
 * A 3D object exclusion mutation request.
 */
export interface Object3dExcludeOptions {
    /**
     * Whether the object is excluded from output.
     */
    exclude: boolean;
}

/** Type guard for {@link Object3dExcludeOptions}. */
export function isObject3dExcludeOptions(value: unknown): value is Object3dExcludeOptions {
    return typeof value === 'object' && value !== null && ('exclude' in value);
}

/**
 * A 3D object fade-opacity mutation request.
 */
export interface Object3dFadeOptions {
    /**
     * The easing function.
     */
    easing?: CommandEasing;
    /**
     * The opacity at the end.
     */
    end?: number | null;
    /**
     * The command end time in milliseconds.
     */
    endTime?: number;
    /**
     * A constant opacity value.
     */
    opacity?: number | null;
    /**
     * The opacity at the start.
     */
    start?: number | null;
    /**
     * The command start time in milliseconds.
     */
    startTime: number;
}

/** Type guard for {@link Object3dFadeOptions}. */
export function isObject3dFadeOptions(value: unknown): value is Object3dFadeOptions {
    return typeof value === 'object' && value !== null && ('startTime' in value);
}

/**
 * Look up a child of a 3D object by index.
 */
export interface Object3dGetChildOptions {
    /**
     * The zero-based child index.
     */
    index: number;
}

/** Type guard for {@link Object3dGetChildOptions}. */
export function isObject3dGetChildOptions(value: unknown): value is Object3dGetChildOptions {
    return typeof value === 'object' && value !== null && ('index' in value);
}

/**
 * Remove a child from a 3D object by index.
 */
export interface Object3dRemoveChildOptions {
    /**
     * The zero-based child index.
     */
    index: number;
}

/** Type guard for {@link Object3dRemoveChildOptions}. */
export function isObject3dRemoveChildOptions(value: unknown): value is Object3dRemoveChildOptions {
    return typeof value === 'object' && value !== null && ('index' in value);
}

/**
 * Remove several children from a 3D object by index.
 */
export interface Object3dRemoveChildrenOptions {
    /**
     * The zero-based child indexes.
     */
    indexes: number[];
}

/** Type guard for {@link Object3dRemoveChildrenOptions}. */
export function isObject3dRemoveChildrenOptions(value: unknown): value is Object3dRemoveChildrenOptions {
    return typeof value === 'object' && value !== null && ('indexes' in value);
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
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Object3dStateOptions}. */
export function isObject3dStateOptions(value: unknown): value is Object3dStateOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * An active-state query for a 3D object.
 */
export interface Object3dTimeOptions {
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Object3dTimeOptions}. */
export function isObject3dTimeOptions(value: unknown): value is Object3dTimeOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * A `.osb` write request for a 3D object.
 */
export interface Object3dWriteOsbOptions {
    /**
     * Optional writer/export settings.
     */
    exportSettings?: ExportSettings | null;
}

/** Type guard for {@link Object3dWriteOsbOptions}. */
export function isObject3dWriteOsbOptions(value: unknown): value is Object3dWriteOsbOptions {
    return typeof value === 'object' && value !== null && ('exportSettings' in value);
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
 * `Optimize.reduceCommands`: resample and simplify an existing storyboard's
 * commands with the generate sampling (per kind; loops and triggers kept).
 */
export interface OptimizeReduceCommandsOptions {
    /**
     * Converts selected easings into sampled linear commands (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * The per-kind sampling (the generate defaults when absent).
     */
    sampling?: CommandSampling | null;
    /**
     * The storyboard model.
     */
    storyboard: Storyboard;
    /**
     * The sample step in milliseconds when the sampling sets none (default `16`).
     */
    timeStep?: number | null;
}

/** Type guard for {@link OptimizeReduceCommandsOptions}. */
export function isOptimizeReduceCommandsOptions(value: unknown): value is OptimizeReduceCommandsOptions {
    return typeof value === 'object' && value !== null && ('storyboard' in value);
}

/**
 * `Optimize.reduceKeyframes`: simplify a keyframe list on its own.
 */
export interface OptimizeReduceKeyframesOptions {
    /**
     * Converts selected easings into sampled linear keyframes (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * The keyframes (any number of value components).
     */
    keyframes: ChannelKeyframe[];
    /**
     * How they are reduced.
     */
    sampling?: KeyframeSampling | null;
}

/** Type guard for {@link OptimizeReduceKeyframesOptions}. */
export function isOptimizeReduceKeyframesOptions(value: unknown): value is OptimizeReduceKeyframesOptions {
    return typeof value === 'object' && value !== null && ('keyframes' in value);
}

/**
 * An `.osb` optimization request.
 */
export interface OptimizeRequestOptions {
    /**
     * Optional writer/export settings for the optimized `.osb` text.
     */
    exportSettings?: ExportSettings | null;
    /**
     * The optimization options.
     */
    options: OptimizeOptions;
    /**
     * The `.osb` storyboard text.
     */
    text: string;
}

/** Type guard for {@link OptimizeRequestOptions}. */
export function isOptimizeRequestOptions(value: unknown): value is OptimizeRequestOptions {
    return typeof value === 'object' && value !== null && ('options' in value && 'text' in value);
}

/**
 * `Optimize.smoothKeyframes`: remove jitter from a keyframe list without
 * reducing it.
 */
export interface OptimizeSmoothKeyframesOptions {
    /**
     * Converts selected easings into sampled linear keyframes (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * The keyframes (any number of value components).
     */
    keyframes: ChannelKeyframe[];
    /**
     * The One Euro filter settings (defaults when absent).
     */
    smoothing?: MotionSmoothing | null;
}

/** Type guard for {@link OptimizeSmoothKeyframesOptions}. */
export function isOptimizeSmoothKeyframesOptions(value: unknown): value is OptimizeSmoothKeyframesOptions {
    return typeof value === 'object' && value !== null && ('keyframes' in value);
}

/**
 * A live-model optimization/export request.
 */
export interface OptimizeStoryboardOptions {
    /**
     * Optional writer/export settings for the optimized `.osb` text.
     */
    exportSettings?: ExportSettings | null;
    /**
     * The optimization options.
     */
    options: OptimizeOptions;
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
 * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
 */
export interface OrientationResolveOptions {
    /**
     * The projected sprite context.
     */
    context: ProjectionContext;
    /**
     * The orientation algorithm.
     */
    orientation: SpriteOrientation;
}

/** Type guard for {@link OrientationResolveOptions}. */
export function isOrientationResolveOptions(value: unknown): value is OrientationResolveOptions {
    return typeof value === 'object' && value !== null && ('context' in value && 'orientation' in value);
}

/**
 * Return an anchor origin's offset vector for an image size.
 */
export interface OriginGetOriginVectorOptions {
    /**
     * The image height.
     */
    height: number;
    /**
     * The anchor origin.
     */
    origin: OsbOrigin;
    /**
     * The image width.
     */
    width: number;
}

/** Type guard for {@link OriginGetOriginVectorOptions}. */
export function isOriginGetOriginVectorOptions(value: unknown): value is OriginGetOriginVectorOptions {
    return typeof value === 'object' && value !== null && ('height' in value && 'origin' in value && 'width' in value);
}

/**
 * Check whether a rotated sprite's bounds intersect the screen.
 */
export interface OriginInScreenBoundsOptions {
    /**
     * The resolved origin offset.
     */
    origin: Vector2;
    /**
     * The sprite centre.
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

/** Type guard for {@link OriginInScreenBoundsOptions}. */
export function isOriginInScreenBoundsOptions(value: unknown): value is OriginInScreenBoundsOptions {
    return typeof value === 'object' && value !== null && ('origin' in value && 'position' in value && 'rotation' in value && 'size' in value);
}

/**
 * Resolve a 3D anchor point relative to an image size and origin.
 */
export interface OriginResolveAnchor3dOptions {
    /**
     * The anchor offset in texture pixels.
     */
    anchor: Vector3;
    /**
     * The image height.
     */
    height: number;
    /**
     * The anchor origin.
     */
    origin: OsbOrigin;
    /**
     * The image width.
     */
    width: number;
}

/** Type guard for {@link OriginResolveAnchor3dOptions}. */
export function isOriginResolveAnchor3dOptions(value: unknown): value is OriginResolveAnchor3dOptions {
    return typeof value === 'object' && value !== null && ('anchor' in value && 'height' in value && 'origin' in value && 'width' in value);
}

/**
 * Resolve a 2D anchor point relative to an image size and origin.
 */
export interface OriginResolveAnchorOptions {
    /**
     * The anchor offset in texture pixels.
     */
    anchor: Vector2;
    /**
     * The image height.
     */
    height: number;
    /**
     * The anchor origin.
     */
    origin: OsbOrigin;
    /**
     * The image width.
     */
    width: number;
}

/** Type guard for {@link OriginResolveAnchorOptions}. */
export function isOriginResolveAnchorOptions(value: unknown): value is OriginResolveAnchorOptions {
    return typeof value === 'object' && value !== null && ('anchor' in value && 'height' in value && 'origin' in value && 'width' in value);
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
 * A request for the current object's parent in a tree.
 */
export interface ParentOptions {
    /**
     * The root scene, when resolving a scene child parent.
     */
    scene?: Scene2d | null;
    /**
     * The root 3D scene, when resolving a scene child parent.
     */
    scene3d?: Scene3d | null;
}

/** Type guard for {@link ParentOptions}. */
export function isParentOptions(value: unknown): value is ParentOptions {
    return typeof value === 'object' && value !== null && ('scene' in value || 'scene3d' in value);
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
    parseOptions?: ObjParseOptions;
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
    parseOptions?: ObjParseOptions;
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
 * An archive's bytes.
 */
export interface ProjectBytesOptions {
    /**
     * The archive bytes.
     */
    bytes: number[];
}

/** Type guard for {@link ProjectBytesOptions}. */
export function isProjectBytesOptions(value: unknown): value is ProjectBytesOptions {
    return typeof value === 'object' && value !== null && ('bytes' in value);
}

/**
 * A project folder.
 */
export interface ProjectFolderOptions {
    /**
     * The manifest file name (`osbp.yaml` by default).
     */
    manifestFile?: string | null;
    /**
     * The project root.
     */
    root: string;
}

/** Type guard for {@link ProjectFolderOptions}. */
export function isProjectFolderOptions(value: unknown): value is ProjectFolderOptions {
    return typeof value === 'object' && value !== null && ('root' in value);
}

/**
 * A manifest.
 */
export interface ProjectManifestOptions {
    /**
     * The manifest.
     */
    manifest: ProjectManifest;
}

/** Type guard for {@link ProjectManifestOptions}. */
export function isProjectManifestOptions(value: unknown): value is ProjectManifestOptions {
    return typeof value === 'object' && value !== null && ('manifest' in value);
}

/**
 * `Project.packFolder`.
 */
export interface ProjectPackFolderOptions {
    /**
     * Extra files (e.g. the After Effects project), replacing collected files
     * with the same path.
     */
    extraEntries?: ArchiveEntry[];
    /**
     * The gzip level (0-9, default 6).
     */
    level?: number | null;
    /**
     * The manifest file name (`osbp.yaml` by default).
     */
    manifestFile?: string | null;
    /**
     * Write the archive to this file instead of returning its bytes.
     */
    output?: string | null;
    /**
     * The project root.
     */
    root: string;
}

/** Type guard for {@link ProjectPackFolderOptions}. */
export function isProjectPackFolderOptions(value: unknown): value is ProjectPackFolderOptions {
    return typeof value === 'object' && value !== null && ('root' in value);
}

/**
 * `Project.pack`: archive entries.
 */
export interface ProjectPackOptions {
    /**
     * The files to archive.
     */
    entries: ArchiveEntry[];
    /**
     * The gzip level (0-9, default 6).
     */
    level?: number | null;
}

/** Type guard for {@link ProjectPackOptions}. */
export function isProjectPackOptions(value: unknown): value is ProjectPackOptions {
    return typeof value === 'object' && value !== null && ('entries' in value);
}

/**
 * `Project.setExtension`.
 */
export interface ProjectSetExtensionOptions {
    /**
     * The adapter id.
     */
    adapterId: string;
    /**
     * The manifest.
     */
    manifest: ProjectManifest;
    /**
     * The adapter's data (`null` removes it).
     */
    value: unknown;
}

/** Type guard for {@link ProjectSetExtensionOptions}. */
export function isProjectSetExtensionOptions(value: unknown): value is ProjectSetExtensionOptions {
    return typeof value === 'object' && value !== null && ('adapterId' in value && 'manifest' in value && 'value' in value);
}

/**
 * `Project.unpackFolder`.
 */
export interface ProjectUnpackFolderOptions {
    /**
     * The archive bytes (used when `path` is absent).
     */
    bytes?: number[];
    /**
     * The manifest file name (`osbp.yaml` by default).
     */
    manifestFile?: string | null;
    /**
     * The archive file.
     */
    path?: string | null;
    /**
     * The folder to extract into.
     */
    target: string;
}

/** Type guard for {@link ProjectUnpackFolderOptions}. */
export function isProjectUnpackFolderOptions(value: unknown): value is ProjectUnpackFolderOptions {
    return typeof value === 'object' && value !== null && ('target' in value);
}

/**
 * Return the conjugate of a quaternion.
 */
export interface QuaternionConjugateOptions {
    /**
     * The input quaternion.
     */
    quaternion: Quaternion;
}

/** Type guard for {@link QuaternionConjugateOptions}. */
export function isQuaternionConjugateOptions(value: unknown): value is QuaternionConjugateOptions {
    return typeof value === 'object' && value !== null && ('quaternion' in value);
}

/**
 * Compute the dot product of two quaternions.
 */
export interface QuaternionDotOptions {
    /**
     * The first quaternion.
     */
    a: Quaternion;
    /**
     * The second quaternion.
     */
    b: Quaternion;
}

/** Type guard for {@link QuaternionDotOptions}. */
export function isQuaternionDotOptions(value: unknown): value is QuaternionDotOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Build a quaternion from an axis and an angle (radians).
 */
export interface QuaternionFromAxisAngleOptions {
    /**
     * The rotation angle in radians.
     */
    angle: number;
    /**
     * The rotation axis.
     */
    axis: Vector3;
}

/** Type guard for {@link QuaternionFromAxisAngleOptions}. */
export function isQuaternionFromAxisAngleOptions(value: unknown): value is QuaternionFromAxisAngleOptions {
    return typeof value === 'object' && value !== null && ('angle' in value && 'axis' in value);
}

/**
 * Build a quaternion from intrinsic XYZ Euler angles (radians).
 */
export interface QuaternionFromEulerOptions {
    /**
     * The X rotation in radians.
     */
    x: number;
    /**
     * The Y rotation in radians.
     */
    y: number;
    /**
     * The Z rotation in radians.
     */
    z: number;
}

/** Type guard for {@link QuaternionFromEulerOptions}. */
export function isQuaternionFromEulerOptions(value: unknown): value is QuaternionFromEulerOptions {
    return typeof value === 'object' && value !== null && ('x' in value && 'y' in value && 'z' in value);
}

/**
 * Return the length of a quaternion.
 */
export interface QuaternionLengthOptions {
    /**
     * The input quaternion.
     */
    quaternion: Quaternion;
}

/** Type guard for {@link QuaternionLengthOptions}. */
export function isQuaternionLengthOptions(value: unknown): value is QuaternionLengthOptions {
    return typeof value === 'object' && value !== null && ('quaternion' in value);
}

/**
 * Multiply two quaternions.
 */
export interface QuaternionMultiplyOptions {
    /**
     * The left quaternion.
     */
    a: Quaternion;
    /**
     * The right quaternion.
     */
    b: Quaternion;
}

/** Type guard for {@link QuaternionMultiplyOptions}. */
export function isQuaternionMultiplyOptions(value: unknown): value is QuaternionMultiplyOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Normalize a quaternion to unit length.
 */
export interface QuaternionNormalizeOptions {
    /**
     * The quaternion to normalize.
     */
    quaternion: Quaternion;
}

/** Type guard for {@link QuaternionNormalizeOptions}. */
export function isQuaternionNormalizeOptions(value: unknown): value is QuaternionNormalizeOptions {
    return typeof value === 'object' && value !== null && ('quaternion' in value);
}

/**
 * Rotate a 3D vector by a quaternion.
 */
export interface QuaternionRotateVectorOptions {
    /**
     * The rotation quaternion.
     */
    quaternion: Quaternion;
    /**
     * The vector to rotate.
     */
    vector: Vector3;
}

/** Type guard for {@link QuaternionRotateVectorOptions}. */
export function isQuaternionRotateVectorOptions(value: unknown): value is QuaternionRotateVectorOptions {
    return typeof value === 'object' && value !== null && ('quaternion' in value && 'vector' in value);
}

/**
 * Spherically interpolate between two quaternions.
 */
export interface QuaternionSlerpOptions {
    /**
     * The quaternion at `t = 0`.
     */
    a: Quaternion;
    /**
     * The quaternion at `t = 1`.
     */
    b: Quaternion;
    /**
     * The interpolation factor.
     */
    t: number;
}

/** Type guard for {@link QuaternionSlerpOptions}. */
export function isQuaternionSlerpOptions(value: unknown): value is QuaternionSlerpOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value && 't' in value);
}

/**
 * Convert a quaternion to a rotation matrix.
 */
export interface QuaternionToMatrixOptions {
    /**
     * The quaternion to convert.
     */
    quaternion: Quaternion;
}

/** Type guard for {@link QuaternionToMatrixOptions}. */
export function isQuaternionToMatrixOptions(value: unknown): value is QuaternionToMatrixOptions {
    return typeof value === 'object' && value !== null && ('quaternion' in value);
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
 * `Render.planBakes`.
 */
export interface RenderPlanBakesOptions {
    /**
     * The planning options.
     */
    options?: BakePlanOptions | null;
    /**
     * The After Effects project.
     */
    project: AeProject;
}

/** Type guard for {@link RenderPlanBakesOptions}. */
export function isRenderPlanBakesOptions(value: unknown): value is RenderPlanBakesOptions {
    return typeof value === 'object' && value !== null && ('project' in value);
}

/**
 * A shape-rendering request: a canvas, a background and a shape list.
 */
export interface RenderShapesOptions {
    /**
     * The background colour (default transparent).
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
 * A generic object lookup request against a scene or the generator runtime.
 */
export interface RuntimeObjectLookupOptions {
    /**
     * The object index to look up.
     */
    index?: number | null;
    /**
     * The object name to look up.
     */
    name?: string | null;
}

/** Type guard for {@link RuntimeObjectLookupOptions}. */
export function isRuntimeObjectLookupOptions(value: unknown): value is RuntimeObjectLookupOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'name' in value);
}

/**
 * Set a sample's static configuration: export flag and in/out points (a
 * sample playing outside them is dropped from output).
 */
export interface SampleConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them). Either point of a pair may be left
     * open: it then runs to the first or last command. Pairs are resolved into
     * ordered, merged timespans.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * Whether the sample is excluded from output.
     */
    exclude?: boolean | null;
}

/** Type guard for {@link SampleConfigureOptions}. */
export function isSampleConfigureOptions(value: unknown): value is SampleConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'exclude' in value);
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
     * Optional writer/export settings.
     */
    exportSettings?: ExportSettings | null;
}

/** Type guard for {@link SampleWriteOsbOptions}. */
export function isSampleWriteOsbOptions(value: unknown): value is SampleWriteOsbOptions {
    return typeof value === 'object' && value !== null && ('exportSettings' in value);
}

/**
 * Create or configure the sampling of generated `color` commands.
 */
export interface SamplingColorOptions {
    /**
     * The reduction algorithm.
     */
    algorithm?: SamplingAlgorithm | null;
    /**
     * Decimal places each value is rounded to.
     */
    decimals?: number | null;
    /**
     * Converts easings into sampled linear commands (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * Milliseconds before the last keyframe kept as sampled (not reduced).
     */
    endThreshold?: number | null;
    /**
     * A sampling value to start from; the other fields override it.
     */
    sampling?: ColorSampling | null;
    /**
     * Removes jitter before reducing (inherits the sampling default; off by default).
     */
    smoothing?: MotionSmoothing | null;
    /**
     * Milliseconds from the first keyframe kept as sampled (not reduced).
     */
    startThreshold?: number | null;
    /**
     * Milliseconds at the start of the command set kept as sampled (not
     * reduced); sets both thresholds when `startThreshold`/`endThreshold`
     * are unset.
     */
    threshold?: number | null;
    /**
     * The sample step in milliseconds.
     */
    timeStep?: number | null;
    /**
     * The largest error a reduced command may have, in this kind's units.
     */
    tolerance?: number | null;
}

/** Type guard for {@link SamplingColorOptions}. */
export function isSamplingColorOptions(value: unknown): value is SamplingColorOptions {
    return typeof value === 'object' && value !== null && ('algorithm' in value || 'decimals' in value || 'easingBake' in value || 'endThreshold' in value || 'sampling' in value || 'smoothing' in value || 'startThreshold' in value || 'threshold' in value || 'timeStep' in value || 'tolerance' in value);
}

/**
 * Create or configure the sampling of generated `fade` commands.
 */
export interface SamplingFadeOptions {
    /**
     * The reduction algorithm.
     */
    algorithm?: SamplingAlgorithm | null;
    /**
     * Decimal places each value is rounded to.
     */
    decimals?: number | null;
    /**
     * Converts easings into sampled linear commands (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * Milliseconds before the last keyframe kept as sampled (not reduced).
     */
    endThreshold?: number | null;
    /**
     * A sampling value to start from; the other fields override it.
     */
    sampling?: FadeSampling | null;
    /**
     * Removes jitter before reducing (inherits the sampling default; off by default).
     */
    smoothing?: MotionSmoothing | null;
    /**
     * Milliseconds from the first keyframe kept as sampled (not reduced).
     */
    startThreshold?: number | null;
    /**
     * Milliseconds at the start of the command set kept as sampled (not
     * reduced); sets both thresholds when `startThreshold`/`endThreshold`
     * are unset.
     */
    threshold?: number | null;
    /**
     * The sample step in milliseconds.
     */
    timeStep?: number | null;
    /**
     * The largest error a reduced command may have, in this kind's units.
     */
    tolerance?: number | null;
}

/** Type guard for {@link SamplingFadeOptions}. */
export function isSamplingFadeOptions(value: unknown): value is SamplingFadeOptions {
    return typeof value === 'object' && value !== null && ('algorithm' in value || 'decimals' in value || 'easingBake' in value || 'endThreshold' in value || 'sampling' in value || 'smoothing' in value || 'startThreshold' in value || 'threshold' in value || 'timeStep' in value || 'tolerance' in value);
}

/**
 * Create or configure the sampling of generated `move` commands.
 */
export interface SamplingMoveOptions {
    /**
     * The reduction algorithm.
     */
    algorithm?: SamplingAlgorithm | null;
    /**
     * Decimal places each value is rounded to.
     */
    decimals?: number | null;
    /**
     * Converts easings into sampled linear commands (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * Milliseconds before the last keyframe kept as sampled (not reduced).
     */
    endThreshold?: number | null;
    /**
     * A sampling value to start from; the other fields override it.
     */
    sampling?: MoveSampling | null;
    /**
     * Removes jitter before reducing (inherits the sampling default; off by default).
     */
    smoothing?: MotionSmoothing | null;
    /**
     * Milliseconds from the first keyframe kept as sampled (not reduced).
     */
    startThreshold?: number | null;
    /**
     * Milliseconds at the start of the command set kept as sampled (not
     * reduced); sets both thresholds when `startThreshold`/`endThreshold`
     * are unset.
     */
    threshold?: number | null;
    /**
     * The sample step in milliseconds.
     */
    timeStep?: number | null;
    /**
     * The largest error a reduced command may have, in this kind's units.
     */
    tolerance?: number | null;
}

/** Type guard for {@link SamplingMoveOptions}. */
export function isSamplingMoveOptions(value: unknown): value is SamplingMoveOptions {
    return typeof value === 'object' && value !== null && ('algorithm' in value || 'decimals' in value || 'easingBake' in value || 'endThreshold' in value || 'sampling' in value || 'smoothing' in value || 'startThreshold' in value || 'threshold' in value || 'timeStep' in value || 'tolerance' in value);
}

/**
 * Create or configure the sampling of generated `moveX` commands.
 */
export interface SamplingMoveXOptions {
    /**
     * The reduction algorithm.
     */
    algorithm?: SamplingAlgorithm | null;
    /**
     * Decimal places each value is rounded to.
     */
    decimals?: number | null;
    /**
     * Converts easings into sampled linear commands (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * Milliseconds before the last keyframe kept as sampled (not reduced).
     */
    endThreshold?: number | null;
    /**
     * A sampling value to start from; the other fields override it.
     */
    sampling?: MoveXSampling | null;
    /**
     * Removes jitter before reducing (inherits the sampling default; off by default).
     */
    smoothing?: MotionSmoothing | null;
    /**
     * Milliseconds from the first keyframe kept as sampled (not reduced).
     */
    startThreshold?: number | null;
    /**
     * Milliseconds at the start of the command set kept as sampled (not
     * reduced); sets both thresholds when `startThreshold`/`endThreshold`
     * are unset.
     */
    threshold?: number | null;
    /**
     * The sample step in milliseconds.
     */
    timeStep?: number | null;
    /**
     * The largest error a reduced command may have, in this kind's units.
     */
    tolerance?: number | null;
}

/** Type guard for {@link SamplingMoveXOptions}. */
export function isSamplingMoveXOptions(value: unknown): value is SamplingMoveXOptions {
    return typeof value === 'object' && value !== null && ('algorithm' in value || 'decimals' in value || 'easingBake' in value || 'endThreshold' in value || 'sampling' in value || 'smoothing' in value || 'startThreshold' in value || 'threshold' in value || 'timeStep' in value || 'tolerance' in value);
}

/**
 * Create or configure the sampling of generated `moveY` commands.
 */
export interface SamplingMoveYOptions {
    /**
     * The reduction algorithm.
     */
    algorithm?: SamplingAlgorithm | null;
    /**
     * Decimal places each value is rounded to.
     */
    decimals?: number | null;
    /**
     * Converts easings into sampled linear commands (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * Milliseconds before the last keyframe kept as sampled (not reduced).
     */
    endThreshold?: number | null;
    /**
     * A sampling value to start from; the other fields override it.
     */
    sampling?: MoveYSampling | null;
    /**
     * Removes jitter before reducing (inherits the sampling default; off by default).
     */
    smoothing?: MotionSmoothing | null;
    /**
     * Milliseconds from the first keyframe kept as sampled (not reduced).
     */
    startThreshold?: number | null;
    /**
     * Milliseconds at the start of the command set kept as sampled (not
     * reduced); sets both thresholds when `startThreshold`/`endThreshold`
     * are unset.
     */
    threshold?: number | null;
    /**
     * The sample step in milliseconds.
     */
    timeStep?: number | null;
    /**
     * The largest error a reduced command may have, in this kind's units.
     */
    tolerance?: number | null;
}

/** Type guard for {@link SamplingMoveYOptions}. */
export function isSamplingMoveYOptions(value: unknown): value is SamplingMoveYOptions {
    return typeof value === 'object' && value !== null && ('algorithm' in value || 'decimals' in value || 'easingBake' in value || 'endThreshold' in value || 'sampling' in value || 'smoothing' in value || 'startThreshold' in value || 'threshold' in value || 'timeStep' in value || 'tolerance' in value);
}

/**
 * Create or configure the sampling of every generated command kind.
 */
export interface SamplingOptions {
    /**
     * The default reduction algorithm for every kind.
     */
    algorithm?: SamplingAlgorithm | null;
    /**
     * `color` sampling.
     */
    color?: ColorSampling | null;
    /**
     * The default decimal places for every kind.
     */
    decimals?: number | null;
    /**
     * Converts selected easings into sampled linear commands (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * The default end threshold (ms before the last keyframe kept as sampled).
     */
    endThreshold?: number | null;
    /**
     * `fade` sampling.
     */
    fade?: FadeSampling | null;
    /**
     * `move` sampling.
     */
    move?: MoveSampling | null;
    /**
     * `moveX` sampling.
     */
    moveX?: MoveXSampling | null;
    /**
     * `moveY` sampling.
     */
    moveY?: MoveYSampling | null;
    /**
     * `rotate` sampling.
     */
    rotate?: RotateSampling | null;
    /**
     * A sampling value to start from; the other fields override it.
     */
    sampling?: CommandSampling | null;
    /**
     * `scale` sampling.
     */
    scale?: ScaleSampling | null;
    /**
     * `scaleVec` sampling.
     */
    scaleVec?: ScaleVecSampling | null;
    /**
     * The default jitter smoothing for every kind (off by default).
     */
    smoothing?: MotionSmoothing | null;
    /**
     * The default start threshold (ms from the first keyframe kept as sampled).
     */
    startThreshold?: number | null;
    /**
     * The default start and end threshold (ms kept as sampled) for every kind.
     */
    threshold?: number | null;
    /**
     * The default sample step in milliseconds for every kind.
     */
    timeStep?: number | null;
}

/** Type guard for {@link SamplingOptions}. */
export function isSamplingOptions(value: unknown): value is SamplingOptions {
    return typeof value === 'object' && value !== null && ('algorithm' in value || 'color' in value || 'decimals' in value || 'easingBake' in value || 'endThreshold' in value || 'fade' in value || 'move' in value || 'moveX' in value || 'moveY' in value || 'rotate' in value || 'sampling' in value || 'scale' in value || 'scaleVec' in value || 'smoothing' in value || 'startThreshold' in value || 'threshold' in value || 'timeStep' in value);
}

/**
 * Create or configure the sampling of generated `rotate` commands.
 */
export interface SamplingRotateOptions {
    /**
     * The reduction algorithm.
     */
    algorithm?: SamplingAlgorithm | null;
    /**
     * Decimal places each value is rounded to.
     */
    decimals?: number | null;
    /**
     * Converts easings into sampled linear commands (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * Milliseconds before the last keyframe kept as sampled (not reduced).
     */
    endThreshold?: number | null;
    /**
     * A sampling value to start from; the other fields override it.
     */
    sampling?: RotateSampling | null;
    /**
     * Removes jitter before reducing (inherits the sampling default; off by default).
     */
    smoothing?: MotionSmoothing | null;
    /**
     * Milliseconds from the first keyframe kept as sampled (not reduced).
     */
    startThreshold?: number | null;
    /**
     * Milliseconds at the start of the command set kept as sampled (not
     * reduced); sets both thresholds when `startThreshold`/`endThreshold`
     * are unset.
     */
    threshold?: number | null;
    /**
     * The sample step in milliseconds.
     */
    timeStep?: number | null;
    /**
     * The largest error a reduced command may have, in this kind's units.
     */
    tolerance?: number | null;
}

/** Type guard for {@link SamplingRotateOptions}. */
export function isSamplingRotateOptions(value: unknown): value is SamplingRotateOptions {
    return typeof value === 'object' && value !== null && ('algorithm' in value || 'decimals' in value || 'easingBake' in value || 'endThreshold' in value || 'sampling' in value || 'smoothing' in value || 'startThreshold' in value || 'threshold' in value || 'timeStep' in value || 'tolerance' in value);
}

/**
 * Create or configure the sampling of generated `scale` commands.
 */
export interface SamplingScaleOptions {
    /**
     * The reduction algorithm.
     */
    algorithm?: SamplingAlgorithm | null;
    /**
     * Decimal places each value is rounded to.
     */
    decimals?: number | null;
    /**
     * Converts easings into sampled linear commands (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * Milliseconds before the last keyframe kept as sampled (not reduced).
     */
    endThreshold?: number | null;
    /**
     * A sampling value to start from; the other fields override it.
     */
    sampling?: ScaleSampling | null;
    /**
     * Removes jitter before reducing (inherits the sampling default; off by default).
     */
    smoothing?: MotionSmoothing | null;
    /**
     * Milliseconds from the first keyframe kept as sampled (not reduced).
     */
    startThreshold?: number | null;
    /**
     * Milliseconds at the start of the command set kept as sampled (not
     * reduced); sets both thresholds when `startThreshold`/`endThreshold`
     * are unset.
     */
    threshold?: number | null;
    /**
     * The sample step in milliseconds.
     */
    timeStep?: number | null;
    /**
     * The largest error a reduced command may have, in this kind's units.
     */
    tolerance?: number | null;
}

/** Type guard for {@link SamplingScaleOptions}. */
export function isSamplingScaleOptions(value: unknown): value is SamplingScaleOptions {
    return typeof value === 'object' && value !== null && ('algorithm' in value || 'decimals' in value || 'easingBake' in value || 'endThreshold' in value || 'sampling' in value || 'smoothing' in value || 'startThreshold' in value || 'threshold' in value || 'timeStep' in value || 'tolerance' in value);
}

/**
 * Create or configure the sampling of generated `scaleVec` commands.
 */
export interface SamplingScaleVecOptions {
    /**
     * The reduction algorithm.
     */
    algorithm?: SamplingAlgorithm | null;
    /**
     * Decimal places each value is rounded to.
     */
    decimals?: number | null;
    /**
     * Converts easings into sampled linear commands (disabled by default).
     */
    easingBake?: EasingBake | null;
    /**
     * Milliseconds before the last keyframe kept as sampled (not reduced).
     */
    endThreshold?: number | null;
    /**
     * A sampling value to start from; the other fields override it.
     */
    sampling?: ScaleVecSampling | null;
    /**
     * Removes jitter before reducing (inherits the sampling default; off by default).
     */
    smoothing?: MotionSmoothing | null;
    /**
     * Milliseconds from the first keyframe kept as sampled (not reduced).
     */
    startThreshold?: number | null;
    /**
     * Milliseconds at the start of the command set kept as sampled (not
     * reduced); sets both thresholds when `startThreshold`/`endThreshold`
     * are unset.
     */
    threshold?: number | null;
    /**
     * The sample step in milliseconds.
     */
    timeStep?: number | null;
    /**
     * The largest error a reduced command may have, in this kind's units.
     */
    tolerance?: number | null;
}

/** Type guard for {@link SamplingScaleVecOptions}. */
export function isSamplingScaleVecOptions(value: unknown): value is SamplingScaleVecOptions {
    return typeof value === 'object' && value !== null && ('algorithm' in value || 'decimals' in value || 'easingBake' in value || 'endThreshold' in value || 'sampling' in value || 'smoothing' in value || 'startThreshold' in value || 'threshold' in value || 'timeStep' in value || 'tolerance' in value);
}

/**
 * A `Scene2d.addChild` request: append a child node, sprite or group to a
 * scene's root.
 */
export interface Scene2dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    child: Node2dChild;
    /**
     * The scene to update.
     */
    scene: Scene2d;
}

/** Type guard for {@link Scene2dAddChildOptions}. */
export function isScene2dAddChildOptions(value: unknown): value is Scene2dAddChildOptions {
    return typeof value === 'object' && value !== null && ('child' in value && 'scene' in value);
}

/**
 * A `Scene2d.addChildren` request: append several children to a scene's root.
 */
export interface Scene2dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    children: Node2dChild[];
    /**
     * The scene to update.
     */
    scene: Scene2d;
}

/** Type guard for {@link Scene2dAddChildrenOptions}. */
export function isScene2dAddChildrenOptions(value: unknown): value is Scene2dAddChildrenOptions {
    return typeof value === 'object' && value !== null && ('children' in value && 'scene' in value);
}

/**
 * Wire request for `Scene2d.addTimeline` with its payload fields.
 */
export interface Scene2dAddTimelineOptions {
    /**
     * The timeline to add.
     */
    timeline: TimelineContext;
}

/** Type guard for {@link Scene2dAddTimelineOptions}. */
export function isScene2dAddTimelineOptions(value: unknown): value is Scene2dAddTimelineOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Set a 2D scene's static configuration and return its information.
 */
export interface Scene2dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
}

/** Type guard for {@link Scene2dConfigureOptions}. */
export function isScene2dConfigureOptions(value: unknown): value is Scene2dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value);
}

/**
 * A `Scene2d.createNode` request: an empty group node.
 */
export interface Scene2dCreateNodeOptions {
    /**
     * The target layer: an osu! layer assignment or a storyboard layer handle.
     */
    layer?: Layer | OsbLayer | string | null;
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
 * A `Scene2d.generate` request: a plain 2D scene.
 */
export interface Scene2dGenerateOptions {
    /**
     * The 2D scene.
     */
    input: Scene2d;
}

/** Type guard for {@link Scene2dGenerateOptions}. */
export function isScene2dGenerateOptions(value: unknown): value is Scene2dGenerateOptions {
    return typeof value === 'object' && value !== null && ('input' in value);
}

/**
 * A 2D scene sampling request.
 */
export interface Scene2dStateOptions {
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Scene2dStateOptions}. */
export function isScene2dStateOptions(value: unknown): value is Scene2dStateOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * A `Scene2d.timeRange` request: read a scene's keyframed span.
 */
export interface Scene2dTimeRangeOptions {
    /**
     * The scene to inspect.
     */
    scene: Scene2d;
}

/** Type guard for {@link Scene2dTimeRangeOptions}. */
export function isScene2dTimeRangeOptions(value: unknown): value is Scene2dTimeRangeOptions {
    return typeof value === 'object' && value !== null && ('scene' in value);
}

/**
 * A `Scene3d.addChild` request: append a child node, sprite or group to a
 * scene's root list.
 */
export interface Scene3dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    child: Node3dChild;
    /**
     * The scene to update.
     */
    scene: Scene3d;
}

/** Type guard for {@link Scene3dAddChildOptions}. */
export function isScene3dAddChildOptions(value: unknown): value is Scene3dAddChildOptions {
    return typeof value === 'object' && value !== null && ('child' in value && 'scene' in value);
}

/**
 * A `Scene3d.addChildren` request: append several children to a scene's root list.
 */
export interface Scene3dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    children: Node3dChild[];
    /**
     * The scene to update.
     */
    scene: Scene3d;
}

/** Type guard for {@link Scene3dAddChildrenOptions}. */
export function isScene3dAddChildrenOptions(value: unknown): value is Scene3dAddChildrenOptions {
    return typeof value === 'object' && value !== null && ('children' in value && 'scene' in value);
}

/**
 * Wire request for `Scene3d.addTimeline` with its payload fields.
 */
export interface Scene3dAddTimelineOptions {
    /**
     * The timeline to add.
     */
    timeline: TimelineContext;
}

/** Type guard for {@link Scene3dAddTimelineOptions}. */
export function isScene3dAddTimelineOptions(value: unknown): value is Scene3dAddTimelineOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Set a 3D scene's static configuration and return its information.
 */
export interface Scene3dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
}

/** Type guard for {@link Scene3dConfigureOptions}. */
export function isScene3dConfigureOptions(value: unknown): value is Scene3dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value);
}

/**
 * A `Scene3d.generate` request: a plain 3D scene.
 */
export interface Scene3dGenerateOptions {
    /**
     * The 3D scene.
     */
    input: Scene3d;
}

/** Type guard for {@link Scene3dGenerateOptions}. */
export function isScene3dGenerateOptions(value: unknown): value is Scene3dGenerateOptions {
    return typeof value === 'object' && value !== null && ('input' in value);
}

/**
 * A 3D scene sampling request.
 */
export interface Scene3dStateOptions {
    /**
     * The sample time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link Scene3dStateOptions}. */
export function isScene3dStateOptions(value: unknown): value is Scene3dStateOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * A `Scene3d.timeRange` request: read a scene's keyframed span.
 */
export interface Scene3dTimeRangeOptions {
    /**
     * The scene to inspect.
     */
    scene: Scene3d;
}

/** Type guard for {@link Scene3dTimeRangeOptions}. */
export function isScene3dTimeRangeOptions(value: unknown): value is Scene3dTimeRangeOptions {
    return typeof value === 'object' && value !== null && ('scene' in value);
}

/**
 * A 3D scene camera factory request.
 */
export interface SceneCamera3dCreateOptions {
    /**
     * An optional camera selection index.
     */
    index?: number | null;
    /**
     * The 3D projection kind.
     */
    kind?: Camera3dKind | null;
    /**
     * An optional camera name.
     */
    name?: string | null;
}

/** Type guard for {@link SceneCamera3dCreateOptions}. */
export function isSceneCamera3dCreateOptions(value: unknown): value is SceneCamera3dCreateOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'kind' in value || 'name' in value);
}

/**
 * A 2D scene camera factory request.
 */
export interface SceneCameraCreateOptions {
    /**
     * An optional camera selection index.
     */
    index?: number | null;
    /**
     * An optional camera name.
     */
    name?: string | null;
}

/** Type guard for {@link SceneCameraCreateOptions}. */
export function isSceneCameraCreateOptions(value: unknown): value is SceneCameraCreateOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'name' in value);
}

/**
 * A scene camera lookup request.
 */
export interface SceneCameraLookupOptions {
    /**
     * The camera index to look up.
     */
    index?: number | null;
    /**
     * The camera name to look up.
     */
    name?: string | null;
}

/** Type guard for {@link SceneCameraLookupOptions}. */
export function isSceneCameraLookupOptions(value: unknown): value is SceneCameraLookupOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'name' in value);
}

/**
 * A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
 */
export interface SceneCreateOptions {
    /**
     * An optional scene selection index.
     */
    index?: number | null;
    /**
     * An optional scene name for generator lookups.
     */
    name?: string | null;
}

/** Type guard for {@link SceneCreateOptions}. */
export function isSceneCreateOptions(value: unknown): value is SceneCreateOptions {
    return typeof value === 'object' && value !== null && ('index' in value || 'name' in value);
}

/**
 * A `Generator.generateScene` request: the scene to bake.
 */
export interface SceneGenerateOptions {
    /**
     * The generate options (time step, sampling, filters, easing intensities,
     * offsets and loops), from `Generator.createGenerateOptions`.
     */
    options?: GenerateOptions | null;
    /**
     * The 2D or 3D scene.
     */
    scene: Scene;
}

/** Type guard for {@link SceneGenerateOptions}. */
export function isSceneGenerateOptions(value: unknown): value is SceneGenerateOptions {
    return typeof value === 'object' && value !== null && ('scene' in value);
}

/**
 * A scene object factory request with a target scene.
 */
export interface SceneTargetOptions {
    /**
     * An optional layer.
     */
    layer?: OsbLayer | null;
    /**
     * An optional object name.
     */
    name?: string | null;
    /**
     * The target scene.
     */
    scene?: Scene2d | null;
    /**
     * The target 3D scene.
     */
    scene3d?: Scene3d | null;
}

/** Type guard for {@link SceneTargetOptions}. */
export function isSceneTargetOptions(value: unknown): value is SceneTargetOptions {
    return typeof value === 'object' && value !== null && ('layer' in value || 'name' in value || 'scene' in value || 'scene3d' in value);
}

/**
 * `Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.
 */
export interface ScriptgenAeBrewOptions {
    /**
     * The baking options for `project`.
     */
    bake?: AeStoryboardOptions | null;
    /**
     * Generate options applied to `project`'s keyframes before baking.
     */
    generate?: GenerateOptions | null;
    /**
     * The script options.
     */
    options?: AeBrewScriptOptions | null;
    /**
     * The After Effects project to bake (used when `storyboard` is omitted).
     */
    project?: AeProject | null;
    /**
     * The storyboard to mirror.
     */
    storyboard?: Storyboard | null;
}

/** Type guard for {@link ScriptgenAeBrewOptions}. */
export function isScriptgenAeBrewOptions(value: unknown): value is ScriptgenAeBrewOptions {
    return typeof value === 'object' && value !== null && ('bake' in value || 'generate' in value || 'options' in value || 'project' in value || 'storyboard' in value);
}

/**
 * `Scriptgen.sdk`.
 */
export interface ScriptgenSdkOptions {
    /**
     * The language to emit.
     */
    language?: SdkLanguage;
    /**
     * The module (class/constant) name (`AeProject` by default).
     */
    module?: string | null;
    /**
     * The After Effects project.
     */
    project: AeProject;
}

/** Type guard for {@link ScriptgenSdkOptions}. */
export function isScriptgenSdkOptions(value: unknown): value is ScriptgenSdkOptions {
    return typeof value === 'object' && value !== null && ('project' in value);
}

/**
 * `Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard`
 * composition) or from baking `project` (one source file per composition).
 */
export interface ScriptgenStorybrewOptions {
    /**
     * The baking options for `project`.
     */
    bake?: AeStoryboardOptions | null;
    /**
     * Generate options applied to `project`'s keyframes before baking.
     */
    generate?: GenerateOptions | null;
    /**
     * The script options.
     */
    options?: StorybrewScriptOptions | null;
    /**
     * The After Effects project to bake (used when `storyboard` is omitted).
     */
    project?: AeProject | null;
    /**
     * The storyboard to mirror.
     */
    storyboard?: Storyboard | null;
}

/** Type guard for {@link ScriptgenStorybrewOptions}. */
export function isScriptgenStorybrewOptions(value: unknown): value is ScriptgenStorybrewOptions {
    return typeof value === 'object' && value !== null && ('bake' in value || 'generate' in value || 'options' in value || 'project' in value || 'storyboard' in value);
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
 * Set a 2D sprite's static configuration (the node configuration plus its texture).
 */
export interface Sprite2dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin.
     */
    origin?: OsbOrigin | null;
    /**
     * The sprite texture path.
     */
    texturePath?: string | null;
}

/** Type guard for {@link Sprite2dConfigureOptions}. */
export function isSprite2dConfigureOptions(value: unknown): value is Sprite2dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'origin' in value || 'texturePath' in value);
}

/**
 * Create a 2D sprite node value.
 */
export interface Sprite2dCreateOptions {
    /**
     * Whether the sprite composites additively.
     */
    additive?: boolean | null;
    /**
     * Whether depth-of-field fallbacks are disabled.
     */
    dofDisabled?: boolean;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[];
    /**
     * Optional animation frame delay in milliseconds.
     */
    frameDelay?: number | null;
    /**
     * Optional animation frame count.
     */
    frames?: number | null;
    /**
     * Whether level-of-detail fallbacks are disabled.
     */
    lodDisabled?: boolean;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[];
    /**
     * Optional animation loop mode.
     */
    loopType?: OsbLoopType | null;
    /**
     * An optional sprite node name for generator lookups.
     */
    name?: string | null;
    /**
     * The 2D anchor origin.
     */
    origin?: OsbOrigin | null;
    /**
     * The sprite texture path.
     */
    texturePath: string;
}

/** Type guard for {@link Sprite2dCreateOptions}. */
export function isSprite2dCreateOptions(value: unknown): value is Sprite2dCreateOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value);
}

/**
 * Set a 3D sprite's static configuration (the node configuration plus its texture).
 */
export interface Sprite3dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The local pivot.
     */
    pivot?: Vector3 | null;
    /**
     * The child ordering strategy.
     */
    sorter?: SorterType | null;
    /**
     * The sort key used by index sorters.
     */
    sortIndex?: number | null;
    /**
     * The texture path.
     */
    texturePath?: string | null;
    /**
     * The painter's-algorithm depth.
     */
    zDepth?: number | null;
}

/** Type guard for {@link Sprite3dConfigureOptions}. */
export function isSprite3dConfigureOptions(value: unknown): value is Sprite3dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'origin' in value || 'pivot' in value || 'sorter' in value || 'sortIndex' in value || 'texturePath' in value || 'zDepth' in value);
}

/**
 * Create a 3D sprite node value.
 */
export interface Sprite3dCreateOptions {
    /**
     * Whether the sprite composites additively.
     */
    additive?: boolean | null;
    /**
     * Whether depth-of-field fallbacks are disabled.
     */
    dofDisabled?: boolean;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[];
    /**
     * Optional animation frame delay in milliseconds.
     */
    frameDelay?: number | null;
    /**
     * Optional animation frame count.
     */
    frames?: number | null;
    /**
     * Whether level-of-detail fallbacks are disabled.
     */
    lodDisabled?: boolean;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[];
    /**
     * Optional animation loop mode.
     */
    loopType?: OsbLoopType | null;
    /**
     * An optional sprite node name for generator lookups.
     */
    name?: string | null;
    /**
     * The 3D anchor origin id (`0..8`).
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
     * A custom storyboard bounds rectangle (defaults to the widescreen area).
     */
    bounds?: Box2 | null;
    /**
     * An additional origin offset in texture pixels.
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
 * Set a sprite's (or animation's) static configuration: name, export flags and
 * After Effects-style in/out points. Output clips the commands to the points:
 * commands crossing a point are split there and the state at the in point is
 * held, like a texture switch, so motion stays continuous.
 */
export interface SpriteConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them). Either point of a pair may be left
     * open: it then runs to the first or last command. Pairs are resolved into
     * ordered, merged timespans.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether the sprite is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The sprite's name.
     */
    name?: string | null;
}

/** Type guard for {@link SpriteConfigureOptions}. */
export function isSpriteConfigureOptions(value: unknown): value is SpriteConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'commandSplitThreshold' in value || 'exclude' in value || 'name' in value);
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
 * Generate procedural sprite resources and return the manifest of written files.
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
    context: ProjectionContext;
    /**
     * The output directory.
     */
    outDir: string;
    /**
     * The subdivision strategy.
     */
    projection: SpriteProjection;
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
     * The new initial color.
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
     * The new anchor origin.
     */
    origin?: OsbOrigin | null;
    /**
     * The new initial position.
     */
    position?: Vector2 | null;
    /**
     * The new initial rotation in radians.
     */
    rotation?: number | null;
    /**
     * The new initial scale.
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
 * A request to switch a sprite to another texture at a time with a hard cut.
 */
export interface SpriteSwitchTextureOptions {
    /**
     * How long the old sprite keeps drawing after `time`, in milliseconds.
     */
    overlap?: number;
    /**
     * The new texture path (relative to the mapset).
     */
    texturePath: string;
    /**
     * The switch time in milliseconds.
     */
    time: number;
}

/** Type guard for {@link SpriteSwitchTextureOptions}. */
export function isSpriteSwitchTextureOptions(value: unknown): value is SpriteSwitchTextureOptions {
    return typeof value === 'object' && value !== null && ('texturePath' in value && 'time' in value);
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
     * Optional writer/export settings.
     */
    exportSettings?: ExportSettings | null;
}

/** Type guard for {@link SpriteWriteOsbOptions}. */
export function isSpriteWriteOsbOptions(value: unknown): value is SpriteWriteOsbOptions {
    return typeof value === 'object' && value !== null && ('exportSettings' in value);
}

/**
 * Several `;`-separated statements without parameters.
 */
export interface SqliteBatchOptions {
    /**
     * The database handle from `Sqlite.open`.
     */
    handle: number;
    /**
     * The SQL statements.
     */
    sql: string;
}

/** Type guard for {@link SqliteBatchOptions}. */
export function isSqliteBatchOptions(value: unknown): value is SqliteBatchOptions {
    return typeof value === 'object' && value !== null && ('handle' in value && 'sql' in value);
}

/**
 * A request naming an open database.
 */
export interface SqliteHandleOptions {
    /**
     * The database handle from `Sqlite.open`.
     */
    handle: number;
}

/** Type guard for {@link SqliteHandleOptions}. */
export function isSqliteHandleOptions(value: unknown): value is SqliteHandleOptions {
    return typeof value === 'object' && value !== null && ('handle' in value);
}

/**
 * A request to migrate a database's schema.
 */
export interface SqliteMigrateOptions {
    /**
     * The database handle from `Sqlite.open`.
     */
    handle: number;
    /**
     * The migrations, in any order; those above the database's version and
     * up to the target run in version order.
     */
    migrations: SqliteMigration[];
    /**
     * The version to end at (default: the highest migration version).
     */
    targetVersion?: number | null;
}

/** Type guard for {@link SqliteMigrateOptions}. */
export function isSqliteMigrateOptions(value: unknown): value is SqliteMigrateOptions {
    return typeof value === 'object' && value !== null && ('handle' in value && 'migrations' in value);
}

/**
 * A request to mount a database as the `IO` file system.
 */
export interface SqliteMountOptions {
    /**
     * The column names (each defaults to the configured default column).
     */
    columns?: SqliteFileColumns | null;
    /**
     * The database handle from `Sqlite.open`.
     */
    handle: number;
    /**
     * The table that holds the files (default: the configured default table,
     * `osbtk_files` unless changed; created when missing). ASCII letters,
     * digits and `_`, not starting with a digit or `sqlite_`.
     */
    table?: string | null;
}

/** Type guard for {@link SqliteMountOptions}. */
export function isSqliteMountOptions(value: unknown): value is SqliteMountOptions {
    return typeof value === 'object' && value !== null && ('handle' in value);
}

/**
 * A request to open a SQLite database.
 */
export interface SqliteOpenOptions {
    /**
     * Create the file when it is missing (default `true`; ignored when read-only).
     */
    create?: boolean | null;
    /**
     * The database file path, or `:memory:` for a database that lives only in
     * memory (default: the configured default path, `osbtk.db` unless changed
     * with `Sqlite.setDefaults`).
     */
    path?: string | null;
    /**
     * Open the database read-only (default `false`).
     */
    readonly?: boolean | null;
}

/** Type guard for {@link SqliteOpenOptions}. */
export function isSqliteOpenOptions(value: unknown): value is SqliteOpenOptions {
    return typeof value === 'object' && value !== null && ('create' in value || 'path' in value || 'readonly' in value);
}

/**
 * A `Sqlite.setDefaults` request: only the given fields change.
 */
export interface SqliteSetDefaultsOptions {
    /**
     * The file table's column names; only the given ones change.
     */
    columns?: SqliteFileColumns | null;
    /**
     * The database `Sqlite.open` uses when given no path.
     */
    path?: string | null;
    /**
     * The file table `Sqlite.mount` uses.
     */
    table?: string | null;
    /**
     * The schema version stamped on databases `Sqlite.open` creates; `0`
     * stamps nothing.
     */
    userVersion?: number | null;
}

/** Type guard for {@link SqliteSetDefaultsOptions}. */
export function isSqliteSetDefaultsOptions(value: unknown): value is SqliteSetDefaultsOptions {
    return typeof value === 'object' && value !== null && ('columns' in value || 'path' in value || 'table' in value || 'userVersion' in value);
}

/**
 * One SQL statement and its parameters.
 */
export interface SqliteStatementOptions {
    /**
     * The database handle from `Sqlite.open`.
     */
    handle: number;
    /**
     * The parameters: an array for `?` placeholders, or an object for named
     * ones (`:name`, `@name` or `$name`, with or without the prefix). Values
     * are `null`, booleans (stored as `0`/`1`), numbers, strings, or blobs as
     * `{"$blob": [bytes]}`; other arrays and objects are stored as JSON text.
     */
    params?: unknown;
    /**
     * The SQL statement.
     */
    sql: string;
}

/** Type guard for {@link SqliteStatementOptions}. */
export function isSqliteStatementOptions(value: unknown): value is SqliteStatementOptions {
    return typeof value === 'object' && value !== null && ('handle' in value && 'sql' in value);
}

/**
 * A request to set a database's schema version.
 */
export interface SqliteUserVersionOptions {
    /**
     * The database handle from `Sqlite.open`.
     */
    handle: number;
    /**
     * The schema version (`PRAGMA user_version`).
     */
    version: number;
}

/** Type guard for {@link SqliteUserVersionOptions}. */
export function isSqliteUserVersionOptions(value: unknown): value is SqliteUserVersionOptions {
    return typeof value === 'object' && value !== null && ('handle' in value && 'version' in value);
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
     * The audio bitrate in kbit/s (unset: the encoder's default).
     */
    audioBitrate?: number | null;
    /**
     * The audio codec. Default: `aac`, or `opus` for `.webm` and `.mkv`.
     */
    audioCodec?: AudioCodec | null;
    /**
     * An optional audio track to mux.
     */
    audioPath?: string | null;
    /**
     * An optional beatmap model: its audio timeline, metadata, background,
     * hit objects and replay timing are used for the export.
     */
    beatmap?: Beatmap | null;
    /**
     * The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`.
     * The container follows the output's extension (`.mp4`, `.mov`, `.webm`,
     * `.mkv`, ...). In the browser the codec maps to its WebCodecs family (H.264,
     * HEVC, VP8, VP9, AV1 or ProRes).
     */
    codec?: VideoCodec | null;
    /**
     * The constant-rate-factor quality (`0`-`51`; lower is better). In the
     * browser it is the encoder's quantizer.
     */
    crf?: number | null;
    /**
     * Embed the beatmap metadata as video metadata (default when a beatmap is
     * given).
     */
    embedMetadata?: boolean | null;
    /**
     * Embed a thumbnail in the video (default when a beatmap or thumbnail is
     * available).
     */
    embedThumbnail?: boolean | null;
    /**
     * The end time in seconds (default: the last command's end time, even past the soundtrack).
     */
    end?: number | null;
    /**
     * The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
     */
    ffmpegPath?: string | null;
    /**
     * The `ffprobe` executable for this call (default: `Media.setTools`, then next to
     * `ffmpeg`, then `PATH`).
     */
    ffprobePath?: string | null;
    /**
     * The image format for `Media.exportStoryboardFrames` (default PNG).
     */
    format?: FrameImageFormat | null;
    /**
     * The frame rate (default `60`).
     */
    fps?: number | null;
    /**
     * Gameplay rendering options and per-element visibility toggles.
     */
    gameplay?: GameplayOptions | null;
    /**
     * The output height in pixels.
     */
    height: number;
    /**
     * Draw the beatmap's osu! hit objects (default when a beatmap is given).
     */
    hitobjects?: boolean | null;
    /**
     * Enable gameplay hitsounds mixed into the soundtrack (default: enabled
     * when a beatmap is supplied). Samples come from `mapsetPath` when given,
     * otherwise from the skin.
     */
    hitsounds?: boolean | null;
    /**
     * The JPEG quality for exported frames (`1`-`100`, default `90`).
     */
    jpegQuality?: number | null;
    /**
     * The mapset folder (or `.osz` archive / `.osu` file) used to load
     * beatmap hitsound samples and default audio/background assets.
     */
    mapsetPath?: string | null;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["HD",
     * "HR"]`). Defaults to `["CN"]` (Cinema, which auto-plays and hides
     * gameplay for storyboard showcases) when neither `replayPath` nor
     * `replayMode` is given; an empty list enables NoMod (visible gameplay).
     */
    mods?: string[] | null;
    /**
     * The output path: the video/GIF file, or the output directory for
     * exported frames.
     */
    output: string;
    /**
     * The output directory for `Media.exportStoryboardFrames` (overrides
     * `output` when set).
     */
    outputDir?: string | null;
    /**
     * The output pixel format (default `yuv420p`).
     */
    pixelFormat?: PixelFormat | null;
    /**
     * The encoder speed/size trade-off (ffmpeg `-preset`; native only).
     */
    preset?: VideoPreset | null;
    /**
     * How to produce cursor input when no `replayPath` is given (default:
     * generated by the active automation mod; an explicit `replayPath` wins).
     */
    replayMode?: ReplayMode | null;
    /**
     * An `.osr` replay file whose cursor is rendered over the gameplay.
     */
    replayPath?: string | null;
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
     * Use the skin's hitsound samples instead of samples from `mapsetPath`
     * (default `false`).
     */
    skinHitsounds?: boolean | null;
    /**
     * A skin folder path or `.osk` archive used to draw hit objects and
     * resolve skin hitsounds (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    skinPath?: string | null;
    /**
     * The start time in seconds (default: the beatmap audio timeline's start,
     * usually `0`; an explicit negative pre-roll starts at the storyboard's
     * first command).
     */
    start?: number | null;
    /**
     * How much to darken the storyboard under the gameplay (`0` = none, `1` =
     * fully black); values above `1` are treated as percentages.
     */
    storyboardDim?: number | null;
    /**
     * The `.osb` storyboard text.
     */
    text: string;
    /**
     * An explicit thumbnail image path (default: the beatmap background, or a
     * frame at `PreviewTime + 5s` when available).
     */
    thumbnailPath?: string | null;
    /**
     * The thumbnail frame time in seconds (overrides `PreviewTime + 5s`).
     */
    thumbnailTime?: number | null;
    /**
     * The video bitrate in kbit/s (unset: quality-based, from `crf`).
     */
    videoBitrate?: number | null;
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
 * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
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
    context: ProjectionContext;
    /**
     * The subdivision strategy.
     */
    projection: SpriteProjection;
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
    atlas: GlyphAtlas;
    /**
     * The layout options.
     */
    layoutOptions?: TextOptions;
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
 * A request to measure a text without rendering it.
 */
export interface TextMeasureOptions {
    /**
     * The style.
     */
    style?: TextStyle;
    /**
     * The text.
     */
    text: string;
}

/** Type guard for {@link TextMeasureOptions}. */
export function isTextMeasureOptions(value: unknown): value is TextMeasureOptions {
    return typeof value === 'object' && value !== null && ('text' in value);
}

/**
 * A request to render a whole text into one image.
 */
export interface TextRenderOptions {
    /**
     * The output image path (its extension selects the format).
     */
    output: string;
    /**
     * The style.
     */
    style?: TextStyle;
    /**
     * The text.
     */
    text: string;
}

/** Type guard for {@link TextRenderOptions}. */
export function isTextRenderOptions(value: unknown): value is TextRenderOptions {
    return typeof value === 'object' && value !== null && ('output' in value && 'text' in value);
}

/**
 * A request carrying a block of text (an effect script, `.osu` or `.osb`).
 */
export interface TextRequestOptions {
    /**
     * The text payload.
     */
    text: string;
}

/** Type guard for {@link TextRequestOptions}. */
export function isTextRequestOptions(value: unknown): value is TextRequestOptions {
    return typeof value === 'object' && value !== null && ('text' in value);
}

/**
 * A request to create a text style with defaults filled in.
 */
export interface TextStyleCreateOptions {
    /**
     * How lines align inside the block.
     */
    align?: TextAlign;
    /**
     * Paragraph box height; glyphs outside are clipped when rendered.
     */
    boxHeight?: number | null;
    /**
     * Paragraph box width used for wrapping and alignment.
     */
    boxWidth?: number | null;
    /**
     * The fill color.
     */
    color?: Color4;
    /**
     * The reading direction.
     */
    direction?: TextDirection;
    /**
     * Image effects (glow, shadow, outline, gradient, pattern, ...) applied to each rendered image.
     */
    effects?: ImageOptions | null;
    /**
     * The font.
     */
    font?: TextFont;
    /**
     * Paragraph justification; overrides `align` when set.
     */
    justify?: TextJustify | null;
    /**
     * Per-character manual kerning runs.
     */
    kerning?: TextKernRun[];
    /**
     * Extra space between characters in pixels (tracking).
     */
    letterSpacing?: number;
    /**
     * The line height as a multiple of the font's natural line height.
     */
    lineHeight?: number;
    /**
     * Wrap horizontal lines longer than this many pixels at word boundaries.
     */
    maxWidth?: number | null;
    /**
     * Transparent pixels around each rendered image, leaving room for effects.
     */
    padding?: number;
    /**
     * Per-character style runs.
     */
    runs?: TextStyleRun[];
    /**
     * The font size in pixels (the em height).
     */
    size?: number;
    /**
     * Extra space added to whitespace characters in pixels.
     */
    wordSpacing?: number;
}

/** Type guard for {@link TextStyleCreateOptions}. */
export function isTextStyleCreateOptions(value: unknown): value is TextStyleCreateOptions {
    return typeof value === 'object' && value !== null && ('align' in value || 'boxHeight' in value || 'boxWidth' in value || 'color' in value || 'direction' in value || 'effects' in value || 'font' in value || 'justify' in value || 'kerning' in value || 'letterSpacing' in value || 'lineHeight' in value || 'maxWidth' in value || 'padding' in value || 'runs' in value || 'size' in value || 'wordSpacing' in value);
}

/**
 * A request to render each unit of a text into its own cached image.
 */
export interface TextUnitsOptions {
    /**
     * Reuse an existing image with the same content hash instead of re-rendering it.
     */
    cache?: boolean;
    /**
     * Delete images in `directory` with `prefix` that this text no longer uses.
     */
    cleanup?: boolean;
    /**
     * The output folder for the unit images.
     */
    directory: string;
    /**
     * The file name prefix of the unit images.
     */
    prefix?: string;
    /**
     * The style.
     */
    style?: TextStyle;
    /**
     * The text.
     */
    text: string;
    /**
     * How the text is split.
     */
    unit?: TextUnit;
}

/** Type guard for {@link TextUnitsOptions}. */
export function isTextUnitsOptions(value: unknown): value is TextUnitsOptions {
    return typeof value === 'object' && value !== null && ('directory' in value && 'text' in value);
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
 * Add a keyframe channel clip to a timeline at a start time.
 */
export interface TimelineAddOptions {
    /**
     * The channel to add as a clip.
     */
    channel: Channel2d;
    /**
     * The clip start time.
     */
    start?: number | null;
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineAddOptions}. */
export function isTimelineAddOptions(value: unknown): value is TimelineAddOptions {
    return typeof value === 'object' && value !== null && ('channel' in value && 'timeline' in value);
}

/**
 * Return every clip in a timeline tree in shared time coordinates.
 */
export interface TimelineAllClipsOptions {
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineAllClipsOptions}. */
export function isTimelineAllClipsOptions(value: unknown): value is TimelineAllClipsOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Return the number of direct child timelines.
 */
export interface TimelineChildCountOptions {
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineChildCountOptions}. */
export function isTimelineChildCountOptions(value: unknown): value is TimelineChildCountOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Return the total number of clips across a timeline tree.
 */
export interface TimelineClipCountOptions {
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineClipCountOptions}. */
export function isTimelineClipCountOptions(value: unknown): value is TimelineClipCountOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Wire request for `TimelineContext.addScene` with its payload fields.
 */
export interface TimelineContextAddSceneOptions {
    /**
     * The scene to add.
     */
    scene: Scene;
    /**
     * The timeline to update.
     */
    timeline: TimelineContext;
}

/** Type guard for {@link TimelineContextAddSceneOptions}. */
export function isTimelineContextAddSceneOptions(value: unknown): value is TimelineContextAddSceneOptions {
    return typeof value === 'object' && value !== null && ('scene' in value && 'timeline' in value);
}

/**
 * Wire request for `TimelineContext.assignDifficulty` with its payload fields.
 */
export interface TimelineContextAssignDifficultyOptions {
    /**
     * The `.osu` beatmap to assign as a difficulty.
     */
    beatmap: Beatmap;
    /**
     * The target mapset name (defaults to the active mapset).
     */
    mapset?: string | null;
    /**
     * Whether to select the newly assigned difficulty (default `true`).
     */
    select?: boolean | null;
    /**
     * The timeline to update.
     */
    timeline: TimelineContext;
}

/** Type guard for {@link TimelineContextAssignDifficultyOptions}. */
export function isTimelineContextAssignDifficultyOptions(value: unknown): value is TimelineContextAssignDifficultyOptions {
    return typeof value === 'object' && value !== null && ('beatmap' in value && 'timeline' in value);
}

/**
 * Wire request for `TimelineContext.assignMapset` with its payload fields.
 */
export interface TimelineContextAssignMapsetOptions {
    /**
     * The mapset to assign (replaces a same-named mapset).
     */
    mapset: Mapset;
    /**
     * Whether to select the newly assigned mapset (default `true`).
     */
    select?: boolean | null;
    /**
     * The timeline to update.
     */
    timeline: TimelineContext;
}

/** Type guard for {@link TimelineContextAssignMapsetOptions}. */
export function isTimelineContextAssignMapsetOptions(value: unknown): value is TimelineContextAssignMapsetOptions {
    return typeof value === 'object' && value !== null && ('mapset' in value && 'timeline' in value);
}

/**
 * Wire request for `TimelineContext.create` with its payload fields.
 */
export interface TimelineContextCreateOptions {
    /**
     * The timeline's end time in milliseconds.
     */
    endTime?: number | null;
    /**
     * The timeline's selection index.
     */
    index?: number | null;
    /**
     * An optional label for the timeline.
     */
    name?: string | null;
    /**
     * The timeline's start time in milliseconds.
     */
    startTime?: number | null;
}

/** Type guard for {@link TimelineContextCreateOptions}. */
export function isTimelineContextCreateOptions(value: unknown): value is TimelineContextCreateOptions {
    return typeof value === 'object' && value !== null && ('endTime' in value || 'index' in value || 'name' in value || 'startTime' in value);
}

/**
 * A timeline inspection request.
 */
export interface TimelineContextOptions {
    /**
     * The timeline to inspect.
     */
    timeline: TimelineContext;
}

/** Type guard for {@link TimelineContextOptions}. */
export function isTimelineContextOptions(value: unknown): value is TimelineContextOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Wire request for `TimelineContext.selectDifficulty` with its payload fields.
 */
export interface TimelineContextSelectDifficultyOptions {
    /**
     * The difficulty name (`.osu` `version`) to activate.
     */
    difficulty: string;
    /**
     * The mapset name (defaults to the active mapset).
     */
    mapset?: string | null;
    /**
     * The timeline to update.
     */
    timeline: TimelineContext;
}

/** Type guard for {@link TimelineContextSelectDifficultyOptions}. */
export function isTimelineContextSelectDifficultyOptions(value: unknown): value is TimelineContextSelectDifficultyOptions {
    return typeof value === 'object' && value !== null && ('difficulty' in value && 'timeline' in value);
}

/**
 * Wire request for `TimelineContext.selectMapset` with its payload fields.
 */
export interface TimelineContextSelectMapsetOptions {
    /**
     * The mapset name to activate.
     */
    name: string;
    /**
     * The timeline to update.
     */
    timeline: TimelineContext;
}

/** Type guard for {@link TimelineContextSelectMapsetOptions}. */
export function isTimelineContextSelectMapsetOptions(value: unknown): value is TimelineContextSelectMapsetOptions {
    return typeof value === 'object' && value !== null && ('name' in value && 'timeline' in value);
}

/**
 * A timeline context info query at a time.
 */
export interface TimelineContextTimeOptions {
    /**
     * The time in milliseconds used for the BPM sample (default `0`).
     */
    time?: number | null;
    /**
     * The timeline to inspect.
     */
    timeline: TimelineContext;
}

/** Type guard for {@link TimelineContextTimeOptions}. */
export function isTimelineContextTimeOptions(value: unknown): value is TimelineContextTimeOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Return a timeline tree's latest clip end time.
 */
export interface TimelineDurationOptions {
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineDurationOptions}. */
export function isTimelineDurationOptions(value: unknown): value is TimelineDurationOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Flatten a timeline tree and resolve every clip to absolute time.
 */
export interface TimelineFlushOptions {
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineFlushOptions}. */
export function isTimelineFlushOptions(value: unknown): value is TimelineFlushOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Add a child timeline group and return the updated timeline.
 */
export interface TimelineGroupOptions {
    /**
     * The child timeline to group.
     */
    child?: TimelineTree | null;
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineGroupOptions}. */
export function isTimelineGroupOptions(value: unknown): value is TimelineGroupOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Overlay another timeline's clips and children onto a timeline.
 */
export interface TimelineMergeOptions {
    /**
     * The other timeline.
     */
    other: TimelineTree;
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineMergeOptions}. */
export function isTimelineMergeOptions(value: unknown): value is TimelineMergeOptions {
    return typeof value === 'object' && value !== null && ('other' in value && 'timeline' in value);
}

/**
 * Tile a timeline several times, optionally ping-ponging alternate copies.
 */
export interface TimelineRepeatOptions {
    /**
     * The repeat count.
     */
    count?: number | null;
    /**
     * Whether alternating copies ping-pong.
     */
    pingPong?: boolean | null;
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineRepeatOptions}. */
export function isTimelineRepeatOptions(value: unknown): value is TimelineRepeatOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Reverse a timeline in time about a start and end time.
 */
export interface TimelineReverseOptions {
    /**
     * The range end.
     */
    end?: number | null;
    /**
     * The range start.
     */
    start?: number | null;
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineReverseOptions}. */
export function isTimelineReverseOptions(value: unknown): value is TimelineReverseOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Scale a timeline in time about an anchor by a factor.
 */
export interface TimelineScaleOptions {
    /**
     * The scaling anchor time.
     */
    anchor?: number | null;
    /**
     * The scaling factor.
     */
    factor: number;
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineScaleOptions}. */
export function isTimelineScaleOptions(value: unknown): value is TimelineScaleOptions {
    return typeof value === 'object' && value !== null && ('factor' in value && 'timeline' in value);
}

/**
 * Shift a timeline and its children by a delta in milliseconds.
 */
export interface TimelineShiftOptions {
    /**
     * The shift delta.
     */
    delta: number;
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineShiftOptions}. */
export function isTimelineShiftOptions(value: unknown): value is TimelineShiftOptions {
    return typeof value === 'object' && value !== null && ('delta' in value && 'timeline' in value);
}

/**
 * Extract a sub-timeline over a time range and rebase it to zero.
 */
export interface TimelineSliceOptions {
    /**
     * The slice end.
     */
    end?: number | null;
    /**
     * The slice start.
     */
    start: number;
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineSliceOptions}. */
export function isTimelineSliceOptions(value: unknown): value is TimelineSliceOptions {
    return typeof value === 'object' && value !== null && ('start' in value && 'timeline' in value);
}

/**
 * Offset each clip in a timeline by an index times a step.
 */
export interface TimelineStaggerOptions {
    /**
     * The stagger step.
     */
    step: number;
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineStaggerOptions}. */
export function isTimelineStaggerOptions(value: unknown): value is TimelineStaggerOptions {
    return typeof value === 'object' && value !== null && ('step' in value && 'timeline' in value);
}

/**
 * Return a timeline's occupied start and end time, or null when empty.
 */
export interface TimelineTimeRangeOptions {
    /**
     * The timeline tree.
     */
    timeline: TimelineTree;
}

/** Type guard for {@link TimelineTimeRangeOptions}. */
export function isTimelineTimeRangeOptions(value: unknown): value is TimelineTimeRangeOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * A stateless `Beatmap.timingTicks` request.
 */
export interface TimingTickOptions {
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
    return typeof value === 'object' && value !== null && ('endTime' in value && 'snapDivisor' in value && 'startTime' in value);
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
 * Set a 2D triangle's static configuration and geometry.
 */
export interface Triangle2dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin.
     */
    origin?: OsbOrigin | null;
    /**
     * The triangle point channels.
     */
    points?: Channel2d[];
    /**
     * The sprite texture path.
     */
    texturePath?: string | null;
}

/** Type guard for {@link Triangle2dConfigureOptions}. */
export function isTriangle2dConfigureOptions(value: unknown): value is Triangle2dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'bitmapSize' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'origin' in value || 'points' in value || 'texturePath' in value);
}

/**
 * Create a 2D triangle node with optional texture, origin and bitmap size.
 */
export interface Triangle2dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * An optional triangle node name for generator lookups.
     */
    name?: string | null;
    /**
     * The triangle anchor origin.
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
 * Set a 3D triangle's static configuration and geometry.
 */
export interface Triangle3dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    activeSpans?: ActiveSpan[] | null;
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * The command split threshold for `.osb` export.
     */
    commandSplitThreshold?: number | null;
    /**
     * Whether depth-of-field processing is disabled.
     */
    dofDisabled?: boolean | null;
    /**
     * The active depth-of-field level.
     */
    dofLevel?: number | null;
    /**
     * Depth-of-field fallback textures.
     */
    dofSprites?: DOFSpriteInfo[] | null;
    /**
     * Whether the object is excluded from output.
     */
    exclude?: boolean | null;
    /**
     * The osu! layer assignment.
     */
    layer?: OsbLayer | null;
    /**
     * Whether level-of-detail processing is disabled.
     */
    lodDisabled?: boolean | null;
    /**
     * The active level-of-detail level.
     */
    lodLevel?: number | null;
    /**
     * Level-of-detail fallback textures.
     */
    lodSprites?: LODSpriteInfo[] | null;
    /**
     * A label for debugging.
     */
    name?: string | null;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    origin?: number | null;
    /**
     * The local pivot.
     */
    pivot?: Vector3 | null;
    /**
     * The triangle point channels.
     */
    points?: Keyframe3[][];
    /**
     * The child ordering strategy.
     */
    sorter?: SorterType | null;
    /**
     * The sort key used by index sorters.
     */
    sortIndex?: number | null;
    /**
     * The texture path.
     */
    texturePath?: string | null;
    /**
     * The painter's-algorithm depth.
     */
    zDepth?: number | null;
}

/** Type guard for {@link Triangle3dConfigureOptions}. */
export function isTriangle3dConfigureOptions(value: unknown): value is Triangle3dConfigureOptions {
    return typeof value === 'object' && value !== null && ('activeSpans' in value || 'bitmapSize' in value || 'commandSplitThreshold' in value || 'dofDisabled' in value || 'dofLevel' in value || 'dofSprites' in value || 'exclude' in value || 'layer' in value || 'lodDisabled' in value || 'lodLevel' in value || 'lodSprites' in value || 'name' in value || 'origin' in value || 'pivot' in value || 'points' in value || 'sorter' in value || 'sortIndex' in value || 'texturePath' in value || 'zDepth' in value);
}

/**
 * Create a 3D triangle node with optional texture, origin and bitmap size.
 */
export interface Triangle3dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    bitmapSize?: number[] | null;
    /**
     * An optional triangle node name for generator lookups.
     */
    name?: string | null;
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

/**
 * Add two 2D vectors.
 */
export interface Vector2AddOptions {
    /**
     * The first 2D vector.
     */
    a: Vector2;
    /**
     * The second 2D vector.
     */
    b: Vector2;
}

/** Type guard for {@link Vector2AddOptions}. */
export function isVector2AddOptions(value: unknown): value is Vector2AddOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Return the distance between two 2D vectors.
 */
export interface Vector2DistanceOptions {
    /**
     * The first 2D vector.
     */
    a: Vector2;
    /**
     * The second 2D vector.
     */
    b: Vector2;
}

/** Type guard for {@link Vector2DistanceOptions}. */
export function isVector2DistanceOptions(value: unknown): value is Vector2DistanceOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Compute the dot product of two 2D vectors.
 */
export interface Vector2DotOptions {
    /**
     * The first 2D vector.
     */
    a: Vector2;
    /**
     * The second 2D vector.
     */
    b: Vector2;
}

/** Type guard for {@link Vector2DotOptions}. */
export function isVector2DotOptions(value: unknown): value is Vector2DotOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Return the length of a 2D vector.
 */
export interface Vector2LengthOptions {
    /**
     * The input vector.
     */
    value: Vector2;
}

/** Type guard for {@link Vector2LengthOptions}. */
export function isVector2LengthOptions(value: unknown): value is Vector2LengthOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Return the squared length of a 2D vector.
 */
export interface Vector2LengthSquaredOptions {
    /**
     * The input vector.
     */
    value: Vector2;
}

/** Type guard for {@link Vector2LengthSquaredOptions}. */
export function isVector2LengthSquaredOptions(value: unknown): value is Vector2LengthSquaredOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Linearly interpolate between two 2D vectors.
 */
export interface Vector2LerpOptions {
    /**
     * The vector at `t = 0`.
     */
    a: Vector2;
    /**
     * The vector at `t = 1`.
     */
    b: Vector2;
    /**
     * The interpolation factor.
     */
    t: number;
}

/** Type guard for {@link Vector2LerpOptions}. */
export function isVector2LerpOptions(value: unknown): value is Vector2LerpOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value && 't' in value);
}

/**
 * Return the component-wise maximum of two 2D vectors.
 */
export interface Vector2MaxOptions {
    /**
     * The first 2D vector.
     */
    a: Vector2;
    /**
     * The second 2D vector.
     */
    b: Vector2;
}

/** Type guard for {@link Vector2MaxOptions}. */
export function isVector2MaxOptions(value: unknown): value is Vector2MaxOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Return the component-wise minimum of two 2D vectors.
 */
export interface Vector2MinOptions {
    /**
     * The first 2D vector.
     */
    a: Vector2;
    /**
     * The second 2D vector.
     */
    b: Vector2;
}

/** Type guard for {@link Vector2MinOptions}. */
export function isVector2MinOptions(value: unknown): value is Vector2MinOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Multiply two 2D vectors component-wise.
 */
export interface Vector2MultiplyOptions {
    /**
     * The first 2D vector.
     */
    a: Vector2;
    /**
     * The second 2D vector.
     */
    b: Vector2;
}

/** Type guard for {@link Vector2MultiplyOptions}. */
export function isVector2MultiplyOptions(value: unknown): value is Vector2MultiplyOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Negate a 2D vector.
 */
export interface Vector2NegateOptions {
    /**
     * The vector to negate.
     */
    value: Vector2;
}

/** Type guard for {@link Vector2NegateOptions}. */
export function isVector2NegateOptions(value: unknown): value is Vector2NegateOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Normalize a 2D vector to unit length.
 */
export interface Vector2NormalizeOptions {
    /**
     * The vector to normalize.
     */
    value: Vector2;
}

/** Type guard for {@link Vector2NormalizeOptions}. */
export function isVector2NormalizeOptions(value: unknown): value is Vector2NormalizeOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Return a 2D vector rotated 90 degrees counter-clockwise.
 */
export interface Vector2PerpendicularOptions {
    /**
     * The input vector.
     */
    value: Vector2;
}

/** Type guard for {@link Vector2PerpendicularOptions}. */
export function isVector2PerpendicularOptions(value: unknown): value is Vector2PerpendicularOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Reflect a 2D vector about a normal.
 */
export interface Vector2ReflectOptions {
    /**
     * The reflection normal.
     */
    normal: Vector2;
    /**
     * The vector to reflect.
     */
    vector: Vector2;
}

/** Type guard for {@link Vector2ReflectOptions}. */
export function isVector2ReflectOptions(value: unknown): value is Vector2ReflectOptions {
    return typeof value === 'object' && value !== null && ('normal' in value && 'vector' in value);
}

/**
 * Scale a 2D vector by a scalar.
 */
export interface Vector2ScaleOptions {
    /**
     * The scale factor.
     */
    factor: number;
    /**
     * The vector to scale.
     */
    value: Vector2;
}

/** Type guard for {@link Vector2ScaleOptions}. */
export function isVector2ScaleOptions(value: unknown): value is Vector2ScaleOptions {
    return typeof value === 'object' && value !== null && ('factor' in value && 'value' in value);
}

/**
 * Subtract two 2D vectors.
 */
export interface Vector2SubtractOptions {
    /**
     * The first 2D vector.
     */
    a: Vector2;
    /**
     * The second 2D vector.
     */
    b: Vector2;
}

/** Type guard for {@link Vector2SubtractOptions}. */
export function isVector2SubtractOptions(value: unknown): value is Vector2SubtractOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Add two 3D vectors.
 */
export interface Vector3AddOptions {
    /**
     * The first 3D vector.
     */
    a: Vector3;
    /**
     * The second 3D vector.
     */
    b: Vector3;
}

/** Type guard for {@link Vector3AddOptions}. */
export function isVector3AddOptions(value: unknown): value is Vector3AddOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Compute the cross product of two 3D vectors.
 */
export interface Vector3CrossOptions {
    /**
     * The first 3D vector.
     */
    a: Vector3;
    /**
     * The second 3D vector.
     */
    b: Vector3;
}

/** Type guard for {@link Vector3CrossOptions}. */
export function isVector3CrossOptions(value: unknown): value is Vector3CrossOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Compute the dot product of two 3D vectors.
 */
export interface Vector3DotOptions {
    /**
     * The first 3D vector.
     */
    a: Vector3;
    /**
     * The second 3D vector.
     */
    b: Vector3;
}

/** Type guard for {@link Vector3DotOptions}. */
export function isVector3DotOptions(value: unknown): value is Vector3DotOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Return the length of a 3D vector.
 */
export interface Vector3LengthOptions {
    /**
     * The input vector.
     */
    value: Vector3;
}

/** Type guard for {@link Vector3LengthOptions}. */
export function isVector3LengthOptions(value: unknown): value is Vector3LengthOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Linearly interpolate between two 3D vectors.
 */
export interface Vector3LerpOptions {
    /**
     * The vector at `t = 0`.
     */
    a: Vector3;
    /**
     * The vector at `t = 1`.
     */
    b: Vector3;
    /**
     * The interpolation factor.
     */
    t: number;
}

/** Type guard for {@link Vector3LerpOptions}. */
export function isVector3LerpOptions(value: unknown): value is Vector3LerpOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value && 't' in value);
}

/**
 * Multiply two 3D vectors component-wise.
 */
export interface Vector3MultiplyOptions {
    /**
     * The first 3D vector.
     */
    a: Vector3;
    /**
     * The second 3D vector.
     */
    b: Vector3;
}

/** Type guard for {@link Vector3MultiplyOptions}. */
export function isVector3MultiplyOptions(value: unknown): value is Vector3MultiplyOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Negate a 3D vector.
 */
export interface Vector3NegateOptions {
    /**
     * The vector to negate.
     */
    value: Vector3;
}

/** Type guard for {@link Vector3NegateOptions}. */
export function isVector3NegateOptions(value: unknown): value is Vector3NegateOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Normalize a 3D vector to unit length.
 */
export interface Vector3NormalizeOptions {
    /**
     * The vector to normalize.
     */
    value: Vector3;
}

/** Type guard for {@link Vector3NormalizeOptions}. */
export function isVector3NormalizeOptions(value: unknown): value is Vector3NormalizeOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Scale a 3D vector by a scalar.
 */
export interface Vector3ScaleOptions {
    /**
     * The scale factor.
     */
    factor: number;
    /**
     * The vector to scale.
     */
    value: Vector3;
}

/** Type guard for {@link Vector3ScaleOptions}. */
export function isVector3ScaleOptions(value: unknown): value is Vector3ScaleOptions {
    return typeof value === 'object' && value !== null && ('factor' in value && 'value' in value);
}

/**
 * Subtract two 3D vectors.
 */
export interface Vector3SubtractOptions {
    /**
     * The first 3D vector.
     */
    a: Vector3;
    /**
     * The second 3D vector.
     */
    b: Vector3;
}

/** Type guard for {@link Vector3SubtractOptions}. */
export function isVector3SubtractOptions(value: unknown): value is Vector3SubtractOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Return the XY components of a 3D vector.
 */
export interface Vector3XyOptions {
    /**
     * The input vector.
     */
    value: Vector3;
}

/** Type guard for {@link Vector3XyOptions}. */
export function isVector3XyOptions(value: unknown): value is Vector3XyOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Add two 4D vectors.
 */
export interface Vector4AddOptions {
    /**
     * The first 4D vector.
     */
    a: Vector4;
    /**
     * The second 4D vector.
     */
    b: Vector4;
}

/** Type guard for {@link Vector4AddOptions}. */
export function isVector4AddOptions(value: unknown): value is Vector4AddOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Compute the dot product of two 4D vectors.
 */
export interface Vector4DotOptions {
    /**
     * The first 4D vector.
     */
    a: Vector4;
    /**
     * The second 4D vector.
     */
    b: Vector4;
}

/** Type guard for {@link Vector4DotOptions}. */
export function isVector4DotOptions(value: unknown): value is Vector4DotOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Return the length of a 4D vector.
 */
export interface Vector4LengthOptions {
    /**
     * The input vector.
     */
    value: Vector4;
}

/** Type guard for {@link Vector4LengthOptions}. */
export function isVector4LengthOptions(value: unknown): value is Vector4LengthOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Normalize a 4D vector to unit length.
 */
export interface Vector4NormalizeOptions {
    /**
     * The vector to normalize.
     */
    value: Vector4;
}

/** Type guard for {@link Vector4NormalizeOptions}. */
export function isVector4NormalizeOptions(value: unknown): value is Vector4NormalizeOptions {
    return typeof value === 'object' && value !== null && ('value' in value);
}

/**
 * Scale a 4D vector by a scalar.
 */
export interface Vector4ScaleOptions {
    /**
     * The scale factor.
     */
    factor: number;
    /**
     * The vector to scale.
     */
    value: Vector4;
}

/** Type guard for {@link Vector4ScaleOptions}. */
export function isVector4ScaleOptions(value: unknown): value is Vector4ScaleOptions {
    return typeof value === 'object' && value !== null && ('factor' in value && 'value' in value);
}

/**
 * Subtract two 4D vectors.
 */
export interface Vector4SubtractOptions {
    /**
     * The first 4D vector.
     */
    a: Vector4;
    /**
     * The second 4D vector.
     */
    b: Vector4;
}

/** Type guard for {@link Vector4SubtractOptions}. */
export function isVector4SubtractOptions(value: unknown): value is Vector4SubtractOptions {
    return typeof value === 'object' && value !== null && ('a' in value && 'b' in value);
}

/**
 * Wire request for `World.addCamera` with its payload fields.
 */
export interface WorldAddCameraOptions {
    /**
     * The camera to add.
     */
    camera: SceneCameraValue;
}

/** Type guard for {@link WorldAddCameraOptions}. */
export function isWorldAddCameraOptions(value: unknown): value is WorldAddCameraOptions {
    return typeof value === 'object' && value !== null && ('camera' in value);
}

/**
 * Wire request for `World.addScene` with its payload fields.
 */
export interface WorldAddSceneOptions {
    /**
     * The scene to add.
     */
    scene: Scene;
}

/** Type guard for {@link WorldAddSceneOptions}. */
export function isWorldAddSceneOptions(value: unknown): value is WorldAddSceneOptions {
    return typeof value === 'object' && value !== null && ('scene' in value);
}

/**
 * Wire request for `World.addTimeline` with its payload fields.
 */
export interface WorldAddTimelineOptions {
    /**
     * The timeline to add.
     */
    timeline: TimelineContext;
}

/** Type guard for {@link WorldAddTimelineOptions}. */
export function isWorldAddTimelineOptions(value: unknown): value is WorldAddTimelineOptions {
    return typeof value === 'object' && value !== null && ('timeline' in value);
}

/**
 * Wire request for `World.create` / `Generator.createWorld` with its payload fields.
 */
export interface WorldCreateOptions {
    /**
     * Top-level nodes hosted by the world; they inherit the world node transform.
     */
    children?: Node3d[];
    /**
     * World-root tint keyframes applied to elements in the world.
     */
    color?: Keyframe4[];
    /**
     * An optional label for the world.
     */
    name?: string | null;
    /**
     * World-root opacity keyframes applied to elements in the world.
     */
    opacity?: Keyframe1[];
    /**
     * World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     */
    orientation?: Keyframe4[];
    /**
     * World-root pivot keyframes applied to elements in the world.
     */
    pivot?: Keyframe3[];
    /**
     * World-root position keyframes applied to elements in the world.
     */
    position?: Keyframe3[];
    /**
     * World-root Euler rotation keyframes in radians applied to elements in the world.
     */
    rotation?: Keyframe3[];
    /**
     * World-root X-axis rotation keyframes applied to elements in the world.
     */
    rotationX?: Keyframe1[];
    /**
     * World-root Y-axis rotation keyframes applied to elements in the world.
     */
    rotationY?: Keyframe1[];
    /**
     * World-root Z-axis rotation keyframes applied to elements in the world.
     */
    rotationZ?: Keyframe1[];
    /**
     * World-root scale keyframes applied to elements in the world.
     */
    scale?: Keyframe3[];
    /**
     * The world space configuration.
     */
    space?: WorldSpace | null;
    /**
     * The world node's per-field transform timeline applied to elements in the world.
     */
    timeline?: TransformTimeline3d | null;
    /**
     * World-root depth-offset keyframes applied to elements in the world.
     */
    zDepth?: Keyframe1[];
}

/** Type guard for {@link WorldCreateOptions}. */
export function isWorldCreateOptions(value: unknown): value is WorldCreateOptions {
    return typeof value === 'object' && value !== null && ('children' in value || 'color' in value || 'name' in value || 'opacity' in value || 'orientation' in value || 'pivot' in value || 'position' in value || 'rotation' in value || 'rotationX' in value || 'rotationY' in value || 'rotationZ' in value || 'scale' in value || 'space' in value || 'timeline' in value || 'zDepth' in value);
}

/**
 * Wire request for `World.generate` with its payload fields.
 */
export interface WorldGenerateOptions {
    /**
     * The bake options.
     */
    options?: BakeOptions;
}

/** Type guard for {@link WorldGenerateOptions}. */
export function isWorldGenerateOptions(value: unknown): value is WorldGenerateOptions {
    return typeof value === 'object' && value !== null && ('options' in value);
}

/**
 * A world active-selection query at a time.
 */
export interface WorldTimeOptions {
    /**
     * The query time in milliseconds (any time when omitted).
     */
    time?: number | null;
}

/** Type guard for {@link WorldTimeOptions}. */
export function isWorldTimeOptions(value: unknown): value is WorldTimeOptions {
    return typeof value === 'object' && value !== null && ('time' in value);
}

/**
 * Global options for a Generator runtime.
 */
export interface GeneratorOptions extends GeneratorContextOptions {
    /** The client configuration used to execute generated API requests. */
    configuration?: Configuration | null;
}

/** Type guard for {@link GeneratorOptions}. */
export function isGeneratorOptions(value: unknown): value is GeneratorOptions {
    return typeof value === 'object' && value !== null && ('baseName' in value || 'filesystem' in value || 'height' in value || 'mapsetPath' in value || 'multithreaded' in value || 'name' in value || 'projectPath' in value || 'randomSeed' in value || 'storyboardFolder' in value || 'width' in value || 'configuration' in value);
}

/**
 * Global options for a scoped storyboard runtime.
 */
export interface StoryboardOptions extends GeneratorContextOptions {
    /**
     * Whether to dispose the runtime after the callback completes (default
     * `true`). Set to `false` to keep the runtime alive for the caller to manage.
     */
    dispose?: boolean;
}

/** Type guard for {@link StoryboardOptions}. */
export function isStoryboardOptions(value: unknown): value is StoryboardOptions {
    return typeof value === 'object' && value !== null && ('baseName' in value || 'filesystem' in value || 'height' in value || 'mapsetPath' in value || 'multithreaded' in value || 'name' in value || 'projectPath' in value || 'randomSeed' in value || 'storyboardFolder' in value || 'width' in value || 'dispose' in value);
}

/** A cubic-bezier easing input: the `CubicBezierEasing` model or `[x1, y1, x2, y2]`. */
export type CubicBezierEasingInput = CubicBezierEasing | readonly [number, number, number, number];

/** An easing accepted by command helpers: a named easing, an `Easing` wrapper, a cubic-bezier model, or its control points. */
export type CommandEasing = OsbEasing | Easing | CubicBezierEasingInput;

/** Whether `value` is an inline cubic-bezier easing input. */
export function isCubicBezierEasingInput(value: unknown): value is CubicBezierEasingInput {
    return Array.isArray(value) || (typeof value === 'object' && value !== null && 'x1' in value);
}

/** Whether `value` is an accepted command easing input. */
export function isCommandEasing(value: unknown): value is CommandEasing {
    return typeof value === 'string' || isCubicBezierEasingInput(value) ||
        (typeof value === 'object' && value !== null && 'value' in value);
}

function toCubicBezier(value: CubicBezierEasingInput): CubicBezierEasing {
    if (Array.isArray(value)) {
        return { x1: value[0], y1: value[1], x2: value[2], y2: value[3], intensity: 1 };
    }
    return value as CubicBezierEasing;
}

/** Normalizes a command easing into the unified wire easing value. */
export function normalizeCommandEasing(
    easing: CommandEasing | null | undefined
): OsbEasing | Easing | CubicBezierEasing {
    if (easing === null || easing === undefined) return 'None' as OsbEasing;
    if (typeof easing === 'string') return easing as OsbEasing;
    if (isCubicBezierEasingInput(easing)) return toCubicBezier(easing);
    const wrapper = easing as Easing;
    return { value: wrapper.value, intensity: wrapper.intensity ?? 1 };
}
