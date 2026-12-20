import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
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
import { ActiveItemResultFromJSON } from '../../../../models/api/timeline/ActiveItemResult';
import { AudioDurationResultFromJSON } from '../../../../models/api/audio/AudioDurationResult';
import { BeatmapFromJSON } from '../../../../models/beatmap/Beatmap';
import { BeatmapCreateRequestToJSON } from '../../../../models/api/beatmap/BeatmapCreateRequest';
import { BeatmapNameRequestToJSON } from '../../../../models/api/beatmap/BeatmapNameRequest';
import { BeatmapsResultFromJSON } from '../../../../models/api/beatmap/BeatmapsResult';
import { BitmapInfoFromJSON } from '../../../../models/image/BitmapInfo';
import { BoolResultFromJSON } from '../../../../models/api/core/BoolResult';
import { Camera2dFromJSON } from '../../../../models/scene/Camera2d';
import { Camera3dFromJSON } from '../../../../models/scene/Camera3d';
import { ColorSamplingFromJSON } from '../../../../models/storyboard/ColorSampling';
import { CommandLoopFromJSON } from '../../../../models/storyboard/CommandLoop';
import { CommandLoopCreateRequestToJSON } from '../../../../models/api/storyboard/CommandLoopCreateRequest';
import { CommandOffsetFromJSON } from '../../../../models/storyboard/CommandOffset';
import { CommandOffsetCreateRequestToJSON } from '../../../../models/api/storyboard/CommandOffsetCreateRequest';
import { CommandSamplingFromJSON } from '../../../../models/storyboard/CommandSampling';
import { ControlPointFromJSON } from '../../../../models/beatmap/ControlPoint';
import { ControlPointCreateRequestToJSON } from '../../../../models/api/beatmap/ControlPointCreateRequest';
import { ControlPointsResultFromJSON } from '../../../../models/api/beatmap/ControlPointsResult';
import { EasingIntensityFromJSON } from '../../../../models/storyboard/EasingIntensity';
import { EasingIntensityCreateRequestToJSON } from '../../../../models/api/storyboard/EasingIntensityCreateRequest';
import { FadeSamplingFromJSON } from '../../../../models/storyboard/FadeSampling';
import { FftFrequencyRequestToJSON } from '../../../../models/api/audio/FftFrequencyRequest';
import { FftResultFromJSON } from '../../../../models/api/audio/FftResult';
import { GenerateFilterFromJSON } from '../../../../models/storyboard/GenerateFilter';
import { GenerateFilterCreateRequestToJSON } from '../../../../models/api/storyboard/GenerateFilterCreateRequest';
import { GenerateOptionsFromJSON } from '../../../../models/storyboard/GenerateOptions';
import { GenerateOptionsCreateRequestToJSON } from '../../../../models/api/storyboard/GenerateOptionsCreateRequest';
import { GeneratorAssignDifficultyRequestToJSON } from '../../../../models/api/storyboard/GeneratorAssignDifficultyRequest';
import { GeneratorAssignMapsetRequestToJSON } from '../../../../models/api/storyboard/GeneratorAssignMapsetRequest';
import { GeneratorCamera2dCreateRequestToJSON } from '../../../../models/api/storyboard/GeneratorCamera2dCreateRequest';
import { GeneratorCamera3dCreateRequestToJSON } from '../../../../models/api/storyboard/GeneratorCamera3dCreateRequest';
import { GeneratorContextInfoFromJSON } from '../../../../models/storyboard/GeneratorContextInfo';
import { GeneratorContextRequestToJSON } from '../../../../models/api/storyboard/GeneratorContextRequest';
import { GeneratorGenerateRequestToJSON } from '../../../../models/api/storyboard/GeneratorGenerateRequest';
import { GeneratorObjectRequestToJSON } from '../../../../models/api/storyboard/GeneratorObjectRequest';
import { GeneratorSelectDifficultyRequestToJSON } from '../../../../models/api/storyboard/GeneratorSelectDifficultyRequest';
import { GeneratorSelectMapsetRequestToJSON } from '../../../../models/api/storyboard/GeneratorSelectMapsetRequest';
import { GeneratorTimelineCreateRequestToJSON } from '../../../../models/api/storyboard/GeneratorTimelineCreateRequest';
import { GeneratorTimelineInfoRequestToJSON } from '../../../../models/api/storyboard/GeneratorTimelineInfoRequest';
import { GeneratorTimelineSelectRequestToJSON } from '../../../../models/api/storyboard/GeneratorTimelineSelectRequest';
import { GetFftRequestToJSON } from '../../../../models/api/audio/GetFftRequest';
import { HitObjectsResultFromJSON } from '../../../../models/api/beatmap/HitObjectsResult';
import { ImportOsbResultFromJSON } from '../../../../models/api/parsing/ImportOsbResult';
import { IntResultFromJSON } from '../../../../models/api/core/IntResult';
import { Layer2dFromJSON } from '../../../../models/storyboard/Layer2d';
import { Layer3dFromJSON } from '../../../../models/storyboard/Layer3d';
import { LayerHandleFromJSON } from '../../../../models/storyboard/LayerHandle';
import { LayerHandleRequestToJSON } from '../../../../models/api/storyboard/LayerHandleRequest';
import { LoadBeatmapResultFromJSON } from '../../../../models/api/beatmap/LoadBeatmapResult';
import { MoveSamplingFromJSON } from '../../../../models/storyboard/MoveSampling';
import { MoveXSamplingFromJSON } from '../../../../models/storyboard/MoveXSampling';
import { MoveYSamplingFromJSON } from '../../../../models/storyboard/MoveYSampling';
import { Node2dFromJSON } from '../../../../models/storyboard/Node2d';
import { Node2dCreateRequestToJSON } from '../../../../models/api/storyboard/Node2dCreateRequest';
import { Node3dFromJSON } from '../../../../models/storyboard/Node3d';
import { Node3dCreateRequestToJSON } from '../../../../models/api/storyboard/Node3dCreateRequest';
import { Object2dFromJSON } from '../../../../models/storyboard/Object2d';
import { Object3dFromJSON } from '../../../../models/storyboard/Object3d';
import { OkResultFromJSON } from '../../../../models/api/core/OkResult';
import { OptionalWorldResultFromJSON } from '../../../../models/api/scene/OptionalWorldResult';
import { PathRequestToJSON } from '../../../../models/api/curve/PathRequest';
import { RandomIntRequestToJSON } from '../../../../models/api/core/RandomIntRequest';
import { RandomRequestToJSON } from '../../../../models/api/core/RandomRequest';
import { RandomResultFromJSON } from '../../../../models/api/core/RandomResult';
import { RandomSeedRequestToJSON } from '../../../../models/api/core/RandomSeedRequest';
import { RotateSamplingFromJSON } from '../../../../models/storyboard/RotateSampling';
import { SamplingColorRequestToJSON } from '../../../../models/api/storyboard/SamplingColorRequest';
import { SamplingFadeRequestToJSON } from '../../../../models/api/storyboard/SamplingFadeRequest';
import { SamplingMoveRequestToJSON } from '../../../../models/api/storyboard/SamplingMoveRequest';
import { SamplingMoveXRequestToJSON } from '../../../../models/api/storyboard/SamplingMoveXRequest';
import { SamplingMoveYRequestToJSON } from '../../../../models/api/storyboard/SamplingMoveYRequest';
import { SamplingRequestToJSON } from '../../../../models/api/storyboard/SamplingRequest';
import { SamplingRotateRequestToJSON } from '../../../../models/api/storyboard/SamplingRotateRequest';
import { SamplingScaleRequestToJSON } from '../../../../models/api/storyboard/SamplingScaleRequest';
import { SamplingScaleVecRequestToJSON } from '../../../../models/api/storyboard/SamplingScaleVecRequest';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
import { ScaleSamplingFromJSON } from '../../../../models/storyboard/ScaleSampling';
import { ScaleVecSamplingFromJSON } from '../../../../models/storyboard/ScaleVecSampling';
import { SceneFromJSON } from '../../../../models/scene/Scene';
import { Scene2dFromJSON } from '../../../../models/scene/Scene2d';
import { Scene3dFromJSON } from '../../../../models/scene/Scene3d';
import { SceneCameraValueFromJSON } from '../../../../models/scene/SceneCameraValue';
import { SceneCreateRequestToJSON } from '../../../../models/api/scene/SceneCreateRequest';
import { SceneGenerateRequestToJSON } from '../../../../models/api/scene/SceneGenerateRequest';
import { SceneListResultFromJSON } from '../../../../models/api/scene/SceneListResult';
import { SeedResultFromJSON } from '../../../../models/api/core/SeedResult';
import { SpriteCountResultFromJSON } from '../../../../models/api/storyboard/SpriteCountResult';
import { StoryboardFromJSON } from '../../../../models/storyboard/Storyboard';
import { StringResultFromJSON } from '../../../../models/api/core/StringResult';
import { TextRequestToJSON } from '../../../../models/api/text/TextRequest';
import { TimelineContextFromJSON } from '../../../../models/timeline/TimelineContext';
import { TimelineContextInfoFromJSON } from '../../../../models/timeline/TimelineContextInfo';
import { TimeRequestToJSON } from '../../../../models/api/timeline/TimeRequest';
import { TimingPointsResultFromJSON } from '../../../../models/api/beatmap/TimingPointsResult';
import { TimingTickSpanRequestToJSON } from '../../../../models/api/beatmap/TimingTickSpanRequest';
import { TimingTicksResultFromJSON } from '../../../../models/api/beatmap/TimingTicksResult';
import { WorldFromJSON } from '../../../../models/scene/World';
import { WorldCreateRequestToJSON } from '../../../../models/api/scene/WorldCreateRequest';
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
    async activeContext(): Promise<TimelineContextInfo>;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     *
     * @returns The active timeline context information
     */
    async activeContext(time: number | null): Promise<TimelineContextInfo>;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     * @param options The remaining options (`timeline`).
     *
     * @returns The active timeline context information
     */
    async activeContext(time: number | null, options?: Omit<GeneratorTimelineInfoOptions, 'time'>): Promise<TimelineContextInfo>;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline context information
     */
    async activeContext(options: GeneratorTimelineInfoOptions): Promise<TimelineContextInfo>;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline context information
     */
    async activeContext(...args: unknown[]): Promise<TimelineContextInfo> {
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
        return this.api.activeContext(options);
    }

    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * Synchronous variant of `activeContext`.
     *
     * @returns The active timeline context information
     */
    activeContextSync(): TimelineContextInfo;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * Synchronous variant of `activeContext`.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     *
     * @returns The active timeline context information
     */
    activeContextSync(time: number | null): TimelineContextInfo;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * Synchronous variant of `activeContext`.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     * @param options The remaining options (`timeline`).
     *
     * @returns The active timeline context information
     */
    activeContextSync(time: number | null, options?: Omit<GeneratorTimelineInfoOptions, 'time'>): TimelineContextInfo;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * Synchronous variant of `activeContext`.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline context information
     */
    activeContextSync(options: GeneratorTimelineInfoOptions): TimelineContextInfo;
    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * Synchronous variant of `activeContext`.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline context information
     */
    activeContextSync(...args: unknown[]): TimelineContextInfo {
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
        return syncBridgeCall(this.configuration, 'Generator.activeContext', GeneratorTimelineInfoRequestToJSON(options), TimelineContextInfoFromJSON);
    }

    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @returns The active timeline selection
     */
    async activeTimeline(): Promise<ActiveItemResult>;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     *
     * @returns The active timeline selection
     */
    async activeTimeline(time: number | null): Promise<ActiveItemResult>;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     * @param options The remaining options (`timeline`).
     *
     * @returns The active timeline selection
     */
    async activeTimeline(time: number | null, options?: Omit<GeneratorTimelineInfoOptions, 'time'>): Promise<ActiveItemResult>;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline selection
     */
    async activeTimeline(options: GeneratorTimelineInfoOptions): Promise<ActiveItemResult>;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline selection
     */
    async activeTimeline(...args: unknown[]): Promise<ActiveItemResult> {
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
        return this.api.activeTimeline(options);
    }

    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * Synchronous variant of `activeTimeline`.
     *
     * @returns The active timeline selection
     */
    activeTimelineSync(): ActiveItemResult;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * Synchronous variant of `activeTimeline`.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     *
     * @returns The active timeline selection
     */
    activeTimelineSync(time: number | null): ActiveItemResult;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * Synchronous variant of `activeTimeline`.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     * @param options The remaining options (`timeline`).
     *
     * @returns The active timeline selection
     */
    activeTimelineSync(time: number | null, options?: Omit<GeneratorTimelineInfoOptions, 'time'>): ActiveItemResult;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * Synchronous variant of `activeTimeline`.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline selection
     */
    activeTimelineSync(options: GeneratorTimelineInfoOptions): ActiveItemResult;
    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * Synchronous variant of `activeTimeline`.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @returns The active timeline selection
     */
    activeTimelineSync(...args: unknown[]): ActiveItemResult {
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
        return syncBridgeCall(this.configuration, 'Generator.activeTimeline', GeneratorTimelineInfoRequestToJSON(options), ActiveItemResultFromJSON);
    }

    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * @param path The input file path.
     *
     * @returns The dependency was registered for host watching
     */
    async addDependency(path: string): Promise<void>;
    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The dependency was registered for host watching
     */
    async addDependency(options: PathOptions): Promise<void>;
    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The dependency was registered for host watching
     */
    async addDependency(...args: unknown[]): Promise<void> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`addDependency: unsupported arguments`);
              })();
        await this.api.addDependency(options);
    }

    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * Synchronous variant of `addDependency`.
     *
     * @param path The input file path.
     *
     * @returns The dependency was registered for host watching
     */
    addDependencySync(path: string): void;
    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * Synchronous variant of `addDependency`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The dependency was registered for host watching
     */
    addDependencySync(options: PathOptions): void;
    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * Synchronous variant of `addDependency`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The dependency was registered for host watching
     */
    addDependencySync(...args: unknown[]): void {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`addDependency: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Generator.addDependency', PathRequestToJSON(options), OkResultFromJSON);
    }

    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * @returns The post-process was applied
     */
    async applyGenerate(): Promise<void>;
    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * @param options The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.
     *
     * @returns The post-process was applied
     */
    async applyGenerate(options: GenerateOptions | null): Promise<void>;
    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The post-process was applied
     */
    async applyGenerate(options: GeneratorGenerateOptions): Promise<void>;
    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The post-process was applied
     */
    async applyGenerate(...args: unknown[]): Promise<void> {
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
        await this.api.applyGenerate(options);
    }

    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * Synchronous variant of `applyGenerate`.
     *
     * @returns The post-process was applied
     */
    applyGenerateSync(): void;
    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * Synchronous variant of `applyGenerate`.
     *
     * @param options The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.
     *
     * @returns The post-process was applied
     */
    applyGenerateSync(options: GenerateOptions | null): void;
    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * Synchronous variant of `applyGenerate`.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The post-process was applied
     */
    applyGenerateSync(options: GeneratorGenerateOptions): void;
    /**
     * Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
     *
     * Synchronous variant of `applyGenerate`.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The post-process was applied
     */
    applyGenerateSync(...args: unknown[]): void {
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
        syncBridgeCall(this.configuration, 'Generator.applyGenerate', GeneratorGenerateRequestToJSON(options), OkResultFromJSON);
    }

    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     *
     * @returns The updated timeline context information
     */
    async assignDifficulty(beatmap: BeatmapModel): Promise<TimelineContextInfo>;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     * @param options The remaining options (`mapset`, `select`, `timeline`).
     *
     * @returns The updated timeline context information
     */
    async assignDifficulty(beatmap: BeatmapModel, options?: Omit<GeneratorAssignDifficultyOptions, 'beatmap'>): Promise<TimelineContextInfo>;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param options A generator runtime difficulty assignment request.
     *
     * @returns The updated timeline context information
     */
    async assignDifficulty(options: GeneratorAssignDifficultyOptions): Promise<TimelineContextInfo>;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param options A generator runtime difficulty assignment request.
     *
     * @returns The updated timeline context information
     */
    async assignDifficulty(...args: unknown[]): Promise<TimelineContextInfo> {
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
        return this.api.assignDifficulty(options);
    }

    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * Synchronous variant of `assignDifficulty`.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     *
     * @returns The updated timeline context information
     */
    assignDifficultySync(beatmap: BeatmapModel): TimelineContextInfo;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * Synchronous variant of `assignDifficulty`.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     * @param options The remaining options (`mapset`, `select`, `timeline`).
     *
     * @returns The updated timeline context information
     */
    assignDifficultySync(beatmap: BeatmapModel, options?: Omit<GeneratorAssignDifficultyOptions, 'beatmap'>): TimelineContextInfo;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * Synchronous variant of `assignDifficulty`.
     *
     * @param options A generator runtime difficulty assignment request.
     *
     * @returns The updated timeline context information
     */
    assignDifficultySync(options: GeneratorAssignDifficultyOptions): TimelineContextInfo;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * Synchronous variant of `assignDifficulty`.
     *
     * @param options A generator runtime difficulty assignment request.
     *
     * @returns The updated timeline context information
     */
    assignDifficultySync(...args: unknown[]): TimelineContextInfo {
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
        return syncBridgeCall(this.configuration, 'Generator.assignDifficulty', GeneratorAssignDifficultyRequestToJSON(options), TimelineContextInfoFromJSON);
    }

    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param mapset The mapset to assign.
     *
     * @returns The updated timeline context information
     */
    async assignMapset(mapset: Mapset): Promise<TimelineContextInfo>;
    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param mapset The mapset to assign.
     * @param options The remaining options (`select`, `timeline`).
     *
     * @returns The updated timeline context information
     */
    async assignMapset(mapset: Mapset, options?: Omit<GeneratorAssignMapsetOptions, 'mapset'>): Promise<TimelineContextInfo>;
    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param options A generator runtime mapset assignment request.
     *
     * @returns The updated timeline context information
     */
    async assignMapset(options: GeneratorAssignMapsetOptions): Promise<TimelineContextInfo>;
    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param options A generator runtime mapset assignment request.
     *
     * @returns The updated timeline context information
     */
    async assignMapset(...args: unknown[]): Promise<TimelineContextInfo> {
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
        return this.api.assignMapset(options);
    }

    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * Synchronous variant of `assignMapset`.
     *
     * @param mapset The mapset to assign.
     *
     * @returns The updated timeline context information
     */
    assignMapsetSync(mapset: Mapset): TimelineContextInfo;
    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * Synchronous variant of `assignMapset`.
     *
     * @param mapset The mapset to assign.
     * @param options The remaining options (`select`, `timeline`).
     *
     * @returns The updated timeline context information
     */
    assignMapsetSync(mapset: Mapset, options?: Omit<GeneratorAssignMapsetOptions, 'mapset'>): TimelineContextInfo;
    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * Synchronous variant of `assignMapset`.
     *
     * @param options A generator runtime mapset assignment request.
     *
     * @returns The updated timeline context information
     */
    assignMapsetSync(options: GeneratorAssignMapsetOptions): TimelineContextInfo;
    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * Synchronous variant of `assignMapset`.
     *
     * @param options A generator runtime mapset assignment request.
     *
     * @returns The updated timeline context information
     */
    assignMapsetSync(...args: unknown[]): TimelineContextInfo {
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
        return syncBridgeCall(this.configuration, 'Generator.assignMapset', GeneratorAssignMapsetRequestToJSON(options), TimelineContextInfoFromJSON);
    }

    /**
     * Return the duration of the runtime's loaded audio in milliseconds.
     *
     * @returns The loaded audio duration in milliseconds
     */
    async audioDuration(): Promise<number> {
        return (await this.api.audioDuration()).audioDuration;
    }

    /**
     * Return the duration of the runtime's loaded audio in milliseconds.
     *
     * Synchronous variant of `audioDuration`.
     *
     * @returns The loaded audio duration in milliseconds
     */
    audioDurationSync(): number {
        return (syncBridgeCall(this.configuration, 'Generator.audioDuration', {}, AudioDurationResultFromJSON)).audioDuration;
    }

    /**
     * Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active beatmap beat duration at the queried time
     */
    async beatDurationAt(time: number): Promise<number>;
    /**
     * Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
     *
     * @param options A time query.
     *
     * @returns The active beatmap beat duration at the queried time
     */
    async beatDurationAt(options: TimeOptions): Promise<number>;
    /**
     * Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
     *
     * @param options A time query.
     *
     * @returns The active beatmap beat duration at the queried time
     */
    async beatDurationAt(...args: unknown[]): Promise<number> {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`beatDurationAt: unsupported arguments`);
              })();
        return (await this.api.beatDurationAt(options)).value;
    }

    /**
     * Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
     *
     * Synchronous variant of `beatDurationAt`.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active beatmap beat duration at the queried time
     */
    beatDurationAtSync(time: number): number;
    /**
     * Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
     *
     * Synchronous variant of `beatDurationAt`.
     *
     * @param options A time query.
     *
     * @returns The active beatmap beat duration at the queried time
     */
    beatDurationAtSync(options: TimeOptions): number;
    /**
     * Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
     *
     * Synchronous variant of `beatDurationAt`.
     *
     * @param options A time query.
     *
     * @returns The active beatmap beat duration at the queried time
     */
    beatDurationAtSync(...args: unknown[]): number {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`beatDurationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Generator.beatDurationAt', TimeRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the currently selected beatmap, or null when none is loaded.
     *
     * @returns The loaded beatmap, or null
     */
    async beatmap(): Promise<BeatmapModel> {
        return this.api.beatmap();
    }

    /**
     * Return the currently selected beatmap, or null when none is loaded.
     *
     * Synchronous variant of `beatmap`.
     *
     * @returns The loaded beatmap, or null
     */
    beatmapSync(): BeatmapModel {
        return syncBridgeCall(this.configuration, 'Generator.beatmap', {}, BeatmapFromJSON);
    }

    /**
     * Return the number of beatmaps loaded into the generator context.
     *
     * @returns The number of loaded beatmaps
     */
    async beatmapCount(): Promise<number> {
        return (await this.api.beatmapCount()).value;
    }

    /**
     * Return the number of beatmaps loaded into the generator context.
     *
     * Synchronous variant of `beatmapCount`.
     *
     * @returns The number of loaded beatmaps
     */
    beatmapCountSync(): number {
        return (syncBridgeCall(this.configuration, 'Generator.beatmapCount', {}, ScalarResultFromJSON)).value;
    }

    /**
     * Return every beatmap loaded into the generator context.
     *
     * @returns The loaded beatmaps
     */
    async beatmaps(): Promise<BeatmapsResult> {
        return this.api.beatmaps();
    }

    /**
     * Return every beatmap loaded into the generator context.
     *
     * Synchronous variant of `beatmaps`.
     *
     * @returns The loaded beatmaps
     */
    beatmapsSync(): BeatmapsResult {
        return syncBridgeCall(this.configuration, 'Generator.beatmaps', {}, BeatmapsResultFromJSON);
    }

    /**
     * Snapshot the current storyboard so later changes can be rolled back.
     *
     * @returns The storyboard snapshot was recorded for rollback
     */
    async beginTransaction(): Promise<void> {
        await this.api.beginTransaction();
    }

    /**
     * Snapshot the current storyboard so later changes can be rolled back.
     *
     * Synchronous variant of `beginTransaction`.
     *
     * @returns The storyboard snapshot was recorded for rollback
     */
    beginTransactionSync(): void {
        syncBridgeCall(this.configuration, 'Generator.beginTransaction', {}, OkResultFromJSON);
    }

    /**
     * Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active beatmap BPM at the queried time
     */
    async bpmAt(time: number): Promise<number>;
    /**
     * Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
     *
     * @param options A time query.
     *
     * @returns The active beatmap BPM at the queried time
     */
    async bpmAt(options: TimeOptions): Promise<number>;
    /**
     * Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
     *
     * @param options A time query.
     *
     * @returns The active beatmap BPM at the queried time
     */
    async bpmAt(...args: unknown[]): Promise<number> {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`bpmAt: unsupported arguments`);
              })();
        return (await this.api.bpmAt(options)).value;
    }

    /**
     * Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
     *
     * Synchronous variant of `bpmAt`.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active beatmap BPM at the queried time
     */
    bpmAtSync(time: number): number;
    /**
     * Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
     *
     * Synchronous variant of `bpmAt`.
     *
     * @param options A time query.
     *
     * @returns The active beatmap BPM at the queried time
     */
    bpmAtSync(options: TimeOptions): number;
    /**
     * Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
     *
     * Synchronous variant of `bpmAt`.
     *
     * @param options A time query.
     *
     * @returns The active beatmap BPM at the queried time
     */
    bpmAtSync(...args: unknown[]): number {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`bpmAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Generator.bpmAt', TimeRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Accept the most recent transaction snapshot and keep its changes.
     *
     * @returns Whether a transaction was committed
     */
    async commitTransaction(): Promise<boolean> {
        return (await this.api.commitTransaction()).value;
    }

    /**
     * Accept the most recent transaction snapshot and keep its changes.
     *
     * Synchronous variant of `commitTransaction`.
     *
     * @returns Whether a transaction was committed
     */
    commitTransactionSync(): boolean {
        return (syncBridgeCall(this.configuration, 'Generator.commitTransaction', {}, BoolResultFromJSON)).value;
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param options The remaining options (`filesystem`, `height`, `mapsetPath`, `multithreaded`, `name`, `projectPath`, `randomSeed`, `storyboardFolder`, `width`).
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, options?: Omit<GeneratorContextOptions, 'baseName'>): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param options Configure generator context paths and metadata.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(options: GeneratorContextOptions): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param options Configure generator context paths and metadata.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(...args: unknown[]): Promise<GeneratorContextInfo> {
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
        return this.api.configureContext(options as unknown as Parameters<GeneratorAPI['configureContext']>[0]);
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * Synchronous variant of `configureContext`.
     *
     * @returns The updated generator context metadata
     */
    configureContextSync(): GeneratorContextInfo;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * Synchronous variant of `configureContext`.
     *
     * @param baseName The script base identifier.
     *
     * @returns The updated generator context metadata
     */
    configureContextSync(baseName: string | null): GeneratorContextInfo;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * Synchronous variant of `configureContext`.
     *
     * @param baseName The script base identifier.
     * @param options The remaining options (`filesystem`, `height`, `mapsetPath`, `multithreaded`, `name`, `projectPath`, `randomSeed`, `storyboardFolder`, `width`).
     *
     * @returns The updated generator context metadata
     */
    configureContextSync(baseName: string | null, options?: Omit<GeneratorContextOptions, 'baseName'>): GeneratorContextInfo;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * Synchronous variant of `configureContext`.
     *
     * @param options Configure generator context paths and metadata.
     *
     * @returns The updated generator context metadata
     */
    configureContextSync(options: GeneratorContextOptions): GeneratorContextInfo;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * Synchronous variant of `configureContext`.
     *
     * @param options Configure generator context paths and metadata.
     *
     * @returns The updated generator context metadata
     */
    configureContextSync(...args: unknown[]): GeneratorContextInfo {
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
        return syncBridgeCall(this.configuration, 'Generator.configureContext', GeneratorContextRequestToJSON(options as unknown as Parameters<GeneratorAPI['configureContext']>[0]), GeneratorContextInfoFromJSON);
    }

    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @returns The configured command sampling
     */
    async configureSampling(): Promise<CommandSampling>;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @param algorithm The default reduction algorithm for every kind.
     *
     * @returns The configured command sampling
     */
    async configureSampling(algorithm: SamplingAlgorithm | null): Promise<CommandSampling>;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     *
     * @returns The configured command sampling
     */
    async configureSampling(algorithm: SamplingAlgorithm | null, timeStep: number | null): Promise<CommandSampling>;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     * @param options The remaining options (`color`, `decimals`, `easingBake`, `endThreshold`, `fade`, `move`, `moveX`, `moveY`, `rotate`, `sampling`, `scale`, `scaleVec`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    async configureSampling(algorithm: SamplingAlgorithm | null, timeStep: number | null, options?: Omit<SamplingOptions, 'algorithm' | 'timeStep'>): Promise<CommandSampling>;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The configured command sampling
     */
    async configureSampling(options: SamplingOptions): Promise<CommandSampling>;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The configured command sampling
     */
    async configureSampling(...args: unknown[]): Promise<CommandSampling> {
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
        return this.api.configureSampling(options);
    }

    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * Synchronous variant of `configureSampling`.
     *
     * @returns The configured command sampling
     */
    configureSamplingSync(): CommandSampling;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * Synchronous variant of `configureSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     *
     * @returns The configured command sampling
     */
    configureSamplingSync(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * Synchronous variant of `configureSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     *
     * @returns The configured command sampling
     */
    configureSamplingSync(algorithm: SamplingAlgorithm | null, timeStep: number | null): CommandSampling;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * Synchronous variant of `configureSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     * @param options The remaining options (`color`, `decimals`, `easingBake`, `endThreshold`, `fade`, `move`, `moveX`, `moveY`, `rotate`, `sampling`, `scale`, `scaleVec`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingSync(algorithm: SamplingAlgorithm | null, timeStep: number | null, options?: Omit<SamplingOptions, 'algorithm' | 'timeStep'>): CommandSampling;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * Synchronous variant of `configureSampling`.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The configured command sampling
     */
    configureSamplingSync(options: SamplingOptions): CommandSampling;
    /**
     * Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
     *
     * Synchronous variant of `configureSampling`.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The configured command sampling
     */
    configureSamplingSync(...args: unknown[]): CommandSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.configureSampling', SamplingRequestToJSON(options), CommandSamplingFromJSON);
    }

    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    async configureSamplingColor(): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    async configureSamplingColor(algorithm: SamplingAlgorithm | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    async configureSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    async configureSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<CommandSampling>;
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
    async configureSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingColorOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingColor(options: SamplingColorOptions): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingColor(...args: unknown[]): Promise<CommandSampling> {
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
        return this.api.configureSamplingColor(options);
    }

    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingColor`.
     *
     * @returns The configured command sampling
     */
    configureSamplingColorSync(): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingColor`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingColorSync(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingColor`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingColorSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingColor`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingColorSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingColor`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingColorSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingColorOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingColor`.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingColorSync(options: SamplingColorOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingColor`.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingColorSync(...args: unknown[]): CommandSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.configureSamplingColor', SamplingColorRequestToJSON(options), CommandSamplingFromJSON);
    }

    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    async configureSamplingFade(): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    async configureSamplingFade(algorithm: SamplingAlgorithm | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    async configureSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    async configureSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<CommandSampling>;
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
    async configureSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingFadeOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingFade(options: SamplingFadeOptions): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingFade(...args: unknown[]): Promise<CommandSampling> {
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
        return this.api.configureSamplingFade(options);
    }

    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingFade`.
     *
     * @returns The configured command sampling
     */
    configureSamplingFadeSync(): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingFade`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingFadeSync(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingFade`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingFadeSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingFade`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingFadeSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingFade`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingFadeSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingFadeOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingFade`.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingFadeSync(options: SamplingFadeOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingFade`.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingFadeSync(...args: unknown[]): CommandSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.configureSamplingFade', SamplingFadeRequestToJSON(options), CommandSamplingFromJSON);
    }

    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMove(): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMove(algorithm: SamplingAlgorithm | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<CommandSampling>;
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
    async configureSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMove(options: SamplingMoveOptions): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMove(...args: unknown[]): Promise<CommandSampling> {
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
        return this.api.configureSamplingMove(options);
    }

    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMove`.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveSync(): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMove`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveSync(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMove`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMove`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMove`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMove`.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveSync(options: SamplingMoveOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMove`.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveSync(...args: unknown[]): CommandSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.configureSamplingMove', SamplingMoveRequestToJSON(options), CommandSamplingFromJSON);
    }

    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveX(): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveX(algorithm: SamplingAlgorithm | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<CommandSampling>;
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
    async configureSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveXOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveX(options: SamplingMoveXOptions): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveX(...args: unknown[]): Promise<CommandSampling> {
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
        return this.api.configureSamplingMoveX(options);
    }

    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveX`.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveXSync(): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveX`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveXSync(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveX`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveXSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveX`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveXSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveX`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveXSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveXOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveX`.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveXSync(options: SamplingMoveXOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveX`.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveXSync(...args: unknown[]): CommandSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.configureSamplingMoveX', SamplingMoveXRequestToJSON(options), CommandSamplingFromJSON);
    }

    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveY(): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveY(algorithm: SamplingAlgorithm | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<CommandSampling>;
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
    async configureSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveYOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveY(options: SamplingMoveYOptions): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingMoveY(...args: unknown[]): Promise<CommandSampling> {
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
        return this.api.configureSamplingMoveY(options);
    }

    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveY`.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveYSync(): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveY`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveYSync(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveY`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveYSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveY`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveYSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveY`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveYSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveYOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveY`.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveYSync(options: SamplingMoveYOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingMoveY`.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingMoveYSync(...args: unknown[]): CommandSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.configureSamplingMoveY', SamplingMoveYRequestToJSON(options), CommandSamplingFromJSON);
    }

    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    async configureSamplingRotate(): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    async configureSamplingRotate(algorithm: SamplingAlgorithm | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    async configureSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    async configureSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<CommandSampling>;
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
    async configureSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingRotateOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingRotate(options: SamplingRotateOptions): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingRotate(...args: unknown[]): Promise<CommandSampling> {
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
        return this.api.configureSamplingRotate(options);
    }

    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingRotate`.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotateSync(): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingRotate`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotateSync(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingRotate`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotateSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingRotate`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotateSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingRotate`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingRotateSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingRotateOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingRotate`.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotateSync(options: SamplingRotateOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingRotate`.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingRotateSync(...args: unknown[]): CommandSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.configureSamplingRotate', SamplingRotateRequestToJSON(options), CommandSamplingFromJSON);
    }

    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScale(): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScale(algorithm: SamplingAlgorithm | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<CommandSampling>;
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
    async configureSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScale(options: SamplingScaleOptions): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScale(...args: unknown[]): Promise<CommandSampling> {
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
        return this.api.configureSamplingScale(options);
    }

    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScale`.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleSync(): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScale`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleSync(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScale`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScale`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScale`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScale`.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleSync(options: SamplingScaleOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScale`.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleSync(...args: unknown[]): CommandSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.configureSamplingScale', SamplingScaleRequestToJSON(options), CommandSamplingFromJSON);
    }

    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScaleVec(): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScaleVec(algorithm: SamplingAlgorithm | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<CommandSampling>;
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
    async configureSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleVecOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScaleVec(options: SamplingScaleVecOptions): Promise<CommandSampling>;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The configured command sampling
     */
    async configureSamplingScaleVec(...args: unknown[]): Promise<CommandSampling> {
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
        return this.api.configureSamplingScaleVec(options);
    }

    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScaleVec`.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVecSync(): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScaleVec`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVecSync(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScaleVec`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVecSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScaleVec`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVecSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScaleVec`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVecSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleVecOptions, 'algorithm' | 'tolerance' | 'timeStep'>): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScaleVec`.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVecSync(options: SamplingScaleVecOptions): CommandSampling;
    /**
     * Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
     *
     * Synchronous variant of `configureSamplingScaleVec`.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The configured command sampling
     */
    configureSamplingScaleVecSync(...args: unknown[]): CommandSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.configureSamplingScaleVec', SamplingScaleVecRequestToJSON(options), CommandSamplingFromJSON);
    }

    /**
     * Return the generator context metadata, log and tracked dependencies.
     *
     * @returns The generator context metadata
     */
    async contextInfo(): Promise<GeneratorContextInfo> {
        return this.api.contextInfo();
    }

    /**
     * Return the generator context metadata, log and tracked dependencies.
     *
     * Synchronous variant of `contextInfo`.
     *
     * @returns The generator context metadata
     */
    contextInfoSync(): GeneratorContextInfo {
        return syncBridgeCall(this.configuration, 'Generator.contextInfo', {}, GeneratorContextInfoFromJSON);
    }

    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active control point, or null
     */
    async controlPointAt(time: number): Promise<ControlPointModel>;
    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active control point, or null
     */
    async controlPointAt(options: TimeOptions): Promise<ControlPointModel>;
    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active control point, or null
     */
    async controlPointAt(...args: unknown[]): Promise<ControlPointModel> {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`controlPointAt: unsupported arguments`);
              })();
        return this.api.controlPointAt(options);
    }

    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * Synchronous variant of `controlPointAt`.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active control point, or null
     */
    controlPointAtSync(time: number): ControlPointModel;
    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * Synchronous variant of `controlPointAt`.
     *
     * @param options A time query.
     *
     * @returns The active control point, or null
     */
    controlPointAtSync(options: TimeOptions): ControlPointModel;
    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * Synchronous variant of `controlPointAt`.
     *
     * @param options A time query.
     *
     * @returns The active control point, or null
     */
    controlPointAtSync(...args: unknown[]): ControlPointModel {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`controlPointAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Generator.controlPointAt', TimeRequestToJSON(options), ControlPointFromJSON);
    }

    /**
     * Return all control points from the loaded beatmap.
     *
     * @returns The active beatmap's control points
     */
    async controlPoints(): Promise<ControlPointsResult> {
        return this.api.controlPoints();
    }

    /**
     * Return all control points from the loaded beatmap.
     *
     * Synchronous variant of `controlPoints`.
     *
     * @returns The active beatmap's control points
     */
    controlPointsSync(): ControlPointsResult {
        return syncBridgeCall(this.configuration, 'Generator.controlPoints', {}, ControlPointsResultFromJSON);
    }

    /**
     * Create an audio client bound to this generator's runtime.
     *
     * @returns The audio client is ready
     */
    async createAudio(): Promise<Audio> {
        await this.api.createAudio();
        return this.createAudioClient();
    }

    /**
     * Create an audio client bound to this generator's runtime.
     *
     * Synchronous variant of `createAudio`.
     *
     * @returns The audio client is ready
     */
    createAudioSync(): Audio {
        syncBridgeCall(this.configuration, 'Generator.createAudio', {}, OkResultFromJSON);
        return this.createAudioClient();
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param options The remaining options (`artist`, `artistUnicode`, `audioFilename`, `audioLeadIn`, `backgroundPath`, `beatmapSetId`, `bookmarks`, `breaks`, `circleSize`, `comboColors`, `creator`, `formatVersion`, `hitObjects`, `hpDrainRate`, `id`, `mode`, `overallDifficulty`, `previewTime`, `sliderMultiplier`, `sliderTickRate`, `source`, `stackLeniency`, `tags`, `timingPoints`, `title`, `titleUnicode`, `version`).
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, options?: Omit<BeatmapCreateOptions, 'approachRate'>): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param options A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(options: BeatmapCreateOptions): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param options A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(...args: unknown[]): Promise<Beatmap> {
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
        const value = await this.api.createBeatmap(options);
        return this.createValueClient('Beatmap', value) as Beatmap;
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * Synchronous variant of `createBeatmap`.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    createBeatmapSync(): Beatmap;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * Synchronous variant of `createBeatmap`.
     *
     * @param approachRate Approach rate.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    createBeatmapSync(approachRate: number): Beatmap;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * Synchronous variant of `createBeatmap`.
     *
     * @param approachRate Approach rate.
     * @param options The remaining options (`artist`, `artistUnicode`, `audioFilename`, `audioLeadIn`, `backgroundPath`, `beatmapSetId`, `bookmarks`, `breaks`, `circleSize`, `comboColors`, `creator`, `formatVersion`, `hitObjects`, `hpDrainRate`, `id`, `mode`, `overallDifficulty`, `previewTime`, `sliderMultiplier`, `sliderTickRate`, `source`, `stackLeniency`, `tags`, `timingPoints`, `title`, `titleUnicode`, `version`).
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    createBeatmapSync(approachRate: number, options?: Omit<BeatmapCreateOptions, 'approachRate'>): Beatmap;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * Synchronous variant of `createBeatmap`.
     *
     * @param options A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    createBeatmapSync(options: BeatmapCreateOptions): Beatmap;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * Synchronous variant of `createBeatmap`.
     *
     * @param options A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    createBeatmapSync(...args: unknown[]): Beatmap {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createBeatmap', BeatmapCreateRequestToJSON(options), BeatmapFromJSON);
        return this.createValueClient('Beatmap', value) as Beatmap;
    }

    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @returns A new 2D camera value
     */
    async createCamera2d(): Promise<Camera2d>;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     *
     * @returns A new 2D camera value
     */
    async createCamera2d(index: number | null): Promise<Camera2d>;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`name`).
     *
     * @returns A new 2D camera value
     */
    async createCamera2d(index: number | null, options?: Omit<GeneratorCamera2dCreateOptions, 'index'>): Promise<Camera2d>;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @param options Create a 2D camera value for a generator runtime.
     *
     * @returns A new 2D camera value
     */
    async createCamera2d(options: GeneratorCamera2dCreateOptions): Promise<Camera2d>;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @param options Create a 2D camera value for a generator runtime.
     *
     * @returns A new 2D camera value
     */
    async createCamera2d(...args: unknown[]): Promise<Camera2d> {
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
        const value = await this.api.createCamera2d(options);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Create an empty 2D camera value for use in a world.
     *
     * Synchronous variant of `createCamera2d`.
     *
     * @returns A new 2D camera value
     */
    createCamera2dSync(): Camera2d;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * Synchronous variant of `createCamera2d`.
     *
     * @param index An optional camera selection index.
     *
     * @returns A new 2D camera value
     */
    createCamera2dSync(index: number | null): Camera2d;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * Synchronous variant of `createCamera2d`.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`name`).
     *
     * @returns A new 2D camera value
     */
    createCamera2dSync(index: number | null, options?: Omit<GeneratorCamera2dCreateOptions, 'index'>): Camera2d;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * Synchronous variant of `createCamera2d`.
     *
     * @param options Create a 2D camera value for a generator runtime.
     *
     * @returns A new 2D camera value
     */
    createCamera2dSync(options: GeneratorCamera2dCreateOptions): Camera2d;
    /**
     * Create an empty 2D camera value for use in a world.
     *
     * Synchronous variant of `createCamera2d`.
     *
     * @param options Create a 2D camera value for a generator runtime.
     *
     * @returns A new 2D camera value
     */
    createCamera2dSync(...args: unknown[]): Camera2d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createCamera2d', GeneratorCamera2dCreateRequestToJSON(options), Camera2dFromJSON);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @returns A new 3D camera value
     */
    async createCamera3d(): Promise<Camera3d>;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     *
     * @returns A new 3D camera value
     */
    async createCamera3d(index: number | null): Promise<Camera3d>;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`kind`, `name`).
     *
     * @returns A new 3D camera value
     */
    async createCamera3d(index: number | null, options?: Omit<GeneratorCamera3dCreateOptions, 'index'>): Promise<Camera3d>;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param options Create a 3D camera value for a generator runtime.
     *
     * @returns A new 3D camera value
     */
    async createCamera3d(options: GeneratorCamera3dCreateOptions): Promise<Camera3d>;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param options Create a 3D camera value for a generator runtime.
     *
     * @returns A new 3D camera value
     */
    async createCamera3d(...args: unknown[]): Promise<Camera3d> {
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
        const value = await this.api.createCamera3d(options);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Create an empty 3D camera value for use in a world.
     *
     * Synchronous variant of `createCamera3d`.
     *
     * @returns A new 3D camera value
     */
    createCamera3dSync(): Camera3d;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * Synchronous variant of `createCamera3d`.
     *
     * @param index An optional camera selection index.
     *
     * @returns A new 3D camera value
     */
    createCamera3dSync(index: number | null): Camera3d;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * Synchronous variant of `createCamera3d`.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`kind`, `name`).
     *
     * @returns A new 3D camera value
     */
    createCamera3dSync(index: number | null, options?: Omit<GeneratorCamera3dCreateOptions, 'index'>): Camera3d;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * Synchronous variant of `createCamera3d`.
     *
     * @param options Create a 3D camera value for a generator runtime.
     *
     * @returns A new 3D camera value
     */
    createCamera3dSync(options: GeneratorCamera3dCreateOptions): Camera3d;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * Synchronous variant of `createCamera3d`.
     *
     * @param options Create a 3D camera value for a generator runtime.
     *
     * @returns A new 3D camera value
     */
    createCamera3dSync(...args: unknown[]): Camera3d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createCamera3d', GeneratorCamera3dCreateRequestToJSON(options), Camera3dFromJSON);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * @param count How many times the loop repeats.
     *
     * @returns The command loop
     */
    async createCommandLoop(count: number): Promise<CommandLoop>;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * @param count How many times the loop repeats.
     * @param startTime The loop start time in milliseconds (default: the first wrapped command).
     *
     * @returns The command loop
     */
    async createCommandLoop(count: number, startTime: number | null): Promise<CommandLoop>;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * @param count How many times the loop repeats.
     * @param startTime The loop start time in milliseconds (default: the first wrapped command).
     * @param kinds The command kinds to wrap (default: every top-level command).
     *
     * @returns The command loop
     */
    async createCommandLoop(count: number, startTime: number | null, kinds: StoryboardCommandKind[]): Promise<CommandLoop>;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * @param options `Generator.createCommandLoop`: build a command loop.
     *
     * @returns The command loop
     */
    async createCommandLoop(options: CommandLoopCreateOptions): Promise<CommandLoop>;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * @param options `Generator.createCommandLoop`: build a command loop.
     *
     * @returns The command loop
     */
    async createCommandLoop(...args: unknown[]): Promise<CommandLoop> {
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
        return this.api.createCommandLoop(options);
    }

    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * Synchronous variant of `createCommandLoop`.
     *
     * @param count How many times the loop repeats.
     *
     * @returns The command loop
     */
    createCommandLoopSync(count: number): CommandLoop;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * Synchronous variant of `createCommandLoop`.
     *
     * @param count How many times the loop repeats.
     * @param startTime The loop start time in milliseconds (default: the first wrapped command).
     *
     * @returns The command loop
     */
    createCommandLoopSync(count: number, startTime: number | null): CommandLoop;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * Synchronous variant of `createCommandLoop`.
     *
     * @param count How many times the loop repeats.
     * @param startTime The loop start time in milliseconds (default: the first wrapped command).
     * @param kinds The command kinds to wrap (default: every top-level command).
     *
     * @returns The command loop
     */
    createCommandLoopSync(count: number, startTime: number | null, kinds: StoryboardCommandKind[]): CommandLoop;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * Synchronous variant of `createCommandLoop`.
     *
     * @param options `Generator.createCommandLoop`: build a command loop.
     *
     * @returns The command loop
     */
    createCommandLoopSync(options: CommandLoopCreateOptions): CommandLoop;
    /**
     * Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
     *
     * Synchronous variant of `createCommandLoop`.
     *
     * @param options `Generator.createCommandLoop`: build a command loop.
     *
     * @returns The command loop
     */
    createCommandLoopSync(...args: unknown[]): CommandLoop {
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
        return syncBridgeCall(this.configuration, 'Generator.createCommandLoop', CommandLoopCreateRequestToJSON(options), CommandLoopFromJSON);
    }

    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * @param offset The offset in milliseconds.
     *
     * @returns The command offset
     */
    async createCommandOffset(offset: number): Promise<CommandOffset>;
    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * @param offset The offset in milliseconds.
     * @param kinds The command kinds to shift (default: every command).
     *
     * @returns The command offset
     */
    async createCommandOffset(offset: number, kinds: StoryboardCommandKind[]): Promise<CommandOffset>;
    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * @param options `Generator.createCommandOffset`: build a command time offset.
     *
     * @returns The command offset
     */
    async createCommandOffset(options: CommandOffsetCreateOptions): Promise<CommandOffset>;
    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * @param options `Generator.createCommandOffset`: build a command time offset.
     *
     * @returns The command offset
     */
    async createCommandOffset(...args: unknown[]): Promise<CommandOffset> {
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
        return this.api.createCommandOffset(options);
    }

    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * Synchronous variant of `createCommandOffset`.
     *
     * @param offset The offset in milliseconds.
     *
     * @returns The command offset
     */
    createCommandOffsetSync(offset: number): CommandOffset;
    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * Synchronous variant of `createCommandOffset`.
     *
     * @param offset The offset in milliseconds.
     * @param kinds The command kinds to shift (default: every command).
     *
     * @returns The command offset
     */
    createCommandOffsetSync(offset: number, kinds: StoryboardCommandKind[]): CommandOffset;
    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * Synchronous variant of `createCommandOffset`.
     *
     * @param options `Generator.createCommandOffset`: build a command time offset.
     *
     * @returns The command offset
     */
    createCommandOffsetSync(options: CommandOffsetCreateOptions): CommandOffset;
    /**
     * Create a time offset for generated commands (every command, or the listed kinds).
     *
     * Synchronous variant of `createCommandOffset`.
     *
     * @param options `Generator.createCommandOffset`: build a command time offset.
     *
     * @returns The command offset
     */
    createCommandOffsetSync(...args: unknown[]): CommandOffset {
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
        return syncBridgeCall(this.configuration, 'Generator.createCommandOffset', CommandOffsetCreateRequestToJSON(options), CommandOffsetFromJSON);
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param options The remaining options (`beatPerMeasure`, `customSampleSet`, `effectFlags`, `isKiai`, `omitFirstBarLine`, `sampleSet`, `speedMultiplier`, `time`, `timingChange`, `volume`).
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number, options?: Omit<ControlPointCreateOptions, 'beatDuration'>): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param options A `ControlPoint` create request.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(options: ControlPointCreateOptions): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param options A `ControlPoint` create request.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(...args: unknown[]): Promise<ControlPoint> {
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
        const value = await this.api.createControlPoint(options);
        return this.createValueClient('ControlPoint', value) as ControlPoint;
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * Synchronous variant of `createControlPoint`.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    createControlPointSync(): ControlPoint;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * Synchronous variant of `createControlPoint`.
     *
     * @param beatDuration Beat duration in milliseconds.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    createControlPointSync(beatDuration: number): ControlPoint;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * Synchronous variant of `createControlPoint`.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param options The remaining options (`beatPerMeasure`, `customSampleSet`, `effectFlags`, `isKiai`, `omitFirstBarLine`, `sampleSet`, `speedMultiplier`, `time`, `timingChange`, `volume`).
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    createControlPointSync(beatDuration: number, options?: Omit<ControlPointCreateOptions, 'beatDuration'>): ControlPoint;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * Synchronous variant of `createControlPoint`.
     *
     * @param options A `ControlPoint` create request.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    createControlPointSync(options: ControlPointCreateOptions): ControlPoint;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * Synchronous variant of `createControlPoint`.
     *
     * @param options A `ControlPoint` create request.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    createControlPointSync(...args: unknown[]): ControlPoint {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createControlPoint', ControlPointCreateRequestToJSON(options), ControlPointFromJSON);
        return this.createValueClient('ControlPoint', value) as ControlPoint;
    }

    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * @param intensity The easing intensity.
     *
     * @returns The easing intensity
     */
    async createEasingIntensity(intensity: number): Promise<EasingIntensity>;
    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * @param intensity The easing intensity.
     * @param kinds The command kinds to re-ease (default: every command).
     *
     * @returns The easing intensity
     */
    async createEasingIntensity(intensity: number, kinds: StoryboardCommandKind[]): Promise<EasingIntensity>;
    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * @param options `Generator.createEasingIntensity`: build an easing intensity.
     *
     * @returns The easing intensity
     */
    async createEasingIntensity(options: EasingIntensityCreateOptions): Promise<EasingIntensity>;
    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * @param options `Generator.createEasingIntensity`: build an easing intensity.
     *
     * @returns The easing intensity
     */
    async createEasingIntensity(...args: unknown[]): Promise<EasingIntensity> {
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
        return this.api.createEasingIntensity(options);
    }

    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * Synchronous variant of `createEasingIntensity`.
     *
     * @param intensity The easing intensity.
     *
     * @returns The easing intensity
     */
    createEasingIntensitySync(intensity: number): EasingIntensity;
    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * Synchronous variant of `createEasingIntensity`.
     *
     * @param intensity The easing intensity.
     * @param kinds The command kinds to re-ease (default: every command).
     *
     * @returns The easing intensity
     */
    createEasingIntensitySync(intensity: number, kinds: StoryboardCommandKind[]): EasingIntensity;
    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * Synchronous variant of `createEasingIntensity`.
     *
     * @param options `Generator.createEasingIntensity`: build an easing intensity.
     *
     * @returns The easing intensity
     */
    createEasingIntensitySync(options: EasingIntensityCreateOptions): EasingIntensity;
    /**
     * Create an easing intensity for generated commands (every command, or the listed kinds).
     *
     * Synchronous variant of `createEasingIntensity`.
     *
     * @param options `Generator.createEasingIntensity`: build an easing intensity.
     *
     * @returns The easing intensity
     */
    createEasingIntensitySync(...args: unknown[]): EasingIntensity {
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
        return syncBridgeCall(this.configuration, 'Generator.createEasingIntensity', EasingIntensityCreateRequestToJSON(options), EasingIntensityFromJSON);
    }

    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * @returns The generate filter
     */
    async createGenerateFilter(): Promise<GenerateFilter>;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * @param names Sprite or object names.
     *
     * @returns The generate filter
     */
    async createGenerateFilter(names: string[]): Promise<GenerateFilter>;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * @param names Sprite or object names.
     * @param options The remaining options (`ids`, `kinds`, `layers`, `texturePaths`).
     *
     * @returns The generate filter
     */
    async createGenerateFilter(names: string[], options?: Omit<GenerateFilterCreateOptions, 'names'>): Promise<GenerateFilter>;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * @param options `Generator.createGenerateFilter`: build an include or exclude filter.
     *
     * @returns The generate filter
     */
    async createGenerateFilter(options: GenerateFilterCreateOptions): Promise<GenerateFilter>;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * @param options `Generator.createGenerateFilter`: build an include or exclude filter.
     *
     * @returns The generate filter
     */
    async createGenerateFilter(...args: unknown[]): Promise<GenerateFilter> {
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
        return this.api.createGenerateFilter(options);
    }

    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * Synchronous variant of `createGenerateFilter`.
     *
     * @returns The generate filter
     */
    createGenerateFilterSync(): GenerateFilter;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * Synchronous variant of `createGenerateFilter`.
     *
     * @param names Sprite or object names.
     *
     * @returns The generate filter
     */
    createGenerateFilterSync(names: string[]): GenerateFilter;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * Synchronous variant of `createGenerateFilter`.
     *
     * @param names Sprite or object names.
     * @param options The remaining options (`ids`, `kinds`, `layers`, `texturePaths`).
     *
     * @returns The generate filter
     */
    createGenerateFilterSync(names: string[], options?: Omit<GenerateFilterCreateOptions, 'names'>): GenerateFilter;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * Synchronous variant of `createGenerateFilter`.
     *
     * @param options `Generator.createGenerateFilter`: build an include or exclude filter.
     *
     * @returns The generate filter
     */
    createGenerateFilterSync(options: GenerateFilterCreateOptions): GenerateFilter;
    /**
     * Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
     *
     * Synchronous variant of `createGenerateFilter`.
     *
     * @param options `Generator.createGenerateFilter`: build an include or exclude filter.
     *
     * @returns The generate filter
     */
    createGenerateFilterSync(...args: unknown[]): GenerateFilter {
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
        return syncBridgeCall(this.configuration, 'Generator.createGenerateFilter', GenerateFilterCreateRequestToJSON(options), GenerateFilterFromJSON);
    }

    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @returns The generate options
     */
    async createGenerateOptions(): Promise<GenerateOptions>;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @param sampling The command sampling, from `Generator.createSampling`.
     *
     * @returns The generate options
     */
    async createGenerateOptions(sampling: CommandSampling | null): Promise<GenerateOptions>;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @param sampling The command sampling, from `Generator.createSampling`.
     * @param timeStep The sample step in milliseconds for baked objects.
     *
     * @returns The generate options
     */
    async createGenerateOptions(sampling: CommandSampling | null, timeStep: number | null): Promise<GenerateOptions>;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @param sampling The command sampling, from `Generator.createSampling`.
     * @param timeStep The sample step in milliseconds for baked objects.
     * @param options The remaining options (`easingBake`, `easingIntensities`, `exclude`, `include`, `loops`, `offsets`).
     *
     * @returns The generate options
     */
    async createGenerateOptions(sampling: CommandSampling | null, timeStep: number | null, options?: Omit<GenerateOptionsCreateOptions, 'sampling' | 'timeStep'>): Promise<GenerateOptions>;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @param options `Generator.createGenerateOptions`: build generate options.
     *
     * @returns The generate options
     */
    async createGenerateOptions(options: GenerateOptionsCreateOptions): Promise<GenerateOptions>;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * @param options `Generator.createGenerateOptions`: build generate options.
     *
     * @returns The generate options
     */
    async createGenerateOptions(...args: unknown[]): Promise<GenerateOptions> {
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
        return this.api.createGenerateOptions(options);
    }

    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * Synchronous variant of `createGenerateOptions`.
     *
     * @returns The generate options
     */
    createGenerateOptionsSync(): GenerateOptions;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * Synchronous variant of `createGenerateOptions`.
     *
     * @param sampling The command sampling, from `Generator.createSampling`.
     *
     * @returns The generate options
     */
    createGenerateOptionsSync(sampling: CommandSampling | null): GenerateOptions;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * Synchronous variant of `createGenerateOptions`.
     *
     * @param sampling The command sampling, from `Generator.createSampling`.
     * @param timeStep The sample step in milliseconds for baked objects.
     *
     * @returns The generate options
     */
    createGenerateOptionsSync(sampling: CommandSampling | null, timeStep: number | null): GenerateOptions;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * Synchronous variant of `createGenerateOptions`.
     *
     * @param sampling The command sampling, from `Generator.createSampling`.
     * @param timeStep The sample step in milliseconds for baked objects.
     * @param options The remaining options (`easingBake`, `easingIntensities`, `exclude`, `include`, `loops`, `offsets`).
     *
     * @returns The generate options
     */
    createGenerateOptionsSync(sampling: CommandSampling | null, timeStep: number | null, options?: Omit<GenerateOptionsCreateOptions, 'sampling' | 'timeStep'>): GenerateOptions;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * Synchronous variant of `createGenerateOptions`.
     *
     * @param options `Generator.createGenerateOptions`: build generate options.
     *
     * @returns The generate options
     */
    createGenerateOptionsSync(options: GenerateOptionsCreateOptions): GenerateOptions;
    /**
     * Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
     *
     * Synchronous variant of `createGenerateOptions`.
     *
     * @param options `Generator.createGenerateOptions`: build generate options.
     *
     * @returns The generate options
     */
    createGenerateOptionsSync(...args: unknown[]): GenerateOptions {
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
        return syncBridgeCall(this.configuration, 'Generator.createGenerateOptions', GenerateOptionsCreateRequestToJSON(options), GenerateOptionsFromJSON);
    }

    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param layer An existing Layer client.
     *
     * @returns The created group handle
     */
    async createGroup(layer: Layer): Promise<Group>;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param name The layer name.
     *
     * @returns The created group handle
     */
    async createGroup(name: string): Promise<Group>;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param name The layer name.
     * @param osbLayer The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.
     *
     * @returns The created group handle
     */
    async createGroup(name: string, osbLayer: OsbLayer | null): Promise<Group>;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param index The layer index to look up.
     *
     * @returns The created group handle
     */
    async createGroup(index: number): Promise<Group>;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param index The layer index to look up.
     * @param osbLayer Optional osu! layer filter that constrains the index search.
     *
     * @returns The created group handle
     */
    async createGroup(index: number, osbLayer: OsbLayer | null): Promise<Group>;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The created group handle
     */
    async createGroup(options: LayerHandleOptions): Promise<Group>;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The created group handle
     */
    async createGroup(optionsOrName?: LayerHandleOptions | string | number | Layer, osbLayer?: OsbLayer | null): Promise<Group> {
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
                ? await this.api.createGroup({ layerHandle: optionsOrName.handle } as Parameters<GeneratorAPI['createGroup']>[0])
                : await this.api.createGroup(
                      (await (async () => {
                          const resolved = await this.api.getLayer(options);
                          return { ...options, layerHandle: resolved.layer };
                      })()) as Parameters<GeneratorAPI['createGroup']>[0]
                  );
        return this.createGroupClient(handle.layer ?? 0);
    }

    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * Synchronous variant of `createGroup`.
     *
     * @param layer An existing Layer client.
     *
     * @returns The created group handle
     */
    createGroupSync(layer: Layer): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * Synchronous variant of `createGroup`.
     *
     * @param name The layer name.
     *
     * @returns The created group handle
     */
    createGroupSync(name: string): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * Synchronous variant of `createGroup`.
     *
     * @param name The layer name.
     * @param osbLayer The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.
     *
     * @returns The created group handle
     */
    createGroupSync(name: string, osbLayer: OsbLayer | null): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * Synchronous variant of `createGroup`.
     *
     * @param index The layer index to look up.
     *
     * @returns The created group handle
     */
    createGroupSync(index: number): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * Synchronous variant of `createGroup`.
     *
     * @param index The layer index to look up.
     * @param osbLayer Optional osu! layer filter that constrains the index search.
     *
     * @returns The created group handle
     */
    createGroupSync(index: number, osbLayer: OsbLayer | null): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * Synchronous variant of `createGroup`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The created group handle
     */
    createGroupSync(options: LayerHandleOptions): Group;
    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * Synchronous variant of `createGroup`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The created group handle
     */
    createGroupSync(optionsOrName?: LayerHandleOptions | string | number | Layer, osbLayer?: OsbLayer | null): Group {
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
                ? syncBridgeCall(this.configuration, 'Generator.createGroup', LayerHandleRequestToJSON({ layerHandle: optionsOrName.handle }), LayerHandleFromJSON)
                : (() => {
                      const resolved = syncBridgeCall(this.configuration, 'Generator.getLayer', LayerHandleRequestToJSON(options), LayerHandleFromJSON);
                      return syncBridgeCall(this.configuration, 'Generator.createGroup', LayerHandleRequestToJSON({ ...options, layerHandle: resolved.layer }), LayerHandleFromJSON);
                  })();
        return this.createGroupClient(handle.layer ?? 0);
    }

    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @returns A new 2D group node value
     */
    async createNode2d(): Promise<Node2d>;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns A new 2D group node value
     */
    async createNode2d(layer: Layer | OsbLayer | string | null): Promise<Node2d>;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns A new 2D group node value
     */
    async createNode2d(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Node2d>;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns A new 2D group node value
     */
    async createNode2d(options: Node2dCreateOptions): Promise<Node2d>;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns A new 2D group node value
     */
    async createNode2d(...args: unknown[]): Promise<Node2d> {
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
        const value = await this.api.createNode2d((() => {
            const layerValue = (options as Node2dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node2dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createNode2d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createNode2d']>[0];
        })());
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * Synchronous variant of `createNode2d`.
     *
     * @returns A new 2D group node value
     */
    createNode2dSync(): Node2d;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * Synchronous variant of `createNode2d`.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns A new 2D group node value
     */
    createNode2dSync(layer: Layer | OsbLayer | string | null): Node2d;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * Synchronous variant of `createNode2d`.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns A new 2D group node value
     */
    createNode2dSync(layer: Layer | OsbLayer | string | null, name: string | null): Node2d;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * Synchronous variant of `createNode2d`.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns A new 2D group node value
     */
    createNode2dSync(options: Node2dCreateOptions): Node2d;
    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * Synchronous variant of `createNode2d`.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns A new 2D group node value
     */
    createNode2dSync(...args: unknown[]): Node2d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createNode2d', Node2dCreateRequestToJSON((() => {
            const layerValue = (options as Node2dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node2dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createNode2d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createNode2d']>[0];
        })()), Node2dFromJSON);
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @returns A new 3D group node value
     */
    async createNode3d(): Promise<Node3d>;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns A new 3D group node value
     */
    async createNode3d(layer: Layer | OsbLayer | string | null): Promise<Node3d>;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns A new 3D group node value
     */
    async createNode3d(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Node3d>;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns A new 3D group node value
     */
    async createNode3d(options: Node3dCreateOptions): Promise<Node3d>;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns A new 3D group node value
     */
    async createNode3d(...args: unknown[]): Promise<Node3d> {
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
        const value = await this.api.createNode3d((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createNode3d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createNode3d']>[0];
        })());
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * Synchronous variant of `createNode3d`.
     *
     * @returns A new 3D group node value
     */
    createNode3dSync(): Node3d;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * Synchronous variant of `createNode3d`.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns A new 3D group node value
     */
    createNode3dSync(layer: Layer | OsbLayer | string | null): Node3d;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * Synchronous variant of `createNode3d`.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns A new 3D group node value
     */
    createNode3dSync(layer: Layer | OsbLayer | string | null, name: string | null): Node3d;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * Synchronous variant of `createNode3d`.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns A new 3D group node value
     */
    createNode3dSync(options: Node3dCreateOptions): Node3d;
    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * Synchronous variant of `createNode3d`.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns A new 3D group node value
     */
    createNode3dSync(...args: unknown[]): Node3d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createNode3d', Node3dCreateRequestToJSON((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createNode3d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createNode3d']>[0];
        })()), Node3dFromJSON);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Create an empty 2D object value.
     *
     * @returns Create an empty 2D object value.
     */
    async createObject2d(): Promise<Object2d>;
    /**
     * Create an empty 2D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create an empty 2D object value.
     */
    async createObject2d(layer: Layer | OsbLayer | string | null): Promise<Object2d>;
    /**
     * Create an empty 2D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create an empty 2D object value.
     */
    async createObject2d(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Object2d>;
    /**
     * Create an empty 2D object value.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns Create an empty 2D object value.
     */
    async createObject2d(options: Node2dCreateOptions): Promise<Object2d>;
    /**
     * Create an empty 2D object value.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns Create an empty 2D object value.
     */
    async createObject2d(...args: unknown[]): Promise<Object2d> {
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
        const value = await this.api.createObject2d((() => {
            const layerValue = (options as Node2dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node2dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createObject2d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createObject2d']>[0];
        })());
        return this.createValueClient('Object2d', value) as Object2d;
    }

    /**
     * Create an empty 2D object value.
     *
     * Synchronous variant of `createObject2d`.
     *
     * @returns Create an empty 2D object value.
     */
    createObject2dSync(): Object2d;
    /**
     * Create an empty 2D object value.
     *
     * Synchronous variant of `createObject2d`.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create an empty 2D object value.
     */
    createObject2dSync(layer: Layer | OsbLayer | string | null): Object2d;
    /**
     * Create an empty 2D object value.
     *
     * Synchronous variant of `createObject2d`.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create an empty 2D object value.
     */
    createObject2dSync(layer: Layer | OsbLayer | string | null, name: string | null): Object2d;
    /**
     * Create an empty 2D object value.
     *
     * Synchronous variant of `createObject2d`.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns Create an empty 2D object value.
     */
    createObject2dSync(options: Node2dCreateOptions): Object2d;
    /**
     * Create an empty 2D object value.
     *
     * Synchronous variant of `createObject2d`.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns Create an empty 2D object value.
     */
    createObject2dSync(...args: unknown[]): Object2d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createObject2d', Node2dCreateRequestToJSON((() => {
            const layerValue = (options as Node2dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node2dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createObject2d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createObject2d']>[0];
        })()), Object2dFromJSON);
        return this.createValueClient('Object2d', value) as Object2d;
    }

    /**
     * Create an empty 3D object value.
     *
     * @returns Create an empty 3D object value.
     */
    async createObject3d(): Promise<Object3d>;
    /**
     * Create an empty 3D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create an empty 3D object value.
     */
    async createObject3d(layer: Layer | OsbLayer | string | null): Promise<Object3d>;
    /**
     * Create an empty 3D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create an empty 3D object value.
     */
    async createObject3d(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Object3d>;
    /**
     * Create an empty 3D object value.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create an empty 3D object value.
     */
    async createObject3d(options: Node3dCreateOptions): Promise<Object3d>;
    /**
     * Create an empty 3D object value.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create an empty 3D object value.
     */
    async createObject3d(...args: unknown[]): Promise<Object3d> {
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
        const value = await this.api.createObject3d((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createObject3d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createObject3d']>[0];
        })());
        return this.createValueClient('Object3d', value) as Object3d;
    }

    /**
     * Create an empty 3D object value.
     *
     * Synchronous variant of `createObject3d`.
     *
     * @returns Create an empty 3D object value.
     */
    createObject3dSync(): Object3d;
    /**
     * Create an empty 3D object value.
     *
     * Synchronous variant of `createObject3d`.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create an empty 3D object value.
     */
    createObject3dSync(layer: Layer | OsbLayer | string | null): Object3d;
    /**
     * Create an empty 3D object value.
     *
     * Synchronous variant of `createObject3d`.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create an empty 3D object value.
     */
    createObject3dSync(layer: Layer | OsbLayer | string | null, name: string | null): Object3d;
    /**
     * Create an empty 3D object value.
     *
     * Synchronous variant of `createObject3d`.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create an empty 3D object value.
     */
    createObject3dSync(options: Node3dCreateOptions): Object3d;
    /**
     * Create an empty 3D object value.
     *
     * Synchronous variant of `createObject3d`.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create an empty 3D object value.
     */
    createObject3dSync(...args: unknown[]): Object3d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createObject3d', Node3dCreateRequestToJSON((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GeneratorAPI['createObject3d']>[0];
            }
            return options as unknown as Parameters<GeneratorAPI['createObject3d']>[0];
        })()), Object3dFromJSON);
        return this.createValueClient('Object3d', value) as Object3d;
    }

    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @returns The command sampling
     */
    async createSampling(): Promise<CommandSampling>;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     *
     * @returns The command sampling
     */
    async createSampling(algorithm: SamplingAlgorithm | null): Promise<CommandSampling>;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     *
     * @returns The command sampling
     */
    async createSampling(algorithm: SamplingAlgorithm | null, timeStep: number | null): Promise<CommandSampling>;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     * @param options The remaining options (`color`, `decimals`, `easingBake`, `endThreshold`, `fade`, `move`, `moveX`, `moveY`, `rotate`, `sampling`, `scale`, `scaleVec`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The command sampling
     */
    async createSampling(algorithm: SamplingAlgorithm | null, timeStep: number | null, options?: Omit<SamplingOptions, 'algorithm' | 'timeStep'>): Promise<CommandSampling>;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The command sampling
     */
    async createSampling(options: SamplingOptions): Promise<CommandSampling>;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The command sampling
     */
    async createSampling(...args: unknown[]): Promise<CommandSampling> {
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
        return this.api.createSampling(options);
    }

    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * Synchronous variant of `createSampling`.
     *
     * @returns The command sampling
     */
    createSamplingSync(): CommandSampling;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * Synchronous variant of `createSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     *
     * @returns The command sampling
     */
    createSamplingSync(algorithm: SamplingAlgorithm | null): CommandSampling;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * Synchronous variant of `createSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     *
     * @returns The command sampling
     */
    createSamplingSync(algorithm: SamplingAlgorithm | null, timeStep: number | null): CommandSampling;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * Synchronous variant of `createSampling`.
     *
     * @param algorithm The default reduction algorithm for every kind.
     * @param timeStep The default sample step in milliseconds for every kind.
     * @param options The remaining options (`color`, `decimals`, `easingBake`, `endThreshold`, `fade`, `move`, `moveX`, `moveY`, `rotate`, `sampling`, `scale`, `scaleVec`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The command sampling
     */
    createSamplingSync(algorithm: SamplingAlgorithm | null, timeStep: number | null, options?: Omit<SamplingOptions, 'algorithm' | 'timeStep'>): CommandSampling;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * Synchronous variant of `createSampling`.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The command sampling
     */
    createSamplingSync(options: SamplingOptions): CommandSampling;
    /**
     * Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
     *
     * Synchronous variant of `createSampling`.
     *
     * @param options Create or configure the sampling of every generated command kind.
     *
     * @returns The command sampling
     */
    createSamplingSync(...args: unknown[]): CommandSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.createSampling', SamplingRequestToJSON(options), CommandSamplingFromJSON);
    }

    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `color` sampling
     */
    async createSamplingColor(): Promise<ColorSampling>;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `color` sampling
     */
    async createSamplingColor(algorithm: SamplingAlgorithm | null): Promise<ColorSampling>;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `color` sampling
     */
    async createSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<ColorSampling>;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `color` sampling
     */
    async createSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<ColorSampling>;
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
    async createSamplingColor(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingColorOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<ColorSampling>;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The `color` sampling
     */
    async createSamplingColor(options: SamplingColorOptions): Promise<ColorSampling>;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The `color` sampling
     */
    async createSamplingColor(...args: unknown[]): Promise<ColorSampling> {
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
        return this.api.createSamplingColor(options);
    }

    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingColor`.
     *
     * @returns The `color` sampling
     */
    createSamplingColorSync(): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingColor`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `color` sampling
     */
    createSamplingColorSync(algorithm: SamplingAlgorithm | null): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingColor`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `color` sampling
     */
    createSamplingColorSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingColor`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `color` sampling
     */
    createSamplingColorSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingColor`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `color` sampling
     */
    createSamplingColorSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingColorOptions, 'algorithm' | 'tolerance' | 'timeStep'>): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingColor`.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The `color` sampling
     */
    createSamplingColorSync(options: SamplingColorOptions): ColorSampling;
    /**
     * Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingColor`.
     *
     * @param options Create or configure the sampling of generated `color` commands.
     *
     * @returns The `color` sampling
     */
    createSamplingColorSync(...args: unknown[]): ColorSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.createSamplingColor', SamplingColorRequestToJSON(options), ColorSamplingFromJSON);
    }

    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `fade` sampling
     */
    async createSamplingFade(): Promise<FadeSampling>;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `fade` sampling
     */
    async createSamplingFade(algorithm: SamplingAlgorithm | null): Promise<FadeSampling>;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `fade` sampling
     */
    async createSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<FadeSampling>;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `fade` sampling
     */
    async createSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<FadeSampling>;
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
    async createSamplingFade(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingFadeOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<FadeSampling>;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The `fade` sampling
     */
    async createSamplingFade(options: SamplingFadeOptions): Promise<FadeSampling>;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The `fade` sampling
     */
    async createSamplingFade(...args: unknown[]): Promise<FadeSampling> {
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
        return this.api.createSamplingFade(options);
    }

    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingFade`.
     *
     * @returns The `fade` sampling
     */
    createSamplingFadeSync(): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingFade`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `fade` sampling
     */
    createSamplingFadeSync(algorithm: SamplingAlgorithm | null): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingFade`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `fade` sampling
     */
    createSamplingFadeSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingFade`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `fade` sampling
     */
    createSamplingFadeSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingFade`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `fade` sampling
     */
    createSamplingFadeSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingFadeOptions, 'algorithm' | 'tolerance' | 'timeStep'>): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingFade`.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The `fade` sampling
     */
    createSamplingFadeSync(options: SamplingFadeOptions): FadeSampling;
    /**
     * Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingFade`.
     *
     * @param options Create or configure the sampling of generated `fade` commands.
     *
     * @returns The `fade` sampling
     */
    createSamplingFadeSync(...args: unknown[]): FadeSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.createSamplingFade', SamplingFadeRequestToJSON(options), FadeSamplingFromJSON);
    }

    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `move` sampling
     */
    async createSamplingMove(): Promise<MoveSampling>;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `move` sampling
     */
    async createSamplingMove(algorithm: SamplingAlgorithm | null): Promise<MoveSampling>;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `move` sampling
     */
    async createSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<MoveSampling>;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `move` sampling
     */
    async createSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<MoveSampling>;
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
    async createSamplingMove(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<MoveSampling>;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The `move` sampling
     */
    async createSamplingMove(options: SamplingMoveOptions): Promise<MoveSampling>;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The `move` sampling
     */
    async createSamplingMove(...args: unknown[]): Promise<MoveSampling> {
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
        return this.api.createSamplingMove(options);
    }

    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMove`.
     *
     * @returns The `move` sampling
     */
    createSamplingMoveSync(): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMove`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `move` sampling
     */
    createSamplingMoveSync(algorithm: SamplingAlgorithm | null): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMove`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `move` sampling
     */
    createSamplingMoveSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMove`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `move` sampling
     */
    createSamplingMoveSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMove`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `move` sampling
     */
    createSamplingMoveSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveOptions, 'algorithm' | 'tolerance' | 'timeStep'>): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMove`.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The `move` sampling
     */
    createSamplingMoveSync(options: SamplingMoveOptions): MoveSampling;
    /**
     * Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMove`.
     *
     * @param options Create or configure the sampling of generated `move` commands.
     *
     * @returns The `move` sampling
     */
    createSamplingMoveSync(...args: unknown[]): MoveSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.createSamplingMove', SamplingMoveRequestToJSON(options), MoveSamplingFromJSON);
    }

    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `moveX` sampling
     */
    async createSamplingMoveX(): Promise<MoveXSampling>;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `moveX` sampling
     */
    async createSamplingMoveX(algorithm: SamplingAlgorithm | null): Promise<MoveXSampling>;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `moveX` sampling
     */
    async createSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<MoveXSampling>;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `moveX` sampling
     */
    async createSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<MoveXSampling>;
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
    async createSamplingMoveX(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveXOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<MoveXSampling>;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The `moveX` sampling
     */
    async createSamplingMoveX(options: SamplingMoveXOptions): Promise<MoveXSampling>;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The `moveX` sampling
     */
    async createSamplingMoveX(...args: unknown[]): Promise<MoveXSampling> {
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
        return this.api.createSamplingMoveX(options);
    }

    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveX`.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveXSync(): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveX`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveXSync(algorithm: SamplingAlgorithm | null): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveX`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveXSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveX`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveXSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveX`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveXSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveXOptions, 'algorithm' | 'tolerance' | 'timeStep'>): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveX`.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveXSync(options: SamplingMoveXOptions): MoveXSampling;
    /**
     * Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveX`.
     *
     * @param options Create or configure the sampling of generated `moveX` commands.
     *
     * @returns The `moveX` sampling
     */
    createSamplingMoveXSync(...args: unknown[]): MoveXSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.createSamplingMoveX', SamplingMoveXRequestToJSON(options), MoveXSamplingFromJSON);
    }

    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `moveY` sampling
     */
    async createSamplingMoveY(): Promise<MoveYSampling>;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `moveY` sampling
     */
    async createSamplingMoveY(algorithm: SamplingAlgorithm | null): Promise<MoveYSampling>;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `moveY` sampling
     */
    async createSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<MoveYSampling>;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `moveY` sampling
     */
    async createSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<MoveYSampling>;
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
    async createSamplingMoveY(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveYOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<MoveYSampling>;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The `moveY` sampling
     */
    async createSamplingMoveY(options: SamplingMoveYOptions): Promise<MoveYSampling>;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The `moveY` sampling
     */
    async createSamplingMoveY(...args: unknown[]): Promise<MoveYSampling> {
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
        return this.api.createSamplingMoveY(options);
    }

    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveY`.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveYSync(): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveY`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveYSync(algorithm: SamplingAlgorithm | null): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveY`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveYSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveY`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveYSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveY`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveYSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingMoveYOptions, 'algorithm' | 'tolerance' | 'timeStep'>): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveY`.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveYSync(options: SamplingMoveYOptions): MoveYSampling;
    /**
     * Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingMoveY`.
     *
     * @param options Create or configure the sampling of generated `moveY` commands.
     *
     * @returns The `moveY` sampling
     */
    createSamplingMoveYSync(...args: unknown[]): MoveYSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.createSamplingMoveY', SamplingMoveYRequestToJSON(options), MoveYSamplingFromJSON);
    }

    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `rotate` sampling
     */
    async createSamplingRotate(): Promise<RotateSampling>;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `rotate` sampling
     */
    async createSamplingRotate(algorithm: SamplingAlgorithm | null): Promise<RotateSampling>;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `rotate` sampling
     */
    async createSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<RotateSampling>;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `rotate` sampling
     */
    async createSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<RotateSampling>;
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
    async createSamplingRotate(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingRotateOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<RotateSampling>;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The `rotate` sampling
     */
    async createSamplingRotate(options: SamplingRotateOptions): Promise<RotateSampling>;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The `rotate` sampling
     */
    async createSamplingRotate(...args: unknown[]): Promise<RotateSampling> {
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
        return this.api.createSamplingRotate(options);
    }

    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingRotate`.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotateSync(): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingRotate`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotateSync(algorithm: SamplingAlgorithm | null): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingRotate`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotateSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingRotate`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotateSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingRotate`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotateSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingRotateOptions, 'algorithm' | 'tolerance' | 'timeStep'>): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingRotate`.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotateSync(options: SamplingRotateOptions): RotateSampling;
    /**
     * Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingRotate`.
     *
     * @param options Create or configure the sampling of generated `rotate` commands.
     *
     * @returns The `rotate` sampling
     */
    createSamplingRotateSync(...args: unknown[]): RotateSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.createSamplingRotate', SamplingRotateRequestToJSON(options), RotateSamplingFromJSON);
    }

    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `scale` sampling
     */
    async createSamplingScale(): Promise<ScaleSampling>;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `scale` sampling
     */
    async createSamplingScale(algorithm: SamplingAlgorithm | null): Promise<ScaleSampling>;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `scale` sampling
     */
    async createSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<ScaleSampling>;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `scale` sampling
     */
    async createSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<ScaleSampling>;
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
    async createSamplingScale(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<ScaleSampling>;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The `scale` sampling
     */
    async createSamplingScale(options: SamplingScaleOptions): Promise<ScaleSampling>;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The `scale` sampling
     */
    async createSamplingScale(...args: unknown[]): Promise<ScaleSampling> {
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
        return this.api.createSamplingScale(options);
    }

    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScale`.
     *
     * @returns The `scale` sampling
     */
    createSamplingScaleSync(): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScale`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `scale` sampling
     */
    createSamplingScaleSync(algorithm: SamplingAlgorithm | null): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScale`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `scale` sampling
     */
    createSamplingScaleSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScale`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `scale` sampling
     */
    createSamplingScaleSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScale`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `scale` sampling
     */
    createSamplingScaleSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleOptions, 'algorithm' | 'tolerance' | 'timeStep'>): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScale`.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The `scale` sampling
     */
    createSamplingScaleSync(options: SamplingScaleOptions): ScaleSampling;
    /**
     * Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScale`.
     *
     * @param options Create or configure the sampling of generated `scale` commands.
     *
     * @returns The `scale` sampling
     */
    createSamplingScaleSync(...args: unknown[]): ScaleSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.createSamplingScale', SamplingScaleRequestToJSON(options), ScaleSamplingFromJSON);
    }

    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @returns The `scaleVec` sampling
     */
    async createSamplingScaleVec(): Promise<ScaleVecSampling>;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `scaleVec` sampling
     */
    async createSamplingScaleVec(algorithm: SamplingAlgorithm | null): Promise<ScaleVecSampling>;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `scaleVec` sampling
     */
    async createSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null): Promise<ScaleVecSampling>;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `scaleVec` sampling
     */
    async createSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): Promise<ScaleVecSampling>;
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
    async createSamplingScaleVec(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleVecOptions, 'algorithm' | 'tolerance' | 'timeStep'>): Promise<ScaleVecSampling>;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The `scaleVec` sampling
     */
    async createSamplingScaleVec(options: SamplingScaleVecOptions): Promise<ScaleVecSampling>;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The `scaleVec` sampling
     */
    async createSamplingScaleVec(...args: unknown[]): Promise<ScaleVecSampling> {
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
        return this.api.createSamplingScaleVec(options);
    }

    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScaleVec`.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVecSync(): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScaleVec`.
     *
     * @param algorithm The reduction algorithm.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVecSync(algorithm: SamplingAlgorithm | null): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScaleVec`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVecSync(algorithm: SamplingAlgorithm | null, tolerance: number | null): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScaleVec`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVecSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScaleVec`.
     *
     * @param algorithm The reduction algorithm.
     * @param tolerance The largest error a reduced command may have, in this kind's units.
     * @param timeStep The sample step in milliseconds.
     * @param options The remaining options (`decimals`, `easingBake`, `endThreshold`, `sampling`, `smoothing`, `startThreshold`, `threshold`).
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVecSync(algorithm: SamplingAlgorithm | null, tolerance: number | null, timeStep: number | null, options?: Omit<SamplingScaleVecOptions, 'algorithm' | 'tolerance' | 'timeStep'>): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScaleVec`.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVecSync(options: SamplingScaleVecOptions): ScaleVecSampling;
    /**
     * Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
     *
     * Synchronous variant of `createSamplingScaleVec`.
     *
     * @param options Create or configure the sampling of generated `scaleVec` commands.
     *
     * @returns The `scaleVec` sampling
     */
    createSamplingScaleVecSync(...args: unknown[]): ScaleVecSampling {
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
        return syncBridgeCall(this.configuration, 'Generator.createSamplingScaleVec', SamplingScaleVecRequestToJSON(options), ScaleVecSamplingFromJSON);
    }

    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @returns A new empty 2D scene value
     */
    async createScene2d(): Promise<Scene2d>;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     *
     * @returns A new empty 2D scene value
     */
    async createScene2d(index: number | null): Promise<Scene2d>;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     * @param options The remaining options (`name`).
     *
     * @returns A new empty 2D scene value
     */
    async createScene2d(index: number | null, options?: Omit<SceneCreateOptions, 'index'>): Promise<Scene2d>;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 2D scene value
     */
    async createScene2d(options: SceneCreateOptions): Promise<Scene2d>;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 2D scene value
     */
    async createScene2d(...args: unknown[]): Promise<Scene2d> {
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
        const value = await this.api.createScene2d(options);
        return this.createValueClient('Scene2d', value) as Scene2d;
    }

    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * Synchronous variant of `createScene2d`.
     *
     * @returns A new empty 2D scene value
     */
    createScene2dSync(): Scene2d;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * Synchronous variant of `createScene2d`.
     *
     * @param index An optional scene selection index.
     *
     * @returns A new empty 2D scene value
     */
    createScene2dSync(index: number | null): Scene2d;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * Synchronous variant of `createScene2d`.
     *
     * @param index An optional scene selection index.
     * @param options The remaining options (`name`).
     *
     * @returns A new empty 2D scene value
     */
    createScene2dSync(index: number | null, options?: Omit<SceneCreateOptions, 'index'>): Scene2d;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * Synchronous variant of `createScene2d`.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 2D scene value
     */
    createScene2dSync(options: SceneCreateOptions): Scene2d;
    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * Synchronous variant of `createScene2d`.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 2D scene value
     */
    createScene2dSync(...args: unknown[]): Scene2d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createScene2d', SceneCreateRequestToJSON(options), Scene2dFromJSON);
        return this.createValueClient('Scene2d', value) as Scene2d;
    }

    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @returns A new empty 3D scene value
     */
    async createScene3d(): Promise<Scene3d>;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     *
     * @returns A new empty 3D scene value
     */
    async createScene3d(index: number | null): Promise<Scene3d>;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     * @param options The remaining options (`name`).
     *
     * @returns A new empty 3D scene value
     */
    async createScene3d(index: number | null, options?: Omit<SceneCreateOptions, 'index'>): Promise<Scene3d>;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 3D scene value
     */
    async createScene3d(options: SceneCreateOptions): Promise<Scene3d>;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 3D scene value
     */
    async createScene3d(...args: unknown[]): Promise<Scene3d> {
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
        const value = await this.api.createScene3d(options);
        return this.createValueClient('Scene3d', value) as Scene3d;
    }

    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * Synchronous variant of `createScene3d`.
     *
     * @returns A new empty 3D scene value
     */
    createScene3dSync(): Scene3d;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * Synchronous variant of `createScene3d`.
     *
     * @param index An optional scene selection index.
     *
     * @returns A new empty 3D scene value
     */
    createScene3dSync(index: number | null): Scene3d;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * Synchronous variant of `createScene3d`.
     *
     * @param index An optional scene selection index.
     * @param options The remaining options (`name`).
     *
     * @returns A new empty 3D scene value
     */
    createScene3dSync(index: number | null, options?: Omit<SceneCreateOptions, 'index'>): Scene3d;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * Synchronous variant of `createScene3d`.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 3D scene value
     */
    createScene3dSync(options: SceneCreateOptions): Scene3d;
    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * Synchronous variant of `createScene3d`.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @returns A new empty 3D scene value
     */
    createScene3dSync(...args: unknown[]): Scene3d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createScene3d', SceneCreateRequestToJSON(options), Scene3dFromJSON);
        return this.createValueClient('Scene3d', value) as Scene3d;
    }

    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @returns The new timeline context
     */
    async createTimeline(): Promise<TimelineContext>;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @param index The timeline's selection index.
     *
     * @returns The new timeline context
     */
    async createTimeline(index: number | null): Promise<TimelineContext>;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @param index The timeline's selection index.
     * @param options The remaining options (`name`).
     *
     * @returns The new timeline context
     */
    async createTimeline(index: number | null, options?: Omit<GeneratorTimelineCreateOptions, 'index'>): Promise<TimelineContext>;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @param options Wire request for `Generator.createTimeline` with its payload fields.
     *
     * @returns The new timeline context
     */
    async createTimeline(options: GeneratorTimelineCreateOptions): Promise<TimelineContext>;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @param options Wire request for `Generator.createTimeline` with its payload fields.
     *
     * @returns The new timeline context
     */
    async createTimeline(...args: unknown[]): Promise<TimelineContext> {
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
        return this.api.createTimeline(options);
    }

    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * Synchronous variant of `createTimeline`.
     *
     * @returns The new timeline context
     */
    createTimelineSync(): TimelineContext;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * Synchronous variant of `createTimeline`.
     *
     * @param index The timeline's selection index.
     *
     * @returns The new timeline context
     */
    createTimelineSync(index: number | null): TimelineContext;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * Synchronous variant of `createTimeline`.
     *
     * @param index The timeline's selection index.
     * @param options The remaining options (`name`).
     *
     * @returns The new timeline context
     */
    createTimelineSync(index: number | null, options?: Omit<GeneratorTimelineCreateOptions, 'index'>): TimelineContext;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * Synchronous variant of `createTimeline`.
     *
     * @param options Wire request for `Generator.createTimeline` with its payload fields.
     *
     * @returns The new timeline context
     */
    createTimelineSync(options: GeneratorTimelineCreateOptions): TimelineContext;
    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * Synchronous variant of `createTimeline`.
     *
     * @param options Wire request for `Generator.createTimeline` with its payload fields.
     *
     * @returns The new timeline context
     */
    createTimelineSync(...args: unknown[]): TimelineContext {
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
        return syncBridgeCall(this.configuration, 'Generator.createTimeline', GeneratorTimelineCreateRequestToJSON(options), TimelineContextFromJSON);
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @returns The created world value
     */
    async createWorld(): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], options?: Omit<WorldCreateOptions, 'children'>): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The created world value
     */
    async createWorld(options: WorldCreateOptions): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The created world value
     */
    async createWorld(...args: unknown[]): Promise<World> {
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
        const value = await this.api.createWorld(options);
        return this.createValueClient('World', value) as World;
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * Synchronous variant of `createWorld`.
     *
     * @returns The created world value
     */
    createWorldSync(): World;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * Synchronous variant of `createWorld`.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns The created world value
     */
    createWorldSync(children: Node3dModel[]): World;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * Synchronous variant of `createWorld`.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns The created world value
     */
    createWorldSync(children: Node3dModel[], options?: Omit<WorldCreateOptions, 'children'>): World;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * Synchronous variant of `createWorld`.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The created world value
     */
    createWorldSync(options: WorldCreateOptions): World;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * Synchronous variant of `createWorld`.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The created world value
     */
    createWorldSync(...args: unknown[]): World {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createWorld', WorldCreateRequestToJSON(options), WorldFromJSON);
        return this.createValueClient('World', value) as World;
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    async createWorld2d(): Promise<World2d>;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    async createWorld2d(children: Node3dModel[]): Promise<World2d>;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    async createWorld2d(children: Node3dModel[], options?: Omit<WorldCreateOptions, 'children'>): Promise<World2d>;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    async createWorld2d(options: WorldCreateOptions): Promise<World2d>;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    async createWorld2d(...args: unknown[]): Promise<World2d> {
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
        const value = await this.api.createWorld2d(options);
        return this.createValueClient('World2d', value) as World2d;
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * Synchronous variant of `createWorld2d`.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    createWorld2dSync(): World2d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * Synchronous variant of `createWorld2d`.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    createWorld2dSync(children: Node3dModel[]): World2d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * Synchronous variant of `createWorld2d`.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    createWorld2dSync(children: Node3dModel[], options?: Omit<WorldCreateOptions, 'children'>): World2d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * Synchronous variant of `createWorld2d`.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    createWorld2dSync(options: WorldCreateOptions): World2d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * Synchronous variant of `createWorld2d`.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    createWorld2dSync(...args: unknown[]): World2d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createWorld2d', WorldCreateRequestToJSON(options), WorldFromJSON);
        return this.createValueClient('World2d', value) as World2d;
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    async createWorld3d(): Promise<World3d>;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    async createWorld3d(children: Node3dModel[]): Promise<World3d>;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    async createWorld3d(children: Node3dModel[], options?: Omit<WorldCreateOptions, 'children'>): Promise<World3d>;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    async createWorld3d(options: WorldCreateOptions): Promise<World3d>;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    async createWorld3d(...args: unknown[]): Promise<World3d> {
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
        const value = await this.api.createWorld3d(options);
        return this.createValueClient('World3d', value) as World3d;
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * Synchronous variant of `createWorld3d`.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    createWorld3dSync(): World3d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * Synchronous variant of `createWorld3d`.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    createWorld3dSync(children: Node3dModel[]): World3d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * Synchronous variant of `createWorld3d`.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    createWorld3dSync(children: Node3dModel[], options?: Omit<WorldCreateOptions, 'children'>): World3d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * Synchronous variant of `createWorld3d`.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    createWorld3dSync(options: WorldCreateOptions): World3d;
    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * Synchronous variant of `createWorld3d`.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    createWorld3dSync(...args: unknown[]): World3d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.createWorld3d', WorldCreateRequestToJSON(options), WorldFromJSON);
        return this.createValueClient('World3d', value) as World3d;
    }

    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * @returns The built storyboard model
     */
    async generate(): Promise<Storyboard>;
    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * @param options The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.
     *
     * @returns The built storyboard model
     */
    async generate(options: GenerateOptions | null): Promise<Storyboard>;
    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The built storyboard model
     */
    async generate(options: GeneratorGenerateOptions): Promise<Storyboard>;
    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The built storyboard model
     */
    async generate(...args: unknown[]): Promise<Storyboard> {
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
        return this.api.generate(options);
    }

    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * Synchronous variant of `generate`.
     *
     * @returns The built storyboard model
     */
    generateSync(): Storyboard;
    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * Synchronous variant of `generate`.
     *
     * @param options The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.
     *
     * @returns The built storyboard model
     */
    generateSync(options: GenerateOptions | null): Storyboard;
    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * Synchronous variant of `generate`.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The built storyboard model
     */
    generateSync(options: GeneratorGenerateOptions): Storyboard;
    /**
     * Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
     *
     * Synchronous variant of `generate`.
     *
     * @param options `Generator.generate`: options for the built storyboard.
     *
     * @returns The built storyboard model
     */
    generateSync(...args: unknown[]): Storyboard {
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
        return syncBridgeCall(this.configuration, 'Generator.generate', GeneratorGenerateRequestToJSON(options), StoryboardFromJSON);
    }

    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * @param scene The 2D or 3D scene.
     *
     * @returns The baked storyboard model
     */
    async generateScene(scene: Scene): Promise<Storyboard>;
    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * @param scene The 2D or 3D scene.
     * @param options The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.
     *
     * @returns The baked storyboard model
     */
    async generateScene(scene: Scene, options: GenerateOptions | null): Promise<Storyboard>;
    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @returns The baked storyboard model
     */
    async generateScene(options: SceneGenerateOptions): Promise<Storyboard>;
    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @returns The baked storyboard model
     */
    async generateScene(...args: unknown[]): Promise<Storyboard> {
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
        return this.api.generateScene(options);
    }

    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * Synchronous variant of `generateScene`.
     *
     * @param scene The 2D or 3D scene.
     *
     * @returns The baked storyboard model
     */
    generateSceneSync(scene: Scene): Storyboard;
    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * Synchronous variant of `generateScene`.
     *
     * @param scene The 2D or 3D scene.
     * @param options The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.
     *
     * @returns The baked storyboard model
     */
    generateSceneSync(scene: Scene, options: GenerateOptions | null): Storyboard;
    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * Synchronous variant of `generateScene`.
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @returns The baked storyboard model
     */
    generateSceneSync(options: SceneGenerateOptions): Storyboard;
    /**
     * Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
     *
     * Synchronous variant of `generateScene`.
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @returns The baked storyboard model
     */
    generateSceneSync(...args: unknown[]): Storyboard {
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
        return syncBridgeCall(this.configuration, 'Generator.generateScene', SceneGenerateRequestToJSON(options), StoryboardFromJSON);
    }

    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @returns The named beatmap, or null
     */
    async getBeatmap(name: string): Promise<Beatmap>;
    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns The named beatmap, or null
     */
    async getBeatmap(options: BeatmapNameOptions): Promise<Beatmap>;
    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns The named beatmap, or null
     */
    async getBeatmap(...args: unknown[]): Promise<Beatmap> {
        const options: BeatmapNameOptions =
            args.length === 1 && isBeatmapNameOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as BeatmapNameOptions)
            : (() => {
                  throw new TypeError(`getBeatmap: unsupported arguments`);
              })();
        const value = await this.api.getBeatmap(options);
        return this.createValueClient('Beatmap', value) as Beatmap;
    }

    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * Synchronous variant of `getBeatmap`.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @returns The named beatmap, or null
     */
    getBeatmapSync(name: string): Beatmap;
    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * Synchronous variant of `getBeatmap`.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns The named beatmap, or null
     */
    getBeatmapSync(options: BeatmapNameOptions): Beatmap;
    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * Synchronous variant of `getBeatmap`.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns The named beatmap, or null
     */
    getBeatmapSync(...args: unknown[]): Beatmap {
        const options: BeatmapNameOptions =
            args.length === 1 && isBeatmapNameOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as BeatmapNameOptions)
            : (() => {
                  throw new TypeError(`getBeatmap: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Generator.getBeatmap', BeatmapNameRequestToJSON(options), BeatmapFromJSON);
        return this.createValueClient('Beatmap', value) as Beatmap;
    }

    /**
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * @param path The input file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    async getBitmap(path: string): Promise<BitmapInfo>;
    /**
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    async getBitmap(options: PathOptions): Promise<BitmapInfo>;
    /**
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    async getBitmap(...args: unknown[]): Promise<BitmapInfo> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`getBitmap: unsupported arguments`);
              })();
        return this.api.getBitmap(options);
    }

    /**
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * Synchronous variant of `getBitmap`.
     *
     * @param path The input file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    getBitmapSync(path: string): BitmapInfo;
    /**
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * Synchronous variant of `getBitmap`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    getBitmapSync(options: PathOptions): BitmapInfo;
    /**
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * Synchronous variant of `getBitmap`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    getBitmapSync(...args: unknown[]): BitmapInfo {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`getBitmap: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Generator.getBitmap', PathRequestToJSON(options), BitmapInfoFromJSON);
    }

    /**
     * Find a generator or world camera by index or name.
     *
     * @param index The Camera index to look up.
     *
     * @returns The matching camera value
     */
    async getCamera(index: number): Promise<Camera2d | Camera3d>;
    /**
     * Find a generator or world camera by index or name.
     *
     * @param name The Camera name to look up.
     *
     * @returns The matching camera value
     */
    async getCamera(name: string): Promise<Camera2d | Camera3d>;
    /**
     * Find a generator or world camera by index or name.
     *
     * @param indexOrName The Camera index or name to look up.
     *
     * @returns The matching camera value
     */
    async getCamera(indexOrName: number | string): Promise<Camera2d | Camera3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getCamera(request) as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as Camera2d)
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as Camera3d);
    }

    /**
     * Find a generator or world camera by index or name.
     *
     * Synchronous variant of `getCamera`.
     *
     * @param index The Camera index to look up.
     *
     * @returns The matching camera value
     */
    getCameraSync(index: number): Camera2d | Camera3d;
    /**
     * Find a generator or world camera by index or name.
     *
     * Synchronous variant of `getCamera`.
     *
     * @param name The Camera name to look up.
     *
     * @returns The matching camera value
     */
    getCameraSync(name: string): Camera2d | Camera3d;
    /**
     * Find a generator or world camera by index or name.
     *
     * Synchronous variant of `getCamera`.
     *
     * @param indexOrName The Camera index or name to look up.
     *
     * @returns The matching camera value
     */
    getCameraSync(indexOrName: number | string): Camera2d | Camera3d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = syncBridgeCall(this.configuration, 'Generator.getCamera', GeneratorObjectRequestToJSON(request), SceneCameraValueFromJSON) as { camera2d?: unknown; camera3d?: unknown };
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
    async getCamera2d(index: number): Promise<Camera2d>;
    /**
     * Find a 2D generator or world camera by index or name.
     *
     * @param name The Camera2d name to look up.
     *
     * @returns The matching 2D camera value
     */
    async getCamera2d(name: string): Promise<Camera2d>;
    /**
     * Find a 2D generator or world camera by index or name.
     *
     * @param indexOrName The Camera2d index or name to look up.
     *
     * @returns The matching 2D camera value
     */
    async getCamera2d(indexOrName: number | string): Promise<Camera2d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getCamera2d(request);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Find a 2D generator or world camera by index or name.
     *
     * Synchronous variant of `getCamera2d`.
     *
     * @param index The Camera2d index to look up.
     *
     * @returns The matching 2D camera value
     */
    getCamera2dSync(index: number): Camera2d;
    /**
     * Find a 2D generator or world camera by index or name.
     *
     * Synchronous variant of `getCamera2d`.
     *
     * @param name The Camera2d name to look up.
     *
     * @returns The matching 2D camera value
     */
    getCamera2dSync(name: string): Camera2d;
    /**
     * Find a 2D generator or world camera by index or name.
     *
     * Synchronous variant of `getCamera2d`.
     *
     * @param indexOrName The Camera2d index or name to look up.
     *
     * @returns The matching 2D camera value
     */
    getCamera2dSync(indexOrName: number | string): Camera2d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = syncBridgeCall(this.configuration, 'Generator.getCamera2d', GeneratorObjectRequestToJSON(request), Camera2dFromJSON);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Find a 3D generator or world camera by index or name.
     *
     * @param index The Camera3d index to look up.
     *
     * @returns The matching 3D camera value
     */
    async getCamera3d(index: number): Promise<Camera3d>;
    /**
     * Find a 3D generator or world camera by index or name.
     *
     * @param name The Camera3d name to look up.
     *
     * @returns The matching 3D camera value
     */
    async getCamera3d(name: string): Promise<Camera3d>;
    /**
     * Find a 3D generator or world camera by index or name.
     *
     * @param indexOrName The Camera3d index or name to look up.
     *
     * @returns The matching 3D camera value
     */
    async getCamera3d(indexOrName: number | string): Promise<Camera3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getCamera3d(request);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Find a 3D generator or world camera by index or name.
     *
     * Synchronous variant of `getCamera3d`.
     *
     * @param index The Camera3d index to look up.
     *
     * @returns The matching 3D camera value
     */
    getCamera3dSync(index: number): Camera3d;
    /**
     * Find a 3D generator or world camera by index or name.
     *
     * Synchronous variant of `getCamera3d`.
     *
     * @param name The Camera3d name to look up.
     *
     * @returns The matching 3D camera value
     */
    getCamera3dSync(name: string): Camera3d;
    /**
     * Find a 3D generator or world camera by index or name.
     *
     * Synchronous variant of `getCamera3d`.
     *
     * @param indexOrName The Camera3d index or name to look up.
     *
     * @returns The matching 3D camera value
     */
    getCamera3dSync(indexOrName: number | string): Camera3d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = syncBridgeCall(this.configuration, 'Generator.getCamera3d', GeneratorObjectRequestToJSON(request), Camera3dFromJSON);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    async getControlPoint(): Promise<ControlPoint>;
    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * @param index The ControlPoint index to look up.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    async getControlPoint(index: number): Promise<ControlPoint>;
    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * @param name The ControlPoint name to look up.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    async getControlPoint(name: string): Promise<ControlPoint>;
    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * @param indexOrName The ControlPoint index or name to look up.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    async getControlPoint(indexOrName?: number | string): Promise<ControlPoint> {
        const request = indexOrName === undefined ? {} : typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getControlPoint(request);
        return this.createValueClient('ControlPoint', value) as ControlPoint;
    }

    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * Synchronous variant of `getControlPoint`.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    getControlPointSync(): ControlPoint;
    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * Synchronous variant of `getControlPoint`.
     *
     * @param index The ControlPoint index to look up.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    getControlPointSync(index: number): ControlPoint;
    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * Synchronous variant of `getControlPoint`.
     *
     * @param name The ControlPoint name to look up.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    getControlPointSync(name: string): ControlPoint;
    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * Synchronous variant of `getControlPoint`.
     *
     * @param indexOrName The ControlPoint index or name to look up.
     *
     * @returns Find a control point in the generator's active beatmap by index or name.
     */
    getControlPointSync(indexOrName?: number | string): ControlPoint {
        const request = indexOrName === undefined ? {} : typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = syncBridgeCall(this.configuration, 'Generator.getControlPoint', GeneratorObjectRequestToJSON(request), ControlPointFromJSON);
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
    async getFft(time: number, magnitudes: number): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null): Promise<FftResult>;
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null): Promise<FftResult>;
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, options?: Omit<GetFftOptions, 'time' | 'magnitudes' | 'cutoff' | 'easing'>): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    async getFft(options: GetFftOptions): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    async getFft(...args: unknown[]): Promise<FftResult> {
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
        return this.api.getFft(options);
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     *
     * @returns The FFT magnitudes
     */
    getFftSync(time: number, magnitudes: number): FftResult;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @returns The FFT magnitudes
     */
    getFftSync(time: number, magnitudes: number, cutoff: number | null): FftResult;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     *
     * @returns The FFT magnitudes
     */
    getFftSync(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null): FftResult;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param options The remaining options (`floatingPointValues`, `frequencyCutoff`, `lengthMultiplier`, `path`, `splitChannels`, `stretch`).
     *
     * @returns The FFT magnitudes
     */
    getFftSync(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, options?: Omit<GetFftOptions, 'time' | 'magnitudes' | 'cutoff' | 'easing'>): FftResult;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    getFftSync(options: GetFftOptions): FftResult;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    getFftSync(...args: unknown[]): FftResult {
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
        return syncBridgeCall(this.configuration, 'Generator.getFft', GetFftRequestToJSON(options), FftResultFromJSON);
    }

    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(): Promise<number>;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(customFrequency: number | null): Promise<number>;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     * @param options The remaining options (`path`).
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(customFrequency: number | null, options?: Omit<FftFrequencyOptions, 'customFrequency'>): Promise<number>;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(options: FftFrequencyOptions): Promise<number>;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(...args: unknown[]): Promise<number> {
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
        return (await this.api.getFftFrequency(options)).value;
    }

    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * Synchronous variant of `getFftFrequency`.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequencySync(): number;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * Synchronous variant of `getFftFrequency`.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequencySync(customFrequency: number | null): number;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * Synchronous variant of `getFftFrequency`.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     * @param options The remaining options (`path`).
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequencySync(customFrequency: number | null, options?: Omit<FftFrequencyOptions, 'customFrequency'>): number;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * Synchronous variant of `getFftFrequency`.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequencySync(options: FftFrequencyOptions): number;
    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * Synchronous variant of `getFftFrequency`.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequencySync(...args: unknown[]): number {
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
        return (syncBridgeCall(this.configuration, 'Generator.getFftFrequency', FftFrequencyRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Find a storyboard group by index or name.
     *
     * @param index The Group index to look up.
     *
     * @returns The matching group handle
     */
    async getGroup(index: number): Promise<Group>;
    /**
     * Find a storyboard group by index or name.
     *
     * @param name The Group name to look up.
     *
     * @returns The matching group handle
     */
    async getGroup(name: string): Promise<Group>;
    /**
     * Find a storyboard group by index or name.
     *
     * @param indexOrName The Group index or name to look up.
     *
     * @returns The matching group handle
     */
    async getGroup(indexOrName: number | string): Promise<Group> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const handle = await this.api.getGroup(request);
        return this.createGroupClient(handle.layer ?? 0);
    }

    /**
     * Find a storyboard group by index or name.
     *
     * Synchronous variant of `getGroup`.
     *
     * @param index The Group index to look up.
     *
     * @returns The matching group handle
     */
    getGroupSync(index: number): Group;
    /**
     * Find a storyboard group by index or name.
     *
     * Synchronous variant of `getGroup`.
     *
     * @param name The Group name to look up.
     *
     * @returns The matching group handle
     */
    getGroupSync(name: string): Group;
    /**
     * Find a storyboard group by index or name.
     *
     * Synchronous variant of `getGroup`.
     *
     * @param indexOrName The Group index or name to look up.
     *
     * @returns The matching group handle
     */
    getGroupSync(indexOrName: number | string): Group {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const handle = syncBridgeCall(this.configuration, 'Generator.getGroup', GeneratorObjectRequestToJSON(request), LayerHandleFromJSON);
        return this.createGroupClient(handle.layer ?? 0);
    }

    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param name The layer name.
     *
     * @returns The resolved layer handle
     */
    async getLayer(name: string): Promise<Layer>;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param name The layer name.
     * @param osbLayer The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.
     *
     * @returns The resolved layer handle
     */
    async getLayer(name: string, osbLayer: OsbLayer | null): Promise<Layer>;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param index The layer index to look up.
     *
     * @returns The resolved layer handle
     */
    async getLayer(index: number): Promise<Layer>;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param index The layer index to look up.
     * @param osbLayer Optional osu! layer filter that constrains the index search.
     *
     * @returns The resolved layer handle
     */
    async getLayer(index: number, osbLayer: OsbLayer | null): Promise<Layer>;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The resolved layer handle
     */
    async getLayer(options: LayerHandleOptions): Promise<Layer>;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The resolved layer handle
     */
    async getLayer(optionsOrName?: LayerHandleOptions | string | number | Layer, osbLayer?: OsbLayer | null): Promise<Layer> {
        const options: LayerHandleOptions =
            typeof optionsOrName === 'string'
                ? { name: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                : typeof optionsOrName === 'number'
                  ? { index: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                  : typeof optionsOrName === 'object' && optionsOrName !== null && 'handle' in optionsOrName && !('name' in optionsOrName)
                    ? ({} as LayerHandleOptions)
                    : ((optionsOrName ?? {}) as LayerHandleOptions);
const handle = await this.api.getLayer(options);
        return this.createLayerClient(handle.layer);
    }

    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * Synchronous variant of `getLayer`.
     *
     * @param name The layer name.
     *
     * @returns The resolved layer handle
     */
    getLayerSync(name: string): Layer;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * Synchronous variant of `getLayer`.
     *
     * @param name The layer name.
     * @param osbLayer The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.
     *
     * @returns The resolved layer handle
     */
    getLayerSync(name: string, osbLayer: OsbLayer | null): Layer;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * Synchronous variant of `getLayer`.
     *
     * @param index The layer index to look up.
     *
     * @returns The resolved layer handle
     */
    getLayerSync(index: number): Layer;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * Synchronous variant of `getLayer`.
     *
     * @param index The layer index to look up.
     * @param osbLayer Optional osu! layer filter that constrains the index search.
     *
     * @returns The resolved layer handle
     */
    getLayerSync(index: number, osbLayer: OsbLayer | null): Layer;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * Synchronous variant of `getLayer`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The resolved layer handle
     */
    getLayerSync(options: LayerHandleOptions): Layer;
    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * Synchronous variant of `getLayer`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns The resolved layer handle
     */
    getLayerSync(optionsOrName?: LayerHandleOptions | string | number | Layer, osbLayer?: OsbLayer | null): Layer {
        const options: LayerHandleOptions =
            typeof optionsOrName === 'string'
                ? { name: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                : typeof optionsOrName === 'number'
                  ? { index: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                  : typeof optionsOrName === 'object' && optionsOrName !== null && 'handle' in optionsOrName && !('name' in optionsOrName)
                    ? ({} as LayerHandleOptions)
                    : ((optionsOrName ?? {}) as LayerHandleOptions);
const handle = syncBridgeCall(this.configuration, 'Generator.getLayer', LayerHandleRequestToJSON(options), LayerHandleFromJSON);
        return this.createLayerClient(handle.layer);
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(): Promise<Layer2d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(name: string | null): Promise<Layer2d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(name: string | null, osbLayer: OsbLayer | null): Promise<Layer2d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Promise<Layer2d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(options: LayerHandleOptions): Promise<Layer2d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(...args: unknown[]): Promise<Layer2d> {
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
        const value = await this.api.getLayer2d(options);
        return this.createValueClient('Layer2d', value) as Layer2d;
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(name: string | null): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(name: string | null, osbLayer: OsbLayer | null): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(options: LayerHandleOptions): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(...args: unknown[]): Layer2d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.getLayer2d', LayerHandleRequestToJSON(options), Layer2dFromJSON);
        return this.createValueClient('Layer2d', value) as Layer2d;
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(): Promise<Layer3d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(name: string | null): Promise<Layer3d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(name: string | null, osbLayer: OsbLayer | null): Promise<Layer3d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Promise<Layer3d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(options: LayerHandleOptions): Promise<Layer3d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(...args: unknown[]): Promise<Layer3d> {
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
        const value = await this.api.getLayer3d(options);
        return this.createValueClient('Layer3d', value) as Layer3d;
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(name: string | null): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(name: string | null, osbLayer: OsbLayer | null): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(options: LayerHandleOptions): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(...args: unknown[]): Layer3d {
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
        const value = syncBridgeCall(this.configuration, 'Generator.getLayer3d', LayerHandleRequestToJSON(options), Layer3dFromJSON);
        return this.createValueClient('Layer3d', value) as Layer3d;
    }

    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * @param path The input file path.
     *
     * @returns The mapset image dimensions
     */
    async getMapsetBitmap(path: string): Promise<BitmapInfo>;
    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset image dimensions
     */
    async getMapsetBitmap(options: PathOptions): Promise<BitmapInfo>;
    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset image dimensions
     */
    async getMapsetBitmap(...args: unknown[]): Promise<BitmapInfo> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`getMapsetBitmap: unsupported arguments`);
              })();
        return this.api.getMapsetBitmap(options);
    }

    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * Synchronous variant of `getMapsetBitmap`.
     *
     * @param path The input file path.
     *
     * @returns The mapset image dimensions
     */
    getMapsetBitmapSync(path: string): BitmapInfo;
    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * Synchronous variant of `getMapsetBitmap`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset image dimensions
     */
    getMapsetBitmapSync(options: PathOptions): BitmapInfo;
    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * Synchronous variant of `getMapsetBitmap`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset image dimensions
     */
    getMapsetBitmapSync(...args: unknown[]): BitmapInfo {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`getMapsetBitmap: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Generator.getMapsetBitmap', PathRequestToJSON(options), BitmapInfoFromJSON);
    }

    /**
     * Find a generator or scene node by index or name.
     *
     * @param index The Node index to look up.
     *
     * @returns The matching node value
     */
    async getNode(index: number): Promise<Node3d>;
    /**
     * Find a generator or scene node by index or name.
     *
     * @param name The Node name to look up.
     *
     * @returns The matching node value
     */
    async getNode(name: string): Promise<Node3d>;
    /**
     * Find a generator or scene node by index or name.
     *
     * @param indexOrName The Node index or name to look up.
     *
     * @returns The matching node value
     */
    async getNode(indexOrName: number | string): Promise<Node3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getNode(request);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Find a generator or scene node by index or name.
     *
     * Synchronous variant of `getNode`.
     *
     * @param index The Node index to look up.
     *
     * @returns The matching node value
     */
    getNodeSync(index: number): Node3d;
    /**
     * Find a generator or scene node by index or name.
     *
     * Synchronous variant of `getNode`.
     *
     * @param name The Node name to look up.
     *
     * @returns The matching node value
     */
    getNodeSync(name: string): Node3d;
    /**
     * Find a generator or scene node by index or name.
     *
     * Synchronous variant of `getNode`.
     *
     * @param indexOrName The Node index or name to look up.
     *
     * @returns The matching node value
     */
    getNodeSync(indexOrName: number | string): Node3d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = syncBridgeCall(this.configuration, 'Generator.getNode', GeneratorObjectRequestToJSON(request), Node3dFromJSON);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Find a generator or 2D scene node by index or name.
     *
     * @param index The Node2d index to look up.
     *
     * @returns The matching 2D node value
     */
    async getNode2d(index: number): Promise<Node2d>;
    /**
     * Find a generator or 2D scene node by index or name.
     *
     * @param name The Node2d name to look up.
     *
     * @returns The matching 2D node value
     */
    async getNode2d(name: string): Promise<Node2d>;
    /**
     * Find a generator or 2D scene node by index or name.
     *
     * @param indexOrName The Node2d index or name to look up.
     *
     * @returns The matching 2D node value
     */
    async getNode2d(indexOrName: number | string): Promise<Node2d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getNode2d(request);
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Find a generator or 2D scene node by index or name.
     *
     * Synchronous variant of `getNode2d`.
     *
     * @param index The Node2d index to look up.
     *
     * @returns The matching 2D node value
     */
    getNode2dSync(index: number): Node2d;
    /**
     * Find a generator or 2D scene node by index or name.
     *
     * Synchronous variant of `getNode2d`.
     *
     * @param name The Node2d name to look up.
     *
     * @returns The matching 2D node value
     */
    getNode2dSync(name: string): Node2d;
    /**
     * Find a generator or 2D scene node by index or name.
     *
     * Synchronous variant of `getNode2d`.
     *
     * @param indexOrName The Node2d index or name to look up.
     *
     * @returns The matching 2D node value
     */
    getNode2dSync(indexOrName: number | string): Node2d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = syncBridgeCall(this.configuration, 'Generator.getNode2d', GeneratorObjectRequestToJSON(request), Node2dFromJSON);
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Find a generator or 3D scene node by index or name.
     *
     * @param index The Node3d index to look up.
     *
     * @returns The matching 3D node value
     */
    async getNode3d(index: number): Promise<Node3d>;
    /**
     * Find a generator or 3D scene node by index or name.
     *
     * @param name The Node3d name to look up.
     *
     * @returns The matching 3D node value
     */
    async getNode3d(name: string): Promise<Node3d>;
    /**
     * Find a generator or 3D scene node by index or name.
     *
     * @param indexOrName The Node3d index or name to look up.
     *
     * @returns The matching 3D node value
     */
    async getNode3d(indexOrName: number | string): Promise<Node3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getNode3d(request);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Find a generator or 3D scene node by index or name.
     *
     * Synchronous variant of `getNode3d`.
     *
     * @param index The Node3d index to look up.
     *
     * @returns The matching 3D node value
     */
    getNode3dSync(index: number): Node3d;
    /**
     * Find a generator or 3D scene node by index or name.
     *
     * Synchronous variant of `getNode3d`.
     *
     * @param name The Node3d name to look up.
     *
     * @returns The matching 3D node value
     */
    getNode3dSync(name: string): Node3d;
    /**
     * Find a generator or 3D scene node by index or name.
     *
     * Synchronous variant of `getNode3d`.
     *
     * @param indexOrName The Node3d index or name to look up.
     *
     * @returns The matching 3D node value
     */
    getNode3dSync(indexOrName: number | string): Node3d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = syncBridgeCall(this.configuration, 'Generator.getNode3d', GeneratorObjectRequestToJSON(request), Node3dFromJSON);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Find a object object in the generator's 2d scene by index or name.
     *
     * @param index The Object2d index to look up.
     *
     * @returns Find a object object in the generator's 2d scene by index or name.
     */
    async getObject2d(index: number): Promise<Object2d>;
    /**
     * Find a object object in the generator's 2d scene by index or name.
     *
     * @param name The Object2d name to look up.
     *
     * @returns Find a object object in the generator's 2d scene by index or name.
     */
    async getObject2d(name: string): Promise<Object2d>;
    /**
     * Find a object object in the generator's 2d scene by index or name.
     *
     * @param indexOrName The Object2d index or name to look up.
     *
     * @returns Find a object object in the generator's 2d scene by index or name.
     */
    async getObject2d(indexOrName: number | string): Promise<Object2d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getObject2d(request);
        return this.createValueClient('Object2d', value) as Object2d;
    }

    /**
     * Find a object object in the generator's 2d scene by index or name.
     *
     * Synchronous variant of `getObject2d`.
     *
     * @param index The Object2d index to look up.
     *
     * @returns Find a object object in the generator's 2d scene by index or name.
     */
    getObject2dSync(index: number): Object2d;
    /**
     * Find a object object in the generator's 2d scene by index or name.
     *
     * Synchronous variant of `getObject2d`.
     *
     * @param name The Object2d name to look up.
     *
     * @returns Find a object object in the generator's 2d scene by index or name.
     */
    getObject2dSync(name: string): Object2d;
    /**
     * Find a object object in the generator's 2d scene by index or name.
     *
     * Synchronous variant of `getObject2d`.
     *
     * @param indexOrName The Object2d index or name to look up.
     *
     * @returns Find a object object in the generator's 2d scene by index or name.
     */
    getObject2dSync(indexOrName: number | string): Object2d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = syncBridgeCall(this.configuration, 'Generator.getObject2d', GeneratorObjectRequestToJSON(request), Object2dFromJSON);
        return this.createValueClient('Object2d', value) as Object2d;
    }

    /**
     * Find a object object in the generator's 3d scene by index or name.
     *
     * @param index The Object3d index to look up.
     *
     * @returns Find a object object in the generator's 3d scene by index or name.
     */
    async getObject3d(index: number): Promise<Object3d>;
    /**
     * Find a object object in the generator's 3d scene by index or name.
     *
     * @param name The Object3d name to look up.
     *
     * @returns Find a object object in the generator's 3d scene by index or name.
     */
    async getObject3d(name: string): Promise<Object3d>;
    /**
     * Find a object object in the generator's 3d scene by index or name.
     *
     * @param indexOrName The Object3d index or name to look up.
     *
     * @returns Find a object object in the generator's 3d scene by index or name.
     */
    async getObject3d(indexOrName: number | string): Promise<Object3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getObject3d(request);
        return this.createValueClient('Object3d', value) as Object3d;
    }

    /**
     * Find a object object in the generator's 3d scene by index or name.
     *
     * Synchronous variant of `getObject3d`.
     *
     * @param index The Object3d index to look up.
     *
     * @returns Find a object object in the generator's 3d scene by index or name.
     */
    getObject3dSync(index: number): Object3d;
    /**
     * Find a object object in the generator's 3d scene by index or name.
     *
     * Synchronous variant of `getObject3d`.
     *
     * @param name The Object3d name to look up.
     *
     * @returns Find a object object in the generator's 3d scene by index or name.
     */
    getObject3dSync(name: string): Object3d;
    /**
     * Find a object object in the generator's 3d scene by index or name.
     *
     * Synchronous variant of `getObject3d`.
     *
     * @param indexOrName The Object3d index or name to look up.
     *
     * @returns Find a object object in the generator's 3d scene by index or name.
     */
    getObject3dSync(indexOrName: number | string): Object3d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = syncBridgeCall(this.configuration, 'Generator.getObject3d', GeneratorObjectRequestToJSON(request), Object3dFromJSON);
        return this.createValueClient('Object3d', value) as Object3d;
    }

    /**
     * Read image dimensions from a path relative to the project root.
     *
     * @param path The input file path.
     *
     * @returns The project image dimensions
     */
    async getProjectBitmap(path: string): Promise<BitmapInfo>;
    /**
     * Read image dimensions from a path relative to the project root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project image dimensions
     */
    async getProjectBitmap(options: PathOptions): Promise<BitmapInfo>;
    /**
     * Read image dimensions from a path relative to the project root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project image dimensions
     */
    async getProjectBitmap(...args: unknown[]): Promise<BitmapInfo> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`getProjectBitmap: unsupported arguments`);
              })();
        return this.api.getProjectBitmap(options);
    }

    /**
     * Read image dimensions from a path relative to the project root.
     *
     * Synchronous variant of `getProjectBitmap`.
     *
     * @param path The input file path.
     *
     * @returns The project image dimensions
     */
    getProjectBitmapSync(path: string): BitmapInfo;
    /**
     * Read image dimensions from a path relative to the project root.
     *
     * Synchronous variant of `getProjectBitmap`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project image dimensions
     */
    getProjectBitmapSync(options: PathOptions): BitmapInfo;
    /**
     * Read image dimensions from a path relative to the project root.
     *
     * Synchronous variant of `getProjectBitmap`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project image dimensions
     */
    getProjectBitmapSync(...args: unknown[]): BitmapInfo {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`getProjectBitmap: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Generator.getProjectBitmap', PathRequestToJSON(options), BitmapInfoFromJSON);
    }

    /**
     * Find a generator scene by index or name.
     *
     * @param index The Scene index to look up.
     *
     * @returns The matching scene value
     */
    async getScene(index: number): Promise<Scene2d>;
    /**
     * Find a generator scene by index or name.
     *
     * @param name The Scene name to look up.
     *
     * @returns The matching scene value
     */
    async getScene(name: string): Promise<Scene2d>;
    /**
     * Find a generator scene by index or name.
     *
     * @param indexOrName The Scene index or name to look up.
     *
     * @returns The matching scene value
     */
    async getScene(indexOrName: number | string): Promise<Scene2d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getScene(request);
        return this.createValueClient('Scene2d', value) as Scene2d;
    }

    /**
     * Find a generator scene by index or name.
     *
     * Synchronous variant of `getScene`.
     *
     * @param index The Scene index to look up.
     *
     * @returns The matching scene value
     */
    getSceneSync(index: number): Scene2d;
    /**
     * Find a generator scene by index or name.
     *
     * Synchronous variant of `getScene`.
     *
     * @param name The Scene name to look up.
     *
     * @returns The matching scene value
     */
    getSceneSync(name: string): Scene2d;
    /**
     * Find a generator scene by index or name.
     *
     * Synchronous variant of `getScene`.
     *
     * @param indexOrName The Scene index or name to look up.
     *
     * @returns The matching scene value
     */
    getSceneSync(indexOrName: number | string): Scene2d {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = syncBridgeCall(this.configuration, 'Generator.getScene', GeneratorObjectRequestToJSON(request), SceneFromJSON);
        return this.createValueClient('Scene2d', value) as Scene2d;
    }

    /**
     * Find the generator runtime's world by index or name.
     *
     * @returns The matching world value
     */
    async getWorld(): Promise<World>;
    /**
     * Find the generator runtime's world by index or name.
     *
     * @param index The World index to look up.
     *
     * @returns The matching world value
     */
    async getWorld(index: number): Promise<World>;
    /**
     * Find the generator runtime's world by index or name.
     *
     * @param name The World name to look up.
     *
     * @returns The matching world value
     */
    async getWorld(name: string): Promise<World>;
    /**
     * Find the generator runtime's world by index or name.
     *
     * @param indexOrName The World index or name to look up.
     *
     * @returns The matching world value
     */
    async getWorld(indexOrName?: number | string): Promise<World> {
        const request = indexOrName === undefined ? {} : typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getWorld(request);
        return this.createValueClient('World', value) as World;
    }

    /**
     * Find the generator runtime's world by index or name.
     *
     * Synchronous variant of `getWorld`.
     *
     * @returns The matching world value
     */
    getWorldSync(): World;
    /**
     * Find the generator runtime's world by index or name.
     *
     * Synchronous variant of `getWorld`.
     *
     * @param index The World index to look up.
     *
     * @returns The matching world value
     */
    getWorldSync(index: number): World;
    /**
     * Find the generator runtime's world by index or name.
     *
     * Synchronous variant of `getWorld`.
     *
     * @param name The World name to look up.
     *
     * @returns The matching world value
     */
    getWorldSync(name: string): World;
    /**
     * Find the generator runtime's world by index or name.
     *
     * Synchronous variant of `getWorld`.
     *
     * @param indexOrName The World index or name to look up.
     *
     * @returns The matching world value
     */
    getWorldSync(indexOrName?: number | string): World {
        const request = indexOrName === undefined ? {} : typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = syncBridgeCall(this.configuration, 'Generator.getWorld', GeneratorObjectRequestToJSON(request), WorldFromJSON);
        return this.createValueClient('World', value) as World;
    }

    /**
     * Return the hit objects from the loaded beatmap.
     *
     * @returns The active beatmap's hit objects
     */
    async hitObjects(): Promise<HitObjectsResult> {
        return this.api.hitObjects();
    }

    /**
     * Return the hit objects from the loaded beatmap.
     *
     * Synchronous variant of `hitObjects`.
     *
     * @returns The active beatmap's hit objects
     */
    hitObjectsSync(): HitObjectsResult {
        return syncBridgeCall(this.configuration, 'Generator.hitObjects', {}, HitObjectsResultFromJSON);
    }

    /**
     * Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
     *
     * @param path The input file path.
     *
     * @returns The sprite count after import
     */
    async importOsb(path: string): Promise<number>;
    /**
     * Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sprite count after import
     */
    async importOsb(options: PathOptions): Promise<number>;
    /**
     * Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sprite count after import
     */
    async importOsb(...args: unknown[]): Promise<number> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`importOsb: unsupported arguments`);
              })();
        return (await this.api.importOsb(options)).spriteCount;
    }

    /**
     * Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
     *
     * Synchronous variant of `importOsb`.
     *
     * @param path The input file path.
     *
     * @returns The sprite count after import
     */
    importOsbSync(path: string): number;
    /**
     * Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
     *
     * Synchronous variant of `importOsb`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sprite count after import
     */
    importOsbSync(options: PathOptions): number;
    /**
     * Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
     *
     * Synchronous variant of `importOsb`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sprite count after import
     */
    importOsbSync(...args: unknown[]): number {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`importOsb: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Generator.importOsb', PathRequestToJSON(options), ImportOsbResultFromJSON)).spriteCount;
    }

    /**
     * Return whether a path is registered as a generator dependency.
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a registered dependency
     */
    async isWatched(path: string): Promise<boolean>;
    /**
     * Return whether a path is registered as a generator dependency.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a registered dependency
     */
    async isWatched(options: PathOptions): Promise<boolean>;
    /**
     * Return whether a path is registered as a generator dependency.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a registered dependency
     */
    async isWatched(...args: unknown[]): Promise<boolean> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`isWatched: unsupported arguments`);
              })();
        return (await this.api.isWatched(options)).value;
    }

    /**
     * Return whether a path is registered as a generator dependency.
     *
     * Synchronous variant of `isWatched`.
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a registered dependency
     */
    isWatchedSync(path: string): boolean;
    /**
     * Return whether a path is registered as a generator dependency.
     *
     * Synchronous variant of `isWatched`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a registered dependency
     */
    isWatchedSync(options: PathOptions): boolean;
    /**
     * Return whether a path is registered as a generator dependency.
     *
     * Synchronous variant of `isWatched`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a registered dependency
     */
    isWatchedSync(...args: unknown[]): boolean {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`isWatched: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Generator.isWatched', PathRequestToJSON(options), BoolResultFromJSON)).value;
    }

    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * @param path The input file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    async loadAudio(path: string): Promise<number>;
    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    async loadAudio(options: PathOptions): Promise<number>;
    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    async loadAudio(...args: unknown[]): Promise<number> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`loadAudio: unsupported arguments`);
              })();
        return (await this.api.loadAudio(options)).audioDuration;
    }

    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * Synchronous variant of `loadAudio`.
     *
     * @param path The input file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    loadAudioSync(path: string): number;
    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * Synchronous variant of `loadAudio`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    loadAudioSync(options: PathOptions): number;
    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * Synchronous variant of `loadAudio`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    loadAudioSync(...args: unknown[]): number {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`loadAudio: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Generator.loadAudio', PathRequestToJSON(options), AudioDurationResultFromJSON)).audioDuration;
    }

    /**
     * Parse .osu text and make it the active beatmap.
     *
     * @param text The text payload.
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmap(text: string): Promise<LoadBeatmapResult>;
    /**
     * Parse .osu text and make it the active beatmap.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmap(options: TextRequestOptions): Promise<LoadBeatmapResult>;
    /**
     * Parse .osu text and make it the active beatmap.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmap(...args: unknown[]): Promise<LoadBeatmapResult> {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`loadBeatmap: unsupported arguments`);
              })();
        return this.api.loadBeatmap(options);
    }

    /**
     * Parse .osu text and make it the active beatmap.
     *
     * Synchronous variant of `loadBeatmap`.
     *
     * @param text The text payload.
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmapSync(text: string): LoadBeatmapResult;
    /**
     * Parse .osu text and make it the active beatmap.
     *
     * Synchronous variant of `loadBeatmap`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmapSync(options: TextRequestOptions): LoadBeatmapResult;
    /**
     * Parse .osu text and make it the active beatmap.
     *
     * Synchronous variant of `loadBeatmap`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmapSync(...args: unknown[]): LoadBeatmapResult {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`loadBeatmap: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Generator.loadBeatmap', TextRequestToJSON(options), LoadBeatmapResultFromJSON);
    }

    /**
     * Parse a .osu file and make it the active beatmap.
     *
     * @param path The input file path.
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmapFile(path: string): Promise<LoadBeatmapResult>;
    /**
     * Parse a .osu file and make it the active beatmap.
     *
     * @param options A request carrying a single file path.
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmapFile(options: PathOptions): Promise<LoadBeatmapResult>;
    /**
     * Parse a .osu file and make it the active beatmap.
     *
     * @param options A request carrying a single file path.
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmapFile(...args: unknown[]): Promise<LoadBeatmapResult> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`loadBeatmapFile: unsupported arguments`);
              })();
        return this.api.loadBeatmapFile(options);
    }

    /**
     * Parse a .osu file and make it the active beatmap.
     *
     * Synchronous variant of `loadBeatmapFile`.
     *
     * @param path The input file path.
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmapFileSync(path: string): LoadBeatmapResult;
    /**
     * Parse a .osu file and make it the active beatmap.
     *
     * Synchronous variant of `loadBeatmapFile`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmapFileSync(options: PathOptions): LoadBeatmapResult;
    /**
     * Parse a .osu file and make it the active beatmap.
     *
     * Synchronous variant of `loadBeatmapFile`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns A summary of the loaded beatmap
     */
    loadBeatmapFileSync(...args: unknown[]): LoadBeatmapResult {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`loadBeatmapFile: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Generator.loadBeatmapFile', PathRequestToJSON(options), LoadBeatmapResultFromJSON);
    }

    /**
     * Load every .osu file from a mapset directory into the context.
     *
     * @param path The input file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    async loadMapset(path: string): Promise<BeatmapsResult>;
    /**
     * Load every .osu file from a mapset directory into the context.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    async loadMapset(options: PathOptions): Promise<BeatmapsResult>;
    /**
     * Load every .osu file from a mapset directory into the context.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    async loadMapset(...args: unknown[]): Promise<BeatmapsResult> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`loadMapset: unsupported arguments`);
              })();
        return this.api.loadMapset(options);
    }

    /**
     * Load every .osu file from a mapset directory into the context.
     *
     * Synchronous variant of `loadMapset`.
     *
     * @param path The input file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    loadMapsetSync(path: string): BeatmapsResult;
    /**
     * Load every .osu file from a mapset directory into the context.
     *
     * Synchronous variant of `loadMapset`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    loadMapsetSync(options: PathOptions): BeatmapsResult;
    /**
     * Load every .osu file from a mapset directory into the context.
     *
     * Synchronous variant of `loadMapset`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    loadMapsetSync(...args: unknown[]): BeatmapsResult {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`loadMapset: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Generator.loadMapset', PathRequestToJSON(options), BeatmapsResultFromJSON);
    }

    /**
     * Append a line to the generator log.
     *
     * @param text The text payload.
     *
     * @returns The line was appended to the generator log
     */
    async log(text: string): Promise<void>;
    /**
     * Append a line to the generator log.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The line was appended to the generator log
     */
    async log(options: TextRequestOptions): Promise<void>;
    /**
     * Append a line to the generator log.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The line was appended to the generator log
     */
    async log(...args: unknown[]): Promise<void> {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`log: unsupported arguments`);
              })();
        await this.api.log(options);
    }

    /**
     * Append a line to the generator log.
     *
     * Synchronous variant of `log`.
     *
     * @param text The text payload.
     *
     * @returns The line was appended to the generator log
     */
    logSync(text: string): void;
    /**
     * Append a line to the generator log.
     *
     * Synchronous variant of `log`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The line was appended to the generator log
     */
    logSync(options: TextRequestOptions): void;
    /**
     * Append a line to the generator log.
     *
     * Synchronous variant of `log`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The line was appended to the generator log
     */
    logSync(...args: unknown[]): void {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`log: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Generator.log', TextRequestToJSON(options), OkResultFromJSON);
    }

    /**
     * Return the accumulated generator log text.
     *
     * @returns The generator log text
     */
    async logText(): Promise<string> {
        return (await this.api.logText()).value;
    }

    /**
     * Return the accumulated generator log text.
     *
     * Synchronous variant of `logText`.
     *
     * @returns The generator log text
     */
    logTextSync(): string {
        return (syncBridgeCall(this.configuration, 'Generator.logText', {}, StringResultFromJSON)).value;
    }

    /**
     * Return a deterministic random number in the requested range.
     *
     * @param min The inclusive lower bound.
     * @param max The exclusive upper bound.
     *
     * @returns A deterministic random value
     */
    async random(min: number, max: number): Promise<number>;
    /**
     * Return a deterministic random number in the requested range.
     *
     * @param options A deterministic random request.
     *
     * @returns A deterministic random value
     */
    async random(options: RandomOptions): Promise<number>;
    /**
     * Return a deterministic random number in the requested range.
     *
     * @param options A deterministic random request.
     *
     * @returns A deterministic random value
     */
    async random(...args: unknown[]): Promise<number> {
        const options: RandomOptions =
            args.length === 1 && isRandomOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ min: args[0], max: args[1] } as RandomOptions)
            : (() => {
                  throw new TypeError(`random: unsupported arguments`);
              })();
        return (await this.api.random(options)).value;
    }

    /**
     * Return a deterministic random number in the requested range.
     *
     * Synchronous variant of `random`.
     *
     * @param min The inclusive lower bound.
     * @param max The exclusive upper bound.
     *
     * @returns A deterministic random value
     */
    randomSync(min: number, max: number): number;
    /**
     * Return a deterministic random number in the requested range.
     *
     * Synchronous variant of `random`.
     *
     * @param options A deterministic random request.
     *
     * @returns A deterministic random value
     */
    randomSync(options: RandomOptions): number;
    /**
     * Return a deterministic random number in the requested range.
     *
     * Synchronous variant of `random`.
     *
     * @param options A deterministic random request.
     *
     * @returns A deterministic random value
     */
    randomSync(...args: unknown[]): number {
        const options: RandomOptions =
            args.length === 1 && isRandomOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ min: args[0], max: args[1] } as RandomOptions)
            : (() => {
                  throw new TypeError(`random: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Generator.random', RandomRequestToJSON(options), RandomResultFromJSON)).value;
    }

    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * @param min The inclusive lower bound.
     * @param max The exclusive upper bound.
     *
     * @returns A deterministic random integer in min..max
     */
    async randomInt(min: number, max: number): Promise<IntResult>;
    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * @param options An integer random request (`min..max` with an exclusive upper bound).
     *
     * @returns A deterministic random integer in min..max
     */
    async randomInt(options: RandomIntOptions): Promise<IntResult>;
    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * @param options An integer random request (`min..max` with an exclusive upper bound).
     *
     * @returns A deterministic random integer in min..max
     */
    async randomInt(...args: unknown[]): Promise<IntResult> {
        const options: RandomIntOptions =
            args.length === 1 && isRandomIntOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ min: args[0], max: args[1] } as RandomIntOptions)
            : (() => {
                  throw new TypeError(`randomInt: unsupported arguments`);
              })();
        return this.api.randomInt(options);
    }

    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * Synchronous variant of `randomInt`.
     *
     * @param min The inclusive lower bound.
     * @param max The exclusive upper bound.
     *
     * @returns A deterministic random integer in min..max
     */
    randomIntSync(min: number, max: number): IntResult;
    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * Synchronous variant of `randomInt`.
     *
     * @param options An integer random request (`min..max` with an exclusive upper bound).
     *
     * @returns A deterministic random integer in min..max
     */
    randomIntSync(options: RandomIntOptions): IntResult;
    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * Synchronous variant of `randomInt`.
     *
     * @param options An integer random request (`min..max` with an exclusive upper bound).
     *
     * @returns A deterministic random integer in min..max
     */
    randomIntSync(...args: unknown[]): IntResult {
        const options: RandomIntOptions =
            args.length === 1 && isRandomIntOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ min: args[0], max: args[1] } as RandomIntOptions)
            : (() => {
                  throw new TypeError(`randomInt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Generator.randomInt', RandomIntRequestToJSON(options), IntResultFromJSON);
    }

    /**
     * Return the current deterministic RNG seed.
     *
     * @returns The current RNG seed
     */
    async randomSeed(): Promise<SeedResult> {
        return this.api.randomSeed();
    }

    /**
     * Return the current deterministic RNG seed.
     *
     * Synchronous variant of `randomSeed`.
     *
     * @returns The current RNG seed
     */
    randomSeedSync(): SeedResult {
        return syncBridgeCall(this.configuration, 'Generator.randomSeed', {}, SeedResultFromJSON);
    }

    /**
     * Read a text file relative to the mapset root.
     *
     * @param path The input file path.
     *
     * @returns The mapset file's text contents
     */
    async readMapsetFile(path: string): Promise<string>;
    /**
     * Read a text file relative to the mapset root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset file's text contents
     */
    async readMapsetFile(options: PathOptions): Promise<string>;
    /**
     * Read a text file relative to the mapset root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset file's text contents
     */
    async readMapsetFile(...args: unknown[]): Promise<string> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readMapsetFile: unsupported arguments`);
              })();
        return (await this.api.readMapsetFile(options)).value;
    }

    /**
     * Read a text file relative to the mapset root.
     *
     * Synchronous variant of `readMapsetFile`.
     *
     * @param path The input file path.
     *
     * @returns The mapset file's text contents
     */
    readMapsetFileSync(path: string): string;
    /**
     * Read a text file relative to the mapset root.
     *
     * Synchronous variant of `readMapsetFile`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset file's text contents
     */
    readMapsetFileSync(options: PathOptions): string;
    /**
     * Read a text file relative to the mapset root.
     *
     * Synchronous variant of `readMapsetFile`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset file's text contents
     */
    readMapsetFileSync(...args: unknown[]): string {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readMapsetFile: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Generator.readMapsetFile', PathRequestToJSON(options), StringResultFromJSON)).value;
    }

    /**
     * Read a text file relative to the project root.
     *
     * @param path The input file path.
     *
     * @returns The project file's text contents
     */
    async readProjectFile(path: string): Promise<string>;
    /**
     * Read a text file relative to the project root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project file's text contents
     */
    async readProjectFile(options: PathOptions): Promise<string>;
    /**
     * Read a text file relative to the project root.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project file's text contents
     */
    async readProjectFile(...args: unknown[]): Promise<string> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readProjectFile: unsupported arguments`);
              })();
        return (await this.api.readProjectFile(options)).value;
    }

    /**
     * Read a text file relative to the project root.
     *
     * Synchronous variant of `readProjectFile`.
     *
     * @param path The input file path.
     *
     * @returns The project file's text contents
     */
    readProjectFileSync(path: string): string;
    /**
     * Read a text file relative to the project root.
     *
     * Synchronous variant of `readProjectFile`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project file's text contents
     */
    readProjectFileSync(options: PathOptions): string;
    /**
     * Read a text file relative to the project root.
     *
     * Synchronous variant of `readProjectFile`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project file's text contents
     */
    readProjectFileSync(...args: unknown[]): string {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readProjectFile: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Generator.readProjectFile', PathRequestToJSON(options), StringResultFromJSON)).value;
    }

    /**
     * Restore the storyboard to the most recent transaction snapshot.
     *
     * @returns Whether a transaction was rolled back
     */
    async rollbackTransaction(): Promise<boolean> {
        return (await this.api.rollbackTransaction()).value;
    }

    /**
     * Restore the storyboard to the most recent transaction snapshot.
     *
     * Synchronous variant of `rollbackTransaction`.
     *
     * @returns Whether a transaction was rolled back
     */
    rollbackTransactionSync(): boolean {
        return (syncBridgeCall(this.configuration, 'Generator.rollbackTransaction', {}, BoolResultFromJSON)).value;
    }

    /**
     * Return the generator's configured command sampling.
     *
     * @returns The configured command sampling
     */
    async sampling(): Promise<CommandSampling> {
        return this.api.sampling();
    }

    /**
     * Return the generator's configured command sampling.
     *
     * Synchronous variant of `sampling`.
     *
     * @returns The configured command sampling
     */
    samplingSync(): CommandSampling {
        return syncBridgeCall(this.configuration, 'Generator.sampling', {}, CommandSamplingFromJSON);
    }

    /**
     * Return the scenes created in the runtime and their count.
     *
     * @returns The runtime's scenes and count
     */
    async scenes(): Promise<SceneListResult> {
        return this.api.scenes();
    }

    /**
     * Return the scenes created in the runtime and their count.
     *
     * Synchronous variant of `scenes`.
     *
     * @returns The runtime's scenes and count
     */
    scenesSync(): SceneListResult {
        return syncBridgeCall(this.configuration, 'Generator.scenes', {}, SceneListResultFromJSON);
    }

    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * @param seed The new RNG seed.
     *
     * @returns The applied RNG seed
     */
    async seed(seed: number): Promise<SeedResult>;
    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * @param options Set the deterministic RNG seed.
     *
     * @returns The applied RNG seed
     */
    async seed(options: RandomSeedOptions): Promise<SeedResult>;
    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * @param options Set the deterministic RNG seed.
     *
     * @returns The applied RNG seed
     */
    async seed(...args: unknown[]): Promise<SeedResult> {
        const options: RandomSeedOptions =
            args.length === 1 && isRandomSeedOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ seed: args[0] } as RandomSeedOptions)
            : (() => {
                  throw new TypeError(`seed: unsupported arguments`);
              })();
        return this.api.seed(options);
    }

    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * Synchronous variant of `seed`.
     *
     * @param seed The new RNG seed.
     *
     * @returns The applied RNG seed
     */
    seedSync(seed: number): SeedResult;
    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * Synchronous variant of `seed`.
     *
     * @param options Set the deterministic RNG seed.
     *
     * @returns The applied RNG seed
     */
    seedSync(options: RandomSeedOptions): SeedResult;
    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * Synchronous variant of `seed`.
     *
     * @param options Set the deterministic RNG seed.
     *
     * @returns The applied RNG seed
     */
    seedSync(...args: unknown[]): SeedResult {
        const options: RandomSeedOptions =
            args.length === 1 && isRandomSeedOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ seed: args[0] } as RandomSeedOptions)
            : (() => {
                  throw new TypeError(`seed: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Generator.seed', RandomSeedRequestToJSON(options), SeedResultFromJSON);
    }

    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    async selectBeatmap(name: string): Promise<boolean>;
    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    async selectBeatmap(options: BeatmapNameOptions): Promise<boolean>;
    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    async selectBeatmap(...args: unknown[]): Promise<boolean> {
        const options: BeatmapNameOptions =
            args.length === 1 && isBeatmapNameOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as BeatmapNameOptions)
            : (() => {
                  throw new TypeError(`selectBeatmap: unsupported arguments`);
              })();
        return (await this.api.selectBeatmap(options)).value;
    }

    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * Synchronous variant of `selectBeatmap`.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    selectBeatmapSync(name: string): boolean;
    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * Synchronous variant of `selectBeatmap`.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    selectBeatmapSync(options: BeatmapNameOptions): boolean;
    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * Synchronous variant of `selectBeatmap`.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    selectBeatmapSync(...args: unknown[]): boolean {
        const options: BeatmapNameOptions =
            args.length === 1 && isBeatmapNameOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as BeatmapNameOptions)
            : (() => {
                  throw new TypeError(`selectBeatmap: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Generator.selectBeatmap', BeatmapNameRequestToJSON(options), BoolResultFromJSON)).value;
    }

    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     *
     * @returns Whether the difficulty was selected
     */
    async selectDifficulty(difficulty: string): Promise<boolean>;
    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param options The remaining options (`mapset`, `timeline`).
     *
     * @returns Whether the difficulty was selected
     */
    async selectDifficulty(difficulty: string, options?: Omit<GeneratorSelectDifficultyOptions, 'difficulty'>): Promise<boolean>;
    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param options A generator runtime difficulty selection request.
     *
     * @returns Whether the difficulty was selected
     */
    async selectDifficulty(options: GeneratorSelectDifficultyOptions): Promise<boolean>;
    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param options A generator runtime difficulty selection request.
     *
     * @returns Whether the difficulty was selected
     */
    async selectDifficulty(...args: unknown[]): Promise<boolean> {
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
        return (await this.api.selectDifficulty(options)).value;
    }

    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * Synchronous variant of `selectDifficulty`.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     *
     * @returns Whether the difficulty was selected
     */
    selectDifficultySync(difficulty: string): boolean;
    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * Synchronous variant of `selectDifficulty`.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param options The remaining options (`mapset`, `timeline`).
     *
     * @returns Whether the difficulty was selected
     */
    selectDifficultySync(difficulty: string, options?: Omit<GeneratorSelectDifficultyOptions, 'difficulty'>): boolean;
    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * Synchronous variant of `selectDifficulty`.
     *
     * @param options A generator runtime difficulty selection request.
     *
     * @returns Whether the difficulty was selected
     */
    selectDifficultySync(options: GeneratorSelectDifficultyOptions): boolean;
    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * Synchronous variant of `selectDifficulty`.
     *
     * @param options A generator runtime difficulty selection request.
     *
     * @returns Whether the difficulty was selected
     */
    selectDifficultySync(...args: unknown[]): boolean {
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
        return (syncBridgeCall(this.configuration, 'Generator.selectDifficulty', GeneratorSelectDifficultyRequestToJSON(options), BoolResultFromJSON)).value;
    }

    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * @param name The mapset name to activate.
     *
     * @returns Whether the mapset was selected
     */
    async selectMapset(name: string): Promise<boolean>;
    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * @param name The mapset name to activate.
     * @param options The remaining options (`timeline`).
     *
     * @returns Whether the mapset was selected
     */
    async selectMapset(name: string, options?: Omit<GeneratorSelectMapsetOptions, 'name'>): Promise<boolean>;
    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * @param options A generator runtime mapset selection request.
     *
     * @returns Whether the mapset was selected
     */
    async selectMapset(options: GeneratorSelectMapsetOptions): Promise<boolean>;
    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * @param options A generator runtime mapset selection request.
     *
     * @returns Whether the mapset was selected
     */
    async selectMapset(...args: unknown[]): Promise<boolean> {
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
        return (await this.api.selectMapset(options)).value;
    }

    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * Synchronous variant of `selectMapset`.
     *
     * @param name The mapset name to activate.
     *
     * @returns Whether the mapset was selected
     */
    selectMapsetSync(name: string): boolean;
    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * Synchronous variant of `selectMapset`.
     *
     * @param name The mapset name to activate.
     * @param options The remaining options (`timeline`).
     *
     * @returns Whether the mapset was selected
     */
    selectMapsetSync(name: string, options?: Omit<GeneratorSelectMapsetOptions, 'name'>): boolean;
    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * Synchronous variant of `selectMapset`.
     *
     * @param options A generator runtime mapset selection request.
     *
     * @returns Whether the mapset was selected
     */
    selectMapsetSync(options: GeneratorSelectMapsetOptions): boolean;
    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * Synchronous variant of `selectMapset`.
     *
     * @param options A generator runtime mapset selection request.
     *
     * @returns Whether the mapset was selected
     */
    selectMapsetSync(...args: unknown[]): boolean {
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
        return (syncBridgeCall(this.configuration, 'Generator.selectMapset', GeneratorSelectMapsetRequestToJSON(options), BoolResultFromJSON)).value;
    }

    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @returns Whether a matching timeline was selected
     */
    async selectTimeline(): Promise<boolean>;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @param index The timeline index to select (by list position when `name` is absent).
     *
     * @returns Whether a matching timeline was selected
     */
    async selectTimeline(index: number | null): Promise<boolean>;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @param index The timeline index to select (by list position when `name` is absent).
     * @param options The remaining options (`name`).
     *
     * @returns Whether a matching timeline was selected
     */
    async selectTimeline(index: number | null, options?: Omit<GeneratorTimelineSelectOptions, 'index'>): Promise<boolean>;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @param options A generator runtime timeline reference/selection request.
     *
     * @returns Whether a matching timeline was selected
     */
    async selectTimeline(options: GeneratorTimelineSelectOptions): Promise<boolean>;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @param options A generator runtime timeline reference/selection request.
     *
     * @returns Whether a matching timeline was selected
     */
    async selectTimeline(...args: unknown[]): Promise<boolean> {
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
        return (await this.api.selectTimeline(options)).value;
    }

    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * Synchronous variant of `selectTimeline`.
     *
     * @returns Whether a matching timeline was selected
     */
    selectTimelineSync(): boolean;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * Synchronous variant of `selectTimeline`.
     *
     * @param index The timeline index to select (by list position when `name` is absent).
     *
     * @returns Whether a matching timeline was selected
     */
    selectTimelineSync(index: number | null): boolean;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * Synchronous variant of `selectTimeline`.
     *
     * @param index The timeline index to select (by list position when `name` is absent).
     * @param options The remaining options (`name`).
     *
     * @returns Whether a matching timeline was selected
     */
    selectTimelineSync(index: number | null, options?: Omit<GeneratorTimelineSelectOptions, 'index'>): boolean;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * Synchronous variant of `selectTimeline`.
     *
     * @param options A generator runtime timeline reference/selection request.
     *
     * @returns Whether a matching timeline was selected
     */
    selectTimelineSync(options: GeneratorTimelineSelectOptions): boolean;
    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * Synchronous variant of `selectTimeline`.
     *
     * @param options A generator runtime timeline reference/selection request.
     *
     * @returns Whether a matching timeline was selected
     */
    selectTimelineSync(...args: unknown[]): boolean {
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
        return (syncBridgeCall(this.configuration, 'Generator.selectTimeline', GeneratorTimelineSelectRequestToJSON(options), BoolResultFromJSON)).value;
    }

    /**
     * Replace the generator log text.
     *
     * @param text The text payload.
     *
     * @returns The generator log text was replaced
     */
    async setLog(text: string): Promise<void>;
    /**
     * Replace the generator log text.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The generator log text was replaced
     */
    async setLog(options: TextRequestOptions): Promise<void>;
    /**
     * Replace the generator log text.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The generator log text was replaced
     */
    async setLog(...args: unknown[]): Promise<void> {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`setLog: unsupported arguments`);
              })();
        await this.api.setLog(options);
    }

    /**
     * Replace the generator log text.
     *
     * Synchronous variant of `setLog`.
     *
     * @param text The text payload.
     *
     * @returns The generator log text was replaced
     */
    setLogSync(text: string): void;
    /**
     * Replace the generator log text.
     *
     * Synchronous variant of `setLog`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The generator log text was replaced
     */
    setLogSync(options: TextRequestOptions): void;
    /**
     * Replace the generator log text.
     *
     * Synchronous variant of `setLog`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The generator log text was replaced
     */
    setLogSync(...args: unknown[]): void {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`setLog: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Generator.setLog', TextRequestToJSON(options), OkResultFromJSON);
    }

    /**
     * Return the number of sprites in the generated storyboard.
     *
     * @returns The storyboard sprite count
     */
    async spriteCount(): Promise<number> {
        return (await this.api.spriteCount()).spriteCount;
    }

    /**
     * Return the number of sprites in the generated storyboard.
     *
     * Synchronous variant of `spriteCount`.
     *
     * @returns The storyboard sprite count
     */
    spriteCountSync(): number {
        return (syncBridgeCall(this.configuration, 'Generator.spriteCount', {}, SpriteCountResultFromJSON)).spriteCount;
    }

    /**
     * Return the current storyboard model built by the generator.
     *
     * @returns The built storyboard model
     */
    async storyboard(): Promise<Storyboard> {
        return this.api.storyboard();
    }

    /**
     * Return the current storyboard model built by the generator.
     *
     * Synchronous variant of `storyboard`.
     *
     * @returns The built storyboard model
     */
    storyboardSync(): Storyboard {
        return syncBridgeCall(this.configuration, 'Generator.storyboard', {}, StoryboardFromJSON);
    }

    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active red timing point
     */
    async timingPointAt(time: number): Promise<ControlPointModel>;
    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active red timing point
     */
    async timingPointAt(options: TimeOptions): Promise<ControlPointModel>;
    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active red timing point
     */
    async timingPointAt(...args: unknown[]): Promise<ControlPointModel> {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`timingPointAt: unsupported arguments`);
              })();
        return this.api.timingPointAt(options);
    }

    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * Synchronous variant of `timingPointAt`.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active red timing point
     */
    timingPointAtSync(time: number): ControlPointModel;
    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * Synchronous variant of `timingPointAt`.
     *
     * @param options A time query.
     *
     * @returns The active red timing point
     */
    timingPointAtSync(options: TimeOptions): ControlPointModel;
    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * Synchronous variant of `timingPointAt`.
     *
     * @param options A time query.
     *
     * @returns The active red timing point
     */
    timingPointAtSync(...args: unknown[]): ControlPointModel {
        const options: TimeOptions =
            args.length === 1 && isTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as TimeOptions)
            : (() => {
                  throw new TypeError(`timingPointAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Generator.timingPointAt', TimeRequestToJSON(options), ControlPointFromJSON);
    }

    /**
     * Return the red timing points from the loaded beatmap.
     *
     * @returns The active beatmap's red timing points
     */
    async timingPoints(): Promise<TimingPointsResult> {
        return this.api.timingPoints();
    }

    /**
     * Return the red timing points from the loaded beatmap.
     *
     * Synchronous variant of `timingPoints`.
     *
     * @returns The active beatmap's red timing points
     */
    timingPointsSync(): TimingPointsResult {
        return syncBridgeCall(this.configuration, 'Generator.timingPoints', {}, TimingPointsResultFromJSON);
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
    async timingTicks(startTime: number, endTime: number, snapDivisor: number): Promise<TimingTicksResult>;
    /**
     * Generate timing ticks over a span using the loaded beatmap.
     *
     * @param options A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(options: TimingTickSpanOptions): Promise<TimingTicksResult>;
    /**
     * Generate timing ticks over a span using the loaded beatmap.
     *
     * @param options A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(...args: unknown[]): Promise<TimingTicksResult> {
        const options: TimingTickSpanOptions =
            args.length === 1 && isTimingTickSpanOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ startTime: args[0], endTime: args[1], snapDivisor: args[2] } as TimingTickSpanOptions)
            : (() => {
                  throw new TypeError(`timingTicks: unsupported arguments`);
              })();
        return this.api.timingTicks(options);
    }

    /**
     * Generate timing ticks over a span using the loaded beatmap.
     *
     * Synchronous variant of `timingTicks`.
     *
     * @param startTime The range start time in milliseconds.
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     *
     * @returns The timing ticks in the requested range
     */
    timingTicksSync(startTime: number, endTime: number, snapDivisor: number): TimingTicksResult;
    /**
     * Generate timing ticks over a span using the loaded beatmap.
     *
     * Synchronous variant of `timingTicks`.
     *
     * @param options A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @returns The timing ticks in the requested range
     */
    timingTicksSync(options: TimingTickSpanOptions): TimingTicksResult;
    /**
     * Generate timing ticks over a span using the loaded beatmap.
     *
     * Synchronous variant of `timingTicks`.
     *
     * @param options A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @returns The timing ticks in the requested range
     */
    timingTicksSync(...args: unknown[]): TimingTicksResult {
        const options: TimingTickSpanOptions =
            args.length === 1 && isTimingTickSpanOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ startTime: args[0], endTime: args[1], snapDivisor: args[2] } as TimingTickSpanOptions)
            : (() => {
                  throw new TypeError(`timingTicks: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Generator.timingTicks', TimingTickSpanRequestToJSON(options), TimingTicksResultFromJSON);
    }

    /**
     * Return the runtime's single world, or null when no world has been created yet.
     *
     * @returns The runtime's world, or null
     */
    async world(): Promise<OptionalWorldResult> {
        return this.api.world();
    }

    /**
     * Return the runtime's single world, or null when no world has been created yet.
     *
     * Synchronous variant of `world`.
     *
     * @returns The runtime's world, or null
     */
    worldSync(): OptionalWorldResult {
        return syncBridgeCall(this.configuration, 'Generator.world', {}, OptionalWorldResultFromJSON);
    }
}
