import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import type { GeneratorAPI } from '../../../../api/storyboard/GeneratorAPI';
import type { ActiveItemResult } from '../../../../models/api/timeline/ActiveItemResult';
import type { Beatmap as BeatmapModel } from '../../../../models/beatmap/Beatmap';
import type { BeatmapBreak } from '../../../../models/beatmap/BeatmapBreak';
import type { BeatmapsResult } from '../../../../models/api/beatmap/BeatmapsResult';
import type { BitmapInfo } from '../../../../models/image/BitmapInfo';
import type { Camera3dKind } from '../../../../models/scene/Camera3dKind';
import type { Color4 } from '../../../../models/color/Color4';
import type { ControlPoint as ControlPointModel } from '../../../../models/beatmap/ControlPoint';
import type { ControlPointsResult } from '../../../../models/api/beatmap/ControlPointsResult';
import type { FftResult } from '../../../../models/api/audio/FftResult';
import type { FilesystemContext } from '../../../../models/core/FilesystemContext';
import type { GeneratorContextInfo } from '../../../../models/storyboard/GeneratorContextInfo';
import type { HitObject } from '../../../../models/beatmap/HitObject';
import type { HitObjectsResult } from '../../../../models/api/beatmap/HitObjectsResult';
import type { IntResult } from '../../../../models/api/core/IntResult';
import type { Keyframe1 } from '../../../../models/keyframe/Keyframe1';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { Keyframe4 } from '../../../../models/keyframe/Keyframe4';
import type { LoadBeatmapResult } from '../../../../models/api/beatmap/LoadBeatmapResult';
import type { Mapset } from '../../../../models/timeline/Mapset';
import type { Node3d as Node3dModel } from '../../../../models/storyboard/Node3d';
import type { OptionalWorldResult } from '../../../../models/api/scene/OptionalWorldResult';
import type { OsbEasing } from '../../../../models/easing/OsbEasing';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { SampleSet } from '../../../../models/beatmap/SampleSet';
import type { Scene } from '../../../../models/scene/Scene';
import type { SceneListResult } from '../../../../models/api/scene/SceneListResult';
import type { SeedResult } from '../../../../models/api/core/SeedResult';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { TimelineContext } from '../../../../models/timeline/TimelineContext';
import type { TimelineContextInfo } from '../../../../models/timeline/TimelineContextInfo';
import type { TimingPointsResult } from '../../../../models/api/beatmap/TimingPointsResult';
import type { TimingTicksResult } from '../../../../models/api/beatmap/TimingTicksResult';
import type { TransformTimeline3d } from '../../../../models/storyboard/TransformTimeline3d';
import type { WorldSpace } from '../../../../models/scene/WorldSpace';
import type { Animation2d } from '../../../runtime/storyboard/Animation2d';
import type { Animation3d } from '../../../runtime/storyboard/Animation3d';
import type { Audio } from '../../../runtime/Audio';
import type { Beatmap } from '../../../runtime/beatmap/Beatmap';
import type { Camera2d } from '../../../runtime/scene/Camera2d';
import type { Camera3d } from '../../../runtime/scene/Camera3d';
import type { ControlPoint } from '../../../runtime/beatmap/ControlPoint';
import type { Group } from '../../../runtime/storyboard/Group';
import type { Layer } from '../../../runtime/storyboard/Layer';
import type { Layer2d } from '../../../runtime/storyboard/Layer2d';
import type { Layer3d } from '../../../runtime/storyboard/Layer3d';
import type { Line2d } from '../../../runtime/storyboard/Line2d';
import type { Line3d } from '../../../runtime/storyboard/Line3d';
import type { Mesh2d } from '../../../runtime/storyboard/Mesh2d';
import type { Mesh3d } from '../../../runtime/storyboard/Mesh3d';
import type { Node2d } from '../../../runtime/storyboard/Node2d';
import type { Node3d } from '../../../runtime/storyboard/Node3d';
import type { Object2d } from '../../../runtime/storyboard/Object2d';
import type { Object3d } from '../../../runtime/storyboard/Object3d';
import type { Scene2d } from '../../../runtime/scene/Scene2d';
import type { Scene3d } from '../../../runtime/scene/Scene3d';
import type { Sprite } from '../../../runtime/storyboard/Sprite';
import type { Sprite2d } from '../../../runtime/storyboard/Sprite2d';
import type { Sprite3d } from '../../../runtime/storyboard/Sprite3d';
import type { StoryboardObjectGenerator } from '../../../runtime/storyboard/StoryboardObjectGenerator';
import type { StoryboardObjectScene2d } from '../../../runtime/scene/StoryboardObjectScene2d';
import type { StoryboardObjectScene3d } from '../../../runtime/scene/StoryboardObjectScene3d';
import type { Triangle2d } from '../../../runtime/storyboard/Triangle2d';
import type { Triangle3d } from '../../../runtime/storyboard/Triangle3d';
import type { World } from '../../../runtime/scene/World';
import type { World2d } from '../../../runtime/scene/World2d';
import type { World3d } from '../../../runtime/scene/World3d';
import type { BeatmapCreateOptions, BeatmapNameOptions, ControlPointCreateOptions, FftFrequencyOptions, GeneratorAssignDifficultyOptions, GeneratorAssignMapsetOptions, GeneratorCamera2dCreateOptions, GeneratorCamera3dCreateOptions, GeneratorContextOptions, GeneratorSelectDifficultyOptions, GeneratorSelectMapsetOptions, GeneratorTimelineCreateOptions, GeneratorTimelineInfoOptions, GeneratorTimelineSelectOptions, GetFftOptions, LayerHandleOptions, Node2dCreateOptions, Node3dCreateOptions, PathOptions, RandomIntOptions, RandomOptions, RandomSeedOptions, SceneCreateOptions, SceneGenerateOptions, TextRequestOptions, TimeOptions, TimingTickSpanOptions, WorldCreateOptions } from '../../../options';
import type { IOContext } from '@tochii/osb-sdk-wasm/types';
import { isBeatmapCreateOptions, isBeatmapNameOptions, isControlPointCreateOptions, isFftFrequencyOptions, isGeneratorAssignDifficultyOptions, isGeneratorAssignMapsetOptions, isGeneratorCamera2dCreateOptions, isGeneratorCamera3dCreateOptions, isGeneratorContextOptions, isGeneratorSelectDifficultyOptions, isGeneratorSelectMapsetOptions, isGeneratorTimelineCreateOptions, isGeneratorTimelineInfoOptions, isGeneratorTimelineSelectOptions, isGetFftOptions, isLayerHandleOptions, isNode2dCreateOptions, isNode3dCreateOptions, isPathOptions, isRandomIntOptions, isRandomOptions, isRandomSeedOptions, isSceneCreateOptions, isSceneGenerateOptions, isTextRequestOptions, isTimeOptions, isTimingTickSpanOptions, isWorldCreateOptions } from '../../../options';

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
    protected createValueClient(tag: string, value: unknown): unknown {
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
     * Return the duration of the runtime's loaded audio in milliseconds.
     *
     * @returns The loaded audio duration in milliseconds
     */
    async audioDuration(): Promise<number> {
        return (await this.api.audioDuration()).audioDuration;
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
     * Return the currently selected beatmap, or null when none is loaded.
     *
     * @returns The loaded beatmap, or null
     */
    async beatmap(): Promise<BeatmapModel> {
        return this.api.beatmap();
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
     * Return every beatmap loaded into the generator context.
     *
     * @returns The loaded beatmaps
     */
    async beatmaps(): Promise<BeatmapsResult> {
        return this.api.beatmaps();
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
     * Accept the most recent transaction snapshot and keep its changes.
     *
     * @returns Whether a transaction was committed
     */
    async commitTransaction(): Promise<boolean> {
        return (await this.api.commitTransaction()).value;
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
     * Return the generator context metadata, log and tracked dependencies.
     *
     * @returns The generator context metadata
     */
    async contextInfo(): Promise<GeneratorContextInfo> {
        return this.api.contextInfo();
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
     * Return all control points from the loaded beatmap.
     *
     * @returns The active beatmap's control points
     */
    async controlPoints(): Promise<ControlPointsResult> {
        return this.api.controlPoints();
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
     * @param options The remaining options (`artist`, `audioFilename`, `backgroundPath`, `bookmarks`, `breaks`, `circleSize`, `comboColors`, `creator`, `formatVersion`, `hitObjects`, `hpDrainRate`, `id`, `mode`, `overallDifficulty`, `sliderMultiplier`, `sliderTickRate`, `stackLeniency`, `timingPoints`, `title`, `version`).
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
     * Build and return the storyboard model authored through the generator runtime.
     *
     * @returns The built storyboard model
     */
    async generate(): Promise<Storyboard> {
        return this.api.generate();
    }

    /**
     * Bake a 2D or 3D scene into a storyboard model.
     *
     * @param scene The 2D or 3D scene.
     *
     * @returns The baked storyboard model
     */
    async generateScene(scene: Scene): Promise<Storyboard>;
    /**
     * Bake a 2D or 3D scene into a storyboard model.
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @returns The baked storyboard model
     */
    async generateScene(options: SceneGenerateOptions): Promise<Storyboard>;
    /**
     * Bake a 2D or 3D scene into a storyboard model.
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
            : (() => {
                  throw new TypeError(`generateScene: unsupported arguments`);
              })();
        return this.api.generateScene(options);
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
     * Return the hit objects from the loaded beatmap.
     *
     * @returns The active beatmap's hit objects
     */
    async hitObjects(): Promise<HitObjectsResult> {
        return this.api.hitObjects();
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
     * Return the accumulated generator log text.
     *
     * @returns The generator log text
     */
    async logText(): Promise<string> {
        return (await this.api.logText()).value;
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
     * Return the current deterministic RNG seed.
     *
     * @returns The current RNG seed
     */
    async randomSeed(): Promise<SeedResult> {
        return this.api.randomSeed();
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
     * Restore the storyboard to the most recent transaction snapshot.
     *
     * @returns Whether a transaction was rolled back
     */
    async rollbackTransaction(): Promise<boolean> {
        return (await this.api.rollbackTransaction()).value;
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
     * Return the number of sprites in the generated storyboard.
     *
     * @returns The storyboard sprite count
     */
    async spriteCount(): Promise<number> {
        return (await this.api.spriteCount()).spriteCount;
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
     * Return the red timing points from the loaded beatmap.
     *
     * @returns The active beatmap's red timing points
     */
    async timingPoints(): Promise<TimingPointsResult> {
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
     * Return the runtime's single world, or null when no world has been created yet.
     *
     * @returns The runtime's world, or null
     */
    async world(): Promise<OptionalWorldResult> {
        return this.api.world();
    }
}
