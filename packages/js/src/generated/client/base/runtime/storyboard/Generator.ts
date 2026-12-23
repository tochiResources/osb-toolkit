import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import type { GeneratorAPI } from '../../../../api/storyboard/GeneratorAPI';
import type { ActiveItemResult } from '../../../../models/api/timeline/ActiveItemResult';
import type { Beatmap as BeatmapModel } from '../../../../models/beatmap/Beatmap';
import type { BeatmapsResult } from '../../../../models/api/beatmap/BeatmapsResult';
import type { BitmapInfo } from '../../../../models/image/BitmapInfo';
import type { ColorSampling } from '../../../../models/storyboard/ColorSampling';
import type { CommandLoop } from '../../../../models/storyboard/CommandLoop';
import type { CommandOffset } from '../../../../models/storyboard/CommandOffset';
import type { CommandSampling } from '../../../../models/storyboard/CommandSampling';
import type { ControlPoint as ControlPointModel } from '../../../../models/beatmap/ControlPoint';
import type { ControlPointsResult } from '../../../../models/api/beatmap/ControlPointsResult';
import type { EasingIntensity } from '../../../../models/storyboard/EasingIntensity';
import type { FadeSampling } from '../../../../models/storyboard/FadeSampling';
import type { FftResult } from '../../../../models/api/audio/FftResult';
import type { GenerateFilter } from '../../../../models/storyboard/GenerateFilter';
import type { GenerateOptions } from '../../../../models/storyboard/GenerateOptions';
import type { GeneratorContextInfo } from '../../../../models/storyboard/GeneratorContextInfo';
import type { HitObjectsResult } from '../../../../models/api/beatmap/HitObjectsResult';
import type { IntResult } from '../../../../models/api/core/IntResult';
import type { LoadBeatmapResult } from '../../../../models/api/beatmap/LoadBeatmapResult';
import type { Mapset } from '../../../../models/timeline/Mapset';
import type { MoveSampling } from '../../../../models/storyboard/MoveSampling';
import type { MoveXSampling } from '../../../../models/storyboard/MoveXSampling';
import type { MoveYSampling } from '../../../../models/storyboard/MoveYSampling';
import type { Node3d as Node3dModel } from '../../../../models/storyboard/Node3d';
import type { OptionalWorldResult } from '../../../../models/api/scene/OptionalWorldResult';
import type { OsbEasing } from '../../../../models/easing/OsbEasing';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { RotateSampling } from '../../../../models/storyboard/RotateSampling';
import type { SamplingAlgorithm } from '../../../../models/storyboard/SamplingAlgorithm';
import type { ScaleSampling } from '../../../../models/storyboard/ScaleSampling';
import type { ScaleVecSampling } from '../../../../models/storyboard/ScaleVecSampling';
import type { Scene } from '../../../../models/scene/Scene';
import type { SceneListResult } from '../../../../models/api/scene/SceneListResult';
import type { SeedResult } from '../../../../models/api/core/SeedResult';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { TimelineContext } from '../../../../models/timeline/TimelineContext';
import type { TimelineContextInfo } from '../../../../models/timeline/TimelineContextInfo';
import type { TimingPointsResult } from '../../../../models/api/beatmap/TimingPointsResult';
import type { TimingTicksResult } from '../../../../models/api/beatmap/TimingTicksResult';
import type { Audio } from '../../../runtime/Audio';
import type { Beatmap } from '../../../runtime/beatmap/Beatmap';
import type { Camera2d } from '../../../runtime/scene/Camera2d';
import type { Camera3d } from '../../../runtime/scene/Camera3d';
import type { ControlPoint } from '../../../runtime/beatmap/ControlPoint';
import type { Group } from '../../../runtime/storyboard/Group';
import type { Layer } from '../../../runtime/storyboard/Layer';
import type { Layer2d } from '../../../runtime/storyboard/Layer2d';
import type { Layer3d } from '../../../runtime/storyboard/Layer3d';
import type { Node2d } from '../../../runtime/storyboard/Node2d';
import type { Node3d } from '../../../runtime/storyboard/Node3d';
import type { Object2d } from '../../../runtime/storyboard/Object2d';
import type { Object3d } from '../../../runtime/storyboard/Object3d';
import type { Scene2d } from '../../../runtime/scene/Scene2d';
import type { Scene3d } from '../../../runtime/scene/Scene3d';
import type { Sprite } from '../../../runtime/storyboard/Sprite';
import type { World } from '../../../runtime/scene/World';
import type { World2d } from '../../../runtime/scene/World2d';
import type { World3d } from '../../../runtime/scene/World3d';
import type { BeatmapCreateOptions, BeatmapNameOptions, CommandLoopCreateOptions, CommandOffsetCreateOptions, ControlPointCreateOptions, EasingIntensityCreateOptions, FftFrequencyOptions, GenerateFilterCreateOptions, GenerateOptionsCreateOptions, GeneratorAssignDifficultyOptions, GeneratorAssignMapsetOptions, GeneratorCamera2dCreateOptions, GeneratorCamera3dCreateOptions, GeneratorContextOptions, GeneratorGenerateOptions, GeneratorSelectDifficultyOptions, GeneratorSelectMapsetOptions, GeneratorTimelineCreateOptions, GeneratorTimelineInfoOptions, GeneratorTimelineSelectOptions, GetFftOptions, LayerHandleOptions, Node2dCreateOptions, Node3dCreateOptions, PathOptions, RandomIntOptions, RandomOptions, RandomSeedOptions, SamplingColorOptions, SamplingFadeOptions, SamplingMoveOptions, SamplingMoveXOptions, SamplingMoveYOptions, SamplingOptions, SamplingRotateOptions, SamplingScaleOptions, SamplingScaleVecOptions, SceneCreateOptions, SceneGenerateOptions, TextRequestOptions, TimeOptions, TimingTickSpanOptions, WorldCreateOptions } from '../../../options';
import { isBeatmapCreateOptions, isBeatmapNameOptions, isCommandLoopCreateOptions, isCommandOffsetCreateOptions, isControlPointCreateOptions, isEasingIntensityCreateOptions, isFftFrequencyOptions, isGenerateFilterCreateOptions, isGenerateOptionsCreateOptions, isGeneratorAssignDifficultyOptions, isGeneratorAssignMapsetOptions, isGeneratorCamera2dCreateOptions, isGeneratorCamera3dCreateOptions, isGeneratorContextOptions, isGeneratorGenerateOptions, isGeneratorSelectDifficultyOptions, isGeneratorSelectMapsetOptions, isGeneratorTimelineCreateOptions, isGeneratorTimelineInfoOptions, isGeneratorTimelineSelectOptions, isGetFftOptions, isLayerHandleOptions, isNode2dCreateOptions, isNode3dCreateOptions, isPathOptions, isRandomIntOptions, isRandomOptions, isRandomSeedOptions, isSamplingColorOptions, isSamplingFadeOptions, isSamplingMoveOptions, isSamplingMoveXOptions, isSamplingMoveYOptions, isSamplingOptions, isSamplingRotateOptions, isSamplingScaleOptions, isSamplingScaleVecOptions, isSceneCreateOptions, isSceneGenerateOptions, isTextRequestOptions, isTimeOptions, isTimingTickSpanOptions, isWorldCreateOptions } from '../../../options';

/**
 * The abstract osbClient `Generator` base client.
 */
export abstract class Generator implements Disposable {
    /** Creates a new `Generator` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: GeneratorAPI
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates the public layer client for a layer handle. */
    protected abstract createLayerClient(handle: number): Layer;

    /** Creates the public group client for a layer handle. */
    protected abstract createGroupClient(handle: number): Group;

    /** Creates the public sprite client for a layer/sprite handle pair. */
    protected abstract createSpriteClient(layer: number, sprite: number): Sprite;

    /** Creates the public audio client sharing this generator runtime. */
    protected abstract createAudioClient(): Audio;

    /** Creates a public runtime value client from a factory result. */
    protected createValueClient(tag: string, _value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @returns The active timeline context information
     */
    activeContext(): TimelineContextInfo;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     *
     * @returns The active timeline context information
     */
    activeContext(time: number | null): TimelineContextInfo;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     * @param options The remaining options (`timeline`).
     *
     * @returns The active timeline context information
     */
    activeContext(time: number | null, options?: Omit<GeneratorTimelineInfoOptions, 'time'>): TimelineContextInfo;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline context information
     */
    activeContext(options: GeneratorTimelineInfoOptions): TimelineContextInfo;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline context information
     */
    activeContext(...args: unknown[]): TimelineContextInfo {
        const options: GeneratorTimelineInfoOptions =
            args.length === 1 && isGeneratorTimelineInfoOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GeneratorTimelineInfoOptions)
            : args.length === 1
            ? ({ time: args[0] } as GeneratorTimelineInfoOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), time: args[0] } as GeneratorTimelineInfoOptions)
            : (() => {
                  throw new TypeError(`activeContext: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.activeContext(options));
    }

    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @returns The active timeline selection
     */
    activeTimeline(): ActiveItemResult;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     *
     * @returns The active timeline selection
     */
    activeTimeline(time: number | null): ActiveItemResult;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     * @param options The remaining options (`timeline`).
     *
     * @returns The active timeline selection
     */
    activeTimeline(time: number | null, options?: Omit<GeneratorTimelineInfoOptions, 'time'>): ActiveItemResult;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline selection
     */
    activeTimeline(options: GeneratorTimelineInfoOptions): ActiveItemResult;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline selection
     */
    activeTimeline(...args: unknown[]): ActiveItemResult {
        const options: GeneratorTimelineInfoOptions =
            args.length === 1 && isGeneratorTimelineInfoOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GeneratorTimelineInfoOptions)
            : args.length === 1
            ? ({ time: args[0] } as GeneratorTimelineInfoOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), time: args[0] } as GeneratorTimelineInfoOptions)
            : (() => {
                  throw new TypeError(`activeTimeline: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.activeTimeline(options));
    }

    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * @param path The input file path.
     *
     * @returns The dependency was registered for host watching
     */
    addDependency(path: string): void;
    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The dependency was registered for host watching
     */
    addDependency(options: PathOptions): void;
    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The dependency was registered for host watching
     */
    addDependency(...args: unknown[]): void {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`addDependency: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.addDependency(options));
    }

    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * @returns The post-process was applied
     */
    applyGenerate(): void;
    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * @param options The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.
     *
     * @returns The post-process was applied
     */
    applyGenerate(options: GenerateOptions | null): void;
    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The post-process was applied
     */
    applyGenerate(options: GeneratorGenerateOptions): void;
    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The post-process was applied
     */
    applyGenerate(...args: unknown[]): void {
        const options: GeneratorGenerateOptions =
            args.length === 1 && isGeneratorGenerateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GeneratorGenerateOptions)
            : args.length === 1
            ? ({ options: args[0] } as GeneratorGenerateOptions)
            : (() => {
                  throw new TypeError(`applyGenerate: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.applyGenerate(options));
    }

    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     *
     * @returns The updated timeline context information
     */
    assignDifficulty(beatmap: BeatmapModel): TimelineContextInfo;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     * @param options The remaining options (`mapset`, `select`, `timeline`).
     *
     * @returns The updated timeline context information
     */
    assignDifficulty(beatmap: BeatmapModel, options?: Omit<GeneratorAssignDifficultyOptions, 'beatmap'>): TimelineContextInfo;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param options A generator runtime difficulty assignment request.
     *
     * @returns The updated timeline context information
     */
    assignDifficulty(options: GeneratorAssignDifficultyOptions): TimelineContextInfo;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param options A generator runtime difficulty assignment request.
     *
     * @returns The updated timeline context information
     */
    assignDifficulty(...args: unknown[]): TimelineContextInfo {
        const options: GeneratorAssignDifficultyOptions =
            args.length === 1 && isGeneratorAssignDifficultyOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ beatmap: args[0] } as GeneratorAssignDifficultyOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), beatmap: args[0] } as GeneratorAssignDifficultyOptions)
            : (() => {
                  throw new TypeError(`assignDifficulty: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.assignDifficulty(options));
    }

    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param mapset The mapset to assign.
     *
     * @returns The updated timeline context information
     */
    assignMapset(mapset: Mapset): TimelineContextInfo;
    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param mapset The mapset to assign.
     * @param options The remaining options (`select`, `timeline`).
     *
     * @returns The updated timeline context information
     */
    assignMapset(mapset: Mapset, options?: Omit<GeneratorAssignMapsetOptions, 'mapset'>): TimelineContextInfo;
    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param options A generator runtime mapset assignment request.
     *
     * @returns The updated timeline context information
     */
    assignMapset(options: GeneratorAssignMapsetOptions): TimelineContextInfo;
    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param options A generator runtime mapset assignment request.
     *
     * @returns The updated timeline context information
     */
    assignMapset(...args: unknown[]): TimelineContextInfo {
        const options: GeneratorAssignMapsetOptions =
            args.length === 1 && isGeneratorAssignMapsetOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ mapset: args[0] } as GeneratorAssignMapsetOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), mapset: args[0] } as GeneratorAssignMapsetOptions)
            : (() => {
                  throw new TypeError(`assignMapset: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.assignMapset(options));
    }

    /**
     * Return the duration of the runtime's loaded audio in milliseconds.
     *
     * @returns The loaded audio duration in milliseconds
     */
    audioDuration(): number {
        return this.api.audioDuration().audioDuration;
    }

    /**
     * Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active beatmap beat duration at the queried time
     */
    beatDurationAt(time: number): number;
    /**
     * Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
     *
     * @param options A time query.
     *
     * @returns The active beatmap beat duration at the queried time
     */
    beatDurationAt(options: TimeOptions): number;
    /**
     * Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
     *
     * @param options A time query.
     *
     * @returns The active beatmap beat duration at the queried time
     */
    beatDurationAt(...args: unknown[]): number {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`beatDurationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.beatDurationAt(options)).value;
    }

    /**
     * Return the currently selected beatmap, or null when none is loaded.
     *
     * @returns The loaded beatmap, or null
     */
    beatmap(): BeatmapModel {
        return this.api.beatmap();
    }

    /**
     * Return the number of beatmaps loaded into the generator context.
     *
     * @returns The number of loaded beatmaps
     */
    beatmapCount(): number {
        return this.api.beatmapCount().value;
    }

    /**
     * Return every beatmap loaded into the generator context.
     *
     * @returns The loaded beatmaps
     */
    beatmaps(): BeatmapsResult {
        return this.api.beatmaps();
    }

    /**
     * Snapshot the current storyboard so later changes can be rolled back.
     *
     * @returns The storyboard snapshot was recorded for rollback
     */
    beginTransaction(): void {
        this.api.beginTransaction();
    }

    /**
     * Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active beatmap BPM at the queried time
     */
    bpmAt(time: number): number;
    /**
     * Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
     *
     * @param options A time query.
     *
     * @returns The active beatmap BPM at the queried time
     */
    bpmAt(options: TimeOptions): number;
    /**
     * Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
     *
     * @param options A time query.
     *
     * @returns The active beatmap BPM at the queried time
     */
    bpmAt(...args: unknown[]): number {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`bpmAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.bpmAt(options)).value;
    }

    /**
     * Clear the shared generator memory and disk cache, including cached `Generator.applyGenerate` results and cached textures.
     *
     * @returns The cache was cleared
     */
    clearCache(): void {
        this.api.clearCache();
    }

    /**
     * Accept the most recent transaction snapshot and keep its changes.
     *
     * @returns Whether a transaction was committed
     */
    commitTransaction(): boolean {
        return this.api.commitTransaction().value;
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @returns The updated generator context metadata
     */
    configureContext(): GeneratorContextInfo;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     *
     * @returns The updated generator context metadata
     */
    configureContext(baseName: string | null): GeneratorContextInfo;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param options The remaining options (`filesystem`, `height`, `mapsetPath`, `multithreaded`, `name`, `projectPath`, `randomSeed`, `storyboardFolder`, `width`).
     *
     * @returns The updated generator context metadata
     */
    configureContext(baseName: string | null, options?: Omit<GeneratorContextOptions, 'baseName'>): GeneratorContextInfo;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param options Configure generator context paths and metadata.
     *
     * @returns The updated generator context metadata
     */
    configureContext(options: GeneratorContextOptions): GeneratorContextInfo;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param options Configure generator context paths and metadata.
     *
     * @returns The updated generator context metadata
     */
    configureContext(...args: unknown[]): GeneratorContextInfo {
        const options: GeneratorContextOptions =
            args.length === 1 && isGeneratorContextOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GeneratorContextOptions)
            : args.length === 1
            ? ({ baseName: args[0] } as GeneratorContextOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), baseName: args[0] } as GeneratorContextOptions)
            : (() => {
                  throw new TypeError(`configureContext: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configureContext(options as unknown as Parameters<GeneratorAPI['configureContext']>[0]));
    }

    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @returns The configured command sampling
     */
    configureSampling(): CommandSampling;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @param algorithm The default reduction algorithm for every kind.
     *
     * @returns The configured command sampling
     */
    configureSampling(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     *
     * @returns The configured command sampling
     */
    configureSampling(algorithm: SamplingAlgorithm | null, timeStep: number | null): CommandSampling;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     * @param options The remaining options (`color`, `decimals`, `easingBake`, `endThreshold`, `fade`, `move`, `moveX`, `moveY`, `rotate`, `sampling`, `scale`, `scaleVec`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSampling(algorithm: SamplingAlgorithm | null, timeStep: number | null, options?: Omit<SamplingOptions, 'algorithm' | 'timeStep'>): CommandSampling;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The configured command sampling
     */
    configureSampling(options: SamplingOptions): CommandSampling;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The configured command sampling
     */
    configureSampling(...args: unknown[]): CommandSampling {
        const options: SamplingOptions =
            args.length === 1 && isSamplingOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingOptions)
            : args.length === 2
            ? ({ algorithm: args[0], timeStep: args[1] } as SamplingOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), algorithm: args[0], timeStep: args[1] } as SamplingOptions)
            : (() => {
                  throw new TypeError(`configureSampling: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configureSampling(options));
    }

    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    configureSamplingColor(): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingColor(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingColorOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingColor(options: SamplingColorOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingColor(...args: unknown[]): CommandSampling {
        const options: SamplingColorOptions =
            args.length === 1 && isSamplingColorOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingColorOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingColorOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingColorOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingColorOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingColorOptions)
            : (() => {
                  throw new TypeError(`configureSamplingColor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configureSamplingColor(options));
    }

    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    configureSamplingFade(): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingFade(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingFadeOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingFade(options: SamplingFadeOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingFade(...args: unknown[]): CommandSampling {
        const options: SamplingFadeOptions =
            args.length === 1 && isSamplingFadeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingFadeOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingFadeOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingFadeOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingFadeOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingFadeOptions)
            : (() => {
                  throw new TypeError(`configureSamplingFade: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configureSamplingFade(options));
    }

    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    configureSamplingMove(): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingMove(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMove(options: SamplingMoveOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMove(...args: unknown[]): CommandSampling {
        const options: SamplingMoveOptions =
            args.length === 1 && isSamplingMoveOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingMoveOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingMoveOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingMoveOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveOptions)
            : (() => {
                  throw new TypeError(`configureSamplingMove: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configureSamplingMove(options));
    }

    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveX(): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveX(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveXOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveX(options: SamplingMoveXOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveX(...args: unknown[]): CommandSampling {
        const options: SamplingMoveXOptions =
            args.length === 1 && isSamplingMoveXOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingMoveXOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingMoveXOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingMoveXOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveXOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveXOptions)
            : (() => {
                  throw new TypeError(`configureSamplingMoveX: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configureSamplingMoveX(options));
    }

    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveY(): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveY(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveYOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveY(options: SamplingMoveYOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveY(...args: unknown[]): CommandSampling {
        const options: SamplingMoveYOptions =
            args.length === 1 && isSamplingMoveYOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingMoveYOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingMoveYOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingMoveYOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveYOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveYOptions)
            : (() => {
                  throw new TypeError(`configureSamplingMoveY: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configureSamplingMoveY(options));
    }

    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotate(): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotate(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingRotateOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotate(options: SamplingRotateOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotate(...args: unknown[]): CommandSampling {
        const options: SamplingRotateOptions =
            args.length === 1 && isSamplingRotateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingRotateOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingRotateOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingRotateOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingRotateOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingRotateOptions)
            : (() => {
                  throw new TypeError(`configureSamplingRotate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configureSamplingRotate(options));
    }

    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    configureSamplingScale(): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingScale(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingScale(options: SamplingScaleOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingScale(...args: unknown[]): CommandSampling {
        const options: SamplingScaleOptions =
            args.length === 1 && isSamplingScaleOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingScaleOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingScaleOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingScaleOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingScaleOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingScaleOptions)
            : (() => {
                  throw new TypeError(`configureSamplingScale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configureSamplingScale(options));
    }

    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVec(): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVec(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleVecOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVec(options: SamplingScaleVecOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVec(...args: unknown[]): CommandSampling {
        const options: SamplingScaleVecOptions =
            args.length === 1 && isSamplingScaleVecOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingScaleVecOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingScaleVecOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingScaleVecOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingScaleVecOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingScaleVecOptions)
            : (() => {
                  throw new TypeError(`configureSamplingScaleVec: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configureSamplingScaleVec(options));
    }

    /**
     * Return the generator context metadata, log and tracked dependencies.
     *
     * @returns The generator context metadata
     */
    contextInfo(): GeneratorContextInfo {
        return this.api.contextInfo();
    }

    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active control point, or null
     */
    controlPointAt(time: number): ControlPointModel;
    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active control point, or null
     */
    controlPointAt(options: TimeOptions): ControlPointModel;
    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active control point, or null
     */
    controlPointAt(...args: unknown[]): ControlPointModel {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`controlPointAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.controlPointAt(options));
    }

    /**
     * Return all control points from the loaded beatmap.
     *
     * @returns The active beatmap's control points
     */
    controlPoints(): ControlPointsResult {
        return this.api.controlPoints();
    }

    /**
     * Create an audio client bound to this generator's runtime.
     *
     * @returns The audio client is ready
     */
    createAudio(): Audio {
        this.api.createAudio();
        return this.createAudioClient();
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    createBeatmap(): Beatmap;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    createBeatmap(approachRate: number): Beatmap;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param options The remaining options (`artist`, `artistUnicode`, `audioFilename`, `audioLeadIn`, `backgroundPath`, `beatmapSetId`, `bookmarks`, `breaks`, `circleSize`, `comboColors`, `creator`, `formatVersion`, `hitObjects`, `hpDrainRate`, `id`, `mode`, `overallDifficulty`, `previewTime`, `sliderMultiplier`, `sliderTickRate`, `source`, `stackLeniency`, `tags`, `timingPoints`, `title`, `titleUnicode`, `version`).
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    createBeatmap(approachRate: number, options?: Omit<BeatmapCreateOptions, 'approachRate'>): Beatmap;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param options A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    createBeatmap(options: BeatmapCreateOptions): Beatmap;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param options A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    createBeatmap(...args: unknown[]): Beatmap {
        const options: BeatmapCreateOptions =
            args.length === 1 && isBeatmapCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as BeatmapCreateOptions)
            : args.length === 1
            ? ({ approachRate: args[0] } as BeatmapCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), approachRate: args[0] } as BeatmapCreateOptions)
            : (() => {
                  throw new TypeError(`createBeatmap: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createBeatmap(options));
        return this.createValueClient('Beatmap', value) as Beatmap;
    }

    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @returns A new 2D camera value
     */
    createCamera2d(): Camera2d;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     *
     * @returns A new 2D camera value
     */
    createCamera2d(index: number | null): Camera2d;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`name`).
     *
     * @returns A new 2D camera value
     */
    createCamera2d(index: number | null, options?: Omit<GeneratorCamera2dCreateOptions, 'index'>): Camera2d;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @param options Create a 2D camera value for a generator runtime.
     *
     * @returns A new 2D camera value
     */
    createCamera2d(options: GeneratorCamera2dCreateOptions): Camera2d;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @param options Create a 2D camera value for a generator runtime.
     *
     * @returns A new 2D camera value
     */
    createCamera2d(...args: unknown[]): Camera2d {
        const options: GeneratorCamera2dCreateOptions =
            args.length === 1 && isGeneratorCamera2dCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GeneratorCamera2dCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as GeneratorCamera2dCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as GeneratorCamera2dCreateOptions)
            : (() => {
                  throw new TypeError(`createCamera2d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createCamera2d(options));
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @returns A new 3D camera value
     */
    createCamera3d(): Camera3d;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     *
     * @returns A new 3D camera value
     */
    createCamera3d(index: number | null): Camera3d;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`kind`, `name`, `occlusion`).
     *
     * @returns A new 3D camera value
     */
    createCamera3d(index: number | null, options?: Omit<GeneratorCamera3dCreateOptions, 'index'>): Camera3d;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param options Create a 3D camera value for a generator runtime.
     *
     * @returns A new 3D camera value
     */
    createCamera3d(options: GeneratorCamera3dCreateOptions): Camera3d;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param options Create a 3D camera value for a generator runtime.
     *
     * @returns A new 3D camera value
     */
    createCamera3d(...args: unknown[]): Camera3d {
        const options: GeneratorCamera3dCreateOptions =
            args.length === 1 && isGeneratorCamera3dCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GeneratorCamera3dCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as GeneratorCamera3dCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as GeneratorCamera3dCreateOptions)
            : (() => {
                  throw new TypeError(`createCamera3d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createCamera3d(options));
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * @param count How many times the loop repeats.
     *
     * @returns The command loop
     */
    createCommandLoop(count: number): CommandLoop;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * @param count How many times the loop repeats.
     * @param startTime The loop start time in milliseconds (default: the first wrapped command).
     *
     * @returns The command loop
     */
    createCommandLoop(count: number, startTime: number | null): CommandLoop;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * @param count How many times the loop repeats.
     * @param startTime The loop start time in milliseconds (default: the first wrapped command).
     * @param kinds The command kinds to wrap (default: every top-level command).
     *
     * @returns The command loop
     */
    createCommandLoop(count: number, startTime: number | null, kinds: StoryboardCommandKind[]): CommandLoop;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * @param options `Generator.createCommandLoop`: build a command loop.
     *
     * @returns The command loop
     */
    createCommandLoop(options: CommandLoopCreateOptions): CommandLoop;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * @param options `Generator.createCommandLoop`: build a command loop.
     *
     * @returns The command loop
     */
    createCommandLoop(...args: unknown[]): CommandLoop {
        const options: CommandLoopCreateOptions =
            args.length === 1 && isCommandLoopCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ count: args[0] } as CommandLoopCreateOptions)
            : args.length === 2
            ? ({ count: args[0], startTime: args[1] } as CommandLoopCreateOptions)
            : args.length === 3
            ? ({ count: args[0], startTime: args[1], kinds: args[2] } as CommandLoopCreateOptions)
            : (() => {
                  throw new TypeError(`createCommandLoop: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createCommandLoop(options));
    }

    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * @param offset The offset in milliseconds.
     *
     * @returns The command offset
     */
    createCommandOffset(offset: number): CommandOffset;
    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * @param offset The offset in milliseconds.
     * @param kinds The command kinds to shift (default: every command).
     *
     * @returns The command offset
     */
    createCommandOffset(offset: number, kinds: StoryboardCommandKind[]): CommandOffset;
    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * @param options `Generator.createCommandOffset`: build a command time offset.
     *
     * @returns The command offset
     */
    createCommandOffset(options: CommandOffsetCreateOptions): CommandOffset;
    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * @param options `Generator.createCommandOffset`: build a command time offset.
     *
     * @returns The command offset
     */
    createCommandOffset(...args: unknown[]): CommandOffset {
        const options: CommandOffsetCreateOptions =
            args.length === 1 && isCommandOffsetCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ offset: args[0] } as CommandOffsetCreateOptions)
            : args.length === 2
            ? ({ offset: args[0], kinds: args[1] } as CommandOffsetCreateOptions)
            : (() => {
                  throw new TypeError(`createCommandOffset: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createCommandOffset(options));
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    createControlPoint(): ControlPoint;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    createControlPoint(beatDuration: number): ControlPoint;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param options The remaining options (`beatPerMeasure`, `customSampleSet`, `effectFlags`, `isKiai`, `omitFirstBarLine`, `sampleSet`, `speedMultiplier`, `time`, `timingChange`, `volume`).
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    createControlPoint(beatDuration: number, options?: Omit<ControlPointCreateOptions, 'beatDuration'>): ControlPoint;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param options A `ControlPoint` create request.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    createControlPoint(options: ControlPointCreateOptions): ControlPoint;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param options A `ControlPoint` create request.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    createControlPoint(...args: unknown[]): ControlPoint {
        const options: ControlPointCreateOptions =
            args.length === 1 && isControlPointCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as ControlPointCreateOptions)
            : args.length === 1
            ? ({ beatDuration: args[0] } as ControlPointCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), beatDuration: args[0] } as ControlPointCreateOptions)
            : (() => {
                  throw new TypeError(`createControlPoint: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createControlPoint(options));
        return this.createValueClient('ControlPoint', value) as ControlPoint;
    }

    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * @param intensity The easing intensity.
     *
     * @returns The easing intensity
     */
    createEasingIntensity(intensity: number): EasingIntensity;
    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * @param intensity The easing intensity.
     * @param kinds The command kinds to re-ease (default: every command).
     *
     * @returns The easing intensity
     */
    createEasingIntensity(intensity: number, kinds: StoryboardCommandKind[]): EasingIntensity;
    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * @param options `Generator.createEasingIntensity`: build an easing intensity.
     *
     * @returns The easing intensity
     */
    createEasingIntensity(options: EasingIntensityCreateOptions): EasingIntensity;
    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * @param options `Generator.createEasingIntensity`: build an easing intensity.
     *
     * @returns The easing intensity
     */
    createEasingIntensity(...args: unknown[]): EasingIntensity {
        const options: EasingIntensityCreateOptions =
            args.length === 1 && isEasingIntensityCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ intensity: args[0] } as EasingIntensityCreateOptions)
            : args.length === 2
            ? ({ intensity: args[0], kinds: args[1] } as EasingIntensityCreateOptions)
            : (() => {
                  throw new TypeError(`createEasingIntensity: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createEasingIntensity(options));
    }

    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * @returns The generate filter
     */
    createGenerateFilter(): GenerateFilter;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * @param names Sprite or object names.
     *
     * @returns The generate filter
     */
    createGenerateFilter(names: string[]): GenerateFilter;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * @param names Sprite or object names.
     * @param options The remaining options (`ids`, `kinds`, `layers`, `texturePaths`).
     *
     * @returns The generate filter
     */
    createGenerateFilter(names: string[], options?: Omit<GenerateFilterCreateOptions, 'names'>): GenerateFilter;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * @param options `Generator.createGenerateFilter`: build an include or exclude filter.
     *
     * @returns The generate filter
     */
    createGenerateFilter(options: GenerateFilterCreateOptions): GenerateFilter;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * @param options `Generator.createGenerateFilter`: build an include or exclude filter.
     *
     * @returns The generate filter
     */
    createGenerateFilter(...args: unknown[]): GenerateFilter {
        const options: GenerateFilterCreateOptions =
            args.length === 1 && isGenerateFilterCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GenerateFilterCreateOptions)
            : args.length === 1
            ? ({ names: args[0] } as GenerateFilterCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), names: args[0] } as GenerateFilterCreateOptions)
            : (() => {
                  throw new TypeError(`createGenerateFilter: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createGenerateFilter(options));
    }

    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @returns The generate options
     */
    createGenerateOptions(): GenerateOptions;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @param sampling The command sampling, from `Generator.createSampling`.
     *
     * @returns The generate options
     */
    createGenerateOptions(sampling: CommandSampling | null): GenerateOptions;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @param sampling The command sampling, from `Generator.createSampling`.
     * @param timeStep The sample step in milliseconds for baked objects.
     *
     * @returns The generate options
     */
    createGenerateOptions(sampling: CommandSampling | null, timeStep: number | null): GenerateOptions;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @param sampling The command sampling, from `Generator.createSampling`.
     * @param timeStep The sample step in milliseconds for baked objects.
     * @param options The remaining options (`adobeDiskCache`, `adobeDiskCacheDirectories`, `adobeDiskCacheDirectory`, `animationScale`, `backend`, `cache`, `cacheDirectories`, `cpuCores`, `diskCache`, `easingBake`, `easingIntensities`, `exclude`, `gpuAdapter`, `gpuIndex`, `hardwareAcceleration`, `include`, `loops`, `maxCpuCores`, `maxGpuFrames`, `maxGpuVramMb`, `maxMemoryMb`, `multithreaded`, `occlusion`, `offsets`, `projection`, `projectionDepthFade`, `projectionWarp`, `spriteScale`).
     *
     * @returns The generate options
     */
    createGenerateOptions(sampling: CommandSampling | null, timeStep: number | null, options?: Omit<GenerateOptionsCreateOptions, 'sampling' | 'timeStep'>): GenerateOptions;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @param options `Generator.createGenerateOptions`: build generate options.
     *
     * @returns The generate options
     */
    createGenerateOptions(options: GenerateOptionsCreateOptions): GenerateOptions;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @param options `Generator.createGenerateOptions`: build generate options.
     *
     * @returns The generate options
     */
    createGenerateOptions(...args: unknown[]): GenerateOptions {
        const options: GenerateOptionsCreateOptions =
            args.length === 1 && isGenerateOptionsCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GenerateOptionsCreateOptions)
            : args.length === 1
            ? ({ sampling: args[0] } as GenerateOptionsCreateOptions)
            : args.length === 2
            ? ({ sampling: args[0], timeStep: args[1] } as GenerateOptionsCreateOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), sampling: args[0], timeStep: args[1] } as GenerateOptionsCreateOptions)
            : (() => {
                  throw new TypeError(`createGenerateOptions: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createGenerateOptions(options));
    }

    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param layer An existing Layer client.
     *
     * @returns The created group handle
     */
    createGroup(layer: Layer): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param name The layer name.
     *
     * @returns The created group handle
     */
    createGroup(name: string): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param name The layer name.
     * @param osbLayer The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.
     *
     * @returns The created group handle
     */
    createGroup(name: string, osbLayer: OsbLayer | null): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param index The layer index to look up.
     *
     * @returns The created group handle
     */
    createGroup(index: number): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param index The layer index to look up.
     * @param osbLayer Optional osu! layer filter that constrains the index search.
     *
     * @returns The created group handle
     */
    createGroup(index: number, osbLayer: OsbLayer | null): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The created group handle
     */
    createGroup(options: LayerHandleOptions): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The created group handle
     */
    createGroup(optionsOrName?: LayerHandleOptions | string | number | Layer, osbLayer?: OsbLayer | null): Group {
        const options: LayerHandleOptions =
            typeof optionsOrName === 'string'
                ? { name: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                : typeof optionsOrName === 'number'
                  ? { index: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                  : typeof optionsOrName === 'object' && optionsOrName !== null && 'handle' in optionsOrName && !('name' in optionsOrName)
                    ? ({} as LayerHandleOptions)
                    : ((optionsOrName ?? {}) as LayerHandleOptions);
        const handle =
            typeof optionsOrName === 'object' &&
            optionsOrName !== null &&
            'handle' in optionsOrName &&
            !('name' in optionsOrName)
                ? this.api.createGroup({ layerHandle: optionsOrName.handle } as Parameters<GeneratorAPI['createGroup']>[0])
                : (() => {
                      const resolved = this.api.getLayer(options);
                      return this.api.createGroup({ ...options, layerHandle: resolved.layer } as Parameters<GeneratorAPI['createGroup']>[0]);
                  })();
        return this.createGroupClient(handle.layer ?? 0);
    }

    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @returns A new 2D group node value
     */
    createNode2d(): Node2d;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns A new 2D group node value
     */
    createNode2d(layer: Layer | OsbLayer | string | null): Node2d;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns A new 2D group node value
     */
    createNode2d(layer: Layer | OsbLayer | string | null, name: string | null): Node2d;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns A new 2D group node value
     */
    createNode2d(options: Node2dCreateOptions): Node2d;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns A new 2D group node value
     */
    createNode2d(...args: unknown[]): Node2d {
        const options: Node2dCreateOptions =
            args.length === 1 && isNode2dCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dCreateOptions)
            : args.length === 1
            ? ({ layer: args[0] } as Node2dCreateOptions)
            : args.length === 2
            ? ({ layer: args[0], name: args[1] } as Node2dCreateOptions)
            : (() => {
                  throw new TypeError(`createNode2d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createNode2d((() => {
            const layerValue = (options as Node2dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node2dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createNode2d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createNode2d']>[0];
        })()));
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @returns A new 3D group node value
     */
    createNode3d(): Node3d;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns A new 3D group node value
     */
    createNode3d(layer: Layer | OsbLayer | string | null): Node3d;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns A new 3D group node value
     */
    createNode3d(layer: Layer | OsbLayer | string | null, name: string | null): Node3d;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns A new 3D group node value
     */
    createNode3d(options: Node3dCreateOptions): Node3d;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns A new 3D group node value
     */
    createNode3d(...args: unknown[]): Node3d {
        const options: Node3dCreateOptions =
            args.length === 1 && isNode3dCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node3dCreateOptions)
            : args.length === 1
            ? ({ layer: args[0] } as Node3dCreateOptions)
            : args.length === 2
            ? ({ layer: args[0], name: args[1] } as Node3dCreateOptions)
            : (() => {
                  throw new TypeError(`createNode3d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createNode3d((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createNode3d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createNode3d']>[0];
        })()));
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Create an empty 2D object value.
     *
     * @returns Create an empty 2D object value.
     */
    createObject2d(): Object2d;
    /**
     * Create an empty 2D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create an empty 2D object value.
     */
    createObject2d(layer: Layer | OsbLayer | string | null): Object2d;
    /**
     * Create an empty 2D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create an empty 2D object value.
     */
    createObject2d(layer: Layer | OsbLayer | string | null, name: string | null): Object2d;
    /**
     * Create an empty 2D object value.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns Create an empty 2D object value.
     */
    createObject2d(options: Node2dCreateOptions): Object2d;
    /**
     * Create an empty 2D object value.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns Create an empty 2D object value.
     */
    createObject2d(...args: unknown[]): Object2d {
        const options: Node2dCreateOptions =
            args.length === 1 && isNode2dCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dCreateOptions)
            : args.length === 1
            ? ({ layer: args[0] } as Node2dCreateOptions)
            : args.length === 2
            ? ({ layer: args[0], name: args[1] } as Node2dCreateOptions)
            : (() => {
                  throw new TypeError(`createObject2d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createObject2d((() => {
            const layerValue = (options as Node2dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node2dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createObject2d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createObject2d']>[0];
        })()));
        return this.createValueClient('Object2d', value) as Object2d;
    }

    /**
     * Create an empty 3D object value.
     *
     * @returns Create an empty 3D object value.
     */
    createObject3d(): Object3d;
    /**
     * Create an empty 3D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create an empty 3D object value.
     */
    createObject3d(layer: Layer | OsbLayer | string | null): Object3d;
    /**
     * Create an empty 3D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create an empty 3D object value.
     */
    createObject3d(layer: Layer | OsbLayer | string | null, name: string | null): Object3d;
    /**
     * Create an empty 3D object value.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create an empty 3D object value.
     */
    createObject3d(options: Node3dCreateOptions): Object3d;
    /**
     * Create an empty 3D object value.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create an empty 3D object value.
     */
    createObject3d(...args: unknown[]): Object3d {
        const options: Node3dCreateOptions =
            args.length === 1 && isNode3dCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node3dCreateOptions)
            : args.length === 1
            ? ({ layer: args[0] } as Node3dCreateOptions)
            : args.length === 2
            ? ({ layer: args[0], name: args[1] } as Node3dCreateOptions)
            : (() => {
                  throw new TypeError(`createObject3d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createObject3d((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createObject3d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createObject3d']>[0];
        })()));
        return this.createValueClient('Object3d', value) as Object3d;
    }

    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @returns The command sampling
     */
    createSampling(): CommandSampling;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     *
     * @returns The command sampling
     */
    createSampling(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     *
     * @returns The command sampling
     */
    createSampling(algorithm: SamplingAlgorithm | null, timeStep: number | null): CommandSampling;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     * @param options The remaining options (`color`, `decimals`, `easingBake`, `endThreshold`, `fade`, `move`, `moveX`, `moveY`, `rotate`, `sampling`, `scale`, `scaleVec`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The command sampling
     */
    createSampling(algorithm: SamplingAlgorithm | null, timeStep: number | null, options?: Omit<SamplingOptions, 'algorithm' | 'timeStep'>): CommandSampling;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The command sampling
     */
    createSampling(options: SamplingOptions): CommandSampling;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The command sampling
     */
    createSampling(...args: unknown[]): CommandSampling {
        const options: SamplingOptions =
            args.length === 1 && isSamplingOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingOptions)
            : args.length === 2
            ? ({ algorithm: args[0], timeStep: args[1] } as SamplingOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), algorithm: args[0], timeStep: args[1] } as SamplingOptions)
            : (() => {
                  throw new TypeError(`createSampling: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSampling(options));
    }

    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `color` sampling
     */
    createSamplingColor(): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `color` sampling
     */
    createSamplingColor(algorithm: SamplingAlgorithm | null): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `color` sampling
     */
    createSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `color` sampling
     */
    createSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `color` sampling
     */
    createSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingColorOptions, 'algorithm' | 'tolerance' | 'timeStep'>): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The `color` sampling
     */
    createSamplingColor(options: SamplingColorOptions): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The `color` sampling
     */
    createSamplingColor(...args: unknown[]): ColorSampling {
        const options: SamplingColorOptions =
            args.length === 1 && isSamplingColorOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingColorOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingColorOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingColorOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingColorOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingColorOptions)
            : (() => {
                  throw new TypeError(`createSamplingColor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSamplingColor(options));
    }

    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `fade` sampling
     */
    createSamplingFade(): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `fade` sampling
     */
    createSamplingFade(algorithm: SamplingAlgorithm | null): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `fade` sampling
     */
    createSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `fade` sampling
     */
    createSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `fade` sampling
     */
    createSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingFadeOptions, 'algorithm' | 'tolerance' | 'timeStep'>): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The `fade` sampling
     */
    createSamplingFade(options: SamplingFadeOptions): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The `fade` sampling
     */
    createSamplingFade(...args: unknown[]): FadeSampling {
        const options: SamplingFadeOptions =
            args.length === 1 && isSamplingFadeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingFadeOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingFadeOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingFadeOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingFadeOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingFadeOptions)
            : (() => {
                  throw new TypeError(`createSamplingFade: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSamplingFade(options));
    }

    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `move` sampling
     */
    createSamplingMove(): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `move` sampling
     */
    createSamplingMove(algorithm: SamplingAlgorithm | null): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `move` sampling
     */
    createSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `move` sampling
     */
    createSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `move` sampling
     */
    createSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveOptions, 'algorithm' | 'tolerance' | 'timeStep'>): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The `move` sampling
     */
    createSamplingMove(options: SamplingMoveOptions): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The `move` sampling
     */
    createSamplingMove(...args: unknown[]): MoveSampling {
        const options: SamplingMoveOptions =
            args.length === 1 && isSamplingMoveOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingMoveOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingMoveOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingMoveOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveOptions)
            : (() => {
                  throw new TypeError(`createSamplingMove: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSamplingMove(options));
    }

    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveX(): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveX(algorithm: SamplingAlgorithm | null): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveXOptions, 'algorithm' | 'tolerance' | 'timeStep'>): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveX(options: SamplingMoveXOptions): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveX(...args: unknown[]): MoveXSampling {
        const options: SamplingMoveXOptions =
            args.length === 1 && isSamplingMoveXOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingMoveXOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingMoveXOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingMoveXOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveXOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveXOptions)
            : (() => {
                  throw new TypeError(`createSamplingMoveX: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSamplingMoveX(options));
    }

    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveY(): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveY(algorithm: SamplingAlgorithm | null): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveYOptions, 'algorithm' | 'tolerance' | 'timeStep'>): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveY(options: SamplingMoveYOptions): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveY(...args: unknown[]): MoveYSampling {
        const options: SamplingMoveYOptions =
            args.length === 1 && isSamplingMoveYOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingMoveYOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingMoveYOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingMoveYOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveYOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingMoveYOptions)
            : (() => {
                  throw new TypeError(`createSamplingMoveY: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSamplingMoveY(options));
    }

    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotate(): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotate(algorithm: SamplingAlgorithm | null): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingRotateOptions, 'algorithm' | 'tolerance' | 'timeStep'>): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotate(options: SamplingRotateOptions): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotate(...args: unknown[]): RotateSampling {
        const options: SamplingRotateOptions =
            args.length === 1 && isSamplingRotateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingRotateOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingRotateOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingRotateOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingRotateOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingRotateOptions)
            : (() => {
                  throw new TypeError(`createSamplingRotate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSamplingRotate(options));
    }

    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `scale` sampling
     */
    createSamplingScale(): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `scale` sampling
     */
    createSamplingScale(algorithm: SamplingAlgorithm | null): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `scale` sampling
     */
    createSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `scale` sampling
     */
    createSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `scale` sampling
     */
    createSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleOptions, 'algorithm' | 'tolerance' | 'timeStep'>): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The `scale` sampling
     */
    createSamplingScale(options: SamplingScaleOptions): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The `scale` sampling
     */
    createSamplingScale(...args: unknown[]): ScaleSampling {
        const options: SamplingScaleOptions =
            args.length === 1 && isSamplingScaleOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingScaleOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingScaleOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingScaleOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingScaleOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingScaleOptions)
            : (() => {
                  throw new TypeError(`createSamplingScale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSamplingScale(options));
    }

    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVec(): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVec(algorithm: SamplingAlgorithm | null): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleVecOptions, 'algorithm' | 'tolerance' | 'timeStep'>): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVec(options: SamplingScaleVecOptions): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVec(...args: unknown[]): ScaleVecSampling {
        const options: SamplingScaleVecOptions =
            args.length === 1 && isSamplingScaleVecOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SamplingScaleVecOptions)
            : args.length === 1
            ? ({ algorithm: args[0] } as SamplingScaleVecOptions)
            : args.length === 2
            ? ({ algorithm: args[0], tolerance: args[1] } as SamplingScaleVecOptions)
            : args.length === 3
            ? ({ algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingScaleVecOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), algorithm: args[0], tolerance: args[1], timeStep: args[2] } as SamplingScaleVecOptions)
            : (() => {
                  throw new TypeError(`createSamplingScaleVec: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSamplingScaleVec(options));
    }

    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @returns A new empty 2D scene value
     */
    createScene2d(): Scene2d;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     *
     * @returns A new empty 2D scene value
     */
    createScene2d(index: number | null): Scene2d;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     * @param options The remaining options (`name`).
     *
     * @returns A new empty 2D scene value
     */
    createScene2d(index: number | null, options?: Omit<SceneCreateOptions, 'index'>): Scene2d;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 2D scene value
     */
    createScene2d(options: SceneCreateOptions): Scene2d;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 2D scene value
     */
    createScene2d(...args: unknown[]): Scene2d {
        const options: SceneCreateOptions =
            args.length === 1 && isSceneCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCreateOptions)
            : (() => {
                  throw new TypeError(`createScene2d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createScene2d(options));
        return this.createValueClient('Scene2d', value) as Scene2d;
    }

    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @returns A new empty 3D scene value
     */
    createScene3d(): Scene3d;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     *
     * @returns A new empty 3D scene value
     */
    createScene3d(index: number | null): Scene3d;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     * @param options The remaining options (`name`).
     *
     * @returns A new empty 3D scene value
     */
    createScene3d(index: number | null, options?: Omit<SceneCreateOptions, 'index'>): Scene3d;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 3D scene value
     */
    createScene3d(options: SceneCreateOptions): Scene3d;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 3D scene value
     */
    createScene3d(...args: unknown[]): Scene3d {
        const options: SceneCreateOptions =
            args.length === 1 && isSceneCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCreateOptions)
            : (() => {
                  throw new TypeError(`createScene3d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createScene3d(options));
        return this.createValueClient('Scene3d', value) as Scene3d;
    }

    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @returns The new timeline context
     */
    createTimeline(): TimelineContext;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @param index The timeline's selection index.
     *
     * @returns The new timeline context
     */
    createTimeline(index: number | null): TimelineContext;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @param index The timeline's selection index.
     * @param options The remaining options (`name`).
     *
     * @returns The new timeline context
     */
    createTimeline(index: number | null, options?: Omit<GeneratorTimelineCreateOptions, 'index'>): TimelineContext;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @param options Wire request for `Generator.createTimeline` with its payload fields.
     *
     * @returns The new timeline context
     */
    createTimeline(options: GeneratorTimelineCreateOptions): TimelineContext;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @param options Wire request for `Generator.createTimeline` with its payload fields.
     *
     * @returns The new timeline context
     */
    createTimeline(...args: unknown[]): TimelineContext {
        const options: GeneratorTimelineCreateOptions =
            args.length === 1 && isGeneratorTimelineCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GeneratorTimelineCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as GeneratorTimelineCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as GeneratorTimelineCreateOptions)
            : (() => {
                  throw new TypeError(`createTimeline: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createTimeline(options));
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @returns The created world value
     */
    createWorld(): World;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns The created world value
     */
    createWorld(children: Node3dModel[]): World;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns The created world value
     */
    createWorld(children: Node3dModel[], options?: Omit<WorldCreateOptions, 'children'>): World;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The created world value
     */
    createWorld(options: WorldCreateOptions): World;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The created world value
     */
    createWorld(...args: unknown[]): World {
        const options: WorldCreateOptions =
            args.length === 1 && isWorldCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldCreateOptions)
            : args.length === 1
            ? ({ children: args[0] } as WorldCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), children: args[0] } as WorldCreateOptions)
            : (() => {
                  throw new TypeError(`createWorld: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createWorld(options));
        return this.createValueClient('World', value) as World;
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    createWorld2d(): World2d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    createWorld2d(children: Node3dModel[]): World2d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    createWorld2d(children: Node3dModel[], options?: Omit<WorldCreateOptions, 'children'>): World2d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    createWorld2d(options: WorldCreateOptions): World2d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    createWorld2d(...args: unknown[]): World2d {
        const options: WorldCreateOptions =
            args.length === 1 && isWorldCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldCreateOptions)
            : args.length === 1
            ? ({ children: args[0] } as WorldCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), children: args[0] } as WorldCreateOptions)
            : (() => {
                  throw new TypeError(`createWorld2d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createWorld2d(options));
        return this.createValueClient('World2d', value) as World2d;
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    createWorld3d(): World3d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    createWorld3d(children: Node3dModel[]): World3d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    createWorld3d(children: Node3dModel[], options?: Omit<WorldCreateOptions, 'children'>): World3d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    createWorld3d(options: WorldCreateOptions): World3d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    createWorld3d(...args: unknown[]): World3d {
        const options: WorldCreateOptions =
            args.length === 1 && isWorldCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldCreateOptions)
            : args.length === 1
            ? ({ children: args[0] } as WorldCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), children: args[0] } as WorldCreateOptions)
            : (() => {
                  throw new TypeError(`createWorld3d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createWorld3d(options));
        return this.createValueClient('World3d', value) as World3d;
    }

    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * @returns The built storyboard model
     */
    generate(): Storyboard;
    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * @param options The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.
     *
     * @returns The built storyboard model
     */
    generate(options: GenerateOptions | null): Storyboard;
    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The built storyboard model
     */
    generate(options: GeneratorGenerateOptions): Storyboard;
    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The built storyboard model
     */
    generate(...args: unknown[]): Storyboard {
        const options: GeneratorGenerateOptions =
            args.length === 1 && isGeneratorGenerateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GeneratorGenerateOptions)
            : args.length === 1
            ? ({ options: args[0] } as GeneratorGenerateOptions)
            : (() => {
                  throw new TypeError(`generate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.generate(options));
    }

    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * @param scene The 2D or 3D scene.
     *
     * @returns The baked storyboard model
     */
    generateScene(scene: Scene): Storyboard;
    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * @param scene The 2D or 3D scene.
     * @param options The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.
     *
     * @returns The baked storyboard model
     */
    generateScene(scene: Scene, options: GenerateOptions | null): Storyboard;
    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @returns The baked storyboard model
     */
    generateScene(options: SceneGenerateOptions): Storyboard;
    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @returns The baked storyboard model
     */
    generateScene(...args: unknown[]): Storyboard {
        const options: SceneGenerateOptions =
            args.length === 1 && isSceneGenerateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ scene: args[0] } as SceneGenerateOptions)
            : args.length === 2
            ? ({ scene: args[0], options: args[1] } as SceneGenerateOptions)
            : (() => {
                  throw new TypeError(`generateScene: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.generateScene(options));
    }

    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @returns The named beatmap, or null
     */
    getBeatmap(name: string): Beatmap;
    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns The named beatmap, or null
     */
    getBeatmap(options: BeatmapNameOptions): Beatmap;
    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns The named beatmap, or null
     */
    getBeatmap(...args: unknown[]): Beatmap {
        const options: BeatmapNameOptions =
            args.length === 1 && isBeatmapNameOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as BeatmapNameOptions)
            : (() => {
                  throw new TypeError(`getBeatmap: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getBeatmap(options));
        return this.createValueClient('Beatmap', value) as Beatmap;
    }

    /**
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * @param path The input file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    getBitmap(path: string): BitmapInfo;
    /**
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    getBitmap(options: PathOptions): BitmapInfo;
    /**
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    getBitmap(...args: unknown[]): BitmapInfo {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`getBitmap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getBitmap(options));
    }

    /**
     * Find a generator or world camera by index or name.
     *
     * @param index The Camera index to look up.
     *
     * @returns The matching camera value
     */
    getCamera(index: number): Camera2d | Camera3d;
    /**
     * Find a generator or world camera by index or name.
     *
     * @param name The Camera name to look up.
     *
     * @returns The matching camera value
     */
    getCamera(name: string): Camera2d | Camera3d;
    /**
     * Find a generator or world camera by index or name.
     *
     * @param indexOrName The Camera index or name to look up.
     *
     * @returns The matching camera value
     */
    getCamera(indexOrName: number | string): Camera2d | Camera3d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = this.api.getCamera(request) as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as Camera2d)
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as Camera3d);
    }

    /**
     * Find a 2D generator or world camera by index or name.
     *
     * @param index The Camera2d index to look up.
     *
     * @returns The matching 2D camera value
     */
    getCamera2d(index: number): Camera2d;
    /**
     * Find a 2D generator or world camera by index or name.
     *
     * @param name The Camera2d name to look up.
     *
     * @returns The matching 2D camera value
     */
    getCamera2d(name: string): Camera2d;
    /**
     * Find a 2D generator or world camera by index or name.
     *
     * @param indexOrName The Camera2d index or name to look up.
     *
     * @returns The matching 2D camera value
     */
    getCamera2d(indexOrName: number | string): Camera2d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = this.api.getCamera2d(request);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Find a 3D generator or world camera by index or name.
     *
     * @param index The Camera3d index to look up.
     *
     * @returns The matching 3D camera value
     */
    getCamera3d(index: number): Camera3d;
    /**
     * Find a 3D generator or world camera by index or name.
     *
     * @param name The Camera3d name to look up.
     *
     * @returns The matching 3D camera value
     */
    getCamera3d(name: string): Camera3d;
    /**
     * Find a 3D generator or world camera by index or name.
     *
     * @param indexOrName The Camera3d index or name to look up.
     *
     * @returns The matching 3D camera value
     */
    getCamera3d(indexOrName: number | string): Camera3d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = this.api.getCamera3d(request);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    getControlPoint(): ControlPoint;
    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * @param index The ControlPoint index to look up.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    getControlPoint(index: number): ControlPoint;
    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * @param name The ControlPoint name to look up.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    getControlPoint(name: string): ControlPoint;
    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * @param indexOrName The ControlPoint index or name to look up.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    getControlPoint(indexOrName?: number | string): ControlPoint {
        const request = indexOrName === undefined ? {} : typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = this.api.getControlPoint(request);
        return this.createValueClient('ControlPoint', value) as ControlPoint;
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     *
     * @returns The FFT magnitudes
     */
    getFft(time: number, magnitudes: number): FftResult;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @returns The FFT magnitudes
     */
    getFft(time: number, magnitudes: number, cutoff: number | null): FftResult;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     *
     * @returns The FFT magnitudes
     */
    getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null): FftResult;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param options The remaining options (`floatingPointValues`, `frequencyCutoff`, `lengthMultiplier`, `path`, `splitChannels`, `stretch`).
     *
     * @returns The FFT magnitudes
     */
    getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, options?: Omit<GetFftOptions, 'time' | 'magnitudes' | 'cutoff' | 'easing'>): FftResult;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    getFft(options: GetFftOptions): FftResult;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    getFft(...args: unknown[]): FftResult {
        const options: GetFftOptions =
            args.length === 1 && isGetFftOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ time: args[0], magnitudes: args[1] } as GetFftOptions)
            : args.length === 3
            ? ({ time: args[0], magnitudes: args[1], cutoff: args[2] } as GetFftOptions)
            : args.length === 4
            ? ({ time: args[0], magnitudes: args[1], cutoff: args[2], easing: args[3] } as GetFftOptions)
            : args.length === 5
            ? ({ ...(args[4] as object | undefined), time: args[0], magnitudes: args[1], cutoff: args[2], easing: args[3] } as GetFftOptions)
            : (() => {
                  throw new TypeError(`getFft: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getFft(options));
    }

    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequency(): number;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequency(customFrequency: number | null): number;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     * @param options The remaining options (`path`).
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequency(customFrequency: number | null, options?: Omit<FftFrequencyOptions, 'customFrequency'>): number;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequency(options: FftFrequencyOptions): number;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequency(...args: unknown[]): number {
        const options: FftFrequencyOptions =
            args.length === 1 && isFftFrequencyOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as FftFrequencyOptions)
            : args.length === 1
            ? ({ customFrequency: args[0] } as FftFrequencyOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), customFrequency: args[0] } as FftFrequencyOptions)
            : (() => {
                  throw new TypeError(`getFftFrequency: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getFftFrequency(options)).value;
    }

    /**
     * Find a storyboard group by index or name.
     *
     * @param index The Group index to look up.
     *
     * @returns The matching group handle
     */
    getGroup(index: number): Group;
    /**
     * Find a storyboard group by index or name.
     *
     * @param name The Group name to look up.
     *
     * @returns The matching group handle
     */
    getGroup(name: string): Group;
    /**
     * Find a storyboard group by index or name.
     *
     * @param indexOrName The Group index or name to look up.
     *
     * @returns The matching group handle
     */
    getGroup(indexOrName: number | string): Group {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const handle = this.api.getGroup(request);
        return this.createGroupClient(handle.layer ?? 0);
    }

    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param name The layer name.
     *
     * @returns The resolved layer handle
     */
    getLayer(name: string): Layer;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param name The layer name.
     * @param osbLayer The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.
     *
     * @returns The resolved layer handle
     */
    getLayer(name: string, osbLayer: OsbLayer | null): Layer;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param index The layer index to look up.
     *
     * @returns The resolved layer handle
     */
    getLayer(index: number): Layer;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param index The layer index to look up.
     * @param osbLayer Optional osu! layer filter that constrains the index search.
     *
     * @returns The resolved layer handle
     */
    getLayer(index: number, osbLayer: OsbLayer | null): Layer;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The resolved layer handle
     */
    getLayer(options: LayerHandleOptions): Layer;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The resolved layer handle
     */
    getLayer(optionsOrName?: LayerHandleOptions | string | number | Layer, osbLayer?: OsbLayer | null): Layer {
        const options: LayerHandleOptions =
            typeof optionsOrName === 'string'
                ? { name: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                : typeof optionsOrName === 'number'
                  ? { index: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                  : typeof optionsOrName === 'object' && optionsOrName !== null && 'handle' in optionsOrName && !('name' in optionsOrName)
                    ? ({} as LayerHandleOptions)
                    : ((optionsOrName ?? {}) as LayerHandleOptions);
const handle = this.api.getLayer(options);
        return this.createLayerClient(handle.layer);
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(name: string | null): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(name: string | null, osbLayer: OsbLayer | null): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(options: LayerHandleOptions): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(...args: unknown[]): Layer2d {
        const options: LayerHandleOptions =
            args.length === 1 && isLayerHandleOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as LayerHandleOptions)
            : args.length === 1
            ? ({ name: args[0] } as LayerHandleOptions)
            : args.length === 2
            ? ({ name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : (() => {
                  throw new TypeError(`getLayer2d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getLayer2d(options));
        return this.createValueClient('Layer2d', value) as Layer2d;
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(name: string | null): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(name: string | null, osbLayer: OsbLayer | null): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(options: LayerHandleOptions): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(...args: unknown[]): Layer3d {
        const options: LayerHandleOptions =
            args.length === 1 && isLayerHandleOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as LayerHandleOptions)
            : args.length === 1
            ? ({ name: args[0] } as LayerHandleOptions)
            : args.length === 2
            ? ({ name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : (() => {
                  throw new TypeError(`getLayer3d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getLayer3d(options));
        return this.createValueClient('Layer3d', value) as Layer3d;
    }

    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * @param path The input file path.
     *
     * @returns The mapset image dimensions
     */
    getMapsetBitmap(path: string): BitmapInfo;
    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset image dimensions
     */
    getMapsetBitmap(options: PathOptions): BitmapInfo;
    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset image dimensions
     */
    getMapsetBitmap(...args: unknown[]): BitmapInfo {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`getMapsetBitmap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getMapsetBitmap(options));
    }

    /**
     * Find a generator or scene node by index or name.
     *
     * @param index The Node index to look up.
     *
     * @returns The matching node value
     */
    getNode(index: number): Node3d;
    /**
     * Find a generator or scene node by index or name.
     *
     * @param name The Node name to look up.
     *
     * @returns The matching node value
     */
    getNode(name: string): Node3d;
    /**
     * Find a generator or scene node by index or name.
     *
     * @param indexOrName The Node index or name to look up.
     *
     * @returns The matching node value
     */
    getNode(indexOrName: number | string): Node3d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = this.api.getNode(request);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Find a generator or 2D scene node by index or name.
     *
     * @param index The Node2d index to look up.
     *
     * @returns The matching 2D node value
     */
    getNode2d(index: number): Node2d;
    /**
     * Find a generator or 2D scene node by index or name.
     *
     * @param name The Node2d name to look up.
     *
     * @returns The matching 2D node value
     */
    getNode2d(name: string): Node2d;
    /**
     * Find a generator or 2D scene node by index or name.
     *
     * @param indexOrName The Node2d index or name to look up.
     *
     * @returns The matching 2D node value
     */
    getNode2d(indexOrName: number | string): Node2d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = this.api.getNode2d(request);
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Find a generator or 3D scene node by index or name.
     *
     * @param index The Node3d index to look up.
     *
     * @returns The matching 3D node value
     */
    getNode3d(index: number): Node3d;
    /**
     * Find a generator or 3D scene node by index or name.
     *
     * @param name The Node3d name to look up.
     *
     * @returns The matching 3D node value
     */
    getNode3d(name: string): Node3d;
    /**
     * Find a generator or 3D scene node by index or name.
     *
     * @param indexOrName The Node3d index or name to look up.
     *
     * @returns The matching 3D node value
     */
    getNode3d(indexOrName: number | string): Node3d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = this.api.getNode3d(request);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Find a object object in the generator's 2d scene by index or name.
     *
     * @param index The Object2d index to look up.
     *
     * @returns Find a object object in the generator's 2d scene by index or name.
     */
    getObject2d(index: number): Object2d;
    /**
     * Find a object object in the generator's 2d scene by index or name.
     *
     * @param name The Object2d name to look up.
     *
     * @returns Find a object object in the generator's 2d scene by index or name.
     */
    getObject2d(name: string): Object2d;
    /**
     * Find a object object in the generator's 2d scene by index or name.
     *
     * @param indexOrName The Object2d index or name to look up.
     *
     * @returns Find a object object in the generator's 2d scene by index or name.
     */
    getObject2d(indexOrName: number | string): Object2d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = this.api.getObject2d(request);
        return this.createValueClient('Object2d', value) as Object2d;
    }

    /**
     * Find a object object in the generator's 3d scene by index or name.
     *
     * @param index The Object3d index to look up.
     *
     * @returns Find a object object in the generator's 3d scene by index or name.
     */
    getObject3d(index: number): Object3d;
    /**
     * Find a object object in the generator's 3d scene by index or name.
     *
     * @param name The Object3d name to look up.
     *
     * @returns Find a object object in the generator's 3d scene by index or name.
     */
    getObject3d(name: string): Object3d;
    /**
     * Find a object object in the generator's 3d scene by index or name.
     *
     * @param indexOrName The Object3d index or name to look up.
     *
     * @returns Find a object object in the generator's 3d scene by index or name.
     */
    getObject3d(indexOrName: number | string): Object3d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = this.api.getObject3d(request);
        return this.createValueClient('Object3d', value) as Object3d;
    }

    /**
     * Read image dimensions from a path relative to the project root.
     *
     * @param path The input file path.
     *
     * @returns The project image dimensions
     */
    getProjectBitmap(path: string): BitmapInfo;
    /**
     * Read image dimensions from a path relative to the project root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project image dimensions
     */
    getProjectBitmap(options: PathOptions): BitmapInfo;
    /**
     * Read image dimensions from a path relative to the project root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project image dimensions
     */
    getProjectBitmap(...args: unknown[]): BitmapInfo {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`getProjectBitmap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getProjectBitmap(options));
    }

    /**
     * Find a generator scene by index or name.
     *
     * @param index The Scene index to look up.
     *
     * @returns The matching scene value
     */
    getScene(index: number): Scene2d;
    /**
     * Find a generator scene by index or name.
     *
     * @param name The Scene name to look up.
     *
     * @returns The matching scene value
     */
    getScene(name: string): Scene2d;
    /**
     * Find a generator scene by index or name.
     *
     * @param indexOrName The Scene index or name to look up.
     *
     * @returns The matching scene value
     */
    getScene(indexOrName: number | string): Scene2d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = this.api.getScene(request);
        return this.createValueClient('Scene2d', value) as Scene2d;
    }

    /**
     * Find the generator runtime's world by index or name.
     *
     * @returns The matching world value
     */
    getWorld(): World;
    /**
     * Find the generator runtime's world by index or name.
     *
     * @param index The World index to look up.
     *
     * @returns The matching world value
     */
    getWorld(index: number): World;
    /**
     * Find the generator runtime's world by index or name.
     *
     * @param name The World name to look up.
     *
     * @returns The matching world value
     */
    getWorld(name: string): World;
    /**
     * Find the generator runtime's world by index or name.
     *
     * @param indexOrName The World index or name to look up.
     *
     * @returns The matching world value
     */
    getWorld(indexOrName?: number | string): World {
        const request = indexOrName === undefined ? {} : typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = this.api.getWorld(request);
        return this.createValueClient('World', value) as World;
    }

    /**
     * Return the hit objects from the loaded beatmap.
     *
     * @returns The active beatmap's hit objects
     */
    hitObjects(): HitObjectsResult {
        return this.api.hitObjects();
    }

    /**
     * Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
     *
     * @param path The input file path.
     *
     * @returns The sprite count after import
     */
    importOsb(path: string): number;
    /**
     * Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sprite count after import
     */
    importOsb(options: PathOptions): number;
    /**
     * Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sprite count after import
     */
    importOsb(...args: unknown[]): number {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`importOsb: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.importOsb(options)).spriteCount;
    }

    /**
     * Return whether a path is registered as a generator dependency.
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a registered dependency
     */
    isWatched(path: string): boolean;
    /**
     * Return whether a path is registered as a generator dependency.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a registered dependency
     */
    isWatched(options: PathOptions): boolean;
    /**
     * Return whether a path is registered as a generator dependency.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a registered dependency
     */
    isWatched(...args: unknown[]): boolean {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`isWatched: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.isWatched(options)).value;
    }

    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * @param path The input file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    loadAudio(path: string): number;
    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    loadAudio(options: PathOptions): number;
    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    loadAudio(...args: unknown[]): number {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`loadAudio: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.loadAudio(options)).audioDuration;
    }

    /**
     * Parse .osu text and make it the active beatmap.
     *
     * @param text The text payload.
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmap(text: string): LoadBeatmapResult;
    /**
     * Parse .osu text and make it the active beatmap.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmap(options: TextRequestOptions): LoadBeatmapResult;
    /**
     * Parse .osu text and make it the active beatmap.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmap(...args: unknown[]): LoadBeatmapResult {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`loadBeatmap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.loadBeatmap(options));
    }

    /**
     * Parse a .osu file and make it the active beatmap.
     *
     * @param path The input file path.
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmapFile(path: string): LoadBeatmapResult;
    /**
     * Parse a .osu file and make it the active beatmap.
     *
     * @param options A request carrying a single file path.
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmapFile(options: PathOptions): LoadBeatmapResult;
    /**
     * Parse a .osu file and make it the active beatmap.
     *
     * @param options A request carrying a single file path.
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmapFile(...args: unknown[]): LoadBeatmapResult {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`loadBeatmapFile: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.loadBeatmapFile(options));
    }

    /**
     * Load every .osu file from a mapset directory into the context.
     *
     * @param path The input file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    loadMapset(path: string): BeatmapsResult;
    /**
     * Load every .osu file from a mapset directory into the context.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    loadMapset(options: PathOptions): BeatmapsResult;
    /**
     * Load every .osu file from a mapset directory into the context.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    loadMapset(...args: unknown[]): BeatmapsResult {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`loadMapset: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.loadMapset(options));
    }

    /**
     * Append a line to the generator log.
     *
     * @param text The text payload.
     *
     * @returns The line was appended to the generator log
     */
    log(text: string): void;
    /**
     * Append a line to the generator log.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The line was appended to the generator log
     */
    log(options: TextRequestOptions): void;
    /**
     * Append a line to the generator log.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The line was appended to the generator log
     */
    log(...args: unknown[]): void {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`log: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.log(options));
    }

    /**
     * Return the accumulated generator log text.
     *
     * @returns The generator log text
     */
    logText(): string {
        return this.api.logText().value;
    }

    /**
     * Return a deterministic random number in the requested range.
     *
     * @param min The inclusive lower bound.
     * @param max The exclusive upper bound.
     *
     * @returns A deterministic random value
     */
    random(min: number, max: number): number;
    /**
     * Return a deterministic random number in the requested range.
     *
     * @param options A deterministic random request.
     *
     * @returns A deterministic random value
     */
    random(options: RandomOptions): number;
    /**
     * Return a deterministic random number in the requested range.
     *
     * @param options A deterministic random request.
     *
     * @returns A deterministic random value
     */
    random(...args: unknown[]): number {
        const options: RandomOptions =
            args.length === 1 && isRandomOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ min: args[0], max: args[1] } as RandomOptions)
            : (() => {
                  throw new TypeError(`random: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.random(options)).value;
    }

    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * @param min The inclusive lower bound.
     * @param max The exclusive upper bound.
     *
     * @returns A deterministic random integer in min..max
     */
    randomInt(min: number, max: number): IntResult;
    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * @param options An integer random request (`min..max` with an exclusive upper bound).
     *
     * @returns A deterministic random integer in min..max
     */
    randomInt(options: RandomIntOptions): IntResult;
    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * @param options An integer random request (`min..max` with an exclusive upper bound).
     *
     * @returns A deterministic random integer in min..max
     */
    randomInt(...args: unknown[]): IntResult {
        const options: RandomIntOptions =
            args.length === 1 && isRandomIntOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ min: args[0], max: args[1] } as RandomIntOptions)
            : (() => {
                  throw new TypeError(`randomInt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.randomInt(options));
    }

    /**
     * Return the current deterministic RNG seed.
     *
     * @returns The current RNG seed
     */
    randomSeed(): SeedResult {
        return this.api.randomSeed();
    }

    /**
     * Read a text file relative to the mapset root.
     *
     * @param path The input file path.
     *
     * @returns The mapset file's text contents
     */
    readMapsetFile(path: string): string;
    /**
     * Read a text file relative to the mapset root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset file's text contents
     */
    readMapsetFile(options: PathOptions): string;
    /**
     * Read a text file relative to the mapset root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset file's text contents
     */
    readMapsetFile(...args: unknown[]): string {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readMapsetFile: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.readMapsetFile(options)).value;
    }

    /**
     * Read a text file relative to the project root.
     *
     * @param path The input file path.
     *
     * @returns The project file's text contents
     */
    readProjectFile(path: string): string;
    /**
     * Read a text file relative to the project root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project file's text contents
     */
    readProjectFile(options: PathOptions): string;
    /**
     * Read a text file relative to the project root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project file's text contents
     */
    readProjectFile(...args: unknown[]): string {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readProjectFile: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.readProjectFile(options)).value;
    }

    /**
     * Restore the storyboard to the most recent transaction snapshot.
     *
     * @returns Whether a transaction was rolled back
     */
    rollbackTransaction(): boolean {
        return this.api.rollbackTransaction().value;
    }

    /**
     * Return the generator's configured command sampling.
     *
     * @returns The configured command sampling
     */
    sampling(): CommandSampling {
        return this.api.sampling();
    }

    /**
     * Return the scenes created in the runtime and their count.
     *
     * @returns The runtime's scenes and count
     */
    scenes(): SceneListResult {
        return this.api.scenes();
    }

    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * @param seed The new RNG seed.
     *
     * @returns The applied RNG seed
     */
    seed(seed: number): SeedResult;
    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * @param options Set the deterministic RNG seed.
     *
     * @returns The applied RNG seed
     */
    seed(options: RandomSeedOptions): SeedResult;
    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * @param options Set the deterministic RNG seed.
     *
     * @returns The applied RNG seed
     */
    seed(...args: unknown[]): SeedResult {
        const options: RandomSeedOptions =
            args.length === 1 && isRandomSeedOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ seed: args[0] } as RandomSeedOptions)
            : (() => {
                  throw new TypeError(`seed: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.seed(options));
    }

    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    selectBeatmap(name: string): boolean;
    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    selectBeatmap(options: BeatmapNameOptions): boolean;
    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    selectBeatmap(...args: unknown[]): boolean {
        const options: BeatmapNameOptions =
            args.length === 1 && isBeatmapNameOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as BeatmapNameOptions)
            : (() => {
                  throw new TypeError(`selectBeatmap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.selectBeatmap(options)).value;
    }

    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     *
     * @returns Whether the difficulty was selected
     */
    selectDifficulty(difficulty: string): boolean;
    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param options The remaining options (`mapset`, `timeline`).
     *
     * @returns Whether the difficulty was selected
     */
    selectDifficulty(difficulty: string, options?: Omit<GeneratorSelectDifficultyOptions, 'difficulty'>): boolean;
    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param options A generator runtime difficulty selection request.
     *
     * @returns Whether the difficulty was selected
     */
    selectDifficulty(options: GeneratorSelectDifficultyOptions): boolean;
    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param options A generator runtime difficulty selection request.
     *
     * @returns Whether the difficulty was selected
     */
    selectDifficulty(...args: unknown[]): boolean {
        const options: GeneratorSelectDifficultyOptions =
            args.length === 1 && isGeneratorSelectDifficultyOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ difficulty: args[0] } as GeneratorSelectDifficultyOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), difficulty: args[0] } as GeneratorSelectDifficultyOptions)
            : (() => {
                  throw new TypeError(`selectDifficulty: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.selectDifficulty(options)).value;
    }

    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * @param name The mapset name to activate.
     *
     * @returns Whether the mapset was selected
     */
    selectMapset(name: string): boolean;
    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * @param name The mapset name to activate.
     * @param options The remaining options (`timeline`).
     *
     * @returns Whether the mapset was selected
     */
    selectMapset(name: string, options?: Omit<GeneratorSelectMapsetOptions, 'name'>): boolean;
    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * @param options A generator runtime mapset selection request.
     *
     * @returns Whether the mapset was selected
     */
    selectMapset(options: GeneratorSelectMapsetOptions): boolean;
    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * @param options A generator runtime mapset selection request.
     *
     * @returns Whether the mapset was selected
     */
    selectMapset(...args: unknown[]): boolean {
        const options: GeneratorSelectMapsetOptions =
            args.length === 1 && isGeneratorSelectMapsetOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as GeneratorSelectMapsetOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), name: args[0] } as GeneratorSelectMapsetOptions)
            : (() => {
                  throw new TypeError(`selectMapset: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.selectMapset(options)).value;
    }

    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @returns Whether a matching timeline was selected
     */
    selectTimeline(): boolean;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @param index The timeline index to select (by list position when `name` is absent).
     *
     * @returns Whether a matching timeline was selected
     */
    selectTimeline(index: number | null): boolean;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @param index The timeline index to select (by list position when `name` is absent).
     * @param options The remaining options (`name`).
     *
     * @returns Whether a matching timeline was selected
     */
    selectTimeline(index: number | null, options?: Omit<GeneratorTimelineSelectOptions, 'index'>): boolean;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @param options A generator runtime timeline reference/selection request.
     *
     * @returns Whether a matching timeline was selected
     */
    selectTimeline(options: GeneratorTimelineSelectOptions): boolean;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @param options A generator runtime timeline reference/selection request.
     *
     * @returns Whether a matching timeline was selected
     */
    selectTimeline(...args: unknown[]): boolean {
        const options: GeneratorTimelineSelectOptions =
            args.length === 1 && isGeneratorTimelineSelectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GeneratorTimelineSelectOptions)
            : args.length === 1
            ? ({ index: args[0] } as GeneratorTimelineSelectOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as GeneratorTimelineSelectOptions)
            : (() => {
                  throw new TypeError(`selectTimeline: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.selectTimeline(options)).value;
    }

    /**
     * Replace the generator log text.
     *
     * @param text The text payload.
     *
     * @returns The generator log text was replaced
     */
    setLog(text: string): void;
    /**
     * Replace the generator log text.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The generator log text was replaced
     */
    setLog(options: TextRequestOptions): void;
    /**
     * Replace the generator log text.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The generator log text was replaced
     */
    setLog(...args: unknown[]): void {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`setLog: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.setLog(options));
    }

    /**
     * Return the number of sprites in the generated storyboard.
     *
     * @returns The storyboard sprite count
     */
    spriteCount(): number {
        return this.api.spriteCount().spriteCount;
    }

    /**
     * Return the current storyboard model built by the generator.
     *
     * @returns The built storyboard model
     */
    storyboard(): Storyboard {
        return this.api.storyboard();
    }

    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active red timing point
     */
    timingPointAt(time: number): ControlPointModel;
    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active red timing point
     */
    timingPointAt(options: TimeOptions): ControlPointModel;
    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active red timing point
     */
    timingPointAt(...args: unknown[]): ControlPointModel {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`timingPointAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.timingPointAt(options));
    }

    /**
     * Return the red timing points from the loaded beatmap.
     *
     * @returns The active beatmap's red timing points
     */
    timingPoints(): TimingPointsResult {
        return this.api.timingPoints();
    }

    /**
     * Generate timing ticks over a span using the loaded beatmap.
     *
     * @param startTime The range start time in milliseconds.
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     *
     * @returns The timing ticks in the requested range
     */
    timingTicks(startTime: number, endTime: number, snapDivisor: number): TimingTicksResult;
    /**
     * Generate timing ticks over a span using the loaded beatmap.
     *
     * @param options A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @returns The timing ticks in the requested range
     */
    timingTicks(options: TimingTickSpanOptions): TimingTicksResult;
    /**
     * Generate timing ticks over a span using the loaded beatmap.
     *
     * @param options A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @returns The timing ticks in the requested range
     */
    timingTicks(...args: unknown[]): TimingTicksResult {
        const options: TimingTickSpanOptions =
            args.length === 1 && isTimingTickSpanOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ startTime: args[0], endTime: args[1], snapDivisor: args[2] } as TimingTickSpanOptions)
            : (() => {
                  throw new TypeError(`timingTicks: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.timingTicks(options));
    }

    /**
     * Return the runtime's single world, or null when no world has been created yet.
     *
     * @returns The runtime's world, or null
     */
    world(): OptionalWorldResult {
        return this.api.world();
    }
}
